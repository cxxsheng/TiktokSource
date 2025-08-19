package X;

import android.os.SystemClock;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.im.core.model.Message;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uaA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1713510uaA {
    public final Map<String, C1713520uaB> LIZ = new LinkedHashMap();

    public final void LIZ(RecyclerView.ViewHolder holder) {
        C1710570uVQ c1710570uVQ;
        Message message;
        Intrinsics.checkNotNullParameter(holder, "holder");
        if ((holder instanceof C1710570uVQ) && (c1710570uVQ = (C1710570uVQ) holder) != null && (message = c1710570uVQ.u) != null) {
            Map<String, C1713520uaB> map = this.LIZ;
            String uuid = message.getUuid();
            LinkedHashMap linkedHashMap = (LinkedHashMap) map;
            Object c1713520uaB = linkedHashMap.get(uuid);
            if (c1713520uaB == null) {
                c1713520uaB = new C1713520uaB();
                linkedHashMap.put(uuid, c1713520uaB);
            }
            C1713520uaB c1713520uaB2 = (C1713520uaB) c1713520uaB;
            c1713520uaB2.LIZ = message;
            c1713520uaB2.LIZIZ = SystemClock.elapsedRealtime();
            c1713520uaB2.LIZLLL = false;
        }
    }
}
