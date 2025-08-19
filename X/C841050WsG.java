package X;

import android.graphics.drawable.Drawable;
import android.text.TextWatcher;
import android.view.View;
import com.bytedance.dux.forms.DuxBoxInputView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WsG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C841050WsG {
    public final boolean LIZ;
    public final String LIZIZ;
    public final boolean LIZJ;
    public Integer LIZLLL;
    public String LJ;
    public final View LJFF;
    public TextWatcher LJI;
    public final int LJII;
    public final Drawable LJIIIIZZ;
    public final Boolean LJIIIZ;
    public final boolean LJIIJ;

    public C841050WsG() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C841050WsG)) {
            return false;
        }
        C841050WsG c841050WsG = (C841050WsG) obj;
        return this.LIZ == c841050WsG.LIZ && Intrinsics.areEqual(this.LIZIZ, c841050WsG.LIZIZ) && this.LIZJ == c841050WsG.LIZJ && Intrinsics.areEqual(this.LIZLLL, c841050WsG.LIZLLL) && Intrinsics.areEqual(this.LJ, c841050WsG.LJ) && Intrinsics.areEqual(this.LJFF, c841050WsG.LJFF) && Intrinsics.areEqual(this.LJI, c841050WsG.LJI) && this.LJII == c841050WsG.LJII && Intrinsics.areEqual(this.LJIIIIZZ, c841050WsG.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c841050WsG.LJIIIZ) && this.LJIIJ == c841050WsG.LJIIJ;
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        String str = this.LIZIZ;
        int iHashCode = (((i + (str == null ? 0 : str.hashCode())) * 31) + (this.LIZJ ? 1231 : 1237)) * 31;
        Integer num = this.LIZLLL;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str2 = this.LJ;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        View view = this.LJFF;
        int iHashCode4 = (iHashCode3 + (view == null ? 0 : view.hashCode())) * 31;
        TextWatcher textWatcher = this.LJI;
        int iHashCode5 = (((iHashCode4 + (textWatcher == null ? 0 : textWatcher.hashCode())) * 31) + this.LJII) * 31;
        Drawable drawable = this.LJIIIIZZ;
        int iHashCode6 = (iHashCode5 + (drawable == null ? 0 : drawable.hashCode())) * 31;
        Boolean bool = this.LJIIIZ;
        return ((iHashCode6 + (bool != null ? bool.hashCode() : 0)) * 31) + (this.LJIIJ ? 1231 : 1237);
    }

    public final String toString() {
        return "Builder(showTitle=" + this.LIZ + ", title=" + this.LIZIZ + ", showCounter=" + this.LIZJ + ", lengthLimit=" + this.LIZLLL + ", hintText=" + this.LJ + ", prefixView=" + this.LJFF + ", textWatcher=" + this.LJI + ", inputBoxHeight=" + this.LJII + ", ivTitleIcon=" + this.LJIIIIZZ + ", adaptLargeFont=" + this.LJIIIZ + ", limitLargeFontScale=" + this.LJIIJ + ')';
    }

    public final DuxBoxInputView.Config LIZ() {
        boolean z = this.LIZ;
        String str = this.LIZIZ;
        boolean z2 = this.LIZJ;
        String str2 = this.LJ;
        return new DuxBoxInputView.Config(z, str, z2, this.LIZLLL, str2, this.LJFF, this.LJI, this.LJII, this.LJIIIIZZ, this.LJIIIZ, this.LJIIJ);
    }

    public C841050WsG(int i) {
        int i2 = DuxBoxInputView.v;
        this.LIZ = false;
        this.LIZIZ = null;
        this.LIZJ = false;
        this.LIZLLL = null;
        this.LJ = null;
        this.LJFF = null;
        this.LJI = null;
        this.LJII = i2;
        this.LJIIIIZZ = null;
        this.LJIIIZ = null;
        this.LJIIJ = false;
    }
}
