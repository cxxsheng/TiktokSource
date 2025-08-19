package X;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.bytedance.android.annie.Annie;
import com.bytedance.android.annie.api.card.HybridCard;
import com.bytedance.android.annie.api.card.IHybridComponent;
import com.bytedance.android.annie.api.container.HybridDialog;
import com.bytedance.android.annie.api.container.HybridFragment;
import com.bytedance.android.annie.api.param.AnnieViewType;
import com.bytedance.android.annie.business.container.AnnieXLiveCard;
import com.bytedance.android.annie.business.container.AnnieXLiveDialog;
import com.bytedance.android.annie.business.container.AnnieXLiveFragment;
import com.bytedance.android.annie.param.AnnieXLiveContext;
import com.bytedance.android.annie.scheme.vo.refactor.PageType;
import com.bytedance.android.annie.service.setting.AnnieConfigSettingKeys;
import com.bytedance.android.anniex.assemble.AnnieX;
import com.bytedance.android.anniex.base.container.IContainer;
import com.bytedance.android.anniex.lite.base.ILitePageService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.base.utils.logger.HybridLogger;
import com.bytedance.ies.bullet.base.utils.logger.LoggerContext;
import com.bytedance.ies.bullet.service.base.IConditionCallKt;
import com.bytedance.ies.bullet.service.base.api.IServiceContextKt;
import com.bytedance.ies.bullet.service.base.api.UIShowConfig;
import com.bytedance.ies.bullet.service.base.utils.KitType;
import com.bytedance.ies.bullet.service.monitor.ContainerStandardMonitorWrapper;
import com.bytedance.ies.bullet.service.schema.utils.SchemaUtilsKt;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pxx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1536060pxx implements InterfaceC1483320oat {
    public C1536070pxy LIZ;
    public volatile boolean LIZIZ;
    public AnnieXLiveContext LIZJ;
    public AnnieXLiveDialog LIZLLL;

    @Override // X.InterfaceC1483320oat
    public final void init() {
    }

    public static void LLIIZ(Uri uri, Bundle bundle) {
        if (Intrinsics.areEqual(uri.getQueryParameter("ec_tabkit_container"), ProfileManager.VERSION)) {
            bundle.putString("annie_x_inner_bundle_schema", uri.buildUpon().appendQueryParameter("anniex_kitview_create_opt", ProfileManager.VERSION).build().toString());
        } else {
            bundle.putString("annie_x_inner_bundle_schema", uri.toString());
        }
    }

    public static FragmentActivity LLIL(Context context, AnnieXLiveContext annieXLiveContext) {
        if (context instanceof FragmentActivity) {
            return (FragmentActivity) context;
        }
        if (context instanceof ContextWrapper) {
            Context baseContext = ((ContextWrapper) context).getBaseContext();
            Intrinsics.checkNotNullExpressionValue(baseContext, "wrapper.baseContext");
            return LLIL(baseContext, annieXLiveContext);
        }
        C0XNP.LIZIZ(HybridLogger.INSTANCE, "AnnieBusinessService", "get context error, context is not excepted type or null", annieXLiveContext);
        return null;
    }

    @Override // X.InterfaceC1483320oat
    public final HybridCard LJJ(Context context, Uri rawUri, InterfaceC1538840q2R interfaceC1538840q2R, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(rawUri, "rawUri");
        LLIIZ(rawUri, bundle);
        bundle.putString("annie_x_inner_container_type", PageType.CARD.getPageType());
        bundle.putBoolean("show_loading", false);
        AnnieXLiveContext annieXLiveContextLLILII = LLILII(context, rawUri, interfaceC1538840q2R, bundle, AnnieViewType.CARD);
        interfaceC1538840q2R.onPrepareInitDataEnd();
        interfaceC1538840q2R.onContainerInitStart();
        HybridLogger hybridLogger = HybridLogger.INSTANCE;
        Map<String, ? extends Object> mapMapOf = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("url", rawUri.toString()));
        LoggerContext loggerContext = new LoggerContext();
        loggerContext.pushStage("session_id", annieXLiveContextLLILII.getUuid());
        hybridLogger.i("AnnieBusinessService", "container_init_start", mapMapOf, loggerContext);
        return new AnnieXLiveCard(context, annieXLiveContextLLILII);
    }

    @Override // X.InterfaceC1483320oat
    public final HybridFragment LJJJLZIJ(Context context, Uri rawUri, InterfaceC1538840q2R interfaceC1538840q2R, Bundle bundle) throws Throwable {
        AnnieXLiveFragment annieXLiveFragment;
        Intrinsics.checkNotNullParameter(rawUri, "rawUri");
        LLIIZ(rawUri, bundle);
        AnnieXLiveContext annieXLiveContextLLILII = LLILII(context, rawUri, interfaceC1538840q2R, bundle, AnnieViewType.FULLSCREEN);
        interfaceC1538840q2R.onPrepareInitDataEnd();
        interfaceC1538840q2R.onContainerInitStart();
        if (Intrinsics.areEqual(ProfileManager.VERSION, rawUri.getQueryParameter("is_cj_biz"))) {
            ((InterfaceC1483300oar) Annie.LJIIIZ(InterfaceC1483300oar.class, annieXLiveContextLLILII.getBizKey())).LJLI(context, rawUri);
        }
        HybridLogger hybridLogger = HybridLogger.INSTANCE;
        Map<String, ? extends Object> mapMapOf = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("url", rawUri.toString()));
        LoggerContext loggerContext = new LoggerContext();
        loggerContext.pushStage("session_id", annieXLiveContextLLILII.getUuid());
        hybridLogger.i("AnnieBusinessService", "container_init_start", mapMapOf, loggerContext);
        HybridFragment hybridFragmentLLIFFJFJJ = ((InterfaceC1538370q1g) Annie.LJIIIZ(InterfaceC1538370q1g.class, "webcast")).LLIFFJFJJ();
        if (!(hybridFragmentLLIFFJFJJ instanceof AnnieXLiveFragment) || (annieXLiveFragment = (AnnieXLiveFragment) hybridFragmentLLIFFJFJJ) == null) {
            annieXLiveFragment = new AnnieXLiveFragment();
        }
        annieXLiveFragment.setAnnieXLiveContext(annieXLiveContextLLILII);
        annieXLiveFragment.setArguments(bundle);
        return annieXLiveFragment;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v24, types: [X.0pxy, android.app.Application$ActivityLifecycleCallbacks] */
    @Override // X.InterfaceC1483320oat
    public final HybridDialog LJJJJJL(Context context, Uri rawUri, InterfaceC1538840q2R interfaceC1538840q2R, Bundle bundle) throws Throwable {
        FragmentManager supportFragmentManager;
        Application application;
        Activity activity;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(rawUri, "rawUri");
        LLIIZ(rawUri, bundle);
        bundle.putString("annie_x_inner_container_type", PageType.POPUP.getPageType());
        AnnieXLiveContext annieXLiveContextLLILII = LLILII(context, rawUri, interfaceC1538840q2R, bundle, AnnieViewType.POPUP);
        interfaceC1538840q2R.onPrepareInitDataEnd();
        interfaceC1538840q2R.onContainerInitStart();
        HybridLogger hybridLogger = HybridLogger.INSTANCE;
        Map<String, ? extends Object> mapMapOf = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("url", rawUri.toString()));
        LoggerContext loggerContext = new LoggerContext();
        loggerContext.pushStage("session_id", annieXLiveContextLLILII.getUuid());
        hybridLogger.i("AnnieBusinessService", "container_init_start", mapMapOf, loggerContext);
        AnnieXLiveDialog annieXLiveDialog = new AnnieXLiveDialog();
        annieXLiveDialog.setAnnieXLiveContext(annieXLiveContextLLILII);
        annieXLiveDialog.setArguments(bundle);
        Boolean boolLIZ = AnnieConfigSettingKeys.ANNIE_ALLOW_POPUP_DELAY_OPEN.LIZ();
        Intrinsics.checkNotNullExpressionValue(boolLIZ, "ANNIE_ALLOW_POPUP_DELAY_OPEN.value");
        if (boolLIZ.booleanValue() && (Intrinsics.areEqual(rawUri.getQueryParameter("delay_open"), ProfileManager.VERSION) || ((context instanceof Activity) && (activity = (Activity) context) != null && activity.isFinishing()))) {
            C0XNP.LIZIZ(hybridLogger, "AnnieBusinessService", "popup scheme delay open", annieXLiveContextLLILII);
            Context applicationContext = context.getApplicationContext();
            if (!(applicationContext instanceof Application) || (application = (Application) applicationContext) == 0) {
                return null;
            }
            this.LIZIZ = true;
            this.LIZJ = annieXLiveContextLLILII;
            this.LIZLLL = annieXLiveDialog;
            if (this.LIZ == null) {
                ?? r0 = new Application.ActivityLifecycleCallbacks() { // from class: X.0pxy
                    @Override // android.app.Application.ActivityLifecycleCallbacks
                    public final void onActivityCreated(Activity activity2, Bundle bundle2) {
                        Intrinsics.checkNotNullParameter(activity2, "activity");
                    }

                    @Override // android.app.Application.ActivityLifecycleCallbacks
                    public final void onActivityDestroyed(Activity activity2) {
                        Intrinsics.checkNotNullParameter(activity2, "activity");
                    }

                    @Override // android.app.Application.ActivityLifecycleCallbacks
                    public final void onActivityPaused(Activity activity2) {
                        Intrinsics.checkNotNullParameter(activity2, "activity");
                    }

                    @Override // android.app.Application.ActivityLifecycleCallbacks
                    public final void onActivitySaveInstanceState(Activity activity2, Bundle savedInstanceState) {
                        Intrinsics.checkNotNullParameter(activity2, "activity");
                        Intrinsics.checkNotNullParameter(savedInstanceState, "savedInstanceState");
                    }

                    @Override // android.app.Application.ActivityLifecycleCallbacks
                    public final void onActivityStarted(Activity activity2) {
                        Intrinsics.checkNotNullParameter(activity2, "activity");
                    }

                    @Override // android.app.Application.ActivityLifecycleCallbacks
                    public final void onActivityStopped(Activity activity2) {
                        Intrinsics.checkNotNullParameter(activity2, "activity");
                    }

                    @Override // android.app.Application.ActivityLifecycleCallbacks
                    public final void onActivityResumed(Activity activity2) {
                        FragmentManager supportFragmentManager2;
                        C1536060pxx c1536060pxx;
                        AnnieXLiveDialog annieXLiveDialog2;
                        String queryParameter;
                        Uri uri;
                        Intrinsics.checkNotNullParameter(activity2, "activity");
                        if (this.a.LIZIZ) {
                            FragmentActivity fragmentActivityLLIL = C1536060pxx.LLIL(activity2, this.a.LIZJ);
                            if (fragmentActivityLLIL != null && (supportFragmentManager2 = fragmentActivityLLIL.getSupportFragmentManager()) != null && (annieXLiveDialog2 = (c1536060pxx = this.a).LIZLLL) != null) {
                                AnnieXLiveContext annieXLiveContext = c1536060pxx.LIZJ;
                                if (annieXLiveContext != null && (uri = annieXLiveContext.getUri()) != null) {
                                    queryParameter = uri.getQueryParameter("allowing_state_loss");
                                } else {
                                    queryParameter = null;
                                }
                                if (Intrinsics.areEqual(queryParameter, ProfileManager.VERSION)) {
                                    FragmentTransaction fragmentTransactionBeginTransaction = supportFragmentManager2.beginTransaction();
                                    fragmentTransactionBeginTransaction.add(annieXLiveDialog2, "AnnieX Live Dialog");
                                    fragmentTransactionBeginTransaction.commitAllowingStateLoss();
                                } else {
                                    annieXLiveDialog2.show(supportFragmentManager2, "AnnieX Live Dialog");
                                }
                            }
                            this.a.LIZIZ = false;
                            C1536060pxx c1536060pxx2 = this.a;
                            c1536060pxx2.LIZJ = null;
                            c1536060pxx2.LIZLLL = null;
                        }
                    }
                };
                this.LIZ = r0;
                application.registerActivityLifecycleCallbacks(r0);
            }
            return annieXLiveDialog;
        }
        FragmentActivity fragmentActivityLLIL = LLIL(context, annieXLiveContextLLILII);
        if (fragmentActivityLLIL == null || (supportFragmentManager = fragmentActivityLLIL.getSupportFragmentManager()) == null) {
            return null;
        }
        if (Intrinsics.areEqual(rawUri.getQueryParameter("allowing_state_loss"), ProfileManager.VERSION)) {
            FragmentTransaction fragmentTransactionBeginTransaction = supportFragmentManager.beginTransaction();
            fragmentTransactionBeginTransaction.add(annieXLiveDialog, "AnnieX Live Dialog");
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        } else {
            annieXLiveDialog.show(supportFragmentManager, "AnnieX Live Dialog");
        }
        if (!annieXLiveDialog.getShowSuccess()) {
            return null;
        }
        return annieXLiveDialog;
    }

    @Override // X.InterfaceC1483320oat
    public final boolean LJLJI(Context context, Uri rawUri, final C1538790q2M c1538790q2M, Bundle bundle) {
        Integer num;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(rawUri, "rawUri");
        String queryParameterSafely = SchemaUtilsKt.getQueryParameterSafely(rawUri, "__bullet_trident_call_id");
        if (queryParameterSafely == null) {
            queryParameterSafely = "";
        }
        String orCreateAnnieXSessionID = IServiceContextKt.getOrCreateAnnieXSessionID(rawUri, bundle);
        String string = bundle.getString("anniex_vid");
        if (IConditionCallKt.enableAnnieXVID() && string != null && string.length() > 0) {
            ContainerStandardMonitorWrapper containerStandardMonitorWrapper = ContainerStandardMonitorWrapper.INSTANCE;
            string.toString();
            containerStandardMonitorWrapper.getClass();
            ContainerStandardMonitorWrapper.LIZ(orCreateAnnieXSessionID, "anniex_live_vid", string);
        }
        bundle.remove("anniex_vid");
        boolean zAreEqual = Intrinsics.areEqual(SchemaUtilsKt.getQueryParameterSafely(rawUri, "type"), "popup");
        AnnieX.INSTANCE.getClass();
        ILitePageService iLitePageService = (ILitePageService) AnnieX.LJI(ILitePageService.class, "webcast");
        if (iLitePageService != null) {
            UIShowConfig uIShowConfig = new UIShowConfig();
            uIShowConfig.setSessionId(orCreateAnnieXSessionID);
            bundle.putString("__x_session_id", orCreateAnnieXSessionID);
            bundle.putString("__x_inner_schema", rawUri.toString());
            if (zAreEqual) {
                bundle.putString("popup_type_opt", SchemaUtilsKt.getQueryParameterSafely(rawUri, "popup_type_opt"));
            } else {
                bundle.putString("page_type_opt", SchemaUtilsKt.getQueryParameterSafely(rawUri, "page_type_opt"));
            }
            uIShowConfig.setBundle(bundle);
            uIShowConfig.setCallId(queryParameterSafely);
            Object obj = bundle.get("bdx_act_request_code");
            if (obj instanceof Integer) {
                num = (Integer) obj;
            } else {
                num = null;
            }
            uIShowConfig.setRequestCode(num);
            uIShowConfig.setAbsAnnieXLifecycle(new AbstractC1535220pwb(c1538790q2M) { // from class: X.0pxz
                public final InterfaceC1538840q2R LIZ;

                {
                    this.LIZ = c1538790q2M;
                }

                @Override // X.AbstractC1535220pwb
                public final void LJII(String schema, IContainer container) {
                    Intrinsics.checkNotNullParameter(schema, "schema");
                    Intrinsics.checkNotNullParameter(container, "container");
                    super.LJII(schema, container);
                    InterfaceC1538840q2R interfaceC1538840q2R = this.LIZ;
                    if (interfaceC1538840q2R != null) {
                        interfaceC1538840q2R.onLoadStart(container.getKitView(), false);
                    }
                }

                @Override // X.AbstractC1535220pwb
                public final void LIZ(String schema, IContainer container) {
                    IHybridComponent.HybridType hybridType;
                    InterfaceC1538840q2R interfaceC1538840q2R;
                    Intrinsics.checkNotNullParameter(schema, "schema");
                    Intrinsics.checkNotNullParameter(container, "container");
                    if (container.getKitType() == KitType.LYNX) {
                        hybridType = IHybridComponent.HybridType.LYNX;
                    } else {
                        hybridType = IHybridComponent.HybridType.H5;
                    }
                    View kitView = container.getKitView();
                    if (kitView != null && (interfaceC1538840q2R = this.LIZ) != null) {
                        interfaceC1538840q2R.onAttachView(kitView, hybridType, container.getViewType());
                    }
                }
            });
            return iLitePageService.LJIILL(context, rawUri, uIShowConfig, "webcast");
        }
        C1527120pjX.LIZ.LIZ(orCreateAnnieXSessionID);
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:130:0x033d  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x035e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.bytedance.android.annie.param.AnnieXLiveContext LLILII(android.content.Context r35, android.net.Uri r36, X.InterfaceC1538840q2R r37, android.os.Bundle r38, com.bytedance.android.annie.api.param.AnnieViewType r39) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 921
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1536060pxx.LLILII(android.content.Context, android.net.Uri, X.0q2R, android.os.Bundle, com.bytedance.android.annie.api.param.AnnieViewType):com.bytedance.android.annie.param.AnnieXLiveContext");
    }
}
