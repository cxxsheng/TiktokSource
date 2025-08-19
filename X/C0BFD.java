package X;

import Y.ACListenerS19S0200000_6;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.feed.FeedItem;
import com.bytedance.android.live.core.utils.ImageUtil;
import com.bytedance.android.livesdk.chatroom.ui.LiveRoundImageView;
import com.bytedance.android.livesdk.feed.drawerfeed.widget.FixedRatioRelativeLayout;
import com.bytedance.android.livesdk.feed.feed.FeedDataKey;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.episode.Episode;
import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeExtraInfo;
import com.ss.android.ugc.aweme.R;
import io.reactivex.subjects.PublishSubject;
import java.util.HashSet;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BFD, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0BFD extends C0BF6<FeedItem> {
    public final LiveRoundImageView c;
    public final TextView d;
    public final TextView e;
    public final FixedRatioRelativeLayout f;
    public final TextView g;
    public final float h;
    public int i;
    public final C0BEW j;
    public Episode k;
    public Room l;

    @Override // X.C0BF6
    public final void bind(FeedItem feedItem, int i) {
        EpisodeExtraInfo episodeExtraInfo;
        FeedItem feedItem2 = feedItem;
        this.f.setRatio(this.h);
        this.i = i + 1;
        this.g.setVisibility(8);
        if (feedItem2 != null) {
            if (feedItem2.type == 15) {
                Room room = feedItem2.getRoom();
                if (room != null && (episodeExtraInfo = room.episodeExtra) != null) {
                    ImageUtil.LJ(this.c, episodeExtraInfo.seasonCoverVertical, 0);
                    this.d.setText(episodeExtraInfo.showName);
                    this.e.setText(episodeExtraInfo.drawSubTitle);
                    this.l = feedItem2.getRoom();
                    if (!TextUtils.isEmpty(episodeExtraInfo.seasonTypeName)) {
                        this.g.setVisibility(0);
                        this.g.setText(episodeExtraInfo.seasonTypeName);
                    }
                }
            } else {
                Episode episode = feedItem2.episode;
                if (episode != null) {
                    ImageUtil.LJ(this.c, episode.seasonCoverVertical, 0);
                    this.d.setText(episode.showName);
                    this.e.setText(episode.drawSubTitle);
                    this.k = feedItem2.episode;
                    if (!TextUtils.isEmpty(episode.seasonTypeName)) {
                        this.g.setVisibility(0);
                        this.g.setText(episode.seasonTypeName);
                    }
                }
            }
            C0BEW c0bew = this.j;
            if (c0bew != null) {
                C1EMZ c1emz = (C1EMZ) c0bew;
                Episode episode2 = feedItem2.episode;
                if (episode2 != null && episode2.getIdExt() != 0) {
                    ((HashSet) c1emz.P).add(Long.valueOf(feedItem2.episode.getIdExt()));
                }
            }
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.f, new ACListenerS19S0200000_6(this, feedItem2, i, 39));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0BFD(View itemView, C0B2W dislikeRepository, InterfaceC2284511ENi feedDataManager, FeedDataKey feedDataKey, InterfaceC2284741EOf feedTabRepository, InterfaceC275120Ajb dataSource, PublishSubject<FeedItem> enterEvent, PublishSubject<Boolean> userVisibility, PublishSubject<Object> resume, PublishSubject<Object> pause, C0BEM feedParams, C0BEW c0bew) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(dislikeRepository, "dislikeRepository");
        Intrinsics.checkNotNullParameter(feedDataManager, "feedDataManager");
        Intrinsics.checkNotNullParameter(feedDataKey, "feedDataKey");
        Intrinsics.checkNotNullParameter(feedTabRepository, "feedTabRepository");
        Intrinsics.checkNotNullParameter(dataSource, "dataSource");
        Intrinsics.checkNotNullParameter(enterEvent, "enterEvent");
        Intrinsics.checkNotNullParameter(userVisibility, "userVisibility");
        Intrinsics.checkNotNullParameter(resume, "resume");
        Intrinsics.checkNotNullParameter(pause, "pause");
        Intrinsics.checkNotNullParameter(feedParams, "feedParams");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.fds);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.c = (LiveRoundImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._441_res_0x7f0ac98c);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.d = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._440_res_0x7f0ac98b);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.e = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._443_res_0x7f0ac98e);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.f = (FixedRatioRelativeLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._3kj_res_0x7f0ac006);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.g = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        this.h = 0.7619048f;
        this.j = c0bew;
    }
}
