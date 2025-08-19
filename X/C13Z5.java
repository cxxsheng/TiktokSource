package X;

import com.ss.android.ugc.playerkit.config.BusinessType;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;

/* renamed from: X.13Z5, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13Z5 {
    public long LIZJ;
    public String LJIILIIL;
    public String LJIILJJIL;
    public String LJIILL;
    public String LJIILLIIL;
    public float LJIIZILJ;
    public String LJJ;
    public String LJJIIJ;
    public String LJJIJ;
    public String LJJIJL;
    public String LJJJ;
    public String LJJJJI;
    public boolean LJJJJIZL;
    public String LJJJJJL;
    public JSONArray LJJJJL;
    public int LJJJJLI;
    public int LJJLIIIIJ;
    public int LJJLIIIJ;
    public boolean LJJLIIIJJIZ;
    public String LIZ = "";
    public String LIZIZ = "";
    public Float LIZLLL = Float.valueOf(1.0f);
    public int LJ = -1;
    public int LJFF = -1;
    public int LJI = -1;
    public int LJII = -1;
    public int LJIIIIZZ = -1;
    public int LJIIIZ = -1;
    public int LJIIJ = -1;
    public int LJIIJJI = -1;
    public int LJIIL = -1;
    public int LJIJ = -1;
    public int LJIJI = -1;
    public int LJIJJ = 2;
    public int LJIJJLI = -1;
    public long LJIL = -1;
    public int LJJI = -1;
    public String LJJIFFI = "";
    public int LJJII = -1;
    public int LJJIII = -1;
    public int LJJIIJZLJL = -1;
    public int LJJIIZ = -1;
    public int LJJIIZI = -1;
    public int LJJIJIIJI = -1;
    public int LJJIJIIJIL = -1;
    public int LJJIJIL = -1;
    public int LJJIJLIJ = -1;
    public final int LJJIL = -1;
    public final int LJJIZ = -1;
    public final int LJJJI = -1;
    public int LJJJIL = -1;
    public int LJJJJ = -1;
    public final HashMap<String, Object> LJJJJJ = new HashMap<>();
    public BusinessType LJJJJLL = BusinessType.DEFAULT;
    public double LJJJJZ = -1.0d;
    public double LJJJJZI = -1.0d;
    public double LJJJLIIL = -1.0d;
    public double LJJJLL = -1.0d;
    public double LJJJLZIJ = -1.0d;
    public double LJJJZ = -1.0d;
    public double LJJL = -1.0d;
    public double LJJLI = -1.0d;
    public double LJJLIIIJILLIZJL = -1.0d;
    public int LJJLIIIJJI = -1;

    public final String toString() {
        return "VideoFirstFrameInfo(groupId=" + this.LIZ + ", videoSize=" + this.LIZJ + ", duration=" + this.LJ + ", videoBitrate=" + this.LJFF + ",preloadBitrate=" + this.LJII + ",isSameBitrate=" + this.LJIIIIZZ + ", internetSpeed=" + this.LJIIIZ + ", videoQuality=" + this.LJIIJ + ", bitrateSet=" + this.LJIILIIL + ", bitrateValues=" + this.LJIILL + ", vduration=" + this.LJIIZILJ + ", playBitrate=" + this.LJIJ + ", isSurfaceview=" + this.LJIJI + ", preloaderType=" + this.LJIJJ + ", calcBitrate=" + this.LJIJJLI + ", timeCostForSelectSDK=" + this.LJIL + ", selectDiffStrForSDK=" + this.LJJ + ",  codecName=" + this.LJJI + ", codecNameStr='" + this.LJJIFFI + "', videoFps=" + this.LJJII + ", cpuRate=" + this.LJJIII + ", access2=" + this.LJJIIJ + ", memUsage=0.0, preCacheSize=" + this.LJJIIJZLJL + ", preloadSpeedKBps=" + this.LJJIIZ + ", innerType=" + this.LJJIIZI + ", ptPredictL=" + this.LJJIJ + ", codecId=" + this.LJJIJIIJI + ", isBatterySaver=" + this.LJJIJIIJIL + ", isBytevc1=" + this.LJJIJIL + ", playSess=" + this.LJJIJL + ", isSuperResolution=" + this.LJJIJLIJ + ", isSuccess=" + this.LJJIL + ", status=" + this.LJJIZ + ", format=" + this.LJJJ + ", hadPrepare=" + this.LJJJI + ", isAsyncStartPlay=" + this.LJJJJIZL + ", customMap=" + this.LJJJJJ + ",dimensionBitrateCurve=" + this.LJJJJJL + ", usedBitrateCurve=" + this.LJJJJI + ", qprf=" + this.LIZLLL + ", dimensionBitrateFilterResult=" + this.LJJJJL + "), isSelectAudioBitrateSame=" + this.LJJLIIIJJI;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZIZ(HashMap map) {
        if (map != null) {
            for (Object obj : map.keySet()) {
                Object obj2 = map.get(obj);
                if (obj2 != null) {
                    this.LJJJJJ.put(obj, obj2);
                }
            }
        }
    }

    public final void LIZ(Object obj, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (obj != null) {
            this.LJJJJJ.put(key, obj);
        }
    }
}
