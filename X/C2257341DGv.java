package X;

import android.text.TextUtils;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* renamed from: X.1DGv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2257341DGv {
    public long LIZ;
    public long LIZIZ;
    public long LIZJ;
    public long LIZLLL;
    public int LJ;
    public final LinkedHashSet<Long> LJFF = new LinkedHashSet<>();

    public final void LIZ(Long l) {
        long jLongValue;
        LinkedHashSet<Long> linkedHashSet = this.LJFF;
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = -1;
        }
        linkedHashSet.add(Long.valueOf(jLongValue));
    }

    public final List<C1603020rhx> LIZIZ(C1DI3 c1di3) {
        int iLIZJ;
        ArrayList arrayList = new ArrayList();
        arrayList.add(new C1603020rhx("client_recv_time", String.valueOf(this.LIZ)));
        arrayList.add(new C1603020rhx("client_start_pack_time", String.valueOf(this.LIZIZ)));
        arrayList.add(new C1603020rhx("client_finish_pack_time", String.valueOf(this.LIZJ)));
        arrayList.add(new C1603020rhx("client_send_ack_time", String.valueOf(this.LIZLLL)));
        arrayList.add(new C1603020rhx("im-trace-receive_count", String.valueOf(this.LJ)));
        arrayList.add(new C1603020rhx("im-trace-error_count", String.valueOf(this.LJFF.size())));
        LinkedHashSet<Long> linkedHashSet = this.LJFF;
        if (c1di3 != null) {
            iLIZJ = c1di3.LIZJ();
        } else {
            iLIZJ = 15;
        }
        arrayList.add(new C1603020rhx("im-trace-error_msg_ids", TextUtils.join(Constants.ACCEPT_TIME_SEPARATOR_SP, CollectionsKt___CollectionsKt.take(linkedHashSet, Math.max(0, iLIZJ)))));
        return arrayList;
    }
}
