package X;

import android.os.Bundle;
import androidx.fragment.app.Fragment;

/* renamed from: X.0dS9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1055060dS9 {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(Fragment fragment, Bundle bundle) {
        if (bundle == null) {
            return;
        }
        if (fragment != null && fragment.getArguments() != null) {
            Bundle arguments = fragment.getArguments();
            if (arguments != null) {
                arguments.putAll(bundle);
                return;
            }
            return;
        }
        Bundle bundle2 = new Bundle();
        bundle2.putAll(bundle);
        if (fragment == null) {
            return;
        }
        fragment.setArguments(bundle2);
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0108  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.ss.android.ugc.aweme.keyboard.KeyboardFragmentPanel LIZ(androidx.fragment.app.FragmentActivity r12, X.C1055080dSB r13, java.lang.Class r14, kotlin.jvm.functions.Function1 r15) {
        /*
            Method dump skipped, instructions count: 306
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1055060dS9.LIZ(androidx.fragment.app.FragmentActivity, X.0dSB, java.lang.Class, kotlin.jvm.functions.Function1):com.ss.android.ugc.aweme.keyboard.KeyboardFragmentPanel");
    }
}
