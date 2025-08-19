package X;

import android.media.session.MediaSessionManager;

/* renamed from: X.1CF8, reason: invalid class name */
/* loaded from: classes43.dex */
public final class C1CF8 implements C1CF9 {
    public final MediaSessionManager.RemoteUserInfo LIZ;

    public final int hashCode() {
        return C0HKO.LIZIZ(this.LIZ);
    }

    public C1CF8(MediaSessionManager.RemoteUserInfo remoteUserInfo) {
        this.LIZ = remoteUserInfo;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1CF8)) {
            return false;
        }
        return this.LIZ.equals(((C1CF8) obj).LIZ);
    }

    public C1CF8(String str, int i, int i2) {
        this.LIZ = new MediaSessionManager.RemoteUserInfo(str, i, i2);
    }
}
