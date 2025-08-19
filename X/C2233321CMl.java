package X;

import android.content.ClipData;
import android.net.Uri;
import android.os.Bundle;
import android.view.ContentInfo;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.1CMl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2233321CMl implements InterfaceC2233331CMm {
    public final ContentInfo LIZ;

    @Override // X.InterfaceC2233331CMm
    public final ContentInfo LIZJ() {
        return this.LIZ;
    }

    @Override // X.InterfaceC2233331CMm
    public final Uri LIZ() {
        return this.LIZ.getLinkUri();
    }

    @Override // X.InterfaceC2233331CMm
    public final ClipData LIZIZ() {
        return this.LIZ.getClip();
    }

    @Override // X.InterfaceC2233331CMm
    public final Bundle getExtras() {
        return this.LIZ.getExtras();
    }

    @Override // X.InterfaceC2233331CMm
    public final int getFlags() {
        return this.LIZ.getFlags();
    }

    @Override // X.InterfaceC2233331CMm
    public final int getSource() {
        return this.LIZ.getSource();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ContentInfoCompat{");
        sb.append(this.LIZ);
        sb.append("}");
        return StringBuilderCache.release(sb);
    }

    public C2233321CMl(ContentInfo contentInfo) {
        contentInfo.getClass();
        this.LIZ = contentInfo;
    }
}
