package X;

import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.gamora.recorder.smartscan.RecordModeCombineTag;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Qvx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C690460Qvx {
    public static final boolean LIZIZ(CharSequence charSequence) {
        if (!Intrinsics.areEqual(C739390Ssg.LIZJ(R.string.__res_0x7f117445), charSequence) && !Intrinsics.areEqual(C739390Ssg.LIZJ(R.string.__res_0x7f117446), charSequence) && !Intrinsics.areEqual(C739390Ssg.LIZJ(R.string.__res_0x7f11742f), charSequence)) {
            return false;
        }
        return true;
    }

    public static final boolean LIZJ(CharSequence charSequence) {
        Lazy lazy = RecordModeCombineTag.LIZ;
        if (!Intrinsics.areEqual(RecordModeCombineTag.LIZ.getValue(), charSequence) && !Intrinsics.areEqual(RecordModeCombineTag.LIZIZ.getValue(), charSequence) && !Intrinsics.areEqual(RecordModeCombineTag.LIZJ.getValue(), charSequence)) {
            return false;
        }
        return true;
    }

    public static final boolean LIZ(CharSequence charSequence, CharSequence charSequence2) {
        if (!LIZJ(charSequence) && !LIZIZ(charSequence)) {
            if (Intrinsics.areEqual(C739390Ssg.LIZJ(R.string.__res_0x7f117443), charSequence) && LIZIZ(charSequence2)) {
                return true;
            }
            return false;
        }
        return true;
    }
}
