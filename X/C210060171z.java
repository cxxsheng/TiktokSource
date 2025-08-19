package X;

import Y.AObjectS179S0300000_43;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.link.data.RevPkResult;
import com.bytedance.android.livesdk.link.model.IBattleSkinConfig;
import com.bytedance.android.livesdk.link.model.IBattleUserInfo;
import com.bytedance.android.livesdk.link.model.IBreakthroughInfo;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.revenue.platform.api.serialize.Json;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.171z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C210060171z {
    public static final MediatorLiveData LIZ(MutableLiveData mutableLiveData, C21028317Ao viewState, Function0 getChannelID) {
        Intrinsics.checkNotNullParameter(mutableLiveData, "<this>");
        Intrinsics.checkNotNullParameter(viewState, "viewState");
        Intrinsics.checkNotNullParameter(getChannelID, "getChannelID");
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        mediatorLiveData.addSource(mutableLiveData, new C515610K3w(new AObjectS179S0300000_43(viewState, getChannelID, mediatorLiveData, 9)));
        return mediatorLiveData;
    }

    public static final JSONObject LIZIZ(C21028217An c21028217An, C21028317Ao c21028317Ao, Integer num) throws JSONException {
        JSONObject jSONObjectLIZJ;
        JSONObject jSONObjectLIZJ2;
        JSONObject jSONObjectLIZJ3;
        Integer numValueOf;
        List<InterfaceC20899116ja> listEmptyList;
        JSONObject jSONObjectLIZJ4;
        C20965616uJ value;
        IBreakthroughInfo iBreakthroughInfoLIZ;
        AbstractC20962916ts value2;
        RevPkResult revPkResultLIZ;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("state", num);
        InterfaceC20910516lQ interfaceC20910516lQLIZIZ = c21028317Ao.LIZIZ();
        String value3 = null;
        if (interfaceC20910516lQLIZIZ != null) {
            jSONObjectLIZJ = C20972216vN.LIZJ(interfaceC20910516lQLIZIZ);
        } else {
            jSONObjectLIZJ = null;
        }
        jSONObject.put("battle_settings", jSONObjectLIZJ);
        IBattleUserInfo iBattleUserInfo = c21028317Ao.LJFF;
        if (iBattleUserInfo != null) {
            jSONObjectLIZJ2 = C20972216vN.LIZJ(iBattleUserInfo);
        } else {
            jSONObjectLIZJ2 = null;
        }
        jSONObject.put("play_anchor_list", jSONObjectLIZJ2);
        jSONObject.put("skin_type", c21028317Ao.LIZJ);
        IBattleSkinConfig iBattleSkinConfigLIZJ = c21028317Ao.LIZJ();
        if (iBattleSkinConfigLIZJ != null) {
            jSONObjectLIZJ3 = C20972216vN.LIZJ(iBattleSkinConfigLIZJ);
        } else {
            jSONObjectLIZJ3 = null;
        }
        jSONObject.put("skin_config", jSONObjectLIZJ3);
        jSONObject.put("remain_time", c21028217An.LJFF.getValue());
        MutableLiveData<AbstractC20962916ts> mutableLiveData = c21028217An.LJIIIZ;
        if (mutableLiveData != null && (value2 = mutableLiveData.getValue()) != null && (revPkResultLIZ = value2.LIZ()) != null) {
            numValueOf = Integer.valueOf(revPkResultLIZ.ordinal());
        } else {
            numValueOf = null;
        }
        jSONObject.put("result", numValueOf);
        JSONObject jSONObject2 = new JSONObject();
        C20965616uJ value4 = c21028217An.LJII.getValue();
        if (value4 == null || (listEmptyList = value4.LIZIZ()) == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listEmptyList, 10));
        Iterator<T> it = listEmptyList.iterator();
        while (it.hasNext()) {
            String json = GsonProtectorUtils.toJson(Json.getGson(), it.next());
            Intrinsics.checkNotNullExpressionValue(json, "gson.toJson(obj)");
            arrayList.add(new JSONObject(json));
        }
        jSONObject2.put("battle_scores", JSONObject.wrap(arrayList));
        MutableLiveData<C20965616uJ> mutableLiveData2 = c21028217An.LJII;
        if (mutableLiveData2 != null && (value = mutableLiveData2.getValue()) != null && (iBreakthroughInfoLIZ = value.LIZ()) != null) {
            jSONObjectLIZJ4 = C20972216vN.LIZJ(iBreakthroughInfoLIZ);
        } else {
            jSONObjectLIZJ4 = null;
        }
        jSONObject2.put("pve_data", jSONObjectLIZJ4);
        jSONObject.put("play_scores", jSONObject2);
        jSONObject.put("team_task", c21028217An.LJIIIIZZ.getValue());
        jSONObject.put("contribution_list", (Object) null);
        MutableLiveData<String> mutableLiveData3 = c21028217An.LJIIJJI;
        if (mutableLiveData3 != null) {
            value3 = mutableLiveData3.getValue();
        }
        jSONObject.put("channel_id", value3);
        return jSONObject;
    }
}
