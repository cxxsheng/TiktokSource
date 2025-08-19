package X;

import android.content.Context;
import android.util.SparseArray;
import android.util.SparseIntArray;
import com.ss.videoarch.liveplayer.INetworkClient;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0x71, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1810760x71 {
    public final Context LIZ;
    public final int LIZIZ;
    public INetworkClient LIZJ;
    public final boolean LIZLLL;
    public final SparseIntArray LJ;
    public final SparseArray<String> LJFF;
    public final SparseArray<Float> LJI;

    public C1810760x71(Context applicationContext) {
        Intrinsics.checkNotNullParameter(applicationContext, "applicationContext");
        this.LIZ = applicationContext;
        this.LIZIZ = 300000;
        this.LIZLLL = true;
        this.LJ = new SparseIntArray();
        this.LJFF = new SparseArray<>();
        this.LJI = new SparseArray<>();
    }
}
