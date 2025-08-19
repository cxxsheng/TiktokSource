package X;

import android.net.Uri;
import java.io.InputStream;
import java.util.HashSet;
import java.util.Set;

/* renamed from: X.0wZ7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public interface InterfaceC1789740wZ7 {
    public static final Set<String> LIZ = new HashSet();

    C1789750wZ8 decode(Uri uri, String str, String str2);

    C1789750wZ8 decode(String str, String str2, String str3);

    int encode(String str, String str2, InputStream inputStream, InputStream inputStream2, long j);

    boolean isDeviceSupportLivePhoto();

    boolean isLivePhoto(Uri uri);

    boolean isLivePhoto(String str);
}
