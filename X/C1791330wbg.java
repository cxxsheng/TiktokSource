package X;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0wbg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public class C1791330wbg implements InterfaceC1791350wbi {
    @Override // X.InterfaceC1791350wbi
    public boolean LIZIZ() {
        return false;
    }

    @Override // X.InterfaceC1791350wbi
    public Intent LIZ(Context context) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("package:");
        sb.append(context.getPackageName());
        return new Intent("android.settings.APPLICATION_DETAILS_SETTINGS", Uri.parse(StringBuilderCache.release(sb)));
    }
}
