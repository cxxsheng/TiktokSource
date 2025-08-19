package X;

import Y.ACListenerS540S0100000_12;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleDialogFactory;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Kg6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C527750Kg6 {
    public static boolean LIZ;

    public static final InterfaceC428000Gjb LIZ(Context context, Function0<Unit> resumeDownload, Function0<Unit> cancelDownload) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        Intrinsics.checkNotNullParameter(resumeDownload, "resumeDownload");
        Intrinsics.checkNotNullParameter(cancelDownload, "cancelDownload");
        LIZ = true;
        C1DRD c1drd = new C1DRD();
        c1drd.LIZ.LJIILL = false;
        c1drd.LIZ.LIZIZ = context.getString(R.string.__res_0x7f1114f6);
        c1drd.LIZIZ(context.getString(R.string.__res_0x7f1114fd), new ACListenerS540S0100000_12(cancelDownload, 19));
        c1drd.LIZ(context.getString(R.string.__res_0x7f1114f8), new ACListenerS540S0100000_12(resumeDownload, 20));
        InterfaceC428000Gjb interfaceC428000GjbLIZ = CreativeStyleDialogFactory.LIZ(context, 1005, c1drd);
        interfaceC428000GjbLIZ.show();
        return interfaceC428000GjbLIZ;
    }

    public static final InterfaceC428000Gjb LIZIZ(FragmentActivity fragmentActivity, Function0 resumeUpload, Function0 cancelDownload) {
        Intrinsics.checkNotNullParameter(fragmentActivity, "<this>");
        Intrinsics.checkNotNullParameter(resumeUpload, "resumeUpload");
        Intrinsics.checkNotNullParameter(cancelDownload, "cancelDownload");
        C1DRD c1drd = new C1DRD();
        c1drd.LIZ.LJIILL = false;
        c1drd.LIZ.LIZIZ = fragmentActivity.getString(R.string.__res_0x7f111541);
        c1drd.LIZIZ(fragmentActivity.getString(R.string.__res_0x7f111548), new ACListenerS540S0100000_12(cancelDownload, 21));
        c1drd.LIZ.LJFF = 2;
        c1drd.LIZ(fragmentActivity.getString(R.string.__res_0x7f111542), new ACListenerS540S0100000_12(resumeUpload, 22));
        InterfaceC428000Gjb interfaceC428000GjbLIZ = CreativeStyleDialogFactory.LIZ(fragmentActivity, 1009, c1drd);
        interfaceC428000GjbLIZ.show();
        return interfaceC428000GjbLIZ;
    }
}
