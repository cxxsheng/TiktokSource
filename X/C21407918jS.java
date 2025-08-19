package X;

import android.content.Context;
import android.view.View;
import android.view.ViewStub;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.feed.model.LongClickInfo;
import com.ss.android.ugc.aweme.feed.model.PreloadResources;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18jS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21407918jS implements QModel {
    public final Context a;
    public final Fragment b;
    public final FragmentActivity c;
    public final ViewStub d;
    public final View e;
    public final PreloadResources f;
    public final LongClickInfo g;
    public final String h;
    public final String i;
    public final boolean j;
    public final C1572920qvP k;
    public final InterfaceC21406518jE l;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C21407918jS)) {
            return false;
        }
        C21407918jS c21407918jS = (C21407918jS) obj;
        return Intrinsics.areEqual(this.a, c21407918jS.a) && Intrinsics.areEqual(this.b, c21407918jS.b) && Intrinsics.areEqual(this.c, c21407918jS.c) && Intrinsics.areEqual(this.d, c21407918jS.d) && Intrinsics.areEqual(this.e, c21407918jS.e) && Intrinsics.areEqual(this.f, c21407918jS.f) && Intrinsics.areEqual(this.g, c21407918jS.g) && Intrinsics.areEqual(this.h, c21407918jS.h) && Intrinsics.areEqual(this.i, c21407918jS.i) && this.j == c21407918jS.j && Intrinsics.areEqual(this.k, c21407918jS.k) && Intrinsics.areEqual(this.l, c21407918jS.l);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        Fragment fragment = this.b;
        int iHashCode2 = (iHashCode + (fragment == null ? 0 : fragment.hashCode())) * 31;
        FragmentActivity fragmentActivity = this.c;
        int iHashCode3 = (iHashCode2 + (fragmentActivity == null ? 0 : fragmentActivity.hashCode())) * 31;
        ViewStub viewStub = this.d;
        int iHashCode4 = (iHashCode3 + (viewStub == null ? 0 : viewStub.hashCode())) * 31;
        View view = this.e;
        int iHashCode5 = (iHashCode4 + (view == null ? 0 : view.hashCode())) * 31;
        PreloadResources preloadResources = this.f;
        int iHashCode6 = (iHashCode5 + (preloadResources == null ? 0 : preloadResources.hashCode())) * 31;
        LongClickInfo longClickInfo = this.g;
        int iHashCode7 = (iHashCode6 + (longClickInfo == null ? 0 : longClickInfo.hashCode())) * 31;
        String str = this.h;
        int iHashCode8 = (iHashCode7 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.i;
        int iHashCode9 = (((iHashCode8 + (str2 == null ? 0 : str2.hashCode())) * 31) + (this.j ? 1231 : 1237)) * 31;
        C1572920qvP c1572920qvP = this.k;
        int iHashCode10 = (iHashCode9 + (c1572920qvP == null ? 0 : c1572920qvP.hashCode())) * 31;
        InterfaceC21406518jE interfaceC21406518jE = this.l;
        return iHashCode10 + (interfaceC21406518jE != null ? interfaceC21406518jE.hashCode() : 0);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.model.QModel
    public final int modelType() {
        return 0;
    }

    public final String toString() {
        return "AdSummerChargeClickModel(context=" + this.a + ", fragment=" + this.b + ", activity=" + this.c + ", containerStub=" + this.d + ", viewHolderRootView=" + this.e + ", preloadResources=" + this.f + ", longClickInfo=" + this.g + ", aid=" + this.h + ", resourcePath=" + this.i + ", hasTurnaroundEgg=" + this.j + ", adTraceLogModel=" + this.k + ", depend=" + this.l + ')';
    }

    public C21407918jS(Context context, Fragment fragment, ViewStub viewStub, View view, PreloadResources preloadResources, LongClickInfo longClickInfo, String str, String str2, boolean z, C1572920qvP c1572920qvP, C21394118hE c21394118hE) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = context;
        this.b = fragment;
        this.c = null;
        this.d = viewStub;
        this.e = view;
        this.f = preloadResources;
        this.g = longClickInfo;
        this.h = str;
        this.i = str2;
        this.j = z;
        this.k = c1572920qvP;
        this.l = c21394118hE;
    }
}
