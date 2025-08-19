package X;

import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.homepage.edit.model.PinTopStyle;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BYR, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1BYR extends AbstractC2210941BYj {
    public final String LIZ;
    public final CharSequence LIZIZ;
    public final UrlModel LIZJ;
    public final View LIZLLL;
    public final Integer LJ;
    public final PinTopStyle LJFF;

    /* JADX WARN: Multi-variable type inference failed */
    public C1BYR() {
        this((String) null, (CharSequence) (0 == true ? 1 : 0), (UrlModel) (0 == true ? 1 : 0), (C10696040d) (0 == true ? 1 : 0), 31);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1BYR)) {
            return false;
        }
        C1BYR c1byr = (C1BYR) obj;
        return Intrinsics.areEqual(this.LIZ, c1byr.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1byr.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1byr.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1byr.LIZLLL) && Intrinsics.areEqual(this.LJ, c1byr.LJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        CharSequence charSequence = this.LIZIZ;
        int iHashCode2 = (iHashCode + (charSequence == null ? 0 : charSequence.hashCode())) * 31;
        UrlModel urlModel = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (urlModel == null ? 0 : urlModel.hashCode())) * 31;
        View view = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (view == null ? 0 : view.hashCode())) * 31;
        Integer num = this.LJ;
        return iHashCode4 + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ComplexSnackBarStyleConfig(confirmText=");
        sb.append(this.LIZ);
        sb.append(", titleText=");
        sb.append((Object) this.LIZIZ);
        sb.append(", pictureUrl=");
        sb.append(this.LIZJ);
        sb.append(", headerCustomView=");
        sb.append(this.LIZLLL);
        sb.append(", stayDurationSec=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // X.AbstractC2210941BYj
    public final PinTopStyle LIZ() {
        return this.LJFF;
    }

    public C1BYR(String str, CharSequence charSequence, UrlModel urlModel, View view, Integer num) {
        this.LIZ = str;
        this.LIZIZ = charSequence;
        this.LIZJ = urlModel;
        this.LIZLLL = view;
        this.LJ = num;
        this.LJFF = PinTopStyle.COMPLEX_SNACK_BAR;
    }

    public static C1BYR LIZIZ(C1BYR c1byr, String str, CharSequence charSequence, UrlModel urlModel, View view, Integer num, int i) {
        Integer num2 = num;
        View view2 = view;
        UrlModel urlModel2 = urlModel;
        CharSequence charSequence2 = charSequence;
        String str2 = str;
        if ((i & 1) != 0) {
            str2 = c1byr.LIZ;
        }
        if ((i & 2) != 0) {
            charSequence2 = c1byr.LIZIZ;
        }
        if ((i & 4) != 0) {
            urlModel2 = c1byr.LIZJ;
        }
        if ((i & 8) != 0) {
            view2 = c1byr.LIZLLL;
        }
        if ((i & 16) != 0) {
            num2 = c1byr.LJ;
        }
        c1byr.getClass();
        return new C1BYR(str2, charSequence2, urlModel2, view2, num2);
    }
}
