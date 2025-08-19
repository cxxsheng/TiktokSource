package X;

import android.content.ClipData;
import android.net.Uri;
import android.os.Bundle;
import android.view.ContentInfo;
import androidx.core.view.ContentInfoCompat;
import java.util.Objects;

/* renamed from: X.1CMk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2233311CMk implements C1CMY {
    public final ContentInfo.Builder LIZ;

    @Override // X.C1CMY
    public final ContentInfoCompat build() {
        return new ContentInfoCompat(new C2233321CMl(this.LIZ.build()));
    }

    @Override // X.C1CMY
    public final void LIZ(Uri uri) {
        this.LIZ.setLinkUri(uri);
    }

    @Override // X.C1CMY
    public final void LIZIZ(ClipData clipData) {
        this.LIZ.setClip(clipData);
    }

    @Override // X.C1CMY
    public final void setExtras(Bundle bundle) {
        this.LIZ.setExtras(bundle);
    }

    @Override // X.C1CMY
    public final void setFlags(int i) {
        this.LIZ.setFlags(i);
    }

    public C2233311CMk(ContentInfoCompat contentInfoCompat) {
        ContentInfo contentInfoLIZJ = contentInfoCompat.LIZ.LIZJ();
        Objects.requireNonNull(contentInfoLIZJ);
        this.LIZ = new ContentInfo.Builder(contentInfoLIZJ);
    }

    public C2233311CMk(ClipData clipData, int i) {
        this.LIZ = new ContentInfo.Builder(clipData, i);
    }
}
