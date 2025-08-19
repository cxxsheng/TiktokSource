package X;

import com.bytedance.kmp.network.Header;
import com.bytedance.kmp.network.NetError;
import com.bytedance.kmp.network.Protocol;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Fnd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2321741Fnd {
    public final C2321721Fnb LIZ;
    public final Protocol LIZIZ;
    public final String LIZJ;
    public final int LIZLLL;
    public final List<Header> LJ;
    public final C1GFP LJFF;
    public final NetError LJI;
    public final C2321731Fnc LJII;

    public C2321741Fnd(C2321751Fne response) {
        Intrinsics.checkNotNullParameter(response, "response");
        this.LIZJ = "";
        this.LJ = CollectionsKt__CollectionsKt.emptyList();
        this.LIZ = response.LIZ;
        this.LIZIZ = response.LIZIZ;
        this.LIZJ = response.LIZJ;
        this.LIZLLL = response.LIZLLL;
        this.LJ = response.LJ;
        this.LJFF = response.LJFF;
        this.LJI = response.LJI;
        this.LJII = response.LJII.LIZ();
    }
}
