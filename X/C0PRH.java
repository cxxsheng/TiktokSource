package X;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.liveinteract.api.fulllink.LinkMonitorData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0PRH, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0PRH extends C0PRN<C608802Ix> {
    public final String LIZIZ = "func2";
    public final String LIZJ = ProfileManager.VERSION;

    @Override // X.C0PRN
    public final long LIZJ(C608802Ix c608802Ix) {
        C608802Ix param = c608802Ix;
        Intrinsics.checkNotNullParameter(param, "param");
        return param.LIZ;
    }

    @Override // X.C0PRN
    public final void LIZLLL(Object obj, String path) throws JSONException {
        C608802Ix param = (C608802Ix) obj;
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(param, "param");
        HashMap<String, String> map = param.LIZIZ;
        if (map != null) {
            map.put(this.LIZIZ, this.LIZJ);
        }
        C0PRG c0prg = C0PRG.LIZIZ;
        long j = param.LIZ;
        HashMap<String, String> map2 = param.LIZIZ;
        c0prg.getClass();
        if (C0PRG.LJI) {
            JSONObject jSONObjectLJJII = C0PQC.LJJII(path, C0PQC.LJJ(j, new JSONObject()));
            if (map2 != null) {
                for (Map.Entry<String, String> entry : map2.entrySet()) {
                    jSONObjectLJJII.put(entry.getKey(), entry.getValue());
                }
            }
            C0PRG.LJJIIZI(LinkMonitorData.BusinessMusicStartSing, jSONObjectLJJII);
        }
    }

    public final void LJ(String path, C608802Ix param) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(param, "param");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("recordLinkPath:");
        sb.append(path);
        sb.append("---");
        sb.append(param.LIZ);
        ALogger.i("onSingPathReport", StringBuilderCache.release(sb));
        int iHashCode = path.hashCode();
        if (iHashCode == 96784904 ? path.equals("error") : iHashCode == 505589906 ? path.equals("sing_cut") : iHashCode == 1985308523 && path.equals("set_bgm")) {
            if (Intrinsics.areEqual(path, "sing_cut")) {
                if (this.LIZ.get(Long.valueOf(param.LIZ)) == null) {
                    return;
                }
            } else if (Intrinsics.areEqual(path, "song_arrive")) {
                this.LIZ.get(Long.valueOf(param.LIZ));
            }
            LIZ(param, path);
            return;
        }
        LIZIZ(LIZJ(param)).add(new C0PRR<>(path, param));
    }
}
