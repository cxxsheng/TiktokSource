package X;

import android.content.Context;
import com.bytedance.router.SmartRouter;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15bG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20592715bG {
    public static final void LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String uploadUrl = C20592815bH.LIZ().getUploadUrl();
        if (uploadUrl.length() <= 0) {
            uploadUrl = "aweme://webview/?url=https://lf9-cdn-tos.draftstatic.com/obj/ies-hotsoon-draft/douyin/eefbc699-c52e-4a1d-8069-d4ba4b226f15.html?title=%E6%8A%96%E9%9F%B3%E7%9B%B8%E5%86%8C%E5%AD%98%E5%82%A8%E6%9C%8D%E5%8A%A1%E4%BD%BF%E7%94%A8%E9%A1%BB%E7%9F%A5";
        }
        if (!C1020003s3.LIZIZ(uploadUrl)) {
            SmartRouter.buildRoute(context, uploadUrl).open();
        }
    }
}
