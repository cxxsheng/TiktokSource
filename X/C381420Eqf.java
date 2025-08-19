package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.usercenter.internal.debug.EntityColumn;

/* renamed from: X.0Eqf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C381420Eqf extends AbstractC380560EpH {

    @EntityColumn(index = 10, name = "uid")
    public String LIZLLL = "";

    @EntityColumn(index = 7, name = "close_friend_type")
    public int LJ;

    @EntityColumn(name = "close_time")
    public long LJFF;

    @EntityColumn(name = "rev_close_time")
    public long LJI;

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
        sb.append(",cf_type:");
        sb.append(this.LJ);
        return StringBuilderCache.release(sb);
    }
}
