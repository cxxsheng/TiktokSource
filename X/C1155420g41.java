package X;

import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0g41, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1155420g41 implements InterfaceC1525420pgn {
    public final ConcurrentHashMap<String, Object> LIZ = new ConcurrentHashMap<>();
    public final InterfaceC1152050fya LIZIZ;

    @Override // X.InterfaceC1525420pgn
    public final Object getCache() {
        return this.LIZ.get("resource_info");
    }

    @Override // X.InterfaceC1525420pgn
    public final void LIZ(Object obj) {
        this.LIZ.put("resource_info", obj);
    }

    public C1155420g41(InterfaceC1152050fya interfaceC1152050fya) {
        this.LIZIZ = interfaceC1152050fya;
    }

    @Override // X.InterfaceC1525420pgn
    public final boolean LIZIZ(String str) {
        boolean z;
        String path;
        String path2;
        String schema = this.LIZIZ.getSchema();
        boolean zAreEqual = false;
        if (schema != null && !StringsKt__StringsKt.isBlank(schema)) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            C1160410gC4.LIZJ("LuckyCatLynxFragment", "disableGecko, scheme is isNullOrBlank");
            return false;
        }
        String currentUrl = this.LIZIZ.getCurrentUrl();
        if (currentUrl != null && !StringsKt__StringsKt.isBlank(currentUrl)) {
            if (Intrinsics.areEqual(Uri.parse(schema).getQueryParameter("disable_gecko"), ProfileManager.VERSION)) {
                if (currentUrl != null && !StringsKt__StringsKt.isBlank(currentUrl) && str != null && !StringsKt__StringsKt.isBlank(str)) {
                    Uri uri = Uri.parse(currentUrl);
                    if (uri == null || (path = uri.getPath()) == null) {
                        path = "";
                    }
                    if (!StringsKt__StringsKt.isBlank(path)) {
                        Uri uri2 = Uri.parse(str);
                        if (uri2 != null) {
                            path2 = uri2.getPath();
                        } else {
                            path2 = null;
                        }
                        zAreEqual = Intrinsics.areEqual(path, path2);
                    }
                }
                boolean z2 = true ^ zAreEqual;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("QueryParameter disable_gecko, enableGecko: ");
                sb.append(z2);
                C1160410gC4.LIZJ("LuckyCatLynxFragment", StringBuilderCache.release(sb));
                return z2;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("enbleGecko, url: ");
            sb2.append(str);
            C1160410gC4.LIZJ("LuckyCatLynxFragment", StringBuilderCache.release(sb2));
            return true;
        }
        C1160410gC4.LIZJ("LuckyCatLynxFragment", "disableGecko, url is isNullOrBlank");
        return false;
    }
}
