package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.challenge.model.ChallengeDetailParam;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZDv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C900400ZDv {
    public static final Map<String, C900380ZDt> LIZ = new LinkedHashMap();
    public static final C900380ZDt LIZIZ = new C900380ZDt(new ChallengeDetailParam("", "", "", "", false, 0, 0, "", 0, false, false, false, null, "", null, -1, null, -1, "", "", "", "", null, null, false, null, null, false, null, null), -1);

    public static C900380ZDt LIZ(ChallengeDetailParam detailParam, int i) {
        Intrinsics.checkNotNullParameter(detailParam, "detailParam");
        C900380ZDt c900380ZDt = new C900380ZDt(detailParam, i);
        Map<String, C900380ZDt> map = LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(detailParam.getCid());
        sb.append(i);
        map.put(StringBuilderCache.release(sb), c900380ZDt);
        return c900380ZDt;
    }

    public static C900380ZDt LIZIZ(ChallengeDetailParam detailParam, int i) {
        Intrinsics.checkNotNullParameter(detailParam, "detailParam");
        Map<String, C900380ZDt> map = LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(detailParam.getCid());
        sb.append(i);
        C900380ZDt c900380ZDt = (C900380ZDt) ((LinkedHashMap) map).get(StringBuilderCache.release(sb));
        if (c900380ZDt == null) {
            return LIZIZ;
        }
        return c900380ZDt;
    }
}
