package X;

import android.app.Activity;
import android.content.Context;
import com.ss.android.ugc.aweme.adaptation.AVScreenAdaptPresenter;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0L9O, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0L9O {
    public static final /* synthetic */ int LIZ = 0;

    public static Pair LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        boolean z = context instanceof Activity;
        Context validTopActivity = context;
        if (z) {
            Activity activity = (Activity) context;
            boolean zIsFinishing = activity.isFinishing();
            validTopActivity = activity;
            if (zIsFinishing) {
                validTopActivity = ActivityStack.getValidTopActivity();
            }
        }
        int iLJFF = C706770RhA.LJFF(validTopActivity);
        AVScreenAdaptPresenter aVScreenAdaptPresenter = AVScreenAdaptPresenter.LIZ;
        if (iLJFF != aVScreenAdaptPresenter.LJIIIIZZ()) {
            aVScreenAdaptPresenter.LJFF(iLJFF);
        }
        C2317371Fga.LJIILJJIL.LIZ();
        int i = C2382801I9j.LIZ;
        C2317371Fga.LJIILJJIL.LIZ();
        return C0LLN.LJI(i, C2382801I9j.LIZIZ);
    }
}
