package X;

import android.content.ContentResolver;
import android.database.Cursor;
import android.net.Uri;
import android.os.CancellationSignal;
import com.GlobalProxyLancet;

/* renamed from: X.0W6m, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public class C822050W6m {
    public static Cursor LIZ(ContentResolver contentResolver, Uri uri, String[] strArr, String str, String[] strArr2, String str2, Object obj) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_query(contentResolver, uri, strArr, str, strArr2, str2, (CancellationSignal) obj);
    }
}
