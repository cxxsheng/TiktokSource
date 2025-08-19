package X;

import android.app.RemoteInput;

/* renamed from: X.1C9m, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public class C2229951C9m {
    public static int LIZ(Object obj) {
        return ((RemoteInput) obj).getEditChoicesBeforeSending();
    }

    public static RemoteInput.Builder LIZIZ(RemoteInput.Builder builder, int i) {
        return builder.setEditChoicesBeforeSending(i);
    }
}
