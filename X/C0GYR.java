package X;

import android.content.Context;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.draft.model.DraftLoadFrom;
import com.ss.android.ugc.aweme.draft.model.DraftSaveFrom;
import com.ss.android.ugc.aweme.services.external.draft.model.DraftQueryFrom;
import com.ss.android.ugc.aweme.services.external.draft.model.RestoreRequest;
import com.ss.android.ugc.aweme.social.camera.text.SocialTextCameraKeva;
import com.ss.android.ugc.aweme.social.camera.text.component.EnterTextOption;
import com.ss.android.ugc.aweme.tools.draft.service2.DraftQueryService;
import com.ss.ugc.aweme.AwemeDraftModel;
import com.ss.ugc.aweme.creative.ReportModel;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GYR, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GYR {
    public static final /* synthetic */ int LIZ = 0;

    public static Pair LIZ() {
        AwemeDraft awemeDraftQueryDraft;
        String strLIZIZ = SocialTextCameraKeva.LIZIZ();
        String strLIZIZ2 = null;
        if (strLIZIZ == null) {
            awemeDraftQueryDraft = null;
        } else {
            C2268221DjV.LIZ().LJJLIIIJL();
            DraftQueryService draftQueryService = C0GGK.LIZJ;
            RestoreRequest restoreRequest = new RestoreRequest();
            restoreRequest.setQueryFrom(DraftQueryFrom.SOCIAL_TEXT);
            awemeDraftQueryDraft = draftQueryService.queryDraft(strLIZIZ, restoreRequest);
        }
        Pair pair = TuplesKt.to(null, EnterTextOption.Direct);
        if (awemeDraftQueryDraft != null && awemeDraftQueryDraft.LJJIJIIJIL() == DraftSaveFrom.SOCIAL_TEXT.getUniqueCode()) {
            C756860Tfl c756860Tfl = C756860Tfl.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("SocialTextCommonUtil checkEnterOption checkEnterOption use draft = ");
            sb.append(awemeDraftQueryDraft.LIZIZ());
            C1G59.LJIILIIL(c756860Tfl, StringBuilderCache.release(sb));
            return TuplesKt.to(awemeDraftQueryDraft, EnterTextOption.Recover_Edit);
        }
        C1G59.LJIILIIL(C756860Tfl.LIZIZ, "SocialTextCommonUtil checkEnterOption fail as draft?.draftSaveFrom");
        if (awemeDraftQueryDraft != null) {
            strLIZIZ2 = awemeDraftQueryDraft.LIZIZ();
        }
        SocialTextCameraKeva.LJFF(strLIZIZ2);
        return pair;
    }

    public static void LIZIZ(Context context, AwemeDraft draft, String str) {
        AwemeDraftModel awemeDraftModelLJJIJ;
        ReportModel report;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(draft, "draft");
        C756860Tfl c756860Tfl = C756860Tfl.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SocialTextCommonUtil enterEditPageByDraft use draft = ");
        sb.append(draft.LIZIZ());
        C1G59.LJIILIIL(c756860Tfl, StringBuilderCache.release(sb));
        if (str != null && (awemeDraftModelLJJIJ = draft.LJJIJ()) != null && (report = awemeDraftModelLJJIJ.getReport()) != null) {
            report.setShootWay(str);
        }
        C2268221DjV.LIZ().LJJLL();
        C0TQ4.LIZ.LIZIZ(context, draft, new DraftLoadFrom(22, true), "enter_from", "enter_method");
    }
}
