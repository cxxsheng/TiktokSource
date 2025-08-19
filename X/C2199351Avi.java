package X;

import Y.ACListenerS16S0200000_2;
import android.content.res.Resources;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.miniluna.idl.media.Track;
import com.ss.android.ugc.aweme.music.MusicServiceV2Impl;
import com.ss.android.ugc.aweme.music.adapter.OriginMusicAdapter;
import com.ss.android.ugc.aweme.music.adapter.OriginMusicClipsInfo;
import com.ss.android.ugc.aweme.music.adapter.OriginMusicDivideInfo;
import com.ss.android.ugc.aweme.music.luna.viewholder.LunaOriginMusicTitleInfo;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.music.model.PerformanceInfoList;
import com.ss.android.ugc.aweme.musicdsp.FoldMusicInfo;
import com.ss.android.ugc.aweme.musicdsp.MDMediaStruct;
import com.ss.android.ugc.aweme.profile.util.ProfileLargeFontModeUtil;
import com.ss.android.ugc.aweme.profile.util.extensions.UtilityKotlinExtentionsKt;
import com.ss.android.ugc.aweme.shortvideo.model.MusicModel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Avi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2199351Avi extends OriginMusicAdapter {
    public final C058B B;
    public C1758780vlB C;

    public final void LLLZIIL() {
        int i;
        Iterator<Object> it = this.y.iterator();
        int i2 = 0;
        int i3 = 0;
        while (true) {
            i = -1;
            if (!it.hasNext()) {
                break;
            }
            if (it.next() instanceof C1758780vlB) {
                if (i3 != -1) {
                    C1758780vlB c1758780vlB = this.C;
                    if (c1758780vlB != null) {
                        this.y.set(i3, c1758780vlB);
                        notifyItemChanged(i3);
                        return;
                    } else {
                        this.y.remove(i3);
                        notifyItemRemoved(i3);
                        return;
                    }
                }
            } else {
                i3++;
            }
        }
        Iterator<Object> it2 = this.y.iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            if (Intrinsics.areEqual(it2.next(), (Object) 8)) {
                i = i2;
                break;
            }
            i2++;
        }
        C1758780vlB c1758780vlB2 = this.C;
        if (c1758780vlB2 == null) {
            return;
        }
        this.y.add(i, c1758780vlB2);
        notifyItemInserted(i);
    }

    @Override // com.ss.android.ugc.aweme.music.adapter.OriginMusicAdapter
    public final C2199591Aw6 LLLLZLL(final View itemView, final InterfaceC1350070l7y interaction) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(interaction, "interaction");
        return new C2199591Aw6(itemView, interaction) { // from class: X.1Avo
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(itemView, interaction);
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                Intrinsics.checkNotNullParameter(interaction, "interaction");
            }

            @Override // X.C2199591Aw6
            public final String j2(long j, MusicModel musicModel) {
                int userCount;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(super.j2(j, musicModel));
                sb.append(" · ");
                String strRelease = StringBuilderCache.release(sb);
                StringBuilder sb2 = StringBuilderCache.get();
                if (!l2()) {
                    strRelease = "";
                }
                sb2.append(strRelease);
                if (musicModel != null) {
                    userCount = musicModel.getUserCount();
                } else {
                    userCount = 0;
                }
                sb2.append(C1HGI.LIZIZ(userCount));
                sb2.append("人使用");
                return StringBuilderCache.release(sb2);
            }

            @Override // X.C2199591Aw6
            public final void h2(MusicModel musicModel, boolean z, boolean z2, MDMediaStruct mDMediaStruct) throws Resources.NotFoundException {
                String authorName;
                Music music;
                Music music2;
                super.h2(musicModel, z, z2, mDMediaStruct);
                String authorName2 = null;
                if (musicModel != null && (music2 = musicModel.getMusic()) != null) {
                    authorName = music2.getAuthorName();
                } else {
                    authorName = null;
                }
                if (!TextUtils.isEmpty(authorName)) {
                    if (musicModel != null && (music = musicModel.getMusic()) != null) {
                        authorName2 = music.getAuthorName();
                    }
                } else {
                    authorName2 = "";
                }
                i2(authorName2, z2);
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.music.adapter.OriginMusicAdapter
    public final void LLLLLZ(Object obj, RecyclerView.ViewHolder holder) {
        DmtStatusView dmtStatusView;
        Intrinsics.checkNotNullParameter(holder, "holder");
        if ((holder instanceof C1359110lMY) && (obj instanceof C1758780vlB)) {
            C1758780vlB lunaMoreStatus = (C1758780vlB) obj;
            holder.getClass();
            Intrinsics.checkNotNullParameter(lunaMoreStatus, "lunaMoreStatus");
            View view = holder.itemView;
            if (view instanceof DmtStatusView) {
                dmtStatusView = (DmtStatusView) view;
            } else {
                dmtStatusView = null;
            }
            if (lunaMoreStatus.LIZ) {
                if (dmtStatusView != null) {
                    dmtStatusView.showLoading();
                    return;
                }
                return;
            } else if (lunaMoreStatus.LIZIZ) {
                if (dmtStatusView == null) {
                    return;
                }
                dmtStatusView.showError();
                return;
            } else {
                if (dmtStatusView == null) {
                    return;
                }
                dmtStatusView.showEmpty();
                return;
            }
        }
        if (holder instanceof C105E) {
            if (Intrinsics.areEqual(obj, (Object) 8)) {
                ((C105E) holder).h2(new LunaOriginMusicTitleInfo("片段", ""));
                return;
            } else {
                ((C105E) holder).h2(new LunaOriginMusicTitleInfo(C1900440zRf.LJFF(R.string.__res_0x7f116fb3), C1900440zRf.LJFF(R.string.__res_0x7f116fb2)));
                return;
            }
        }
        if (!(holder instanceof C2198191Atq) || !(obj instanceof Track)) {
            return;
        }
        ((C2198181Atp) holder).h2((Track) obj);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2199351Avi(C058B lunaAdapterInteraction, InterfaceC1350070l7y interaction, int i) {
        super(interaction, i);
        Intrinsics.checkNotNullParameter(lunaAdapterInteraction, "lunaAdapterInteraction");
        Intrinsics.checkNotNullParameter(interaction, "interaction");
        this.B = lunaAdapterInteraction;
    }

    @Override // com.ss.android.ugc.aweme.music.adapter.OriginMusicAdapter
    public final RecyclerView.ViewHolder LLLLLZIL(int i, LayoutInflater layoutInflater, ViewGroup parent) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(layoutInflater, "layoutInflater");
        switch (i) {
            case 6:
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflater, R.layout.__res_0x7f0d2be0, parent, false);
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                return new C105E(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            case 7:
                final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflater, R.layout.__res_0x7f0d2b1d, parent, false);
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
                final C058B c058b = this.B;
                return new C2198181Atp(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, c058b) { // from class: X.1Atq
                    @Override // X.C2198181Atp, X.InterfaceC2199311Ave
                    public final void H(Track track) {
                        Intrinsics.checkNotNullParameter(track, "track");
                        k2(track);
                    }

                    @Override // X.C2198181Atp
                    public final void i2(Track track) {
                        Intrinsics.checkNotNullParameter(track, "track");
                        super.i2(track);
                        k2(track);
                        DuxTextView duxTextView = this.e;
                        if (duxTextView != null) {
                            duxTextView.setText(track.getAllArtistName("\u200b, "));
                        }
                    }

                    public final void k2(Track track) {
                        Long lValueOf = Long.valueOf(track.getDuration());
                        if (lValueOf.longValue() > 0) {
                            long jLongValue = lValueOf.longValue();
                            DuxTextView duxTextView = this.f;
                            if (duxTextView != null) {
                                duxTextView.setVisibility(0);
                            }
                            DuxTextView duxTextView2 = this.f;
                            if (duxTextView2 != null) {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append(MusicServiceV2Impl.LIZJ().LJJI(jLongValue));
                                sb.append(" · ");
                                sb.append(C1HGI.LIZIZ(track.getCountCollected()));
                                sb.append("人喜欢");
                                duxTextView2.setText(StringBuilderCache.release(sb));
                                return;
                            }
                            return;
                        }
                        DuxTextView duxTextView3 = this.f;
                        if (duxTextView3 == null) {
                            return;
                        }
                        duxTextView3.setVisibility(8);
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, c058b);
                        Intrinsics.checkNotNullParameter(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, "itemView");
                        Intrinsics.checkNotNullParameter(c058b, "interaction");
                    }
                };
            case 8:
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflater, R.layout.__res_0x7f0d2be0, parent, false);
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3);
                return new C105E(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3);
            case 9:
                final DmtStatusView dmtStatusView = new DmtStatusView(parent.getContext());
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(dmtStatusView, new RecyclerView.LayoutParams(-1, (int) UtilityKotlinExtentionsKt.getDp(34)));
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflater, R.layout.__res_0x7f0d2bde, null, false);
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4, new ACListenerS16S0200000_2(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4, this, 1222));
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4, R.id.jb1);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                    ProfileLargeFontModeUtil.LIZ.getClass();
                    ProfileLargeFontModeUtil.LJJ(ProfileLargeFontModeUtil.LJIILJJIL(), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflater, R.layout.__res_0x7f0d2bde, null, false);
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate5);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate5, new ACListenerS16S0200000_2(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate5, this, 1223));
                TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate5, R.id.tv_title);
                if (textView != null) {
                    textView.setText("加载失败，点击重试");
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate5, R.id.iv_icon);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(8);
                }
                DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(parent.getContext());
                builderCreateDefaultBuilder.setEmptyView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4);
                builderCreateDefaultBuilder.setErrorView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate5);
                dmtStatusView.setBuilder(builderCreateDefaultBuilder);
                return new RecyclerView.ViewHolder(dmtStatusView) { // from class: X.0lMY
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(dmtStatusView);
                        Intrinsics.checkNotNullParameter(dmtStatusView, "itemView");
                    }
                };
            default:
                return null;
        }
    }

    @Override // com.ss.android.ugc.aweme.music.adapter.OriginMusicAdapter
    public final void LLLLZLLLI(PerformanceInfoList performanceInfoList, List<MDMediaStruct> mediaStructList, String type, boolean z, List<Track> list, Boolean bool) {
        List<MDMediaStruct> subMusics;
        Intrinsics.checkNotNullParameter(mediaStructList, "mediaStructList");
        Intrinsics.checkNotNullParameter(type, "type");
        this.y.clear();
        LLLZI();
        if (performanceInfoList != null && performanceInfoList.isValid()) {
            this.y.add(performanceInfoList);
        }
        if (list != null) {
            if (!list.isEmpty()) {
                this.y.add(6);
                this.y.addAll(list);
                C1758780vlB c1758780vlB = this.C;
                if (c1758780vlB != null) {
                    this.y.add(c1758780vlB);
                }
            }
            this.y.add(8);
        }
        if (mediaStructList.isEmpty() && Intrinsics.areEqual(bool, Boolean.FALSE)) {
            this.y.remove((Object) 8);
        }
        for (MDMediaStruct mDMediaStruct : mediaStructList) {
            this.y.add(mDMediaStruct);
            FoldMusicInfo foldMusicInfo = mDMediaStruct.getFoldMusicInfo();
            if (foldMusicInfo != null && (subMusics = foldMusicInfo.getSubMusics()) != null) {
                this.y.add(new OriginMusicClipsInfo(mDMediaStruct, subMusics.size()));
                FoldMusicInfo foldMusicInfo2 = mDMediaStruct.getFoldMusicInfo();
                if (foldMusicInfo2 != null && foldMusicInfo2.isExpend()) {
                    ArrayList<Object> arrayList = this.y;
                    Boolean bool2 = Boolean.TRUE;
                    arrayList.add(new OriginMusicDivideInfo(null, bool2));
                    this.y.addAll(subMusics);
                    this.y.add(new OriginMusicDivideInfo(null, bool2));
                }
            }
        }
        notifyDataSetChanged();
        if (z) {
            C1349360l6p.LIZ();
            C1349350l6o.LJIIJJI(type);
        }
    }
}
