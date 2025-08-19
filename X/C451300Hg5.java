package X;

import android.graphics.Bitmap;
import android.net.Uri;
import com.bytedance.android.service.manager.push.notification.AsyncImageDownloader;

/* renamed from: X.0Hg5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C451300Hg5 implements InterfaceC450800HfH {
    public AsyncImageDownloader LIZ;

    public final Bitmap LIZ(String str) {
        return this.LIZ.downloadImage(new C451280Hg3(Uri.parse(str)));
    }
}
