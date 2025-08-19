package X;

import Y.ACListenerS61S0100000_24;
import android.view.View;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.infra.utils.LayoutParamsExtKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.closefriends.service.MomentService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.story.NewStoryNewStyleIconType;
import com.ss.android.ugc.aweme.story.NewStoryNewStyleShowMessageText;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* renamed from: X.0e60, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1079770e60 extends C818380Vwn {
    @Override // X.C818380Vwn
    public final boolean U() {
        return C21629519e6.LJIJI(this.videoItemParams.getAweme());
    }

    public final String W() {
        String aid;
        Aweme aweme = this.j;
        if (aweme != null && (aid = aweme.getAid()) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("social_message_icon_");
            sb.append(aid);
            return StringBuilderCache.release(sb);
        }
        return null;
    }

    public final Map<String, String> V() {
        String str;
        FeedParam feedParamLJJ;
        String enterFrom;
        HashMap map = new HashMap();
        String str2 = "";
        if (Intrinsics.areEqual(this.h, "close_friends_moment")) {
            map.put("enter_method", "click_icon");
            map.put("enter_from", "close_friends_moment_reply");
        } else {
            map.put("enter_method", "story_reply");
            String str3 = this.h;
            if (str3 == null) {
                str3 = "";
            }
            map.put("enter_from", str3);
        }
        VideoItemParams videoItemParams = this.videoItemParams;
        if (videoItemParams != null && (feedParamLJJ = videoItemParams.LJJ()) != null && (enterFrom = feedParamLJJ.getEnterFrom()) != null) {
            str2 = enterFrom;
        }
        map.put("moment_enter_from", str2);
        map.put("enter_chat_method", "sidebar_icon");
        map.put("click_place", "sidebar_icon");
        map.put("share_success_right_tip", "see");
        map.put("content_type", C16EO.LJIIIIZZ(this.j));
        Aweme aweme = this.j;
        if (aweme != null && aweme.isSharePost) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        map.put("is_share_to_story", str);
        return map;
    }

    @Subscribe
    public final void onShareSuccess(C1079780e61 shareSuccessEvent) {
        Intrinsics.checkNotNullParameter(shareSuccessEvent, "shareSuccessEvent");
        if (Intrinsics.areEqual(shareSuccessEvent.LIZ, W())) {
            X(this.j);
        }
    }

    public final void X(Aweme aweme) {
        String str;
        if (C21629519e6.LJIJI(aweme)) {
            MomentService momentService = MomentService.INSTANCE;
            if (Intrinsics.areEqual(this.h, "close_friends_moment")) {
                str = "close_friends_moment_reply";
            } else {
                str = this.h;
            }
            String enterFrom = this.videoItemParams.LJJ().getEnterFrom();
            String enterFrom2 = this.videoItemParams.LJJ().getEnterFrom();
            if (enterFrom2 == null) {
                enterFrom2 = this.h;
            }
            momentService.LJIILL(aweme, str, enterFrom, enterFrom2, null, "icon");
        }
    }

    @Override // X.C818380Vwn
    public final void initView(View rootView) {
        boolean z;
        int i;
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        if (NewStoryNewStyleIconType.LIZ() != 0 && NewStoryNewStyleIconType.LIZ() != 3) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            View viewViewNullable = getQuery().find(R.id.qsz).viewNullable();
            if (viewViewNullable != null) {
                LayoutParamsExtKt.setLayoutMarginBottom(viewViewNullable, 0);
            }
            getQuery().find(R.id.qs__res_0x7f0a6f5f).gone();
        }
        String str = (String) NewStoryNewStyleShowMessageText.LIZ.getValue();
        getQuery().find(R.id.qs__res_0x7f0a6f5f).text(str);
        View viewViewNullable2 = getQuery().find(R.id.qsz).viewNullable();
        if (viewViewNullable2 != null) {
            viewViewNullable2.setContentDescription(str);
        }
        View viewViewNullable3 = getQuery().find(R.id.qs__res_0x7f0a6f5f).viewNullable();
        if (viewViewNullable3 != null) {
            viewViewNullable3.setContentDescription(str);
        }
        int iLIZ = NewStoryNewStyleIconType.LIZ();
        if (iLIZ != 1 && iLIZ != 3) {
            i = R.drawable.__res_0x7f085c4f;
        } else {
            i = R.drawable.__res_0x7f085c50;
        }
        getQuery().find(R.id.qsz).image(i);
        getQuery().find(R.id.qta).clickListener(new ACListenerS61S0100000_24(this, 11));
    }
}
