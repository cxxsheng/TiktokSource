package X;

import android.content.Context;
import android.view.ViewStub;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18j5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21405618j5 implements QModel {
    public final String a;
    public final Context b;
    public final Fragment c;
    public final FragmentActivity d;
    public final ViewStub e;
    public final InterfaceC1278380jGL f;
    public final List<String> g;
    public final List<String> h;
    public final String i;
    public final String j;
    public final String k;
    public final boolean l;

    /* renamed from: m, reason: collision with root package name */
    public final C146D f4474m;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C21405618j5)) {
            return false;
        }
        C21405618j5 c21405618j5 = (C21405618j5) obj;
        return Intrinsics.areEqual(this.a, c21405618j5.a) && Intrinsics.areEqual(this.b, c21405618j5.b) && Intrinsics.areEqual(this.c, c21405618j5.c) && Intrinsics.areEqual(this.d, c21405618j5.d) && Intrinsics.areEqual(this.e, c21405618j5.e) && Intrinsics.areEqual(this.f, c21405618j5.f) && Intrinsics.areEqual(this.g, c21405618j5.g) && Intrinsics.areEqual(this.h, c21405618j5.h) && Intrinsics.areEqual(this.i, c21405618j5.i) && Intrinsics.areEqual(this.j, c21405618j5.j) && Intrinsics.areEqual(this.k, c21405618j5.k) && this.l == c21405618j5.l && Intrinsics.areEqual(this.f4474m, c21405618j5.f4474m);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.b.hashCode()) * 31;
        Fragment fragment = this.c;
        int iHashCode2 = (iHashCode + (fragment == null ? 0 : fragment.hashCode())) * 31;
        FragmentActivity fragmentActivity = this.d;
        int iHashCode3 = (iHashCode2 + (fragmentActivity == null ? 0 : fragmentActivity.hashCode())) * 31;
        ViewStub viewStub = this.e;
        int iHashCode4 = (((iHashCode3 + (viewStub == null ? 0 : viewStub.hashCode())) * 31) + this.f.hashCode()) * 31;
        List<String> list = this.g;
        int iHashCode5 = (iHashCode4 + (list == null ? 0 : list.hashCode())) * 31;
        List<String> list2 = this.h;
        int iHashCode6 = (iHashCode5 + (list2 == null ? 0 : list2.hashCode())) * 31;
        String str2 = this.i;
        int iHashCode7 = (iHashCode6 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.j;
        int iHashCode8 = (iHashCode7 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.k;
        return ((((iHashCode8 + (str4 != null ? str4.hashCode() : 0)) * 31) + (this.l ? 1231 : 1237)) * 31) + this.f4474m.hashCode();
    }

    @Override // com.ss.android.ugc.aweme.kiwi.model.QModel
    public final int modelType() {
        return 0;
    }

    public final String toString() {
        return "AdFeed3dVideoModel(awemeId=" + this.a + ", context=" + this.b + ", fragment=" + this.c + ", activity=" + this.d + ", containerStub=" + this.e + ", depend=" + this.f + ", urls=" + this.g + ", interactionDisableTime=" + this.h + ", enterForm=" + this.i + ", groupId=" + this.j + ", authorId=" + this.k + ", isFromTopView=" + this.l + ", dataProvider=" + this.f4474m + ')';
    }

    public C21405618j5(String str, Context context, Fragment fragment, FragmentActivity fragmentActivity, ViewStub viewStub, C1675080taB depend, List list, List list2, String str2, String str3, String str4, boolean z, C146D dataProvider) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(depend, "depend");
        Intrinsics.checkNotNullParameter(dataProvider, "dataProvider");
        this.a = str;
        this.b = context;
        this.c = fragment;
        this.d = fragmentActivity;
        this.e = viewStub;
        this.f = depend;
        this.g = list;
        this.h = list2;
        this.i = str2;
        this.j = str3;
        this.k = str4;
        this.l = z;
        this.f4474m = dataProvider;
    }
}
