package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.tools.infini.exit.v2.ExitActionDescriptorType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0m3b, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1385800m3b {
    public static final C1385810m3c LIZJ(C1385760m3X c1385760m3X) {
        C1385750m3W c1385750m3W;
        if (c1385760m3X.LIZ == ExitActionDescriptorType.ShowExitDialog && (c1385750m3W = c1385760m3X.LIZLLL) != null) {
            String str = c1385760m3X.LIZIZ;
            int size = c1385750m3W.LIZ.LIZ.size();
            StringBuilder sb = new StringBuilder();
            for (C0S0Y c0s0y : c1385760m3X.LIZLLL.LIZ.LIZ) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append((Object) c0s0y.LIZ);
                sb2.append(',');
                sb.append(StringBuilderCache.release(sb2));
            }
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return new C1385810m3c(str, size, string);
        }
        return null;
    }

    public static final void LIZIZ(C1385810m3c c1385810m3c, EventJsonBuilder eventJsonBuilder) {
        eventJsonBuilder.addValuePair("descriptor_source", c1385810m3c.LIZ);
        eventJsonBuilder.addValuePair("descriptor_type", c1385810m3c.LIZIZ);
        eventJsonBuilder.addValuePair("show_exit_dialog_button_num", Integer.valueOf(c1385810m3c.LIZJ));
        eventJsonBuilder.addValuePair("show_exit_dialog_button_title_list", c1385810m3c.LIZLLL);
    }

    public static final void LIZ(CreationData creationData, EventJsonBuilder eventJsonBuilder) {
        String str;
        eventJsonBuilder.addValuePair("creation_id", creationData.getEditContextModel().getCreationId());
        eventJsonBuilder.addValuePair("shoot_way", creationData.getEditReportModel().getShootWay());
        eventJsonBuilder.addValuePair("content_type", creationData.getEditReportModel().getContentType());
        eventJsonBuilder.addValuePair("content_source", creationData.getEditReportModel().getContentSource());
        eventJsonBuilder.addValuePair("shoot_mode", Integer.valueOf(creationData.getEditContextModel().getShootMode()));
        String str2 = "0";
        if (creationData.fromDraft()) {
            str = ProfileManager.VERSION;
        } else if (!creationData.fromDraft()) {
            str = "0";
        } else {
            str = GeckoXAdapter.INVALID_BUCKET_ID;
        }
        eventJsonBuilder.addValuePair("is_from_draft", str);
        if (creationData.realFromDraft()) {
            str2 = ProfileManager.VERSION;
        } else if (creationData.realFromDraft()) {
            str2 = GeckoXAdapter.INVALID_BUCKET_ID;
        }
        eventJsonBuilder.addValuePair("is_real_from_draft", str2);
        eventJsonBuilder.addValuePair("tab_name", CreationReviewerExtKt.LJLJJL(creationData));
    }
}
