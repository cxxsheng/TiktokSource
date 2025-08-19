package X;

import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.core.utils.UrlBuilderV2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Niz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C605980Niz {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(String str, String str2) {
        if (str == null || str2 == null) {
            return str;
        }
        UrlBuilderV2 urlBuilderV2 = new UrlBuilderV2(str);
        urlBuilderV2.addOrReplaceParam("source_btm_token", str2);
        return urlBuilderV2.build();
    }

    public static String LIZIZ(String str, String btm, PageFinder pageFinder) {
        Intrinsics.checkNotNullParameter(btm, "btm");
        Intrinsics.checkNotNullParameter(pageFinder, "pageFinder");
        if (str != null) {
            return LIZ(str, BtmSDK.INSTANCE.createJumpSourceBtmToken(btm, pageFinder, null));
        }
        return str;
    }
}
