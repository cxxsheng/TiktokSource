package X;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.discover.alading.ScrollToOpenLayout;
import com.ss.android.ugc.aweme.entertainment.mob.context.EnterData;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.PlayletCardStruct;
import com.ss.android.ugc.aweme.playlet.mob.PlayletCenterSourceHolder;
import com.ss.android.ugc.aweme.playlet.model.PlayletVideoParam;
import com.ss.android.ugc.aweme.playlet.service.PlayletServiceProvider;
import com.ss.ugc.aweme.SeriesStatsStruct;
import com.ss.ugc.aweme.SeriesStructV2;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uBy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1698510uBy extends RecyclerView.ViewHolder implements InterfaceC1298904vw {
    public final Context a;
    public final String b;
    public final String c;
    public final RemoteImageView d;
    public final DmtTextView e;
    public final DmtTextView f;
    public final LinearLayout g;
    public final DmtTextView h;
    public final RecyclerView i;
    public final ScrollToOpenLayout j;
    public final LinearLayout k;
    public final DmtTextView l;

    /* renamed from: m, reason: collision with root package name */
    public final ConstraintLayout f3655m;
    public final DuxTextView n;
    public final View o;
    public final RemoteImageView p;
    public final DuxTextView q;
    public final DuxTextView r;
    public PlayletCardStruct s;

    /* renamed from: t, reason: collision with root package name */
    public Aweme f3656t;
    public boolean u;
    public boolean v;
    public int w;
    public final List<String> x;

    public final String h2(PlayletCardStruct playletCardStruct) {
        String aid;
        String str;
        SeriesStatsStruct seriesStatsStruct;
        long jLongValue;
        Long l;
        List<Aweme> awemeList = playletCardStruct.getAwemeList();
        if (awemeList == null) {
            aid = "";
        } else {
            aid = "";
            for (Aweme aweme : awemeList) {
                SeriesStructV2 seriesStructV2 = aweme.seriesInfo;
                if (seriesStructV2 != null && (seriesStatsStruct = seriesStructV2.stats) != null) {
                    long j = seriesStatsStruct.currentEpisode;
                    SeriesStructV2 info = playletCardStruct.getInfo();
                    if (info != null && (l = info.watchedEpisode) != null) {
                        jLongValue = l.longValue();
                    } else {
                        jLongValue = 0;
                    }
                    if (j == jLongValue + 1) {
                        aid = aweme.getAid();
                        if (aid == null) {
                            aid = "";
                        }
                        this.u = true;
                    }
                }
            }
        }
        if (TextUtils.isEmpty(aid)) {
            SeriesStructV2 info2 = playletCardStruct.getInfo();
            if (info2 == null || (str = info2.watchedItem) == null) {
                return "";
            }
            return str;
        }
        return aid;
    }

    @Override // X.InterfaceC1298904vw
    public final void LLLLLLZ(Aweme data) {
        String aid;
        SeriesStatsStruct seriesStatsStruct;
        Intrinsics.checkNotNullParameter(data, "data");
        String seriesId = data.getSeriesId();
        String aid2 = data.getAid();
        if (aid2 == null) {
            aid2 = "";
        }
        j2(seriesId, aid2, "video_card");
        PlayletVideoParam playletVideoParam = new PlayletVideoParam();
        playletVideoParam.setPlayletInfo(data.seriesInfo);
        playletVideoParam.setTabName("playlet_tab");
        playletVideoParam.setPreviousPage("others_homepage");
        playletVideoParam.setFeedGroupIdForPlayletVideo(data.getAid());
        playletVideoParam.setUserId(this.b);
        playletVideoParam.setShowDialogPlayletList(false);
        playletVideoParam.setEntrance("personal_detail_playlet_tab");
        Aweme aweme = this.f3656t;
        if (aweme == null || (aid = aweme.getPlayletFromGroupId()) == null) {
            Aweme aweme2 = this.f3656t;
            if (aweme2 != null) {
                aid = aweme2.getAid();
            } else {
                aid = null;
            }
        }
        playletVideoParam.setSeriesFromGroupId(aid);
        playletVideoParam.setEnterData(new EnterData("others_homepage", "playlet_tab", null, null, null, null, null, null, null, null));
        SeriesStructV2 seriesStructV2 = data.seriesInfo;
        if (seriesStructV2 != null && (seriesStatsStruct = seriesStructV2.stats) != null) {
            playletVideoParam.setSeriesAwemeIndex(Long.valueOf(seriesStatsStruct.currentEpisode).longValue());
        }
        PlayletCenterSourceHolder.INSTANCE.updateEntrance("personal_detail_playlet_tab");
        PlayletServiceProvider.INSTANCE.activity().startVideoPlayActivity(this.a, playletVideoParam, data.getAid());
    }

    public final void j2(String str, String str2, String str3) {
        if (str3 == null) {
            return;
        }
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("enter_from", "profile_playlet_tab");
        eventMapBuilder.appendParam("enter_method", str3);
        String str4 = "";
        if (str == null) {
            str = "";
        }
        eventMapBuilder.appendParam("playlet_id", str);
        eventMapBuilder.appendParam("group_id", str2);
        String str5 = this.b;
        if (str5 != null) {
            str4 = str5;
        }
        eventMapBuilder.appendParam("to_user_id", str4);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("click_play_playlet", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.playlet.profiletab.viewholder.PlayletTabCardViewHolder", "com.ss.android.ugc.aweme.playlet.profiletab.viewholder.PlayletTabCardViewHolder", "reportClickPlay", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00be  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void i2(com.ss.android.ugc.aweme.feed.model.PlayletCardStruct r18, java.lang.String r19, java.lang.String r20) {
        /*
            r17 = this;
            com.ss.ugc.aweme.SeriesStructV2 r0 = r18.getInfo()
            r1 = 0
            if (r0 == 0) goto Lc2
            java.lang.String r0 = r0.seriesId
        L9:
            r4 = r20
            r2 = r19
            r3 = r17
            r3.j2(r0, r2, r4)
            com.ss.ugc.aweme.SeriesStructV2 r0 = r18.getInfo()
            if (r0 == 0) goto L33
            com.ss.ugc.aweme.SeriesStatsStruct r8 = r0.stats
            if (r8 == 0) goto L33
            boolean r0 = r3.u
            if (r0 == 0) goto Lae
            com.ss.ugc.aweme.SeriesStructV2 r0 = r18.getInfo()
            if (r0 == 0) goto Lbe
            java.lang.Long r0 = r0.watchedEpisode
            if (r0 == 0) goto Lbe
            long r6 = r0.longValue()
            r4 = 1
            long r6 = r6 + r4
        L31:
            r8.currentEpisode = r6
        L33:
            com.ss.android.ugc.aweme.playlet.model.PlayletVideoParam r4 = new com.ss.android.ugc.aweme.playlet.model.PlayletVideoParam
            r4.<init>()
            com.ss.ugc.aweme.SeriesStructV2 r0 = r18.getInfo()
            r4.setPlayletInfo(r0)
            java.lang.String r0 = "playlet_tab"
            r4.setTabName(r0)
            java.lang.String r0 = "others_homepage"
            r4.setPreviousPage(r0)
            r4.setFeedGroupIdForPlayletVideo(r2)
            r0 = 0
            r4.setShowDialogPlayletList(r0)
            java.lang.String r0 = r3.b
            r4.setUserId(r0)
            java.lang.String r5 = "personal_detail_playlet_tab"
            r4.setEntrance(r5)
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r3.f3656t
            if (r0 == 0) goto La5
            java.lang.String r0 = r0.getPlayletFromGroupId()
            if (r0 == 0) goto La5
            r1 = r0
        L65:
            r4.setSeriesFromGroupId(r1)
            com.ss.android.ugc.aweme.entertainment.mob.context.EnterData r6 = new com.ss.android.ugc.aweme.entertainment.mob.context.EnterData
            java.lang.String r7 = "others_homepage"
            java.lang.String r8 = "playlet_tab"
            r9 = 0
            r10 = r9
            r11 = r9
            r12 = r9
            r13 = r9
            r14 = r9
            r15 = r9
            r16 = r9
            r6.<init>(r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
            r4.setEnterData(r6)
            com.ss.ugc.aweme.SeriesStructV2 r0 = r18.getInfo()
            if (r0 == 0) goto L94
            com.ss.ugc.aweme.SeriesStatsStruct r0 = r0.stats
            if (r0 == 0) goto L94
            long r0 = r0.currentEpisode
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            long r0 = r0.longValue()
            r4.setSeriesAwemeIndex(r0)
        L94:
            com.ss.android.ugc.aweme.playlet.mob.PlayletCenterSourceHolder r0 = com.ss.android.ugc.aweme.playlet.mob.PlayletCenterSourceHolder.INSTANCE
            r0.updateEntrance(r5)
            com.ss.android.ugc.aweme.playlet.service.PlayletServiceProvider r0 = com.ss.android.ugc.aweme.playlet.service.PlayletServiceProvider.INSTANCE
            com.ss.android.ugc.aweme.playlet.service.IPlayletActivityStartService r1 = r0.activity()
            android.content.Context r0 = r3.a
            r1.startVideoPlayActivity(r0, r4, r2)
            return
        La5:
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r3.f3656t
            if (r0 == 0) goto L65
            java.lang.String r1 = r0.getAid()
            goto L65
        Lae:
            com.ss.ugc.aweme.SeriesStructV2 r0 = r18.getInfo()
            if (r0 == 0) goto Lbe
            java.lang.Long r0 = r0.watchedEpisode
            if (r0 == 0) goto Lbe
            long r6 = r0.longValue()
            goto L31
        Lbe:
            r6 = 0
            goto L31
        Lc2:
            r0 = r1
            goto L9
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1698510uBy.i2(com.ss.android.ugc.aweme.feed.model.PlayletCardStruct, java.lang.String, java.lang.String):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1698510uBy(Context mContext, String str, String eventType, View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        this.a = mContext;
        this.b = str;
        this.c = eventType;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.tn__res_0x7f0a815a);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.d = (RemoteImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.tpg);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.e = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._3vv_res_0x7f0ac1cf);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.f = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.cde);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.g = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.cdd);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.h = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.tol);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.i = (RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.wy__res_0x7f0a9619);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
        this.j = (ScrollToOpenLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.rj5);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, "findViewById(...)");
        this.k = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._0ae_res_0x7f0aab74);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9, "findViewById(...)");
        this.l = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.uv4);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10, "findViewById(...)");
        this.f3655m = (ConstraintLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.tox);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11, "findViewById(...)");
        this.n = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.rkl);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12, "findViewById(...)");
        this.o = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.rkn);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13, "findViewById(...)");
        this.p = (RemoteImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById14 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.rkq);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById14, "findViewById(...)");
        this.q = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById14;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById15 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.rko);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById15, "findViewById(...)");
        this.r = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById15;
        this.x = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"homepage_hot", "homepage_follow", "homepage_fresh", "homepage_familiar"});
    }
}
