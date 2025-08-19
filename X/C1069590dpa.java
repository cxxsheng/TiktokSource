package X;

import android.os.Bundle;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.screenshot_panel.ui.ScreenshotShareInsideItemAdapter$doClick$shareCallBack$1;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.refactor.douyin.share.impl.ShareUtilImpl;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS298S0300000_24;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dpa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1069590dpa {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(IMContact contact, SharePackage sharePackage, ScreenshotShareInsideItemAdapter$doClick$shareCallBack$1 screenshotShareInsideItemAdapter$doClick$shareCallBack$1) {
        Object obj;
        Intrinsics.checkNotNullParameter(contact, "contact");
        Aweme awemeExtractAwemeFromSharePackage = ShareUtilImpl.LJJJLIIL().extractAwemeFromSharePackage(sharePackage);
        if (awemeExtractAwemeFromSharePackage == null) {
            Bundle extras = sharePackage.getExtras();
            if (extras != null) {
                obj = extras.get("item_id_string");
            } else {
                obj = null;
            }
            awemeExtractAwemeFromSharePackage = AwemeService.LJIJI().getAwemeById((String) obj);
        }
        C2255111D8g.LIZIZ.LJI(new C1D8Q(awemeExtractAwemeFromSharePackage, CollectionsKt__CollectionsKt.mutableListOf(contact), new ALambdaS298S0300000_24(contact, sharePackage, screenshotShareInsideItemAdapter$doClick$shareCallBack$1, 25)));
    }
}
