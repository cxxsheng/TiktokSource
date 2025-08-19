package X;

import android.app.Activity;
import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;

/* renamed from: X.15gQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20624715gQ extends AbstractC20624515gO<AppCompatActivity> {
    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC20624915gS
    public final Context LIZIZ() {
        return (Context) this.LIZ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC20624515gO
    public final FragmentManager LJ() {
        return ((FragmentActivity) this.LIZ).getSupportFragmentManager();
    }

    public C20624715gQ(AppCompatActivity appCompatActivity) {
        super(appCompatActivity);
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
