package X;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0e46, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1078590e46 {
    public static C1078580e45 LIZ(RecyclerView.ViewHolder vh) {
        Object objCreateFailure;
        Object tag;
        Intrinsics.checkNotNullParameter(vh, "vh");
        try {
            tag = vh.itemView.getTag(R.id.jaj);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.flu6.uti.Query$Companion", "fromHolder", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (tag != null) {
            objCreateFailure = (C1078580e45) tag;
            Result.m1866constructorimpl(objCreateFailure);
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = null;
            }
            C1078580e45 c1078580e45 = (C1078580e45) objCreateFailure;
            if (c1078580e45 == null) {
                View view = vh.itemView;
                Intrinsics.checkNotNullExpressionValue(view, "vh.itemView");
                C1078580e45 c1078580e452 = new C1078580e45(view);
                vh.itemView.setTag(R.id.jaj, c1078580e452);
                return c1078580e452;
            }
            return c1078580e45;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.ies.fluent2.util.Query");
    }
}
