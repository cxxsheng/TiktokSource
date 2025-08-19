package com.bytedance.android.live.common.keyboard;

import android.content.Context;
import android.view.ViewGroup;
import com.bytedance.android.live.core.setting.SettingKey;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes48.dex */
public class KeyBoardObservable {
    public BaseKeyboardStrategy LIZ;
    public List<KeyBoardObserver> LIZIZ;

    public void unRegister(KeyBoardObserver keyBoardObserver) {
        List<KeyBoardObserver> list = this.LIZIZ;
        if (list != null) {
            ((ArrayList) list).remove(keyBoardObserver);
        }
    }

    public void register(KeyBoardObserver keyBoardObserver) {
        if (this.LIZIZ == null) {
            this.LIZIZ = new ArrayList();
        }
        this.LIZIZ.add(keyBoardObserver);
    }

    public KeyBoardObservable(ViewGroup viewGroup) {
        int iIntValue = new SettingKey<Integer>() { // from class: X.07R2
        }.getValue().intValue();
        if (iIntValue != 1) {
            if (iIntValue != 2) {
                this.LIZ = new BaseKeyboardStrategy();
                return;
            }
            this.LIZ = new KeyboardStrategyForStrangeFlyme();
            if (viewGroup == null) {
                return;
            }
            viewGroup.setWillNotDraw(false);
            return;
        }
        this.LIZ = new KeyboardStrategyV3();
    }

    public boolean LIZ(int i, Context context) {
        KeyBoardResult keyBoardResultOnBeforeMeasure = this.LIZ.onBeforeMeasure(context, i);
        if (keyBoardResultOnBeforeMeasure == null) {
            return true;
        }
        LIZIZ(keyBoardResultOnBeforeMeasure.getKeyboardVisible(), keyBoardResultOnBeforeMeasure.getKeyboardHeight());
        return true;
    }

    public final void LIZIZ(boolean z, int i) {
        List<KeyBoardObserver> list = this.LIZIZ;
        if (list != null) {
            Iterator it = ((ArrayList) list).iterator();
            while (it.hasNext()) {
                ((KeyBoardObserver) it.next()).updateSoftKeyboardState(z, i);
            }
        }
    }
}
