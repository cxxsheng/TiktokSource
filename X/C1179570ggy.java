package X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.helper.ambient.PropertyHolder;
import com.ss.android.ugc.aweme.helper.ambient.PropertyManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ggy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1179570ggy {
    public static final /* synthetic */ int LJIILLIIL = 0;
    public final DmtTextView LIZ;
    public final ImageView LIZIZ;
    public int LIZJ;
    public int LIZLLL;
    public Drawable LJ;
    public Drawable LJFF;
    public Drawable LJI;
    public Drawable LJII;
    public int LJIIIIZZ;
    public int LJIIIZ;
    public Drawable LJIIJ;
    public Drawable LJIIJJI;
    public Drawable LJIIL;
    public Drawable LJIILIIL;
    public final C1179600gh1 LJIILJJIL;
    public final C1179640gh5 LJIILL;

    public final void LIZ() {
        FragmentActivity fragmentActivity;
        PropertyManager propertyManager;
        Context context = this.LIZ.getContext();
        if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null && (propertyManager = C0ZIJ.LIZIZ(fragmentActivity).a) != null) {
            propertyManager.fl1(this.LJIILJJIL);
            propertyManager.fl1(this.LJIILL);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZIZ(boolean z, boolean z2) {
        Drawable drawable;
        Drawable drawable2;
        if (z2) {
            if (z) {
                drawable = this.LJIIL;
                drawable2 = this.LJIILIIL;
            } else {
                drawable = this.LJIIJ;
                drawable2 = this.LJIIJJI;
            }
        } else if (z) {
            drawable = this.LJI;
            drawable2 = this.LJII;
        } else {
            drawable = this.LJ;
            drawable2 = this.LJFF;
        }
        C1179640gh5 c1179640gh5 = this.LJIILL;
        if (c1179640gh5 != null) {
            Object obj = c1179640gh5.LIZ;
            ((C963400b4J) obj).LIZ = drawable;
            ((C963400b4J) c1179640gh5.LIZIZ).LIZ = drawable2;
            Object obj2 = c1179640gh5.LJ;
            if (obj2 != null) {
                obj = obj2;
            }
            c1179640gh5.LIZIZ(obj);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [T, java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r0v2, types: [T, java.lang.Integer] */
    public final void LIZJ(boolean z, boolean z2) {
        int i;
        int i2;
        if (!z && !z2) {
            i = this.LIZJ;
            i2 = this.LIZLLL;
        } else {
            i = this.LJIIIIZZ;
            i2 = this.LJIIIZ;
        }
        C1179600gh1 c1179600gh1 = this.LJIILJJIL;
        if (c1179600gh1 != null) {
            boolean zAreEqual = Intrinsics.areEqual(c1179600gh1.LJ, c1179600gh1.LIZ);
            c1179600gh1.LIZ = Integer.valueOf(i);
            ?? ValueOf = Integer.valueOf(i2);
            c1179600gh1.LIZIZ = ValueOf;
            Number number = ValueOf;
            if (zAreEqual) {
                number = c1179600gh1.LIZ;
            }
            c1179600gh1.LIZIZ(Integer.valueOf(number.intValue()));
        }
    }

    /* JADX WARN: Type inference failed for: r0v26, types: [X.0gh1] */
    /* JADX WARN: Type inference failed for: r0v29, types: [X.0gh5] */
    public C1179570ggy(int i, int i2, int i3, int i4, DmtTextView filterText, ImageView filterIcon) {
        Intrinsics.checkNotNullParameter(filterText, "filterText");
        Intrinsics.checkNotNullParameter(filterIcon, "filterIcon");
        this.LIZ = filterText;
        this.LIZIZ = filterIcon;
        final C1185720gqt c1185720gqt = new C1185720gqt();
        this.LIZJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(filterText.getContext(), R.color.__res_0x7f060198);
        Integer numLIZJ = C1170870gSw.LIZJ(filterText.getContext(), R.color.__res_0x7f060198);
        if (numLIZJ != null) {
            this.LIZLLL = numLIZJ.intValue();
        }
        this.LJ = ContextCompat.getDrawable(filterText.getContext(), i);
        Drawable drawableLIZLLL = C1170870gSw.LIZLLL(filterText.getContext(), i);
        if (drawableLIZLLL != null) {
            this.LJFF = drawableLIZLLL;
        }
        this.LJI = ContextCompat.getDrawable(filterText.getContext(), i2);
        Drawable drawableLIZLLL2 = C1170870gSw.LIZLLL(filterText.getContext(), i2);
        if (drawableLIZLLL2 != null) {
            this.LJII = drawableLIZLLL2;
        }
        this.LJIIIIZZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(filterText.getContext(), R.color.TextPrimary);
        Integer numLIZJ2 = C1170870gSw.LIZJ(filterText.getContext(), R.color.TextPrimary);
        if (numLIZJ2 != null) {
            this.LJIIIZ = numLIZJ2.intValue();
        }
        this.LJIIJ = ContextCompat.getDrawable(filterText.getContext(), i3);
        Drawable drawableLIZLLL3 = C1170870gSw.LIZLLL(filterText.getContext(), i3);
        if (drawableLIZLLL3 != null) {
            this.LJIIJJI = drawableLIZLLL3;
        }
        this.LJIIL = ContextCompat.getDrawable(filterText.getContext(), i4);
        Drawable drawableLIZLLL4 = C1170870gSw.LIZLLL(filterText.getContext(), i4);
        if (drawableLIZLLL4 != null) {
            this.LJIILIIL = drawableLIZLLL4;
        }
        final int i5 = this.LIZJ;
        final int i6 = this.LIZLLL;
        this.LJIILJJIL = new PropertyHolder<Integer>(i5, i6, c1185720gqt) { // from class: X.0gh1
            @Override // com.ss.android.ugc.aweme.helper.ambient.PropertyHolder
            public final void LJIIIIZZ(Integer num) {
                this.LJII.LIZ.setTextColor(num.intValue());
            }

            {
                super(Integer.valueOf(i5), Integer.valueOf(i6), c1185720gqt);
            }
        };
        final C963400b4J c963400b4J = new C963400b4J(this.LJ);
        final C963400b4J c963400b4J2 = new C963400b4J(this.LJFF);
        this.LJIILL = new PropertyHolder<C963400b4J>(c963400b4J, c963400b4J2) { // from class: X.0gh5
            @Override // com.ss.android.ugc.aweme.helper.ambient.PropertyHolder
            public final void LJIIIIZZ(C963400b4J c963400b4J3) {
                C963400b4J property = c963400b4J3;
                Intrinsics.checkNotNullParameter(property, "property");
                this.LJII.LIZIZ.setImageDrawable(property.LIZ);
            }
        };
    }
}
