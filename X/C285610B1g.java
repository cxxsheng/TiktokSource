package X;

import Y.ACListenerS19S0200000_6;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.feed.FeedItem;
import com.bytedance.android.live.base.model.follow.ScheduledLiveItem;
import com.bytedance.android.live.core.utils.ImageUtil;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.room.IRoomService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.announcement.IMiddlewareAnnouncementService;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS302S0000000_6;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0B1g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C285610B1g extends C0BF6<FeedItem> {
    public final HSImageView c;
    public final TextView d;
    public final TextView e;
    public final Lazy f;
    public FeedItem g;

    @Override // X.C0BF6
    public final void onViewAttachedToWindow() {
        ScheduledLiveItem scheduledLiveItem;
        String enterFromMerge;
        C0B36 liveOntologyRecord;
        this.a = true;
        FeedItem feedItem = this.g;
        if (feedItem != null && (scheduledLiveItem = feedItem.scheduledLive) != null) {
            ILiveService liveService = TTLiveService.getLiveService();
            if (liveService == null || (liveOntologyRecord = liveService.getLiveOntologyRecord()) == null || (enterFromMerge = liveOntologyRecord.getEnterFromMerge()) == null) {
                enterFromMerge = "drawer_null";
            }
            String uidStr = scheduledLiveItem.getUidStr();
            Intrinsics.checkNotNullExpressionValue(uidStr, "getUidStr(...)");
            HashMap map = new HashMap();
            uidStr.toString();
            map.put("anchor_id", uidStr);
            map.put("drawer_page", enterFromMerge);
            map.put("enter_from_merge", "drawer_follow");
            map.put("enter_method", "drawer_cover");
            C2359291HGy.LIZLLL().sendLog("livesdk_list_show", map, new Object[0]);
        }
    }

    public static void j2(ScheduledLiveItem scheduledLiveItem) {
        if (scheduledLiveItem == null) {
            return;
        }
        String secUid = scheduledLiveItem.secUid;
        Intrinsics.checkNotNullExpressionValue(secUid, "secUid");
        if (TextUtils.isEmpty(secUid)) {
            secUid = scheduledLiveItem.getUidStr();
            secUid.toString();
        }
        HashMap map = new HashMap();
        if (!TextUtils.isEmpty(secUid)) {
            map.put("sec_user_id", secUid);
        }
        ((IRoomService) ServiceManager.LJIIJ(IRoomService.class)).actionHandler().showUserProfile(scheduledLiveItem.getUidStr(), null, map);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C285610B1g(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.iv_avatar);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.c = (HSImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._3pz_res_0x7f0ac0e0);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.d = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._3o__res_0x7f0ac0c2);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.e = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        Intrinsics.checkNotNullExpressionValue(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._3o__res_0x7f0ac0c3), "findViewById(...)");
        this.f = LazyKt__LazyJVMKt.lazy(AFLambdaS302S0000000_6.get$arr$(234));
    }

    @Override // X.C0BF6
    public final void bind(FeedItem feedItem, int i) {
        ScheduledLiveItem scheduledLiveItem;
        FeedItem feedItem2 = feedItem;
        this.g = feedItem2;
        if (feedItem2 != null && (scheduledLiveItem = feedItem2.scheduledLive) != null) {
            this.d.setText(scheduledLiveItem.nickName);
            StringBuilder sb = new StringBuilder();
            String str = scheduledLiveItem.scheduledText;
            if (str != null && str.length() != 0) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(scheduledLiveItem.scheduledText);
                sb2.append('\n');
                sb.append(StringBuilderCache.release(sb2));
            }
            String str2 = scheduledLiveItem.announcementContent;
            if (str2 != null && str2.length() != 0) {
                sb.append(scheduledLiveItem.announcementContent);
                ((IMiddlewareAnnouncementService) this.f.getValue()).logAnnouncementShow("more_anchor_list", "more_anchor_list");
            }
            this.e.setText(sb);
            ImageUtil.LJIIL(this.c, scheduledLiveItem.avatar);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.itemView, new ACListenerS19S0200000_6(feedItem2, this, 37));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.c, new ACListenerS19S0200000_6(feedItem2, this, 38));
    }
}
