package X;

import com.ss.android.ugc.aweme.feed.detail_page_panel.model.DetailPagePanelFlow;
import com.ss.android.ugc.aweme.feed.detail_page_panel.model.DetailPagePanelLongVideoFlow;
import com.ss.android.ugc.aweme.feed.detail_page_panel.model.DetailPagePanelPlayletFlow;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0i0G, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1229970i0G {
    public static DetailPagePanelFlow LIZ(Aweme aweme, String enterFrom, boolean z, String str, String str2, String str3, int i) {
        String entryType = str2;
        String str4 = str;
        boolean z2 = z;
        if ((i & 4) != 0) {
            z2 = false;
        }
        String str5 = null;
        if ((i & 8) != 0) {
            str4 = null;
        }
        int i2 = i & 16;
        String str6 = MiPushMessage.KEY_TITLE;
        if (i2 != 0) {
            entryType = MiPushMessage.KEY_TITLE;
        }
        if ((i & 32) == 0) {
            str5 = str3;
        }
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(entryType, "entryType");
        if (C1700380uEz.LIZ(aweme)) {
            return new DetailPagePanelPlayletFlow(aweme, z2);
        }
        if (C1080410e72.LIZ(aweme)) {
            return new DetailPagePanelLongVideoFlow(aweme, z2);
        }
        if (Intrinsics.areEqual(enterFrom, "homepage_follow")) {
            str6 = "follow_feed";
        } else if (!Intrinsics.areEqual(enterFrom, "homepage_hot")) {
            str6 = enterFrom;
        }
        return new C1230520i19(aweme, str6, z2, str4, entryType, enterFrom, str5);
    }
}
