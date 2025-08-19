package X;

import android.os.Build;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;

/* renamed from: X.02fH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C686002fH {
    public static final Map<Integer, ArrayList<String>> LIZ;

    static {
        Pair[] pairArr = new Pair[2];
        pairArr[0] = TuplesKt.to(1, CollectionsKt__CollectionsKt.arrayListOf("android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"));
        ArrayList arrayList = new ArrayList();
        if (Build.VERSION.SDK_INT >= 33) {
            arrayList.add("android.permission.READ_MEDIA_IMAGES");
            arrayList.add("android.permission.READ_MEDIA_AUDIO");
            arrayList.add("android.permission.READ_MEDIA_VIDEO");
        } else {
            arrayList.add("android.permission.READ_EXTERNAL_STORAGE");
        }
        pairArr[1] = TuplesKt.to(3, arrayList);
        LIZ = MapsKt__MapsKt.mapOf(pairArr);
    }
}
