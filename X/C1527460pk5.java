package X;

import android.net.Uri;
import com.bytedance.android.annie.Annie;
import com.bytedance.android.annie.api.card.IHybridComponent;
import com.bytedance.android.annie.business.container.AnnieXLiveHybridComponent;
import com.bytedance.android.annie.param.AnnieXLiveContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.base.utils.logger.HybridLogger;
import com.bytedance.ies.bullet.core.BulletContext;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.lynx.impl.DefaultLynxDelegate;
import com.bytedance.ies.bullet.lynx.resource.DefaultDynamicComponentFetcher;
import com.bytedance.ies.bullet.service.base.api.IServiceToken;
import com.bytedance.ies.bullet.service.base.impl.BaseBulletService;
import com.bytedance.ies.bullet.service.schema.ISchemaData;
import com.bytedance.ies.bullet.service.sdk.param.StringParam;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.tasm.LynxViewBuilder;
import com.lynx.tasm.behavior.Behavior;
import com.lynx.tasm.component.DynamicComponentFetcher;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* renamed from: X.0pk5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1527460pk5 extends DefaultLynxDelegate {
    @Override // com.bytedance.ies.bullet.lynx.impl.DefaultLynxDelegate, X.AbstractC1526910pjC
    public final C1526580pif provideLynxInitParams() {
        C1526580pif c1526580pifProvideLynxInitParams = super.provideLynxInitParams();
        final IServiceToken iServiceTokenM414getContext = m414getContext();
        c1526580pifProvideLynxInitParams.LJIIL = new DefaultDynamicComponentFetcher(iServiceTokenM414getContext) { // from class: X.0pjy
            public final Map<String, ? extends DynamicComponentFetcher> d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                Object objCreateFailure;
                super(iServiceTokenM414getContext);
                Intrinsics.checkNotNullParameter(iServiceTokenM414getContext, "context");
                try {
                    InterfaceC2083307zA interfaceC2083307zA = C1486310ofi.LIZ().LJII;
                    if (interfaceC2083307zA != null) {
                        objCreateFailure = interfaceC2083307zA.provide();
                    } else {
                        objCreateFailure = null;
                    }
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.ann.bu.ly.ann41", "<i", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                this.d = (Map) (Result.m1869exceptionOrNullimpl(objCreateFailure) != null ? MapsKt__MapsKt.emptyMap() : objCreateFailure);
            }

            @Override // com.bytedance.ies.bullet.lynx.resource.DefaultDynamicComponentFetcher, com.lynx.tasm.component.DynamicComponentFetcher
            public final void loadDynamicComponent(final String str, final DynamicComponentFetcher.LoadedHandler loadedHandler) {
                Map<String, ? extends DynamicComponentFetcher> map;
                Unit unit;
                if (str != null && str.length() != 0 && (map = this.d) != null && !map.isEmpty()) {
                    try {
                        String queryParameter = Uri.parse(str).getQueryParameter("res_biz_name");
                        if (queryParameter != null && queryParameter.length() != 0) {
                            Map<String, ? extends DynamicComponentFetcher> map2 = this.d;
                            if (map2 != null) {
                                for (Map.Entry<String, ? extends DynamicComponentFetcher> entry : map2.entrySet()) {
                                    if (Intrinsics.areEqual(entry.getKey(), queryParameter)) {
                                        entry.getValue().loadDynamicComponent(str, new DynamicComponentFetcher.LoadedHandler() { // from class: X.0pjw
                                            @Override // com.lynx.tasm.component.DynamicComponentFetcher.LoadedHandler
                                            public final void onComponentLoaded(byte[] bArr, Throwable th) throws Throwable {
                                                if (th == null && bArr != null && bArr.length != 0) {
                                                    DynamicComponentFetcher.LoadedHandler loadedHandler2 = loadedHandler;
                                                    if (loadedHandler2 != null) {
                                                        loadedHandler2.onComponentLoaded(bArr, th);
                                                        return;
                                                    }
                                                    return;
                                                }
                                                this.LIZ.c.loadDynamicComponent(str, loadedHandler);
                                            }
                                        });
                                        return;
                                    }
                                }
                                unit = Unit.INSTANCE;
                            } else {
                                unit = null;
                            }
                            Result.m1866constructorimpl(unit);
                        }
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.a.ann.bu.ly.ann41", "prbbizint16", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                    }
                }
                super.loadDynamicComponent(str, loadedHandler);
            }
        };
        return c1526580pifProvideLynxInitParams;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.ies.bullet.lynx.impl.DefaultLynxDelegate, X.AbstractC1526910pjC
    public final List<Behavior> provideBehavior() {
        String value;
        List<Behavior> listProvideBehavior = super.provideBehavior();
        BulletContext bulletContext = getBulletContext();
        if (bulletContext != null) {
            InterfaceC1527570pkG interfaceC1527570pkG = (InterfaceC1527570pkG) Annie.LJIIIZ(InterfaceC1527570pkG.class, "host");
            ISchemaData schemaData = bulletContext.getSchemaData();
            if (schemaData != null && (value = new StringParam(schemaData, "annie_x_url", "").getValue()) != null && value.length() != 0) {
                for (Object obj : interfaceC1527570pkG.LJJII(bulletContext.getContext(), value)) {
                    if (obj instanceof Behavior) {
                        HybridLogger hybridLogger = HybridLogger.INSTANCE;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("add new custom behavior, name is ");
                        sb.append(obj);
                        sb.append(", url is ");
                        sb.append(value);
                        hybridLogger.i("AnnieXLiveLynxDelegate", StringBuilderCache.release(sb), null, null);
                        if (TypeIntrinsics.isMutableList(listProvideBehavior) && listProvideBehavior != 0) {
                            listProvideBehavior.add(obj);
                        }
                    }
                }
            }
        }
        return listProvideBehavior;
    }

    @Override // com.bytedance.ies.bullet.lynx.impl.DefaultLynxDelegate, X.AbstractC1526910pjC
    public final void injectLynxBuilder(LynxViewBuilder viewBuilder) {
        InterfaceC1527550pkE interfaceC1527550pkE;
        List<InterfaceC1527470pk6> listLLJJIII;
        AnnieXLiveHybridComponent annieXLiveHybridComponent;
        Intrinsics.checkNotNullParameter(viewBuilder, "viewBuilder");
        super.injectLynxBuilder(viewBuilder);
        BulletContext bulletContext = getBulletContext();
        String sessionId = null;
        if (bulletContext != null) {
            sessionId = bulletContext.getSessionId();
        }
        ContextProviderFactory contextProviderFactoryLIZ = C1509930pHo.LIZ(sessionId);
        Object objProvideInstance = contextProviderFactoryLIZ.provideInstance(IHybridComponent.class);
        if (!(objProvideInstance instanceof AnnieXLiveHybridComponent) || (annieXLiveHybridComponent = (AnnieXLiveHybridComponent) objProvideInstance) == null || annieXLiveHybridComponent.q == null) {
            new CopyOnWriteArrayList();
        }
        AnnieXLiveContext annieXLiveContext = (AnnieXLiveContext) contextProviderFactoryLIZ.provideInstance(AnnieXLiveContext.class);
        if (annieXLiveContext != null) {
            InterfaceC1483710obW latchProcess = annieXLiveContext.getLatchProcess();
            if ((latchProcess instanceof InterfaceC1527550pkE) && (interfaceC1527550pkE = (InterfaceC1527550pkE) latchProcess) != null && (listLLJJIII = interfaceC1527550pkE.LLJJIII()) != null) {
                for (InterfaceC1527470pk6 interfaceC1527470pk6 : listLLJJIII) {
                    viewBuilder.registerModule(interfaceC1527470pk6.getName(), interfaceC1527470pk6.LIZ(), interfaceC1527470pk6.getParams());
                }
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1527460pk5(BaseBulletService service, IServiceToken context) {
        super(service, context);
        Intrinsics.checkNotNullParameter(service, "service");
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1527460pk5(BaseBulletService service, IServiceToken context, String sessionId) {
        super(service, context, sessionId);
        Intrinsics.checkNotNullParameter(service, "service");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
    }
}
