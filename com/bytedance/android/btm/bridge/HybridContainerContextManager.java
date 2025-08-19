package com.bytedance.android.btm.bridge;

import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.model.context.XContextProviderFactory;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Constructor;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TypeCastException;
import kotlin.jvm.internal.AFLambdaS329S0000000_31;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class HybridContainerContextManager {
    public static final HybridContainerContextManager INSTANCE = new HybridContainerContextManager();
    public static final Lazy hybridContainerContextList$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS329S0000000_31.get$arr$(58));

    private final List<IHybridContainerContext> getHybridContainerContextList() {
        return (List) hybridContainerContextList$delegate.getValue();
    }

    public final IHybridContainerContext getBulletContext() {
        try {
            Constructor constructor = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.android.btm.bridge.bullet.support.BulletHybridContainerContext").getDeclaredConstructor(new Class[0]);
            Intrinsics.checkExpressionValueIsNotNull(constructor, "constructor");
            constructor.setAccessible(true);
            Object objNewInstance = constructor.newInstance(new Object[0]);
            if (objNewInstance != null) {
                return (IHybridContainerContext) objNewInstance;
            }
            throw new TypeCastException("null cannot be cast to non-null type com.bytedance.android.btm.bridge.IHybridContainerContext");
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.bt.br.HybridContainerContextManager", "getBulletContext", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }

    public final IHybridContainerContext getLiveContext() {
        try {
            Constructor constructor = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.android.btm.bridge.live.support.LiveHybridContainerContext").getDeclaredConstructor(new Class[0]);
            Intrinsics.checkExpressionValueIsNotNull(constructor, "constructor");
            constructor.setAccessible(true);
            Object objNewInstance = constructor.newInstance(new Object[0]);
            if (objNewInstance != null) {
                return (IHybridContainerContext) objNewInstance;
            }
            throw new TypeCastException("null cannot be cast to non-null type com.bytedance.android.btm.bridge.IHybridContainerContext");
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.bt.br.HybridContainerContextManager", "getLiveContext", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }

    public final String getPageUrl(XContextProviderFactory xContextProviderFactory) {
        if (xContextProviderFactory != null) {
            Iterator<IHybridContainerContext> it = getHybridContainerContextList().iterator();
            while (it.hasNext()) {
                String pageUrl = it.next().getPageUrl(xContextProviderFactory);
                if (pageUrl != null) {
                    return pageUrl;
                }
            }
        }
        return null;
    }

    public final View obtainView(XContextProviderFactory xContextProviderFactory) {
        int size = getHybridContainerContextList().size();
        View viewObtainView = null;
        for (int i = 0; i < size; i++) {
            viewObtainView = getHybridContainerContextList().get(i).obtainView(xContextProviderFactory);
            if (viewObtainView != null) {
                break;
            }
        }
        return viewObtainView;
    }

    public final String getContainerType(XContextProviderFactory xContextProviderFactory) {
        if (xContextProviderFactory == null) {
            return "unkown";
        }
        int size = INSTANCE.getHybridContainerContextList().size();
        String hybridContainerType = "unkown";
        for (int i = 0; i < size; i++) {
            hybridContainerType = INSTANCE.getHybridContainerContextList().get(i).getHybridContainerType(xContextProviderFactory);
            if (!Intrinsics.areEqual(hybridContainerType, "unkown")) {
                break;
            }
        }
        return hybridContainerType;
    }
}
