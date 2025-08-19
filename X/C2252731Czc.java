package X;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdkapi.depend.model.live.episode.Episode;
import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeHighLight;
import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeVideo;
import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeVideoModelContainer;
import com.bytedance.android.livesdkapi.depend.model.live.episode.ReplayPaidInfo;
import com.bytedance.android.livesdkapi.depend.model.live.episode.ShowGeneralInfo;
import com.bytedance.android.livesdkapi.depend.model.live.episode.main.IMainEpisode;
import com.bytedance.android.livesdkapi.depend.model.live.matchroom.EpisodeBasicInfo;
import com.bytedance.android.livesdkapi.depend.model.live.matchroom.main.IMainEpisodeBasicInfo;
import com.bytedance.android.livesdkapi.depend.model.live.pay.TicketData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.lottie.LottieAnimationView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.livetab.LiveTabViewModel;
import com.ss.android.ugc.aweme.profile.model.ProfileTabItem;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.DebounceOnClickListener;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Locale;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Czc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2252731Czc extends AbstractC2252701CzZ<C2252761Czf> {
    public final LiveTabViewModel b;
    public final SmartImageView c;
    public final DuxTextView d;
    public final ViewGroup e;
    public final LottieAnimationView f;
    public final DuxTextView g;
    public final DuxTextView h;
    public final DuxTextView i;
    public final ViewGroup j;
    public final DuxImageView k;
    public final DuxTextView l;

    /* renamed from: m, reason: collision with root package name */
    public final SimpleDateFormat f4681m;
    public final GradientDrawable n;
    public C2252761Czf o;
    public Episode p;
    public C2252811Czk q;
    public boolean r;
    public boolean s;

    public final String i2(long j) {
        long j2 = 60;
        long j3 = j / j2;
        long j4 = j3 / j2;
        long j5 = j3 % j2;
        if (j5 == 0) {
            return "";
        }
        if (0 == j4) {
            String string = this.itemView.getContext().getString(R.string.__res_0x7f11530a);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String str = String.format(string, Arrays.copyOf(new Object[]{Long.valueOf(j5)}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return str;
        }
        String string2 = this.itemView.getContext().getString(R.string.__res_0x7f115309);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        String str2 = String.format(string2, Arrays.copyOf(new Object[]{Long.valueOf(j4), Long.valueOf(j5)}, 2));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        return str2;
    }

    public final C937490aOW k2(Episode episode) {
        String str;
        String str2;
        String nameEn;
        String uid;
        EpisodeVideoModelContainer episodeVideoModelContainer;
        Context context = this.itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        C937490aOW c937490aOW = new C937490aOW(context, episode.getId());
        c937490aOW.LIZJ = 25;
        c937490aOW.LIZLLL = episode.getPlayVideoModel();
        EpisodeVideo episodeVideo = episode.video;
        if (episodeVideo != null && (episodeVideoModelContainer = episodeVideo.playInfo) != null) {
            str = episodeVideoModelContainer.json;
        } else {
            str = null;
        }
        c937490aOW.LIZLLL = str;
        Bundle bundle = new Bundle();
        if (this.b.l) {
            str2 = "personal_homepage";
        } else {
            str2 = "others_homepage";
        }
        bundle.putString("enter_from_merge", str2);
        ProfileTabItem profileTabItem = this.b.e;
        if (profileTabItem == null || (nameEn = profileTabItem.getNameEn()) == null) {
            nameEn = "live_tab";
        }
        bundle.putString("enter_method", nameEn);
        bundle.putString("previous_page", this.b.j);
        bundle.putInt("live.intent.extra.vs.room.type", 2);
        User user = this.b.k;
        if (user == null || (uid = user.getUid()) == null) {
            uid = "";
        }
        bundle.putString("live.intent.extra.VS_FROM_OTHERS_HOMEPAGE_UID", uid);
        c937490aOW.LJI = bundle;
        return c937490aOW;
    }

    @Override // X.AbstractC2252701CzZ
    public final void h2(boolean z) {
        String str;
        String nameEn;
        String strLIZ;
        String string;
        String requestId;
        String string2;
        String str2;
        String str3;
        String strLIZ2;
        String strLIZ3;
        String string3;
        IMainEpisode iMainEpisode;
        ReplayPaidInfo replayPaidInfo;
        TicketData ticketData;
        String ticketCategoryLogStr;
        IMainEpisode iMainEpisode2;
        ReplayPaidInfo replayPaidInfo2;
        TicketData ticketData2;
        IMainEpisode iMainEpisode3;
        ReplayPaidInfo replayPaidInfo3;
        ShowGeneralInfo showGeneralInfo;
        Boolean boolIsCommerceReplay;
        EpisodeBasicInfo episodeBasicInfo;
        IMainEpisodeBasicInfo iMainEpisodeBasicInfo;
        Boolean boolIsUgc;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onItemViewDisplayChanged(");
        sb.append(z);
        sb.append(", ");
        sb.append(this.a);
        sb.append(')');
        C2124908Ea.LIZ(this, StringBuilderCache.release(sb));
        if (z) {
            LiveTabViewModel liveTabViewModel = this.b;
            ProfileTabItem profileTabItem = liveTabViewModel.e;
            Episode episode = this.p;
            Pair[] pairArr = new Pair[18];
            if (liveTabViewModel.l) {
                str = "personal_homepage";
            } else {
                str = "others_homepage";
            }
            boolean z2 = false;
            pairArr[0] = TuplesKt.to("enter_from_merge", str);
            if (profileTabItem == null || (nameEn = profileTabItem.getNameEn()) == null) {
                nameEn = "live_tab";
            }
            pairArr[1] = TuplesKt.to("enter_method", nameEn);
            String str4 = "";
            if (episode == null) {
                strLIZ = "";
            } else {
                strLIZ = C1708206fl.LIZ(episode);
            }
            pairArr[2] = TuplesKt.to("anchor_id", strLIZ);
            if (episode == null || (string = Long.valueOf(episode.roomId).toString()) == null) {
                string = "";
            }
            pairArr[3] = TuplesKt.to("room_id", string);
            pairArr[4] = TuplesKt.to("action_type", "click");
            if (episode == null || (requestId = episode.getRequestId()) == null) {
                requestId = "";
            }
            pairArr[5] = TuplesKt.to("request_id", requestId);
            if (episode == null || (string2 = Long.valueOf(episode.getIdExt()).toString()) == null) {
                string2 = "";
            }
            pairArr[6] = TuplesKt.to("vs_episode_id", string2);
            if (episode == null || (str2 = episode.itemId) == null) {
                str2 = "";
            }
            pairArr[7] = TuplesKt.to("vs_ep_group_id", str2);
            if (episode == null || (str3 = episode.seasonId) == null) {
                str3 = "";
            }
            pairArr[8] = TuplesKt.to("vs_season_id", str3);
            pairArr[9] = TuplesKt.to("vs_episode_stage", "replay");
            pairArr[10] = TuplesKt.to("vs_screen_type", "portrait");
            if (episode != null && episode.style == 2) {
                z2 = true;
            }
            pairArr[11] = TuplesKt.to("vs_is_portrait_content", C427220GiL.LIZ(z2));
            pairArr[12] = TuplesKt.to("is_vs", ProfileManager.VERSION);
            String strLIZ4 = "0";
            if (episode == null || (episodeBasicInfo = episode.episodeBasicInfo) == null || (iMainEpisodeBasicInfo = (IMainEpisodeBasicInfo) episodeBasicInfo.castToOrNull(IMainEpisodeBasicInfo.class)) == null || (boolIsUgc = iMainEpisodeBasicInfo.isUgc()) == null) {
                strLIZ2 = "0";
            } else {
                strLIZ2 = C427220GiL.LIZ(boolIsUgc.booleanValue());
            }
            pairArr[13] = TuplesKt.to("is_live_streaming", strLIZ2);
            if (episode == null || (showGeneralInfo = episode.showGeneralInfo) == null || (boolIsCommerceReplay = showGeneralInfo.isCommerceReplay()) == null) {
                strLIZ3 = "0";
            } else {
                strLIZ3 = C427220GiL.LIZ(boolIsCommerceReplay.booleanValue());
            }
            pairArr[14] = TuplesKt.to("is_ecom", strLIZ3);
            if (episode != null && (iMainEpisode3 = (IMainEpisode) episode.castToOrNull(IMainEpisode.class)) != null && (replayPaidInfo3 = iMainEpisode3.getReplayPaidInfo()) != null) {
                strLIZ4 = C427220GiL.LIZ(replayPaidInfo3.isPaidEpisode());
            }
            pairArr[15] = TuplesKt.to("is_paidlive", strLIZ4);
            if (episode == null || (iMainEpisode2 = (IMainEpisode) episode.castToOrNull(IMainEpisode.class)) == null || (replayPaidInfo2 = iMainEpisode2.getReplayPaidInfo()) == null || (ticketData2 = replayPaidInfo2.getTicketData()) == null || (string3 = Long.valueOf(ticketData2.ticketId).toString()) == null) {
                string3 = "";
            }
            pairArr[16] = TuplesKt.to("ticket_id", string3);
            if (episode != null && (iMainEpisode = (IMainEpisode) episode.castToOrNull(IMainEpisode.class)) != null && (replayPaidInfo = iMainEpisode.getReplayPaidInfo()) != null && (ticketData = replayPaidInfo.getTicketData()) != null && (ticketCategoryLogStr = ticketData.getTicketCategoryLogStr()) != null) {
                str4 = ticketCategoryLogStr;
            }
            pairArr[17] = TuplesKt.to("ticket_type", str4);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_replay_video_show", MapsKt__MapsKt.hashMapOf(pairArr), "com.ss.android.ugc.aweme.livetab.uitls.LiveTabLogger", "com.ss.android.ugc.aweme.livetab.uitls.LiveTabLogger", "logReplayShow", "(Lcom/ss/android/ugc/aweme/profile/model/ProfileTabItem;Lcom/bytedance/android/livesdkapi/depend/model/live/episode/Episode;Z)V", "0");
        }
    }

    public final Bundle j2(Episode episode, boolean z) {
        long jLIZIZ;
        Bundle bundle = new Bundle();
        long j = -1;
        if (z) {
            if (this.s) {
                EpisodeHighLight episodeHighLight = episode.highlights.get(0);
                if (episodeHighLight != null) {
                    j = episodeHighLight.location;
                }
                bundle.putLong("live.intent.extra.VS_START_HIGHLIGHT_POSITION", j);
            } else if (this.r) {
                C2252811Czk c2252811Czk = this.q;
                if (c2252811Czk != null) {
                    long jLIZIZ2 = c2252811Czk.LIZIZ();
                    C2252761Czf c2252761Czf = this.o;
                    if (c2252761Czf != null) {
                        jLIZIZ = c2252761Czf.LIZIZ();
                    } else {
                        jLIZIZ = 0;
                    }
                    j = jLIZIZ2 - jLIZIZ;
                }
                bundle.putLong("live.intent.extra.VS_START_HIGHLIGHT_POSITION", j);
                return bundle;
            }
        }
        return bundle;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2252731Czc(LiveTabViewModel tabViewModel, View itemView) {
        super(tabViewModel, itemView);
        Intrinsics.checkNotNullParameter(tabViewModel, "tabViewModel");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.b = tabViewModel;
        this.c = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.cover);
        this.d = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.k78);
        this.e = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.k7k);
        this.f = (LottieAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.ksf);
        this.g = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.title);
        this.h = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.time);
        this.i = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.count);
        ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.kni);
        this.j = viewGroup;
        this.k = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.knn);
        this.l = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.ky5);
        this.f4681m = new SimpleDateFormat("MM月dd日 HH:mm", Locale.getDefault());
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(ContextCompat.getColorStateList(itemView.getContext(), R.color.__res_0x7f061212));
        gradientDrawable.setCornerRadius(UIUtils.dip2Px(itemView.getContext(), 2.0f));
        this.n = gradientDrawable;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(itemView, new DebounceOnClickListener() { // from class: X.1Czd
            @Override // com.ss.android.ugc.aweme.utils.DebounceOnClickListener
            public final void doClick(View view) {
                C2252731Czc c2252731Czc = this.a;
                Episode episode = c2252731Czc.p;
                if (episode != null) {
                    LiveOuterService.LLLLLLIL().LJJLIL();
                    C620150ODy.LIZ.LJI(c2252731Czc.k2(episode), c2252731Czc.j2(episode, false));
                }
            }
        });
        if (viewGroup != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewGroup, new DebounceOnClickListener() { // from class: X.1Cze
                @Override // com.ss.android.ugc.aweme.utils.DebounceOnClickListener
                public final void doClick(View view) {
                    C2252731Czc c2252731Czc = this.a;
                    Episode episode = c2252731Czc.p;
                    if (episode != null) {
                        LiveOuterService.LLLLLLIL().LJJLIL();
                        C620150ODy.LIZ.LJI(c2252731Czc.k2(episode), c2252731Czc.j2(episode, true));
                    }
                }
            });
        }
    }
}
