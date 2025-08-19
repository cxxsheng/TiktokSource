package X;

import android.content.Context;
import android.text.InputFilter;
import android.text.Spanned;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.experiment.HashTagCountLimitLevelExperiment;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TK6, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TK6 implements InputFilter {
    public final Context a;
    public final BaseShortVideoContext b;

    public C0TK6(Context context, BaseShortVideoContext model) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(model, "model");
        this.a = context;
        this.b = model;
    }

    @Override // android.text.InputFilter
    public final CharSequence filter(CharSequence source, int i, int i2, Spanned spanned, int i3, int i4) {
        Intrinsics.checkNotNullParameter(source, "source");
        if (HashTagCountLimitLevelExperiment.LIZJ() && Intrinsics.areEqual(source, "#")) {
            HashTagCountLimitLevelExperiment.LJFF(this.a, this.b.getEditReportModel(), this.b.getEditContextModel().getCreationId());
            return "";
        }
        return source;
    }
}
