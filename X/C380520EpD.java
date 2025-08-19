package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.usercenter.internal.debug.EntityColumn;

/* renamed from: X.0EpD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C380520EpD extends AbstractC380560EpH {

    @EntityColumn(index = 10, name = "uid")
    public String LIZLLL = "";

    @EntityColumn(index = 9, name = "follow_status")
    public int LJ;

    @EntityColumn(name = "follow_type")
    public int LJFF;

    @EntityColumn(name = "forward_time")
    public long LJI;

    @EntityColumn(name = "reverse_time")
    public long LJII;

    @Override // X.InterfaceC380590EpK
    public final String LIZ() {
        String str = this.LIZLLL;
        if (str == null) {
            return "";
        }
        return str;
    }

    @Override // X.InterfaceC380590EpK
    public final String getPrimaryKey() {
        String str = this.LIZLLL;
        if (str == null) {
            return "";
        }
        return str;
    }

    @Override // X.AbstractC380560EpH
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(super.toString());
        sb.append(",status:");
        sb.append(this.LJ);
        return StringBuilderCache.release(sb);
    }
}
