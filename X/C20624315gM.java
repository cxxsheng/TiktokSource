package X;

import android.app.Activity;
import android.app.FragmentManager;
import android.content.Context;
import androidx.core.app.ActivityCompat;

/* renamed from: X.15gM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20624315gM extends AbstractC20624415gN<Activity> {
    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC20624915gS
    public final Context LIZIZ() {
        return (Context) this.LIZ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC20624415gN
    public final FragmentManager LJ() {
        return ((Activity) this.LIZ).getFragmentManager();
    }

    public C20624315gM(Activity activity) {
        super(activity);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC20624915gS
    public final boolean LIZJ(String str) {
        return ActivityCompat.shouldShowRequestPermissionRationale((Activity) this.LIZ, str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC20624915gS
    public final void LIZ(int i, String... strArr) {
        ActivityCompat.requestPermissions((Activity) this.LIZ, strArr, i);
    }
}
