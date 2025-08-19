package X;

import android.content.Intent;
import android.os.BadParcelableException;
import android.os.Bundle;

/* renamed from: X.0Hq8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C457530Hq8 {
    public static boolean LIZ(Intent intent) {
        Bundle extras;
        if (intent == null || (extras = intent.getExtras()) == null) {
            return false;
        }
        try {
            extras.getParcelable("");
            return false;
        } catch (BadParcelableException unused) {
            return true;
        }
    }
}
