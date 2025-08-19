package X;

import Y.AObjectS166S0100000_29;
import Y.AObjectS180S0100000_43;
import Y.AObjectS94S0200000_43;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.utils.screen.FoldScreenUtils;
import com.bytedance.android.live.link.data.RevPkState;
import com.bytedance.android.live.revlink.impl.multianchor.constants.PlayMode;
import com.bytedance.android.live.revlink.impl.multianchor.dynamic.FormatType;
import com.bytedance.android.live.revlink.impl.multianchor.ui.UILayout;
import com.bytedance.android.live.revlink.impl.multianchor.utils.MultiEnterRoomTracer;
import com.bytedance.android.livesdk.link.model.IAnchorLinkUser;
import com.bytedance.android.livesdk.link.model.IBattleConfigSetting;
import com.bytedance.android.livesdk.link.model.IBattleStatsMeta;
import com.bytedance.android.livesdk.link.model.IBattleUserInfo;
import com.bytedance.android.livesdk.link.model.ILinkMicBattleInviteMessage;
import com.bytedance.android.livesdk.link.model.ILinkMicBattleRejectMessage;
import com.bytedance.android.livesdk.revenue.service.livecore.IRegion;
import com.bytedance.android.livesdkapi.depend.model.live.IRoomBase;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.revenue.platform.api.serialize.Json;
import com.bytedance.scene.Scene;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.miniapp_api.MicroConstants;
import io.reactivex.disposables.CompositeDisposable;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

@Deprecated(message = "此处只负责老的没对齐之前的数据")
/* renamed from: X.16vB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20971016vB implements InterfaceC20972316vO, C172S, C171M {
    public final AObjectS180S0100000_43 A;
    public final AObjectS180S0100000_43 B;
    public final AObjectS166S0100000_29 C;
    public String D;
    public final C20882016gp E;
    public final C20972116vM F;
    public final MutableLiveData<JSONObject> G;
    public final HashMap<String, LiveData<?>> H;
    public final HashMap<String, FormatType> I;

    /* renamed from: J, reason: collision with root package name */
    public final Map<String, LiveData<Pair<String, JSONObject>>> f4338J;
    public final Function0<Integer> a;
    public final InterfaceC20896516jA b;
    public final InterfaceC1487320ohL c;
    public final InterfaceC20901816k1 d;
    public final InterfaceC20912116lg e;
    public final InterfaceC20971916vK f;
    public final InterfaceC20944616qv g;
    public final InterfaceC20974216vh h;
    public final InterfaceC20973516va i;
    public final InterfaceC20951616s3 j;
    public final String k;
    public final InterfaceC20901816k1 l;

    /* renamed from: m, reason: collision with root package name */
    public final CompositeDisposable f4339m;
    public final boolean n;
    public final Lazy o;
    public final MutableLiveData<JSONObject> p;
    public final MutableLiveData<Boolean> q;
    public final MutableLiveData<Long> r;
    public final MutableLiveData<C20971816vJ> s;

    /* renamed from: t, reason: collision with root package name */
    public final MutableLiveData<String> f4340t;
    public final MutableLiveData<String> u;
    public final MutableLiveData<List<IAnchorLinkUser>> v;
    public final MutableLiveData<String> w;
    public final NextLiveData<ILinkMicBattleInviteMessage> x;
    public final NextLiveData<ILinkMicBattleRejectMessage> y;
    public final HashMap<InterfaceC20910516lQ, JsonElement> z;

    @Override // X.C171M
    public final void fd(C17MI c17mi) {
    }

    @Override // X.C171M
    public final LiveData La() {
        return this.q;
    }

    @Override // X.C171M
    public final LiveData cd() {
        return this.s;
    }

    @Override // X.C171M
    public final HashMap<String, LiveData<?>> hd() {
        return this.H;
    }

    @Override // X.C171M
    public final Map<String, LiveData<Pair<String, JSONObject>>> jd() {
        return this.f4338J;
    }

    @Override // X.InterfaceC20972316vO
    public final LiveData<Long> LIZ() {
        return this.e.Ia0();
    }

    @Override // X.InterfaceC20972316vO
    public final LiveData<PlayMode> LIZIZ() {
        return this.e.getTeamMode();
    }

    @Override // X.InterfaceC20972316vO
    public final LiveData<String> Tf() {
        return this.e.Tf();
    }

    @Override // X.InterfaceC20972316vO
    public final LiveData<C20965616uJ> ei() {
        return this.e.y6();
    }

    @Override // X.InterfaceC20972316vO
    public final InterfaceC20910516lQ getBattleSettings() {
        return this.e.getBattleSettings();
    }

    @Override // X.InterfaceC20972316vO
    public final Map<String, IBattleUserInfo> getBattleUserInfoMap() {
        return this.e.getUserInfoMap();
    }

    @Override // X.InterfaceC20972316vO
    public final C20917316mW getSkinConfig() {
        return this.e.DA0();
    }

    @Override // X.InterfaceC20972316vO
    public final Map<String, Long> j0() {
        return this.e.j0();
    }

    @Override // X.C171M
    public final C20884716hG dd() {
        InterfaceC20901816k1 interfaceC20901816k1 = this.d;
        if (interfaceC20901816k1 != null) {
            return interfaceC20901816k1.S2();
        }
        return null;
    }

    @Override // X.C171M
    public final C20924616nh ed() {
        InterfaceC20901816k1 interfaceC20901816k1 = this.d;
        if (interfaceC20901816k1 != null) {
            return interfaceC20901816k1.A();
        }
        return null;
    }

    @Override // X.C171M
    public final MultiEnterRoomTracer id() {
        InterfaceC20901816k1 interfaceC20901816k1 = this.d;
        if (interfaceC20901816k1 != null) {
            return interfaceC20901816k1.B0();
        }
        return null;
    }

    @Override // X.InterfaceC20972316vO
    public final String getAnchorId() {
        C17G4 roomContext;
        IRoomBase iRoomBaseSF0;
        IBaseUser owner;
        String idString;
        InterfaceC1487320ohL interfaceC1487320ohL = this.c;
        if (interfaceC1487320ohL == null || (roomContext = interfaceC1487320ohL.getRoomContext()) == null || (iRoomBaseSF0 = roomContext.sF0()) == null || (owner = iRoomBaseSF0.getOwner()) == null || (idString = owner.getIdString()) == null) {
            return "";
        }
        return idString;
    }

    @Override // X.InterfaceC20972316vO
    public final long getChannelID() {
        InterfaceC1162204Zt<Long> channelId;
        InterfaceC20971916vK interfaceC20971916vK = this.f;
        if (interfaceC20971916vK != null && (channelId = interfaceC20971916vK.getChannelId()) != null) {
            return channelId.getValue().longValue();
        }
        return 0L;
    }

    @Override // X.InterfaceC20972316vO
    public final LiveData<Integer> getPkResult() {
        MutableLiveData mutableLiveDataCP0 = this.e.cP0();
        InterfaceC20901816k1 interfaceC20901816k1 = this.d;
        Intrinsics.checkNotNullParameter(mutableLiveDataCP0, "<this>");
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        mediatorLiveData.addSource(mutableLiveDataCP0, new AObjectS94S0200000_43((Object) mediatorLiveData, (MediatorLiveData<Integer>) interfaceC20901816k1, (InterfaceC20901816k1) 0));
        return mediatorLiveData;
    }

    public final void LJI() {
        boolean zAreEqual;
        Object obj;
        NextLiveData<Boolean> nextLiveDataIF0;
        NextLiveData<Boolean> nextLiveDataZN0;
        JSONObject jSONObject = new JSONObject();
        InterfaceC20896516jA interfaceC20896516jA = this.b;
        if (interfaceC20896516jA != null && (nextLiveDataZN0 = interfaceC20896516jA.zN0()) != null) {
            zAreEqual = Intrinsics.areEqual(nextLiveDataZN0.getValue(), Boolean.TRUE);
        } else {
            zAreEqual = false;
        }
        String str = ProfileManager.VERSION;
        if (!zAreEqual) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        jSONObject.put("left", obj);
        InterfaceC20896516jA interfaceC20896516jA2 = this.b;
        if (interfaceC20896516jA2 == null || (nextLiveDataIF0 = interfaceC20896516jA2.IF0()) == null || !Intrinsics.areEqual(nextLiveDataIF0.getValue(), Boolean.TRUE)) {
            str = "0";
        }
        jSONObject.put("right", str);
        this.p.setValue(jSONObject);
    }

    public static JSONObject LJ(boolean z) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("screen_width", Float.valueOf(C17FL.LIZJ(C1621630sBy.LJJI())));
        jSONObject.put("screen_height", Float.valueOf(C17FL.LIZJ(C1621630sBy.LJIL())));
        int i = 1;
        if (z) {
            i = 0;
        }
        jSONObject.put("screen_type", i);
        jSONObject.put("is_fold_full", FoldScreenUtils.LJFF() ? 1 : 0);
        return jSONObject;
    }

    @Override // X.C172S
    public final void LJFF(int i) {
        InterfaceC20974216vh interfaceC20974216vh;
        if (this.n) {
            InterfaceC20974216vh interfaceC20974216vh2 = this.h;
            if (interfaceC20974216vh2 != null) {
                interfaceC20974216vh2.Kd();
                return;
            }
            return;
        }
        if (((Boolean) this.o.getValue()).booleanValue() || (interfaceC20974216vh = this.h) == null) {
            return;
        }
        interfaceC20974216vh.Kd();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r6v1, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.util.HashMap, java.util.LinkedHashMap] */
    public final JSONObject LIZJ(Integer num) throws JSONException {
        int playMode;
        int i;
        long battleId;
        String lynxData;
        ?? EmptyMap;
        JSONObject jSONObject;
        IBattleConfigSetting battleConfigSetting;
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("state", C20972216vN.LJFF(num));
        InterfaceC20910516lQ battleSettings = getBattleSettings();
        int iOrdinal = 0;
        if (battleSettings != null && (battleConfigSetting = battleSettings.getBattleConfigSetting()) != null) {
            playMode = battleConfigSetting.getPlayMode();
        } else {
            playMode = 0;
        }
        jSONObject2.put("play_mode", playMode);
        C20917316mW skinConfig = getSkinConfig();
        if (skinConfig != null) {
            i = (int) skinConfig.LIZ;
        } else {
            i = 0;
        }
        jSONObject2.put("skin_type", i);
        InterfaceC20910516lQ battleSettings2 = getBattleSettings();
        long battleId2 = 0;
        if (battleSettings2 != null) {
            battleId = battleSettings2.getBattleId();
        } else {
            battleId = 0;
        }
        jSONObject2.put("battle_id", String.valueOf(battleId));
        InterfaceC20910516lQ battleSettings3 = getBattleSettings();
        if (battleSettings3 != null) {
            battleId2 = battleSettings3.getBattleId();
        }
        jSONObject2.put("battle_id_str", String.valueOf(battleId2));
        jSONObject2.put("channel_id_str", String.valueOf(getChannelID()));
        InterfaceC20910516lQ battleSettings4 = getBattleSettings();
        if (battleSettings4 == null || (lynxData = battleSettings4.getLynxData()) == null) {
            lynxData = "";
        }
        jSONObject2.put("lynx_data", lynxData);
        PlayMode value = LIZIZ().getValue();
        if (value != null) {
            iOrdinal = value.ordinal();
        }
        jSONObject2.put("team_mode", iOrdinal);
        Map<String, Long> mapJ0 = j0();
        if (mapJ0 != null) {
            EmptyMap = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(mapJ0.size()));
            Iterator it = mapJ0.entrySet().iterator();
            while (it.hasNext()) {
                EmptyMap.put(((Map.Entry) it.next()).getKey(), Integer.valueOf(((int) ((Number) r0.getValue()).longValue()) - 1));
            }
        } else {
            EmptyMap = MapsKt__MapsKt.emptyMap();
        }
        jSONObject2.put("pk_team_info", C20972216vN.LIZLLL(EmptyMap));
        jSONObject2.put("pk_result", getPkResult().getValue());
        Map<String, IBattleUserInfo> battleUserInfoMap = getBattleUserInfoMap();
        if (battleUserInfoMap != null) {
            jSONObject = C20972216vN.LIZLLL(battleUserInfoMap);
        } else {
            jSONObject = new JSONObject();
        }
        jSONObject2.put("pk_user_info", jSONObject);
        return jSONObject2;
    }

    public final void LIZLLL(C20971816vJ c20971816vJ) {
        List<C20971516vG> list;
        UILayout uILayoutLIZIZ;
        long jLongValue;
        List<String> listEmptyList;
        InterfaceC20912116lg interfaceC20912116lgU1;
        InterfaceC1162204Zt<Long> channelId;
        boolean zLJI;
        C20902216k5 c20902216k5A2;
        if (c20971816vJ != null && (list = c20971816vJ.LIZ) != null && !list.isEmpty()) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(MicroConstants.Key.VERSION, 6);
            String strLIZ = this.i.LIZ();
            JSONObject jSONObject2 = new JSONObject();
            if (strLIZ == null) {
                strLIZ = "0";
            }
            jSONObject2.put("focus_id", strLIZ);
            jSONObject2.put("layout_type", this.i.getLayoutType());
            Iterator<C20971516vG> it = list.iterator();
            int i = 0;
            while (true) {
                if (it.hasNext()) {
                    C20971516vG next = it.next();
                    if (this.k != null && (!StringsKt__StringsKt.isBlank(r0)) && Intrinsics.areEqual(this.k, next.LIZ)) {
                        break;
                    } else {
                        i++;
                    }
                } else {
                    i = -1;
                    break;
                }
            }
            jSONObject2.put("owner_index", RangesKt___RangesKt.coerceAtLeast(i, 0));
            InterfaceC20901816k1 interfaceC20901816k1 = this.d;
            if (interfaceC20901816k1 != null && (c20902216k5A2 = interfaceC20901816k1.A2()) != null) {
                uILayoutLIZIZ = c20902216k5A2.LIZIZ();
            } else {
                uILayoutLIZIZ = null;
            }
            if (uILayoutLIZIZ == UILayout.FULL_RECORD) {
                jSONObject2.put("is_horizontal", 1);
            }
            jSONObject.put("anchor_interact_info", jSONObject2);
            JSONArray jSONArray = new JSONArray();
            for (C20971516vG c20971516vG : list) {
                String str = c20971516vG.LIZ;
                double d = c20971516vG.LIZJ;
                double d2 = c20971516vG.LIZLLL;
                double d3 = c20971516vG.LJ;
                double d4 = c20971516vG.LJFF;
                boolean z = c20971516vG.LJI;
                InterfaceC20951616s3 interfaceC20951616s3 = this.j;
                if (interfaceC20951616s3 != null) {
                    zLJI = interfaceC20951616s3.LJI(null, str);
                } else {
                    zLJI = false;
                }
                jSONArray.put(new C645100PBx(str, d, d2, d3, d4, z, zLJI, IRegion.Status.FOREGROUND).LIZ());
            }
            jSONObject.put("grids", jSONArray);
            InterfaceC20971916vK interfaceC20971916vK = this.f;
            if (interfaceC20971916vK != null && (channelId = interfaceC20971916vK.getChannelId()) != null) {
                jLongValue = channelId.getValue().longValue();
            } else {
                jLongValue = 0;
            }
            jSONObject.put("channel_id", jLongValue);
            int iLJFF = C20971416vF.LJFF(list);
            int iLIZ = C20971416vF.LIZ(list);
            C20971416vF.LIZLLL(list);
            C20971416vF.LJ(list);
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("screen_width", Float.valueOf(C17FL.LIZJ(C1621630sBy.LJJI())));
            jSONObject3.put("screen_height", Float.valueOf(C17FL.LIZJ(C1621630sBy.LJIL())));
            jSONObject3.put("container_width", iLJFF);
            jSONObject3.put("container_height", iLIZ);
            InterfaceC20901816k1 interfaceC20901816k12 = this.d;
            if (interfaceC20901816k12 == null || (interfaceC20912116lgU1 = interfaceC20901816k12.U1()) == null || (listEmptyList = interfaceC20912116lgU1.q30()) == null) {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            jSONObject3.put("punish_user_ids", new JSONArray((Collection) listEmptyList));
            JSONObject jSONObject4 = new JSONObject();
            jSONObject4.put("app_data", jSONObject);
            String str2 = c20971816vJ.LIZIZ;
            if (str2 == null && (str2 = this.D) == null) {
                str2 = "";
            }
            jSONObject4.put("sei_raw", str2);
            jSONObject4.put("extra_data", jSONObject3);
            this.u.setValue(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject4));
        }
    }

    @Override // X.C171M
    public final String gd(String key) throws JSONException {
        Object objCreateFailure;
        JsonObject asJsonObject;
        JsonElement jsonElement;
        InterfaceC20905916kg interfaceC20905916kgLLLLL;
        LiveData<String> liveDataUD0;
        String value;
        InterfaceC20905916kg interfaceC20905916kgLLLLL2;
        String string;
        boolean zAreEqual;
        Object obj;
        NextLiveData<Boolean> nextLiveDataIF0;
        NextLiveData<Boolean> nextLiveDataZN0;
        long jLongValue;
        InterfaceC1162204Zt<Long> interfaceC1162204ZtDl1;
        String value2;
        String string2;
        Object value3;
        Object value4;
        Object value5;
        IBattleStatsMeta value6;
        String metaLynxData;
        Object value7;
        LiveData<AbstractC20930516oe> liveDataN61;
        AbstractC20930516oe value8;
        RevPkState revPkStateLIZJ;
        Intrinsics.checkNotNullParameter(key, "key");
        Object obj2 = null;
        numValueOf = null;
        numValueOf = null;
        numValueOf = null;
        Integer numValueOf = null;
        Object value9 = null;
        Object value10 = null;
        C20902016k3 c20902016k3H0 = null;
        C20875616fn c20875616fnI2 = null;
        if (Intrinsics.areEqual(key, "pk_status")) {
            LiveData<?> liveData = this.H.get(key);
            if (liveData != null) {
                value7 = liveData.getValue();
            } else {
                value7 = null;
            }
            if (value7 == null) {
                InterfaceC20912116lg interfaceC20912116lg = this.e;
                if (interfaceC20912116lg != null && (liveDataN61 = interfaceC20912116lg.n61()) != null && (value8 = liveDataN61.getValue()) != null && (revPkStateLIZJ = value8.LIZJ()) != null) {
                    numValueOf = Integer.valueOf(revPkStateLIZJ.ordinal());
                }
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(LIZJ(numValueOf));
                Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
            }
        }
        if (Intrinsics.areEqual(key, "meta_data")) {
            LiveData<IBattleStatsMeta> battleStatsMeta = this.e.getBattleStatsMeta();
            if (battleStatsMeta == null || (value6 = battleStatsMeta.getValue()) == null || (metaLynxData = value6.getMetaLynxData()) == null) {
                return "";
            }
            return metaLynxData;
        }
        if (this.H.containsKey(key)) {
            LiveData<?> liveData2 = this.H.get(key);
            if (liveData2 != null) {
                value3 = liveData2.getValue();
            } else {
                value3 = null;
            }
            if (value3 instanceof String) {
                LiveData<?> liveData3 = this.H.get(key);
                if (liveData3 != null) {
                    value9 = liveData3.getValue();
                }
                Intrinsics.checkNotNull(value9, "null cannot be cast to non-null type kotlin.String");
                return (String) value9;
            }
            LiveData<?> liveData4 = this.H.get(key);
            if (liveData4 != null) {
                value4 = liveData4.getValue();
            } else {
                value4 = null;
            }
            if (value4 instanceof JSONObject) {
                LiveData<?> liveData5 = this.H.get(key);
                if (liveData5 == null || (value5 = liveData5.getValue()) == null || (value = value5.toString()) == null) {
                    return "";
                }
            } else {
                LiveData<?> liveData6 = this.H.get(key);
                if (liveData6 != null) {
                    value10 = liveData6.getValue();
                }
                String json = GsonProtectorUtils.toJson(Json.getGson(), value10);
                Intrinsics.checkNotNullExpressionValue(json, "gson.toJson(obj)");
                return json;
            }
        } else if (!Intrinsics.areEqual(key, "channel_id") && !Intrinsics.areEqual(key, "channel_id_str")) {
            if (Intrinsics.areEqual(key, Scene.SCENE_SERVICE)) {
                return String.valueOf(this.a.invoke().intValue());
            }
            if (Intrinsics.areEqual(key, "lynx_data")) {
                InterfaceC20910516lQ battleSettings = getBattleSettings();
                if (battleSettings == null || (value = battleSettings.getLynxData()) == null) {
                    return "";
                }
            } else {
                String str = "0";
                if (Intrinsics.areEqual(key, "skin_type")) {
                    C20917316mW skinConfig = getSkinConfig();
                    if (skinConfig != null && (string2 = Long.valueOf(skinConfig.LIZ).toString()) != null) {
                        return string2;
                    }
                } else {
                    if (Intrinsics.areEqual(key, "skin_config")) {
                        C20917316mW skinConfig2 = getSkinConfig();
                        if (skinConfig2 == null) {
                            return "";
                        }
                        String json2 = GsonProtectorUtils.toJson(Json.getGson(), skinConfig2.LIZIZ);
                        Intrinsics.checkNotNullExpressionValue(json2, "gson.toJson(obj)");
                        return json2;
                    }
                    int size = 0;
                    c = 0;
                    char c = 0;
                    zAreEqual = false;
                    boolean zAreEqual2 = false;
                    if (Intrinsics.areEqual(key, "clean_screen")) {
                        InterfaceC20901816k1 interfaceC20901816k1 = this.d;
                        if (interfaceC20901816k1 != null) {
                            c20902016k3H0 = interfaceC20901816k1.h0();
                        }
                        if (c20902016k3H0 != null && c20902016k3H0.LIZ()) {
                            c = 1;
                        }
                        if (c != 0) {
                            return ProfileManager.VERSION;
                        }
                    } else {
                        if (Intrinsics.areEqual(key, "need_last_result")) {
                            MutableLiveData<String> mutableLiveData = this.w;
                            if (mutableLiveData != null && (value2 = mutableLiveData.getValue()) != null) {
                                return value2;
                            }
                            return "0";
                        }
                        if (Intrinsics.areEqual(key, "interact_start_time")) {
                            InterfaceC20901816k1 interfaceC20901816k12 = this.d;
                            if (interfaceC20901816k12 != null) {
                                c20875616fnI2 = interfaceC20901816k12.i2();
                            }
                            if (c20875616fnI2 != null && (interfaceC1162204ZtDl1 = c20875616fnI2.dl1()) != null) {
                                jLongValue = interfaceC1162204ZtDl1.getValue().longValue();
                            } else {
                                jLongValue = 0;
                            }
                            return String.valueOf(jLongValue);
                        }
                        if (Intrinsics.areEqual(key, "user_infos")) {
                            String json3 = GsonProtectorUtils.toJson(Json.getGson(), getBattleUserInfoMap());
                            Intrinsics.checkNotNullExpressionValue(json3, "gson.toJson(obj)");
                            return json3;
                        }
                        if (Intrinsics.areEqual(key, "pk_audience_count")) {
                            JSONObject jSONObject = new JSONObject();
                            InterfaceC20896516jA interfaceC20896516jA = this.b;
                            if (interfaceC20896516jA != null && (nextLiveDataZN0 = interfaceC20896516jA.zN0()) != null) {
                                zAreEqual = Intrinsics.areEqual(nextLiveDataZN0.getValue(), Boolean.TRUE);
                            } else {
                                zAreEqual = false;
                            }
                            if (!zAreEqual) {
                                obj = "0";
                            } else {
                                obj = ProfileManager.VERSION;
                            }
                            jSONObject.put("left", obj);
                            InterfaceC20896516jA interfaceC20896516jA2 = this.b;
                            if (interfaceC20896516jA2 != null && (nextLiveDataIF0 = interfaceC20896516jA2.IF0()) != null) {
                                zAreEqual2 = Intrinsics.areEqual(nextLiveDataIF0.getValue(), Boolean.TRUE);
                            }
                            if (zAreEqual2) {
                                str = ProfileManager.VERSION;
                            }
                            jSONObject.put("right", str);
                            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                            Intrinsics.checkNotNull(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2);
                            return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2;
                        }
                        if (Intrinsics.areEqual(key, "online_cnt")) {
                            List<IAnchorLinkUser> value11 = this.v.getValue();
                            if (value11 != null) {
                                size = value11.size();
                            }
                            return String.valueOf(size);
                        }
                        if (Intrinsics.areEqual(key, "normal_to_multiple")) {
                            InterfaceC20901816k1 interfaceC20901816k13 = this.l;
                            if (interfaceC20901816k13 != null && (interfaceC20905916kgLLLLL2 = interfaceC20901816k13.LLLLL()) != null && (string = Boolean.valueOf(interfaceC20905916kgLLLLL2.rI0()).toString()) != null) {
                                return string;
                            }
                            return "false";
                        }
                        if (Intrinsics.areEqual(key, "pk_guest_info")) {
                            InterfaceC20901816k1 interfaceC20901816k14 = this.l;
                            if (interfaceC20901816k14 == null || (interfaceC20905916kgLLLLL = interfaceC20901816k14.LLLLL()) == null || (liveDataUD0 = interfaceC20905916kgLLLLL.UD0()) == null || (value = liveDataUD0.getValue()) == null) {
                                return "";
                            }
                        } else {
                            InterfaceC20910516lQ battleSettings2 = getBattleSettings();
                            if (this.z.get(battleSettings2) == null) {
                                this.z.clear();
                                HashMap<InterfaceC20910516lQ, JsonElement> map = this.z;
                                JsonElement jsonTree = GsonProtectorUtils.toJsonTree(Json.getGson(), battleSettings2);
                                Intrinsics.checkNotNullExpressionValue(jsonTree, "gson.toJsonTree(obj)");
                                map.put(battleSettings2, jsonTree);
                            }
                            try {
                                JsonElement jsonElement2 = this.z.get(battleSettings2);
                                if (jsonElement2 != null && (asJsonObject = jsonElement2.getAsJsonObject()) != null && (jsonElement = asJsonObject.get(key)) != null) {
                                    objCreateFailure = jsonElement.toString();
                                } else {
                                    objCreateFailure = null;
                                }
                                Result.m1866constructorimpl(objCreateFailure);
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.b.a.l.rev.im.mul1.dy.con5.rev21", "gdbk", "java/lang/Throwable", ProfileManager.VERSION);
                                objCreateFailure = ResultKt.createFailure(th);
                                Result.m1866constructorimpl(objCreateFailure);
                            }
                            if (!Result.m1872isFailureimpl(objCreateFailure)) {
                                obj2 = objCreateFailure;
                            }
                            String str2 = (String) obj2;
                            if (str2 == null) {
                                return "";
                            }
                            return str2;
                        }
                    }
                }
                return "0";
            }
        } else {
            return String.valueOf(getChannelID());
        }
        return value;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0262  */
    /* JADX WARN: Type inference failed for: r0v29, types: [X.16gp] */
    /* JADX WARN: Type inference failed for: r0v30, types: [X.16vM] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C20971016vB(kotlin.jvm.functions.Function0 r24, X.InterfaceC20896516jA r25, X.InterfaceC1487320ohL r26, X.InterfaceC20901816k1 r27, com.bytedance.android.live.revlink.impl.mergepk.pkbase.PkBaseDataContext r28, X.C20893616ih r29, com.bytedance.android.live.revlink.impl.plantform.AnchorLinkUserCenterV2 r30, X.C20893616ih r31, X.C20973216vX r32, X.InterfaceC20951616s3 r33, java.lang.String r34, X.InterfaceC20901816k1 r35) {
        /*
            Method dump skipped, instructions count: 616
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C20971016vB.<init>(kotlin.jvm.functions.Function0, X.16jA, X.0ohL, X.16k1, com.bytedance.android.live.revlink.impl.mergepk.pkbase.PkBaseDataContext, X.16ih, com.bytedance.android.live.revlink.impl.plantform.AnchorLinkUserCenterV2, X.16ih, X.16vX, X.16s3, java.lang.String, X.16k1):void");
    }
}
