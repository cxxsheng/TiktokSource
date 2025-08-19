package X;

import android.app.PendingIntent;
import android.os.Bundle;
import com.byted.mgl.merge.local.BuildConfig;

/* renamed from: X.0HOu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C444610HOu {
    public final int LIZ;
    public final int LIZIZ;
    public final String LIZJ;
    public final PendingIntent LIZLLL;

    public C444610HOu(int i, int i2, String str) {
        this.LIZ = BuildConfig.VERSION_CODE;
        this.LIZIZ = 8003002;
        this.LIZJ = "";
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = str;
    }

    public C444610HOu(Bundle bundle) {
        this.LIZ = BuildConfig.VERSION_CODE;
        this.LIZIZ = 8003002;
        this.LIZJ = "";
        this.LIZ = bundle.getInt("stateCode", BuildConfig.VERSION_CODE);
        this.LIZIZ = bundle.getInt("errorCode", 8003002);
        this.LIZJ = bundle.getString("errorMessage");
        this.LIZLLL = (PendingIntent) bundle.getParcelable("data");
    }
}
