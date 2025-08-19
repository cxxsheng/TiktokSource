package X;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.kit.resourceloader.loader.LoaderUtil;
import com.bytedance.ies.bullet.service.base.IKitService;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.service.base.ResourceFrom;
import com.bytedance.ies.bullet.service.base.ResourceInfo;
import com.bytedance.ies.bullet.service.base.api.BaseServiceContext;
import com.bytedance.ies.bullet.service.base.impl.ServiceCenter;
import com.bytedance.ies.bullet.service.base.lynx.ILynxKitService;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XBridgeRegister;
import com.bytedance.ies.xbridge.XCollectionsKt;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.api.IContainerIDProvider;
import com.bytedance.ies.xbridge.event.bridge.XPublishEventMethod;
import com.bytedance.ies.xbridge.event.bridge.XSubscribeEventMethod;
import com.bytedance.ies.xbridge.event.bridge.XUnsubscribeEventMethod;
import com.bytedance.ies.xbridge.model.context.XContextProviderFactory;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.bridge.js.delegate.JsCallInterceptor;
import com.bytedance.ug.sdk.luckycat.impl.manager.LuckyCatConfigManager;
import com.bytedance.ug.sdk.luckycat.impl.manager.LuckyCatSettingsManger;
import com.bytedance.ug.sdk.luckycat.service.flower.IFlowerService;
import com.bytedance.ug.sdk.service.UgServiceMgr;
import com.lynx.tasm.LynxView;
import com.lynx.tasm.LynxViewClient;
import com.lynx.tasm.TemplateData;
import com.ss.android.ugc.aweme.R;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.regex.Matcher;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0pgi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public abstract class AbstractC1525370pgi implements InterfaceC1155450g44 {
    public IKitViewService a;
    public BaseServiceContext b;
    public View c;
    public String d;
    public List<Class<? extends XBridgeMethod>> f;
    public XContextProviderFactory g;
    public InterfaceC1151290fxM h;
    public boolean j;
    public final Activity k;
    public final InterfaceC1152050fya l;

    /* renamed from: m, reason: collision with root package name */
    public final InterfaceC1525420pgn f3400m;
    public final C1158480g8x n;
    public final C1511870pKw e = new C1511870pKw();
    public final C1525400pgl i = new IContainerIDProvider() { // from class: X.0pgl
        @Override // com.bytedance.ies.xbridge.api.IContainerIDProvider
        public final String provideContainerID() {
            return this.LIZ.l.getContainerID();
        }
    };

    @Override // X.InterfaceC1155450g44
    public final void LIZJ() {
    }

    public LynxViewClient LJ() {
        return null;
    }

    public C1527310pjq LJFF() {
        return null;
    }

    @Override // X.InterfaceC1155450g44
    public final void onClose() {
    }

    @Override // X.InterfaceC1155450g44
    public final void onOpen() {
    }

    @Override // X.InterfaceC1155450g44
    public View getRealView() {
        return this.c;
    }

    @Override // X.InterfaceC1155450g44
    public final boolean isShowing() {
        return this.j;
    }

    @Override // X.InterfaceC1155450g44
    public void onHide() {
        IKitViewService iKitViewService = this.a;
        if (iKitViewService != null) {
            iKitViewService.onHide();
        }
        this.j = false;
    }

    @Override // X.InterfaceC1155450g44
    public void onShow() {
        IKitViewService iKitViewService = this.a;
        if (iKitViewService != null) {
            iKitViewService.onShow();
        }
        this.j = true;
    }

    @Override // X.InterfaceC1155450g44
    public void destroy() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("destroy ");
        sb.append(this.a);
        C1160410gC4.LIZJ("LuckyCatLynxFragment", StringBuilderCache.release(sb));
        IKitViewService iKitViewService = this.a;
        if (iKitViewService != null) {
            IKitViewService.DefaultImpls.destroy$default(iKitViewService, false, 1, null);
        }
        LinkedBlockingDeque<JsCallInterceptor> linkedBlockingDeque = C1509910pHm.LIZ;
        C1511870pKw c1511870pKw = this.e;
        if (c1511870pKw != null) {
            LinkedBlockingDeque<JsCallInterceptor> linkedBlockingDeque2 = C1509910pHm.LIZ;
            if (linkedBlockingDeque2.contains(c1511870pKw)) {
                linkedBlockingDeque2.remove(c1511870pKw);
            }
            c1511870pKw.LIZIZ();
        }
        InterfaceC1151290fxM interfaceC1151290fxM = this.h;
        if (interfaceC1151290fxM != null) {
            interfaceC1151290fxM.onDestroy();
        }
    }

    public final void LIZLLL() {
        View viewRealView;
        List<Class<? extends XBridgeMethod>> list;
        C1160410gC4.LIZJ("LuckycatContainer", "try init lynx in LuckyCatLynxView start");
        C1158280g8d.LIZIZ.LIZ();
        C1160410gC4.LIZJ("LuckycatContainer", "try init lynx in LuckyCatLynxView finished");
        XContextProviderFactory xContextProviderFactory = new XContextProviderFactory();
        xContextProviderFactory.registerWeakHolder(Context.class, this.k);
        xContextProviderFactory.registerWeakHolder(InterfaceC1152050fya.class, this.l);
        this.h = LuckyCatConfigManager.getInstance().createAppDownloadManager(new InterfaceC1525430pgo() { // from class: X.0g7R
            @Override // X.InterfaceC1525430pgo
            public final void LIZ(JSONObject jSONObject) {
                if (Intrinsics.areEqual("luckycatEventDownloadStatus", "luckycatEventDownloadStatus")) {
                    this.LIZ.sendEvent("luckycatOnDownloadStatusChang", jSONObject);
                } else {
                    this.LIZ.sendEvent("luckycatEventDownloadStatus", jSONObject);
                }
                C1159330gAK.LIZJ("down_load", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
            }
        });
        xContextProviderFactory.registerWeakHolder(InterfaceC1151290fxM.class, this.h);
        xContextProviderFactory.registerWeakHolder(InterfaceC1155450g44.class, this);
        xContextProviderFactory.registerWeakHolder(IContainerIDProvider.class, this.i);
        xContextProviderFactory.registerHolder(XBridgeMethod.JsEventDelegate.class, new XBridgeMethod.JsEventDelegate() { // from class: X.0g7V
            @Override // com.bytedance.ies.xbridge.XBridgeMethod.JsEventDelegate
            public final void sendJsEvent(String str, XReadableMap xReadableMap) throws JSONException {
                Map<String, Object> objectMap;
                Set<String> setKeySet;
                if (!StringsKt__StringsKt.isBlank(str)) {
                    JSONObject jSONObject = new JSONObject();
                    if (xReadableMap != null && (objectMap = XCollectionsKt.toObjectMap(xReadableMap)) != null && (setKeySet = objectMap.keySet()) != null) {
                        for (String str2 : setKeySet) {
                            jSONObject.put(str2, objectMap.get(str2));
                        }
                    }
                    AbstractC1525370pgi abstractC1525370pgi = this.LIZ;
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("data", jSONObject);
                    abstractC1525370pgi.sendEvent(str, jSONObject2.put("code", 1));
                }
            }
        });
        this.g = xContextProviderFactory;
        C1160410gC4.LIZJ("LuckycatContainer", "initContextProviderFactory finished");
        LinkedBlockingDeque<JsCallInterceptor> linkedBlockingDeque = C1509910pHm.LIZ;
        C1509910pHm.LIZ(this.e);
        XBridgeRegister xBridgeRegister = new XBridgeRegister();
        List<Class<? extends XBridgeMethod>> listLIZJ = C1155940g4r.LIZJ(false);
        this.f = listLIZJ;
        listLIZJ.add(XUnsubscribeEventMethod.class);
        List<Class<? extends XBridgeMethod>> list2 = this.f;
        if (list2 != null) {
            list2.add(XSubscribeEventMethod.class);
        }
        List<Class<? extends XBridgeMethod>> list3 = this.f;
        if (list3 != null) {
            list3.add(XPublishEventMethod.class);
        }
        Class<? extends XBridgeMethod> fetchXBridge = C1156000g4x.b.getFetchXBridge();
        if (fetchXBridge != null && (list = this.f) != null) {
            list.add(fetchXBridge);
        }
        List<Class<? extends XBridgeMethod>> list4 = this.f;
        if (list4 != null) {
            Iterator<T> it = list4.iterator();
            while (it.hasNext()) {
                Class cls = (Class) it.next();
                if (cls != null) {
                    final XBridgeMethod xBridgeMethod = (XBridgeMethod) cls.newInstance();
                    xBridgeRegister.LIZJ(new InterfaceC1426230n6o() { // from class: X.0pgk
                        @Override // X.InterfaceC1426230n6o
                        public final XBridgeMethod provideMethod() {
                            xBridgeMethod.setProviderFactory(this.g);
                            XBridgeMethod bridgeMethod = xBridgeMethod;
                            Intrinsics.checkExpressionValueIsNotNull(bridgeMethod, "bridgeMethod");
                            return bridgeMethod;
                        }
                    }, xBridgeMethod.getName());
                } else {
                    throw new TypeCastException("null cannot be cast to non-null type java.lang.Class<out com.bytedance.ies.xbridge.XBridgeMethod>");
                }
            }
        }
        C1511870pKw c1511870pKw = this.e;
        for (Map.Entry<String, InterfaceC1426230n6o> entry : xBridgeRegister.LIZ().entrySet()) {
            String key = entry.getKey();
            c1511870pKw.LIZJ(key, new C1511890pKy(key, entry.getValue().provideMethod(), this.e));
        }
        IFlowerService iFlowerService = (IFlowerService) UgServiceMgr.get(IFlowerService.class);
        if (iFlowerService != null) {
            iFlowerService.LJJ();
        }
        C1160410gC4.LIZJ("LuckycatContainer", "registerXBridges finished");
        IKitService iKitService = (IKitService) ServiceCenter.Companion.instance().get("luckycat", ILynxKitService.class);
        if (iKitService != null && iKitService.ready()) {
            BaseServiceContext baseServiceContext = new BaseServiceContext(this.k, this.l.isDebug());
            this.b = baseServiceContext;
            baseServiceContext.LIZJ.LIZJ(InterfaceC1525420pgn.class, this.f3400m);
            baseServiceContext.LIZJ.LIZJ(AbstractC1525370pgi.class, this);
            IKitViewService iKitViewServiceCreateKitView = iKitService.createKitView(new C1521720pap(baseServiceContext, "luckycat"));
            this.a = iKitViewServiceCreateKitView;
            if (iKitViewServiceCreateKitView != null) {
                iKitViewServiceCreateKitView.ensureViewCreated();
            }
            IKitViewService iKitViewService = this.a;
            if (iKitViewService != null) {
                viewRealView = iKitViewService.realView();
            } else {
                viewRealView = null;
            }
            this.c = viewRealView;
            if (viewRealView != null) {
                viewRealView.setTag(R.id.p_o_res_0x7f0a6bd3, "lynxview_tag");
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("real lynx view : ");
            sb.append(this.c);
            sb.append(" is ready ");
            sb.append(iKitService.ready());
            sb.append("  bid: ");
            sb.append(iKitService.getBid());
            StringBuilderCache.release(sb);
            C1511870pKw c1511870pKw2 = this.e;
            View view = this.c;
            c1511870pKw2.getClass();
            c1511870pKw2.LIZJ = new WeakReference<>(view);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("create ");
            sb2.append(this.a);
            sb2.append(' ');
            sb2.append(this.c);
            C1160410gC4.LIZJ("LuckycatContainer", StringBuilderCache.release(sb2));
        }
    }

    @Override // X.InterfaceC1155450g44
    public void loadUrl(String str) {
        Object objCreateFailure;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("load url ");
        sb.append(str);
        StringBuilderCache.release(sb);
        this.d = str;
        C1511870pKw c1511870pKw = this.e;
        String containerID = this.l.getContainerID();
        C1511900pKz c1511900pKz = c1511870pKw.LIZLLL;
        c1511900pKz.getClass();
        try {
            objCreateFailure = Uri.parse(str);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.lu.ly.br.BridgeCallMonitor", "att", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        c1511900pKz.LIZIZ = (Uri) objCreateFailure;
        c1511900pKz.LIZ = containerID;
        IKitViewService iKitViewService = this.a;
        if (iKitViewService != null) {
            IKitViewService.DefaultImpls.load$default(iKitViewService, str, null, 2, null);
        }
        if (this.a == null) {
            C1156380g5Z.onAppLogEvent("ug_sdk_luckycat_lynx_delegate_error_event", new JSONObject());
        }
    }

    @Override // X.InterfaceC1155450g44
    public final void setGlobalProps(Map<String, ? extends Object> map) {
        View view = this.c;
        if (!(view instanceof LynxView)) {
            view = null;
        }
        LynxView lynxView = (LynxView) view;
        if (lynxView != null) {
            lynxView.setGlobalProps(map);
        }
        Set<Map.Entry<String, ? extends Object>> setEntrySet = map.entrySet();
        if (setEntrySet != null) {
            Iterator<T> it = setEntrySet.iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("key ");
                sb.append((String) entry.getKey());
                sb.append(" value ");
                sb.append(entry.getValue());
                StringBuilderCache.release(sb);
            }
        }
    }

    @Override // X.InterfaceC1155450g44
    public final void LIZ(JSONObject jSONObject) {
        C1526580pif c1526580pif;
        String str;
        TemplateData templateData;
        C1506550pCM c1506550pCM;
        BaseServiceContext baseServiceContext = this.b;
        if (baseServiceContext != null && (c1506550pCM = baseServiceContext.LIZJ) != null) {
            c1526580pif = (C1526580pif) c1506550pCM.LIZ(C1526580pif.class);
            if (c1526580pif != null && c1526580pif.LJIL == null) {
                c1526580pif.LJIL = new C617220O2r();
            }
        } else {
            c1526580pif = null;
        }
        LuckyCatSettingsManger luckyCatSettingsManger = C818870Vxa.LIZ;
        Intrinsics.checkExpressionValueIsNotNull(luckyCatSettingsManger, "LuckyCatSettingsManger.getInstance()");
        luckyCatSettingsManger.getClass();
        Object objLJIIJ = luckyCatSettingsManger.LJIIJ("container_config", "data_processor_alias_luckycat");
        if (objLJIIJ instanceof String) {
            str = (String) objLJIIJ;
        } else {
            str = "";
        }
        if (LoaderUtil.INSTANCE.isNotNullOrEmpty(str)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("data processor : ");
            sb.append(str);
            C1160410gC4.LIZJ("LuckyCatLynxFragment", StringBuilderCache.release(sb));
            if (c1526580pif != null) {
                C617220O2r c617220O2r = c1526580pif.LJIL;
                if (c617220O2r != null && (templateData = c617220O2r.LIZ) != null) {
                    templateData.markState(str);
                }
            } else {
                return;
            }
        } else if (c1526580pif == null) {
            return;
        }
        C617220O2r c617220O2r2 = c1526580pif.LJIL;
        if (c617220O2r2 != null) {
            Iterator<String> itKeys = jSONObject.keys();
            Intrinsics.checkExpressionValueIsNotNull(itKeys, "data.keys()");
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                Object objOpt = jSONObject.opt(next);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("template data key : ");
                sb2.append(next);
                sb2.append(" value ");
                sb2.append(objOpt);
                StringBuilderCache.release(sb2);
                if (next != null && !StringsKt__StringsKt.isBlank(next)) {
                    if (objOpt instanceof JSONObject) {
                        c617220O2r2.LIZ(next, C1516320pS7.LIZIZ((JSONObject) objOpt));
                    } else if (objOpt instanceof JSONArray) {
                        c617220O2r2.LIZ(next, C1516320pS7.LIZ((JSONArray) objOpt));
                    } else {
                        c617220O2r2.LIZ(next, objOpt);
                    }
                }
            }
        }
    }

    @Override // X.InterfaceC1155450g44
    public final void registerXBridges(final List<Class<? extends XBridgeMethod>> list) throws JSONException {
        JSONArray jSONArray = new JSONArray();
        XBridgeRegister xBridgeRegister = new XBridgeRegister();
        ArrayList arrayList = new ArrayList();
        if (list.size() > 0) {
            arrayList.addAll(list);
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Class<? extends XBridgeMethod> cls = (Class) it.next();
            final XBridgeMethod xBridgeMethod = (XBridgeMethod) cls.newInstance();
            jSONArray.put(xBridgeMethod.getName());
            List<Class<? extends XBridgeMethod>> list2 = this.f;
            if (list2 != null && !list2.contains(cls)) {
                List<Class<? extends XBridgeMethod>> list3 = this.f;
                if (list3 != null) {
                    list3.add(cls);
                }
                xBridgeRegister.LIZJ(new InterfaceC1426230n6o() { // from class: X.0pgj
                    @Override // X.InterfaceC1426230n6o
                    public final XBridgeMethod provideMethod() {
                        xBridgeMethod.setProviderFactory(this.g);
                        XBridgeMethod bridgeMethod = xBridgeMethod;
                        Intrinsics.checkExpressionValueIsNotNull(bridgeMethod, "bridgeMethod");
                        return bridgeMethod;
                    }
                }, xBridgeMethod.getName());
            }
        }
        C1511870pKw c1511870pKw = this.e;
        for (Map.Entry<String, InterfaceC1426230n6o> entry : xBridgeRegister.LIZ().entrySet()) {
            String key = entry.getKey();
            c1511870pKw.LIZJ(key, new C1511890pKy(key, entry.getValue().provideMethod(), this.e));
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("code", 1);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("bridges", jSONArray);
            jSONObject.put("data", jSONObject2);
            jSONObject.put("msg", "success");
            sendEvent("luckycatRegisterXBridges", jSONObject);
            C1156380g5Z.onAppLogEvent("ug_sdk_luckycat_register_xbridge", jSONObject2);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.ug.sd.lu.ly.ui.BaseLuckyCatLynxView", "sendRegisterXBridgeEvent", "org/json/JSONException", ProfileManager.VERSION);
            e.getMessage();
        }
    }

    @Override // X.InterfaceC1155450g44
    public final C1156400g5b LIZIZ(String str) throws NumberFormatException {
        Object cache;
        String strName;
        String strGroup;
        InterfaceC1525420pgn interfaceC1525420pgn;
        String strLIZIZ = null;
        if (str == null) {
            return null;
        }
        BaseServiceContext baseServiceContext = this.b;
        if (baseServiceContext != null && (interfaceC1525420pgn = (InterfaceC1525420pgn) baseServiceContext.getDependency(InterfaceC1525420pgn.class)) != null) {
            cache = interfaceC1525420pgn.getCache();
        } else {
            cache = null;
        }
        if (cache instanceof ResourceInfo) {
            ResourceInfo resourceInfo = (ResourceInfo) cache;
            if (Intrinsics.areEqual(resourceInfo.getSrcUri().toString(), str)) {
                C1156400g5b c1156400g5b = new C1156400g5b();
                Intrinsics.checkExpressionValueIsNotNull(resourceInfo.getSrcUri().toString(), "info.srcUri.toString()");
                c1156400g5b.LIZ = resourceInfo.getFilePath();
                ResourceFrom from = resourceInfo.getFrom();
                if (from == null || (strName = from.name()) == null) {
                    strName = "";
                }
                c1156400g5b.LIZIZ = strName;
                if (resourceInfo.getVersion() != 0) {
                    c1156400g5b.LIZJ = resourceInfo.getVersion();
                } else {
                    if (!TextUtils.isEmpty(resourceInfo.getChannel())) {
                        C1156280g5P c1156280g5P = C1156280g5P.b;
                        String defaultGeckoKey = c1156280g5P.getDefaultGeckoKey();
                        if (!TextUtils.isEmpty(defaultGeckoKey)) {
                            InterfaceC1156210g5I geckoClient = c1156280g5P.getGeckoClient(defaultGeckoKey);
                            if (geckoClient != null) {
                                strLIZIZ = geckoClient.LIZIZ(resourceInfo.getChannel());
                            }
                            try {
                                Long lValueOf = Long.valueOf(strLIZIZ);
                                Intrinsics.checkExpressionValueIsNotNull(lValueOf, "java.lang.Long.valueOf(version)");
                                c1156400g5b.LIZJ = lValueOf.longValue();
                            } catch (NumberFormatException e) {
                                CatcherTrace.reportThrowable(e, "c.b.ug.sd.lu.ly.ui.BaseLuckyCatLynxView", "getResourceInfoByUrl", "java/lang/NumberFormatException", ProfileManager.VERSION);
                            }
                        }
                    }
                    if (c1156400g5b.LIZJ == 0) {
                        try {
                            if (((ResourceInfo) cache).getFilePath() != null) {
                                StringBuilder sb = StringBuilderCache.get();
                                String str2 = File.separator;
                                sb.append(str2);
                                sb.append("\\d+");
                                sb.append(str2);
                                sb.append("res");
                                Matcher matcher = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile(StringBuilderCache.release(sb)).matcher(((ResourceInfo) cache).getFilePath());
                                if (matcher.find() && matcher.groupCount() == 0 && (strGroup = matcher.group()) != null) {
                                    Intrinsics.checkExpressionValueIsNotNull(str2, "File.separator");
                                    Long lValueOf2 = Long.valueOf(StringsKt__StringsJVMKt.replace$default(StringsKt__StringsJVMKt.replace$default(strGroup, str2, "", false, 4, (Object) null), "res", "", false, 4, (Object) null));
                                    Intrinsics.checkExpressionValueIsNotNull(lValueOf2, "java.lang.Long.valueOf(version)");
                                    c1156400g5b.LIZJ = lValueOf2.longValue();
                                    return c1156400g5b;
                                }
                            }
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.ug.sd.lu.ly.ui.BaseLuckyCatLynxView", "getResourceInfoByUrl", "java/lang/Throwable", ProfileManager.VERSION);
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("getResourceInfoByUrl err=");
                            sb2.append(th);
                            StringBuilderCache.release(sb2);
                            return c1156400g5b;
                        }
                    }
                }
                return c1156400g5b;
            }
        }
        return null;
    }

    @Override // X.InterfaceC1155450g44
    public final void updateScreenMetrics(int i, int i2) {
        View view;
        if (i > 0 && i2 > 0 && (view = this.c) != null) {
            if (!(view instanceof LynxView)) {
                view = null;
            }
            LynxView lynxView = (LynxView) view;
            if (lynxView != null) {
                lynxView.updateScreenMetrics(i, i2);
                lynxView.requestLayout();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("updateScreenMetrics w:");
                sb.append(i);
                sb.append(" h:");
                sb.append(i2);
                sb.append(" view:");
                sb.append(lynxView);
                C1160410gC4.LIZJ("LuckyCatLynxFragment", StringBuilderCache.release(sb));
            }
        }
    }

    @Override // X.InterfaceC1155450g44
    public final void sendEvent(String str, JSONObject jSONObject) {
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        LuckyCatConfigManager luckyCatConfigManager = LuckyCatConfigManager.getInstance();
        Intrinsics.checkExpressionValueIsNotNull(luckyCatConfigManager, "LuckyCatConfigManager.getInstance()");
        if (luckyCatConfigManager.isDebug()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("try send event : ");
            sb.append(str);
            sb.append("  params : ");
            if (jSONObject != null) {
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            } else {
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
            }
            sb.append(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            StringBuilderCache.release(sb);
        }
        if (!StringsKt__StringsKt.isBlank(str)) {
            ArrayList arrayList = new ArrayList();
            if (jSONObject != null) {
                arrayList.add(C1516320pS7.LIZIZ(jSONObject));
            }
            IKitViewService iKitViewService = this.a;
            if (iKitViewService != null) {
                iKitViewService.sendEvent(str, arrayList);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0pgl] */
    public AbstractC1525370pgi(Activity activity, InterfaceC1152050fya interfaceC1152050fya, InterfaceC1525420pgn interfaceC1525420pgn, C1158480g8x c1158480g8x) {
        this.k = activity;
        this.l = interfaceC1152050fya;
        this.f3400m = interfaceC1525420pgn;
        this.n = c1158480g8x;
    }
}
