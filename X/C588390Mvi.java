package X;

import com.bytedance.android.ec.hybrid.list.holder.ECLynxCardHolder;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: X.0Mvi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C588390Mvi {
    public String LIZIZ;
    public Integer LIZJ;
    public String LIZLLL;
    public ECLynxCardHolder.LoadState LIZ = ECLynxCardHolder.LoadState.IDLE;
    public final Map<String, Long> LJ = new LinkedHashMap();

    public final C588390Mvi LIZ() {
        C588390Mvi c588390Mvi = new C588390Mvi();
        c588390Mvi.LIZ = this.LIZ;
        c588390Mvi.LIZIZ = this.LIZIZ;
        c588390Mvi.LIZJ = this.LIZJ;
        c588390Mvi.LIZLLL = this.LIZLLL;
        return c588390Mvi;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("state:");
        sb.append(this.LIZ.name());
        sb.append("\nschema:");
        sb.append(this.LIZIZ);
        sb.append("\nerrorCode:");
        sb.append(this.LIZJ);
        sb.append("\nerrorMsg:");
        sb.append(this.LIZLLL);
        sb.append('\n');
        return StringBuilderCache.release(sb);
    }
}
