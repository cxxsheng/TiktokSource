package X;

import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0diK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public class C1065090diK extends C1069070dok {
    public final C1067900dmr n;

    public C1065090diK() {
        this(null, 7);
    }

    @Override // X.C1069070dok
    public final C1069070dok LIZJ(C1069070dok item, int i) {
        Intrinsics.checkNotNullParameter(item, "item");
        return this;
    }

    @Override // X.C1069070dok
    public final boolean LIZLLL() {
        return false;
    }

    public /* synthetic */ C1065090diK(C1067900dmr c1067900dmr, int i) {
        int i2;
        C1065100diL c1065100diL;
        if ((i & 1) != 0) {
            i2 = R.layout.__res_0x7f0d338d;
        } else {
            i2 = 0;
        }
        if ((i & 2) != 0) {
            c1065100diL = new C1065100diL();
        } else {
            c1065100diL = null;
        }
        this(i2, c1065100diL, (i & 4) != 0 ? null : c1067900dmr);
    }

    @Override // X.C1069070dok
    public final C1069070dok LIZIZ(int i, AbstractC1069140dor channel) {
        Intrinsics.checkNotNullParameter(channel, "channel");
        if (this.h.get(-1) == null) {
            this.h.put(-1, new ArrayList<>());
        }
        this.h.get(-1).add(channel);
        return this;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1065090diK(int i, C1065100diL subPresenter, C1067900dmr c1067900dmr) {
        super(i, subPresenter, 4);
        Intrinsics.checkNotNullParameter(subPresenter, "subPresenter");
        this.n = c1067900dmr;
        List<QUIModule> list = this.k;
        subPresenter.getClass();
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        subPresenter.a = list;
    }
}
