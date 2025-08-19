package X;

import O.O;
import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.alog.middleware.ALogService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.ugc.aweme.ReadingBarStruct;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.19MU, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C19MU extends C19MT implements C1EW9 {
    @Override // X.C1EW9
    public final String LIZ() {
        String str;
        ReadingBarStruct readingBarStruct;
        Aweme aweme = C19MS.LIZIZ;
        if (aweme != null && (readingBarStruct = aweme.toutiaoReadingBar) != null) {
            str = readingBarStruct.openUrl;
        } else {
            str = null;
        }
        try {
            Uri uri = Uri.parse(str);
            if (Intrinsics.areEqual(uri.getAuthority(), "toutiao_panel")) {
                String string = new Uri.Builder().scheme("aweme").authority("lynxview").appendQueryParameter("url", C19MS.LIZ(uri.getQueryParameter("url"), uri.getQueryParameter("bottom_bar_url"))).build().toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                ALogService.LIZLLL("FeedBottomArticleAnchorDialogHelper", O.C("convertToWeitoutiaoBottomBarUri， ", string));
                return string;
            }
            return "";
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.q.pre.fee38", "con1twei2botbarur", "java/lang/Exception", ProfileManager.VERSION);
            return "";
        }
    }

    @Override // X.C1EW9
    public final String LJII() {
        String str;
        ReadingBarStruct readingBarStruct;
        Aweme aweme = C19MS.LIZIZ;
        if (aweme != null && (readingBarStruct = aweme.toutiaoReadingBar) != null) {
            str = readingBarStruct.openUrl;
        } else {
            str = null;
        }
        try {
            Uri uri = Uri.parse(str);
            if (Intrinsics.areEqual(uri.getAuthority(), "toutiao_panel")) {
                String string = new Uri.Builder().scheme("aweme").authority("lynxview").appendQueryParameter("url", C19MS.LIZ(uri.getQueryParameter("url"), uri.getQueryParameter("image_header_url"))).build().toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                ALogService.LIZLLL("FeedBottomArticleAnchorDialogHelper", O.C("convertToWeitoutiaoUri， ", string));
                return string;
            }
            return "";
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.q.pre.fee38", "con1twei2imheaur", "java/lang/Exception", ProfileManager.VERSION);
            return "";
        }
    }
}
