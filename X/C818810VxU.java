package X;

import android.app.Activity;
import android.net.Uri;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.appointment.AppointmentSheet;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0VxU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C818810VxU implements InterfaceC772800UDb {
    public final void LIZ(Activity activity, Uri uri) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (activity instanceof FragmentActivity) {
            new AppointmentSheet(activity, uri).show(((FragmentActivity) activity).getSupportFragmentManager(), "AppointmentSheet");
        }
    }
}
