package X;

import android.os.Build;
import com.ss.android.ugc.aweme.target.adapt.TargetSdkAdaptKt;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;

/* renamed from: X.0HHv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C442800HHv {
    public static final Map<Integer, String[]> LIZ;

    static {
        String[] strArr;
        Pair[] pairArr = new Pair[2];
        pairArr[0] = TuplesKt.to(1, new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"});
        if (Build.VERSION.SDK_INT >= 34) {
            strArr = new String[]{"android.permission.READ_MEDIA_VISUAL_USER_SELECTED", "android.permission.READ_MEDIA_AUDIO", "android.permission.READ_MEDIA_VIDEO", "android.permission.READ_MEDIA_IMAGES"};
        } else if (TargetSdkAdaptKt.needAdaptToTarget33()) {
            strArr = new String[]{"android.permission.READ_MEDIA_AUDIO", "android.permission.READ_MEDIA_VIDEO", "android.permission.READ_MEDIA_IMAGES"};
        } else {
            strArr = new String[]{"android.permission.READ_EXTERNAL_STORAGE"};
        }
        pairArr[1] = TuplesKt.to(3, strArr);
        LIZ = MapsKt__MapsKt.mapOf(pairArr);
    }
}
