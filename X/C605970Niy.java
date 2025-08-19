package X;

import com.bytedance.android.bcm.api.model.BcmParams;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.core.utils.UrlBuilderV2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Niy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C605970Niy {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZIZ(String str, String str2) {
        if (str == null || str2 == null) {
            return str;
        }
        UrlBuilderV2 urlBuilderV2 = new UrlBuilderV2(str);
        urlBuilderV2.addOrReplaceParam("source_btm_token", str2);
        return urlBuilderV2.build();
    }

    public static String LIZ(BcmParams bcmParams, PageFinder pageFinder, String str, String btm) {
        Intrinsics.checkNotNullParameter(btm, "btm");
        Intrinsics.checkNotNullParameter(pageFinder, "pageFinder");
        if (str == null) {
            return str;
        }
        return LIZIZ(str, BtmSDK.INSTANCE.createJumpSourceBtmToken(btm, pageFinder, bcmParams));
    }
}
