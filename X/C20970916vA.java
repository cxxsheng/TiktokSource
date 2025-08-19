package X;

import Y.AObjectS166S0100000_29;
import Y.AObjectS180S0100000_43;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.revlink.impl.multianchor.ui.UILayout;
import com.bytedance.android.live.revlink.impl.multianchor.utils.MultiEnterRoomTracer;
import com.bytedance.android.livesdk.link.model.IAnchorLinkUser;
import com.bytedance.android.livesdk.link.model.IBattleConfigSetting;
import com.bytedance.android.livesdk.link.model.IBattleUserInfo;
import com.bytedance.android.livesdk.link.model.IProfitInteractionScoreMessage;
import com.bytedance.android.livesdk.revenue.service.livecore.IRegion;
import com.bytedance.android.livesdkapi.depend.model.live.IRoomBase;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.revenue.platform.api.serialize.Json;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.ss.android.ugc.aweme.miniapp_api.MicroConstants;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.16vA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20970916vA implements C171M {
    public final MutableLiveData<List<IAnchorLinkUser>> A;
    public final MutableLiveData<Boolean> B;
    public final AObjectS180S0100000_43 C;
    public final AObjectS166S0100000_29 D;
    public final C20881616gl E;
    public final C20972016vL F;
    public final AObjectS180S0100000_43 G;
    public final HashMap<String, LiveData<?>> H;
    public final Map<String, LiveData<Pair<String, JSONObject>>> I;
    public final Function0<Integer> a;
    public final InterfaceC20896516jA b;
    public final InterfaceC1487320ohL c;
    public final InterfaceC20901816k1 d;
    public final InterfaceC20912116lg e;
    public final InterfaceC20971916vK f;
    public final InterfaceC20944616qv g;
    public final InterfaceC20973516va h;
    public final InterfaceC20951616s3 i;
    public final String j;
    public final InterfaceC20901816k1 k;
    public final MutableLiveData<JSONObject> l;

    /* renamed from: m, reason: collision with root package name */
    public final MutableLiveData<String> f4336m;
    public final MutableLiveData<C20971816vJ> n;
    public final CompositeDisposable o;
    public String p;
    public final MutableLiveData<JSONObject> q;
    public final MutableLiveData<Long> r;
    public final MutableLiveData<String> s;

    /* renamed from: t, reason: collision with root package name */
    public final MutableLiveData<String> f4337t;
    public final MutableLiveData<String> u;
    public final MutableLiveData<JSONObject> v;
    public final MutableLiveData<Integer> w;
    public final MutableLiveData<Boolean> x;
    public final boolean y;
    public final MutableLiveData<JSONObject> z;

    @Override // X.C171M
    public final void fd(C17MI c17mi) {
    }

    @Override // X.C171M
    public final LiveData La() {
        return this.B;
    }

    @Override // X.C171M
    public final LiveData cd() {
        return this.n;
    }

    @Override // X.C171M
    public final HashMap<String, LiveData<?>> hd() {
        return this.H;
    }

    @Override // X.C171M
    public final Map<String, LiveData<Pair<String, JSONObject>>> jd() {
        return this.I;
    }

    public final C20875616fn LIZIZ() {
        InterfaceC20901816k1 interfaceC20901816k1 = this.d;
        if (interfaceC20901816k1 != null) {
            return interfaceC20901816k1.i2();
        }
        return null;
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

    public final String LIZ() {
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

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v10, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v7, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v8, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r3v9, types: [java.util.List] */
    public final void LJ() {
        List<ILinkPlayerInfoBridge> listEmptyList;
        List<ILinkPlayerInfoBridge> listEmptyList2;
        Integer numValueOf;
        ?? EmptyList;
        ?? EmptyList2;
        NextLiveData<Boolean> nextLiveDataIF0;
        NextLiveData<Boolean> nextLiveDataZN0;
        JSONObject jSONObject = new JSONObject();
        InterfaceC20896516jA interfaceC20896516jA = this.b;
        if (interfaceC20896516jA != null && (nextLiveDataZN0 = interfaceC20896516jA.zN0()) != null && Intrinsics.areEqual(nextLiveDataZN0.getValue(), Boolean.TRUE)) {
            listEmptyList = ((InterfaceC20905216kZ) C658270Pl8.LIZ(InterfaceC20905216kZ.class)).G30(true);
        } else {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        InterfaceC20896516jA interfaceC20896516jA2 = this.b;
        if (interfaceC20896516jA2 != null && (nextLiveDataIF0 = interfaceC20896516jA2.IF0()) != null && Intrinsics.areEqual(nextLiveDataIF0.getValue(), Boolean.TRUE)) {
            listEmptyList2 = ((InterfaceC20905216kZ) C658270Pl8.LIZ(InterfaceC20905216kZ.class)).G30(false);
        } else {
            listEmptyList2 = CollectionsKt__CollectionsKt.emptyList();
        }
        Integer numValueOf2 = null;
        if (listEmptyList != null) {
            numValueOf = Integer.valueOf(listEmptyList.size());
        } else {
            numValueOf = null;
        }
        jSONObject.put("left_guest_count", numValueOf);
        if (listEmptyList != null) {
            EmptyList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listEmptyList, 10));
            Iterator it = listEmptyList.iterator();
            while (it.hasNext()) {
                EmptyList.add(new JSONObject(C20972216vN.LJ((FlexModel) it.next())));
            }
        } else {
            EmptyList = 0;
        }
        if (EmptyList == 0) {
            EmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        jSONObject.put("left_guest_list", JSONObject.wrap(EmptyList));
        if (listEmptyList2 != null) {
            EmptyList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listEmptyList2, 10));
            Iterator it2 = listEmptyList2.iterator();
            while (it2.hasNext()) {
                EmptyList2.add(new JSONObject(C20972216vN.LJ((FlexModel) it2.next())));
            }
        } else {
            EmptyList2 = 0;
        }
        if (EmptyList2 == 0) {
            EmptyList2 = CollectionsKt__CollectionsKt.emptyList();
        }
        jSONObject.put("right_guest_list", JSONObject.wrap(EmptyList2));
        if (listEmptyList2 != null) {
            numValueOf2 = Integer.valueOf(listEmptyList2.size());
        }
        jSONObject.put("right_guest_count", numValueOf2);
        this.z.setValue(jSONObject);
    }

    @Override // X.C171M
    public final String gd(String key) {
        InterfaceC20912116lg interfaceC20912116lg;
        Map<String, IBattleUserInfo> userInfoMap;
        String string;
        IBattleConfigSetting iBattleConfigSettingXr0;
        LiveData<String> battleEffectInfo;
        Object jSONObject;
        InterfaceC1162704Zy<IProfitInteractionScoreMessage> interfaceC1162704ZyBl1;
        IProfitInteractionScoreMessage value;
        Object value2;
        Object value3;
        Object value4;
        Intrinsics.checkNotNullParameter(key, "key");
        if (this.H.containsKey(key)) {
            LiveData<?> liveData = this.H.get(key);
            Object value5 = null;
            if (liveData != null) {
                value2 = liveData.getValue();
            } else {
                value2 = null;
            }
            if (value2 instanceof String) {
                LiveData<?> liveData2 = this.H.get(key);
                if (liveData2 != null) {
                    value5 = liveData2.getValue();
                }
                Intrinsics.checkNotNull(value5, "null cannot be cast to non-null type kotlin.String");
                return (String) value5;
            }
            LiveData<?> liveData3 = this.H.get(key);
            if (liveData3 != null) {
                value3 = liveData3.getValue();
            } else {
                value3 = null;
            }
            if (value3 instanceof JSONObject) {
                LiveData<?> liveData4 = this.H.get(key);
                if (liveData4 == null || (value4 = liveData4.getValue()) == null || (string = value4.toString()) == null) {
                    return "";
                }
            } else {
                LiveData<?> liveData5 = this.H.get(key);
                if (liveData5 != null) {
                    value5 = liveData5.getValue();
                }
                String json = GsonProtectorUtils.toJson(Json.getGson(), value5);
                Intrinsics.checkNotNullExpressionValue(json, "gson.toJson(obj)");
                return json;
            }
        } else {
            if (Intrinsics.areEqual(key, "linkmic_score")) {
                C20875616fn c20875616fnLIZIZ = LIZIZ();
                if (c20875616fnLIZIZ == null || (interfaceC1162704ZyBl1 = c20875616fnLIZIZ.bl1()) == null || (value = interfaceC1162704ZyBl1.getValue()) == null || (jSONObject = value.getAnchorInfoMap()) == null) {
                    jSONObject = new JSONObject();
                }
                return jSONObject.toString();
            }
            if (Intrinsics.areEqual(key, "prop_card_info")) {
                InterfaceC20912116lg interfaceC20912116lg2 = this.e;
                if (interfaceC20912116lg2 == null || (battleEffectInfo = interfaceC20912116lg2.getBattleEffectInfo()) == null || (string = battleEffectInfo.getValue()) == null) {
                    return "";
                }
            } else if (Intrinsics.areEqual(key, "battle_settings")) {
                InterfaceC20912116lg interfaceC20912116lg3 = this.e;
                if (interfaceC20912116lg3 == null || (iBattleConfigSettingXr0 = interfaceC20912116lg3.Xr0()) == null || (string = iBattleConfigSettingXr0.toString()) == null) {
                    return "";
                }
            } else if (!Intrinsics.areEqual(key, "play_anchor_list") || (interfaceC20912116lg = this.e) == null || (userInfoMap = interfaceC20912116lg.getUserInfoMap()) == null || (string = userInfoMap.toString()) == null) {
                return "";
            }
        }
        return string;
    }

    public final void LIZLLL(C20971816vJ c20971816vJ) {
        String string;
        List<C20971516vG> list;
        String strLIZ;
        Integer layoutType;
        UILayout uILayoutLIZIZ;
        long jLongValue;
        List<String> listEmptyList;
        InterfaceC20912116lg interfaceC20912116lgU1;
        InterfaceC1162204Zt<Long> channelId;
        boolean zLJI;
        C20902216k5 c20902216k5A2;
        String string2;
        C20903816kL c20903816kLN;
        C20903816kL c20903816kLN2;
        InterfaceC20901816k1 interfaceC20901816k1 = this.d;
        if (interfaceC20901816k1 != null && (c20903816kLN2 = interfaceC20901816k1.N()) != null) {
            string = Long.valueOf(c20903816kLN2.LIZJ()).toString();
        } else {
            string = null;
        }
        if (!Intrinsics.areEqual(string, this.f4336m.getValue())) {
            MutableLiveData<String> mutableLiveData = this.f4336m;
            InterfaceC20901816k1 interfaceC20901816k12 = this.d;
            if (interfaceC20901816k12 != null && (c20903816kLN = interfaceC20901816k12.N()) != null) {
                string2 = Long.valueOf(c20903816kLN.LIZJ()).toString();
            } else {
                string2 = null;
            }
            mutableLiveData.setValue(string2);
        }
        if (c20971816vJ != null && (list = c20971816vJ.LIZ) != null && !list.isEmpty()) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(MicroConstants.Key.VERSION, 6);
            InterfaceC20973516va interfaceC20973516va = this.h;
            if (interfaceC20973516va != null) {
                strLIZ = interfaceC20973516va.LIZ();
            } else {
                strLIZ = null;
            }
            JSONObject jSONObject2 = new JSONObject();
            if (strLIZ == null) {
                strLIZ = "0";
            }
            jSONObject2.put("focus_id", strLIZ);
            InterfaceC20973516va interfaceC20973516va2 = this.h;
            if (interfaceC20973516va2 != null) {
                layoutType = interfaceC20973516va2.getLayoutType();
            } else {
                layoutType = null;
            }
            jSONObject2.put("layout_type", layoutType);
            Iterator<C20971516vG> it = list.iterator();
            int i = 0;
            while (true) {
                if (it.hasNext()) {
                    C20971516vG next = it.next();
                    if (this.j != null && (!StringsKt__StringsKt.isBlank(r0)) && Intrinsics.areEqual(this.j, next.LIZ)) {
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
            InterfaceC20901816k1 interfaceC20901816k13 = this.d;
            if (interfaceC20901816k13 != null && (c20902216k5A2 = interfaceC20901816k13.A2()) != null) {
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
                InterfaceC20951616s3 interfaceC20951616s3 = this.i;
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
            JSONObject jSONObject3 = new JSONObject();
            int iLJFF = C20971416vF.LJFF(list);
            int iLIZ = C20971416vF.LIZ(list);
            C20971416vF.LIZLLL(list);
            C20971416vF.LJ(list);
            JSONObject jSONObject4 = new JSONObject();
            jSONObject4.put("screen_width", Float.valueOf(C17FL.LIZJ(C1621630sBy.LJJI())));
            jSONObject4.put("screen_height", Float.valueOf(C17FL.LIZJ(C1621630sBy.LJIL())));
            jSONObject4.put("container_width", iLJFF);
            jSONObject4.put("container_height", iLIZ);
            InterfaceC20901816k1 interfaceC20901816k14 = this.d;
            if (interfaceC20901816k14 == null || (interfaceC20912116lgU1 = interfaceC20901816k14.U1()) == null || (listEmptyList = interfaceC20912116lgU1.q30()) == null) {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            jSONObject4.put("punish_user_ids", new JSONArray((Collection) listEmptyList));
            jSONObject3.put("extra_info", jSONObject4);
            jSONObject3.put("app_data", jSONObject);
            String str2 = c20971816vJ.LIZIZ;
            if (str2 == null && (str2 = this.p) == null) {
                str2 = "";
            }
            jSONObject3.put("meta_sei", str2);
            this.l.setValue(jSONObject3);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x01dc  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x01f5 A[LOOP:2: B:102:0x01ef->B:104:0x01f5, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:137:0x02a8  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x02ba  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x02bc  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x016c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final org.json.JSONObject LIZJ(int r11) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 703
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C20970916vA.LIZJ(int):org.json.JSONObject");
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x01b8  */
    /* JADX WARN: Type inference failed for: r0v18, types: [X.16gl] */
    /* JADX WARN: Type inference failed for: r0v19, types: [X.16vL] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C20970916vA(kotlin.jvm.functions.Function0 r18, X.InterfaceC20896516jA r19, X.InterfaceC1487320ohL r20, X.InterfaceC20901816k1 r21, com.bytedance.android.live.revlink.impl.mergepk.pkbase.PkBaseDataContext r22, X.C20893616ih r23, com.bytedance.android.live.revlink.impl.plantform.AnchorLinkUserCenterV2 r24, X.C20893616ih r25, X.C20973216vX r26, X.InterfaceC20951616s3 r27, java.lang.String r28, X.InterfaceC20901816k1 r29) {
        /*
            Method dump skipped, instructions count: 446
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C20970916vA.<init>(kotlin.jvm.functions.Function0, X.16jA, X.0ohL, X.16k1, com.bytedance.android.live.revlink.impl.mergepk.pkbase.PkBaseDataContext, X.16ih, com.bytedance.android.live.revlink.impl.plantform.AnchorLinkUserCenterV2, X.16ih, X.16vX, X.16s3, java.lang.String, X.16k1):void");
    }
}
