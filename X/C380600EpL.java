package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.usercenter.internal.db.dao.IBaseDao;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0EpL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C380600EpL<T> implements InterfaceC380670EpS {
    public final T LIZ;
    public final InterfaceC380630EpO LIZIZ;

    @Override // X.InterfaceC380670EpS
    public final boolean LIZ() {
        return LIZJ();
    }

    static {
        new C380600EpL(null, new InterfaceC380630EpO() { // from class: X.0EpM
            @Override // X.InterfaceC380630EpO
            public final boolean LIZ() {
                return true;
            }
        });
    }

    public final T LIZIZ() {
        if (LIZJ()) {
            return this.LIZ;
        }
        return null;
    }

    public final boolean LIZJ() {
        long j = C378720EmJ.LIZIZ;
        if (!C378720EmJ.LIZIZ()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("dbDao invalid, launch time ");
            sb.append(j);
            sb.append(", disable");
            C379350EnK.LIZ(StringBuilderCache.release(sb));
            return false;
        }
        if (this.LIZ == null || !this.LIZIZ.LIZ()) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C380600EpL(IBaseDao iBaseDao, InterfaceC380630EpO accessible) {
        Intrinsics.checkNotNullParameter(accessible, "accessible");
        this.LIZ = iBaseDao;
        this.LIZIZ = accessible;
    }
}
