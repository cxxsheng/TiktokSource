package com.byted.mgl.minigame.merge.interaction.context;

import X.C484670Iso;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.bdp.app.miniapp.core.AppContextManager;
import com.bytedance.bdp.appbase.base.bdptask.ILifecycleObserver;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.minigame.merge.app.miniapp.business.appstatus.contextservice.MiniAppStatusService;
import com.bytedance.minigame.merge.app.miniapp.core.MiniGameContextCreator;
import com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil;
import java.util.Collection;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class InteractionAppContext {
    public static final InteractionAppContext INSTANCE = new InteractionAppContext();
    public static final Lazy mContextCacheMap$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(3));
    public static volatile C484670Iso mCurrentIdleAppContext;

    private final ConcurrentHashMap<String, C484670Iso> getMContextCacheMap() {
        return (ConcurrentHashMap) mContextCacheMap$delegate.getValue();
    }

    public final synchronized void preloadContext() {
        if (mCurrentIdleAppContext == null) {
            mCurrentIdleAppContext = createAppContext();
        }
    }

    private final C484670Iso createAppContext() {
        final C484670Iso c484670Iso = new C484670Iso(HostAppInfoUtil.getHostApplication());
        BdpLogger.i("InteractionAppContext", "createAppContext", c484670Iso.getUniqueId());
        getMContextCacheMap().put(c484670Iso.getUniqueId(), c484670Iso);
        ((MiniAppStatusService) c484670Iso.getService(MiniAppStatusService.class)).onCreate();
        c484670Iso.addLifeObserver(new ILifecycleObserver() { // from class: com.byted.mgl.minigame.merge.interaction.context.InteractionAppContext.createAppContext.1
            @Override // com.bytedance.bdp.appbase.base.bdptask.ILifecycleObserver
            public void stateChanged(LifecycleOwner source, Lifecycle.Event event) {
                Intrinsics.checkNotNullParameter(source, "source");
                Intrinsics.checkNotNullParameter(event, "event");
                if (event == Lifecycle.Event.ON_DESTROY) {
                    InteractionAppContext.INSTANCE.removeAppContext(c484670Iso);
                }
            }
        });
        return c484670Iso;
    }

    public final void removeAppContext(C484670Iso c484670Iso) {
        getMContextCacheMap().remove(c484670Iso.getUniqueId());
    }

    public final synchronized C484670Iso getOrCreateAppContext(SchemaInfo schemaInfo, String str) {
        Intrinsics.checkNotNullParameter(schemaInfo, "schemaInfo");
        BdpLogger.i("InteractionAppContext", "getOrCreateAppContextBySchemaInfo", schemaInfo);
        C484670Iso c484670Iso = (C484670Iso) AppContextManager.bindAppContext(schemaInfo, MiniGameContextCreator.Companion.getInstance(), null);
        if (c484670Iso != null) {
            BdpLogger.i("InteractionAppContext", "get bind AppContext from AppContextManager.bindAppContext()");
            return c484670Iso;
        }
        Collection<C484670Iso> collectionValues = getMContextCacheMap().values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "mContextCacheMap.values");
        for (C484670Iso c484670Iso2 : collectionValues) {
            if (Intrinsics.areEqual(c484670Iso2.e.getAppId(), schemaInfo.getAppId())) {
                c484670Iso2.e.setSchemeInfo(schemaInfo);
                return c484670Iso2;
            }
        }
        C484670Iso c484670IsoCreateAppContext = mCurrentIdleAppContext;
        if (c484670IsoCreateAppContext != null) {
            mCurrentIdleAppContext = null;
        } else {
            c484670IsoCreateAppContext = createAppContext();
        }
        c484670IsoCreateAppContext.setSchemaInfo(schemaInfo);
        c484670IsoCreateAppContext.c = str;
        return c484670IsoCreateAppContext;
    }
}
