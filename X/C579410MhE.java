package X;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.im.core.model.Message;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.utils.report.ImAbNewReportV2Experiment;
import com.ss.android.ugc.aweme.im.sdk.utils.report.ImAbNewReportV3Experiment;
import com.ss.android.ugc.aweme.im.sdk.utils.report.biz.EnterPersonalDetailEvent;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MhE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C579410MhE extends RecyclerView.ViewHolder {
    public static final /* synthetic */ int a = 0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C579410MhE(View view) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
    }

    public static void h2(C1707080uPn c1707080uPn, View view) {
        if (C1373505Ja.LIZIZ(view, 500L)) {
            IMLog.i("DmLikePanel", "DmLikePanel double click");
            return;
        }
        String uid = c1707080uPn.LIZ.getUid();
        Message message = c1707080uPn.LIZLLL;
        String strLIZ = null;
        if (ImAbNewReportV3Experiment.LIZ()) {
            Gson gson = C1743770vMy.LIZ;
            String str = c1707080uPn.LIZJ;
            SessionInfo sessionInfoLJJIJ = C1854550yFe.LJJIJ(str);
            if (sessionInfoLJJIJ != null) {
                strLIZ = C574780MZl.LIZ(sessionInfoLJJIJ);
            }
            C1743770vMy.LIZJ(new C1743780vMz(uid, str, null, null, strLIZ, 58));
        } else {
            Gson gson2 = C1743770vMy.LIZ;
            C1743770vMy.LJ(uid, c1707080uPn.LIZJ, null, 12);
        }
        if (ImAbNewReportV2Experiment.LIZ() && message != null && uid != null) {
            EnterPersonalDetailEvent enterPersonalDetailEvent = new EnterPersonalDetailEvent(uid);
            enterPersonalDetailEvent.LJIIIIZZ(message, "click_emoji_list_head");
            enterPersonalDetailEvent.report();
            return;
        }
        new C1854550yFe().LJIILIIL(uid, "chat_message_like", "click_head");
    }
}
