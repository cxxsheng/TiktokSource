package X;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.lynx.init.LynxDevtoolProcessor;
import com.bytedance.ies.bullet.service.schema.utils.SchemaUtilsKt;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ug.sdk.luckyhost.api.api.ILuckyBaseService;
import com.ss.android.ugc.aweme.qrcode.presenter.IScanView;
import com.ss.android.ugc.aweme.services.MainServiceImpl;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0fsW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1148290fsW implements LynxDevtoolProcessor {
    @Override // com.bytedance.ies.bullet.lynx.init.LynxDevtoolProcessor
    public final boolean redirect(final String str) {
        String str2;
        ILuckyBaseService iLuckyBaseServiceLIZ = C1157360g79.LIZ();
        if (str == null) {
            str2 = "";
        } else {
            str2 = str;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("snssdk");
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        sb.append(appContextManager.getAppId());
        if (iLuckyBaseServiceLIZ.isLuckySchema(str2, StringBuilderCache.release(sb))) {
            Context topActivity = ActivityStack.getTopActivity();
            if (topActivity == null) {
                topActivity = appContextManager.getApplicationContext();
            }
            C1157360g79.LIZ().openSchema(topActivity, str);
        }
        if (str != null) {
            List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"webview", "webview_page", "webview_popup", "lynxview", "lynx_page", "lynx_popup", "lynxview_page", "lynxview_popup"});
            if (StringsKt__StringsJVMKt.startsWith$default(str, "http", false, 2, null) || CollectionsKt___CollectionsKt.contains(listListOf, Uri.parse(str).getAuthority())) {
                Task.call(new Callable() { // from class: X.02gg
                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Type inference failed for: r5v2, types: [android.content.Context] */
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        String string;
                        String str3;
                        Activity topActivity2 = ActivityStack.getTopActivity();
                        boolean z = !topActivity2.isFinishing();
                        Activity applicationContext = topActivity2;
                        if (!z) {
                            applicationContext = AppContextManager.INSTANCE.getApplicationContext();
                        }
                        String str4 = str;
                        if (str4 != null && StringsKt__StringsJVMKt.startsWith$default(str4, "http", false, 2, null)) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("aweme://");
                            if (StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "template.js", false, 2, (Object) null)) {
                                str3 = "lynxview";
                            } else {
                                str3 = "webview";
                            }
                            sb2.append(str3);
                            sb2.append("/?url=");
                            sb2.append(str);
                            string = StringBuilderCache.release(sb2);
                        } else {
                            string = str;
                        }
                        if ((applicationContext instanceof IScanView) || !(applicationContext instanceof Activity)) {
                            Uri uriBuild = Uri.parse(string);
                            Intrinsics.checkNotNull(uriBuild);
                            if (!Intrinsics.areEqual(SchemaUtilsKt.getQueryParameterSafely(uriBuild, "scan_open"), ProfileManager.VERSION)) {
                                uriBuild = uriBuild.buildUpon().appendQueryParameter("scan_open", ProfileManager.VERSION).build();
                            }
                            string = uriBuild.toString();
                            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                        }
                        MainServiceImpl.createIMainServicebyMonsterPlugin(false).startBulletActivity(applicationContext, string, null, null);
                        return Unit.INSTANCE;
                    }
                }, Task.UI_THREAD_EXECUTOR);
                return true;
            }
            return false;
        }
        return false;
    }
}
