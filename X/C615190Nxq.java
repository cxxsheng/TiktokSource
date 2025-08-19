package X;

import android.content.Context;
import android.graphics.Typeface;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Nxq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C615190Nxq extends AbstractC615260Nxx<C615200Nxr, C615240Nxv, TextView> {
    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC615260Nxx
    public final View LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        AppCompatTextView appCompatTextView = new AppCompatTextView(context);
        appCompatTextView.setTextSize(1, ((C615200Nxr) this.b.LJ).LIZ);
        appCompatTextView.setTextColor(((C615200Nxr) this.b.LJ).LIZIZ);
        appCompatTextView.setText(((C615200Nxr) this.b.LJ).LIZJ);
        if (((C615200Nxr) this.b.LJ).LIZLLL) {
            appCompatTextView.setTypeface(Typeface.DEFAULT_BOLD);
        }
        return appCompatTextView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C615190Nxq(List<? extends AbstractC615340Ny5> actions, C615240Nxv textConfig) {
        super(actions, textConfig);
        Intrinsics.checkNotNullParameter(actions, "actions");
        Intrinsics.checkNotNullParameter(textConfig, "textConfig");
    }
}
