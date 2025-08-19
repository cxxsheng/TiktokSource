package X;

import android.content.Context;
import android.view.View;
import android.view.ViewStub;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.feed.model.SummerChargeCardInfo;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18jR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21407818jR implements QModel {
    public final Context a;
    public final Fragment b;
    public final FragmentActivity c = null;
    public final ViewStub d;
    public final View e;
    public final SummerChargeCardInfo f;
    public final List<String> g;
    public final boolean h;
    public final boolean i;
    public final boolean j;
    public final C1572920qvP k;
    public final InterfaceC21406518jE l;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C21407818jR)) {
            return false;
        }
        C21407818jR c21407818jR = (C21407818jR) obj;
        return Intrinsics.areEqual(this.a, c21407818jR.a) && Intrinsics.areEqual(this.b, c21407818jR.b) && Intrinsics.areEqual(this.c, c21407818jR.c) && Intrinsics.areEqual(this.d, c21407818jR.d) && Intrinsics.areEqual(this.e, c21407818jR.e) && Intrinsics.areEqual(this.f, c21407818jR.f) && Intrinsics.areEqual(this.g, c21407818jR.g) && this.h == c21407818jR.h && this.i == c21407818jR.i && this.j == c21407818jR.j && Intrinsics.areEqual(this.k, c21407818jR.k) && Intrinsics.areEqual(this.l, c21407818jR.l);
    }

    public final int hashCode() {
        Context context = this.a;
        int iHashCode = (context == null ? 0 : context.hashCode()) * 31;
        Fragment fragment = this.b;
        int iHashCode2 = (iHashCode + (fragment == null ? 0 : fragment.hashCode())) * 31;
        FragmentActivity fragmentActivity = this.c;
        int iHashCode3 = (iHashCode2 + (fragmentActivity == null ? 0 : fragmentActivity.hashCode())) * 31;
        ViewStub viewStub = this.d;
        int iHashCode4 = (iHashCode3 + (viewStub == null ? 0 : viewStub.hashCode())) * 31;
        View view = this.e;
        int iHashCode5 = (iHashCode4 + (view == null ? 0 : view.hashCode())) * 31;
        SummerChargeCardInfo summerChargeCardInfo = this.f;
        int iHashCode6 = (iHashCode5 + (summerChargeCardInfo == null ? 0 : summerChargeCardInfo.hashCode())) * 31;
        List<String> list = this.g;
        int iHashCode7 = (((((((iHashCode6 + (list == null ? 0 : list.hashCode())) * 31) + (this.h ? 1231 : 1237)) * 31) + (this.i ? 1231 : 1237)) * 31) + (this.j ? 1231 : 1237)) * 31;
        C1572920qvP c1572920qvP = this.k;
        int iHashCode8 = (iHashCode7 + (c1572920qvP == null ? 0 : c1572920qvP.hashCode())) * 31;
        InterfaceC21406518jE interfaceC21406518jE = this.l;
        return iHashCode8 + (interfaceC21406518jE != null ? interfaceC21406518jE.hashCode() : 0);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.model.QModel
    public final int modelType() {
        return 0;
    }

    public final String toString() {
        return "AdSummerChargeCardModel(context=" + this.a + ", fragment=" + this.b + ", activity=" + this.c + ", containerStub=" + this.d + ", avatarView=" + this.e + ", chargeCardInfo=" + this.f + ", urls=" + this.g + ", isSplash=" + this.h + ", hasShownSplash=" + this.i + ", hasTurnaroundEgg=" + this.j + ", adTraceLogModel=" + this.k + ", depend=" + this.l + ')';
    }

    public C21407818jR(Context context, Fragment fragment, ViewStub viewStub, View view, SummerChargeCardInfo summerChargeCardInfo, List list, boolean z, boolean z2, boolean z3, C1572920qvP c1572920qvP, C21394118hE c21394118hE) {
        this.a = context;
        this.b = fragment;
        this.d = viewStub;
        this.e = view;
        this.f = summerChargeCardInfo;
        this.g = list;
        this.h = z;
        this.i = z2;
        this.j = z3;
        this.k = c1572920qvP;
        this.l = c21394118hE;
    }
}
