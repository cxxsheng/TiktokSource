package X;

import android.content.Intent;
import android.content.res.Configuration;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.BulletContext;
import com.bytedance.ies.bullet.core.IBulletLifeCycle;
import com.bytedance.ies.bullet.core.common.Scenes;
import com.bytedance.ies.bullet.core.container.IBulletActivityWrapper;
import com.bytedance.ies.bullet.core.container.IBulletContainer;
import com.bytedance.ies.bullet.core.kit.bridge.IEvent;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.BulletLogger;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.service.base.IViewService;
import com.bytedance.ies.bullet.service.base.api.IBulletService;
import com.bytedance.ies.bullet.service.base.api.LogLevel;
import com.bytedance.ies.bullet.service.schema.ISchemaModel;
import com.bytedance.ies.bullet.service.schema.SchemaModelUnion;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.bytedance.ies.uikit.base.AbsFragment;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.bytedance.ug.sdk.luckycat.impl.manager.LuckyCatConfigManager;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.experiment.LocationStateOptAB;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.ug.report.FrameTabReporter;
import com.ss.android.ugc.aweme.utils.LocationStateHelper;
import com.ss.android.ugc.campaign.log.UGAllLinksManager;
import java.util.List;
import java.util.Map;
import kotlin.NotImplementedError;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0g2U, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1154470g2U extends AbsFragment implements IBulletContainer {
    public String c;
    public IBulletContainer d;
    public Uri e;
    public Bundle f;
    public View g;
    public FrameLayout.LayoutParams h;
    public boolean j;
    public boolean k;
    public BulletContainerView l;

    /* renamed from: m, reason: collision with root package name */
    public long f2961m;
    public IViewService n;
    public IBulletActivityWrapper q;
    public boolean o = true;
    public final C1154530g2a p = new IBulletLifeCycle.Base() { // from class: X.0g2a
        @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
        public final void onKitViewCreate(Uri uri, IKitViewService iKitViewService) {
            Intrinsics.checkNotNullParameter(uri, "uri");
            BulletLogger.INSTANCE.printLog("fragment onLoadKitInstanceSuccess", LogLevel.I, "");
        }

        @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
        public final void onLoadStart(Uri uri, IBulletContainer iBulletContainer) {
            Intrinsics.checkNotNullParameter(uri, "uri");
            C1139330fe4.LIZ("task_page_load", "onLoadStart", "TaskPageBulletFragment");
            this.a.f2961m = System.currentTimeMillis();
            BulletLogger.INSTANCE.printLog("fragment onLoadStart", LogLevel.I, "");
            C1154470g2U c1154470g2U = this.a;
            c1154470g2U.d = iBulletContainer;
            BulletContainerView bulletContainerView = c1154470g2U.l;
            if (bulletContainerView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bulletContainerView");
                bulletContainerView = null;
            }
            bulletContainerView.dispatchShowLoading();
            this.a.getClass();
            C1154470g2U c1154470g2U2 = this.a;
            C1144230fly.LIZLLL(0L, "start", "", c1154470g2U2.r, c1154470g2U2.o);
            Map<String, Boolean> map = FrameTabReporter.LIZ;
            FrameTabReporter.LJIILL(63, "start", null, this.a.r, "bullet");
        }

        @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
        public final void onLoadUriSuccess(final Uri uri, IKitViewService iKitViewService) {
            Intrinsics.checkNotNullParameter(uri, "uri");
            C1139330fe4.LIZ("task_page_load", "onLoadUriSuccess", "TaskPageBulletFragment");
            BulletLogger.INSTANCE.printLog("fragment onLoadUriSuccess", LogLevel.I, "");
            BulletContainerView bulletContainerView = this.a.l;
            if (bulletContainerView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bulletContainerView");
                bulletContainerView = null;
            }
            bulletContainerView.dispatchHideLoading();
            long jCurrentTimeMillis = System.currentTimeMillis();
            C1154470g2U c1154470g2U = this.a;
            long j = jCurrentTimeMillis - c1154470g2U.f2961m;
            c1154470g2U.onEvent(new IEvent() { // from class: X.0fWT
                @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
                public final String getName() {
                    return "enterGoldTaskFrom";
                }

                @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
                public final Object getParams() throws JSONException {
                    JSONObject jSONObject = new JSONObject();
                    Uri uri2 = uri;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("send enter from event to FE: ");
                    String queryParameter = uri2.getQueryParameter("enter_from");
                    String str = "";
                    if (queryParameter == null) {
                        queryParameter = "";
                    }
                    sb.append(queryParameter);
                    sb.append(", is treasure show: ");
                    sb.append(C1134470fWE.LIZJ);
                    ALog.d("JsEventHelper", StringBuilderCache.release(sb));
                    String queryParameter2 = uri2.getQueryParameter("enter_from");
                    if (queryParameter2 != null) {
                        str = queryParameter2;
                    }
                    jSONObject.put("enterFrom", str);
                    jSONObject.put("isTreasureShow", C1134470fWE.LIZJ);
                    return jSONObject;
                }
            });
            this.a.getClass();
            C1154470g2U c1154470g2U2 = this.a;
            C1144230fly.LIZLLL(j, "success", "", c1154470g2U2.r, c1154470g2U2.o);
            this.a.o = false;
            FrameTabReporter.LJIILL(63, "success", null, null, null);
            FrameTabReporter.LJI(63, "success", "", "", null);
        }

        @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
        public final void onLoadFail(Uri uri, Throwable e) {
            Intrinsics.checkNotNullParameter(uri, "uri");
            Intrinsics.checkNotNullParameter(e, "e");
            C1139330fe4.LIZJ("task_page_load", "onLoadFail", "TaskPageBulletFragment");
            BulletLogger.INSTANCE.printLog("fragment onLoadFail", LogLevel.I, "");
            C1154470g2U c1154470g2U = this.a;
            c1154470g2U.j = true;
            BulletContainerView bulletContainerView = c1154470g2U.l;
            if (bulletContainerView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bulletContainerView");
                bulletContainerView = null;
            }
            bulletContainerView.dispatchHideLoading();
            long jCurrentTimeMillis = System.currentTimeMillis() - this.a.f2961m;
            String message = e.getMessage();
            C1154470g2U c1154470g2U2 = this.a;
            C1144230fly.LIZLLL(jCurrentTimeMillis, "fail", message, c1154470g2U2.r, c1154470g2U2.o);
            this.a.o = false;
            Map<String, Boolean> map = FrameTabReporter.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("bullet load url : ");
            sb.append(uri);
            sb.append(" failed error msg: ");
            sb.append(e);
            FrameTabReporter.LJIILL(63, "failed", StringBuilderCache.release(sb), null, null);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("bullet load url : ");
            sb2.append(uri);
            sb2.append(" failed error msg: ");
            sb2.append(e);
            FrameTabReporter.LJI(63, "failed", "", "", StringBuilderCache.release(sb2));
        }

        /* JADX WARN: Removed duplicated region for block: B:16:0x0048  */
        @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void onLoadModelSuccess(android.net.Uri r5, com.bytedance.ies.bullet.service.base.IKitViewService r6, com.bytedance.ies.bullet.service.schema.SchemaModelUnion r7) {
            /*
                r4 = this;
                java.lang.String r0 = "uri"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
                java.lang.String r0 = "schemaModelUnion"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
                com.bytedance.ies.bullet.service.base.BulletLogger r3 = com.bytedance.ies.bullet.service.base.BulletLogger.INSTANCE
                java.lang.String r2 = "fragment onLoadModelSuccess"
                com.bytedance.ies.bullet.service.base.api.LogLevel r1 = com.bytedance.ies.bullet.service.base.api.LogLevel.I
                java.lang.String r0 = ""
                r3.printLog(r2, r1, r0)
                X.0g2U r0 = r4.a
                androidx.fragment.app.FragmentActivity r2 = r0.getActivity()
                if (r2 == 0) goto L47
                com.bytedance.ies.bullet.service.schema.ISchemaModel r1 = r7.LIZJ
                boolean r0 = r1 instanceof com.bytedance.ies.bullet.service.schema.model.BDXPageModel
                if (r0 == 0) goto L47
                com.bytedance.ies.bullet.service.sdk.model.BDPageModel r1 = (com.bytedance.ies.bullet.service.sdk.model.BDPageModel) r1
                if (r1 == 0) goto L47
                X.0px6 r0 = r1.getStatusFontMode()
                if (r0 == 0) goto L48
                java.lang.Object r0 = r0.getValue()
                com.bytedance.ies.bullet.service.sdk.param.StatusFontMode r0 = (com.bytedance.ies.bullet.service.sdk.param.StatusFontMode) r0
                if (r0 == 0) goto L48
                int[] r1 = X.C1154550g2c.LIZ
                int r0 = r0.ordinal()
                r0 = r1[r0]
                r1 = 1
                if (r0 != r1) goto L48
            L40:
                android.view.Window r0 = r2.getWindow()
                X.C853490XTk.LIZIZ(r2, r0, r1)
            L47:
                return
            L48:
                r1 = 0
                goto L40
            */
            throw new UnsupportedOperationException("Method not decompiled: X.C1154530g2a.onLoadModelSuccess(android.net.Uri, com.bytedance.ies.bullet.service.base.IKitViewService, com.bytedance.ies.bullet.service.schema.SchemaModelUnion):void");
        }
    };
    public String r = "";

    @Override // com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/goldbooster/taskpage/bullet/TaskPageBulletFragment";
    }

    @Override // com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "TaskPageBulletFragment";
    }

    @Override // com.bytedance.ies.bullet.core.container.IBulletContainer
    public final IBulletActivityWrapper getActivityWrapper() {
        return this.q;
    }

    @Override // com.bytedance.ies.bullet.core.container.IBulletContainer
    public final BulletContext getBulletContext() {
        return IBulletContainer.DefaultImpls.getBulletContext(this);
    }

    @Override // com.bytedance.ies.bullet.service.base.IReleasable, com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod
    public final void release() {
        BulletContainerView bulletContainerView = this.l;
        if (bulletContainerView != null) {
            bulletContainerView.release();
        }
    }

    @Override // com.bytedance.ies.bullet.core.container.IBulletContainer
    public final Uri getCurrentUri() {
        BulletContainerView bulletContainerView = this.l;
        if (bulletContainerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bulletContainerView");
            bulletContainerView = null;
        }
        return bulletContainerView.getCurrentUri();
    }

    @Override // com.bytedance.ies.bullet.core.container.IBulletContainer
    public final IKitViewService getKitView() {
        BulletContainerView bulletContainerView = this.l;
        if (bulletContainerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bulletContainerView");
            bulletContainerView = null;
        }
        return bulletContainerView.getKitView();
    }

    @Override // com.bytedance.ies.bullet.core.container.IBulletContainer
    public final Uri getProcessingUri() {
        BulletContainerView bulletContainerView = this.l;
        if (bulletContainerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bulletContainerView");
            bulletContainerView = null;
        }
        return bulletContainerView.getProcessingUri();
    }

    @Override // com.bytedance.ies.bullet.core.container.IBulletContainer
    public final ContextProviderFactory getProviderFactory() {
        BulletContainerView bulletContainerView = this.l;
        if (bulletContainerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bulletContainerView");
            bulletContainerView = null;
        }
        return bulletContainerView.getProviderFactory();
    }

    @Override // com.bytedance.ies.bullet.core.container.IBulletContainer
    public final SchemaModelUnion getSchemaModelUnion() {
        BulletContainerView bulletContainerView = this.l;
        if (bulletContainerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bulletContainerView");
            bulletContainerView = null;
        }
        return bulletContainerView.getSchemaModelUnion();
    }

    @Override // com.bytedance.ies.bullet.core.container.IBulletContainer
    public final void onEnterBackground() {
        this.k = true;
        IBulletContainer iBulletContainer = this.d;
        if (iBulletContainer != null) {
            iBulletContainer.onEnterBackground();
        }
    }

    @Override // com.bytedance.ies.bullet.core.container.IBulletContainer
    public final String getSessionId() {
        BulletContainerView bulletContainerView = this.l;
        if (bulletContainerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bulletContainerView");
            bulletContainerView = null;
        }
        String sessionId = bulletContainerView.getSessionId();
        if (sessionId == null) {
            return "";
        }
        return sessionId;
    }

    @Override // com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        IBulletActivityWrapper iBulletActivityWrapper;
        super.onDestroy();
        FragmentActivity activity = getActivity();
        if (activity != null && (iBulletActivityWrapper = this.q) != null) {
            iBulletActivityWrapper.onDestroy(activity);
        }
        release();
    }

    @Override // com.bytedance.ies.bullet.core.container.IBulletContainer
    public final void onEnterForeground() {
        if (this.j) {
            reLoadUri();
            this.j = false;
        }
        this.k = false;
        IBulletContainer iBulletContainer = this.d;
        if (iBulletContainer != null) {
            iBulletContainer.onEnterForeground();
        }
    }

    @Override // com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onPause() throws NoSuchMethodException, SecurityException {
        IBulletActivityWrapper iBulletActivityWrapper;
        super.onPause();
        FragmentActivity activity = getActivity();
        if (activity != null && (iBulletActivityWrapper = this.q) != null) {
            iBulletActivityWrapper.onPause(activity);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onStart() {
        IBulletActivityWrapper iBulletActivityWrapper;
        super.onStart();
        FragmentActivity activity = getActivity();
        if (activity != null && (iBulletActivityWrapper = this.q) != null) {
            iBulletActivityWrapper.onStart(activity);
        }
    }

    @Override // com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onStop() {
        IBulletActivityWrapper iBulletActivityWrapper;
        super.onStop();
        FragmentActivity activity = getActivity();
        if (activity != null && (iBulletActivityWrapper = this.q) != null) {
            iBulletActivityWrapper.onStop(activity);
        }
    }

    @Override // com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onResume() throws NoSuchMethodException, SecurityException {
        FragmentActivity activity;
        IBulletActivityWrapper iBulletActivityWrapper;
        super.onResume();
        if (!this.k && (activity = getActivity()) != null && (iBulletActivityWrapper = this.q) != null) {
            iBulletActivityWrapper.onResume(activity);
        }
        BulletContainerView bulletContainerView = this.l;
        if (bulletContainerView != null) {
            if (bulletContainerView.hasKitView()) {
                ALog.d("TaskPageBulletFragment", "kitView is exist. needn't rebuild.");
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("rebuild kitView success, enter_from = ");
            sb.append(this.r);
            ALog.d("TaskPageBulletFragment", StringBuilderCache.release(sb));
            bulletContainerView.reLoadUri();
        }
    }

    @Override // com.bytedance.ies.bullet.core.container.IBulletContainer
    public final void reLoadUri() {
        String str;
        C1139330fe4.LIZIZ("task_page_load", "reLoadUri", "TaskPageBulletFragment");
        String strValueOf = String.valueOf(this.e);
        String enterFrom = this.r;
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("container_type", "bullet");
        eventMapBuilderNewBuilder.appendParam("url", strValueOf);
        eventMapBuilderNewBuilder.appendParam("enter_from", enterFrom);
        eventMapBuilderNewBuilder.appendParam("launch_duration", System.currentTimeMillis() - C997103oM.LIZ.LJIIIIZZ);
        Boolean boolLIZ = C1144230fly.LIZ();
        Boolean bool = Boolean.TRUE;
        boolean zAreEqual = Intrinsics.areEqual(boolLIZ, bool);
        String str2 = ProfileManager.VERSION;
        if (!zAreEqual) {
            str = "0";
        } else {
            str = ProfileManager.VERSION;
        }
        eventMapBuilderNewBuilder.appendParam("depend_flower", str);
        if (!Intrinsics.areEqual(C1144230fly.LIZIZ(), bool)) {
            str2 = "0";
        }
        eventMapBuilderNewBuilder.appendParam("is_ug_container", str2);
        eventMapBuilderNewBuilder.appendParam("loading_plugin_experiment", 0);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("lynx_task_page_reload_uri", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.goldbooster.taskpage.TaskPageReporter", "com.ss.android.ugc.aweme.goldbooster.taskpage.TaskPageReporter", "reportTaskPageReloadUri", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
        BulletContainerView bulletContainerView = this.l;
        if (bulletContainerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bulletContainerView");
            bulletContainerView = null;
        }
        bulletContainerView.reLoadUri();
    }

    @Override // com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
    }

    @Override // com.bytedance.ies.bullet.core.container.IBulletContainer
    public final void setActivityWrapper(IBulletActivityWrapper iBulletActivityWrapper) {
        this.q = iBulletActivityWrapper;
    }

    @Override // com.bytedance.ies.bullet.core.container.IBulletContainer
    public final void bind(String bid) {
        Intrinsics.checkNotNullParameter(bid, "bid");
        this.c = bid;
    }

    @Override // com.bytedance.ies.bullet.core.container.IBulletContainer
    public void onEvent(IEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        BulletContainerView bulletContainerView = this.l;
        if (bulletContainerView == null) {
            return;
        }
        bulletContainerView.onEvent(event);
    }

    @Override // com.bytedance.ies.bullet.core.container.IBulletContainer
    public final <T extends ISchemaModel> T extraSchemaModelOfType(Class<T> type) {
        Intrinsics.checkNotNullParameter(type, "type");
        BulletContainerView bulletContainerView = this.l;
        if (bulletContainerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bulletContainerView");
            bulletContainerView = null;
        }
        return (T) bulletContainerView.extraSchemaModelOfType(type);
    }

    @Override // com.bytedance.ies.bullet.core.container.IBulletContainer
    public final <T extends IBulletService> T getBulletService(Class<T> clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        BulletContainerView bulletContainerView = this.l;
        if (bulletContainerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bulletContainerView");
            bulletContainerView = null;
        }
        return (T) bulletContainerView.getBulletService(clazz);
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration newConfig) {
        IBulletActivityWrapper iBulletActivityWrapper;
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        FragmentActivity activity = getActivity();
        if (activity != null && (iBulletActivityWrapper = this.q) != null) {
            iBulletActivityWrapper.onConfigurationChanged(activity, newConfig);
        }
    }

    public final void uV(View view) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.but);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.l = (BulletContainerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        C1139330fe4.LIZ("task_page_init", "normal schema, use normal BulletContainerView", "TaskPageBulletFragment");
        BulletContainerView bulletContainerView = this.l;
        if (bulletContainerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bulletContainerView");
            bulletContainerView = null;
        }
        bulletContainerView.setMCurrentScene(Scenes.PopupFragment);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onActivityCreated(Bundle bundle) {
        IBulletActivityWrapper iBulletActivityWrapper;
        String str;
        super.onActivityCreated(bundle);
        Uri uri = this.e;
        if (uri != null) {
            UGAllLinksManager uGAllLinksManager = UGAllLinksManager.INSTANCE;
            String strLJ = C1139270fdy.LJ();
            String str2 = this.r;
            uGAllLinksManager.getClass();
            UGAllLinksManager.LJFF(strLJ, "page_enter_from", str2);
            if (!Lego.INSTANCE.isBootFinish()) {
                str = "0";
            } else {
                str = ProfileManager.VERSION;
            }
            UGAllLinksManager.LJFF(C1139270fdy.LJ(), "enter_state", str);
            uGAllLinksManager.injectMetrics(C1139270fdy.LJ(), "page_commit_end", System.currentTimeMillis());
            UGAllLinksManager.LJFF(C1139270fdy.LJ(), "is_ug_container", "0");
            loadUri(uri, this.f, this.p);
        }
        FragmentActivity activity = getActivity();
        if (activity != null && (iBulletActivityWrapper = this.q) != null) {
            iBulletActivityWrapper.onCreate(activity, bundle);
        }
    }

    @Override // com.bytedance.ies.bullet.core.container.IBulletContainer
    public final void reload(ContextProviderFactory contextProviderFactory, IBulletLifeCycle iBulletLifeCycle) {
        BulletContainerView bulletContainerView = this.l;
        if (bulletContainerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bulletContainerView");
            bulletContainerView = null;
        }
        bulletContainerView.reload(contextProviderFactory, iBulletLifeCycle);
    }

    public final void vV(Uri uri, Bundle bundle) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setLoadUri, uri=");
        sb.append(uri);
        C1139330fe4.LIZ("task_page_init", StringBuilderCache.release(sb), "TaskPageBulletFragment");
        this.e = uri;
        this.f = bundle;
    }

    @Override // com.bytedance.ies.bullet.core.container.IBulletContainer
    public final <T extends ISchemaModel> SchemaModelUnion getSchemaModelUnionBeforeLoad(Uri uri, Bundle bundle, Class<T> type) {
        Intrinsics.checkNotNullParameter(type, "type");
        BulletContainerView bulletContainerView = this.l;
        if (bulletContainerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bulletContainerView");
            bulletContainerView = null;
        }
        return bulletContainerView.getSchemaModelUnionBeforeLoad(uri, bundle, type);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onActivityResult(int i, int i2, Intent intent) {
        IBulletActivityWrapper iBulletActivityWrapper;
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "fragment");
        FragmentActivity activity = getActivity();
        if (activity != null && (iBulletActivityWrapper = this.q) != null) {
            iBulletActivityWrapper.onActivityResult(activity, i, i2, intent);
        }
        SceneContextTracker.pop(zPush);
    }

    @Override // com.bytedance.ies.bullet.core.container.IBulletContainer
    public final void addEventObserver(String actionType, List<String> name, List<? extends JSONObject> params) {
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(params, "params");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("An operation is not implemented: ");
        sb.append("Not yet implemented");
        throw new NotImplementedError(StringBuilderCache.release(sb));
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        FragmentActivity activity = getActivity();
        if (activity != null && this.q == null) {
            this.q = new C1541590q6s(activity);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d05cb, viewGroup, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        uV(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onRequestPermissionsResult(int i, String[] permissions, int[] grantResults) {
        IBulletActivityWrapper iBulletActivityWrapper;
        if (LocationStateOptAB.isCacheEnable()) {
            LocationStateHelper.dispatchStateChanged("permission-fragment");
        }
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        Intrinsics.checkNotNullParameter(grantResults, "grantResults");
        super.onRequestPermissionsResult(i, permissions, grantResults);
        FragmentActivity activity = getActivity();
        if (activity != null && (iBulletActivityWrapper = this.q) != null) {
            iBulletActivityWrapper.onRequestPermissionsResult(activity, i, permissions, grantResults);
        }
    }

    @Override // com.bytedance.ies.bullet.core.container.IBulletContainer
    public final void loadUri(Uri uri, Bundle bundle, IBulletLifeCycle iBulletLifeCycle) {
        FrameLayout.LayoutParams layoutParams;
        ViewGroup viewGroup;
        IBulletActivityWrapper iBulletActivityWrapper;
        Intrinsics.checkNotNullParameter(uri, "uri");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("loadUri START. uri=");
        sb.append(uri);
        C1139330fe4.LIZIZ("task_page_load", StringBuilderCache.release(sb), "TaskPageBulletFragment");
        String str = this.c;
        BulletContainerView bulletContainerView = null;
        if (str != null && (iBulletActivityWrapper = this.q) != null) {
            BulletContainerView bulletContainerView2 = this.l;
            if (bulletContainerView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bulletContainerView");
                bulletContainerView2 = null;
            }
            bulletContainerView2.bind(str);
            this.q = iBulletActivityWrapper;
        }
        ContextProviderFactory contextProviderFactory = new ContextProviderFactory();
        contextProviderFactory.registerWeakHolder(InterfaceC1151290fxM.class, LuckyCatConfigManager.getInstance().createAppDownloadManager(new InterfaceC1525430pgo() { // from class: X.0fkA
            @Override // X.InterfaceC1525430pgo
            public final void LIZ(JSONObject jSONObject) {
                IBulletContainer iBulletContainer = (IBulletContainer) this.LIZ.getProviderFactory().provideInstance(IBulletContainer.class);
                if (iBulletContainer != null) {
                    iBulletContainer.onEvent(new IEvent(jSONObject) { // from class: X.0fjY
                        public final String LIZ;
                        public final JSONObject LIZIZ;

                        @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
                        public final String getName() {
                            return this.LIZ;
                        }

                        @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
                        public final Object getParams() {
                            return this.LIZIZ;
                        }

                        {
                            this.LIZ = TextUtils.equals("luckycatEventDownloadStatus", "luckycatEventDownloadStatus") ? "luckycatOnDownloadStatusChange" : "luckycatEventDownloadStatus";
                            this.LIZIZ = jSONObject;
                        }
                    });
                }
            }
        }));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("loadUri is called, mEnterFrom = ");
        sb2.append(this.r);
        ALog.d("TaskPageBulletFragment", StringBuilderCache.release(sb2));
        BulletContainerView bulletContainerView3 = this.l;
        if (bulletContainerView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bulletContainerView");
            bulletContainerView3 = null;
        }
        bulletContainerView3.loadUri(uri, bundle, contextProviderFactory, iBulletLifeCycle);
        View view = this.g;
        if (view != null && (layoutParams = this.h) != null) {
            ViewParent parent = view.getParent();
            if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, view);
            }
            BulletContainerView bulletContainerView4 = this.l;
            if (bulletContainerView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bulletContainerView");
            } else {
                bulletContainerView = bulletContainerView4;
            }
            bulletContainerView.setLoadingView(view, layoutParams);
        }
    }

    @Override // com.bytedance.ies.bullet.core.container.IBulletContainer
    public final void setLoadingView(View loading, int i, int i2, int i3, int i4, int i5) {
        Intrinsics.checkNotNullParameter(loading, "loading");
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.leftMargin = i2;
        layoutParams.rightMargin = i4;
        layoutParams.topMargin = i3;
        layoutParams.bottomMargin = i5;
        layoutParams.gravity = i;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(loading, layoutParams);
        this.h = layoutParams;
        this.g = loading;
        BulletContainerView bulletContainerView = this.l;
        if (bulletContainerView != null) {
            View view = this.g;
            Intrinsics.checkNotNull(view);
            FrameLayout.LayoutParams layoutParams2 = this.h;
            Intrinsics.checkNotNull(layoutParams2);
            bulletContainerView.setLoadingView(view, layoutParams2);
        }
    }
}
