package com.bytedance.android.livesdk.gift.platform.core.scope.service;

import X.C07VH;
import X.C0E5W;
import X.C1486800ogV;
import X.C1626850sKO;
import X.C1640800sgt;
import X.C1646450sq0;
import X.C1650630swk;
import X.C21103717bU;
import X.C2481609hD;
import X.C303290Bnw;
import X.C394901Yq;
import X.C658270Pl8;
import X.C671480QFj;
import X.InterfaceC1480270oVy;
import X.InterfaceC1480300oW1;
import X.InterfaceC1641580si9;
import X.InterfaceC1642330sjM;
import X.InterfaceC20938116ps;
import X.InterfaceC21103617bT;
import X.InterfaceC671510QFm;
import Y.AConsumerS130S0100000_43;
import com.bytedance.android.anya.BaseMVIViewModel;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.revenue.platform.interacteffect.api.MessageType;
import com.bytedance.android.live.revenue.platform.interacteffect.api.Scene;
import com.bytedance.android.livesdk.gift.platform.business.effect.atmosphere.AtmosphereDataStore;
import com.bytedance.android.livesdk.gift.platform.core.scope.GiftScope;
import com.bytedance.android.livesdk.message.model.IAtmosphereEffectMessage;
import com.bytedance.android.livesdk.revenue.service.effect.RevStickerPanel;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS377S0000000_19;
import kotlin.jvm.internal.ALambdaS927S0100000_43;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes39.dex */
public final class TopAssetMsgService implements C07VH {
    public final InterfaceC1641580si9 a;
    public final InterfaceC1480300oW1 b;
    public final InterfaceC1642330sjM c;
    public final CompositeDisposable d;
    public IAtmosphereEffectMessage e;
    public final boolean f;
    public final C1626850sKO g;
    public Disposable h;

    @Override // X.C07VH
    public final void onStop() {
        this.d.clear();
    }

    public final boolean LIZJ() {
        if (!this.c.Nu0()) {
            return false;
        }
        int currentScene = ((InterfaceC20938116ps) C658270Pl8.LIZ(InterfaceC20938116ps.class)).getCurrentScene();
        if (currentScene == 5 || currentScene == 16) {
            return true;
        }
        if (currentScene != 0 || !this.c.getRoom().isLiveTypeAudio()) {
            return false;
        }
        return true;
    }

    @Override // X.C07VH
    public final void onStart() {
        RxUtilKt.LIZIZ(((InterfaceC21103617bT) C658270Pl8.LIZ(InterfaceC21103617bT.class)).c30().observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS927S0100000_43(this, 347), 203)), this.d);
        InterfaceC1641580si9 interfaceC1641580si9 = this.a;
        C2481609hD.LIZIZ.getClass();
        RxUtilKt.LIZIZ(interfaceC1641580si9.i91(C2481609hD.LJJJJLI, true, null).subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS927S0100000_43(this, 349), 203), new AConsumerS130S0100000_43((Function1) AFLambdaS377S0000000_19.get$arr$(85), 203)), this.d);
    }

    public static String LIZ(IAtmosphereEffectMessage iAtmosphereEffectMessage) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("end_time", Long.valueOf(iAtmosphereEffectMessage.getEndTime()));
        linkedHashMap.put("effect_id", Long.valueOf(iAtmosphereEffectMessage.getAssetId()));
        linkedHashMap.put("activity_information", iAtmosphereEffectMessage.getActivityInformation());
        linkedHashMap.put("platform", 0);
        String string = GsonProtectorUtils.toJsonTree(C0E5W.LIZJ, linkedHashMap).toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public final void LIZLLL(long j, String str) {
        Object objPrevious;
        if (this.f) {
            List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str, new String[]{"/"}, false, 0, 6, (Object) null);
            ListIterator listIterator = listSplit$default.listIterator(listSplit$default.size());
            while (true) {
                if (listIterator.hasPrevious()) {
                    objPrevious = listIterator.previous();
                    if (((String) objPrevious).length() > 0) {
                        break;
                    }
                } else {
                    objPrevious = null;
                    break;
                }
            }
            HashMap map = new HashMap();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(j);
            sb.append(',');
            sb.append((String) objPrevious);
            map.put("gift_float_asset", StringBuilderCache.release(sb));
            C303290Bnw.LIZ(map);
        }
    }

    public TopAssetMsgService(InterfaceC1641580si9 roomMessageService, InterfaceC1480300oW1 effectService, InterfaceC1642330sjM roomDataService) {
        Intrinsics.checkNotNullParameter(roomMessageService, "roomMessageService");
        Intrinsics.checkNotNullParameter(effectService, "effectService");
        Intrinsics.checkNotNullParameter(roomDataService, "roomDataService");
        this.a = roomMessageService;
        this.b = effectService;
        this.c = roomDataService;
        this.d = new CompositeDisposable();
        this.f = ((Boolean) C1640800sgt.LJJJI.getValue(null, C1640800sgt.LIZ[40])).booleanValue();
        this.g = (C1626850sKO) C1646450sq0.LJJIFFI.getValue(null, C1646450sq0.LIZ[24]);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11, types: [X.17bS] */
    public final void LIZIZ(int i, int i2, int i3, String str) {
        IAtmosphereEffectMessage iAtmosphereEffectMessage;
        Object objLJFF;
        if (i == 57) {
            if (i2 == Scene.GIFT.getValue() && i3 == 1000001 && str != null) {
                try {
                    C21103717bU c21103717bU = (C21103717bU) C0E5W.LIZJ.fromJson(str, C21103717bU.class);
                    if (Intrinsics.areEqual(c21103717bU.LIZIZ(), "destroy_effect") && c21103717bU.LIZ() > 0) {
                        if (LIZJ()) {
                            GiftScope giftScopeLIZIZ = C1650630swk.LIZIZ();
                            if (giftScopeLIZIZ != null) {
                                ScopeManager.LIZ.getClass();
                                objLJFF = ScopeManager.LJFF(giftScopeLIZIZ, AtmosphereDataStore.class);
                            } else {
                                objLJFF = null;
                            }
                            AtmosphereDataStore atmosphereDataStore = (AtmosphereDataStore) objLJFF;
                            if (atmosphereDataStore != null) {
                                long jLIZ = c21103717bU.LIZ();
                                KProperty<Object>[] kPropertyArr = AtmosphereDataStore.n;
                                atmosphereDataStore.LJIIIIZZ(jLIZ, false);
                            }
                        } else {
                            for (InterfaceC1480270oVy interfaceC1480270oVy : this.b.fs0(RevStickerPanel.EFFECT_ATMOSPHERE)) {
                                if (interfaceC1480270oVy.getId() == c21103717bU.LIZ()) {
                                    this.b.Ub0(interfaceC1480270oVy, RevStickerPanel.EFFECT_ATMOSPHERE);
                                }
                            }
                        }
                    }
                    if (Intrinsics.areEqual(c21103717bU.LIZIZ(), "effect_apply_succeed") && (iAtmosphereEffectMessage = this.e) != null) {
                        ((InterfaceC21103617bT) C658270Pl8.LIZ(InterfaceC21103617bT.class)).ce0(1000000, MessageType.MSG_TYPE_LIVE_INTERACTION, Scene.ATMOSPHERE, LIZ(iAtmosphereEffectMessage));
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.li.gi.pla.co.sco.se.top17", "hmed", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        } else if (i != 57) {
            return;
        }
        if (i2 == Scene.GIFT.getValue() && i3 == 1000004 && str != null) {
            try {
                List<String> listLIZ = ((C394901Yq) C0E5W.LIZJ.fromJson(str, C394901Yq.class)).LIZ();
                if (listLIZ != null) {
                    Iterator<T> it = listLIZ.iterator();
                    while (it.hasNext()) {
                        ((C671480QFj) C1486800ogV.LIZ(C671480QFj.class)).LIZ(new InterfaceC671510QFm() { // from class: X.17bS
                            @Override // X.InterfaceC671510QFm
                            public final void error(String message) {
                                Intrinsics.checkNotNullParameter(message, "message");
                            }

                            @Override // X.InterfaceC671510QFm
                            public final void LIZ(String url, String filePath) {
                                Object objLJFF2;
                                Intrinsics.checkNotNullParameter(url, "url");
                                Intrinsics.checkNotNullParameter(filePath, "filePath");
                                if (this.LIZ.LIZJ()) {
                                    GiftScope giftScopeLIZIZ2 = C1650630swk.LIZIZ();
                                    if (giftScopeLIZIZ2 != null) {
                                        ScopeManager.LIZ.getClass();
                                        objLJFF2 = ScopeManager.LJFF(giftScopeLIZIZ2, C21103217bP.class);
                                    } else {
                                        objLJFF2 = null;
                                    }
                                    BaseMVIViewModel baseMVIViewModel = (BaseMVIViewModel) objLJFF2;
                                    if (baseMVIViewModel != null) {
                                        this.LIZ.getClass();
                                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                                        Gson gson = C0E5W.LIZJ;
                                        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                                        linkedHashMap2.put(url, filePath);
                                        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                                        linkedHashMap3.put("image_url", linkedHashMap2);
                                        linkedHashMap.put("arg3", GsonProtectorUtils.toJson(gson, linkedHashMap3));
                                        linkedHashMap.put("arg2", 1000004);
                                        linkedHashMap.put("arg1", 101);
                                        linkedHashMap.put("msg_type", 40);
                                        String string = GsonProtectorUtils.toJsonTree(gson, linkedHashMap).toString();
                                        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                                        baseMVIViewModel.LJJIIJZLJL(new C17Z4(string));
                                        return;
                                    }
                                    return;
                                }
                                InterfaceC21103617bT interfaceC21103617bT = (InterfaceC21103617bT) C658270Pl8.LIZ(InterfaceC21103617bT.class);
                                MessageType messageType = MessageType.MSG_TYPE_LIVE_INTERACTION;
                                Scene scene = Scene.ATMOSPHERE;
                                Gson gson2 = C0E5W.LIZJ;
                                this.LIZ.getClass();
                                LinkedHashMap linkedHashMap4 = new LinkedHashMap();
                                linkedHashMap4.put(url, filePath);
                                LinkedHashMap linkedHashMap5 = new LinkedHashMap();
                                linkedHashMap5.put("image_url", linkedHashMap4);
                                interfaceC21103617bT.ce0(1000004, messageType, scene, GsonProtectorUtils.toJson(gson2, linkedHashMap5));
                            }
                        }, (String) it.next());
                    }
                }
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.b.a.li.gi.pla.co.sco.se.top17", "hmed", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }
}
