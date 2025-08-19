package X;

import android.webkit.WebView;
import com.bytedance.android.monitorV2.entity.NativeCommon;
import com.bytedance.android.monitorV2.standard.ContainerDataCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qgm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1563850qgm {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String str, WebView webView, NativeCommon nativeCommon) {
        String infoField;
        String infoField2;
        String infoField3;
        Intrinsics.checkNotNullParameter(nativeCommon, "nativeCommon");
        String str2 = nativeCommon.url;
        if ((str2 == null || str2.length() == 0) && (infoField = ContainerDataCache.INSTANCE.getInfoField(str, webView, "url")) != null) {
            nativeCommon.url = infoField;
        }
        String str3 = nativeCommon.nativePage;
        if ((str3 == null || str3.length() == 0) && (infoField2 = ContainerDataCache.INSTANCE.getInfoField(str, webView, "native_page")) != null) {
            nativeCommon.nativePage = infoField2;
        }
        String str4 = nativeCommon.containerType;
        if ((str4 == null || str4.length() == 0) && (infoField3 = ContainerDataCache.INSTANCE.getInfoField(str, webView, "container_type")) != null) {
            nativeCommon.containerType = infoField3;
        }
    }
}
