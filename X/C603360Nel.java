package X;

import android.net.Uri;
import com.bytedance.android.ec.base.router.IECRouter;
import com.bytedance.android.ec.core.hybrid.prefetch.NativePrefetchUtil;
import com.bytedance.android.ec.core.utils.StringUtilsKt;
import com.bytedance.android.shopping.store.tabkit.router.TabKitRouterParams;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0Nel, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C603360Nel implements IECRouter {
    @Override // com.bytedance.android.ec.base.router.IECRouter
    public final String schema() {
        return "ecom_tabkit";
    }

    @Override // com.bytedance.android.ec.base.router.IECRouter
    public final boolean supportDeepLink() {
        return IECRouter.DefaultImpls.supportDeepLink(this);
    }

    public static void LIZIZ(TabKitRouterParams tabKitRouterParams, String str) {
        if (C337620D5h.LIZJ(tabKitRouterParams.getParamsMap().get("url"))) {
            tabKitRouterParams.getParamsMap().put("url", str);
        } else {
            tabKitRouterParams.getParamsMap().put("anchor_url", str);
        }
    }

    public static String LIZJ(String str, String str2) {
        String strJoinToString$default;
        String strTakeIfNotBlank;
        if (!StringsKt__StringsKt.isBlank(str2) && !StringsKt__StringsKt.isBlank(str)) {
            try {
                Uri uriLIZIZ = C603600Nf9.LIZIZ(str2);
                if (uriLIZIZ == null) {
                    return str2;
                }
                Uri.Builder builderBuildUpon = uriLIZIZ.buildUpon();
                if (uriLIZIZ.getQueryParameter("ec_request_id") == null) {
                    builderBuildUpon.appendQueryParameter("ec_request_id", str);
                }
                if (uriLIZIZ.getQueryParameter("prefetch_config_tags") == null) {
                    NativePrefetchUtil.INSTANCE.getClass();
                    List list = (List) NativePrefetchUtil.LJIIIZ(str2).getFirst();
                    if (list != null && (strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(list, "_", null, null, 0, null, null, 62, null)) != null && (strTakeIfNotBlank = StringUtilsKt.takeIfNotBlank(strJoinToString$default)) != null) {
                        builderBuildUpon.appendQueryParameter("prefetch_config_tags", strTakeIfNotBlank);
                    }
                }
                String string = builderBuildUpon.build().toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                return string;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.sh.sto.tab1.ect3", "wraancurwpla10", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
        return str2;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00cb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.os.Bundle LIZ(com.bytedance.android.shopping.store.tabkit.router.TabKitRouterParams r12, android.net.Uri r13, boolean r14) {
        /*
            Method dump skipped, instructions count: 366
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C603360Nel.LIZ(com.bytedance.android.shopping.store.tabkit.router.TabKitRouterParams, android.net.Uri, boolean):android.os.Bundle");
    }

    /* JADX WARN: Removed duplicated region for block: B:128:0x03a5  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x051a  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x0579  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x057c  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x05be  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x02c9  */
    @Override // com.bytedance.android.ec.base.router.IECRouter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean open(android.content.Context r29, android.net.Uri r30, boolean r31) {
        /*
            Method dump skipped, instructions count: 1770
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C603360Nel.open(android.content.Context, android.net.Uri, boolean):boolean");
    }
}
