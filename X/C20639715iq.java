package X;

import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.bytedance.im.sugar.input.IMViewExtKt;
import com.ss.android.ugc.aweme.im.plane.view.ImPlaneEntranceView;
import com.ss.android.ugc.aweme.profile.util.extensions.LayoutParamExtensionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15iq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20639715iq extends C1861750yRG implements InterfaceC1863530yU8 {
    public static final C20639715iq LIZJ = new C20639715iq();

    /* JADX WARN: Removed duplicated region for block: B:18:0x0031 A[PHI: r0
      0x0031: PHI (r0v5 java.lang.String) = (r0v4 java.lang.String), (r0v7 java.lang.String) binds: [B:15:0x002c, B:10:0x001f] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String LIZJ() {
        /*
            r3 = this;
            com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility r0 = com.ss.android.ugc.aweme.ability.EzHomePage.getBottomTabAbility()
            if (r0 == 0) goto L2f
            java.lang.String r1 = r0.currentShowTab()
        La:
            java.lang.String r0 = "homepage_home"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            java.lang.String r2 = ""
            if (r0 == 0) goto L22
            com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility r1 = com.ss.android.ugc.aweme.ability.EzHomePage.getTopTabAbility()
            if (r1 == 0) goto L21
            r0 = 1
            java.lang.String r0 = r1.currentShowTab(r0)
            if (r0 != 0) goto L31
        L21:
            return r2
        L22:
            com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility r0 = com.ss.android.ugc.aweme.ability.EzHomePage.getBottomTabAbility()
            if (r0 == 0) goto L21
            java.lang.String r0 = r0.currentShowTab()
            if (r0 != 0) goto L31
            return r2
        L2f:
            r1 = 0
            goto La
        L31:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C20639715iq.LIZJ():java.lang.String");
    }

    public final ImPlaneEntranceView LIZLLL(ViewGroup container) {
        ViewGroup.LayoutParams layoutParams;
        Intrinsics.checkNotNullParameter(container, "container");
        ImPlaneEntranceView imPlaneEntranceView = new ImPlaneEntranceView(container.getContext());
        if (Intrinsics.areEqual(imPlaneEntranceView.a, "homepage_profile")) {
            layoutParams = new ConstraintLayout.LayoutParams(-2, IMViewExtKt.LIZ(44.0f));
        } else {
            layoutParams = new ConstraintLayout.LayoutParams(IMViewExtKt.LIZ(44.0f), IMViewExtKt.LIZ(44.0f));
        }
        container.setPadding(0, 0, 0, 0);
        container.addView(imPlaneEntranceView, layoutParams);
        if (Intrinsics.areEqual(imPlaneEntranceView.a, "homepage_profile")) {
            LayoutParamExtensionsKt.setLayoutGravity(imPlaneEntranceView, 16);
        }
        return imPlaneEntranceView;
    }
}
