package X;

import X.C136O;
import X.InterfaceC199984136l;
import android.content.Context;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.136p, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public abstract class AbstractC199988136p<C extends InterfaceC199984136l, T extends C136O> {
    public final Context LIZ;
    public final C LIZIZ;

    public abstract String LIZ();

    public AbstractC199988136p(Context context, C c) {
        this.LIZ = context.getApplicationContext();
        this.LIZIZ = c;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("****[");
        sb.append(LIZ());
        sb.append("]: ");
        sb.append(this);
        sb.append("--");
        sb.append(c);
        StringBuilderCache.release(sb);
    }
}
