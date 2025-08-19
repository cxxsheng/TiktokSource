package X;

import android.view.View;
import androidx.appcompat.widget.AppCompatTextView;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xtP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public abstract class AbstractC1840760xtP<T> {
    public final List<T> LIZ;

    public abstract AppCompatTextView LIZ(C1841070xtu c1841070xtu, int i, Object obj);

    public abstract void LIZIZ(View view);

    public abstract void LIZJ(View view);

    /* JADX WARN: Multi-variable type inference failed */
    public AbstractC1840760xtP(List<? extends T> tagItems) {
        Intrinsics.checkNotNullParameter(tagItems, "tagItems");
        this.LIZ = tagItems;
    }
}
