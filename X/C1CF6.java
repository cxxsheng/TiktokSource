package X;

import android.media.session.MediaSessionManager;
import android.os.Build;
import android.text.TextUtils;

/* renamed from: X.1CF6, reason: invalid class name */
/* loaded from: classes43.dex */
public final class C1CF6 {
    public final C1CF9 LIZ;

    public final int hashCode() {
        return this.LIZ.hashCode();
    }

    public C1CF6(MediaSessionManager.RemoteUserInfo remoteUserInfo) {
        this.LIZ = new C1CF8(remoteUserInfo);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1CF6)) {
            return false;
        }
        return this.LIZ.equals(((C1CF6) obj).LIZ);
    }

    public C1CF6(final String str, final int i, final int i2) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.LIZ = new C1CF8(str, i, i2);
        } else {
            this.LIZ = new C1CF9(str, i, i2) { // from class: X.1CF7
                public final String LIZ;
                public final int LIZIZ;
                public final int LIZJ;

                public final int hashCode() {
                    return C0HKO.LIZIZ(this.LIZ, Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ));
                }

                public final boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    if (!(obj instanceof C1CF7)) {
                        return false;
                    }
                    C1CF7 c1cf7 = (C1CF7) obj;
                    if (TextUtils.equals(this.LIZ, c1cf7.LIZ) && this.LIZIZ == c1cf7.LIZIZ && this.LIZJ == c1cf7.LIZJ) {
                        return true;
                    }
                    return false;
                }

                {
                    this.LIZ = str;
                    this.LIZIZ = i;
                    this.LIZJ = i2;
                }
            };
        }
    }
}
