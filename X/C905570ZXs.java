package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* renamed from: X.0ZXs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C905570ZXs {
    public JSONObject LIZ;
    public int LIZIZ;
    public int LIZJ;
    public int LIZLLL;
    public int LJ;
    public long LJFF;
    public int LJI;
    public String LJII = "";

    public final int LIZ() {
        if (this.LIZIZ == 0) {
            return 4;
        }
        if (this.LIZJ == 0) {
            return 5;
        }
        if (this.LIZLLL == 0) {
            return 6;
        }
        if (!StringsKt__StringsKt.contains$default((CharSequence) this.LJII, (CharSequence) "c2", false, 2, (Object) null)) {
            return 8;
        }
        if (this.LJ != 0) {
            return 9;
        }
        if (this.LJI != 0) {
            return 0;
        }
        return 7;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HardwareDecodeInfo(enableC2=");
        sb.append(this.LIZIZ);
        sb.append(", enableBlock=");
        sb.append(this.LIZJ);
        sb.append(", enableAsync=");
        sb.append(this.LIZLLL);
        sb.append(", mediaCodecError=");
        sb.append(this.LJ);
        sb.append(", mediaCodecErrorTimestamp=");
        sb.append(this.LJFF);
        sb.append(", enableHardwareBufferCallback=");
        sb.append(this.LJI);
        sb.append(", actualCodecName='");
        sb.append(this.LJII);
        sb.append(",reason:");
        sb.append(LIZ());
        sb.append(')');
        return StringBuilderCache.release(sb);
    }
}
