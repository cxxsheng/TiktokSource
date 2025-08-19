package X;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.common.utils.UExKt;
import com.ss.android.ugc.aweme.im.group.api.exp.ImSafeGroupBigFontSetting;
import com.ss.android.ugc.aweme.im.sdk.widget.AutoRTLImageView;
import com.ss.android.ugc.aweme.im.sdk.widget.ImTextTitleBar;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import com.ss.android.ugc.aweme.im.zoom.ZoomUtils;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Fcl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C398280Fcl {
    public static final void LIZ(ImTextTitleBar imTextTitleBar) {
        InterfaceC398260Fcj interfaceC398260Fcj;
        Intrinsics.checkNotNullParameter(imTextTitleBar, "<this>");
        if (ImSafeGroupBigFontSetting.LIZ()) {
            Context context = imTextTitleBar.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            if (ZoomUtils.LJIIIZ(context)) {
                Context contextLJIIIIZZ = ZoomUtils.LJIIIIZZ(imTextTitleBar.getContext());
                ComponentCallbacks2 componentCallbacks2LIZ = null;
                if (contextLJIIIIZZ != null) {
                    componentCallbacks2LIZ = IMExtensionsKt.LIZ(contextLJIIIIZZ);
                }
                if ((componentCallbacks2LIZ instanceof InterfaceC398260Fcj) && (interfaceC398260Fcj = (InterfaceC398260Fcj) componentCallbacks2LIZ) != null) {
                    ViewGroup.LayoutParams layoutParams = imTextTitleBar.getLayoutParams();
                    if (layoutParams != null) {
                        layoutParams.height = UExKt.LIZIZ(44);
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imTextTitleBar, layoutParams);
                    ViewGroup rootConstraintLayout = imTextTitleBar.getRootConstraintLayout();
                    if (rootConstraintLayout != null) {
                        ViewGroup.LayoutParams layoutParams2 = rootConstraintLayout.getLayoutParams();
                        if (layoutParams2 != null) {
                            layoutParams2.height = UExKt.LIZIZ(44);
                        }
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(rootConstraintLayout, layoutParams2);
                    }
                    AutoRTLImageView leftIconView = imTextTitleBar.getLeftIconView();
                    if (leftIconView != null) {
                        ViewGroup.LayoutParams layoutParams3 = leftIconView.getLayoutParams();
                        layoutParams3.width = interfaceC398260Fcj.getDp(24);
                        layoutParams3.height = interfaceC398260Fcj.getDp(20);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(leftIconView, layoutParams3);
                    }
                    int iLIZIZ = UExKt.LIZIZ(44) - interfaceC398260Fcj.getDp(20);
                    int i = (int) (((iLIZIZ * 1.0f) / 5) * 3);
                    int i2 = iLIZIZ - i;
                    View leftView = imTextTitleBar.getLeftView();
                    if (leftView != null) {
                        leftView.setPadding(UExKt.LIZIZ(16), i, UExKt.LIZIZ(8), i2);
                    }
                }
            }
        }
    }
}
