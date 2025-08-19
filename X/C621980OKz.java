package X;

import com.bytedance.android.ec.core.imagex.ECImageTrackHandler$onReport$1;
import com.bytedance.android.ec.core.imagex.ECImageTrackHandlerKt;
import com.bytedance.android.ec.core.imagex.ECImageTrackHandlerKt$launchSubContext$1;
import com.bytedance.android.ec.core.imagex.ImageExperiments;
import com.facebook.imagepipeline.request.ImageRequest;
import java.util.WeakHashMap;
import kotlin.jvm.internal.ALambdaS898S0100000_14;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import org.json.JSONObject;

/* renamed from: X.0OKz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C621980OKz {
    public static final C621980OKz LIZ = new C621980OKz();
    public static final WeakHashMap<C1886380z4z, C1886280z4p> LIZIZ = new WeakHashMap<>();

    public final C1886280z4p LIZIZ(Object obj) {
        if (obj instanceof C1886380z4z) {
            WeakHashMap<C1886380z4z, C1886280z4p> weakHashMap = LIZIZ;
            C1886280z4p c1886280z4p = weakHashMap.get(obj);
            if (c1886280z4p == null) {
                synchronized (this) {
                    c1886280z4p = weakHashMap.get(obj);
                    if (c1886280z4p == null) {
                        c1886280z4p = new C1886280z4p((C1886380z4z) obj);
                        weakHashMap.put(obj, c1886280z4p);
                    }
                }
            }
            return c1886280z4p;
        }
        return null;
    }

    public static boolean LIZ(C1886280z4p c1886280z4p, ImageRequest imageRequest) {
        int iHashCode;
        Long l;
        Long l2;
        if (imageRequest != null) {
            iHashCode = imageRequest.hashCode();
        } else {
            iHashCode = 0;
        }
        C0OL1 c0ol1 = c1886280z4p.LJIL.get(String.valueOf(iHashCode));
        if (c0ol1 == null || c0ol1.LIZLLL == null || (l = c0ol1.LIZIZ) == null || l.longValue() <= 0 || (l2 = c0ol1.LIZ) == null || l2.longValue() <= 0) {
            return false;
        }
        return true;
    }

    public static void LIZLLL(C1886280z4p c1886280z4p, ImageRequest imageRequest) {
        int iHashCode;
        int iIntValue;
        int iHashCode2 = 0;
        if (imageRequest != null) {
            iHashCode = imageRequest.hashCode();
        } else {
            iHashCode = 0;
        }
        String strValueOf = String.valueOf(iHashCode);
        if (imageRequest != null) {
            iHashCode2 = imageRequest.hashCode();
        }
        C0OL1 c0ol1 = c1886280z4p.LJIL.get(String.valueOf(iHashCode2));
        if (c0ol1 != null) {
            c1886280z4p.LJIL.remove(strValueOf);
            Long l = c0ol1.LIZ;
            if (l != null) {
                long jLongValue = l.longValue();
                Long l2 = c0ol1.LIZIZ;
                if (l2 != null) {
                    long jLongValue2 = l2.longValue();
                    Integer num = c0ol1.LIZJ;
                    if (num != null) {
                        iIntValue = num.intValue();
                    } else {
                        iIntValue = -1;
                    }
                    C621970OKy c621970OKy = c0ol1.LIZLLL;
                    if (c621970OKy != null && jLongValue2 > 0 && jLongValue > 0) {
                        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.MainScope(), Dispatchers.getUnconfined(), null, new ECImageTrackHandlerKt$launchSubContext$1(new ECImageTrackHandler$onReport$1(c621970OKy, iIntValue, jLongValue, jLongValue2, imageRequest, c1886280z4p, null), null), 2, null);
                    }
                }
            }
        }
    }

    public final void LIZJ(ImageRequest imageRequest, C1886380z4z c1886380z4z, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3, JSONObject jSONObject4) {
        C1886280z4p c1886280z4pLIZIZ;
        ImageExperiments.LIZ.getClass();
        if (!((Boolean) ImageExperiments.LJ.getValue()).booleanValue()) {
            return;
        }
        if (c1886380z4z instanceof C1886280z4p) {
            c1886280z4pLIZIZ = (C1886280z4p) c1886380z4z;
        } else {
            c1886280z4pLIZIZ = LIZIZ(c1886380z4z);
        }
        if (c1886280z4pLIZIZ != null) {
            ECImageTrackHandlerKt.LIZIZ(c1886280z4pLIZIZ, imageRequest, jSONObject);
            ECImageTrackHandlerKt.LIZ(c1886280z4pLIZIZ, imageRequest, new ALambdaS898S0100000_14(new C621970OKy(jSONObject2, jSONObject3, jSONObject4), 3));
            if (LIZ(c1886280z4pLIZIZ, imageRequest)) {
                LIZLLL(c1886280z4pLIZIZ, imageRequest);
            }
        }
    }
}
