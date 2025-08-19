package X;

import android.content.ContentResolver;
import android.net.Uri;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;

/* renamed from: X.0H8t, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C440440H8t {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(ContentResolver contentResolver, Uri uri, C440420H8r c440420H8r) {
        if (c440420H8r != null) {
            CallbackContextCarrier.captureAndSet(c440420H8r);
        }
        contentResolver.registerContentObserver(uri, true, c440420H8r);
    }
}
