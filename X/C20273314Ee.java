package X;

import com.ss.android.ugc.aweme.feed.bottombtn.framework.constrant.BtnExitType;
import com.ss.ugc.aweme.BtnActionInfo;
import com.ss.ugc.aweme.BtnUnit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14Ee, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20273314Ee {
    public static C20273214Ed LIZ(BtnUnit btnUnit) {
        BtnExitType btnExitType;
        Intrinsics.checkNotNullParameter(btnUnit, "btnUnit");
        BtnActionInfo btnActionInfo = btnUnit.clickAction;
        C20273214Ed c20273214Ed = null;
        if (btnActionInfo != null) {
            int i = btnUnit.exitType;
            if (i != 0) {
                if (i == 1) {
                    btnExitType = BtnExitType.DEFAULT_EXIT_ANIMATION;
                }
                btnExitType = BtnExitType.NONE;
                c20273214Ed = new C20273214Ed(btnActionInfo, btnExitType);
            } else {
                btnExitType = BtnExitType.NONE;
            }
            if (btnExitType == null) {
                btnExitType = BtnExitType.NONE;
            }
            c20273214Ed = new C20273214Ed(btnActionInfo, btnExitType);
        }
        return c20273214Ed;
    }
}
