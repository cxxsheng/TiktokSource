package X;

import com.ss.ttvideoengine.utils.TTHelper;
import java.util.Map;

/* renamed from: X.0IKa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C468850IKa {
    public long LIZ;
    public long LIZIZ;
    public int LIZJ;
    public long LIZLLL;
    public C469010IKq LJ;

    public final synchronized C469010IKq LIZIZ() {
        if (this.LJ == null) {
            this.LJ = new C469010IKq();
        }
        return this.LJ;
    }

    public final void LIZ(Map<String, Object> map) {
        Object obj;
        int iIntValue;
        this.LIZ = TTHelper.LJIL("video_bitrate", map);
        this.LIZIZ = TTHelper.LJIL("audio_bitrate", map);
        this.LIZLLL = TTHelper.LJIL("video_bitrarte_origin", map);
        if (map == null) {
            obj = null;
        } else {
            obj = map.get("downgrade_type");
        }
        if (obj instanceof Integer) {
            iIntValue = ((Integer) obj).intValue();
        } else {
            iIntValue = 0;
        }
        this.LIZJ = iIntValue;
    }
}
