package X;

import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XyR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C870360XyR {
    public static long LIZ;
    public static String LIZIZ = "";
    public static final ArrayList<String> LIZJ = new ArrayList<>();

    public static void LIZ(String videoId) {
        Intrinsics.checkNotNullParameter(videoId, "videoId");
        if (Intrinsics.areEqual(videoId, "")) {
            return;
        }
        ArrayList<String> arrayList = LIZJ;
        if (arrayList.contains(videoId)) {
            arrayList.remove(videoId);
            arrayList.add(videoId);
        } else {
            if (arrayList.size() >= 5) {
                arrayList.remove(0);
            }
            arrayList.add(videoId);
        }
    }
}
