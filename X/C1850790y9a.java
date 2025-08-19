package X;

import androidx.recyclerview.widget.DiffUtil;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.BaseInfo;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0y9a, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1850790y9a {
    public final String LIZ;
    public final List<BaseInfo> LIZIZ;
    public final DiffUtil.DiffResult LIZJ;
    public final Integer LIZLLL;
    public final boolean LJ;

    /* JADX WARN: Multi-variable type inference failed */
    public C1850790y9a() {
        this(null, 0 == true ? 1 : 0, false, 31);
    }

    public /* synthetic */ C1850790y9a(String str, List list, boolean z, int i) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? null : list, null, null, (i & 16) != 0 ? false : z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1850790y9a(String from, List<? extends BaseInfo> list, DiffUtil.DiffResult diffResult, Integer num, boolean z) {
        Intrinsics.checkNotNullParameter(from, "from");
        this.LIZ = from;
        this.LIZIZ = list;
        this.LIZJ = diffResult;
        this.LIZLLL = num;
        this.LJ = z;
    }
}
