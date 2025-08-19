package X;

import com.ss.android.ugc.aweme.im.business.shareprofiledialog.IMShareProfileDataState;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0y3f, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1847120y3f {
    public final IMShareProfileDataState LIZ;
    public final List<C1844660xzh> LIZIZ;

    public C1847120y3f() {
        this(0);
    }

    public final Object[] LIZIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1847120y3f) {
            return CheckNpe.checkEqual(((C1847120y3f) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("IMShareProfileLiveData:%s,%s", LIZIZ());
    }

    public /* synthetic */ C1847120y3f(int i) {
        this(IMShareProfileDataState.NONE, new ArrayList());
    }

    public C1847120y3f(IMShareProfileDataState state, List<C1844660xzh> datas) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(datas, "datas");
        this.LIZ = state;
        this.LIZIZ = datas;
    }

    public static C1847120y3f LIZ(C1847120y3f c1847120y3f, IMShareProfileDataState state) {
        List<C1844660xzh> datas = c1847120y3f.LIZIZ;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(datas, "datas");
        return new C1847120y3f(state, datas);
    }
}
