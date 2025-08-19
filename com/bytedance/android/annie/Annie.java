package com.bytedance.android.annie;

import X.C1423360n2B;
import X.C1482780oa1;
import X.C1482800oa3;
import X.C1484260ocP;
import X.C1508540pFZ;
import X.C1538120q1H;
import X.C1538310q1a;
import X.C1538350q1e;
import X.C1538380q1h;
import X.C1538420q1l;
import X.C1538530q1w;
import X.C1538550q1y;
import X.C1538720q2F;
import X.C1538730q2G;
import X.C1538790q2M;
import X.C18DA;
import X.C1GBA;
import X.InterfaceC1483040oaR;
import X.InterfaceC1483320oat;
import X.InterfaceC1484020oc1;
import X.InterfaceC1538370q1g;
import X.InterfaceC1538840q2R;
import X.InterfaceC646602Xl;
import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.os.Looper;
import android.os.MessageQueue;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.annie.Annie;
import com.bytedance.android.annie.api.card.HybridCard;
import com.bytedance.android.annie.api.card.IHybridComponent;
import com.bytedance.android.annie.api.container.HybridDialog;
import com.bytedance.android.annie.api.container.HybridFragment;
import com.bytedance.android.annie.api.monitor.CommonLifecycle;
import com.bytedance.android.annie.api.param.AnnieViewType;
import com.bytedance.android.annie.bridge.method.abs.PrerenderParamModel;
import com.bytedance.android.annie.business.AnnieBusinessUtil;
import com.bytedance.android.annie.card.AnnieCard;
import com.bytedance.android.annie.container.fragment.AnnieFragment;
import com.bytedance.android.annie.container.fragment.AnnieFragmentManager;
import com.bytedance.android.annie.ng.AnnieBizConfig;
import com.bytedance.android.annie.ng.config.PrerenderConfig;
import com.bytedance.android.annie.scheme.convert.HybridTypeNew;
import com.bytedance.android.annie.scheme.vo.refactor.BaseHybridParamVoNew;
import com.bytedance.android.annie.scheme.vo.refactor.CardParamVoNew;
import com.bytedance.android.annie.scheme.vo.refactor.FragmentParamVoNew;
import com.bytedance.android.annie.scheme.vo.refactor.PageType;
import com.bytedance.android.annie.service.AnnieNGServiceCenter;
import com.bytedance.android.annie.service.business.latch.IAnnieBusinessLatchService;
import com.bytedance.android.annie.service.latch.ILatchService;
import com.bytedance.android.annie.service.prerender.OnPrerenderCallBack;
import com.bytedance.android.annie.service.setting.AnnieConfigSettingKeys;
import com.bytedance.android.annie.util.ThreadUtils;
import com.bytedance.android.monitorV2.AnnieXMonitorConstants;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.assembler.settings.BulletMixSwitch;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Set;
import kotlin.Deprecated;
import kotlin.ReplaceWith;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.ALambdaS555S0200000_30;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes26.dex */
public final class Annie {
    public static final Annie LIZ = new Annie();
    public static volatile boolean LIZIZ;

    @JvmStatic
    public static final String getAnnieVersionName() {
        return "9.2.0";
    }

    @JvmStatic
    public static final long getAnnieVersionCode() {
        return AnnieXMonitorConstants.LIZ();
    }

    @JvmStatic
    public static final <T extends InterfaceC646602Xl> T LJIIIIZZ(Class<? extends T> clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        return (T) LJIIIZ(clazz, "host");
    }

    @JvmStatic
    public static final void LIZ(Activity activity) {
        FragmentActivity activity2;
        Iterator it = ((LinkedHashMap) C1423360n2B.LIZ).keySet().iterator();
        while (it.hasNext()) {
            DialogFragment dialogFragment = (DialogFragment) ((LinkedHashMap) C1423360n2B.LIZ).get(it.next());
            if (activity != null) {
                if (dialogFragment != null) {
                    activity2 = dialogFragment.getActivity();
                } else {
                    activity2 = null;
                }
                if (Intrinsics.areEqual(activity2, activity)) {
                }
            }
            if (dialogFragment != null) {
                dialogFragment.dismissAllowingStateLoss();
            }
        }
        ((LinkedHashMap) C1423360n2B.LIZ).clear();
    }

    public static Bundle LJII(Bundle bundle) {
        if (bundle == null) {
            Bundle bundle2 = new Bundle();
            bundle2.putString("biz_key", "webcast");
            bundle2.putLong("open_time", System.currentTimeMillis());
            return bundle2;
        }
        if (bundle.getString("biz_key") == null) {
            bundle.putString("biz_key", "webcast");
        }
        if (bundle.getLong("open_time") > 0) {
            return bundle;
        }
        bundle.putLong("open_time", System.currentTimeMillis());
        return bundle;
    }

    public static Uri LJIILIIL(Uri uri) {
        IHybridComponent iHybridComponentLIZIZ;
        if (Intrinsics.areEqual(AnnieConfigSettingKeys.TRY_FIX_REUSE_CARD_CONFLICT.LIZ(), Boolean.FALSE) || !Intrinsics.areEqual(uri.getQueryParameter("enable_card_cache"), ProfileManager.VERSION)) {
            return uri;
        }
        boolean zAreEqual = Intrinsics.areEqual(uri.getQueryParameter("enable_latch"), ProfileManager.VERSION);
        boolean booleanQueryParameter = uri.getBooleanQueryParameter("enable_preload", true);
        if ((!zAreEqual && !booleanQueryParameter) || (iHybridComponentLIZIZ = C1508540pFZ.LIZIZ(C1508540pFZ.LIZ(uri.toString()))) == null) {
            return uri;
        }
        Set<String> queryParameterNames = uri.getQueryParameterNames();
        Uri.Builder builderClearQuery = uri.buildUpon().clearQuery();
        for (String str : queryParameterNames) {
            if (!Intrinsics.areEqual(str, "enable_latch") && !Intrinsics.areEqual(str, "enable_preload")) {
                builderClearQuery.appendQueryParameter(str, uri.getQueryParameter(str));
            }
        }
        if (zAreEqual) {
            builderClearQuery.appendQueryParameter("enable_latch", "0");
        }
        if (booleanQueryParameter) {
            builderClearQuery.appendQueryParameter("enable_preload", "");
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("resolveParamsConflict: latch=");
        sb.append(zAreEqual);
        sb.append(", preload=");
        sb.append(booleanQueryParameter);
        sb.append(", cachedCard=");
        sb.append(iHybridComponentLIZIZ);
        C1484260ocP.LIZLLL("Init", StringBuilderCache.release(sb), false);
        Uri uriBuild = builderClearQuery.build();
        Intrinsics.checkNotNullExpressionValue(uriBuild, "newUri.apply {\n         …dCard\")\n        }.build()");
        return uriBuild;
    }

    @JvmStatic
    public static final void LIZIZ(Throwable th, C1538790q2M c1538790q2M) {
        String message = th.getMessage();
        String str = "";
        if (message == null) {
            message = "";
        }
        c1538790q2M.onContainerError(null, 100, message);
        String message2 = th.getMessage();
        if (message2 != null) {
            str = message2;
        }
        c1538790q2M.onFallback(100, str);
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x004a  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final <T extends X.InterfaceC646602Xl> T LJIIIZ(java.lang.Class<? extends T> r4, java.lang.String r5) {
        /*
            java.lang.String r0 = "clazz"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            java.lang.String r0 = "bizKey"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            com.bytedance.android.annie.service.AnnieNGServiceCenter r0 = com.bytedance.android.annie.service.AnnieNGServiceCenter.LIZ
            java.util.List<java.lang.String> r0 = X.C1482800oa3.LJFF
            boolean r0 = r0.contains(r5)
            if (r0 != 0) goto L29
            java.lang.String r2 = "AnnieNGServiceCenter"
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "未注册的bizKey: "
            r1.append(r0)
            r1.append(r5)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.agilelogger.ALog.e(r2, r0)
        L29:
            java.util.concurrent.ConcurrentHashMap r1 = com.bytedance.android.annie.service.AnnieNGServiceCenter.LIZJ()
            java.lang.String r0 = "default"
            java.lang.Object r0 = r1.get(r0)
            if (r0 == 0) goto L4a
            java.util.concurrent.ConcurrentHashMap r1 = com.bytedance.android.annie.service.AnnieNGServiceCenter.LIZJ()
            java.lang.String r0 = "default"
            java.lang.Object r0 = r1.get(r0)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            java.util.Map r0 = (java.util.Map) r0
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L4d
        L4a:
            com.bytedance.android.annie.service.AnnieNGServiceCenter.LIZLLL()
        L4d:
            java.lang.Object r3 = com.bytedance.android.annie.service.AnnieNGServiceCenter.LIZJ
            monitor-enter(r3)
            java.util.concurrent.ConcurrentHashMap r0 = com.bytedance.android.annie.service.AnnieNGServiceCenter.LIZJ()     // Catch: java.lang.Throwable -> Ld6
            java.lang.Object r0 = r0.get(r5)     // Catch: java.lang.Throwable -> Ld6
            java.util.Map r0 = (java.util.Map) r0     // Catch: java.lang.Throwable -> Ld6
            if (r0 == 0) goto L66
            java.lang.Object r0 = r0.get(r4)     // Catch: java.lang.Throwable -> Ld6
            X.02Xl r0 = (X.InterfaceC646602Xl) r0     // Catch: java.lang.Throwable -> Ld6
            if (r0 == 0) goto L66
            monitor-exit(r3)
            return r0
        L66:
            java.util.concurrent.ConcurrentHashMap r1 = com.bytedance.android.annie.service.AnnieNGServiceCenter.LIZJ()     // Catch: java.lang.Throwable -> Ld6
            java.lang.String r0 = "host"
            java.lang.Object r0 = r1.get(r0)     // Catch: java.lang.Throwable -> Ld6
            java.util.Map r0 = (java.util.Map) r0     // Catch: java.lang.Throwable -> Ld6
            if (r0 == 0) goto L7e
            java.lang.Object r0 = r0.get(r4)     // Catch: java.lang.Throwable -> Ld6
            X.02Xl r0 = (X.InterfaceC646602Xl) r0     // Catch: java.lang.Throwable -> Ld6
            if (r0 == 0) goto L7e
            monitor-exit(r3)
            return r0
        L7e:
            java.util.concurrent.ConcurrentHashMap r1 = com.bytedance.android.annie.service.AnnieNGServiceCenter.LIZJ()     // Catch: java.lang.Throwable -> Ld6
            java.lang.String r0 = "default"
            java.lang.Object r0 = r1.get(r0)     // Catch: java.lang.Throwable -> Ld6
            java.util.Map r0 = (java.util.Map) r0     // Catch: java.lang.Throwable -> Ld6
            if (r0 == 0) goto L96
            java.lang.Object r0 = r0.get(r4)     // Catch: java.lang.Throwable -> Ld6
            X.02Xl r0 = (X.InterfaceC646602Xl) r0     // Catch: java.lang.Throwable -> Ld6
            if (r0 == 0) goto L96
            monitor-exit(r3)
            return r0
        L96:
            java.lang.String r2 = "AnnieNGServiceCenter"
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Throwable -> Ld6
            java.lang.String r0 = "===bizKey is "
            r1.append(r0)     // Catch: java.lang.Throwable -> Ld6
            r1.append(r5)     // Catch: java.lang.Throwable -> Ld6
            java.lang.String r0 = " service type is "
            r1.append(r0)     // Catch: java.lang.Throwable -> Ld6
            r1.append(r4)     // Catch: java.lang.Throwable -> Ld6
            java.lang.String r0 = "  未找到对应的service==="
            r1.append(r0)     // Catch: java.lang.Throwable -> Ld6
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Throwable -> Ld6
            com.ss.android.agilelogger.ALog.e(r2, r0)     // Catch: java.lang.Throwable -> Ld6
            java.lang.NullPointerException r2 = new java.lang.NullPointerException     // Catch: java.lang.Throwable -> Ld6
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Throwable -> Ld6
            java.lang.String r0 = "未找到对应的Service,bizKey is "
            r1.append(r0)     // Catch: java.lang.Throwable -> Ld6
            r1.append(r5)     // Catch: java.lang.Throwable -> Ld6
            java.lang.String r0 = " service type is "
            r1.append(r0)     // Catch: java.lang.Throwable -> Ld6
            r1.append(r4)     // Catch: java.lang.Throwable -> Ld6
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Throwable -> Ld6
            r2.<init>(r0)     // Catch: java.lang.Throwable -> Ld6
            throw r2     // Catch: java.lang.Throwable -> Ld6
        Ld6:
            r0 = move-exception
            monitor-exit(r3)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.annie.Annie.LJIIIZ(java.lang.Class, java.lang.String):X.02Xl");
    }

    @JvmStatic
    public static final <T extends InterfaceC646602Xl> void LJIIL(Class<? extends InterfaceC646602Xl> clazz, T obj, String bizKey) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Intrinsics.checkNotNullParameter(obj, "obj");
        Intrinsics.checkNotNullParameter(bizKey, "bizKey");
        AnnieNGServiceCenter.LIZ.LJ(clazz, obj, bizKey);
    }

    @JvmStatic
    public static final C1538350q1e LJIIZILJ(Context context, Uri uri, String bizKey) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(bizKey, "bizKey");
        return new C1538350q1e(context, uri, bizKey);
    }

    public static HybridCard LIZLLL(Context context, Uri uri, C1538790q2M c1538790q2M, Bundle bundle) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("match new annie card schema is: ");
        sb.append(uri);
        C1484260ocP.LIZLLL("BulletMixSwitch", StringBuilderCache.release(sb), false);
        AnnieBusinessUtil.INSTANCE.initBulletSDK(context, uri, "card");
        HybridCard hybridCardLJJ = ((InterfaceC1483320oat) LJIIIZ(InterfaceC1483320oat.class, "host")).LJJ(context, uri, c1538790q2M, LJII(bundle));
        if (hybridCardLJJ == null) {
            AnnieBusinessUtil.LIZIZ("Card", true, "newAnnie hybridCard is null", uri, null);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("fallback old annie card schema is: ");
            sb2.append(uri);
            C1484260ocP.LIZLLL("BulletMixSwitch", StringBuilderCache.release(sb2), false);
            return LJ(context, uri, c1538790q2M, bundle);
        }
        return hybridCardLJJ;
    }

    public static HybridFragment LJFF(Context context, Uri uri, C1538790q2M c1538790q2M, Bundle bundle) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("match new annie fragment schema is: ");
        sb.append(uri);
        C1484260ocP.LIZLLL("BulletMixSwitch", StringBuilderCache.release(sb), false);
        AnnieBusinessUtil.INSTANCE.initBulletSDK(context, uri, "fullscreen");
        HybridFragment hybridFragmentLJJJLZIJ = ((InterfaceC1483320oat) LJIIIZ(InterfaceC1483320oat.class, "host")).LJJJLZIJ(context, uri, c1538790q2M, LJII(bundle));
        if (hybridFragmentLJJJLZIJ == null) {
            AnnieBusinessUtil.LIZIZ("Fullscreen", true, "newAnnie hybridFragment is null", uri, null);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("fallback old annie fragment schema is: ");
            sb2.append(uri);
            C1484260ocP.LIZLLL("BulletMixSwitch", StringBuilderCache.release(sb2), false);
            return LJI(context, uri, c1538790q2M, bundle);
        }
        return hybridFragmentLJJJLZIJ;
    }

    public static HybridDialog LJIILL(Context context, Uri uri, C1538790q2M c1538790q2M, Bundle bundle) throws Exception {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("match new annie dialog schema is: ");
        sb.append(uri);
        C1484260ocP.LIZLLL("BulletMixSwitch", StringBuilderCache.release(sb), false);
        AnnieBusinessUtil.INSTANCE.initBulletSDK(context, uri, "popup");
        HybridDialog hybridDialogLJJJJJL = ((InterfaceC1483320oat) LJIIIZ(InterfaceC1483320oat.class, "host")).LJJJJJL(context, uri, c1538790q2M, LJII(bundle));
        if (hybridDialogLJJJJJL == null) {
            AnnieBusinessUtil.LIZIZ("Popup", true, "newAnnie hybridDialog is null", uri, null);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("fallback old annie dialog schema is: ");
            sb2.append(uri);
            C1484260ocP.LIZLLL("BulletMixSwitch", StringBuilderCache.release(sb2), false);
            hybridDialogLJJJJJL = LJIILLIIL(context, uri, c1538790q2M, bundle);
            if (hybridDialogLJJJJJL == null) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("fallback old annie dialog error schema is: ");
                sb3.append(uri);
                C1484260ocP.LIZLLL("BulletMixSwitch", StringBuilderCache.release(sb3), false);
                AnnieBusinessUtil.LIZIZ("Popup", false, "fallback hybridDialog is null", uri, null);
            }
        }
        return hybridDialogLJJJJJL;
    }

    @Deprecated(message = "直播业务专用，其他请使用Annie.with(context, uri, bizKey).bundle().commonLifecycle().createCard()的方式创建", replaceWith = @ReplaceWith(expression = "Annie.with(context, uri, bizKey).bundle().commonLifecycle().createCard()", imports = {"com.bytedance.android.annie.Annie"}))
    @JvmStatic
    public static final HybridCard LIZJ(Context context, Uri schemaRawUri, CommonLifecycle commonLifecycle, Bundle bundle) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(schemaRawUri, "schemaRawUri");
        LIZ.getClass();
        Uri uriLJIILIIL = LJIILIIL(schemaRawUri);
        boolean zIsNewAnnie = AnnieBusinessUtil.isNewAnnie(context, uriLJIILIIL, BulletMixSwitch.ContainerType.CARD);
        C1538790q2M c1538790q2M = new C1538790q2M(commonLifecycle);
        int i = 0;
        if (bundle != null) {
            try {
                i = bundle.getInt("isPrerender", 0);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.ann.ann5", "ghycar", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
        }
        if (zIsNewAnnie) {
            if (i == 1) {
                objCreateFailure = null;
            } else {
                objCreateFailure = LIZLLL(context, uriLJIILIIL, c1538790q2M, bundle);
            }
        } else {
            objCreateFailure = LJ(context, uriLJIILIIL, c1538790q2M, bundle);
        }
        Result.m1866constructorimpl(objCreateFailure);
        if (Result.m1873isSuccessimpl(objCreateFailure)) {
            return (HybridCard) objCreateFailure;
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            try {
                LIZIZ(thM1869exceptionOrNullimpl, c1538790q2M);
                if (zIsNewAnnie) {
                    ((IAnnieBusinessLatchService) LJIIIZ(IAnnieBusinessLatchService.class, "host")).LJJJJZ(uriLJIILIIL);
                } else {
                    ((ILatchService) LJIIIZ(ILatchService.class, "host")).LJJZ(uriLJIILIIL);
                }
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.b.a.ann.ann5", "ghycar", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th2));
            }
            AnnieBusinessUtil annieBusinessUtil = AnnieBusinessUtil.INSTANCE;
            String message = thM1869exceptionOrNullimpl.getMessage();
            if (message == null) {
                message = "unknown";
            }
            annieBusinessUtil.getClass();
            AnnieBusinessUtil.LIZIZ("Card", zIsNewAnnie, message, uriLJIILIIL, thM1869exceptionOrNullimpl);
            return null;
        }
        AnnieBusinessUtil.INSTANCE.getClass();
        AnnieBusinessUtil.LIZIZ("Card", zIsNewAnnie, "hybridCard is null", uriLJIILIIL, null);
        return null;
    }

    public static AnnieCard LJ(final Context context, final Uri uri, C1538790q2M c1538790q2M, Bundle bundle) {
        final C1538380q1h c1538380q1hLJIIJ = LJIIJ(context, uri, c1538790q2M, bundle, AnnieViewType.CARD);
        C1538420q1l c1538420q1l = c1538380q1hLJIIJ.LIZLLL;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("match old annie card schema is: ");
        sb.append(uri);
        c1538420q1l.LJFF("BulletMixSwitch", "init", StringBuilderCache.release(sb));
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        String host = uri.getHost();
        if (host != null && StringsKt__StringsKt.contains$default((CharSequence) host, (CharSequence) "webcast_redirect", false, 2, (Object) null)) {
            InterfaceC1538840q2R commonLifecycle = c1538380q1hLJIIJ.getCommonLifecycle();
            if (commonLifecycle != null) {
                commonLifecycle.onPrepareInitDataEnd();
            }
            InterfaceC1538840q2R commonLifecycle2 = c1538380q1hLJIIJ.getCommonLifecycle();
            if (commonLifecycle2 != null) {
                commonLifecycle2.onContainerInitStart();
            }
            final AnnieCard annieCard = new AnnieCard(context, null, c1538380q1hLJIIJ);
            final String queryParameter = uri.getQueryParameter("error_page_theme");
            if (queryParameter == null) {
                queryParameter = "default";
            }
            final boolean z = !Intrinsics.areEqual(queryParameter, "default");
            Bundle bundle2 = c1538380q1hLJIIJ.getBundle();
            if (bundle2 != null) {
                bundle2.putLong("resolve_short_link_start", System.currentTimeMillis());
            }
            ((InterfaceC1484020oc1) LJIIIZ(InterfaceC1484020oc1.class, c1538380q1hLJIIJ.getBizKey())).LJIILL(uri.toString(), new InterfaceC1483040oaR() { // from class: X.0ogY
                @Override // X.InterfaceC1483040oaR
                public final void onSuccess(String str) {
                    Bundle bundle3 = c1538380q1hLJIIJ.getBundle();
                    if (bundle3 != null) {
                        bundle3.putLong("resolve_short_link_end", System.currentTimeMillis());
                    }
                    if (annieCard.getMReleasedFlag()) {
                        C1538420q1l c1538420q1l2 = c1538380q1hLJIIJ.LIZLLL;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(annieCard);
                        sb2.append(" has released during the redirection of ");
                        sb2.append(uri);
                        sb2.append(", resulting in onSuccess() directly return!");
                        c1538420q1l2.LJ("AnnieInner", StringBuilderCache.release(sb2));
                        return;
                    }
                    if (!ThreadUtils.LIZIZ()) {
                        C1538420q1l c1538420q1l3 = c1538380q1hLJIIJ.LIZLLL;
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append(uri);
                        sb3.append(" redirection is returned on sub thread!");
                        c1538420q1l3.LJ("AnnieInner", StringBuilderCache.release(sb3));
                    }
                    if (str != null && str.length() != 0) {
                        Uri longSchemeUri = Uri.parse(str);
                        Annie annie = Annie.LIZ;
                        Context context2 = context;
                        C1538380q1h c1538380q1h = c1538380q1hLJIIJ;
                        Intrinsics.checkNotNullExpressionValue(longSchemeUri, "longSchemeUri");
                        String queryParameter2 = longSchemeUri.getQueryParameter("url");
                        annie.getClass();
                        Annie.LJIIJJI(context2, c1538380q1h, longSchemeUri, queryParameter2, 0L);
                        annieCard.onRedirectSuccess(str);
                        return;
                    }
                    if (z) {
                        annieCard.showErrorPage(new ALambdaS555S0200000_30(uri, this, 0), queryParameter);
                    }
                    InterfaceC1538840q2R commonLifecycle3 = c1538380q1hLJIIJ.getCommonLifecycle();
                    if (commonLifecycle3 == null) {
                        return;
                    }
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append(uri);
                    sb4.append(" is redirected to null");
                    commonLifecycle3.onContainerError(null, 300, StringBuilderCache.release(sb4));
                }

                @Override // X.InterfaceC1483040oaR
                public final void onFail(int i, String str) {
                    Bundle bundle3 = c1538380q1hLJIIJ.getBundle();
                    if (bundle3 != null) {
                        bundle3.putLong("resolve_short_link_end", System.currentTimeMillis());
                    }
                    if (z) {
                        annieCard.showErrorPage(new ALambdaS555S0200000_30(uri, this, 0), queryParameter);
                    }
                    C1538420q1l c1538420q1l2 = c1538380q1hLJIIJ.LIZLLL;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("Scheme redirect failed for uri: ");
                    sb2.append(uri);
                    sb2.append(" with error code: ");
                    sb2.append(i);
                    sb2.append(" and error msg: ");
                    sb2.append(str);
                    c1538420q1l2.LIZ("AnnieInner", StringBuilderCache.release(sb2));
                    InterfaceC1538840q2R commonLifecycle3 = c1538380q1hLJIIJ.getCommonLifecycle();
                    if (commonLifecycle3 != null) {
                        if (str == null) {
                            str = "container redirect fail";
                        }
                        commonLifecycle3.onContainerError(null, 300, str);
                    }
                }
            });
            return annieCard;
        }
        CardParamVoNew cardParamVoNewLIZ = C1538310q1a.LIZ(uri, c1538380q1hLJIIJ.getBundle());
        C1538420q1l c1538420q1l2 = c1538380q1hLJIIJ.LIZLLL;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("scheme parsed done: ");
        sb2.append(cardParamVoNewLIZ);
        c1538420q1l2.LJFF("AnnieInner", "schema_parse", StringBuilderCache.release(sb2));
        InterfaceC1538840q2R commonLifecycle3 = c1538380q1hLJIIJ.getCommonLifecycle();
        if (commonLifecycle3 != null) {
            commonLifecycle3.onPrepareInitDataEnd();
        }
        InterfaceC1538840q2R commonLifecycle4 = c1538380q1hLJIIJ.getCommonLifecycle();
        if (commonLifecycle4 != null) {
            commonLifecycle4.onContainerInitStart();
        }
        C1GBA c1gba = C1538120q1H.LIZ;
        C1538120q1H.LIZIZ(cardParamVoNewLIZ.LJIIJ(), cardParamVoNewLIZ.getUrl(), cardParamVoNewLIZ.LJIIIIZZ(), c1538380q1hLJIIJ);
        return new AnnieCard(context, cardParamVoNewLIZ, c1538380q1hLJIIJ);
    }

    @Deprecated(message = "直播业务专用，其他请使用Annie.with(context, uri, bizKey).bundle().commonLifecycle().createPopup()的方式创建", replaceWith = @ReplaceWith(expression = "Annie.with(context, uri, bizKey).bundle().commonLifecycle().createPopup()", imports = {"com.bytedance.android.annie.Annie"}))
    @JvmStatic
    public static final HybridDialog LJIILJJIL(Context context, Uri schemaRawUri, CommonLifecycle commonLifecycle, Bundle bundle) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(schemaRawUri, "schemaRawUri");
        LIZ.getClass();
        Uri uriLJIILIIL = LJIILIIL(schemaRawUri);
        boolean zIsNewAnnie = AnnieBusinessUtil.isNewAnnie(context, uriLJIILIIL, BulletMixSwitch.ContainerType.POPUP);
        C1538790q2M c1538790q2M = new C1538790q2M(commonLifecycle);
        try {
            if (!zIsNewAnnie) {
                objCreateFailure = LJIILLIIL(context, uriLJIILIIL, c1538790q2M, bundle);
                if (objCreateFailure == null) {
                    AnnieBusinessUtil.INSTANCE.getClass();
                    AnnieBusinessUtil.LIZIZ("Popup", false, "oldAnnie hybridDialog is null", uriLJIILIIL, null);
                }
            } else {
                objCreateFailure = LJIILL(context, uriLJIILIIL, c1538790q2M, bundle);
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.ann.ann5", "shydi", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1873isSuccessimpl(objCreateFailure)) {
            return (HybridDialog) objCreateFailure;
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            try {
                LIZIZ(thM1869exceptionOrNullimpl, c1538790q2M);
                if (zIsNewAnnie) {
                    ((IAnnieBusinessLatchService) LJIIIZ(IAnnieBusinessLatchService.class, "host")).LJJJJZ(uriLJIILIIL);
                } else {
                    ((ILatchService) LJIIIZ(ILatchService.class, "host")).LJJZ(uriLJIILIIL);
                }
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.b.a.ann.ann5", "shydi", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th2));
            }
            AnnieBusinessUtil annieBusinessUtil = AnnieBusinessUtil.INSTANCE;
            String message = thM1869exceptionOrNullimpl.getMessage();
            if (message == null) {
                message = "unknown";
            }
            annieBusinessUtil.getClass();
            AnnieBusinessUtil.LIZIZ("Popup", zIsNewAnnie, message, uriLJIILIIL, thM1869exceptionOrNullimpl);
            return null;
        }
        AnnieBusinessUtil.INSTANCE.getClass();
        AnnieBusinessUtil.LIZIZ("Popup", zIsNewAnnie, "hybridDialog is null", uriLJIILIIL, null);
        return null;
    }

    public static AnnieFragment LJI(Context context, Uri uri, C1538790q2M c1538790q2M, Bundle bundle) {
        C1538380q1h c1538380q1hLJIIJ = LJIIJ(context, uri, c1538790q2M, bundle, AnnieViewType.FULLSCREEN);
        C1538420q1l c1538420q1l = c1538380q1hLJIIJ.LIZLLL;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("match old annie fragment schema is: ");
        sb.append(uri);
        c1538420q1l.LJFF("BulletMixSwitch", "init", StringBuilderCache.release(sb));
        Intrinsics.checkNotNullParameter(uri, "uri");
        Bundle bundle2 = new Bundle();
        Bundle bundle3 = c1538380q1hLJIIJ.getBundle();
        HybridTypeNew hybridTypeNewLIZIZ = C1538310q1a.LIZIZ(uri);
        String queryParameter = uri.getQueryParameter("url");
        C1538530q1w c1538530q1w = new C1538530q1w(queryParameter, uri, bundle3, hybridTypeNewLIZIZ, new C18DA(queryParameter, uri, bundle3));
        FragmentParamVoNew fragmentParamVoNew = new FragmentParamVoNew(false, BaseHybridParamVoNew.HybridType.H5, true, "", false, false, false, false, false, false, false, "", "", "", -1, true, false, true, 0, false, false, "", "", false, -1, false, false, "", false, 0.0f, "", "", "", false);
        fragmentParamVoNew.LJIIZILJ(c1538530q1w);
        Boolean bool = Boolean.TRUE;
        C1538550q1y.LIZLLL(fragmentParamVoNew, bool, "is_fullScreen");
        if (bundle3 != null && bundle3.getBoolean("create_by_router")) {
            C1538550q1y.LIZLLL(fragmentParamVoNew, bool, "is_real_full_screen");
        }
        if (fragmentParamVoNew.LL()) {
            String strLJZL = fragmentParamVoNew.LJZL();
            C1482800oa3.LIZIZ().getClass();
            C1538550q1y.LIZLLL(fragmentParamVoNew, C1538720q2F.LIZIZ(strLJZL, C1482780oa1.LIZ.LJIIJ), "status_bar_color");
            String strLJZI = fragmentParamVoNew.LJZI();
            C1482800oa3.LIZIZ().getClass();
            C1538550q1y.LIZLLL(fragmentParamVoNew, C1538720q2F.LIZIZ(strLJZI, !r5.LJIIJ), "status_bar_bg_color");
        }
        C1538550q1y.LIZLLL(fragmentParamVoNew, PageType.FULLSCREEN, "page_type");
        if (fragmentParamVoNew.LIZ()) {
            AnnieFragmentManager.LIZ(fragmentParamVoNew.LJIIIZ(), 4, true);
        }
        C1GBA c1gba = C1538120q1H.LIZ;
        C1538120q1H.LIZIZ(fragmentParamVoNew.LJIIJ(), fragmentParamVoNew.getUrl(), fragmentParamVoNew.LJIIIIZZ(), c1538380q1hLJIIJ);
        C1538420q1l c1538420q1l2 = c1538380q1hLJIIJ.LIZLLL;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("scheme parsed done: ");
        sb2.append(fragmentParamVoNew.toString());
        c1538420q1l2.LJFF("AnnieInner", "schema_parse", StringBuilderCache.release(sb2));
        bundle2.putParcelable("hybrid_common_vo_new", fragmentParamVoNew);
        InterfaceC1538840q2R commonLifecycle = c1538380q1hLJIIJ.getCommonLifecycle();
        if (commonLifecycle != null) {
            commonLifecycle.onPrepareInitDataEnd();
        }
        InterfaceC1538840q2R commonLifecycle2 = c1538380q1hLJIIJ.getCommonLifecycle();
        if (commonLifecycle2 != null) {
            commonLifecycle2.onContainerInitStart();
        }
        String bizKey = c1538380q1hLJIIJ.getBizKey();
        Intrinsics.checkNotNullParameter(bizKey, "bizKey");
        AnnieFragment annieFragmentLJIJJLI = ((InterfaceC1538370q1g) LJIIIZ(InterfaceC1538370q1g.class, bizKey)).LJIJJLI();
        if (annieFragmentLJIJJLI == null) {
            annieFragmentLJIJJLI = new AnnieFragment();
        }
        annieFragmentLJIJJLI.setAnnieContext(c1538380q1hLJIIJ);
        annieFragmentLJIJJLI.setArguments(bundle2);
        return annieFragmentLJIJJLI;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:32:0x01d4  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x01de  */
    /* JADX WARN: Type inference failed for: r1v42, types: [X.0q1b, android.app.Application$ActivityLifecycleCallbacks] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.bytedance.android.annie.container.dialog.AnnieDialog LJIILLIIL(android.content.Context r60, android.net.Uri r61, X.C1538790q2M r62, android.os.Bundle r63) throws java.lang.Exception {
        /*
            Method dump skipped, instructions count: 795
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.annie.Annie.LJIILLIIL(android.content.Context, android.net.Uri, X.0q2M, android.os.Bundle):com.bytedance.android.annie.container.dialog.AnnieDialog");
    }

    public static C1538380q1h LJIIJ(Context context, Uri uri, CommonLifecycle commonLifecycle, Bundle bundle, AnnieViewType annieViewType) {
        long j;
        int i;
        Bundle bundleLJII = LJII(bundle);
        String queryParameter = uri.getQueryParameter("url");
        C1538380q1h c1538380q1h = new C1538380q1h(commonLifecycle, bundleLJII, ((ILatchService) LJIIIZ(ILatchService.class, "host")).LJIIJJI(uri), 16);
        c1538380q1h.setUrl(queryParameter);
        c1538380q1h.setViewType(annieViewType);
        if (annieViewType == AnnieViewType.CARD) {
            c1538380q1h.setAnnieIsCard(1);
            if (bundle != null) {
                i = bundle.getInt("isPrerender", 0);
            } else {
                i = 0;
            }
            c1538380q1h.setAnnieIsPreRender(i);
        } else {
            c1538380q1h.setAnnieIsCard(0);
        }
        String string = uri.toString();
        Intrinsics.checkNotNullExpressionValue(string, "uri.toString()");
        Bundle bundle2 = c1538380q1h.getBundle();
        if (bundle2 != null) {
            bundle2.putString("url", string);
        }
        InterfaceC1538840q2R commonLifecycle2 = c1538380q1h.getCommonLifecycle();
        if (commonLifecycle2 != null) {
            commonLifecycle2.onInit(c1538380q1h);
        }
        InterfaceC1538840q2R commonLifecycle3 = c1538380q1h.getCommonLifecycle();
        if (commonLifecycle3 != null) {
            commonLifecycle3.onBeforeOpenContainer();
        }
        InterfaceC1538840q2R commonLifecycle4 = c1538380q1h.getCommonLifecycle();
        if (commonLifecycle4 != null) {
            String queryParameter2 = uri.getQueryParameter("fallback_url");
            if (queryParameter2 == null) {
                queryParameter2 = "";
            }
            commonLifecycle4.onPrepareInitDataStart(string, queryParameter2, false);
        }
        if (!Intrinsics.areEqual(uri.getHost(), "webcast_redirect")) {
            Annie annie = LIZ;
            if (bundle != null) {
                j = bundle.getLong("open_time");
            } else {
                j = 0;
            }
            annie.getClass();
            LJIIJJI(context, c1538380q1h, uri, queryParameter, j);
        }
        return c1538380q1h;
    }

    /* JADX WARN: Removed duplicated region for block: B:122:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0143  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJIIJJI(android.content.Context r27, final X.C1538380q1h r28, final android.net.Uri r29, final java.lang.String r30, long r31) {
        /*
            Method dump skipped, instructions count: 636
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.annie.Annie.LJIIJJI(android.content.Context, X.0q1h, android.net.Uri, java.lang.String, long):void");
    }

    @JvmStatic
    public static final void prerenderWithSchema(final Context context, final String schema, final String bizKey, final int i, PrerenderParamModel.Strategy strategy, final OnPrerenderCallBack onPrerenderCallBack) {
        PrerenderConfig mPrerenderConfig;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(bizKey, "bizKey");
        Intrinsics.checkNotNullParameter(strategy, "strategy");
        AnnieBizConfig annieBizConfig = C1482800oa3.LIZJ.get(bizKey);
        if (annieBizConfig != null && (mPrerenderConfig = annieBizConfig.getMPrerenderConfig()) != null && !mPrerenderConfig.LIZIZ) {
            if (onPrerenderCallBack != null) {
                onPrerenderCallBack.onFailed(schema, "本地未开启预渲染功能");
                return;
            }
            return;
        }
        if (!(context instanceof Activity)) {
            if (onPrerenderCallBack == null) {
                return;
            }
            onPrerenderCallBack.onFailed(schema, "需要activity类型的context参数");
            return;
        }
        Uri uri = Uri.parse(schema);
        String queryParameter = uri.getQueryParameter("url");
        if (queryParameter != null && queryParameter.length() != 0) {
            String queryParameter2 = uri.getQueryParameter("prerender_cache_key");
            if (queryParameter2 != null && queryParameter2.length() != 0) {
                if (strategy == PrerenderParamModel.Strategy.Immediately) {
                    C1538730q2G.LIZ(context, schema, bizKey, i, onPrerenderCallBack);
                    return;
                } else {
                    Looper.myQueue().addIdleHandler(new MessageQueue.IdleHandler() { // from class: X.0q1f
                        @Override // android.os.MessageQueue.IdleHandler
                        public final boolean queueIdle() {
                            C1538730q2G.LIZ(context, schema, bizKey, i, onPrerenderCallBack);
                            return false;
                        }
                    });
                    return;
                }
            }
            if (onPrerenderCallBack == null) {
                return;
            }
            onPrerenderCallBack.onFailed(schema, "prerenderCacheKey.isNullOrEmpty");
            return;
        }
        if (onPrerenderCallBack == null) {
            return;
        }
        onPrerenderCallBack.onFailed(schema, "url.isNullOrEmpty");
    }
}
