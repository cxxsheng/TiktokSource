package X;

import android.content.ClipDescription;
import android.net.Uri;
import android.os.Build;

/* renamed from: X.1CMc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2233231CMc {
    public final InterfaceC2233241CMd LIZ;

    public C2233231CMc(C2233251CMe c2233251CMe) {
        this.LIZ = c2233251CMe;
    }

    public C2233231CMc(final Uri uri, final ClipDescription clipDescription, final Uri uri2) {
        if (Build.VERSION.SDK_INT >= 25) {
            this.LIZ = new C2233251CMe(uri, clipDescription, uri2);
        } else {
            this.LIZ = new InterfaceC2233241CMd(uri, clipDescription, uri2) { // from class: X.1CMf
                public final Uri LIZ;
                public final ClipDescription LIZIZ;
                public final Uri LIZJ;

                @Override // X.InterfaceC2233241CMd
                public final Object LIZIZ() {
                    return null;
                }

                @Override // X.InterfaceC2233241CMd
                public final void requestPermission() {
                }

                @Override // X.InterfaceC2233241CMd
                public final Uri LIZ() {
                    return this.LIZJ;
                }

                @Override // X.InterfaceC2233241CMd
                public final Uri LIZJ() {
                    return this.LIZ;
                }

                @Override // X.InterfaceC2233241CMd
                public final ClipDescription getDescription() {
                    return this.LIZIZ;
                }

                {
                    this.LIZ = uri;
                    this.LIZIZ = clipDescription;
                    this.LIZJ = uri2;
                }
            };
        }
    }
}
