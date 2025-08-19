package X;

import android.os.SystemClock;
import com.bytedance.android.shopping.anchorv4.tracker.AnchorV4TrackerImpl;
import com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM;
import com.bytedance.common.profilesdk.ProfileManager;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Cpn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C329920Cpn {
    public final /* synthetic */ C329880Cpj LIZ;

    public C329920Cpn(C329880Cpj c329880Cpj) {
        this.LIZ = c329880Cpj;
    }

    public final void LIZ(String stopType, boolean z) {
        String str;
        Intrinsics.checkNotNullParameter(stopType, "stopType");
        if (this.LIZ.LIZ.LIZ() || this.LIZ.LJ < 0) {
            return;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        C329880Cpj c329880Cpj = this.LIZ;
        long j = jElapsedRealtime - c329880Cpj.LJ;
        c329880Cpj.LJ = -1L;
        Pair[] pairArr = new Pair[4];
        if (z) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        pairArr[0] = TuplesKt.to("is_play_over", str);
        pairArr[1] = TuplesKt.to("duration", Long.valueOf(j));
        pairArr[2] = TuplesKt.to("stop_type", stopType);
        pairArr[3] = TuplesKt.to("video_source_type", Integer.valueOf(C337620D5h.LJI(this.LIZ.LIZ.LIZLLL.LJ.LJI())));
        LIZIZ("pd_video_play_time", MapsKt__MapsKt.mutableMapOf(pairArr));
    }

    public final void LIZIZ(String str, Map<String, ? extends Object> map) {
        C326810Ckm c326810Ckm = C326810Ckm.LIZ;
        AnchorV4VM anchorV4VM = this.LIZ.LIZ.LIZ;
        c326810Ckm.getClass();
        AnchorV4TrackerImpl anchorV4TrackerImplLIZIZ = C326810Ckm.LIZIZ(anchorV4VM);
        if (anchorV4TrackerImplLIZIZ != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            C329880Cpj c329880Cpj = this.LIZ;
            Map<String, Object> map2 = c329880Cpj.LIZ.LJI;
            if (map2 != null) {
                linkedHashMap.putAll(map2);
            }
            if (map != null) {
                linkedHashMap.putAll(map);
            }
            String strLJII = c329880Cpj.LIZ.LIZLLL.LJ.LJII();
            if (strLJII == null) {
                strLJII = "";
            }
            linkedHashMap.put("video_id", strLJII);
            anchorV4TrackerImplLIZIZ.LIZLLL = linkedHashMap;
            anchorV4TrackerImplLIZIZ.LIZ(str, true, "", false, null);
        }
    }
}
