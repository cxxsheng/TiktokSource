package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.usercenter.internal.debug.EntityColumn;

/* renamed from: X.0EpH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public abstract class AbstractC380560EpH implements InterfaceC380590EpK {

    @EntityColumn(index = -1, name = "modify_time")
    public long LIZ;
    public long LIZIZ;

    @EntityColumn(index = -2, name = "deleted")
    public boolean LIZJ;

    public boolean LIZIZ() {
        return false;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("uid:");
        sb.append(getPrimaryKey());
        return StringBuilderCache.release(sb);
    }
}
