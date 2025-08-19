package X;

import Y.ARunnableS45S1200000_46;
import android.widget.TabHost;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.1ImM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes50.dex */
public final class C2397391ImM extends AbstractC2206101BFt {
    public final TabHost LJFF;
    public C2397411ImO LJI;

    @Override // X.AbstractC2206101BFt
    public final void LJ() {
        C1016803rX c1016803rX;
        C2397411ImO c2397411ImO = this.LJI;
        if (c2397411ImO != null) {
            TabHost tabHost = this.LJFF;
            Intrinsics.checkNotNullParameter(tabHost, "<this>");
            Object tag = tabHost.getTag(R.id.ybq);
            if ((tag instanceof C1016803rX) && (c1016803rX = (C1016803rX) tag) != null) {
                ((ArrayList) c1016803rX.a).remove(c2397411ImO);
            }
            this.LJI = null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2397391ImM(TabHost tabHost) {
        super(tabHost);
        Intrinsics.checkNotNullParameter(tabHost, "tabHost");
        this.LJFF = tabHost;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [X.1ImO, java.lang.Object] */
    @Override // X.AbstractC2206101BFt
    public final void LIZJ(final ARunnableS45S1200000_46 callback) {
        C1016803rX c1016803rX;
        Intrinsics.checkNotNullParameter(callback, "callback");
        ?? r4 = new TabHost.OnTabChangeListener() { // from class: X.1ImO
            @Override // android.widget.TabHost.OnTabChangeListener
            public final void onTabChanged(String str) {
                C2397391ImM this$0 = this.a;
                Runnable callback2 = callback;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                Intrinsics.checkNotNullParameter(callback2, "$callback");
                TimonTransmit.android_view_View_post(this$0.LJFF, callback2);
            }
        };
        TabHost tabHost = this.LJFF;
        Intrinsics.checkNotNullParameter(tabHost, "<this>");
        Object tag = tabHost.getTag(R.id.ybq);
        if (!(tag instanceof C1016803rX) || (c1016803rX = (C1016803rX) tag) == null) {
            c1016803rX = new C1016803rX();
            tabHost.setOnTabChangedListener(c1016803rX);
            tabHost.setTag(R.id.ybq, c1016803rX);
        }
        if (!((ArrayList) c1016803rX.a).contains(r4)) {
            ((ArrayList) c1016803rX.a).add(r4);
        }
        this.LJI = r4;
    }
}
