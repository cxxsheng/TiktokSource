package X;

import Y.ARunnableS45S1200000_46;
import android.widget.TabHost;
import com.bytedance.ies.uikit.tabhost.FragmentTabHost;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.1ImN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes50.dex */
public final class C2397401ImN extends AbstractC2206101BFt {
    public final FragmentTabHost LJFF;
    public C2397421ImP LJI;

    @Override // X.AbstractC2206101BFt
    public final void LJ() {
        C1016803rX c1016803rX;
        C2397421ImP c2397421ImP = this.LJI;
        if (c2397421ImP != null) {
            Object tag = this.LJFF.getTag(R.id.ybq);
            if ((tag instanceof C1016803rX) && (c1016803rX = (C1016803rX) tag) != null) {
                ((ArrayList) c1016803rX.a).remove(c2397421ImP);
            }
            this.LJI = null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2397401ImN(FragmentTabHost tabHost) {
        super(tabHost);
        Intrinsics.checkNotNullParameter(tabHost, "tabHost");
        this.LJFF = tabHost;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [X.1ImP, java.lang.Object] */
    @Override // X.AbstractC2206101BFt
    public final void LIZJ(final ARunnableS45S1200000_46 callback) {
        C1016803rX c1016803rX;
        Intrinsics.checkNotNullParameter(callback, "callback");
        ?? r3 = new TabHost.OnTabChangeListener() { // from class: X.1ImP
            @Override // android.widget.TabHost.OnTabChangeListener
            public final void onTabChanged(String str) {
                TimonTransmit.android_view_View_post(this.a.LJFF, callback);
            }
        };
        Object tag = this.LJFF.getTag(R.id.ybq);
        if (!(tag instanceof C1016803rX) || (c1016803rX = (C1016803rX) tag) == null) {
            c1016803rX = new C1016803rX();
            this.LJFF.setOnTabChangedListener(c1016803rX);
            this.LJFF.setTag(R.id.ybq, c1016803rX);
        }
        if (!((ArrayList) c1016803rX.a).contains(r3)) {
            ((ArrayList) c1016803rX.a).add(r3);
        }
        this.LJI = r3;
    }
}
