package X;

import com.bytedance.ies.bullet.core.IBulletLifeCycleV2;
import com.bytedance.ies.bullet.core.model.context.IContextProvider;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.service.base.ResourceInfo;
import com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate;
import com.bytedance.interaction.game.api.lifecycle.IGameMonitorService;
import com.bytedance.interaction.game.api.service.InteractionServiceManager;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qGz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1547860qGz implements IContextProvider<IBulletLifeCycleV2> {
    public static final ConcurrentHashMap<String, C1547860qGz> j = new ConcurrentHashMap<>();
    public final String a;
    public final String b;
    public long c;
    public long d;
    public InterfaceC1547920qH5 e;
    public String f;
    public long g;
    public final IGameMonitorService h;
    public final C1547870qH0 i;

    @Override // com.bytedance.ies.bullet.core.model.context.IContextProvider
    public final IBulletLifeCycleV2 provideInstance() {
        return this.i;
    }

    @Override // com.bytedance.ies.bullet.service.base.IReleasable, com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod
    public final void release() {
        this.e = null;
        j.remove(this.b);
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [X.0qH0] */
    public C1547860qGz(String originUrl, String monitorId) {
        Intrinsics.checkNotNullParameter(originUrl, "originUrl");
        Intrinsics.checkNotNullParameter(monitorId, "monitorId");
        this.a = originUrl;
        this.b = monitorId;
        this.c = -1L;
        this.d = -1L;
        this.f = "";
        this.g = -1L;
        this.h = (IGameMonitorService) InteractionServiceManager.INSTANCE.getService(IGameMonitorService.class);
        this.i = new IBulletLifeCycleV2.Base() { // from class: X.0qH0
            public ILynxClientDelegate a;

            @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
            public final ILynxClientDelegate getLynxClient() {
                return this.a;
            }

            @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
            public final void setLynxClient(ILynxClientDelegate iLynxClientDelegate) {
                this.a = iLynxClientDelegate;
            }

            {
                this.a = new ILynxClientDelegate.Base() { // from class: X.0qH1
                    @Override // com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate.Base, com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate
                    public final void onFirstScreen(IKitViewService iKitViewService) {
                        InterfaceC1547920qH5 interfaceC1547920qH5;
                        super.onFirstScreen(iKitViewService);
                        c1547860qGz.c = System.currentTimeMillis();
                        C1547860qGz c1547860qGz = c1547860qGz;
                        long j2 = c1547860qGz.d;
                        if (j2 > 0 && (interfaceC1547920qH5 = c1547860qGz.e) != null) {
                            interfaceC1547920qH5.N0(c1547860qGz.c - j2);
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("onFirstScreen cost: ");
                            C1547860qGz c1547860qGz2 = c1547860qGz;
                            sb.append(c1547860qGz2.c - c1547860qGz2.d);
                            C1501000p3P.LJ("interactive_monitor", StringBuilderCache.release(sb), null);
                        }
                    }

                    @Override // com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate.Base, com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate
                    public final void onLoadFailed(IKitViewService iKitViewService, String str) {
                        super.onLoadFailed(iKitViewService, str);
                        InterfaceC1547920qH5 interfaceC1547920qH5 = c1547860qGz.e;
                        if (interfaceC1547920qH5 != null) {
                            interfaceC1547920qH5.g(str);
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("load failed error: ");
                        if (str == null) {
                            str = "";
                        }
                        sb.append(str);
                        C1501000p3P.LJ("interactive_monitor", StringBuilderCache.release(sb), null);
                    }
                };
            }

            @Override // com.bytedance.ies.bullet.core.IBulletLifeCycleV2.Base, com.bytedance.ies.bullet.core.IBulletLifeCycleV2
            public final void beforeLoadTemplateWithUrl(String url) {
                Intrinsics.checkNotNullParameter(url, "url");
                C1547860qGz c1547860qGz = this.b;
                IGameMonitorService iGameMonitorService = c1547860qGz.h;
                if (iGameMonitorService != null) {
                    iGameMonitorService.beforeLoadTemplateWithUrl(url, c1547860qGz.a);
                }
                C1547860qGz c1547860qGz2 = this.b;
                c1547860qGz2.f = url;
                c1547860qGz2.g = System.currentTimeMillis();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("beforeLoadTemplate: ");
                sb.append(System.currentTimeMillis());
                C1501000p3P.LJ("interactive_monitor", StringBuilderCache.release(sb), null);
            }

            @Override // com.bytedance.ies.bullet.core.IBulletLifeCycleV2.Base, com.bytedance.ies.bullet.core.IBulletLifeCycleV2
            public final void loadTemplateError(Throwable th) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                C1547860qGz c1547860qGz = this.b;
                long j2 = jCurrentTimeMillis - c1547860qGz.g;
                IGameMonitorService iGameMonitorService = c1547860qGz.h;
                if (iGameMonitorService != null) {
                    iGameMonitorService.onInteractionGameLoadFinish(c1547860qGz.f, c1547860qGz.a, j2, false);
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("loadTemplateError: ");
                sb.append(System.currentTimeMillis());
                C1501000p3P.LJ("interactive_monitor", StringBuilderCache.release(sb), null);
            }

            @Override // com.bytedance.ies.bullet.core.IBulletLifeCycleV2.Base, com.bytedance.ies.bullet.core.IBulletLifeCycleV2
            public final void loadTemplateReady(ResourceInfo resourceInfo) {
                Intrinsics.checkNotNullParameter(resourceInfo, "resourceInfo");
                long jCurrentTimeMillis = System.currentTimeMillis();
                C1547860qGz c1547860qGz = this.b;
                long j2 = jCurrentTimeMillis - c1547860qGz.g;
                IGameMonitorService iGameMonitorService = c1547860qGz.h;
                if (iGameMonitorService != null) {
                    iGameMonitorService.onInteractionGameLoadFinish(c1547860qGz.f, c1547860qGz.a, j2, true);
                }
                C1501000p3P.LJ("interactive_monitor", "loadTemplateReady", MapsKt__MapsKt.mapOf(TuplesKt.to("templateUrl", this.b.f), TuplesKt.to("costTime", Long.valueOf(j2))));
            }
        };
    }
}
