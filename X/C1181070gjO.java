package X;

import android.content.Context;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gjO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1181070gjO {
    public final DmtTextView LIZ;
    public AbstractC1177540gdh LIZIZ;
    public final C1179770ghI LIZJ;
    public final Lazy LIZLLL;

    public C1181070gjO(DmtTextView nameText) {
        Intrinsics.checkNotNullParameter(nameText, "nameText");
        this.LIZ = nameText;
        Lazy lazy = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 334));
        this.LIZLLL = lazy;
        Context context = nameText.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "context");
        this.LIZJ = new C1179770ghI(context, new TextView[]{nameText});
        FragmentActivity fragmentActivity = (FragmentActivity) lazy.getValue();
        if (fragmentActivity != null) {
            this.LIZIZ = C0ZIJ.LIZIZ(fragmentActivity).al1();
        }
    }
}
