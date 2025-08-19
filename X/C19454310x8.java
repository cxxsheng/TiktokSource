package X;

import com.ss.android.ugc.aweme.metrics.StayTimeEvent;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10x8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19454310x8 {
    public String LIZ;
    public long LIZIZ;
    public Map<String, String> LIZJ;

    public final void LIZ() {
        if (this.LIZ != null && this.LIZIZ > 0) {
            StayTimeEvent stayTimeEvent = new StayTimeEvent();
            stayTimeEvent.LIZJ = this.LIZ;
            stayTimeEvent.LJJJJZ = String.valueOf(System.currentTimeMillis() - this.LIZIZ);
            stayTimeEvent.LJJLIIIJLJLI = this.LIZJ;
            stayTimeEvent.post();
        }
    }

    public final void LIZIZ(String str, Map<String, String> map) {
        if (Intrinsics.areEqual(str, this.LIZ)) {
            return;
        }
        String str2 = this.LIZ;
        if (str2 != null && str2.length() > 0) {
            LIZ();
        }
        this.LIZ = str;
        this.LIZIZ = System.currentTimeMillis();
        this.LIZJ = map;
    }
}
