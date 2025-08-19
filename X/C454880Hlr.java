package X;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0Hlr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public class C454880Hlr implements InterfaceC454930Hlw {
    @Override // X.InterfaceC454930Hlw
    public boolean LIZIZ() {
        return false;
    }

    @Override // X.InterfaceC454930Hlw
    public Intent LIZ(Context context) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("package:");
        sb.append(context.getPackageName());
        return new Intent("android.settings.APPLICATION_DETAILS_SETTINGS", Uri.parse(StringBuilderCache.release(sb)));
    }
}
