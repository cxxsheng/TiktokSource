package com.bytedance.android.live.liveinteract.plantform.dynamicframe;

import X.C0C7J;
import X.C0E5W;
import X.C0Q2G;
import X.C307660Buz;
import X.C668340Q3h;
import X.C668970Q5s;
import X.InterfaceC314510CEk;
import X.InterfaceC668390Q3m;
import android.content.Context;
import android.content.MutableContextWrapper;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.annie.business.container.AnnieXLiveCard;
import com.bytedance.android.live.browser.IBaseBrowserService;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.liveinteract.plantform.dynamicframe.MultiLinkFeedHybridCardManager;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.utils.IsNotNullOrEmptyKt;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.util.IMultiScenePreviewStatistics;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS846S0100000_15;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class MultiLinkFeedHybridCardManager {
    public final DataCenter LIZ;
    public final ViewGroup LIZIZ;
    public final C0Q2G LIZJ;
    public final int LIZLLL;
    public final IMultiScenePreviewStatistics LJ;
    public final InterfaceC314510CEk LJFF;
    public final String LJI;
    public InterfaceC668390Q3m LJII;
    public InterfaceC668390Q3m LJIIIIZZ;
    public final ArrayList<JsonObject> LJIIIZ;
    public final ArrayList<JsonObject> LJIIJ;
    public JsonObject LJIIJJI;
    public final boolean LJIIL;

    public final void LJIIIIZZ() {
        Iterator<JsonObject> it = this.LJIIIZ.iterator();
        while (it.hasNext()) {
            JsonObject next = it.next();
            InterfaceC668390Q3m interfaceC668390Q3m = this.LJII;
            if (interfaceC668390Q3m != null) {
                interfaceC668390Q3m.sendJsEvent("onLinkmicStatusChange", next);
            }
        }
        this.LJIIIZ.clear();
    }

    public final void LJIIIZ() {
        Iterator<JsonObject> it = this.LJIIJ.iterator();
        while (it.hasNext()) {
            JsonObject next = it.next();
            InterfaceC668390Q3m interfaceC668390Q3m = this.LJIIIIZZ;
            if (interfaceC668390Q3m != null) {
                interfaceC668390Q3m.sendJsEvent("onLinkmicStatusChange", next);
            }
        }
        this.LJIIJ.clear();
    }

    public final void LJ() {
        View viewGQ;
        ALogger.i("MultiLinkFeedHybridCardManager", "MultiLinkMainHybridCardManager onDestroy");
        if (C668970Q5s.LJJIL().LIZIZ()) {
            MultiLinkHybridCardReuseManager multiLinkHybridCardReuseManager = MultiLinkHybridCardReuseManager.LIZ;
            MultiLinkHybridCardReuseManager.LIZLLL(this.LJII, this.LIZ, this.LIZJ.LJIILIIL());
        } else {
            InterfaceC668390Q3m interfaceC668390Q3m = this.LJII;
            if (interfaceC668390Q3m != null) {
                interfaceC668390Q3m.release();
                ViewGroup viewGroup = this.LIZIZ;
                InterfaceC668390Q3m interfaceC668390Q3m2 = this.LJII;
                if (interfaceC668390Q3m2 != null) {
                    viewGQ = interfaceC668390Q3m2.GQ();
                } else {
                    viewGQ = null;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, viewGQ);
            }
        }
        if (C668970Q5s.LJJIL().LJI()) {
            MultiLinkRenderWidgetReuseManager multiLinkRenderWidgetReuseManager = MultiLinkRenderWidgetReuseManager.LIZ;
            MultiLinkRenderWidgetReuseManager.LJI(this.LJIIIIZZ, this.LIZ, this.LIZJ.LJIILIIL());
            return;
        }
        InterfaceC668390Q3m interfaceC668390Q3m3 = this.LJIIIIZZ;
        if (interfaceC668390Q3m3 != null) {
            interfaceC668390Q3m3.FN();
        }
        InterfaceC668390Q3m interfaceC668390Q3m4 = this.LJIIIIZZ;
        if (interfaceC668390Q3m4 != null) {
            interfaceC668390Q3m4.release();
        }
        this.LJIIIIZZ = null;
    }

    public final Map<String, String> LIZ() {
        String anchorId;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        IRoom iRoomLJIILL = this.LIZJ.LJIILL();
        Long lValueOf = null;
        if (iRoomLJIILL != null) {
            lValueOf = Long.valueOf(iRoomLJIILL.getRoomId());
            anchorId = iRoomLJIILL.getAnchorId();
        } else {
            anchorId = null;
        }
        String strLIZJ = C307660Buz.LIZJ();
        if (lValueOf != null) {
            linkedHashMap.put("room_id", String.valueOf(lValueOf.longValue()));
        }
        if (anchorId != null) {
            linkedHashMap.put("anchor_id", anchorId);
        }
        if (IsNotNullOrEmptyKt.isNotNullOrEmpty(strLIZJ) && strLIZJ != null) {
            linkedHashMap.put("user_id", strLIZJ);
        }
        linkedHashMap.put("is_feed", ProfileManager.VERSION);
        String str = this.LJI;
        if (str == null) {
            str = "";
        }
        linkedHashMap.put("enter_from", str);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("获取更新GlobalProps, mHybridCard=");
        sb.append(this.LJII);
        sb.append(", roomId=");
        sb.append(lValueOf);
        sb.append(", anchorId=");
        sb.append(anchorId);
        sb.append(", userId=");
        sb.append(strLIZJ);
        sb.append(", is_feed=1, props=");
        sb.append(linkedHashMap);
        ALogger.i("MultiLinkFeedHybridCardManager", StringBuilderCache.release(sb));
        return linkedHashMap;
    }

    public static Context LIZIZ(MutableContextWrapper mutableContextWrapper) {
        Context baseContext = mutableContextWrapper.getBaseContext();
        if (baseContext instanceof MutableContextWrapper) {
            return LIZIZ((MutableContextWrapper) baseContext);
        }
        Intrinsics.checkNotNull(baseContext);
        return baseContext;
    }

    public static Context LIZJ(Context context) {
        if (C668970Q5s.LJJIL().LIZ() && !(context instanceof MutableContextWrapper)) {
            return new MutableContextWrapper(context);
        }
        return context;
    }

    public final void LJII(JsonObject jsonData) {
        Intrinsics.checkNotNullParameter(jsonData, "jsonData");
        InterfaceC668390Q3m interfaceC668390Q3m = this.LJII;
        if (interfaceC668390Q3m != null) {
            interfaceC668390Q3m.sendJsEvent("onLinkmicStatusChange", jsonData);
        }
        InterfaceC668390Q3m interfaceC668390Q3m2 = this.LJIIIIZZ;
        if (interfaceC668390Q3m2 != null) {
            interfaceC668390Q3m2.sendJsEvent("onLinkmicStatusChange", jsonData);
        }
        InterfaceC668390Q3m interfaceC668390Q3m3 = this.LJII;
        if (interfaceC668390Q3m3 == null || !Intrinsics.areEqual(interfaceC668390Q3m3.vM0(), Boolean.TRUE)) {
            this.LJIIIZ.add(jsonData);
        }
        InterfaceC668390Q3m interfaceC668390Q3m4 = this.LJIIIIZZ;
        if (interfaceC668390Q3m4 == null || !Intrinsics.areEqual(interfaceC668390Q3m4.vM0(), Boolean.TRUE)) {
            this.LJIIJ.add(jsonData);
        }
    }

    public final void LIZLLL(JsonObject jsonObject) {
        boolean z = C668340Q3h.LIZ;
        List listLIZJ = C668340Q3h.LIZJ(this.LIZLLL, this.LIZJ.LJIILL());
        if (listLIZJ == null) {
            listLIZJ = CollectionsKt__CollectionsKt.emptyList();
        }
        JsonArray jsonArray = new JsonArray();
        Iterator it = listLIZJ.iterator();
        while (it.hasNext()) {
            jsonArray.add(new JsonPrimitive((String) it.next()));
        }
        jsonObject.add("dynamic_seat_support_list", jsonArray);
        if (new SSettingKey<Boolean>() { // from class: X.0Q3y
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue().booleanValue()) {
            IRoom iRoomLJIILL = this.LIZJ.LJIILL();
            if (this.LJIIL) {
                if (this.LJIIJJI == null && iRoomLJIILL != null) {
                    this.LJIIJJI = GsonProtectorUtils.toJsonTree(C0E5W.LIZJ, iRoomLJIILL).getAsJsonObject();
                }
                JsonElement jsonElement = this.LJIIJJI;
                if (jsonElement != null) {
                    jsonObject.add("room", jsonElement);
                    return;
                }
                return;
            }
            if (iRoomLJIILL == null) {
                return;
            }
            jsonObject.add("room", GsonProtectorUtils.toJsonTree(C0E5W.LIZJ, iRoomLJIILL).getAsJsonObject());
        }
    }

    public final void LJI(InterfaceC668390Q3m interfaceC668390Q3m) {
        if (interfaceC668390Q3m != null) {
            if (interfaceC668390Q3m.GQ() instanceof AnnieXLiveCard) {
                interfaceC668390Q3m.registerMethod("registerMessage", new BaseStatefulMethod.Provider() { // from class: X.0Piw
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                    public final BaseStatefulMethod provideMethod() {
                        MultiLinkFeedHybridCardManager multiLinkFeedHybridCardManager = this.a;
                        return new C0Q4O(multiLinkFeedHybridCardManager.LIZ, multiLinkFeedHybridCardManager.LIZJ.LJIILIIL());
                    }
                });
            } else {
                interfaceC668390Q3m.registerMethod("registerMessage", new BaseStatefulMethod.Provider(this) { // from class: com.bytedance.android.live.liveinteract.plantform.dynamicframe.MultiLinkFeedHybridCardManager$registerMethods$3
                    public final Lazy a;

                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                    public final BaseStatefulMethod<?, ?> provideMethod() {
                        return (BaseStatefulMethod) this.a.getValue();
                    }

                    {
                        this.a = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS846S0100000_15(this, 179));
                    }
                });
            }
            interfaceC668390Q3m.Z90();
            interfaceC668390Q3m.registerMethod("registerMessageLatch", new BaseStatefulMethod.Provider() { // from class: X.0Piy
                @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                public final BaseStatefulMethod provideMethod() {
                    return ((IBaseBrowserService) ServiceManager.LJIIJ(IBaseBrowserService.class)).provideRegisterMessageLatchMethod(this.a.LIZ);
                }
            });
            interfaceC668390Q3m.registerMethod("registerWrds", new BaseStatefulMethod.Provider() { // from class: X.0Pmu
                @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                public final BaseStatefulMethod provideMethod() {
                    return new C670610QCa(this.a.LIZJ.LJIILIIL());
                }
            });
            interfaceC668390Q3m.registerMethod("updateLinkmicStatus", new BaseStatefulMethod.Provider() { // from class: X.0Pf6
                @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                public final BaseStatefulMethod provideMethod() {
                    return new C0Q34(true, (C654240Ped) null, 6);
                }
            });
            interfaceC668390Q3m.registerMethod("reportAggregateALog", new BaseStatefulMethod.Provider() { // from class: X.0Bsl
                @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                public final BaseStatefulMethod provideMethod() {
                    return new C306300Bsn();
                }
            });
            interfaceC668390Q3m.registerMethod("getLinkmicStatus", new BaseStatefulMethod.Provider() { // from class: X.0BsZ
                @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                public final BaseStatefulMethod provideMethod() {
                    return new C0C3J(null);
                }
            });
            interfaceC668390Q3m.registerMethod("reportLinkmicStatus", new BaseStatefulMethod.Provider() { // from class: X.0Bm9
                @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                public final BaseStatefulMethod provideMethod() {
                    return new C0B7C();
                }
            });
            interfaceC668390Q3m.registerMethod("live.updateViewInLiveBg", new BaseStatefulMethod.Provider() { // from class: X.0PHV
                @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                public final BaseStatefulMethod provideMethod() {
                    return new C0PHT(true, this.a.LJFF);
                }
            });
        }
    }

    public final void LJIIJ(InterfaceC668390Q3m interfaceC668390Q3m) {
        String anchorId;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        IRoom iRoomLJIILL = this.LIZJ.LJIILL();
        Long lValueOf = null;
        if (iRoomLJIILL != null) {
            lValueOf = Long.valueOf(iRoomLJIILL.getRoomId());
            anchorId = iRoomLJIILL.getAnchorId();
        } else {
            anchorId = null;
        }
        String strLIZJ = C307660Buz.LIZJ();
        if (lValueOf != null) {
            linkedHashMap.put("room_id", String.valueOf(lValueOf.longValue()));
        }
        if (anchorId != null) {
            linkedHashMap.put("anchor_id", anchorId);
        }
        if (IsNotNullOrEmptyKt.isNotNullOrEmpty(strLIZJ) && strLIZJ != null) {
            linkedHashMap.put("user_id", strLIZJ);
        }
        linkedHashMap.put("is_feed", ProfileManager.VERSION);
        String str = this.LJI;
        if (str == null) {
            str = "";
        }
        linkedHashMap.put("enter_from", str);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("更新GlobalProps, mHybridCard=");
        sb.append(this.LJII);
        sb.append(", roomId=");
        sb.append(lValueOf);
        sb.append(", anchorId=");
        sb.append(anchorId);
        sb.append(", userId=");
        sb.append(strLIZJ);
        sb.append(", is_feed=1, props=");
        sb.append(linkedHashMap);
        ALogger.i("MultiLinkFeedHybridCardManager", StringBuilderCache.release(sb));
        if (interfaceC668390Q3m != null) {
            interfaceC668390Q3m.updateGlobalProps(linkedHashMap);
        }
    }

    public static void LJFF(Context context, View view) {
        Context context2;
        if (view != null) {
            context2 = view.getContext();
        } else {
            context2 = null;
        }
        if (C668970Q5s.LJJIL().LIZ() && (context2 instanceof MutableContextWrapper)) {
            MutableContextWrapper mutableContextWrapper = (MutableContextWrapper) context2;
            if (!Intrinsics.areEqual(mutableContextWrapper.getBaseContext(), context)) {
                if (C0C7J.LIZ.getValue().enableMemoryLeakFix() && (context instanceof MutableContextWrapper)) {
                    context = LIZIZ((MutableContextWrapper) context);
                }
                mutableContextWrapper.setBaseContext(context);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0220  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x042f  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x01ca  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01ec  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x01fb  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0206  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x020a  */
    /* JADX WARN: Type inference failed for: r15v4, types: [X.0Q3f, com.bytedance.android.annie.api.monitor.CommonLifecycle] */
    /* JADX WARN: Type inference failed for: r19v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r1v53, types: [java.lang.Object, java.util.Map] */
    /* JADX WARN: Type inference failed for: r1v65 */
    /* JADX WARN: Type inference failed for: r1v66 */
    /* JADX WARN: Type inference failed for: r23v0, types: [com.bytedance.android.live.liveinteract.plantform.dynamicframe.MultiLinkFeedHybridCardManager] */
    /* JADX WARN: Type inference failed for: r4v15, types: [X.0Q3m] */
    /* JADX WARN: Type inference failed for: r4v45, types: [com.google.gson.JsonObject] */
    /* JADX WARN: Type inference failed for: r7v2, types: [com.bytedance.android.live.browser.IBaseBrowserService] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public MultiLinkFeedHybridCardManager(android.content.Context r24, com.bytedance.ies.sdk.widgets.DataCenter r25, android.view.ViewGroup r26, X.C0Q2G r27, int r28, com.bytedance.android.livesdkapi.util.IMultiScenePreviewStatistics r29, X.InterfaceC314510CEk r30, java.lang.String r31) {
        /*
            Method dump skipped, instructions count: 1318
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.plantform.dynamicframe.MultiLinkFeedHybridCardManager.<init>(android.content.Context, com.bytedance.ies.sdk.widgets.DataCenter, android.view.ViewGroup, X.0Q2G, int, com.bytedance.android.livesdkapi.util.IMultiScenePreviewStatistics, X.0CEk, java.lang.String):void");
    }
}
