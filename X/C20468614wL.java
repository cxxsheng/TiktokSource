package X;

import android.text.TextUtils;
import com.bytedance.applog.monitor.v3.EventStage;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.14wL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public class C20468614wL {
    public final C20468714wM LIZ;
    public EventStage LIZIZ;
    public boolean LIZJ;

    public final String LIZ() {
        String str;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("v3|");
        if (TextUtils.isEmpty(this.LIZ.LJ)) {
            str = "";
        } else {
            str = this.LIZ.LJ;
        }
        sb.append(str);
        sb.append("|");
        sb.append(this.LIZ.LJFF);
        sb.append("|");
        sb.append(this.LIZIZ.name());
        sb.append("|");
        sb.append(this.LIZ.LIZ);
        sb.append("|");
        sb.append(this.LIZ.LIZJ);
        sb.append("|");
        sb.append(this.LIZ.LIZLLL.name());
        return StringBuilderCache.release(sb);
    }

    public C20468614wL(EventStage eventStage, C20468714wM c20468714wM) {
        this.LIZIZ = eventStage;
        this.LIZ = c20468714wM;
    }
}
