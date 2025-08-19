package X;

import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WQZ, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0WQZ {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(String str) {
        if (str == null) {
            C1160410gC4.LIZJ("PadAdapterUtils", "enablePadAdapter, schema is null");
            return false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("enablePadAdapter start, schema = ");
        sb.append(str);
        C1160410gC4.LIZJ("PadAdapterUtils", StringBuilderCache.release(sb));
        Uri uri = Uri.parse(str);
        if (uri == null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("enablePadAdapter, uri is null, schema = ");
            sb2.append(str);
            C1160410gC4.LIZJ("PadAdapterUtils", StringBuilderCache.release(sb2));
            return false;
        }
        String queryParameter = uri.getQueryParameter("enable_pad_adapter");
        if (queryParameter == null) {
            return false;
        }
        if (!Intrinsics.areEqual(queryParameter, ProfileManager.VERSION) && !Intrinsics.areEqual(queryParameter, "true")) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0057 A[Catch: all -> 0x0076, TRY_LEAVE, TryCatch #0 {all -> 0x0076, blocks: (B:10:0x0026, B:12:0x002e, B:15:0x0033, B:17:0x0037, B:19:0x003d, B:20:0x0057), top: B:54:0x0026 }] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x01d4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static kotlin.Pair LIZIZ(android.content.Context r11, java.lang.String r12) {
        /*
            Method dump skipped, instructions count: 472
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0WQZ.LIZIZ(android.content.Context, java.lang.String):kotlin.Pair");
    }
}
