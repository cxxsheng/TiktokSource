package X;

import android.view.ContentInfo;
import android.view.View;
import androidx.core.view.ContentInfoCompat;
import androidx.core.view.OnReceiveContentListener;
import java.util.Objects;

/* renamed from: X.1CMn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2233341CMn {
    public static String[] LIZ(View view) {
        return view.getReceiveContentMimeTypes();
    }

    public static ContentInfoCompat LIZIZ(View view, ContentInfoCompat contentInfoCompat) {
        ContentInfo contentInfoLIZJ = contentInfoCompat.LIZ.LIZJ();
        Objects.requireNonNull(contentInfoLIZJ);
        ContentInfo contentInfoPerformReceiveContent = view.performReceiveContent(contentInfoLIZJ);
        if (contentInfoPerformReceiveContent == null) {
            return null;
        }
        if (contentInfoPerformReceiveContent == contentInfoLIZJ) {
            return contentInfoCompat;
        }
        return new ContentInfoCompat(new C2233321CMl(contentInfoPerformReceiveContent));
    }

    public static void LIZJ(View view, String[] strArr, final OnReceiveContentListener onReceiveContentListener) {
        if (onReceiveContentListener == null) {
            view.setOnReceiveContentListener(strArr, null);
        } else {
            view.setOnReceiveContentListener(strArr, new android.view.OnReceiveContentListener(onReceiveContentListener) { // from class: X.1CMo
                public final OnReceiveContentListener LIZ;

                {
                    this.LIZ = onReceiveContentListener;
                }

                @Override // android.view.OnReceiveContentListener
                public final ContentInfo onReceiveContent(View view2, ContentInfo contentInfo) {
                    ContentInfoCompat contentInfoCompat = new ContentInfoCompat(new C2233321CMl(contentInfo));
                    ContentInfoCompat contentInfoCompatLIZ = this.LIZ.LIZ(view2, contentInfoCompat);
                    if (contentInfoCompatLIZ == null) {
                        return null;
                    }
                    if (contentInfoCompatLIZ == contentInfoCompat) {
                        return contentInfo;
                    }
                    ContentInfo contentInfoLIZJ = contentInfoCompatLIZ.LIZ.LIZJ();
                    Objects.requireNonNull(contentInfoLIZJ);
                    return contentInfoLIZJ;
                }
            });
        }
    }
}
