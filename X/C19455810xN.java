package X;

import android.view.View;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.following.ui.moreOption.option.ItemType;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10xN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public class C19455810xN extends AbstractViewOnClickListenerC19455010xF {
    public final int b;
    public final int c;
    public final int d;
    public final String e;

    @Override // X.AbstractViewOnClickListenerC19455010xF
    public int LIZIZ() {
        return this.c;
    }

    @Override // X.AbstractViewOnClickListenerC19455010xF
    public int LIZJ() {
        return this.d;
    }

    @Override // X.AbstractViewOnClickListenerC19455010xF
    public int LIZLLL() {
        return this.b;
    }

    @Override // X.AbstractViewOnClickListenerC19455010xF
    public final String getTag() {
        return this.e;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C19455810xN(C19455710xM param) {
        super(param);
        Intrinsics.checkNotNullParameter(param, "param");
        this.b = R.string.__res_0x7f116f13;
        this.c = R.drawable.__res_0x7f085023;
        this.d = R.color.TextPrimary;
        this.e = ItemType.TOP.getItem();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        boolean zLIZJ = C19315810an.LIZJ(this.a.LIZLLL);
        String uid = this.a.LIZLLL.getUid();
        String str = "";
        if (uid == null) {
            uid = "";
        }
        C2050407tr c2050407tr = new C2050407tr(uid, zLIZJ, this.a.LJFF);
        String uid2 = this.a.LIZLLL.getUid();
        if (uid2 == null) {
            uid2 = "";
        }
        String secUid = this.a.LIZLLL.getSecUid();
        if (secUid != null) {
            str = secUid;
        }
        C19455710xM c19455710xM = this.a;
        C194766111t.LIZIZ(uid2, str, 1, c19455710xM.LIZ, c19455710xM.LIZJ, c2050407tr, 0, null, 448);
        this.a.LJ.invoke();
    }
}
