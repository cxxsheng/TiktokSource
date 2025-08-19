package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UVW, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0UVW {

    @SerializedName("temp_info")
    public final List<C0UVX> LIZ;

    @SerializedName("notice_send_time")
    public final Long LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0UVW)) {
            return false;
        }
        C0UVW c0uvw = (C0UVW) obj;
        return Intrinsics.areEqual(this.LIZ, c0uvw.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0uvw.LIZIZ);
    }

    public final int hashCode() {
        List<C0UVX> list = this.LIZ;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        Long l = this.LIZIZ;
        return iHashCode + (l != null ? l.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MsgReachSideBarResponseEntity(templateNoticeList=");
        sb.append(this.LIZ);
        sb.append(", noticeSendTime=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Long LIZ() {
        return this.LIZIZ;
    }

    public final List<C0UVX> LIZIZ() {
        return this.LIZ;
    }

    public C0UVW() {
        this(null, null);
    }

    public final boolean LIZJ(C0UVW c0uvw) {
        Integer numValueOf;
        Integer numValueOf2;
        C0UVX c0uvx;
        Object next;
        if (c0uvw == null) {
            return false;
        }
        List<C0UVX> list = this.LIZ;
        if (list != null) {
            numValueOf = Integer.valueOf(list.size());
        } else {
            numValueOf = null;
        }
        List<C0UVX> list2 = c0uvw.LIZ;
        if (list2 != null) {
            numValueOf2 = Integer.valueOf(list2.size());
        } else {
            numValueOf2 = null;
        }
        if (!Intrinsics.areEqual(numValueOf, numValueOf2)) {
            return false;
        }
        List<C0UVX> list3 = this.LIZ;
        if (list3 != null) {
            for (C0UVX c0uvx2 : list3) {
                List<C0UVX> list4 = c0uvw.LIZ;
                if (list4 != null) {
                    Iterator<T> it = list4.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            if (Intrinsics.areEqual(((C0UVX) next).LIZJ(), c0uvx2.LIZJ())) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    c0uvx = (C0UVX) next;
                } else {
                    c0uvx = null;
                }
                if (!c0uvx2.LJFF(c0uvx)) {
                    return false;
                }
            }
            return true;
        }
        return true;
    }

    public C0UVW(List<C0UVX> list, Long l) {
        this.LIZ = list;
        this.LIZIZ = l;
    }
}
