package X;

import android.content.Context;
import android.view.ViewGroup;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.live.alphaplayer.model.DataSource;
import java.util.List;

/* renamed from: X.18h9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21393618h9 implements InterfaceC21392318gw {
    public final Context LIZ;
    public final LifecycleOwner LIZIZ;
    public final ViewGroup LIZJ;
    public final List<String> LIZLLL;
    public final boolean LJ;
    public final boolean LJFF;
    public C21406618jF LJI;

    @Override // X.InterfaceC21392318gw
    public final C21406618jF obtain() {
        if (this.LJI == null) {
            LIZ();
        }
        return this.LJI;
    }

    public final void LIZ() {
        if (this.LIZJ == null) {
            return;
        }
        if (this.LJ) {
            this.LJI = C21408618jZ.LIZ(this.LIZ, this.LIZIZ, true, true);
            return;
        }
        DataSource dataSourceLIZIZ = C21410718ju.LIZIZ(this.LIZLLL, this.LJFF);
        if (dataSourceLIZIZ == null) {
            return;
        }
        C21406618jF c21406618jFLIZ = C21408618jZ.LIZ(this.LIZ, this.LIZIZ, false, false);
        if (c21406618jFLIZ != null) {
            c21406618jFLIZ.LIZ(this.LIZJ);
            c21406618jFLIZ.LJI(dataSourceLIZIZ);
        } else {
            c21406618jFLIZ = null;
        }
        this.LJI = c21406618jFLIZ;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C21393618h9(Context context, LifecycleOwner lifecycleOwner, ViewGroup viewGroup, List list, int i) {
        boolean z;
        boolean z2;
        if ((i & 32) != 0) {
            z = true;
        } else {
            z = false;
        }
        if ((i & 64) != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        this(context, lifecycleOwner, viewGroup, list, false, z, z2);
    }

    public C21393618h9(Context context, LifecycleOwner lifecycleOwner, ViewGroup viewGroup, List<String> list, boolean z, boolean z2, boolean z3) {
        this.LIZ = context;
        this.LIZIZ = lifecycleOwner;
        this.LIZJ = viewGroup;
        this.LIZLLL = list;
        this.LJ = z;
        this.LJFF = z3;
        if (z2) {
            LIZ();
        }
    }
}
