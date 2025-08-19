package com.bytedance.android.live.revlink.impl.multianchor.profit;

import O.O;
import X.AbstractC20995816zB;
import X.C0AHR;
import X.C0PH7;
import X.C1419670mwE;
import X.C1614380s0H;
import X.C1627510sLS;
import X.C1638940sdt;
import X.C17G4;
import X.C183P;
import X.C20467914wE;
import X.C20868716eg;
import X.C20874916fg;
import X.C20875116fi;
import X.C20875616fn;
import X.C20876916g0;
import X.C20878916gK;
import X.C20881216gh;
import X.C20881316gi;
import X.C20900116jk;
import X.C20974516vk;
import X.C21198317qk;
import X.C21223317um;
import X.C2482709hO;
import X.C2482809hP;
import X.InterfaceC1162704Zy;
import X.InterfaceC1487320ohL;
import X.InterfaceC1628450sMy;
import X.InterfaceC1638720sdX;
import X.InterfaceC1641590siA;
import X.InterfaceC20896516jA;
import X.InterfaceC20901816k1;
import Y.AConsumerS130S0100000_43;
import Y.AObjectS332S0100000_43;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.livesdk.link.model.IProfitInteractionScoreAnchorInfo;
import com.bytedance.android.livesdk.link.model.IProfitInteractionScoreMessage;
import com.bytedance.android.livesdk.link.model.bridge.IProfitInteractionScoreMessageBridge;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.IRoomBase;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.revenue.platform.api.core.rx.DisposableKt;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.vcloud.vctrace.BuildConfig;
import com.ss.android.ugc.aweme.R;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.json.JSONObject;

/* loaded from: classes39.dex */
public final class ProfitInteractionDataWidget extends AbstractC20995816zB {
    public boolean b;
    public C20875616fn d;
    public final String a = "ttlive_anchor_profit_interact_data";
    public final CompositeDisposable c = new CompositeDisposable();

    @Override // X.AbstractC20995816zB, X.AbstractC670800QCt, X.C0QCL, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final InterfaceC20901816k1 th() {
        return (InterfaceC20901816k1) Jg(Reflection.getOrCreateKotlinClass(InterfaceC20901816k1.class));
    }

    @Override // X.C0QCL, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        String strEl1;
        String str = this.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onUnload ");
        C20875616fn c20875616fn = this.d;
        if (c20875616fn != null) {
            strEl1 = c20875616fn.el1();
        } else {
            strEl1 = null;
        }
        sb.append(strEl1);
        C21223317um.LJ(str, StringBuilderCache.release(sb), null);
        this.c.dispose();
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        boolean zQv;
        NextLiveData<C20881216gh> nextLiveDataSk1;
        Observable observableLIZ;
        Disposable disposableSubscribe;
        Disposable disposableSubscribe2;
        C17G4 roomContext;
        C17G4 roomContext2;
        C1627510sLS first;
        C20875616fn c20875616fn;
        C17G4 roomContext3;
        Pair<C1627510sLS, Disposable> pairCO;
        C17G4 roomContext4;
        String strEl1 = null;
        if (((Boolean) C20467914wE.LJ.getValue(C20467914wE.LIZ, C20467914wE.LIZIZ[2])).booleanValue()) {
            InterfaceC1487320ohL interfaceC1487320ohL = (InterfaceC1487320ohL) Kg(Reflection.getOrCreateKotlinClass(InterfaceC1487320ohL.class));
            if (interfaceC1487320ohL == null || (roomContext4 = interfaceC1487320ohL.getRoomContext()) == null || roomContext4.cO() == null) {
                Pair<? extends C1627510sLS, ? extends Disposable> pairLIZ = C183P.LIZ(ProfitInteractionDataWidget$onCreate$pair$1.INSTANCE);
                C20974516vk.LIZ((C1627510sLS) pairLIZ.getFirst(), Reflection.getOrCreateKotlinClass(C20875616fn.class), th());
                InterfaceC1487320ohL interfaceC1487320ohL2 = (InterfaceC1487320ohL) Kg(Reflection.getOrCreateKotlinClass(InterfaceC1487320ohL.class));
                if (interfaceC1487320ohL2 != null && (roomContext2 = interfaceC1487320ohL2.getRoomContext()) != null) {
                    roomContext2.xq0(pairLIZ);
                }
            }
            InterfaceC1487320ohL interfaceC1487320ohL3 = (InterfaceC1487320ohL) Kg(Reflection.getOrCreateKotlinClass(InterfaceC1487320ohL.class));
            if (interfaceC1487320ohL3 != null && (roomContext3 = interfaceC1487320ohL3.getRoomContext()) != null && (pairCO = roomContext3.cO()) != null) {
                first = pairCO.getFirst();
            } else {
                first = null;
            }
            if (first instanceof C20875616fn) {
                c20875616fn = (C20875616fn) first;
            } else {
                c20875616fn = null;
            }
            this.d = c20875616fn;
        } else {
            Pair pairLIZ2 = C183P.LIZ(ProfitInteractionDataWidget$onCreate$pair$2.INSTANCE);
            C20875616fn c20875616fn2 = (C20875616fn) pairLIZ2.getFirst();
            C20974516vk.LIZ(c20875616fn2, Reflection.getOrCreateKotlinClass(C20875616fn.class), th());
            this.d = c20875616fn2;
            this.c.add((Disposable) pairLIZ2.getSecond());
        }
        String str = this.a;
        C20875616fn c20875616fn3 = this.d;
        if (c20875616fn3 != null) {
            strEl1 = c20875616fn3.el1();
        }
        C21223317um.LJ(str, O.C("onLoad ", strEl1), null);
        InterfaceC1487320ohL interfaceC1487320ohL4 = (InterfaceC1487320ohL) Kg(Reflection.getOrCreateKotlinClass(InterfaceC1487320ohL.class));
        if (interfaceC1487320ohL4 != null && (roomContext = interfaceC1487320ohL4.getRoomContext()) != null) {
            zQv = roomContext.Qv();
        } else {
            zQv = false;
        }
        this.b = zQv;
        InterfaceC1628450sMy interfaceC1628450sMy = (InterfaceC1628450sMy) Lg(Reflection.getOrCreateKotlinClass(InterfaceC1641590siA.class));
        if (interfaceC1628450sMy != null) {
            C2482709hO c2482709hO = C2482709hO.LJFF;
            Lazy lazy = C2482809hP.LIZ;
            Intrinsics.checkNotNullParameter(c2482709hO, "<this>");
            Observable observableI91 = interfaceC1628450sMy.i91((C0AHR) C2482809hP.LJIJJ.getValue(), true, null);
            if (observableI91 != null && (disposableSubscribe2 = observableI91.subscribe(new AConsumerS130S0100000_43((Function1) new AnonymousClass1(this), 382))) != null) {
                DisposableKt.bind(disposableSubscribe2, this.c);
            }
        }
        InterfaceC20896516jA interfaceC20896516jALIZ = C20868716eg.LIZ();
        if (interfaceC20896516jALIZ != null && (nextLiveDataSk1 = interfaceC20896516jALIZ.sk1()) != null && (observableLIZ = C1614380s0H.LIZ(nextLiveDataSk1)) != null && (disposableSubscribe = observableLIZ.subscribe(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(this, BuildConfig.VERSION_CODE), 383))) != null) {
            this.c.add(disposableSubscribe);
        }
    }

    /* renamed from: com.bytedance.android.live.revlink.impl.multianchor.profit.ProfitInteractionDataWidget$onCreate$1, reason: invalid class name */
    public /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<InterfaceC1638720sdX, Unit> {
        public AnonymousClass1(Object obj) {
            super(1, obj, ProfitInteractionDataWidget.class, "onMessage", "onMessage(Lcom/bytedance/live/kmp/message/KmpImMessage;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC1638720sdX interfaceC1638720sdX) {
            invoke2(interfaceC1638720sdX);
            return Unit.INSTANCE;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(InterfaceC1638720sdX p0) {
            boolean z;
            C20876916g0 c20876916g0N2;
            LinkedHashMap linkedHashMap;
            Map map;
            int i;
            IRoomBase iRoomBaseSF0;
            String idString;
            IBaseUser owner;
            C17G4 roomContext;
            C20900116jk c20900116jkI;
            C20876916g0 c20876916g0N22;
            String strLIZJ;
            Map map2;
            InterfaceC1162704Zy<IProfitInteractionScoreMessage> interfaceC1162704ZyBl1;
            Map map3;
            Map<String, IProfitInteractionScoreAnchorInfo> map4;
            Intrinsics.checkNotNullParameter(p0, "p0");
            ProfitInteractionDataWidget profitInteractionDataWidget = (ProfitInteractionDataWidget) this.receiver;
            profitInteractionDataWidget.getClass();
            if (p0 instanceof IProfitInteractionScoreMessageBridge) {
                IProfitInteractionScoreMessage message = (IProfitInteractionScoreMessage) ((FlexModel) p0).castTo(IProfitInteractionScoreMessage.class);
                C20875616fn c20875616fn = profitInteractionDataWidget.d;
                if (c20875616fn != null && !c20875616fn.il1()) {
                    z = true;
                } else {
                    z = false;
                }
                Map<String, IProfitInteractionScoreAnchorInfo> map5 = null;
                linkedHashMap = null;
                LinkedHashMap linkedHashMap2 = null;
                if (z) {
                    String str = profitInteractionDataWidget.a;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("init interactionDataContext ");
                    sb.append(message);
                    C21223317um.LJ(str, StringBuilderCache.release(sb), null);
                    C20875616fn c20875616fn2 = profitInteractionDataWidget.d;
                    if (c20875616fn2 != null) {
                        Intrinsics.checkNotNullParameter(message, "message");
                        c20875616fn2.bl1().setValue(message);
                        c20875616fn2.dl1().setValue(Long.valueOf(message.getLinkStartTime()));
                        InterfaceC1162704Zy<Map<String, IProfitInteractionScoreAnchorInfo>> interfaceC1162704ZyFl1 = c20875616fn2.fl1();
                        Map<String, IProfitInteractionScoreAnchorInfo> anchorInfoMap = message.getAnchorInfoMap();
                        if (anchorInfoMap != null) {
                            map4 = MapsKt__MapsKt.toMap(anchorInfoMap);
                        } else {
                            map4 = null;
                        }
                        interfaceC1162704ZyFl1.setValue(map4);
                        c20875616fn2.hl1().setValue(Integer.valueOf(message.getInteractionScoreStatus()));
                    }
                    String str2 = profitInteractionDataWidget.a;
                    StringBuilder sb2 = new StringBuilder("multiAnchorData init: ");
                    Map<String, IProfitInteractionScoreAnchorInfo> anchorInfoMap2 = message.getAnchorInfoMap();
                    if (anchorInfoMap2 != null && (map3 = MapsKt__MapsKt.toMap(anchorInfoMap2)) != null) {
                        linkedHashMap2 = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(map3.size()));
                        for (Map.Entry entry : map3.entrySet()) {
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append((String) entry.getKey());
                            sb3.append(": ");
                            sb3.append(((IProfitInteractionScoreAnchorInfo) entry.getValue()).getScoreStr());
                            linkedHashMap2.put(StringBuilderCache.release(sb3), entry.getValue());
                        }
                    }
                    sb2.append(linkedHashMap2);
                    C21223317um.LIZLLL(str2, sb2.toString());
                    return;
                }
                String str3 = profitInteractionDataWidget.a;
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("update data ");
                sb4.append(message);
                C21223317um.LIZLLL(str3, StringBuilderCache.release(sb4));
                C20875616fn c20875616fn3 = profitInteractionDataWidget.d;
                if (c20875616fn3 != null && (interfaceC1162704ZyBl1 = c20875616fn3.bl1()) != null) {
                    interfaceC1162704ZyBl1.setValue(message);
                }
                C20875616fn c20875616fn4 = profitInteractionDataWidget.d;
                if (c20875616fn4 != null) {
                    InterfaceC20901816k1 interfaceC20901816k1Th = profitInteractionDataWidget.th();
                    if (interfaceC20901816k1Th != null) {
                        c20876916g0N2 = interfaceC20901816k1Th.n2();
                    } else {
                        c20876916g0N2 = null;
                    }
                    String strRelease = "";
                    if (c20876916g0N2 != null) {
                        Intrinsics.checkNotNullParameter(message, "message");
                        if (c20876916g0N2.LJIIJ()) {
                            JSONObject jSONObject = new JSONObject();
                            C20881316gi.LIZJ(jSONObject, "link_start_time", message.getLinkStartTime());
                            C20881316gi.LIZIZ(jSONObject, "score_status", message.getInteractionScoreStatus());
                            C20881316gi.LIZIZ(jSONObject, "score_update_type", message.getScoreUpdateType());
                            String extraJson = message.getExtraJson();
                            if (extraJson != null && extraJson.length() != 0) {
                                String extraJson2 = message.getExtraJson();
                                if (extraJson2 == null) {
                                    extraJson2 = "";
                                }
                                C20881316gi.LIZLLL(jSONObject, MiPushMessage.KEY_EXTRA, extraJson2);
                            }
                            Map<String, IProfitInteractionScoreAnchorInfo> anchorInfoMap3 = message.getAnchorInfoMap();
                            if (anchorInfoMap3 != null && (map2 = MapsKt__MapsKt.toMap(anchorInfoMap3)) != null) {
                                strLIZJ = C0PH7.LIZJ(map2);
                            } else {
                                strLIZJ = null;
                            }
                            C20881316gi.LIZLLL(jSONObject, "info_map", strLIZJ);
                            C20881316gi.LIZJ(jSONObject, "msg_channel_id", message.getChannelId());
                            C20881316gi.LIZLLL(jSONObject, "msg_id", String.valueOf(C1638940sdt.LIZ(message)));
                            C20881316gi.LIZLLL(jSONObject, "data_context", c20875616fn4.el1());
                            if (c20875616fn4.hl1().getValue().intValue() != message.getInteractionScoreStatus()) {
                                StringBuilder sb5 = StringBuilderCache.get();
                                sb5.append(c20875616fn4.hl1().getValue().intValue());
                                sb5.append("->");
                                sb5.append(message.getInteractionScoreStatus());
                                C20881316gi.LIZLLL(jSONObject, "score_status_update", StringBuilderCache.release(sb5));
                                StringBuilder sb6 = StringBuilderCache.get();
                                sb6.append(c20875616fn4.al1());
                                sb6.append("->");
                                sb6.append(message.getLinkStartTime());
                                C20881316gi.LIZLLL(jSONObject, "link_timestamp_update", StringBuilderCache.release(sb6));
                                c20876916g0N2.LJIILJJIL("anchor_link_score_status_update", jSONObject);
                            }
                        }
                    }
                    if (c20875616fn4.al1() != message.getLinkStartTime()) {
                        long linkStartTime = message.getLinkStartTime() - c20875616fn4.al1();
                        long j = linkStartTime / 1000;
                        String str4 = profitInteractionDataWidget.a;
                        StringBuilder sb7 = StringBuilderCache.get();
                        sb7.append("linkStartTimeStamp update, elapseSeconds=");
                        sb7.append(j);
                        sb7.append("s ");
                        sb7.append(linkStartTime);
                        sb7.append("ms");
                        C21223317um.LIZJ(4, str4, StringBuilderCache.release(sb7), null);
                        if (linkStartTime >= 0) {
                            c20875616fn4.dl1().setValue(Long.valueOf(message.getLinkStartTime()));
                        } else {
                            InterfaceC20901816k1 interfaceC20901816k1Th2 = profitInteractionDataWidget.th();
                            if (interfaceC20901816k1Th2 != null && (c20876916g0N22 = interfaceC20901816k1Th2.n2()) != null) {
                                String messageStr = C0PH7.LIZ(message);
                                Intrinsics.checkNotNullParameter(messageStr, "messageStr");
                                JSONObject jSONObject2 = new JSONObject();
                                C20881316gi.LIZJ(jSONObject2, "elapse_seconds", j);
                                C20881316gi.LIZLLL(jSONObject2, "message", messageStr);
                                StringBuilder sb8 = StringBuilderCache.get();
                                sb8.append("link_start_time_rollback params=");
                                sb8.append(jSONObject2);
                                C20878916gK.LIZIZ("ttlive_anchor_link_profit_monitor", StringBuilderCache.release(sb8), null);
                                if (c20876916g0N22.LJIIJ()) {
                                    c20876916g0N22.LJIILJJIL("link_start_time_rollback", jSONObject2);
                                }
                            }
                        }
                    }
                    int iIntValue = c20875616fn4.hl1().getValue().intValue();
                    if (iIntValue != message.getInteractionScoreStatus()) {
                        String str5 = profitInteractionDataWidget.a;
                        StringBuilder sb9 = StringBuilderCache.get();
                        sb9.append("scoreShowStatus update ");
                        sb9.append(iIntValue);
                        sb9.append("->");
                        sb9.append(message.getInteractionScoreStatus());
                        C21223317um.LIZLLL(str5, StringBuilderCache.release(sb9));
                        c20875616fn4.hl1().setValue(Integer.valueOf(message.getInteractionScoreStatus()));
                        if (profitInteractionDataWidget.b) {
                            InterfaceC20901816k1 interfaceC20901816k1Th3 = profitInteractionDataWidget.th();
                            if (interfaceC20901816k1Th3 != null && (c20900116jkI = interfaceC20901816k1Th3.i()) != null) {
                                i = 1;
                                if (!c20900116jkI.LIZJ()) {
                                }
                            } else {
                                i = 1;
                            }
                            if (message.getScoreUpdateType() == i) {
                                String str6 = C20874916fg.LIZ(message).LIZ;
                                if (str6 != null) {
                                    if (str6.length() <= 6) {
                                        strRelease = str6;
                                    } else {
                                        StringBuilder sb10 = StringBuilderCache.get();
                                        sb10.append((Object) str6.subSequence(0, 5));
                                        sb10.append("...");
                                        strRelease = StringBuilderCache.release(sb10);
                                    }
                                }
                                String str7 = C20874916fg.LIZ(message).LIZIZ;
                                InterfaceC1487320ohL interfaceC1487320ohL = (InterfaceC1487320ohL) profitInteractionDataWidget.Kg(Reflection.getOrCreateKotlinClass(InterfaceC1487320ohL.class));
                                if (interfaceC1487320ohL != null && (roomContext = interfaceC1487320ohL.getRoomContext()) != null) {
                                    iRoomBaseSF0 = roomContext.sF0();
                                } else {
                                    iRoomBaseSF0 = null;
                                }
                                IRoom iRoom = (IRoom) iRoomBaseSF0;
                                if (iRoom != null && (owner = iRoom.getOwner()) != null) {
                                    idString = owner.getIdString();
                                } else {
                                    idString = null;
                                }
                                if (!Intrinsics.areEqual(str7, idString)) {
                                    if (C20875116fi.LIZ(iIntValue) && !C20875116fi.LIZ(message.getInteractionScoreStatus())) {
                                        C21198317qk.LIZIZ(C1419670mwE.LIZIZ(R.string.__res_0x7f118f07, strRelease), 0);
                                    }
                                    if (!C20875116fi.LIZ(iIntValue) && C20875116fi.LIZ(message.getInteractionScoreStatus())) {
                                        C21198317qk.LIZIZ(C1419670mwE.LIZIZ(R.string.__res_0x7f118f08, strRelease), 0);
                                    }
                                }
                            }
                        }
                    }
                    String str8 = profitInteractionDataWidget.a;
                    StringBuilder sb11 = new StringBuilder("multiAnchorData update: ");
                    Map<String, IProfitInteractionScoreAnchorInfo> anchorInfoMap4 = message.getAnchorInfoMap();
                    if (anchorInfoMap4 != null && (map = MapsKt__MapsKt.toMap(anchorInfoMap4)) != null) {
                        linkedHashMap = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(map.size()));
                        for (Map.Entry entry2 : map.entrySet()) {
                            StringBuilder sb12 = StringBuilderCache.get();
                            sb12.append((String) entry2.getKey());
                            sb12.append(": ");
                            sb12.append(((IProfitInteractionScoreAnchorInfo) entry2.getValue()).getScoreStr());
                            linkedHashMap.put(StringBuilderCache.release(sb12), entry2.getValue());
                        }
                    } else {
                        linkedHashMap = null;
                    }
                    sb11.append(linkedHashMap);
                    C21223317um.LIZLLL(str8, sb11.toString());
                    InterfaceC1162704Zy<Map<String, IProfitInteractionScoreAnchorInfo>> interfaceC1162704ZyFl12 = c20875616fn4.fl1();
                    Map<String, IProfitInteractionScoreAnchorInfo> anchorInfoMap5 = message.getAnchorInfoMap();
                    if (anchorInfoMap5 != null) {
                        map5 = MapsKt__MapsKt.toMap(anchorInfoMap5);
                    }
                    interfaceC1162704ZyFl12.setValue(map5);
                    c20875616fn4.cl1().setValue(String.valueOf((System.currentTimeMillis() - c20875616fn4.dl1().getValue().longValue()) / 1000));
                }
            }
        }
    }
}
