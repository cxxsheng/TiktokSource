package X;

import Y.ASListenerS19S0100000_29;
import android.graphics.Rect;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lvZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1380820lvZ {
    public final RecyclerView LIZ;
    public final InterfaceC1380590lvC LIZIZ;
    public final List<Integer> LIZJ;
    public int LIZLLL;
    public final boolean LJ;
    public final Rect LJFF;

    public C1380820lvZ(RecyclerView mRecyclerView, InterfaceC1380590lvC interfaceC1380590lvC) {
        Intrinsics.checkNotNullParameter(mRecyclerView, "mRecyclerView");
        this.LIZ = mRecyclerView;
        this.LIZIZ = interfaceC1380590lvC;
        this.LIZJ = new ArrayList();
        this.LJ = true;
        this.LJFF = new Rect();
        mRecyclerView.addOnScrollListener(new ASListenerS19S0100000_29(this, 26));
    }
}
