package X;

import Y.ACListenerS46S0100000_9;
import Y.ACListenerS56S0100000_19;
import Y.ACListenerS6S0400000_9;
import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.awemeservice.api.IAwemeService;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.common.adapter.BaseAdapter;
import com.ss.android.ugc.aweme.exp.PlayletCoverSize43Experiment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.MoreRelatedInfo;
import com.ss.android.ugc.aweme.feed.model.PlayletCardStruct;
import com.ss.android.ugc.aweme.payment.mix.IMixPaymentTagService;
import com.ss.android.ugc.aweme.payment.trackevent.ContentType;
import com.ss.android.ugc.aweme.playlet.experiment.SeriesTabAutoLandingExperiment;
import com.ss.android.ugc.aweme.playlet.experiment.SeriesTabAutoLandingGlobalExperiment;
import com.ss.android.ugc.aweme.playlet.profiletab.viewholder.PlayletTabListItemViewHolder;
import com.ss.android.ugc.aweme.playlet.profiletab.widget.CenterScrollLinearLayoutManager;
import com.ss.android.ugc.aweme.playlet.setting.PlayletProfileTabLargeFontExp;
import com.ss.android.ugc.aweme.profile.ProfileServiceImpl;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.ugc.aweme.MixChargeStruct;
import com.ss.ugc.aweme.SeriesStatsStruct;
import com.ss.ugc.aweme.SeriesStatusStruct;
import com.ss.ugc.aweme.SeriesStructV2;
import java.util.HashMap;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* renamed from: X.0uBx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1698500uBx extends BaseAdapter<PlayletCardStruct> {
    public Aweme x;
    public final boolean y;
    public final String z;

    @Override // X.AbstractC1334170kiK, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onAttachedToRecyclerView(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onAttachedToRecyclerView(recyclerView);
        EventBusWrapper.register(this);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onDetachedFromRecyclerView(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onDetachedFromRecyclerView(recyclerView);
        EventBusWrapper.unregister(this);
    }

    @Override // X.AbstractC1334170kiK, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewDetachedFromWindow(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewDetachedFromWindow(holder);
    }

    @Subscribe
    public final void onUpdateWatchedEvent(C519640KJj updateInfo) {
        List<T> list;
        String str;
        Intrinsics.checkNotNullParameter(updateInfo, "updateInfo");
        if (updateInfo.LIZIZ > 0 && (list = this.mItems) != 0 && list.size() > 0) {
            int size = this.mItems.size();
            int i = 0;
            if (size >= 0) {
                int i2 = 0;
                while (true) {
                    SeriesStructV2 info = ((PlayletCardStruct) this.mItems.get(i2)).getInfo();
                    if (info != null) {
                        str = info.seriesId;
                    } else {
                        str = null;
                    }
                    if (TextUtils.equals(str, updateInfo.LIZ)) {
                        SeriesStructV2 info2 = ((PlayletCardStruct) this.mItems.get(i2)).getInfo();
                        if (info2 != null) {
                            info2.watchedItem = updateInfo.LIZJ;
                            info2.watchedEpisode = Long.valueOf(updateInfo.LIZIZ);
                        }
                        i = i2;
                    } else if (i2 == size) {
                        break;
                    } else {
                        i2++;
                    }
                }
            }
            notifyItemChanged(i);
        }
    }

    @Override // X.AbstractC1334170kiK, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewAttachedToWindow(RecyclerView.ViewHolder holder) {
        String str;
        SeriesStructV2 info;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewAttachedToWindow(holder);
        if (holder instanceof C1698510uBy) {
            EventMapBuilder eventMapBuilder = new EventMapBuilder();
            eventMapBuilder.appendParam("to_user_id", this.z);
            PlayletCardStruct playletCardStruct = ((C1698510uBy) holder).s;
            if (playletCardStruct == null || (info = playletCardStruct.getInfo()) == null || (str = info.seriesId) == null) {
                str = "";
            }
            eventMapBuilder.appendParam("playlet_id", str);
            eventMapBuilder.appendParam("enter_from", "profile_playlet_tab");
            TrackerAttributionWrapper.mobClickHelperOnEventV3("profile_tab_playlet_show", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.playlet.profiletab.adapter.PlayletTabCardAdapter", "com.ss.android.ugc.aweme.playlet.profiletab.adapter.PlayletTabCardAdapter", "onViewAttachedToWindow", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)V", "0");
        }
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup viewGroup, int i) throws Throwable {
        String str;
        if (viewGroup == null) {
            return null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.__res_0x7f0d283a, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        Context context = viewGroup.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        String str2 = this.z;
        if (this.y) {
            str = "personal_homepage";
        } else {
            str = "others_homepage";
        }
        return new C1698510uBy(context, str2, str, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final void onBindBasicViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        PlayletCardStruct playletCardStruct;
        UrlModel urlModel;
        String str;
        long j;
        long j2;
        long j3;
        String string;
        SeriesStatsStruct seriesStatsStruct;
        SeriesStatsStruct seriesStatsStruct2;
        SeriesStatsStruct seriesStatsStruct3;
        String string2;
        String str2;
        String str3;
        String str4;
        List<Aweme> awemeList;
        String aid;
        String uid;
        Long l;
        long j4;
        String string3;
        SeriesStatsStruct seriesStatsStruct4;
        SeriesStatusStruct seriesStatusStruct;
        int i2;
        List<T> list = this.mItems;
        if (list != 0 && i >= 0 && i < list.size()) {
            playletCardStruct = (PlayletCardStruct) this.mItems.get(i);
        } else {
            playletCardStruct = null;
        }
        Intrinsics.checkNotNull(viewHolder, "null cannot be cast to non-null type com.ss.android.ugc.aweme.playlet.profiletab.viewholder.PlayletTabCardViewHolder");
        final C1698510uBy c1698510uBy = (C1698510uBy) viewHolder;
        if (playletCardStruct != null) {
            Aweme aweme = this.x;
            final boolean z = this.y;
            c1698510uBy.getClass();
            C1697990uB8.LIZIZ(c1698510uBy.e, 15.0f);
            C1697990uB8.LIZIZ(c1698510uBy.f, 12.0f);
            C1697990uB8.LIZIZ(c1698510uBy.h, 14.0f);
            C1697990uB8.LIZIZ(c1698510uBy.l, 10.0f);
            C1697990uB8.LIZIZ(c1698510uBy.n, 9.0f);
            if (((Number) PlayletProfileTabLargeFontExp.LIZ.getValue()).intValue() == 1) {
                C0XZE profileLargeFontModeUtil = ProfileServiceImpl.LIZ().getProfileLargeFontModeUtil();
                RemoteImageView remoteImageView = c1698510uBy.d;
                int i3 = 40;
                if (PlayletCoverSize43Experiment.LIZ()) {
                    i2 = 33;
                } else {
                    i2 = 40;
                }
                if (PlayletCoverSize43Experiment.LIZ()) {
                    i3 = 44;
                }
                profileLargeFontModeUtil.LIZ(i2, i3, remoteImageView);
            }
            if (playletCardStruct.getInfo() != null) {
                c1698510uBy.s = playletCardStruct;
                c1698510uBy.f3656t = aweme;
                RemoteImageView remoteImageView2 = c1698510uBy.d;
                SeriesStructV2 info = playletCardStruct.getInfo();
                if (info != null) {
                    urlModel = info.coverUrl;
                } else {
                    urlModel = null;
                }
                FrescoHelper.LJIIJJI(urlModel, remoteImageView2);
                DmtTextView dmtTextView = c1698510uBy.e;
                SeriesStructV2 info2 = playletCardStruct.getInfo();
                String str5 = "";
                if (info2 == null || (str = info2.seriesName) == null) {
                    str = "";
                }
                dmtTextView.setText(str);
                if (!((Boolean) SeriesTabAutoLandingExperiment.LIZJ.getValue()).booleanValue() && !((Boolean) SeriesTabAutoLandingGlobalExperiment.LIZJ.getValue()).booleanValue()) {
                    SeriesStructV2 info3 = playletCardStruct.getInfo();
                    if (info3 == null || (seriesStatusStruct = info3.status) == null || (string3 = seriesStatusStruct.statusDesc) == null) {
                        Context context = c1698510uBy.a;
                        Object[] objArr = new Object[1];
                        SeriesStructV2 info4 = playletCardStruct.getInfo();
                        if (info4 != null && (seriesStatsStruct4 = info4.stats) != null) {
                            j4 = seriesStatsStruct4.updatedToEpisode;
                        } else {
                            j4 = 0;
                        }
                        objArr[0] = Long.valueOf(j4);
                        string3 = context.getString(R.string.__res_0x7f1167f3, objArr);
                        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                    }
                    c1698510uBy.f.setText(string3);
                } else {
                    SeriesStructV2 info5 = playletCardStruct.getInfo();
                    if (info5 != null && (seriesStatsStruct3 = info5.stats) != null) {
                        j = seriesStatsStruct3.updatedToEpisode;
                    } else {
                        j = 0;
                    }
                    SeriesStructV2 info6 = playletCardStruct.getInfo();
                    if (info6 != null && (seriesStatsStruct2 = info6.stats) != null) {
                        j2 = seriesStatsStruct2.totalEpisode;
                    } else {
                        j2 = 0;
                    }
                    Context context2 = c1698510uBy.a;
                    Object[] objArr2 = new Object[1];
                    SeriesStructV2 info7 = playletCardStruct.getInfo();
                    if (info7 != null && (seriesStatsStruct = info7.stats) != null) {
                        j3 = seriesStatsStruct.playVv;
                    } else {
                        j3 = 0;
                    }
                    objArr2[0] = C06AQ.LIZ(j3);
                    String string4 = context2.getString(R.string.__res_0x7f1167e7, objArr2);
                    Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
                    if (j < j2) {
                        string = c1698510uBy.a.getString(R.string.__res_0x7f1167f4, Long.valueOf(j), Long.valueOf(j2));
                    } else {
                        string = c1698510uBy.a.getString(R.string.__res_0x7f1167f5, Long.valueOf(j));
                    }
                    Intrinsics.checkNotNull(string);
                    DmtTextView dmtTextView2 = c1698510uBy.f;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(string4);
                    sb.append(" · ");
                    sb.append(string);
                    dmtTextView2.setText(StringBuilderCache.release(sb));
                }
                DmtTextView dmtTextView3 = c1698510uBy.h;
                SeriesStructV2 info8 = playletCardStruct.getInfo();
                if (info8 != null && (l = info8.watchedEpisode) != null && l.longValue() > 0) {
                    string2 = c1698510uBy.a.getString(R.string.__res_0x7f1167f6);
                } else {
                    string2 = c1698510uBy.a.getString(R.string.__res_0x7f1167f7);
                }
                dmtTextView3.setText(string2);
                SeriesStructV2 info9 = playletCardStruct.getInfo();
                if (info9 != null) {
                    if (info9.enableUseNewEntData) {
                        IMixPaymentTagService iMixPaymentTagServiceLIZIZ = C1698990uCk.LIZIZ();
                        DuxTextView duxTextView = c1698510uBy.n;
                        User user = info9.author;
                        if (user != null) {
                            user.getUid();
                        }
                        iMixPaymentTagServiceLIZIZ.LJFF(duxTextView, info9);
                    } else {
                        IMixPaymentTagService iMixPaymentTagServiceLIZIZ2 = C1698990uCk.LIZIZ();
                        DuxTextView duxTextView2 = c1698510uBy.n;
                        MixChargeStruct mixChargeStruct = info9.chargeInfo;
                        User user2 = info9.author;
                        if (user2 != null) {
                            uid = user2.getUid();
                        } else {
                            uid = null;
                        }
                        iMixPaymentTagServiceLIZIZ2.LJ(duxTextView2, mixChargeStruct, uid, true);
                    }
                }
                SeriesStructV2 info10 = playletCardStruct.getInfo();
                if (info10 != null) {
                    str2 = info10.seriesId;
                } else {
                    str2 = null;
                }
                Aweme aweme2 = c1698510uBy.f3656t;
                if (aweme2 != null) {
                    Set<String> set = C1695870u7i.LIZ;
                    SeriesStructV2 seriesStructV2 = aweme2.seriesInfo;
                    if (seriesStructV2 == null || (str3 = seriesStructV2.seriesId) == null) {
                        str3 = "";
                    }
                } else {
                    str3 = null;
                }
                if (Intrinsics.areEqual(str2, str3) && (awemeList = playletCardStruct.getAwemeList()) != null) {
                    int size = awemeList.size();
                    for (int i4 = 0; i4 < size; i4++) {
                        String aid2 = awemeList.get(i4).getAid();
                        Aweme aweme3 = c1698510uBy.f3656t;
                        if (aweme3 != null) {
                            aid = aweme3.getAid();
                        } else {
                            aid = null;
                        }
                        if (Intrinsics.areEqual(aid2, aid)) {
                            c1698510uBy.v = true;
                            c1698510uBy.w = i4;
                        }
                    }
                }
                if (c1698510uBy.s != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c1698510uBy.g, new ACListenerS46S0100000_9(c1698510uBy, 62));
                    c1698510uBy.j.setOnScrollToEndListener(new InterfaceC1220630hlC() { // from class: X.0uC0
                        @Override // X.InterfaceC1220630hlC
                        public final void LJII() {
                            C1698510uBy c1698510uBy2 = c1698510uBy;
                            PlayletCardStruct playletCardStruct2 = c1698510uBy2.s;
                            if (playletCardStruct2 != null) {
                                c1698510uBy2.i2(playletCardStruct2, c1698510uBy2.h2(playletCardStruct2), null);
                            }
                        }
                    });
                    c1698510uBy.i.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: X.0uBz
                        public String a = "";

                        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
                        public final void onScrollStateChanged(RecyclerView recyclerView, int i5) {
                            String str6;
                            SeriesStructV2 info11;
                            Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                            super.onScrollStateChanged(recyclerView, i5);
                            if (i5 == 0) {
                                C1698510uBy c1698510uBy2 = c1698510uBy;
                                PlayletCardStruct playletCardStruct2 = c1698510uBy2.s;
                                if (playletCardStruct2 != null && (info11 = playletCardStruct2.getInfo()) != null) {
                                    str6 = info11.seriesId;
                                } else {
                                    str6 = null;
                                }
                                String str7 = this.a;
                                c1698510uBy2.getClass();
                                EventMapBuilder eventMapBuilder = new EventMapBuilder();
                                eventMapBuilder.appendParam("enter_from", "profile_playlet_tab");
                                eventMapBuilder.appendParam("direction", str7);
                                if (str6 == null) {
                                    str6 = "";
                                }
                                eventMapBuilder.appendParam("playlet_id", str6);
                                TrackerAttributionWrapper.mobClickHelperOnEventV3("slide_video_list_playlet", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.playlet.profiletab.viewholder.PlayletTabCardViewHolder", "com.ss.android.ugc.aweme.playlet.profiletab.viewholder.PlayletTabCardViewHolder", "reportSlideVideoList", "(Ljava/lang/String;Ljava/lang/String;)V", "0");
                            }
                        }

                        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
                        public final void onScrolled(RecyclerView recyclerView, int i5, int i6) {
                            String str6;
                            Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                            super.onScrolled(recyclerView, i5, i6);
                            if (i5 < 0) {
                                str6 = "right";
                            } else {
                                str6 = "left";
                            }
                            this.a = str6;
                        }
                    });
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c1698510uBy.f3655m, new ACListenerS56S0100000_19(c1698510uBy, 82));
                }
                c1698510uBy.i.setLayoutManager(new CenterScrollLinearLayoutManager(c1698510uBy.a));
                final Aweme aweme4 = c1698510uBy.f3656t;
                final SeriesStructV2 info11 = playletCardStruct.getInfo();
                final boolean z2 = c1698510uBy.v;
                BaseAdapter<Aweme> baseAdapter = new BaseAdapter<Aweme>(c1698510uBy, aweme4, z, info11, z2) { // from class: X.0u6A
                    public final SeriesStructV2 A;
                    public final boolean B;
                    public final InterfaceC1298904vw x;
                    public final Aweme y;
                    public final boolean z;

                    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
                    public final boolean isShowFooter() {
                        return false;
                    }

                    @Override // X.AbstractC1334170kiK, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
                    public final RecyclerView.ViewHolder onCreateFooterViewHolder(ViewGroup viewGroup) {
                        return null;
                    }

                    @Override // X.AbstractC1334170kiK, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
                    public final int getItemCount() {
                        int size2;
                        List<T> list2 = this.mItems;
                        if (list2 != 0) {
                            size2 = list2.size();
                        } else {
                            size2 = 0;
                        }
                        return Math.min(size2, 8);
                    }

                    @Override // X.AbstractC1334170kiK, androidx.recyclerview.widget.RecyclerView.Adapter
                    public final void onViewAttachedToWindow(RecyclerView.ViewHolder holder) {
                        PlayletTabListItemViewHolder playletTabListItemViewHolder;
                        IAwemeService iAwemeServiceLJIJI;
                        boolean z3;
                        Intrinsics.checkNotNullParameter(holder, "holder");
                        super.onViewAttachedToWindow(holder);
                        String aid3 = null;
                        if ((holder instanceof PlayletTabListItemViewHolder) && (playletTabListItemViewHolder = (PlayletTabListItemViewHolder) holder) != null && (iAwemeServiceLJIJI = AwemeService.LJIJI()) != null) {
                            Aweme aweme5 = playletTabListItemViewHolder.n;
                            if (aweme5 != null) {
                                aid3 = aweme5.getAid();
                            }
                            Aweme awemeById = iAwemeServiceLJIJI.getAwemeById(aid3);
                            if (awemeById != null) {
                                playletTabListItemViewHolder.n = awemeById;
                                if (!C1692520u2J.LIZIZ.LJII(awemeById) && !C1694880u67.LIZ(awemeById)) {
                                    z3 = false;
                                } else {
                                    z3 = true;
                                }
                                if (z3 != playletTabListItemViewHolder.o) {
                                    playletTabListItemViewHolder.h2(awemeById);
                                }
                            }
                        }
                    }

                    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
                    public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup viewGroup, int i5) throws Throwable {
                        if (viewGroup == null) {
                            return null;
                        }
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.__res_0x7f0d2839, viewGroup, false);
                        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
                        Context context3 = viewGroup.getContext();
                        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                        return new PlayletTabListItemViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, context3, this.x, this.A, this.B);
                    }

                    /* JADX WARN: Removed duplicated region for block: B:41:0x00f5  */
                    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final void onBindBasicViewHolder(androidx.recyclerview.widget.RecyclerView.ViewHolder r8, int r9) {
                        /*
                            Method dump skipped, instructions count: 300
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C1694910u6A.onBindBasicViewHolder(androidx.recyclerview.widget.RecyclerView$ViewHolder, int):void");
                    }

                    {
                        Intrinsics.checkNotNullParameter(c1698510uBy, "mListener");
                        this.x = c1698510uBy;
                        this.y = aweme4;
                        this.z = z;
                        this.A = info11;
                        this.B = z2;
                    }
                };
                baseAdapter.setData(playletCardStruct.getAwemeList());
                c1698510uBy.i.setAdapter(baseAdapter);
                c1698510uBy.i.smoothScrollToPosition(c1698510uBy.w);
                if (C0G0D.LIZ(playletCardStruct.getAwemeList()).size() >= 6) {
                    c1698510uBy.k.setVisibility(0);
                    c1698510uBy.j.setEnable(true);
                } else {
                    c1698510uBy.k.setVisibility(8);
                    c1698510uBy.j.setEnable(false);
                }
                MoreRelatedInfo moreRelateInfo = playletCardStruct.getMoreRelateInfo();
                if (moreRelateInfo != null) {
                    ViewExtensionsKt.LJIIIIZZ(c1698510uBy.o);
                    FrescoHelper.LJIIJJI(moreRelateInfo.getIcon(), c1698510uBy.p);
                    c1698510uBy.q.setText(moreRelateInfo.getTitle());
                    c1698510uBy.r.setText(moreRelateInfo.getTag());
                    HashMap map = new HashMap();
                    map.put("ce_content_type", ContentType.SERIES.getValue());
                    SeriesStructV2 info12 = playletCardStruct.getInfo();
                    if (info12 != null && (str4 = info12.seriesId) != null) {
                        str5 = str4;
                    }
                    map.put("ce_content_id", str5);
                    C1697090u9g.LJIILL(c1698510uBy.c, "ce_morevideo_entrance_show", map, playletCardStruct.getInfo(), null, null);
                    View view = c1698510uBy.o;
                    if (view != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS6S0400000_9(c1698510uBy, moreRelateInfo, map, playletCardStruct, 5));
                        return;
                    }
                    return;
                }
                ViewExtensionsKt.makeGone(c1698510uBy.o);
            }
        }
    }

    public C1698500uBx(Aweme aweme, String str, boolean z, String str2) {
        this.x = aweme;
        this.y = z;
        this.z = str;
    }
}
