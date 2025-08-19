package X;

import com.bytedance.ies.bullet.service.base.api.IBulletUILifecycleListener;
import com.bytedance.ies.bullet.service.popup.PopupFragmentConfig;
import com.bytedance.ies.bullet.service.popup.ui.AbsPopupFragment;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0q4a, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1540170q4a {
    public static AbsPopupFragment LIZ(PopupFragmentConfig config, IBulletUILifecycleListener iBulletUILifecycleListener, Class cls) throws IllegalAccessException, InstantiationException {
        AbsPopupFragment absPopupFragment;
        AbstractC1540160q4Z c1540190q4c;
        Intrinsics.checkNotNullParameter(config, "config");
        if (cls == null) {
            absPopupFragment = new AbsPopupFragment();
        } else {
            Object objNewInstance = cls.newInstance();
            Intrinsics.checkNotNull(objNewInstance, "null cannot be cast to non-null type com.bytedance.ies.bullet.service.popup.ui.AbsPopupFragment");
            absPopupFragment = (AbsPopupFragment) objNewInstance;
        }
        absPopupFragment.init();
        absPopupFragment.init(config, iBulletUILifecycleListener);
        int i = C1540100q4T.LIZ[config.getType().ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        c1540190q4c = new C1540140q4X(absPopupFragment);
                    } else {
                        throw new NoWhenBranchMatchedException();
                    }
                } else {
                    c1540190q4c = new C1540210q4e(absPopupFragment);
                }
            } else {
                c1540190q4c = new C1540220q4f(absPopupFragment);
            }
        } else {
            c1540190q4c = new C1540190q4c(absPopupFragment);
        }
        absPopupFragment.setPopupMode(c1540190q4c);
        return absPopupFragment;
    }
}
