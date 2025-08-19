package X;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.bytedance.android.sif.container.SifContainerView;
import com.bytedance.android.sif.loader.SifLoaderBuilder;
import com.bytedance.ies.android.base.runtime.depend.IHostContextDepend;
import com.bytedance.ies.bullet.core.container.IBulletActivityWrapper;
import com.bytedance.ies.bullet.core.kit.bridge.IEvent;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.kit.resourceloader.ResourceLoader;
import com.bytedance.ies.bullet.kit.resourceloader.ResourceLoaderService;
import com.bytedance.ies.bullet.service.base.impl.ServiceCenter;
import com.bytedance.ies.bullet.service.base.resourceloader.config.GeckoConfig;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0q7A, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1541770q7A {
    public static final C1541770q7A LIZ = new C1541770q7A();

    public static void LIZIZ(ContextProviderFactory contextProviderFactory, SifLoaderBuilder sifLoaderBuilder) {
        InterfaceC1530150poQ interfaceC1530150poQ;
        Application application;
        InterfaceC1542170q7o interfaceC1542170q7o;
        InterfaceC1512600pM7 interfaceC1512600pM7;
        if (sifLoaderBuilder != null && (interfaceC1512600pM7 = sifLoaderBuilder.LJIIJ) != null && contextProviderFactory != null) {
            contextProviderFactory.registerHolder(InterfaceC1512600pM7.class, interfaceC1512600pM7);
        }
        InterfaceC1512570pM4 interfaceC1512570pM4 = C1542390q8A.LIZ.LIZ().LJIIIZ;
        if (interfaceC1512570pM4 != null && contextProviderFactory != null) {
            contextProviderFactory.registerHolder(InterfaceC1512570pM4.class, interfaceC1512570pM4);
        }
        IHostContextDepend iHostContextDepend = C1544500qBZ.LIZLLL;
        if (iHostContextDepend != null && (application = iHostContextDepend.getApplication()) != null && sifLoaderBuilder != null && (interfaceC1542170q7o = sifLoaderBuilder.LJIIIZ) != null) {
            ResourceLoaderService resourceLoaderServiceWith = ResourceLoader.INSTANCE.with("sif", "default_bid");
            String geckoAccessKey = interfaceC1542170q7o.getGeckoAccessKey();
            GeckoConfig geckoConfigLIZ = C1542120q7j.LIZ(application, interfaceC1542170q7o, false);
            if (geckoConfigLIZ != null) {
                resourceLoaderServiceWith.registerGeckoConfig(geckoAccessKey, geckoConfigLIZ);
            }
        }
        InterfaceC1541850q7I interfaceC1541850q7ILIZ = C1512580pM5.LIZ();
        if (interfaceC1541850q7ILIZ != null) {
            interfaceC1541850q7ILIZ.registerLynxDataProvider(contextProviderFactory, sifLoaderBuilder);
        }
        if (sifLoaderBuilder != null && (interfaceC1530150poQ = sifLoaderBuilder.LJIJI) != null && contextProviderFactory != null) {
            contextProviderFactory.registerHolder(InterfaceC1530150poQ.class, interfaceC1530150poQ);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0055 A[Catch: Exception -> 0x007c, TryCatch #0 {Exception -> 0x007c, blocks: (B:6:0x0039, B:8:0x0045, B:10:0x0049, B:11:0x004f, B:13:0x0055, B:15:0x005f, B:16:0x006d, B:18:0x0073), top: B:28:0x0039 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.net.Uri LIZJ(com.bytedance.android.sif.loader.SifLoaderBuilder r9, java.lang.String r10) {
        /*
            java.lang.String r8 = "1"
            java.lang.String r0 = "sifLoaderBuilder"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            java.lang.String r0 = "url"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            android.net.Uri r6 = android.net.Uri.parse(r10)
            com.bytedance.ies.bullet.service.sdk.SchemaConfig r5 = new com.bytedance.ies.bullet.service.sdk.SchemaConfig
            r5.<init>()
            com.bytedance.ies.bullet.service.schema.interceptor.PackagesInterceptor r1 = new com.bytedance.ies.bullet.service.schema.interceptor.PackagesInterceptor
            java.lang.String r4 = "sif"
            java.util.List r0 = kotlin.collections.CollectionsKt.listOf(r4)
            r1.<init>(r0)
            r5.addInterceptor(r1)
            android.os.Bundle r2 = r9.LIZJ
            if (r2 == 0) goto L38
            com.bytedance.ies.bullet.service.schema.interceptor.BundleInterceptor r0 = new com.bytedance.ies.bullet.service.schema.interceptor.BundleInterceptor
            r0.<init>(r2)
            r5.addInterceptor(r0)
            java.lang.String r1 = "bundle_origin_url"
            java.lang.String r0 = r6.toString()
            r2.putString(r1, r0)
        L38:
            r7 = 0
            java.lang.String r0 = "append_common_params"
            java.lang.String r0 = r6.getQueryParameter(r0)     // Catch: java.lang.Exception -> L7c
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r8)     // Catch: java.lang.Exception -> L7c
            if (r0 != 0) goto L55
            android.os.Bundle r1 = r9.LIZJ     // Catch: java.lang.Exception -> L7c
            if (r1 == 0) goto L7a
            java.lang.String r0 = "add_common"
            java.lang.String r0 = r1.getString(r0)     // Catch: java.lang.Exception -> L7c
        L4f:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r8)     // Catch: java.lang.Exception -> L7c
            if (r0 == 0) goto L91
        L55:
            java.lang.Class<com.bytedance.android.ad.sdk.api.applog.IAppLogDepend> r0 = com.bytedance.android.ad.sdk.api.applog.IAppLogDepend.class
            java.lang.Object r2 = com.bytedance.android.ad.sdk.utils.ExtensionsKt.LIZ(r0)     // Catch: java.lang.Exception -> L7c
            com.bytedance.android.ad.sdk.api.applog.IAppLogDepend r2 = (com.bytedance.android.ad.sdk.api.applog.IAppLogDepend) r2     // Catch: java.lang.Exception -> L7c
            if (r2 == 0) goto L78
            java.lang.String r1 = r6.toString()     // Catch: java.lang.Exception -> L7c
            java.lang.String r0 = "uri.toString()"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)     // Catch: java.lang.Exception -> L7c
            r0 = 1
            java.lang.String r1 = r2.addNetCommonParams(r1, r0)     // Catch: java.lang.Exception -> L7c
        L6d:
            boolean r0 = X.C1355210lGG.LIZ(r1)     // Catch: java.lang.Exception -> L7c
            if (r0 == 0) goto L91
            android.net.Uri r6 = android.net.Uri.parse(r1)     // Catch: java.lang.Exception -> L7c
            goto L91
        L78:
            r1 = r7
            goto L6d
        L7a:
            r0 = r7
            goto L4f
        L7c:
            r3 = move-exception
            java.lang.String r2 = "c.b.a.sif.ut.SifLoaderUtils"
            java.lang.String r1 = "transformUri"
            java.lang.String r0 = "java/lang/Exception"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r3, r2, r1, r0, r8)
            java.lang.String r0 = r3.getMessage()
            if (r0 != 0) goto L8e
            java.lang.String r0 = ""
        L8e:
            com.bytedance.android.sif.utils.SifLogger.e(r1, r0, r7)
        L91:
            com.bytedance.ies.bullet.service.sdk.SchemaService$Companion r0 = com.bytedance.ies.bullet.service.sdk.SchemaService.Companion
            com.bytedance.ies.bullet.service.sdk.SchemaService r1 = r0.getInstance()
            java.lang.String r0 = "uri"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r6, r0)
            r1.generateSchemaDataInCache(r4, r6, r5)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1541770q7A.LIZJ(com.bytedance.android.sif.loader.SifLoaderBuilder, java.lang.String):android.net.Uri");
    }

    /* JADX WARN: Type inference failed for: r0v9, types: [X.0q7B] */
    public final C1541780q7B LIZ(Context context, boolean z, final SifContainerView sifContainerView, final SifLoaderBuilder sifLoaderBuilder, final InterfaceC1541840q7H onCloseCallback) {
        InterfaceC1541530q6m interfaceC1541530q6mLIZ;
        AbstractC1543270q9a abstractC1543270q9a;
        Activity activityLIZ;
        ViewGroup viewGroup;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sifContainerView, "sifContainerView");
        Intrinsics.checkNotNullParameter(sifLoaderBuilder, "sifLoaderBuilder");
        Intrinsics.checkNotNullParameter(onCloseCallback, "onCloseCallback");
        Uri uriLIZJ = LIZJ(sifLoaderBuilder, sifLoaderBuilder.LIZ);
        sifContainerView.setAutoReleaseWhenDetached(z);
        sifContainerView.bind("sif");
        InterfaceC1541550q6o interfaceC1541550q6o = (InterfaceC1541550q6o) ServiceCenter.Companion.instance().get("sif", InterfaceC1541550q6o.class);
        Activity activity = null;
        if (interfaceC1541550q6o != null) {
            interfaceC1541530q6mLIZ = interfaceC1541550q6o.LIZ(new ContextProviderFactory());
        } else {
            interfaceC1541530q6mLIZ = null;
        }
        if (interfaceC1541530q6mLIZ instanceof AbstractC1543270q9a) {
            abstractC1543270q9a = (AbstractC1543270q9a) interfaceC1541530q6mLIZ;
        } else {
            abstractC1543270q9a = null;
        }
        sifContainerView.a = abstractC1543270q9a;
        if (abstractC1543270q9a != null) {
            abstractC1543270q9a.M = sifContainerView;
        }
        AbstractC1543270q9a abstractC1543270q9a2 = sifContainerView.a;
        if (abstractC1543270q9a2 != null) {
            Context context2 = sifContainerView.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "context");
            ViewParent parent = sifContainerView.getParent();
            if (parent instanceof ViewGroup) {
                viewGroup = (ViewGroup) parent;
            } else {
                viewGroup = null;
            }
            abstractC1543270q9a2.LIZJ(context2, sifLoaderBuilder, true, viewGroup);
        }
        AbstractC1543270q9a abstractC1543270q9a3 = sifContainerView.a;
        if (abstractC1543270q9a3 != null) {
            abstractC1543270q9a3.L0 = sifContainerView;
        }
        if (sifContainerView.getActivityWrapper() == null && (activityLIZ = C536070KtW.LIZ(sifContainerView.getContext())) != null) {
            sifContainerView.setActivityWrapper(new C1541590q6s(activityLIZ));
        }
        AbstractC1543270q9a abstractC1543270q9a4 = sifContainerView.a;
        if (abstractC1543270q9a4 != null) {
            IBulletActivityWrapper activityWrapper = sifContainerView.getActivityWrapper();
            if (activityWrapper != null) {
                Activity activity2 = activityWrapper.getActivity();
                if (activity2 != null) {
                    abstractC1543270q9a4.K = activity2;
                    activity = activity2;
                }
                sifContainerView.c = activity;
            }
            C1542930q92 c1542930q92 = new C1542930q92(abstractC1543270q9a4);
            IBulletActivityWrapper activityWrapper2 = sifContainerView.getActivityWrapper();
            if (activityWrapper2 != null) {
                activityWrapper2.LJI(c1542930q92);
            }
        }
        AbstractC1543270q9a abstractC1543270q9a5 = sifContainerView.a;
        if (abstractC1543270q9a5 != null) {
            sifContainerView.getProviderFactory().registerWeakHolder(InterfaceC1541530q6m.class, abstractC1543270q9a5);
        }
        sifContainerView.LJJ(sifLoaderBuilder, uriLIZJ);
        return new InterfaceC1552550qOY() { // from class: X.0q7B
            @Override // X.InterfaceC1553110qPS
            public final ViewGroup LIZ() {
                return null;
            }

            @Override // X.InterfaceC1553110qPS
            public final View LIZIZ() {
                return null;
            }

            @Override // X.InterfaceC1553110qPS
            public final ViewGroup LIZJ() {
                return null;
            }

            @Override // X.InterfaceC1553110qPS
            public final ViewGroup getBulletContainer() {
                return null;
            }

            @Override // X.InterfaceC1553110qPS
            public final ViewGroup jh() {
                return null;
            }

            @Override // X.InterfaceC1552550qOY
            public final void onViewDismiss() {
                sifContainerView.getClass();
            }

            @Override // X.InterfaceC1552550qOY
            public final void onViewShow() {
                sifContainerView.getClass();
            }

            @Override // X.InterfaceC1553110qPS
            public final void reload() {
                sifContainerView.reLoadUri();
            }

            @Override // X.InterfaceC1552550qOY
            public final void release() {
                onCloseCallback.onRelease();
                sifContainerView.release();
            }

            @Override // X.InterfaceC1552550qOY
            public final void loadNewUrl(String url) {
                Intrinsics.checkNotNullParameter(url, "url");
                SifContainerView sifContainerView2 = sifContainerView;
                SifLoaderBuilder sifLoaderBuilder2 = sifLoaderBuilder;
                sifContainerView2.LJJ(sifLoaderBuilder2, C1541770q7A.LIZJ(sifLoaderBuilder2, url));
            }

            @Override // X.InterfaceC1552550qOY, X.InterfaceC1553110qPS
            public void onEvent(final String name, final Object obj) {
                Intrinsics.checkNotNullParameter(name, "name");
                sifContainerView.onEvent(new IEvent(name, obj) { // from class: X.0q7G
                    public final String LIZ;
                    public final Object LIZIZ;

                    @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
                    public final String getName() {
                        return this.LIZ;
                    }

                    @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
                    public final Object getParams() {
                        return this.LIZIZ;
                    }

                    {
                        this.LIZ = name;
                        this.LIZIZ = obj;
                    }
                });
            }
        };
    }
}
