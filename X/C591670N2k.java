package X;

import com.bytedance.android.ec.hybrid.card.event.ECEvent;
import com.bytedance.android.ec.hybrid.card.event.ECEventCenter;
import com.coremedia.iso.boxes.UserBox;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0N2k, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C591670N2k {
    public static final C591670N2k LIZ = new C591670N2k();

    public static void LIZ(String sceneID, String str) {
        Intrinsics.checkNotNullParameter(sceneID, "sceneID");
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (str == null) {
            str = "";
        }
        ECEventCenter.enqueueEvent(new ECEvent(jCurrentTimeMillis, "ec.feedItemClicked", sceneID, MapsKt__MapsJVMKt.mapOf(TuplesKt.to(UserBox.TYPE, str)), false, false));
    }
}
