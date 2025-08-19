package com.bytedance.android.btm.bridge.bullet.support;

import android.net.Uri;
import android.view.View;
import android.webkit.WebView;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.bridge.IHybridContainerContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.BulletContext;
import com.bytedance.ies.bullet.core.container.IBulletContainer;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.xbridge.model.context.XContextProviderFactory;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Field;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class BulletHybridContainerContext implements IHybridContainerContext {
    public Field bidParamField;
    public final String LYNX_VIEW_CLAZZ_NAME = "com.lynx.tasm.LynxView";
    public final String ANNIEX_LIVE__CLAZZ_NAME = "com.bytedance.android.annie.param.AnnieXLiveContext";
    public final String CONTAINER_BID_PARAMS_CLAZZ_NAME = "com.bytedance.ies.bullet.deprecate.fake.ContainerBidParam";
    public final List<Class<? extends View>> viewClazzList = CollectionsKt__CollectionsKt.mutableListOf(WebView.class);

    @Override // com.bytedance.android.btm.bridge.IHybridContainerContext
    public String getHybridContainerType(XContextProviderFactory xContextProviderFactory) {
        if (obtainView(xContextProviderFactory) != null) {
            if (isLiveContainer(xContextProviderFactory)) {
                return "anniex_live";
            }
            return "bullet";
        }
        return "unkown";
    }

    @Override // com.bytedance.android.btm.bridge.IHybridContainerContext
    public String getPageUrl(XContextProviderFactory xContextProviderFactory) {
        BulletContext bulletContext;
        Uri loadUri;
        IBulletContainer iBulletContainer = (IBulletContainer) xContextProviderFactory.provideInstance(IBulletContainer.class);
        if (iBulletContainer != null && (bulletContext = iBulletContainer.getBulletContext()) != null && (loadUri = bulletContext.getLoadUri()) != null) {
            return loadUri.toString();
        }
        return null;
    }

    private final boolean isLiveContainer(XContextProviderFactory xContextProviderFactory) throws NoSuchFieldException, SecurityException {
        Iterable<Class<?>> iterableKeys;
        ContextProviderFactory contextProviderFactory = (ContextProviderFactory) xContextProviderFactory.provideInstance(ContextProviderFactory.class);
        if (contextProviderFactory != null && (iterableKeys = contextProviderFactory.keys()) != null) {
            for (Class<?> cls : iterableKeys) {
                if (Intrinsics.areEqual(cls.getName(), this.ANNIEX_LIVE__CLAZZ_NAME) && contextProviderFactory.provideInstance(cls) != null) {
                    return true;
                }
                if (Intrinsics.areEqual(cls.getName(), this.CONTAINER_BID_PARAMS_CLAZZ_NAME)) {
                    Object objProvideInstance = contextProviderFactory.provideInstance(cls);
                    try {
                        if (this.bidParamField == null) {
                            Field declaredField = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(this.CONTAINER_BID_PARAMS_CLAZZ_NAME).getDeclaredField("bid");
                            this.bidParamField = declaredField;
                            if (declaredField == null) {
                                Intrinsics.throwNpe();
                            }
                            declaredField.setAccessible(true);
                        }
                        Field field = this.bidParamField;
                        if (field == null) {
                            Intrinsics.throwNpe();
                        }
                        return Intrinsics.areEqual(field.get(objProvideInstance), "webcast");
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.bt.br.bul.sup.BulletHybridContainerContext", "isLiveContainer", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            }
            return false;
        }
        return false;
    }

    @Override // com.bytedance.android.btm.bridge.IHybridContainerContext
    public View obtainView(XContextProviderFactory xContextProviderFactory) {
        ContextProviderFactory contextProviderFactory = (ContextProviderFactory) xContextProviderFactory.provideInstance(ContextProviderFactory.class);
        View view = null;
        if (contextProviderFactory != null) {
            for (Class<?> cls : contextProviderFactory.keys()) {
                if (Intrinsics.areEqual(cls.getName(), this.LYNX_VIEW_CLAZZ_NAME)) {
                    Object objProvideInstance = contextProviderFactory.provideInstance(cls);
                    if (objProvideInstance instanceof View) {
                        return (View) objProvideInstance;
                    }
                }
            }
            Iterator<Class<? extends View>> it = this.viewClazzList.iterator();
            while (it.hasNext() && (view = (View) contextProviderFactory.provideInstance(it.next())) == null) {
            }
            Iterator<Class<? extends View>> it2 = HybridViewClassManager.INSTANCE.getViewList().iterator();
            while (it2.hasNext() && (view = (View) contextProviderFactory.provideInstance(it2.next())) == null) {
            }
        }
        return view;
    }
}
