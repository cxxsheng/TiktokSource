package X;

import android.app.Activity;
import androidx.appcompat.app.AppCompatActivity;

/* renamed from: X.15gT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20625015gT {
    public final AbstractC20624915gS LIZ;
    public String LIZIZ;
    public String LIZJ;
    public String LIZLLL;

    public C20625015gT(Activity activity, String... strArr) {
        AbstractC20624915gS c20624315gM;
        if (activity instanceof AppCompatActivity) {
            c20624315gM = new C20624715gQ((AppCompatActivity) activity);
        } else {
            c20624315gM = new C20624315gM(activity);
        }
        this.LIZ = c20624315gM;
    }
}
