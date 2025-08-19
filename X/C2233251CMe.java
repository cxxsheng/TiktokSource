package X;

import android.content.ClipDescription;
import android.net.Uri;
import android.view.inputmethod.InputContentInfo;

/* renamed from: X.1CMe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2233251CMe implements InterfaceC2233241CMd {
    public final InputContentInfo LIZ;

    @Override // X.InterfaceC2233241CMd
    public final Object LIZIZ() {
        return this.LIZ;
    }

    @Override // X.InterfaceC2233241CMd
    public final Uri LIZ() {
        return this.LIZ.getLinkUri();
    }

    @Override // X.InterfaceC2233241CMd
    public final Uri LIZJ() {
        return this.LIZ.getContentUri();
    }

    @Override // X.InterfaceC2233241CMd
    public final ClipDescription getDescription() {
        return this.LIZ.getDescription();
    }

    @Override // X.InterfaceC2233241CMd
    public final void requestPermission() {
        this.LIZ.requestPermission();
    }

    public C2233251CMe(Object obj) {
        this.LIZ = (InputContentInfo) obj;
    }

    public C2233251CMe(Uri uri, ClipDescription clipDescription, Uri uri2) {
        this.LIZ = new InputContentInfo(uri, clipDescription, uri2);
    }
}
