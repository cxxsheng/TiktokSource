package X;

import Y.AContinuationS321S0200000_44;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import bolts.Task;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.challenge.recommend.LocalHashTagDataSource;
import com.ss.android.ugc.aweme.challenge.recommend.RecommendHashTagApi;
import com.ss.android.ugc.aweme.challenge.recommend.RecommendHashTagResponse;
import com.ss.android.ugc.aweme.commercialize.utils.TrackMacUtils;
import com.ss.android.ugc.aweme.discover.model.Challenge;
import com.ss.android.ugc.effectmanager.common.utils.JsonExtKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.18RM, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C18RM extends ViewModel implements C0U39 {
    public MutableLiveData<RecommendHashTagResponse> a;

    @Override // X.C0U39
    public final MutableLiveData<RecommendHashTagResponse> Qh() {
        if (this.a == null) {
            this.a = new MutableLiveData<>();
        }
        return this.a;
    }

    @Override // X.C0U39
    public final void bb(C738400Sr5 c738400Sr5) throws JSONException {
        if (this.a == null) {
            this.a = new MutableLiveData<>();
        }
        String str = "";
        C18RP.LIZIZ(c738400Sr5.LIZLLL, "", "challenge_intervene");
        RecommendHashTagApi.HashTagApi hashTagApi = RecommendHashTagApi.LIZ;
        MutableLiveData<RecommendHashTagResponse> data = this.a;
        Intrinsics.checkNotNullParameter(data, "data");
        JSONObject jSONObject = new JSONObject(c738400Sr5.LJI);
        List<Challenge> listLIZ = new LocalHashTagDataSource().LIZ(Boolean.FALSE);
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLIZ, 10));
        Iterator it = ((ArrayList) listLIZ).iterator();
        while (it.hasNext()) {
            arrayList.add(((Challenge) it.next()).getChallengeName());
        }
        jSONObject.put("history_hashtag", arrayList);
        Map<String, Object> map = JsonExtKt.toMap(jSONObject);
        String str2 = c738400Sr5.LIZLLL;
        if (str2 != null) {
            str = str2;
        }
        C18RO c18roLIZ = C18RP.LIZ(str);
        c18roLIZ.getClass();
        if (!Intrinsics.areEqual(c18roLIZ, C18RN.LIZ) && c18roLIZ.LIZLLL == 0) {
            c18roLIZ.LIZLLL = System.currentTimeMillis();
        }
        RecommendHashTagApi.HashTagApi hashTagApi2 = RecommendHashTagApi.LIZ;
        Intrinsics.checkNotNull(hashTagApi2);
        String str3 = c738400Sr5.LIZLLL;
        String str4 = c738400Sr5.LIZIZ;
        String str5 = c738400Sr5.LIZ;
        String str6 = c738400Sr5.LIZJ;
        TrackMacUtils trackMacUtils = TrackMacUtils.LIZ;
        hashTagApi2.fetchRecommendHashTags(str3, str4, str5, str6, TrackMacUtils.LIZ(), GsonProtectorUtils.toJson(new Gson(), map, Map.class), Integer.valueOf(c738400Sr5.LJFF), ((ArrayList) new LocalHashTagDataSource().LIZ(Boolean.TRUE)).size(), c738400Sr5.LJII).continueWith(new AContinuationS321S0200000_44(data, c738400Sr5, 4), Task.UI_THREAD_EXECUTOR);
    }
}
