package X;

import Y.ACListenerS40S0100000_2;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.visual_speech.quick.VisualSpeechPresenterParent;
import com.ss.android.ugc.aweme.kiwi.util.AsyncQuery;
import com.ss.android.ugc.aweme.metrics.EnterPersonalDetailEvent;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.service.RelationService;
import com.ss.android.ugc.aweme.userservice.api.UserNameUtils;
import kotlin.jvm.internal.ALambdaS549S0200000_24;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.19Vg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21591719Vg extends VisualSpeechPresenterParent {
    public final void LJJIJLIJ() {
        Aweme aweme;
        String eventType;
        String authorUid;
        String secUid;
        String aid;
        int enterpriseType;
        Aweme aweme2;
        String eventType2;
        String str;
        User author;
        MutableLiveData<String> mutableLiveData;
        MutableLiveData<Boolean> mutableLiveData2;
        C19VF c19vf = this.i;
        if (c19vf != null && (mutableLiveData2 = c19vf.f4513m) != null) {
            mutableLiveData2.setValue(Boolean.TRUE);
        }
        C19VF c19vf2 = this.i;
        if (c19vf2 != null && (mutableLiveData = c19vf2.o) != null) {
            mutableLiveData.setValue("user_info");
        }
        C19VI c19vi = this.g;
        if (c19vi != null) {
            aweme = c19vi.getAweme();
        } else {
            aweme = null;
        }
        C19VI c19vi2 = this.g;
        String str2 = "";
        if (c19vi2 == null || (eventType = c19vi2.getEventType()) == null) {
            eventType = "";
        }
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(getQContext().context(), "aweme://user/profile/");
        if (aweme == null || (authorUid = aweme.getAuthorUid()) == null) {
            authorUid = "";
        }
        smartRouteBuildRoute.withParam("uid", authorUid);
        if (aweme == null || (author = aweme.getAuthor()) == null || (secUid = author.getSecUid()) == null) {
            secUid = "";
        }
        smartRouteBuildRoute.withParam("sec_user_id", secUid);
        if (aweme == null || (aid = aweme.getAid()) == null) {
            aid = "";
        }
        smartRouteBuildRoute.withParam("video_id", aid);
        smartRouteBuildRoute.withParam("enter_from", eventType);
        int awemeType = 0;
        if (aweme != null) {
            enterpriseType = aweme.getEnterpriseType();
        } else {
            enterpriseType = 0;
        }
        smartRouteBuildRoute.withParam("profile_enterprise_type", enterpriseType);
        if (aweme != null) {
            awemeType = aweme.getAwemeType();
        }
        smartRouteBuildRoute.withParam("extra_aweme_type", awemeType);
        C19VI c19vi3 = this.g;
        if (c19vi3 != null && (str = c19vi3.e) != null) {
            str2 = str;
        }
        smartRouteBuildRoute.withParam("enter_method", str2);
        smartRouteBuildRoute.withParam("last_previous_page", eventType);
        if (RelationService.INSTANCE.isAwemeFamiliar(aweme)) {
            smartRouteBuildRoute.withParam("extra_previous_page_position", "friend_video_mention");
            smartRouteBuildRoute.withParam("extra_follow_from_familiar_path", 3);
        } else {
            smartRouteBuildRoute.withParam("extra_follow_from_familiar_path", 1);
        }
        smartRouteBuildRoute.open();
        C19VI c19vi4 = this.g;
        if (c19vi4 != null && (aweme2 = c19vi4.getAweme()) != null && (eventType2 = c19vi4.getEventType()) != null) {
            EnterPersonalDetailEvent enterPersonalDetailEvent = new EnterPersonalDetailEvent();
            enterPersonalDetailEvent.LJJJJLL(c19vi4.b.getPageType(), aweme2);
            enterPersonalDetailEvent.LIZJ = eventType2;
            enterPersonalDetailEvent.LLIIJI = eventType2;
            enterPersonalDetailEvent.LJJJJIZL(c19vi4.e);
            enterPersonalDetailEvent.LJJJZ = aweme2.getAid();
            enterPersonalDetailEvent.post();
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.visual_speech.quick.VisualSpeechPresenterParent
    public final void LJJIJIIJIL(C19VI panelParams) {
        Aweme aweme;
        User author;
        Aweme aweme2;
        User author2;
        Intrinsics.checkNotNullParameter(panelParams, "panelParams");
        C19VI c19vi = this.g;
        if (c19vi != null && (aweme2 = c19vi.getAweme()) != null && (author2 = aweme2.getAuthor()) != null) {
            getQuery().LJJ(new ALambdaS549S0200000_24(this, C0W3D.LIZ(author2), 77));
        }
        C19VI c19vi2 = this.g;
        if (c19vi2 != null && (aweme = c19vi2.getAweme()) != null && (author = aweme.getAuthor()) != null) {
            String strLIZIZ = UserNameUtils.LIZIZ(author, "");
            AsyncQuery asyncQueryLJIIJ = getQuery().LJIIJ(R.id._3kc_res_0x7f0abffe);
            asyncQueryLJIIJ.LJJIII(strLIZIZ);
            asyncQueryLJIIJ.LJFF(new ACListenerS40S0100000_2(this, 2161));
        }
    }
}
