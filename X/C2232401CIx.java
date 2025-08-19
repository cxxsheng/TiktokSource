package X;

import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import androidx.core.graphics.ColorUtils;
import java.util.Iterator;
import java.util.LinkedList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1CIx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2232401CIx extends SpannableString {
    public final LinkedList<C2232411CIy> a;
    public final LinkedList<ForegroundColorSpan> b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2232401CIx(CharSequence sequence) {
        super(sequence);
        Intrinsics.checkNotNullParameter(sequence, "sequence");
        this.a = new LinkedList<>();
        this.b = new LinkedList<>();
    }

    public final void LIZ(float f) {
        Iterator<ForegroundColorSpan> it = this.b.iterator();
        while (it.hasNext()) {
            removeSpan(it.next());
        }
        this.b.clear();
        Iterator<C2232411CIy> it2 = this.a.iterator();
        while (it2.hasNext()) {
            C2232411CIy next = it2.next();
            ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(ColorUtils.blendARGB(next.LIZLLL, next.LJ, f));
            this.b.add(foregroundColorSpan);
            setSpan(foregroundColorSpan, next.LIZ, next.LIZIZ, next.LIZJ);
        }
    }
}
