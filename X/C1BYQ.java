package X;

import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.homepage.edit.model.PinTopStyle;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BYQ, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1BYQ extends AbstractC2210941BYj {
    public final String LIZ;
    public final String LIZIZ;
    public final CharSequence LIZJ;
    public final UrlModel LIZLLL;
    public final View LJ;
    public final Integer LJFF;
    public final PinTopStyle LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1BYQ)) {
            return false;
        }
        C1BYQ c1byq = (C1BYQ) obj;
        return Intrinsics.areEqual(this.LIZ, c1byq.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1byq.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1byq.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1byq.LIZLLL) && Intrinsics.areEqual(this.LJ, c1byq.LJ) && Intrinsics.areEqual(this.LJFF, c1byq.LJFF);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        CharSequence charSequence = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (charSequence == null ? 0 : charSequence.hashCode())) * 31;
        UrlModel urlModel = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (urlModel == null ? 0 : urlModel.hashCode())) * 31;
        View view = this.LJ;
        int iHashCode5 = (iHashCode4 + (view == null ? 0 : view.hashCode())) * 31;
        Integer num = this.LJFF;
        return iHashCode5 + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MidWindowStyleConfig(confirmText=");
        sb.append(this.LIZ);
        sb.append(", cancelText=");
        sb.append(this.LIZIZ);
        sb.append(", titleText=");
        sb.append((Object) this.LIZJ);
        sb.append(", pictureUrl=");
        sb.append(this.LIZLLL);
        sb.append(", headerCustomView=");
        sb.append(this.LJ);
        sb.append(", stayDurationSec=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // X.AbstractC2210941BYj
    public final PinTopStyle LIZ() {
        return this.LJI;
    }

    public C1BYQ() {
        this(null, null, null, null, null, null);
    }

    public C1BYQ(String str, String str2, CharSequence charSequence, UrlModel urlModel, View view, Integer num) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = charSequence;
        this.LIZLLL = urlModel;
        this.LJ = view;
        this.LJFF = num;
        this.LJI = PinTopStyle.MID_WINDOW;
    }

    public static C1BYQ LIZIZ(C1BYQ c1byq, String str, String str2, CharSequence charSequence, UrlModel urlModel, View view, Integer num, int i) {
        Integer num2 = num;
        View view2 = view;
        UrlModel urlModel2 = urlModel;
        CharSequence charSequence2 = charSequence;
        String str3 = str2;
        String str4 = str;
        if ((i & 1) != 0) {
            str4 = c1byq.LIZ;
        }
        if ((i & 2) != 0) {
            str3 = c1byq.LIZIZ;
        }
        if ((i & 4) != 0) {
            charSequence2 = c1byq.LIZJ;
        }
        if ((i & 8) != 0) {
            urlModel2 = c1byq.LIZLLL;
        }
        if ((i & 16) != 0) {
            view2 = c1byq.LJ;
        }
        if ((i & 32) != 0) {
            num2 = c1byq.LJFF;
        }
        c1byq.getClass();
        return new C1BYQ(str4, str3, charSequence2, urlModel2, view2, num2);
    }
}
