package X;

import android.os.Bundle;
import com.bytedance.android.livesdkapi.depend.model.live.IActionConfig;
import com.bytedance.android.livesdkapi.depend.model.live.IPreviewExposeData;
import com.bytedance.android.livesdkapi.depend.model.live.IPreviewExtendArea;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.ss.android.ugc.aweme.feed.experiments.FeedLiveBottomExtendMigrate;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.live.extend.FeedLiveBottomExtendPresenter;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aR5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C939080aR5 {
    public static void LIZ(Aweme aweme, Bundle bundle, String from) {
        User author;
        IRoom room;
        IPreviewExposeData exposeData;
        IRoom room2;
        IPreviewExposeData exposeData2;
        IPreviewExtendArea previewExtend;
        IActionConfig actionCfg;
        Map<String, String> actionParam;
        String str;
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        Intrinsics.checkNotNullParameter(from, "from");
        if (FeedLiveBottomExtendMigrate.LIZ()) {
            C938980aQv c938980aQv = C938960aQt.I;
            C939090aR6.LIZ(aweme, bundle, from);
            return;
        }
        if (aweme != null && (author = aweme.getAuthor()) != null && (room = author.getRoom()) != null && (exposeData = room.getExposeData()) != null && exposeData.getPreviewExtend() != null && aweme.feedLiveExtendShowing != FeedLiveBottomExtendPresenter.F) {
            bundle.putString("live_head_opt_append_common", from);
            User author2 = aweme.getAuthor();
            if (author2 != null && (room2 = author2.getRoom()) != null && (exposeData2 = room2.getExposeData()) != null && (previewExtend = exposeData2.getPreviewExtend()) != null && (actionCfg = previewExtend.getActionCfg()) != null && (actionParam = actionCfg.getActionParam()) != null && (str = actionParam.get("livehead_info_json")) != null) {
                bundle.putString("livehead_info_json", str);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0049, code lost:
    
        if (r13 != null) goto L22;
     */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0162  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZIZ(com.bytedance.keva.Keva r11, java.lang.String r12, com.ss.android.ugc.aweme.feed.model.Aweme r13) {
        /*
            Method dump skipped, instructions count: 640
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C939080aR5.LIZIZ(com.bytedance.keva.Keva, java.lang.String, com.ss.android.ugc.aweme.feed.model.Aweme):boolean");
    }
}
