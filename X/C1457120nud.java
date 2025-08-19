package X;

import android.widget.TextView;
import com.bytedance.android.live.core.utils.CountDisplayUtil;
import com.ss.android.ugc.aweme.R;
import io.reactivex.functions.Consumer;
import java.util.List;

/* renamed from: X.0nud, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1457120nud<T> implements Consumer {
    public final /* synthetic */ C1457430nv8 a;

    public C1457120nud(C1457430nv8 c1457430nv8) {
        this.a = c1457430nv8;
    }

    @Override // io.reactivex.functions.Consumer
    public final void accept(Object obj) {
        List<? extends AbstractC1587520rIx<?>> list = (List) obj;
        ((TextView) this.a.LIZ(R.id._11e_res_0x7f0ab611)).setText(CountDisplayUtil.getDisplayCount(C1457430nv8.z));
        TextView textView = (TextView) this.a.LIZ(R.id._3ah_res_0x7f0abe6d);
        StringBuilder sb = new StringBuilder();
        sb.append(CountDisplayUtil.getDisplayCount(this.a.getDiggCount()));
        textView.setText(sb);
        if (list != null && !list.isEmpty()) {
            this.a.u.addAll(list);
            int size = this.a.u.size();
            C1457430nv8 c1457430nv8 = this.a;
            int i = size - c1457430nv8.d;
            if (i > 0) {
                c1457430nv8.u.subList(0, i).clear();
                C1457430nv8 c1457430nv82 = this.a;
                c1457430nv82.LJII(true, c1457430nv82.LJ(c1457430nv82.u), true);
                return;
            }
            c1457430nv8.LJII(false, c1457430nv8.LJ(list), true);
        }
    }
}
