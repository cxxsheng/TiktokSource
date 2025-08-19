package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.quick.helper.FeedUnregisteredABHelper;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.01dR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C419801dR {
    public static final List<Integer> LIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{5, 6, 10, 32, 38, 45});
    public static final Map<Integer, String[]> LIZIZ = new LinkedHashMap();
    public static final String[] LIZJ = {"common"};

    public static boolean LIZ(int i, String str) {
        Object objCreateFailure;
        String str2 = "button_" + i + "_reverse_scenes";
        System.currentTimeMillis();
        Map<Integer, String[]> map = LIZIZ;
        Integer numValueOf = Integer.valueOf(i);
        LinkedHashMap linkedHashMap = (LinkedHashMap) map;
        Object obj = linkedHashMap.get(numValueOf);
        Object obj2 = obj;
        if (obj == null) {
            try {
                FeedUnregisteredABHelper.LIZ.getClass();
                objCreateFailure = FeedUnregisteredABHelper.LIZ(str2);
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.ex.FeedBottomButtonReverseExp", "reverse", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            List list = null;
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = null;
            }
            String[] strArr = (String[]) objCreateFailure;
            System.currentTimeMillis();
            if (strArr != null) {
                list = ArraysKt___ArraysKt.toList(strArr);
            }
            Objects.toString(list);
            if (strArr == null) {
                return false;
            }
            linkedHashMap.put(numValueOf, strArr);
            obj2 = strArr;
        }
        Object[] objArr = (Object[]) obj2;
        if (Arrays.equals(objArr, LIZJ)) {
            return true;
        }
        return ArraysKt___ArraysKt.contains((String[]) objArr, str);
    }
}
