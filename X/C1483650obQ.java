package X;

import android.os.Build;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;

/* renamed from: X.0obQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1483650obQ {
    public static final Map<String, List<String>> LIZ;
    public static final String LIZIZ;
    public static final String LIZJ;
    public static final String LIZLLL;

    static {
        String[] strArr;
        Pair[] pairArr = new Pair[8];
        pairArr[0] = TuplesKt.to("camera", CollectionsKt__CollectionsJVMKt.listOf("android.permission.CAMERA"));
        pairArr[1] = TuplesKt.to("microphone", CollectionsKt__CollectionsJVMKt.listOf("android.permission.RECORD_AUDIO"));
        if (Build.VERSION.SDK_INT >= 33 && C442650HHg.LIZ().getApplicationInfo().targetSdkVersion >= 33) {
            strArr = new String[]{"android.permission.READ_MEDIA_IMAGES", "android.permission.READ_MEDIA_AUDIO", "android.permission.READ_MEDIA_VIDEO"};
        } else {
            strArr = new String[]{"android.permission.READ_EXTERNAL_STORAGE"};
        }
        pairArr[2] = TuplesKt.to("photoAlbum", ArraysKt___ArraysJvmKt.asList(strArr));
        pairArr[3] = TuplesKt.to("vibrate", CollectionsKt__CollectionsJVMKt.listOf("android.permission.VIBRATE"));
        pairArr[4] = TuplesKt.to("location", CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_COARSE_LOCATION"}));
        pairArr[5] = TuplesKt.to("write_calendar", CollectionsKt__CollectionsJVMKt.listOf("android.permission.WRITE_CALENDAR"));
        pairArr[6] = TuplesKt.to("read_calendar", CollectionsKt__CollectionsJVMKt.listOf("android.permission.READ_CALENDAR"));
        pairArr[7] = TuplesKt.to("calendar", CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"android.permission.WRITE_CALENDAR", "android.permission.READ_CALENDAR"}));
        LIZ = MapsKt__MapsKt.mapOf(pairArr);
        LIZIZ = "permitted";
        LIZJ = "undetermined";
        LIZLLL = "denied";
    }
}
