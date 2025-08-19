package com.bytedance.android.live.broadcastgame.opengame.runtime;

import X.C1431240nEt;
import X.C1463530o4y;
import X.C1464350o6I;
import X.C1464590o6g;
import X.C1465560o8F;
import X.C1466600o9v;
import X.C1466650oA0;
import X.C1467280oB1;
import X.C1475170oNk;
import X.C1627510sLS;
import X.C183P;
import X.InterfaceC1465010o7M;
import X.InterfaceC1465150o7a;
import X.InterfaceC1465410o80;
import X.InterfaceC1466200o9H;
import X.InterfaceC1466590o9u;
import X.InterfaceC1466620o9x;
import X.InterfaceC1466630o9y;
import X.InterfaceC1466640o9z;
import X.InterfaceC1466690oA4;
import X.InterfaceC1467310oB4;
import X.InterfaceC1476330oPc;
import X.InterfaceC639450Ovs;
import android.content.Context;
import android.graphics.Bitmap;
import com.bytedance.android.live.broadcastgame.api.openplatform.PluginType;
import com.bytedance.android.live.broadcastgame.opengame.auth.OpenBaseAuthService;
import com.bytedance.android.live.broadcastgame.opengame.auth.OpenSonicAuthService;
import com.bytedance.android.live.broadcastgame.opengame.control.OpenPlatformControlService;
import com.bytedance.android.live.broadcastgame.opengame.panel.PanelType;
import com.bytedance.android.live.broadcastgame.opengame.service.AudienceMiniGameIntroCardService;
import com.bytedance.android.live.broadcastgame.opengame.service.CommercialService;
import com.bytedance.android.live.broadcastgame.opengame.service.OpenFeatureIconStateService;
import com.bytedance.android.live.broadcastgame.opengame.service.OpenPlatformMonitorService;
import com.bytedance.android.live.broadcastgame.opengame.service.PanelStateReportService;
import com.bytedance.android.live.broadcastgame.opengame.service.PerformanceDetectionService;
import com.bytedance.android.live.broadcastgame.opengame.service.ReportService;
import com.bytedance.android.live.broadcastgame.opengame.service.SimplePanelStateDispatchService;
import com.bytedance.android.live.broadcastgame.opengame.service.TrackLynxService;
import com.bytedance.android.live.broadcastgame.opengame.service.TrackMiniGameCardService;
import com.bytedance.android.live.broadcastgame.opengame.service.TrackMiniGameService;
import com.bytedance.android.live.broadcastgame.opengame.service.base.PluginServiceImpl;
import com.bytedance.android.live.broadcastgame.opengame.sonicgame.GameCastStrategy;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.model.LinkScreenCastType;
import com.bytedance.android.live.uikit.base.LiveFlavorUtils;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.disposables.Disposable;
import java.lang.annotation.Annotation;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes25.dex */
public final class PluginContext implements InterfaceC1466590o9u, InterfaceC1466620o9x, InterfaceC1466630o9y {
    public static final C1466650oA0 Companion = new Object() { // from class: X.0oA0
    };
    public static final HashSet<Class<? extends InterfaceC1466690oA4>> initServices = SetsKt__SetsKt.hashSetOf(PanelStateReportService.class, SimplePanelStateDispatchService.class, ReportService.class, BootInfoService.class, OpenFeatureIconStateService.class, PerformanceDetectionService.class, OpenPlatformMonitorService.class, OpenPlatformControlService.class, OpenBaseAuthService.class);
    public static final HashMap<PluginType, List<Class<? extends InterfaceC1466690oA4>>> typeService = MapsKt__MapsKt.hashMapOf(TuplesKt.to(PluginType.LYNX, CollectionsKt__CollectionsKt.listOf((Object[]) new Class[]{TrackLynxService.class, CommercialService.class, AudienceMiniGameIntroCardService.class, TrackMiniGameCardService.class})), TuplesKt.to(PluginType.SONIC_GAME, CollectionsKt__CollectionsKt.listOf((Object[]) new Class[]{TrackMiniGameService.class, CommercialService.class, AudienceMiniGameIntroCardService.class, TrackMiniGameCardService.class, OpenSonicAuthService.class})));
    public Map<String, Object> arguments;
    public final Context context;
    public final DataCenter dataCenter;
    public final boolean isAnchor;
    public final boolean isPreview;
    public final InterfaceC639450Ovs liveStream;
    public final Object lock;
    public final InterfaceC1466200o9H messageChannel;
    public final Map<Object, Pair<C1627510sLS, Disposable>> models;
    public InterfaceC1476330oPc openPanel;
    public final Map<String, Object> params;
    public InterfaceC1465410o80 plugin;
    public final InterfaceC1465150o7a pluginDebugger;
    public final C1464590o6g pluginInfo;
    public PluginType pluginType;
    public final InterfaceC1465010o7M runtime;
    public HashMap<Class<?>, Class<? extends InterfaceC1466690oA4>> serviceImplMapping;
    public final Lazy servicePool$delegate;

    @Override // X.InterfaceC1466620o9x
    public void onPanelFromLockScreen() {
    }

    public final Context getContext() {
        return this.context;
    }

    public final DataCenter getDataCenter() {
        return this.dataCenter;
    }

    public final InterfaceC639450Ovs getLiveStream() {
        return this.liveStream;
    }

    public final InterfaceC1466200o9H getMessageChannel() {
        return this.messageChannel;
    }

    public final Map<String, Object> getParams() {
        return this.params;
    }

    public final InterfaceC1465150o7a getPluginDebugger() {
        return this.pluginDebugger;
    }

    public final C1464590o6g getPluginInfo() {
        return this.pluginInfo;
    }

    public final InterfaceC1465010o7M getRuntime() {
        return this.runtime;
    }

    public final boolean isAnchor() {
        return this.isAnchor;
    }

    public final boolean isPreview() {
        return this.isPreview;
    }

    public final InterfaceC1465410o80 getPlugin() {
        InterfaceC1465410o80 interfaceC1465410o80 = this.plugin;
        if (interfaceC1465410o80 == null) {
            return null;
        }
        return interfaceC1465410o80;
    }

    public final long getRoomId() {
        return this.pluginInfo.LJIIIZ;
    }

    private final ConcurrentHashMap<Class<? extends InterfaceC1466690oA4>, Object> getServicePool() {
        return (ConcurrentHashMap) this.servicePool$delegate.getValue();
    }

    public final Context getPanelContext() {
        Context context;
        Object obj = this.openPanel;
        if (!(obj instanceof Context) || (context = (Context) obj) == null) {
            return this.context;
        }
        return context;
    }

    public final PanelType getPanelType() {
        InterfaceC1476330oPc interfaceC1476330oPc = this.openPanel;
        if (interfaceC1476330oPc != null) {
            return interfaceC1476330oPc.getPanelType();
        }
        return null;
    }

    public final Room getRoomInfo() {
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter == null) {
            return null;
        }
        return (Room) dataCenter.get("data_room", (String) null);
    }

    public final boolean isSingleGameCastEnabled() {
        if (this.pluginInfo.LJIILJJIL && isGameCastEnabledInternal()) {
            return true;
        }
        return false;
    }

    public final PluginType getPluginType() {
        PluginType pluginType = this.pluginType;
        if (pluginType != null) {
            return pluginType;
        }
        C1431240nEt c1431240nEt = PluginType.Companion;
        String str = this.pluginInfo.LJI;
        c1431240nEt.getClass();
        PluginType pluginTypeLIZ = C1431240nEt.LIZ(str);
        this.pluginType = pluginTypeLIZ;
        return pluginTypeLIZ;
    }

    public final void startHidePanelOnCasting() {
        InterfaceC1466640o9z interfaceC1466640o9z;
        if (!this.isAnchor) {
            return;
        }
        InterfaceC1465410o80 interfaceC1465410o80 = this.plugin;
        if (interfaceC1465410o80 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("plugin");
            interfaceC1465410o80 = null;
        }
        if ((interfaceC1465410o80 instanceof InterfaceC1466640o9z) && (interfaceC1466640o9z = (InterfaceC1466640o9z) interfaceC1465410o80) != null) {
            interfaceC1466640o9z.LJIIIIZZ();
        }
    }

    public final void stopLinkCastGame() {
        if (!this.isAnchor) {
            return;
        }
        ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).stopLinkCast(LinkScreenCastType.CAST_TYPE_GAME, this.pluginInfo.LIZIZ, false);
    }

    private final boolean isGameCastEnabledInternal() {
        Boolean boolValueOf;
        IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
        if (iInteractService != null) {
            boolValueOf = Boolean.valueOf(iInteractService.isCurrentSceneSupportShowCastEntrance());
        } else {
            boolValueOf = null;
        }
        if (this.isAnchor && !PadConfigUtils.LIZ() && LiveFlavorUtils.isDouyin && Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1466590o9u
    public void hide() {
        Collection<Object> collectionValues = getServicePool().values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        ArrayList arrayList = new ArrayList();
        for (Object obj : collectionValues) {
            if (obj instanceof InterfaceC1466590o9u) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((InterfaceC1466590o9u) it.next()).hide();
        }
    }

    public final boolean isChatroomGameCastEnabled() {
        C1466600o9v c1466600o9v;
        List<C1475170oNk> list;
        C1465560o8F c1465560o8F = this.pluginInfo.LJ;
        if (c1465560o8F != null && (c1466600o9v = c1465560o8F.LIZIZ) != null && (list = c1466600o9v.LIZ) != null) {
            if ((list instanceof Collection) && list.isEmpty()) {
                return false;
            }
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (((C1475170oNk) it.next()).LIZ.equals("doScreencast")) {
                    if (isGameCastEnabledInternal()) {
                        return true;
                    }
                    return false;
                }
            }
            return false;
        }
        return false;
    }

    @Override // X.InterfaceC1466590o9u
    public void launch() {
        Collection<Object> collectionValues = getServicePool().values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        ArrayList arrayList = new ArrayList();
        for (Object obj : collectionValues) {
            if (obj instanceof InterfaceC1466590o9u) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((InterfaceC1466590o9u) it.next()).launch();
        }
    }

    @Override // X.InterfaceC1466630o9y
    public void onAppStartFail() {
        Collection<Object> collectionValues = getServicePool().values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        ArrayList arrayList = new ArrayList();
        for (Object obj : collectionValues) {
            if (obj instanceof InterfaceC1466630o9y) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((InterfaceC1466630o9y) it.next()).onAppStartFail();
        }
    }

    @Override // X.InterfaceC1466630o9y
    public void onAppStartSuc() {
        Collection<Object> collectionValues = getServicePool().values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        ArrayList arrayList = new ArrayList();
        for (Object obj : collectionValues) {
            if (obj instanceof InterfaceC1466630o9y) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((InterfaceC1466630o9y) it.next()).onAppStartSuc();
        }
    }

    @Override // X.InterfaceC1466620o9x
    public void onBackPressed() {
        Collection<Object> collectionValues = getServicePool().values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        ArrayList arrayList = new ArrayList();
        for (Object obj : collectionValues) {
            if (obj instanceof InterfaceC1466620o9x) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((InterfaceC1466620o9x) it.next()).onBackPressed();
        }
    }

    @Override // X.InterfaceC1466620o9x
    public void onPanelCancel() {
        Collection<Object> collectionValues = getServicePool().values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        ArrayList arrayList = new ArrayList();
        for (Object obj : collectionValues) {
            if (obj instanceof InterfaceC1466620o9x) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((InterfaceC1466620o9x) it.next()).onPanelCancel();
        }
    }

    @Override // X.InterfaceC1466620o9x
    public void onPanelCreate() {
        Collection<Object> collectionValues = getServicePool().values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        ArrayList arrayList = new ArrayList();
        for (Object obj : collectionValues) {
            if (obj instanceof InterfaceC1466620o9x) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((InterfaceC1466620o9x) it.next()).onPanelCreate();
        }
    }

    @Override // X.InterfaceC1466620o9x
    public void onPanelInternalDestroy() {
        Collection<Object> collectionValues = getServicePool().values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        ArrayList arrayList = new ArrayList();
        for (Object obj : collectionValues) {
            if (obj instanceof InterfaceC1466620o9x) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((InterfaceC1466620o9x) it.next()).onPanelInternalDestroy();
        }
    }

    @Override // X.InterfaceC1466590o9u
    public void start() {
        Collection<Object> collectionValues = getServicePool().values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        ArrayList arrayList = new ArrayList();
        for (Object obj : collectionValues) {
            if (obj instanceof InterfaceC1466590o9u) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((InterfaceC1466590o9u) it.next()).start();
        }
    }

    @Override // X.InterfaceC1466590o9u
    public void stop() {
        Collection<Object> collectionValues = getServicePool().values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        ArrayList arrayList = new ArrayList();
        for (Object obj : collectionValues) {
            if (obj instanceof InterfaceC1466590o9u) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((InterfaceC1466590o9u) it.next()).stop();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v12, types: [T, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v9, types: [X.0o9r] */
    public final void startLinkCastGame() {
        final int width;
        final int height;
        List<String> list;
        if (!this.isAnchor) {
            return;
        }
        PanelType panelType = getPanelType();
        if (panelType != null) {
            width = panelType.getWidth();
        } else {
            width = 0;
        }
        PanelType panelType2 = getPanelType();
        if (panelType2 != null) {
            height = panelType2.getHeight();
        } else {
            height = 0;
        }
        C1463530o4y c1463530o4yLJ = this.pluginInfo.LJ();
        if (c1463530o4yLJ != null) {
            list = c1463530o4yLJ.c;
        } else {
            list = null;
        }
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = "";
        if (list != null && (!list.isEmpty())) {
            objectRef.element = list.get(0);
        }
        if (width != 0 && height != 0) {
            C1467280oB1.LIZ(this.pluginInfo.LIZIZ, width, height, new InterfaceC1467310oB4() { // from class: X.0o9r
                @Override // X.InterfaceC1467310oB4
                public final void onFail() {
                    ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).startLinkCast(LinkScreenCastType.CAST_TYPE_GAME, this.LIZ.getPluginInfo().LIZIZ, width, height, null, objectRef.element, false);
                }

                @Override // X.InterfaceC1467310oB4
                public final void onSuccess(Bitmap bitmap) {
                    Intrinsics.checkNotNullParameter(bitmap, "bitmap");
                    ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).startLinkCast(LinkScreenCastType.CAST_TYPE_GAME, this.LIZ.getPluginInfo().LIZIZ, width, height, bitmap, objectRef.element, false);
                }
            });
        } else {
            ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).startLinkCast(LinkScreenCastType.CAST_TYPE_GAME, this.pluginInfo.LIZIZ, width, height, null, (String) objectRef.element, false);
        }
    }

    public final void setPanelContext(InterfaceC1476330oPc interfaceC1476330oPc) {
        this.openPanel = interfaceC1476330oPc;
    }

    public final void attachPlugin(InterfaceC1465410o80 plugin) {
        Intrinsics.checkNotNullParameter(plugin, "plugin");
        this.plugin = plugin;
    }

    public final GameCastStrategy getCurrentGameCastStrategy(boolean z) {
        return C1464350o6I.LIZ(this.dataCenter, z);
    }

    public final <T> T getArgument(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        T t2 = (T) this.arguments.get(key);
        if (t2 == null) {
            return null;
        }
        return t2;
    }

    public final void startSingleGameCast(boolean z) {
        InterfaceC1466640o9z interfaceC1466640o9z;
        if (!this.isAnchor) {
            return;
        }
        InterfaceC1465410o80 interfaceC1465410o80 = this.plugin;
        if (interfaceC1465410o80 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("plugin");
            interfaceC1465410o80 = null;
        }
        if ((interfaceC1465410o80 instanceof InterfaceC1466640o9z) && (interfaceC1466640o9z = (InterfaceC1466640o9z) interfaceC1465410o80) != null) {
            interfaceC1466640o9z.LJII(z);
        }
    }

    public final void stopSingleGameCast(boolean z) {
        InterfaceC1466640o9z interfaceC1466640o9z;
        if (!this.isAnchor) {
            return;
        }
        InterfaceC1465410o80 interfaceC1465410o80 = this.plugin;
        if (interfaceC1465410o80 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("plugin");
            interfaceC1465410o80 = null;
        }
        if ((interfaceC1465410o80 instanceof InterfaceC1466640o9z) && (interfaceC1466640o9z = (InterfaceC1466640o9z) interfaceC1465410o80) != null) {
            interfaceC1466640o9z.LIZ(z);
        }
    }

    private final <T extends InterfaceC1466690oA4> void onInitService(Class<T> cls) {
        if (getServicePool().containsKey(cls)) {
            return;
        }
        synchronized (this.lock) {
            ConcurrentHashMap<Class<? extends InterfaceC1466690oA4>, Object> servicePool = getServicePool();
            T tNewInstance = cls.getConstructor(PluginContext.class).newInstance(this);
            Intrinsics.checkNotNull(tNewInstance, "null cannot be cast to non-null type T of com.bytedance.android.live.broadcastgame.opengame.runtime.PluginContext.onInitService");
            T t2 = tNewInstance;
            t2.onServiceInit();
            servicePool.put(cls, t2);
        }
    }

    public final <T extends InterfaceC1466690oA4> T getService(Class<T> service) {
        Intrinsics.checkNotNullParameter(service, "service");
        Class<T> cls = (Class) this.serviceImplMapping.get(service);
        if (cls != null) {
            service = cls;
        }
        if (getServicePool().containsKey(service)) {
            Object obj = getServicePool().get(service);
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type T of com.bytedance.android.live.broadcastgame.opengame.runtime.PluginContext.getService");
            return (T) obj;
        }
        onInitService(service);
        Object obj2 = getServicePool().get(service);
        Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type T of com.bytedance.android.live.broadcastgame.opengame.runtime.PluginContext.getService");
        return (T) obj2;
    }

    @Override // X.InterfaceC1466590o9u
    public void show(Map<String, String> map) {
        Collection<Object> collectionValues = getServicePool().values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        ArrayList arrayList = new ArrayList();
        for (Object obj : collectionValues) {
            if (obj instanceof InterfaceC1466590o9u) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((InterfaceC1466590o9u) it.next()).show(map);
        }
    }

    private final <T extends InterfaceC1466690oA4> void initService(Class<T> cls) {
        Class<? extends InterfaceC1466690oA4> clsAnchorService;
        Annotation[] annotations = cls.getAnnotations();
        Intrinsics.checkNotNullExpressionValue(annotations, "getAnnotations(...)");
        int length = annotations.length - 1;
        if (length >= 0) {
            while (true) {
                int i = length - 1;
                Annotation annotation = annotations[length];
                if (annotation instanceof PluginServiceImpl) {
                    if (annotation != null && (annotation instanceof PluginServiceImpl)) {
                        if (!this.isAnchor && !this.isPreview) {
                            clsAnchorService = ((PluginServiceImpl) annotation).audienceService();
                        } else {
                            clsAnchorService = ((PluginServiceImpl) annotation).anchorService();
                        }
                        if (!cls.isAssignableFrom(clsAnchorService)) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(clsAnchorService.getCanonicalName());
                            sb.append(" is no a subClass for ");
                            sb.append(cls.getCanonicalName());
                            ALogger.e("PluginContext", StringBuilderCache.release(sb));
                            return;
                        }
                        this.serviceImplMapping.put(cls, clsAnchorService);
                        onInitService(clsAnchorService);
                        return;
                    }
                } else if (i < 0) {
                    break;
                } else {
                    length = i;
                }
            }
        }
        onInitService(cls);
    }

    @Override // X.InterfaceC1466590o9u
    public void fail(String error) {
        Intrinsics.checkNotNullParameter(error, "error");
        Collection<Object> collectionValues = getServicePool().values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        ArrayList arrayList = new ArrayList();
        for (Object obj : collectionValues) {
            if (obj instanceof InterfaceC1466590o9u) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((InterfaceC1466590o9u) it.next()).fail(error);
        }
    }

    @Override // X.InterfaceC1466630o9y
    public void passMessage(Object data) {
        Intrinsics.checkNotNullParameter(data, "data");
        Collection<Object> collectionValues = getServicePool().values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        ArrayList arrayList = new ArrayList();
        for (Object obj : collectionValues) {
            if (obj instanceof InterfaceC1466630o9y) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((InterfaceC1466630o9y) it.next()).passMessage(data);
        }
    }

    public final void setArgument(String key, Object value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        this.arguments.put(key, value);
    }

    public final synchronized <T extends C1627510sLS> T getModel(Object obj, Class<T> cls) {
        Intrinsics.checkNotNullParameter(cls, "cls");
        Pair<C1627510sLS, Disposable> pair = this.models.get(obj);
        if (pair != null) {
            C1627510sLS first = pair.getFirst();
            T t2 = null;
            if (!cls.isAssignableFrom(first.getClass())) {
                first = null;
            }
            if (first instanceof C1627510sLS) {
                t2 = (T) first;
            }
            return t2;
        }
        Pair<C1627510sLS, Disposable> pairLIZ = C183P.LIZ(new ALambdaS850S0100000_19(cls, (Class<Object>) 29));
        this.models.put(obj, pairLIZ);
        return (T) pairLIZ.getFirst();
    }

    public PluginContext(Context context, DataCenter dataCenter, InterfaceC1465150o7a interfaceC1465150o7a, InterfaceC1465010o7M runtime, InterfaceC1466200o9H interfaceC1466200o9H, C1464590o6g pluginInfo, Map<String, ? extends Object> params, boolean z, boolean z2, InterfaceC639450Ovs interfaceC639450Ovs) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(runtime, "runtime");
        Intrinsics.checkNotNullParameter(pluginInfo, "pluginInfo");
        Intrinsics.checkNotNullParameter(params, "params");
        this.context = context;
        this.dataCenter = dataCenter;
        this.pluginDebugger = interfaceC1465150o7a;
        this.runtime = runtime;
        this.messageChannel = interfaceC1466200o9H;
        this.pluginInfo = pluginInfo;
        this.params = params;
        this.isAnchor = z;
        this.isPreview = z2;
        this.liveStream = interfaceC639450Ovs;
        this.lock = new Object();
        this.serviceImplMapping = new HashMap<>();
        this.servicePool$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(77));
        this.models = new LinkedHashMap();
        this.arguments = new LinkedHashMap();
        Iterator<Class<? extends InterfaceC1466690oA4>> it = initServices.iterator();
        while (it.hasNext()) {
            initService(it.next());
        }
        List<Class<? extends InterfaceC1466690oA4>> list = typeService.get(getPluginType());
        if (list != null) {
            for (Class<? extends InterfaceC1466690oA4> cls : list) {
                initService(cls);
                Iterator<Class<? extends InterfaceC1466690oA4>> it2 = initServices.iterator();
                while (it2.hasNext()) {
                    Class<? extends InterfaceC1466690oA4> next = it2.next();
                    if (next.isAssignableFrom(cls)) {
                        this.serviceImplMapping.put(next, cls);
                    }
                }
            }
        }
    }
}
