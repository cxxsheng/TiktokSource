package X;

import android.net.Uri;
import com.bytedance.ies.android.base.runtime.depend.IAppLogDepend;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.087N, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C087N {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String str, String str2, String str3) {
        int i;
        int i2;
        IAppLogDepend iAppLogDepend;
        if (str3 == null) {
            return;
        }
        Uri uri = Uri.parse(str3);
        boolean zAreEqual = Intrinsics.areEqual(uri.getScheme(), "snssdk1128");
        String path = uri.getPath();
        if (path != null && StringsKt__StringsKt.contains$default((CharSequence) path, (CharSequence) "ame/webview", false, 2, (Object) null)) {
            i = 1;
        } else {
            i = 0;
        }
        String path2 = uri.getPath();
        if (path2 != null && StringsKt__StringsKt.contains$default((CharSequence) path2, (CharSequence) "awe/webview", false, 2, (Object) null)) {
            i2 = 1;
        } else {
            i2 = 0;
        }
        if ((zAreEqual || i != 0) && (iAppLogDepend = C1544500qBZ.LIZIZ) != null) {
            Pair[] pairArr = new Pair[5];
            pairArr[0] = TuplesKt.to("schemaMatched", String.valueOf(zAreEqual ? 1 : 0));
            pairArr[1] = TuplesKt.to("ameMatched", String.valueOf(i));
            pairArr[2] = TuplesKt.to("aweMatched", String.valueOf(i2));
            pairArr[3] = TuplesKt.to("baseUrl", str);
            if (str2 == null) {
                str2 = "";
            }
            pairArr[4] = TuplesKt.to("creative_id", str2);
            iAppLogDepend.onEventV3Map("ad_awe_webview_monitor", MapsKt__MapsKt.mapOf(pairArr));
        }
    }
}
