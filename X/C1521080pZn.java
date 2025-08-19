package X;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import com.bytedance.android.btm.bridge.bullet.support.HybridViewClassManager;
import com.bytedance.ies.bullet.core.BulletContext;
import com.bytedance.ies.bullet.core.IBulletLifeCycle;
import com.bytedance.ies.bullet.core.container.IBulletActivityWrapper;
import com.bytedance.ies.bullet.core.container.IBulletContainer;
import com.bytedance.ies.bullet.core.kit.bridge.IEvent;
import com.bytedance.ies.bullet.core.kit.service.IBridgeService;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.BulletSettings;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.service.base.ISettingService;
import com.bytedance.ies.bullet.service.base.api.IBulletService;
import com.bytedance.ies.bullet.service.base.impl.ServiceCenter;
import com.bytedance.ies.bullet.service.schema.ISchemaModel;
import com.bytedance.ies.bullet.service.schema.SchemaModelUnion;
import com.bytedance.locallife.tempo2.TempoView;
import com.bytedance.locallife.tempo2.jsb.TempoDitoModule;
import com.bytedance.locallife.tempo2.jsb.TempoJSWorkerXBridgeModule;
import com.bytedance.locallife.tempo2.vmruntime.impl.VMRuntimeInstanceImpl;
import com.bytedance.sdk.xbridge.cn.protocol.MethodFinder;
import com.bytedance.vmsdk.jsbridge.JSModule;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0pZn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1521080pZn {
    public static final C1521080pZn LIZ = new C1521080pZn();

    public final List LIZ(final TempoView view, final VMRuntimeInstanceImpl vmRuntimeInstance) {
        Intrinsics.checkNotNullParameter(vmRuntimeInstance, "vmRuntimeInstance");
        Intrinsics.checkNotNullParameter(view, "view");
        return CollectionsKt__CollectionsKt.listOf((Object[]) new InterfaceC1521090pZo[]{new InterfaceC1521090pZo(view, vmRuntimeInstance) { // from class: X.0pZk
            public static final AtomicBoolean LIZLLL = new AtomicBoolean(false);
            public final TempoView LIZ;
            public final C1520800pZL LIZIZ;
            public final String LIZJ;

            @Override // X.InterfaceC1874140ylF
            public final Class<? extends JSModule> LIZ() {
                return TempoJSWorkerXBridgeModule.class;
            }

            @Override // X.InterfaceC1874140ylF
            public final String LIZIZ() {
                return this.LIZJ;
            }

            @Override // X.InterfaceC1521090pZo
            public final void release() {
                this.LIZIZ.release();
            }

            @Override // X.InterfaceC1874140ylF
            public final Object getParams() {
                return new C1511640pKZ(this.LIZIZ, this.LIZ);
            }

            {
                BulletSettings bulletSettingsProvideBulletSettings;
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(vmRuntimeInstance, "vmRuntimeInstance");
                this.LIZ = view;
                this.LIZJ = "bridge";
                if (LIZLLL.compareAndSet(false, true)) {
                    HybridViewClassManager.INSTANCE.addView(TempoView.class);
                }
                Context context = view.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                final C1520800pZL c1520800pZL = new C1520800pZL(context, vmRuntimeInstance, view.getContainerID(), view);
                this.LIZIZ = c1520800pZL;
                c1520800pZL.LIZLLL();
                ServiceCenter.Companion companion = ServiceCenter.Companion;
                ISettingService iSettingService = (ISettingService) companion.instance().get(ISettingService.class);
                if (iSettingService != null && (bulletSettingsProvideBulletSettings = iSettingService.provideBulletSettings()) != null) {
                    boolean zIsJSBThreadOptEnable = bulletSettingsProvideBulletSettings.isJSBThreadOptEnable();
                    List<C1520830pZO> jsbThreadOptConfig = bulletSettingsProvideBulletSettings.getJsbThreadOptConfig();
                    c1520800pZL.LJIILL = Boolean.valueOf(zIsJSBThreadOptEnable);
                    c1520800pZL.LJIILJJIL = jsbThreadOptConfig;
                }
                IBridgeService iBridgeService = (IBridgeService) companion.instance().get("default_bid", IBridgeService.class);
                if (iBridgeService != null) {
                    final ContextProviderFactory contextProviderFactory = new ContextProviderFactory();
                    final String strLIZJ = c1520800pZL.LIZJ();
                    contextProviderFactory.registerHolder(IBulletContainer.class, new IBulletContainer(contextProviderFactory, strLIZJ, c1520800pZL) { // from class: X.0pZr
                        public final String a;
                        public final C1520800pZL b;
                        public final ContextProviderFactory c;
                        public IBulletActivityWrapper d;

                        @Override // com.bytedance.ies.bullet.core.container.IBulletContainer
                        public final void addEventObserver(String actionType, List<String> name, List<? extends JSONObject> params) {
                            Intrinsics.checkNotNullParameter(actionType, "actionType");
                            Intrinsics.checkNotNullParameter(name, "name");
                            Intrinsics.checkNotNullParameter(params, "params");
                        }

                        @Override // com.bytedance.ies.bullet.core.container.IBulletContainer
                        public final void bind(String bid) {
                            Intrinsics.checkNotNullParameter(bid, "bid");
                        }

                        @Override // com.bytedance.ies.bullet.core.container.IBulletContainer
                        public final <T extends ISchemaModel> T extraSchemaModelOfType(Class<T> type) {
                            Intrinsics.checkNotNullParameter(type, "type");
                            return null;
                        }

                        @Override // com.bytedance.ies.bullet.core.container.IBulletContainer
                        public final <T extends IBulletService> T getBulletService(Class<T> clazz) {
                            Intrinsics.checkNotNullParameter(clazz, "clazz");
                            return null;
                        }

                        @Override // com.bytedance.ies.bullet.core.container.IBulletContainer
                        public final IKitViewService getKitView() {
                            return null;
                        }

                        @Override // com.bytedance.ies.bullet.core.container.IBulletContainer
                        public final Uri getProcessingUri() {
                            return null;
                        }

                        @Override // com.bytedance.ies.bullet.core.container.IBulletContainer
                        public final SchemaModelUnion getSchemaModelUnion() {
                            return null;
                        }

                        @Override // com.bytedance.ies.bullet.core.container.IBulletContainer
                        public final <T extends ISchemaModel> SchemaModelUnion getSchemaModelUnionBeforeLoad(Uri uri, Bundle bundle, Class<T> type) {
                            Intrinsics.checkNotNullParameter(type, "type");
                            return null;
                        }

                        @Override // com.bytedance.ies.bullet.core.container.IBulletContainer
                        public final void loadUri(Uri uri, Bundle bundle, IBulletLifeCycle iBulletLifeCycle) {
                            Intrinsics.checkNotNullParameter(uri, "uri");
                        }

                        @Override // com.bytedance.ies.bullet.core.container.IBulletContainer
                        public final void reLoadUri() {
                        }

                        @Override // com.bytedance.ies.bullet.service.base.IReleasable, com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod
                        public final void release() {
                        }

                        @Override // com.bytedance.ies.bullet.core.container.IBulletContainer
                        public final void reload(ContextProviderFactory contextProviderFactory2, IBulletLifeCycle iBulletLifeCycle) {
                        }

                        @Override // com.bytedance.ies.bullet.core.container.IBulletContainer
                        public final void setLoadingView(View loadingView, int i, int i2, int i3, int i4, int i5) {
                            Intrinsics.checkNotNullParameter(loadingView, "loadingView");
                        }

                        @Override // com.bytedance.ies.bullet.core.container.IBulletContainer
                        public final IBulletActivityWrapper getActivityWrapper() {
                            return this.d;
                        }

                        @Override // com.bytedance.ies.bullet.core.container.IBulletContainer
                        public final ContextProviderFactory getProviderFactory() {
                            return this.c;
                        }

                        @Override // com.bytedance.ies.bullet.core.container.IBulletContainer
                        public final String getSessionId() {
                            return this.a;
                        }

                        @Override // com.bytedance.ies.bullet.core.container.IBulletContainer
                        public final void onEnterBackground() {
                            IBulletContainer.DefaultImpls.onEnterBackground(this);
                        }

                        @Override // com.bytedance.ies.bullet.core.container.IBulletContainer
                        public final void onEnterForeground() {
                            IBulletContainer.DefaultImpls.onEnterForeground(this);
                        }

                        @Override // com.bytedance.ies.bullet.core.container.IBulletContainer
                        public final BulletContext getBulletContext() {
                            return IBulletContainer.DefaultImpls.getBulletContext(this);
                        }

                        @Override // com.bytedance.ies.bullet.core.container.IBulletContainer
                        public final Uri getCurrentUri() {
                            return Uri.parse("");
                        }

                        @Override // com.bytedance.ies.bullet.core.container.IBulletContainer
                        public final void setActivityWrapper(IBulletActivityWrapper iBulletActivityWrapper) {
                            this.d = iBulletActivityWrapper;
                        }

                        @Override // com.bytedance.ies.bullet.core.container.IBulletContainer
                        public void onEvent(IEvent event) {
                            Intrinsics.checkNotNullParameter(event, "event");
                            C1520800pZL c1520800pZL2 = this.b;
                            if (c1520800pZL2 != null) {
                                String name = event.getName();
                                C1516900pT3 c1516900pT3 = C1516900pT3.LIZ;
                                Object params = event.getParams();
                                Intrinsics.checkNotNull(params, "null cannot be cast to non-null type org.json.JSONObject");
                                c1516900pT3.getClass();
                                c1520800pZL2.sendJSEvent(name, C1516900pT3.LJIIIZ((JSONObject) params));
                            }
                        }

                        {
                            Intrinsics.checkNotNullParameter(strLIZJ, "containerId");
                            this.a = strLIZJ;
                            this.b = c1520800pZL;
                            this.c = contextProviderFactory;
                        }
                    });
                    final TempoView tempoView = this.LIZ;
                    contextProviderFactory.registerHolder(InterfaceC21390218gb.class, new InterfaceC21390218gb(tempoView) { // from class: X.0pZl
                        public final WeakReference<TempoView> LIZ;

                        @Override // X.InterfaceC21390218gb
                        public final View LIZ() {
                            return this.LIZ.get();
                        }

                        {
                            Intrinsics.checkNotNullParameter(tempoView, "tempoView");
                            this.LIZ = new WeakReference<>(tempoView);
                        }
                    });
                    contextProviderFactory.registerHolder(Context.class, c1520800pZL.getContext());
                    contextProviderFactory.registerWeakHolder(TempoView.class, this.LIZ);
                    Iterator<T> it = iBridgeService.createMethodFinder(contextProviderFactory).iterator();
                    while (it.hasNext()) {
                        this.LIZIZ.addCustomMethodFinder((MethodFinder) it.next());
                    }
                }
            }
        }, new InterfaceC1521090pZo(view) { // from class: X.0pZp
            public final TempoView LIZ;

            @Override // X.InterfaceC1874140ylF
            public final String LIZIZ() {
                return "Dito";
            }

            @Override // X.InterfaceC1521090pZo
            public final void release() {
            }

            @Override // X.InterfaceC1874140ylF
            public final Class<? extends JSModule> LIZ() {
                return TempoDitoModule.class;
            }

            @Override // X.InterfaceC1874140ylF
            public final Object getParams() {
                return new C1521110pZq(this.LIZ);
            }

            {
                Intrinsics.checkNotNullParameter(view, "view");
                this.LIZ = view;
            }
        }});
    }
}
