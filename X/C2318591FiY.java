package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.shortvideo.network.factory.CreativeNetworkFactory;
import com.ss.ugc.aweme.creative.CreativeRecommendEffectMobModel;
import com.ss.ugc.aweme.creative.CreativeRecommendMobModel;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* renamed from: X.1FiY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2318591FiY {
    public static final ArrayList<String> LIZ;
    public static CreativeRecommendMobModel LIZIZ;
    public static final C2318601FiZ LIZJ;
    public static final String LIZLLL;
    public static final String LJ;
    public static final C2318601FiZ LJFF;

    @JvmStatic
    public static final CreativeRecommendMobModel LIZIZ() {
        if (LIZIZ.getEffectRecommendModel() == null) {
            LIZIZ.setEffectRecommendModel(new CreativeRecommendEffectMobModel(new ArrayList(), new ArrayList(), new ArrayList()));
        }
        return LIZIZ;
    }

    static {
        ArrayList<String> arrayListArrayListOf = CollectionsKt__CollectionsKt.arrayListOf("homepage_hot", "homepage_fresh", "homepage_follow", "homepage_familiar", "personal_homepage", "homepage_life", "homepage_mediumvideo", "homepage_hangout", "homepage_square", "message", "chat", "general_search", "others_homepage");
        LIZ = arrayListArrayListOf;
        LIZIZ = new CreativeRecommendMobModel(null, null, null, null, null, null, null, null, null, null, null);
        LIZJ = new C2318601FiZ(0);
        LIZLLL = "creative_prepage_name";
        LJ = "creative_prepage_play_gid";
        LJFF = new C2318601FiZ(0);
        try {
            String stringValue = ABManager.getInstance().getStringValue(true, "recommend_mob_event_page_list", 31744, "");
            if (stringValue != null && stringValue.length() != 0) {
                List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) stringValue, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null);
                if (!listSplit$default.isEmpty()) {
                    arrayListArrayListOf.addAll(listSplit$default);
                }
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sho.mon.rec2.cre15", "<clinit>", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    @JvmStatic
    public static final String LIZJ(CreativeRecommendMobModel creativeRecommendMobModel) {
        if (creativeRecommendMobModel == null) {
            return "";
        }
        String json = GsonProtectorUtils.toJson(CreativeNetworkFactory.LIZLLL(), creativeRecommendMobModel);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        return json;
    }

    @JvmStatic
    public static final Map<String, String> LIZLLL(CreativeRecommendMobModel creativeRecommendMobModel) {
        String lastPlayGid;
        String lastpagePlayGid;
        String lastpageName;
        String lastpagePlayAuthorId;
        String prepagePlayGid;
        String prepageName;
        String rootGid;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String str = "";
        if (creativeRecommendMobModel == null || (lastPlayGid = creativeRecommendMobModel.getLastPlayGid()) == null) {
            lastPlayGid = "";
        }
        linkedHashMap.put("last_play_gid", lastPlayGid);
        if (creativeRecommendMobModel == null || (lastpagePlayGid = creativeRecommendMobModel.getLastpagePlayGid()) == null) {
            lastpagePlayGid = "";
        }
        linkedHashMap.put("lastpage_play_gid", lastpagePlayGid);
        if (creativeRecommendMobModel == null || (lastpageName = creativeRecommendMobModel.getLastpageName()) == null) {
            lastpageName = "";
        }
        linkedHashMap.put("lastpage_name", lastpageName);
        if (creativeRecommendMobModel == null || (lastpagePlayAuthorId = creativeRecommendMobModel.getLastpagePlayAuthorId()) == null) {
            lastpagePlayAuthorId = "";
        }
        linkedHashMap.put("lastpage_play_author_id", lastpagePlayAuthorId);
        if (creativeRecommendMobModel == null || (prepagePlayGid = creativeRecommendMobModel.getPrepagePlayGid()) == null) {
            prepagePlayGid = "";
        }
        linkedHashMap.put("prepage_play_gid", prepagePlayGid);
        if (creativeRecommendMobModel == null || (prepageName = creativeRecommendMobModel.getPrepageName()) == null) {
            prepageName = "";
        }
        linkedHashMap.put("prepage_name", prepageName);
        if (creativeRecommendMobModel != null && (rootGid = creativeRecommendMobModel.getRootGid()) != null) {
            str = rootGid;
        }
        linkedHashMap.put("root_gid", str);
        return linkedHashMap;
    }

    @JvmStatic
    public static final String LIZ(CreativeRecommendMobModel creativeRecommendMobModel, String str) {
        if (creativeRecommendMobModel != null) {
            try {
                if (str != null) {
                    return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject(str).put("root_gid", creativeRecommendMobModel.getRootGid()));
                }
                return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject().put("root_gid", creativeRecommendMobModel.getRootGid()));
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sho.mon.rec2.cre15", "aroogidi", "java/lang/Throwable", ProfileManager.VERSION);
                Object objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
                Result.m1865boximpl(objCreateFailure);
            }
        }
        return str;
    }
}
