package X;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.annie.api.card.IHybridComponent;
import com.bytedance.android.annie.bridge.method.OpenAPPTYPE;
import com.bytedance.android.annie.bridge.method.OpenActionStatus;
import com.bytedance.android.annie.bridge.method.abs.OpenResultModel;
import com.bytedance.android.annie.card.ContainerInitialPropsManager;
import com.bytedance.android.annie.container.fragment.AnnieFragmentManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.common.util.ToolUtils;
import com.ss.android.ugc.aweme.lego.experiment.LandingPageClientInGroupValue;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* renamed from: X.0qVs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1557090qVs extends AbstractC1411160miV<C1557100qVt, OpenResultModel> {
    public static final List<String> b = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"alwaysCloseAfterOpen", "alwaysCloseBeforeOpen", "onlyCloseAfterOpenSucceed"});
    public static final List<String> c = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"webcast_webview", "webcast_lynxview", "webcast_redirect"});
    public final IHybridComponent a;

    public final void LJIIJ() {
        IHybridComponent iHybridComponent = this.a;
        if (iHybridComponent == null) {
            Intrinsics.throwUninitializedPropertyAccessException("hybridComponent");
            iHybridComponent = null;
        }
        AnnieFragmentManager.LIZ(iHybridComponent.containerId(), 6, false);
    }

    public C1557090qVs(IHybridComponent hybridComponent) {
        Intrinsics.checkNotNullParameter(hybridComponent, "hybridComponent");
        this.a = hybridComponent;
    }

    public C1557090qVs(ContextProviderFactory providerFactory) {
        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
        IHybridComponent iHybridComponent = (IHybridComponent) providerFactory.provideInstance(IHybridComponent.class);
        if (iHybridComponent != null) {
            this.a = iHybridComponent;
        }
    }

    public static void LJIIIZ(C1557100qVt c1557100qVt) {
        String strLJ = c1557100qVt.LJ();
        if (strLJ != null && !StringsKt__StringsKt.isBlank(strLJ)) {
            if (c1557100qVt.LIZLLL() != null) {
                List<String> list = b;
                String strLIZLLL = c1557100qVt.LIZLLL();
                Intrinsics.checkNotNull(strLIZLLL);
                if (!list.contains(strLIZLLL)) {
                    "replaceType is not valid".toString();
                    throw new IllegalStateException("replaceType is not valid");
                }
                return;
            }
            return;
        }
        "url is null or empty".toString();
        throw new IllegalStateException("url is null or empty");
    }

    public static String LJIIJJI(C1557100qVt c1557100qVt) {
        Boolean boolLIZJ = c1557100qVt.LIZJ();
        Boolean bool = Boolean.TRUE;
        if (Intrinsics.areEqual(boolLIZJ, bool) && !Intrinsics.areEqual(c1557100qVt.LJFF(), bool)) {
            if (c1557100qVt.LIZLLL() == null || Intrinsics.areEqual(c1557100qVt.LIZLLL(), "onlyCloseAfterOpenSucceed")) {
                return "onlyCloseAfterOpenSucceed";
            }
            if (Intrinsics.areEqual(c1557100qVt.LIZLLL(), "alwaysCloseAfterOpen")) {
                return "alwaysCloseAfterOpen";
            }
            return "alwaysCloseBeforeOpen";
        }
        return null;
    }

    public final Uri LJIIIIZZ(C1557100qVt c1557100qVt) {
        String strLJ = c1557100qVt.LJ();
        Intrinsics.checkNotNull(strLJ);
        Uri uri = Uri.parse(strLJ);
        if (CollectionsKt___CollectionsKt.contains(c, uri.getHost())) {
            Uri.Builder builderBuildUpon = uri.buildUpon();
            IHybridComponent iHybridComponent = this.a;
            if (iHybridComponent == null) {
                Intrinsics.throwUninitializedPropertyAccessException("hybridComponent");
                iHybridComponent = null;
            }
            builderBuildUpon.appendQueryParameter("_open_container_id", iHybridComponent.containerId());
            if (Intrinsics.areEqual(c1557100qVt.LIZJ(), Boolean.TRUE) && Intrinsics.areEqual(LJIIJJI(c1557100qVt), "onlyCloseAfterOpenSucceed")) {
                builderBuildUpon.appendQueryParameter("_close_after_open_success", ProfileManager.VERSION);
            }
            if (c1557100qVt.LIZIZ() != null) {
                String string = UUID.randomUUID().toString();
                Intrinsics.checkNotNullExpressionValue(string, "randomUUID().toString()");
                Lazy lazy = ContainerInitialPropsManager.LIZ;
                ((HashMap) ContainerInitialPropsManager.LIZ.getValue()).put(string, c1557100qVt.LIZIZ());
                builderBuildUpon.appendQueryParameter("__initialProps_data_key", string);
            }
            Uri uriBuild = builderBuildUpon.build();
            Intrinsics.checkNotNullExpressionValue(uriBuild, "newUri.build()");
            return uriBuild;
        }
        return uri;
    }

    public final void LJIIL(OpenAPPTYPE openAPPTYPE, CallContext callContext) {
        String str;
        String str2;
        int[] iArr = C1557110qVu.LIZ;
        int i = iArr[openAPPTYPE.ordinal()];
        if (i != 1) {
            if (i != 2) {
                str = "";
            } else {
                str = "com.tencent.mobileqq";
            }
        } else {
            str = "com.tencent.mm";
        }
        int i2 = iArr[openAPPTYPE.ordinal()];
        if (i2 != 1) {
            if (i2 != 2) {
                str2 = "";
            } else {
                str2 = "QQ";
            }
        } else {
            str2 = "weixin";
        }
        if (Intrinsics.areEqual(str, "")) {
            C1484260ocP.LIZIZ("Annie_OpenJSBMethod", "Parameters invalid", false);
            OpenResultModel openResultModel = new OpenResultModel();
            openResultModel.LIZIZ("Parameters invalid");
            openResultModel.LIZ(OpenResultModel.Code.InvalidParam);
            finishWithResult(openResultModel);
            return;
        }
        if (!ToolUtils.isInstalledApp(callContext.getContext(), str)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str2);
            sb.append(" not installed");
            C1484260ocP.LIZIZ("Annie_OpenJSBMethod", StringBuilderCache.release(sb), false);
            OpenResultModel openResultModel2 = new OpenResultModel();
            openResultModel2.LIZ(OpenResultModel.Code.Failed);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(str2);
            sb2.append(" not installed");
            openResultModel2.LIZIZ(StringBuilderCache.release(sb2));
            finishWithResult(openResultModel2);
        }
        ToolUtils.openInstalledApp(callContext.getContext(), str);
        OpenResultModel openResultModel3 = new OpenResultModel();
        openResultModel3.LIZ(OpenResultModel.Code.Success);
        openResultModel3.LIZIZ("Success");
        finishWithResult(openResultModel3);
    }

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object obj, CallContext context) {
        Object objCreateFailure;
        JSONObject jSONObject;
        C1557100qVt params = (C1557100qVt) obj;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("use open method, params: ");
        sb.append(params);
        C1484260ocP.LIZLLL("Annie_OpenJSBMethod", StringBuilderCache.release(sb), false);
        try {
            LJIIIZ(params);
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.ann.br.met.ope15", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            C1484260ocP.LIZIZ("Annie_OpenJSBMethod", "Parameters invalid", false);
            OpenResultModel openResultModel = new OpenResultModel();
            openResultModel.LIZIZ(thM1869exceptionOrNullimpl.getMessage());
            openResultModel.LIZ(OpenResultModel.Code.InvalidParam);
            finishWithResult(openResultModel);
            return;
        }
        String message = null;
        LJIILIIL(OpenActionStatus.BEFORE_OPEN, params, null);
        String strLJ = params.LJ();
        if (strLJ != null) {
            if (StringsKt__StringsJVMKt.startsWith$default(strLJ, "weixin", false, 2, null)) {
                LJIIL(OpenAPPTYPE.WEIXIN, context);
                return;
            } else if (StringsKt__StringsJVMKt.startsWith$default(strLJ, "mqq", false, 2, null)) {
                LJIIL(OpenAPPTYPE.QQ, context);
                return;
            }
        }
        if (Intrinsics.areEqual(params.LJFF(), Boolean.TRUE)) {
            OpenActionStatus openActionStatus = OpenActionStatus.AFTER_OPEN;
            try {
                String strLJ2 = params.LJ();
                Intrinsics.checkNotNull(strLJ2);
                Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(strLJ2));
                intent.addFlags(268435456);
                intent.addCategory("android.intent.category.BROWSABLE");
                Context context2 = context.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "callContext.context");
                ResolveInfo resolveInfoResolveActivity = context2.getPackageManager().resolveActivity(intent, LandingPageClientInGroupValue.MICRO_GAME_IN_GROUP);
                if (resolveInfoResolveActivity != null) {
                    ActivityInfo activityInfo = resolveInfoResolveActivity.activityInfo;
                    intent.setClassName(activityInfo.packageName, activityInfo.name);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context2, intent);
                } else {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context2, intent);
                }
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.b.a.ann.br.met.ope15", "handleBrowser", "java/lang/Throwable", ProfileManager.VERSION);
                Object objCreateFailure2 = ResultKt.createFailure(th2);
                Result.m1866constructorimpl(objCreateFailure2);
                Throwable thM1869exceptionOrNullimpl2 = Result.m1869exceptionOrNullimpl(objCreateFailure2);
                if (thM1869exceptionOrNullimpl2 != null) {
                    message = thM1869exceptionOrNullimpl2.getMessage();
                }
            }
            LJIILIIL(openActionStatus, params, message);
            return;
        }
        OpenActionStatus openActionStatus2 = OpenActionStatus.AFTER_OPEN;
        try {
            C839040Wp1 c839040Wp1 = C839040Wp1.LIZ;
            Context context3 = context.getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "callContext.context");
            Uri uriLJIIIIZZ = LJIIIIZZ(params);
            View hybridView = context.getHybridView();
            Map<String, Object> mapLIZ = params.LIZ();
            if (mapLIZ != null) {
                jSONObject = new JSONObject(mapLIZ);
            } else {
                jSONObject = null;
            }
            if (!c839040Wp1.LJLJL(context3, uriLJIIIIZZ, hybridView, jSONObject)) {
                message = "not schema handler";
            }
        } catch (Throwable th3) {
            CatcherTrace.reportThrowable(th3, "c.b.a.ann.br.met.ope15", "handleInnerSchema", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure3 = ResultKt.createFailure(th3);
            Result.m1866constructorimpl(objCreateFailure3);
            Throwable thM1869exceptionOrNullimpl3 = Result.m1869exceptionOrNullimpl(objCreateFailure3);
            if (thM1869exceptionOrNullimpl3 != null) {
                message = thM1869exceptionOrNullimpl3.getMessage();
            }
        }
        LJIILIIL(openActionStatus2, params, message);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x003e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIILIIL(com.bytedance.android.annie.bridge.method.OpenActionStatus r4, X.C1557100qVt r5, java.lang.String r6) {
        /*
            r3 = this;
            int[] r1 = X.C1557110qVu.LIZIZ
            int r0 = r4.ordinal()
            r1 = r1[r0]
            r0 = 1
            if (r1 == r0) goto L4f
            r0 = 2
            if (r1 != r0) goto L3d
            java.lang.String r2 = LJIIJJI(r5)
            java.lang.String r0 = "onlyCloseAfterOpenSucceed"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r0)
            if (r0 == 0) goto L3e
            if (r6 != 0) goto L3e
            java.util.List<java.lang.String> r1 = X.C1557090qVs.c
            java.lang.String r0 = r5.LJ()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            android.net.Uri r0 = android.net.Uri.parse(r0)
            java.lang.String r0 = r0.getHost()
            if (r0 != 0) goto L31
            java.lang.String r0 = ""
        L31:
            boolean r0 = r1.contains(r0)
            if (r0 != 0) goto L3e
            r3.LJIIJ()
        L3a:
            r3.finishWithSuccess()
        L3d:
            return
        L3e:
            java.lang.String r0 = "alwaysCloseAfterOpen"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r0)
            if (r0 == 0) goto L49
            r3.LJIIJ()
        L49:
            if (r6 == 0) goto L3a
            r3.finishWithFailure()
            return
        L4f:
            java.lang.String r1 = LJIIJJI(r5)
            java.lang.String r0 = "alwaysCloseBeforeOpen"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L3d
            r3.LJIIJ()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1557090qVs.LJIILIIL(com.bytedance.android.annie.bridge.method.OpenActionStatus, X.0qVt, java.lang.String):void");
    }
}
