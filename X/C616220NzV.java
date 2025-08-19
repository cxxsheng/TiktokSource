package X;

import android.content.Context;
import android.graphics.Typeface;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NzV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C616220NzV extends AbstractC616210NzU<C616280Nzb, C616310Nze, TextView> {
    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC616210NzU
    public final View LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        AppCompatTextView appCompatTextView = new AppCompatTextView(context);
        appCompatTextView.setTextSize(1, ((C616280Nzb) this.b.LJ).LIZ);
        appCompatTextView.setTextColor(((C616280Nzb) this.b.LJ).LIZIZ);
        appCompatTextView.setText(((C616280Nzb) this.b.LJ).LIZJ);
        if (((C616280Nzb) this.b.LJ).LIZLLL) {
            appCompatTextView.setTypeface(Typeface.DEFAULT_BOLD);
        }
        return appCompatTextView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C616220NzV(List<? extends C0BGA> actions, C616310Nze textConfig) {
        super(actions, textConfig);
        Intrinsics.checkNotNullParameter(actions, "actions");
        Intrinsics.checkNotNullParameter(textConfig, "textConfig");
    }
}
