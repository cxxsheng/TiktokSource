package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0wK3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1780400wK3 {

    @SerializedName("crossover_action_type")
    public final int LIZ;

    @SerializedName("action_records")
    public final List<C1836430xmQ> LIZIZ;

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C1780400wK3) {
                C1780400wK3 c1780400wK3 = (C1780400wK3) obj;
                if (this.LIZ != c1780400wK3.LIZ || !Intrinsics.areEqual(this.LIZIZ, c1780400wK3.LIZIZ)) {
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        List<C1836430xmQ> list = this.LIZIZ;
        return i + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        try {
            StringBuilder sb = new StringBuilder();
            sb.append("{");
            int size = this.LIZIZ.size();
            for (int i = 0; i < size; i++) {
                sb.append("【 ");
                sb.append(this.LIZIZ.get(i).toString());
                sb.append(" 】,");
            }
            sb.append("}");
            return "crossover_action_type: " + this.LIZ + "  action_records: " + ((Object) sb);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc.api.dep.con.mo.ActionRecordsModel", "tstr", "java/lang/Throwable", ProfileManager.VERSION);
            return "exception caught: " + th.getLocalizedMessage();
        }
    }

    public C1780400wK3(int i, List<C1836430xmQ> list) {
        this.LIZ = i;
        this.LIZIZ = list;
    }
}
