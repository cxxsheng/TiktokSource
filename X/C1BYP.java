package X;

import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.homepage.edit.model.PinTopStyle;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BYP, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1BYP extends AbstractC2210941BYj {
    public final String LIZ;
    public final String LIZIZ;
    public final CharSequence LIZJ;
    public final CharSequence LIZLLL;
    public final UrlModel LJ;
    public final View LJFF;
    public final Integer LJI;
    public final PinTopStyle LJII;

    /* JADX WARN: Multi-variable type inference failed */
    public C1BYP() {
        this((String) null, (String) (0 == true ? 1 : 0), (CharSequence) (0 == true ? 1 : 0), (CharSequence) (0 == true ? 1 : 0), (View) (0 == true ? 1 : 0), (Integer) (0 == true ? 1 : 0), NitaOptAB.OPEN_ALL);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1BYP)) {
            return false;
        }
        C1BYP c1byp = (C1BYP) obj;
        return Intrinsics.areEqual(this.LIZ, c1byp.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1byp.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1byp.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1byp.LIZLLL) && Intrinsics.areEqual(this.LJ, c1byp.LJ) && Intrinsics.areEqual(this.LJFF, c1byp.LJFF) && Intrinsics.areEqual(this.LJI, c1byp.LJI);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        CharSequence charSequence = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (charSequence == null ? 0 : charSequence.hashCode())) * 31;
        CharSequence charSequence2 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (charSequence2 == null ? 0 : charSequence2.hashCode())) * 31;
        UrlModel urlModel = this.LJ;
        int iHashCode5 = (iHashCode4 + (urlModel == null ? 0 : urlModel.hashCode())) * 31;
        View view = this.LJFF;
        int iHashCode6 = (iHashCode5 + (view == null ? 0 : view.hashCode())) * 31;
        Integer num = this.LJI;
        return iHashCode6 + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BottomWindowStyleConfig(confirmText=");
        sb.append(this.LIZ);
        sb.append(", cancelText=");
        sb.append(this.LIZIZ);
        sb.append(", titleText=");
        sb.append((Object) this.LIZJ);
        sb.append(", subTitleText=");
        sb.append((Object) this.LIZLLL);
        sb.append(", pictureUrl=");
        sb.append(this.LJ);
        sb.append(", headerCustomView=");
        sb.append(this.LJFF);
        sb.append(", stayDurationSec=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // X.AbstractC2210941BYj
    public final PinTopStyle LIZ() {
        return this.LJII;
    }

    public C1BYP(String str, String str2, CharSequence charSequence, CharSequence charSequence2, UrlModel urlModel, View view, Integer num) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = charSequence;
        this.LIZLLL = charSequence2;
        this.LJ = urlModel;
        this.LJFF = view;
        this.LJI = num;
        this.LJII = PinTopStyle.BOTTOM_WINDOW;
    }

    public /* synthetic */ C1BYP(String str, String str2, CharSequence charSequence, CharSequence charSequence2, View view, Integer num, int i) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : charSequence, (i & 8) != 0 ? null : charSequence2, (UrlModel) null, (i & 32) != 0 ? null : view, (i & 64) != 0 ? null : num);
    }

    public static C1BYP LIZIZ(C1BYP c1byp, String str, String str2, CharSequence charSequence, CharSequence charSequence2, UrlModel urlModel, View view, Integer num, int i) {
        Integer num2 = num;
        View view2 = view;
        UrlModel urlModel2 = urlModel;
        CharSequence charSequence3 = charSequence2;
        CharSequence charSequence4 = charSequence;
        String str3 = str2;
        String str4 = str;
        if ((i & 1) != 0) {
            str4 = c1byp.LIZ;
        }
        if ((i & 2) != 0) {
            str3 = c1byp.LIZIZ;
        }
        if ((i & 4) != 0) {
            charSequence4 = c1byp.LIZJ;
        }
        if ((i & 8) != 0) {
            charSequence3 = c1byp.LIZLLL;
        }
        if ((i & 16) != 0) {
            urlModel2 = c1byp.LJ;
        }
        if ((i & 32) != 0) {
            view2 = c1byp.LJFF;
        }
        if ((i & 64) != 0) {
            num2 = c1byp.LJI;
        }
        c1byp.getClass();
        return new C1BYP(str4, str3, charSequence4, charSequence3, urlModel2, view2, num2);
    }
}
