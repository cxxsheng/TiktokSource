package X;

import Y.ACallableS142S0200000_51;
import android.text.TextUtils;
import com.ss.android.ugc.aweme.im.thread.ImTask;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1GP6, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1GP6 {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(C1GP7 frequencyModel) {
        C1GP8 c1gp8 = new C1GP8() { // from class: X.1GP9
            @Override // X.C1GP8
            public final C1GPA LIZ(C1GP7 freqModel) {
                Intrinsics.checkNotNullParameter(freqModel, "freqModel");
                C1754050vdY c1754050vdYLJ = C1754050vdY.LJ();
                String key = freqModel.getKey();
                c1754050vdYLJ.getClass();
                String string = "";
                if (!TextUtils.isEmpty(key)) {
                    string = c1754050vdYLJ.LIZ.getString(key, "");
                }
                C1GPA c1gpa = (C1GPA) C0K4F.LIZIZ(C1GPA.class, string);
                if (c1gpa == null) {
                    c1gpa = new C1GPA();
                }
                c1gpa.LIZLLL = freqModel;
                return c1gpa;
            }
        };
        Intrinsics.checkNotNullParameter(frequencyModel, "frequencyModel");
        ImTask.callInBackground("ImFrequencyHelper_show", new ACallableS142S0200000_51(frequencyModel, c1gp8, 0));
    }
}
