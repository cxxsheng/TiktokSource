package X;

import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.ability.interf.IAbility;
import com.ss.android.ugc.aweme.swipe.ISwipeBackListener;
import kotlin.Pair;

/* renamed from: X.0hwm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public interface InterfaceC1227810hwm extends IAbility {
    boolean DZ0();

    void Ud1(boolean z);

    Pair<Float, Float> getTouchPair();

    void lD(ISwipeBackListener iSwipeBackListener);

    View oD0(FragmentActivity fragmentActivity, String str, View view);

    void s5(boolean z);

    void setAnimModelGroupId(String str);
}
