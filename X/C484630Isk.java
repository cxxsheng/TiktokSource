package X;

import com.bytedance.bdp.app.miniapp.render.renderer.base.BaseRenderView;
import com.tt.miniapp.page.AppbrandSinglePage;
import com.tt.miniapp.view.webcore.NativeNestWebView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Isk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C484630Isk {
    public static NativeNestWebView LIZ(AppbrandSinglePage appbrandSinglePage) {
        if (appbrandSinglePage != null && (appbrandSinglePage.getRenderView() instanceof NativeNestWebView)) {
            BaseRenderView renderView = appbrandSinglePage.getRenderView();
            Intrinsics.checkNotNull(renderView, "null cannot be cast to non-null type com.tt.miniapp.view.webcore.NativeNestWebView");
            return (NativeNestWebView) renderView;
        }
        return null;
    }
}
