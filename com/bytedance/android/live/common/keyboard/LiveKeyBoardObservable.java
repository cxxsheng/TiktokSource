package com.bytedance.android.live.common.keyboard;

import X.C1582890rBU;
import android.content.Context;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes48.dex */
public class LiveKeyBoardObservable extends KeyBoardObservable {
    public long LIZJ;
    public final long LIZLLL;
    public final boolean LJ;
    public final boolean LJFF;

    @Override // com.bytedance.android.live.common.keyboard.KeyBoardObservable
    public final boolean LIZ(int i, Context context) {
        KeyBoardResult keyBoardResultOnBeforeMeasure = this.LIZ.onBeforeMeasure(context, i);
        if (keyBoardResultOnBeforeMeasure == null) {
            return true;
        }
        if (this.LIZJ == 0) {
            this.LIZJ = System.currentTimeMillis();
        }
        if (System.currentTimeMillis() - this.LIZJ < this.LIZLLL && !keyBoardResultOnBeforeMeasure.getKeyboardVisible()) {
            C1582890rBU.LIZJ("【hit invalid check】", this.LJ);
            if (this.LJFF) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("target section is ");
                sb.append(C1582890rBU.LIZLLL);
                C1582890rBU.LIZJ(StringBuilderCache.release(sb), this.LJ);
                if ("keyboard".equals(C1582890rBU.LIZLLL)) {
                    C1582890rBU.LIZJ("【invalid update measure, don't update for keyboard】", this.LJ);
                    return false;
                }
            } else {
                C1582890rBU.LIZJ("【invalid update measure, don't update】", this.LJ);
                return false;
            }
        }
        this.LIZJ = System.currentTimeMillis();
        LIZIZ(keyBoardResultOnBeforeMeasure.getKeyboardVisible(), keyBoardResultOnBeforeMeasure.getKeyboardHeight());
        return true;
    }

    public LiveKeyBoardObservable(int i, MeasureLinearLayout measureLinearLayout, boolean z, boolean z2) {
        super(measureLinearLayout);
        this.LIZLLL = 200L;
        this.LIZ = new KeyboardStrategyV3(z2);
        this.LIZLLL = i;
        this.LJ = z2;
        this.LJFF = z;
    }
}
