package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.portrait.api.PortraitCenterService;
import com.ss.android.portrait.api.PortraitType;
import com.ss.android.ugc.aweme.feature.info.AwemeReflectUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.ml.infra.FeatureTypeConfig;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.12tC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public abstract class AbstractC19939512tC extends C0ISC {
    public static AbstractC19939512tC LJIILJJIL;
    public static int LJIILL;
    public static int LJIILLIIL;
    public static int LJIJI;
    public final String LIZIZ;
    public int LIZJ;
    public boolean LIZLLL;
    public String LJ;
    public String LJFF;
    public long LJI;
    public String LJII;
    public int LJIIIIZZ;
    public final ArrayList<Long> LJIIIZ;
    public ConcurrentHashMap<String, Object> LJIIJ;
    public ConcurrentHashMap<String, Object> LJIIJJI;
    public static final C19939612tD LJIIL = new C19939612tD();
    public static final ConcurrentHashMap<String, AbstractC19939512tC> LJIILIIL = new ConcurrentHashMap<>(16);
    public static final int LJIIZILJ = 64;
    public static final int LJIJ = 8;

    public ConcurrentHashMap<String, Object> LJIIIZ() {
        return null;
    }

    public Aweme LJIIJJI() {
        return null;
    }

    public JSONObject LJIILLIIL() {
        return null;
    }

    public List<String> LJIIZILJ() {
        return null;
    }

    public void LJJI(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
    }

    public final void LJJIIJ() {
        this.LJIIIIZZ = 1;
    }

    public final ConcurrentHashMap<String, Object> LJIIJ() {
        return this.LJIIJJI;
    }

    public final long LJIILL() {
        return this.LJI;
    }

    public final String LJIJ() {
        return this.LJFF;
    }

    public final String LJIJI() {
        return this.LJII;
    }

    public final String LJIL() {
        return this.LJ;
    }

    public final ArrayList<Long> LJJ() {
        return this.LJIIIZ;
    }

    public final int LJJIFFI() {
        return this.LJIIIIZZ;
    }

    @Override // X.C0ISC
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Feed(aidKey=");
        sb.append(this.LIZIZ);
        sb.append(", enterFrom=");
        sb.append(this.LJFF);
        sb.append(" requestId=");
        sb.append(this.LJ);
        sb.append(" begin=");
        sb.append(this.LJI);
        sb.append(" isStartLoadmore=");
        sb.append(this.LJIIIIZZ);
        sb.append(" fromActionType=");
        sb.append(this.LJII);
        sb.append(" featureMap=");
        sb.append(this.LIZ);
        sb.append(" cloudFeatureMap:");
        sb.append(this.LJIIJ);
        sb.append(" smartResults:");
        sb.append(this.LJIIJJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final void LJJIII(String str) {
        this.LJII = str;
    }

    public AbstractC19939512tC(String aidKey) {
        Intrinsics.checkNotNullParameter(aidKey, "aidKey");
        this.LIZIZ = aidKey;
        this.LJFF = "";
        this.LJII = "";
        this.LJIIIZ = new ArrayList<>(8);
    }

    public final ConcurrentHashMap<String, Object> LJIIL(FeatureTypeConfig featureConfig) {
        Intrinsics.checkNotNullParameter(featureConfig, "featureConfig");
        return LJIILIIL(featureConfig.getStrategyName(), C19940112tI.LIZ(featureConfig), featureConfig.getCloudFeatureFilterKeySet());
    }

    public final Object LJIJJ(String featureName) {
        Intrinsics.checkNotNullParameter(featureName, "featureName");
        ConcurrentHashMap<String, Object> concurrentHashMapLJIIIZ = LJIIIZ();
        if (concurrentHashMapLJIIIZ != null) {
            return concurrentHashMapLJIIIZ.get(featureName);
        }
        return null;
    }

    public final ConcurrentHashMap<String, Object> LJIILJJIL(JSONObject params) {
        String string;
        List listSplit$default;
        String string2;
        Intrinsics.checkNotNullParameter(params, "params");
        Object objOpt = params.opt("strategyName");
        if (objOpt == null) {
            objOpt = params.opt("strategy_name");
        }
        HashSet hashSet = null;
        if (objOpt != null) {
            string = objOpt.toString();
        } else {
            string = null;
        }
        Object objOpt2 = params.opt("type");
        if (objOpt2 != null && (string2 = objOpt2.toString()) != null) {
            listSplit$default = StringsKt__StringsKt.split$default((CharSequence) string2, new String[]{"|"}, false, 0, 6, (Object) null);
        } else {
            listSplit$default = null;
        }
        String strLIZIZ = C19940112tI.LIZIZ(listSplit$default);
        JSONArray jSONArrayOptJSONArray = params.optJSONArray("cloud_feature_filter_keys");
        if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() != 0) {
            hashSet = new HashSet();
            int length = jSONArrayOptJSONArray.length();
            for (int i = 0; i < length; i++) {
                hashSet.add(jSONArrayOptJSONArray.optString(i));
            }
        }
        return LJIILIIL(string, strLIZIZ, hashSet);
    }

    public final Object LJIJJLI(String str, String str2) throws JSONException {
        String aid;
        User author;
        String aid2;
        String nickname;
        Object obj;
        User author2;
        String nickname2 = null;
        if (str == null) {
            return null;
        }
        if (!C19930912ro.LJI(str2)) {
            JSONObject jSONObjectPutOpt = new JSONObject().putOpt("item_id", this.LIZIZ);
            PortraitCenterService.LJIIJ.getClass();
            C1760580vo5 c1760580vo5LJFF = C19929112rW.LIZ().LJFF(PortraitType.VIDEO, str2, str, jSONObjectPutOpt);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getOneCloudFeatureWithStrategy1 portrait aid:");
            Aweme awemeLJIIJJI = LJIIJJI();
            if (awemeLJIIJJI != null) {
                aid2 = awemeLJIIJJI.getAid();
            } else {
                aid2 = null;
            }
            sb.append(aid2);
            sb.append('-');
            Aweme awemeLJIIJJI2 = LJIIJJI();
            if (awemeLJIIJJI2 != null && (author2 = awemeLJIIJJI2.getAuthor()) != null) {
                nickname = author2.getNickname();
            } else {
                nickname = null;
            }
            sb.append(nickname);
            sb.append(" strategyName:");
            sb.append(str2);
            sb.append(" featureName:");
            sb.append(str);
            sb.append(" result:");
            sb.append(c1760580vo5LJFF);
            StringBuilderCache.release(sb);
            if (c1760580vo5LJFF != null && (obj = c1760580vo5LJFF.LIZ) != null) {
                return obj;
            }
        }
        Object objLJIJJ = LJIJJ(str);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("getOneCloudFeatureWithStrategy2 cloud aid:");
        Aweme awemeLJIIJJI3 = LJIIJJI();
        if (awemeLJIIJJI3 != null) {
            aid = awemeLJIIJJI3.getAid();
        } else {
            aid = null;
        }
        sb2.append(aid);
        sb2.append('-');
        Aweme awemeLJIIJJI4 = LJIIJJI();
        if (awemeLJIIJJI4 != null && (author = awemeLJIIJJI4.getAuthor()) != null) {
            nickname2 = author.getNickname();
        }
        sb2.append(nickname2);
        sb2.append(" strategyName:");
        sb2.append(str2);
        sb2.append(" featureName:");
        sb2.append(str);
        sb2.append(" result:");
        sb2.append(objLJIJJ);
        StringBuilderCache.release(sb2);
        return objLJIJJ;
    }

    public final Object LJJII(Aweme aweme, String serializedName) {
        Intrinsics.checkNotNullParameter(serializedName, "serializedName");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("reflect_");
        sb.append(serializedName);
        String strRelease = StringBuilderCache.release(sb);
        Object objLIZLLL = LIZLLL(strRelease);
        if (objLIZLLL == null && aweme != null) {
            AwemeReflectUtils value = AwemeReflectUtils.LIZIZ.getValue();
            value.getClass();
            try {
                if (value.LIZ == null) {
                    Field[] declaredFields = Aweme.class.getDeclaredFields();
                    Intrinsics.checkNotNullExpressionValue(declaredFields, "getDeclaredFields(...)");
                    value.LIZ = AwemeReflectUtils.LIZJ(declaredFields);
                }
                if (StringsKt__StringsKt.contains$default((CharSequence) serializedName, (CharSequence) ".", false, 2, (Object) null)) {
                    objLIZLLL = value.LIZ(aweme, StringsKt__StringsKt.split$default((CharSequence) serializedName, new String[]{"."}, false, 0, 6, (Object) null));
                } else {
                    objLIZLLL = AwemeReflectUtils.LIZIZ(aweme, serializedName, value.LIZ);
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.fea.inf7.awe64", "gawfie", "java/lang/Throwable", ProfileManager.VERSION);
                objLIZLLL = null;
            }
            LJFF(objLIZLLL, strRelease);
        }
        if (objLIZLLL == null) {
            return null;
        }
        if (!(objLIZLLL instanceof Boolean) && !(objLIZLLL instanceof Number) && !(objLIZLLL instanceof String)) {
            return FormatExtensionKtKt.toJSONString(objLIZLLL);
        }
        return objLIZLLL;
    }

    public final ConcurrentHashMap<String, Object> LJIILIIL(String str, String str2, Set<String> set) throws JSONException {
        String aid;
        User author;
        String aid2;
        User author2;
        Object obj;
        String nickname = null;
        if (str == null && str2 == null && set == null) {
            return null;
        }
        ConcurrentHashMap<String, Object> concurrentHashMap = new ConcurrentHashMap<>();
        if (!C19930912ro.LJI(str) && !C19930912ro.LJI(str)) {
            JSONObject jSONObjectPutOpt = new JSONObject().putOpt("item_id", this.LIZIZ);
            PortraitCenterService.LJIIJ.getClass();
            PortraitCenterService portraitCenterServiceLIZ = C19929112rW.LIZ();
            PortraitType portraitType = PortraitType.VIDEO;
            ConcurrentHashMap<String, C1760580vo5> concurrentHashMapLJIIJ = portraitCenterServiceLIZ.LJIIJ(str, portraitType, jSONObjectPutOpt);
            if (concurrentHashMapLJIIJ != null) {
                ConcurrentHashMap concurrentHashMap2 = new ConcurrentHashMap();
                for (Map.Entry<String, C1760580vo5> entry : concurrentHashMapLJIIJ.entrySet()) {
                    C1760580vo5 value = entry.getValue();
                    if (value != null && (obj = value.LIZ) != null) {
                        concurrentHashMap2.put(entry.getKey(), obj);
                    }
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("getCloudFeatures with not default aid:");
                Aweme awemeLJIIJJI = LJIIJJI();
                if (awemeLJIIJJI != null) {
                    aid2 = awemeLJIIJJI.getAid();
                } else {
                    aid2 = null;
                }
                sb.append(aid2);
                sb.append('-');
                Aweme awemeLJIIJJI2 = LJIIJJI();
                if (awemeLJIIJJI2 != null && (author2 = awemeLJIIJJI2.getAuthor()) != null) {
                    nickname = author2.getNickname();
                }
                sb.append(nickname);
                sb.append(" strategyName:");
                sb.append(str);
                sb.append(" result:");
                sb.append(concurrentHashMap2);
                StringBuilderCache.release(sb);
                if (!concurrentHashMap2.isEmpty()) {
                    concurrentHashMap.putAll(concurrentHashMap2);
                    if (set == null) {
                        return concurrentHashMap;
                    }
                }
            } else if (C19930912ro.LIZIZ.LIZ && (!C19930912ro.LIZJ.isEmpty())) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("getCloudFeatures with not default aid:");
                Aweme awemeLJIIJJI3 = LJIIJJI();
                if (awemeLJIIJJI3 != null) {
                    aid = awemeLJIIJJI3.getAid();
                } else {
                    aid = null;
                }
                sb2.append(aid);
                sb2.append('-');
                Aweme awemeLJIIJJI4 = LJIIJJI();
                if (awemeLJIIJJI4 != null && (author = awemeLJIIJJI4.getAuthor()) != null) {
                    nickname = author.getNickname();
                }
                sb2.append(nickname);
                sb2.append(" strategyName:");
                sb2.append(str);
                sb2.append(" no video portraits keys:");
                sb2.append(C19930912ro.LJIIIIZZ(str, portraitType));
                StringBuilderCache.release(sb2);
            }
        }
        ConcurrentHashMap<String, Object> concurrentHashMapLJIIIZ = LJIIIZ();
        if (concurrentHashMapLJIIIZ == null) {
            return concurrentHashMap;
        }
        for (Map.Entry<String, Object> entry2 : concurrentHashMapLJIIIZ.entrySet()) {
            if (set != null) {
                if (set.contains(entry2.getKey())) {
                    concurrentHashMap.put(entry2.getKey(), entry2.getValue());
                }
            } else if (str2 != null && C19940112tI.LIZJ(str2, entry2)) {
                concurrentHashMap.put(entry2.getKey(), entry2.getValue());
            }
        }
        return concurrentHashMap;
    }
}
