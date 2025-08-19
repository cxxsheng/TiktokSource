package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.quick.uimodule.QUIModuleBusinessScene;
import com.ss.android.ugc.aweme.poi.PoiServiceImpl;
import com.ss.android.ugc.aweme.poi.service.IPoiService;
import com.ss.ugc.aweme.FeedComponentHideCtrl;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.19Xf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21596819Xf {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final boolean LIZIZ(Aweme aweme, String str, AbstractC21596919Xg anchor, QUIModuleBusinessScene businessScene) {
        FeedComponentHideCtrl feedComponentHideCtrl;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(anchor, "anchor");
        Intrinsics.checkNotNullParameter(businessScene, "businessScene");
        C21598619Xx c21598619Xx = C21598619Xx.c;
        if (Intrinsics.areEqual(anchor, c21598619Xx)) {
            return false;
        }
        C21598819Xz c21598819Xz = C21598819Xz.c;
        if (Intrinsics.areEqual(anchor, c21598819Xz) || AnonymousClass1469.LIZ(aweme, str) || AnonymousClass1469.LIZIZ(aweme, str)) {
            return false;
        }
        IPoiService iPoiServiceLLJJJJLIIL = PoiServiceImpl.LLJJJJLIIL();
        if (iPoiServiceLLJJJJLIIL != null && iPoiServiceLLJJJJLIIL.LLIZLLLIL(aweme)) {
            return false;
        }
        if ((businessScene == QUIModuleBusinessScene.FEED && Intrinsics.areEqual(str, "homepage_hot") && (feedComponentHideCtrl = aweme.feedComponentHideCtrl) != null && feedComponentHideCtrl.hideAnchor) || Intrinsics.areEqual(anchor, c21598819Xz) || Intrinsics.areEqual(anchor, c21598619Xx)) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00f5  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final X.AbstractC21596919Xg LIZ(android.content.Context r6, com.ss.android.ugc.aweme.feed.model.Aweme r7, java.lang.String r8, int r9) {
        /*
            Method dump skipped, instructions count: 1333
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C21596819Xf.LIZ(android.content.Context, com.ss.android.ugc.aweme.feed.model.Aweme, java.lang.String, int):X.19Xg");
    }
}
