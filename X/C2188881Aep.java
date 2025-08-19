package X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.TouchDelegate;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.apibean.SongListInfo;
import com.ss.android.ugc.aweme.apibean.SongListOwnerInfo;
import com.ss.android.ugc.aweme.apibean.SongListPermission;
import com.ss.android.ugc.aweme.common.adapter.BaseAdapter;
import com.ss.android.ugc.aweme.dsp.common.api.bean.dsp.CopyrightStatus;
import com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil;
import com.ss.android.ugc.aweme.dsp.playlist.detail.MusicPlaylistDetailHeadHolder;
import com.ss.android.ugc.aweme.dsp.playlist.detail.MusicPlaylistDetailItemType;
import com.ss.android.ugc.aweme.dsp.playlist.detail.MusicPlaylistHeadBeanWrapper;
import com.ss.android.ugc.aweme.dsp.playlist.detail.MusicPlaylistWrapper;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.music.ui.CheckableImageView;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.settings.PlaylistVideoPublishingSettingsStruct;
import com.ss.android.ugc.aweme.utils.DebounceOnClickListener;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.1Aep, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2188881Aep extends BaseAdapter<MusicPlaylistWrapper> {
    public boolean A;
    public final InterfaceC2188931Aeu x;
    public RecyclerView y;
    public int z;

    public C2188881Aep(InterfaceC2188931Aeu interaction) {
        Intrinsics.checkNotNullParameter(interaction, "interaction");
        this.x = interaction;
        this.z = -1;
    }

    @Override // X.AbstractC1334170kiK, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onAttachedToRecyclerView(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onAttachedToRecyclerView(recyclerView);
        this.y = recyclerView;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onDetachedFromRecyclerView(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onDetachedFromRecyclerView(recyclerView);
        this.y = null;
    }

    public final void LLLLZLLIL(int i) {
        int i2 = this.z;
        this.z = i;
        if (i2 == i) {
            if (i != -1) {
                notifyItemChanged(i2);
            }
        } else {
            if (i2 != -1) {
                notifyItemChanged(i2);
            }
            int i3 = this.z;
            if (i3 == -1) {
                return;
            }
            notifyItemChanged(i3);
        }
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final int getBasicItemViewType(int i) {
        MusicPlaylistWrapper musicPlaylistWrapper;
        MusicPlaylistDetailItemType itemType;
        List<T> list = this.mItems;
        if (list != 0 && (musicPlaylistWrapper = (MusicPlaylistWrapper) list.get(i)) != null && (itemType = musicPlaylistWrapper.getItemType()) != null) {
            return itemType.getValue();
        }
        return MusicPlaylistDetailItemType.ITEM_MUSIC.getValue();
    }

    public final int LLLLZIL(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        List<T> mItems = this.mItems;
        Intrinsics.checkNotNullExpressionValue(mItems, "mItems");
        int i = 0;
        for (T t2 : mItems) {
            if (t2.getData() instanceof C2194581Ao1) {
                Object data = t2.getData();
                Intrinsics.checkNotNull(data, "null cannot be cast to non-null type com.ss.android.ugc.aweme.player.queue.IDataSource");
                if (Intrinsics.areEqual(((C2194581Ao1) data).getId(), id)) {
                    return i;
                }
            }
            i++;
        }
        return -1;
    }

    public final void LLLLZLL(long j) {
        RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition;
        int i;
        RecyclerView recyclerView = this.y;
        int i2 = 0;
        if (recyclerView != null) {
            viewHolderFindViewHolderForAdapterPosition = recyclerView.findViewHolderForAdapterPosition(0);
        } else {
            viewHolderFindViewHolderForAdapterPosition = null;
        }
        if (viewHolderFindViewHolderForAdapterPosition instanceof MusicPlaylistDetailHeadHolder) {
            MusicPlaylistDetailHeadHolder musicPlaylistDetailHeadHolder = (MusicPlaylistDetailHeadHolder) viewHolderFindViewHolderForAdapterPosition;
            View view = musicPlaylistDetailHeadHolder.k;
            if (j <= 0) {
                i = 8;
            } else {
                i = 0;
            }
            view.setVisibility(i);
            TextView textView = musicPlaylistDetailHeadHolder.l;
            if (j <= 0) {
                i2 = 8;
            }
            textView.setVisibility(i2);
            StringBuilder sb = StringBuilderCache.get();
            sb.append((char) 65288);
            sb.append(j);
            sb.append((char) 65289);
            musicPlaylistDetailHeadHolder.l.setText(StringBuilderCache.release(sb));
        }
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup viewGroup, int i) throws Throwable {
        Context context;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        Context context2;
        Context context3;
        MusicPlaylistDetailItemType musicPlaylistDetailItemType = MusicPlaylistDetailItemType.ITEM_HEAD;
        if (i == musicPlaylistDetailItemType.getValue()) {
            if (viewGroup != null) {
                context3 = viewGroup.getContext();
            } else {
                context3 = null;
            }
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context3), R.layout.__res_0x7f0d2443, viewGroup, false);
        } else if (i == MusicPlaylistDetailItemType.ITEM_MUSIC.getValue()) {
            if (viewGroup != null) {
                context2 = viewGroup.getContext();
            } else {
                context2 = null;
            }
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context2), R.layout.__res_0x7f0d2446, viewGroup, false);
        } else {
            if (viewGroup != null) {
                context = viewGroup.getContext();
            } else {
                context = null;
            }
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d2443, viewGroup, false);
        }
        if (i == musicPlaylistDetailItemType.getValue()) {
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            return new MusicPlaylistDetailHeadHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        }
        if (i != MusicPlaylistDetailItemType.ITEM_MUSIC.getValue()) {
            return null;
        }
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new C2188891Aeq(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final void onBindBasicViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        boolean z;
        SongListPermission permission;
        SongListInfo playlistInfo;
        MusicPlaylistWrapper musicPlaylistWrapper;
        String secUid;
        String nickname;
        int i2;
        SongListPermission permission2;
        int i3;
        int i4;
        int i5 = 8;
        MusicPlaylistWrapper musicWrapper = null;
        if (viewHolder instanceof MusicPlaylistDetailHeadHolder) {
            final MusicPlaylistDetailHeadHolder musicPlaylistDetailHeadHolder = (MusicPlaylistDetailHeadHolder) viewHolder;
            List<T> list = this.mItems;
            if (list != 0) {
                musicPlaylistWrapper = (MusicPlaylistWrapper) list.get(i);
            } else {
                musicPlaylistWrapper = null;
            }
            Intrinsics.checkNotNull(musicPlaylistWrapper, "null cannot be cast to non-null type com.ss.android.ugc.aweme.dsp.playlist.detail.MusicPlaylistHeadBeanWrapper");
            MusicPlaylistHeadBeanWrapper playlistDetailInfo = (MusicPlaylistHeadBeanWrapper) musicPlaylistWrapper;
            InterfaceC2188931Aeu interaction = this.x;
            musicPlaylistDetailHeadHolder.getClass();
            Intrinsics.checkNotNullParameter(playlistDetailInfo, "playlistDetailInfo");
            Intrinsics.checkNotNullParameter(interaction, "interaction");
            if (playlistDetailInfo.getData() instanceof SongListInfo) {
                musicPlaylistDetailHeadHolder.f9612m = interaction;
                Object data = playlistDetailInfo.getData();
                Intrinsics.checkNotNull(data, "null cannot be cast to non-null type com.ss.android.ugc.aweme.apibean.SongListInfo");
                final SongListInfo songListInfo = (SongListInfo) data;
                String curSecUserId = AccountProxyService.userService().getCurSecUserId();
                SongListOwnerInfo ownerInfo = songListInfo.getOwnerInfo();
                if (ownerInfo != null) {
                    secUid = ownerInfo.getSecUid();
                } else {
                    secUid = null;
                }
                boolean zAreEqual = Intrinsics.areEqual(curSecUserId, secUid);
                musicPlaylistDetailHeadHolder.h2(songListInfo);
                musicPlaylistDetailHeadHolder.k2(songListInfo);
                musicPlaylistDetailHeadHolder.i2(songListInfo);
                TextView textView = musicPlaylistDetailHeadHolder.h;
                SongListOwnerInfo ownerInfo2 = songListInfo.getOwnerInfo();
                if (ownerInfo2 != null) {
                    nickname = ownerInfo2.getNickname();
                } else {
                    nickname = null;
                }
                textView.setText(nickname);
                musicPlaylistDetailHeadHolder.o2(songListInfo.getCollectedCount());
                LinearLayout linearLayout = musicPlaylistDetailHeadHolder.n;
                if (linearLayout != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout, new DebounceOnClickListener() { // from class: X.1Aes
                        @Override // com.ss.android.ugc.aweme.utils.DebounceOnClickListener
                        public final void doClick(View view) throws Resources.NotFoundException {
                            Context context;
                            if (!AccountProxyService.userService().isLogin()) {
                                LinearLayout linearLayout2 = musicPlaylistDetailHeadHolder.n;
                                if (linearLayout2 != null) {
                                    context = linearLayout2.getContext();
                                } else {
                                    context = null;
                                }
                                final MusicPlaylistDetailHeadHolder musicPlaylistDetailHeadHolder2 = musicPlaylistDetailHeadHolder;
                                final SongListInfo songListInfo2 = songListInfo;
                                AccountProxyService.showLogin(context, "playlist_detail", "favourite_playlist", null, new AccountProxyService.OnLoginCallback() { // from class: X.1Af0
                                    @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                                    public final /* synthetic */ void onResultCancelled(Bundle bundle) {
                                        AccountProxyService.OnLoginCallback.CC.$default$onResultCancelled(this, bundle);
                                    }

                                    @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                                    public final void onResultOK() throws Resources.NotFoundException {
                                        musicPlaylistDetailHeadHolder2.l2(songListInfo2, true);
                                    }
                                });
                            } else {
                                musicPlaylistDetailHeadHolder.l2(songListInfo, false);
                            }
                            musicPlaylistDetailHeadHolder.getClass();
                            C559490LqC.LIZIZ(30L);
                        }
                    });
                }
                CheckableImageView checkableImageView = musicPlaylistDetailHeadHolder.p;
                if (checkableImageView != null) {
                    if (songListInfo.isCollected()) {
                        i4 = R.drawable.__res_0x7f084238;
                    } else {
                        i4 = R.drawable.__res_0x7f08456a;
                    }
                    checkableImageView.setImageResource(i4);
                }
                DmtTextView dmtTextView = musicPlaylistDetailHeadHolder.q;
                if (dmtTextView != null) {
                    Resources resources = musicPlaylistDetailHeadHolder.itemView.getContext().getResources();
                    if (songListInfo.isCollected()) {
                        i3 = R.string.__res_0x7f1156ed;
                    } else {
                        i3 = R.string.__res_0x7f1156e9;
                    }
                    dmtTextView.setText(resources.getString(i3));
                }
                if (zAreEqual || ((permission2 = songListInfo.getPermission()) != null && !permission2.getCollectEnable())) {
                    musicPlaylistDetailHeadHolder.n.setAlpha(0.34f);
                    musicPlaylistDetailHeadHolder.n.setEnabled(false);
                } else {
                    musicPlaylistDetailHeadHolder.n.setAlpha(1.0f);
                    musicPlaylistDetailHeadHolder.n.setEnabled(true);
                }
                songListInfo.isCollected();
                long songCount = songListInfo.getSongCount();
                View view = musicPlaylistDetailHeadHolder.k;
                if (songCount <= 0) {
                    i2 = 8;
                } else {
                    i2 = 0;
                }
                view.setVisibility(i2);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(musicPlaylistDetailHeadHolder.k, new DebounceOnClickListener() { // from class: X.1Af4
                    @Override // com.ss.android.ugc.aweme.utils.DebounceOnClickListener
                    public final void doClick(View view2) {
                        InterfaceC2188931Aeu interfaceC2188931Aeu = musicPlaylistDetailHeadHolder.f9612m;
                        if (interfaceC2188931Aeu != null) {
                            interfaceC2188931Aeu.mE();
                        }
                    }
                });
                TextView textView2 = musicPlaylistDetailHeadHolder.l;
                if (songCount > 0) {
                    i5 = 0;
                }
                textView2.setVisibility(i5);
                StringBuilder sb = StringBuilderCache.get();
                sb.append((char) 65288);
                sb.append(songCount);
                sb.append((char) 65289);
                musicPlaylistDetailHeadHolder.l.setText(StringBuilderCache.release(sb));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(musicPlaylistDetailHeadHolder.h, musicPlaylistDetailHeadHolder.r);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(musicPlaylistDetailHeadHolder.i, musicPlaylistDetailHeadHolder.r);
                musicPlaylistDetailHeadHolder.j2(songListInfo, zAreEqual);
                LinearLayout linearLayout2 = musicPlaylistDetailHeadHolder.o;
                if (linearLayout2 != null && linearLayout2.getVisibility() == 0 && !playlistDetailInfo.getShootingButtonShownLogged()) {
                    playlistDetailInfo.setShootingButtonShownLogged(true);
                    PlaylistVideoPublishingSettingsStruct playlistVideoPublishingSettingsStruct = C2199431Avq.LIZ;
                    String strLIZ = C2199431Avq.LIZ(songListInfo);
                    String id = songListInfo.getId();
                    if (id == null) {
                        id = "";
                    }
                    if (strLIZ.length() == 0) {
                        strLIZ = "available";
                    }
                    MusicLoggerUtil.LJJLIIIJJI(id, strLIZ, null, null, null);
                }
                final ViewGroup mExpandContainer = musicPlaylistDetailHeadHolder.e;
                Intrinsics.checkNotNullExpressionValue(mExpandContainer, "mExpandContainer");
                Object parent = mExpandContainer.getParent();
                Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.View");
                final View view2 = (View) parent;
                TimonTransmit.android_view_View_post(view2, new Runnable() { // from class: X.045U
                    public CallbackRunnable _d_p;
                    public final /* synthetic */ int b = 30;

                    @Override // java.lang.Runnable
                    public final void run() {
                        Rect rect = new Rect();
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getHitRect(mExpandContainer, rect);
                        int i6 = rect.left;
                        int i7 = this.b;
                        rect.left = i6 - i7;
                        rect.top -= i7;
                        rect.right += i7;
                        rect.bottom += i7;
                        view2.setTouchDelegate(new TouchDelegate(rect, mExpandContainer));
                    }
                });
                return;
            }
            return;
        }
        if (!(viewHolder instanceof C2188891Aeq)) {
            return;
        }
        final C2188891Aeq c2188891Aeq = (C2188891Aeq) viewHolder;
        List<T> list2 = this.mItems;
        if (list2 != 0) {
            musicWrapper = (MusicPlaylistWrapper) list2.get(i);
        }
        Intrinsics.checkNotNull(musicWrapper, "null cannot be cast to non-null type com.ss.android.ugc.aweme.dsp.playlist.detail.MusicPlaylistSongBeanWrapper");
        final InterfaceC2188931Aeu interfaceC2188931Aeu = this.x;
        int i6 = this.z;
        boolean z2 = this.A;
        c2188891Aeq.getClass();
        Intrinsics.checkNotNullParameter(musicWrapper, "musicWrapper");
        if (!(musicWrapper.getData() instanceof C2194521Anv)) {
            return;
        }
        c2188891Aeq.itemView.setAlpha(1.0f);
        Object data2 = musicWrapper.getData();
        Intrinsics.checkNotNull(data2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.dsp.playerservice.datasource.MDDataSource");
        final C2194521Anv c2194521Anv = (C2194521Anv) data2;
        CopyrightStatus copyrightStatus = c2194521Anv.LJIJ;
        if (copyrightStatus != null && copyrightStatus.canPlay()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            if (C2193281Alv.LIZ(c2194521Anv)) {
                c2188891Aeq.c.setText(c2194521Anv.LJIIJJI);
                c2188891Aeq.c.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(c2188891Aeq.itemView.getContext(), R.color.TextPrimary));
                int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(c2188891Aeq.itemView.getContext(), R.color.__res_0x7f060198);
                c2188891Aeq.d.setTextColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
                c2188891Aeq.e.setTextColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
                c2188891Aeq.h2(c2194521Anv);
                c2188891Aeq.k2(c2194521Anv);
                c2188891Aeq.i2(c2194521Anv);
                c2188891Aeq.j2(i, i6, z2);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c2188891Aeq.itemView, new DebounceOnClickListener() { // from class: X.1Af2
                    @Override // com.ss.android.ugc.aweme.utils.DebounceOnClickListener
                    public final void doClick(View view3) {
                        InterfaceC2188931Aeu interfaceC2188931Aeu2 = interfaceC2188931Aeu;
                        if (interfaceC2188931Aeu2 != null) {
                            interfaceC2188931Aeu2.D3(c2194521Anv);
                        }
                    }
                });
            } else {
                final boolean zLIZ = C2188241Adn.LIZ(c2194521Anv);
                c2188891Aeq.c.setText(c2194521Anv.LJIIJJI);
                if (zLIZ || (interfaceC2188931Aeu != null && (playlistInfo = interfaceC2188931Aeu.getPlaylistInfo()) != null && playlistInfo.getCategory() == 4)) {
                    c2188891Aeq.c.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(c2188891Aeq.itemView.getContext(), R.color.TextPrimary));
                    int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(c2188891Aeq.itemView.getContext(), R.color.__res_0x7f060198);
                    c2188891Aeq.d.setTextColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22);
                    c2188891Aeq.e.setTextColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22);
                } else {
                    int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor23 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(c2188891Aeq.itemView.getContext(), R.color.__res_0x7f060187);
                    c2188891Aeq.c.setTextColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor23);
                    c2188891Aeq.d.setTextColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor23);
                    c2188891Aeq.e.setTextColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor23);
                }
                c2188891Aeq.h2(c2194521Anv);
                c2188891Aeq.k2(c2194521Anv);
                c2188891Aeq.i2(c2194521Anv);
                c2188891Aeq.j2(i, i6, z2);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c2188891Aeq.itemView, new DebounceOnClickListener() { // from class: X.1Aew
                    @Override // com.ss.android.ugc.aweme.utils.DebounceOnClickListener
                    public final void doClick(View view3) {
                        InterfaceC2188931Aeu interfaceC2188931Aeu2;
                        SongListInfo playlistInfo2;
                        if (zLIZ || ((interfaceC2188931Aeu2 = interfaceC2188931Aeu) != null && (playlistInfo2 = interfaceC2188931Aeu2.getPlaylistInfo()) != null && playlistInfo2.getCategory() == 4)) {
                            InterfaceC2188931Aeu interfaceC2188931Aeu3 = interfaceC2188931Aeu;
                            if (interfaceC2188931Aeu3 != null) {
                                interfaceC2188931Aeu3.D3(c2194521Anv);
                                return;
                            }
                            return;
                        }
                        InterfaceC2188931Aeu interfaceC2188931Aeu4 = interfaceC2188931Aeu;
                        if (interfaceC2188931Aeu4 == null) {
                            return;
                        }
                        interfaceC2188931Aeu4.a(c2194521Anv);
                    }
                });
            }
        } else if (C2193281Alv.LIZIZ(c2194521Anv)) {
            c2188891Aeq.itemView.setAlpha(0.34f);
            c2188891Aeq.c.setText(c2194521Anv.LJIIJJI);
            c2188891Aeq.c.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(c2188891Aeq.itemView.getContext(), R.color.TextPrimary));
            int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor24 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(c2188891Aeq.itemView.getContext(), R.color.__res_0x7f060198);
            c2188891Aeq.d.setTextColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor24);
            c2188891Aeq.e.setTextColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor24);
            c2188891Aeq.h2(c2194521Anv);
            c2188891Aeq.k2(c2194521Anv);
            c2188891Aeq.i2(c2194521Anv);
            c2188891Aeq.j2(i, i6, z2);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c2188891Aeq.itemView, new DebounceOnClickListener() { // from class: X.1Aey
                @Override // com.ss.android.ugc.aweme.utils.DebounceOnClickListener
                public final void doClick(View view3) {
                    C2188891Aeq c2188891Aeq2 = c2188891Aeq;
                    C2194521Anv c2194521Anv2 = c2194521Anv;
                    c2188891Aeq2.getClass();
                    if (C2188891Aeq.l2(c2194521Anv2)) {
                        InterfaceC2188931Aeu interfaceC2188931Aeu2 = interfaceC2188931Aeu;
                        if (interfaceC2188931Aeu2 != null) {
                            interfaceC2188931Aeu2.xk(c2194521Anv);
                            return;
                        }
                        return;
                    }
                    InterfaceC2188931Aeu interfaceC2188931Aeu3 = interfaceC2188931Aeu;
                    if (interfaceC2188931Aeu3 == null) {
                        return;
                    }
                    interfaceC2188931Aeu3.P2(c2194521Anv);
                }
            });
        } else {
            Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
            c2188891Aeq.c.setText(applicationContext.getString(R.string.__res_0x7f116085));
            c2188891Aeq.b.setVisibility(0);
            c2188891Aeq.a.setVisibility(4);
            c2188891Aeq.d.setText(applicationContext.getString(R.string.__res_0x7f116084));
            c2188891Aeq.e.setVisibility(8);
            c2188891Aeq.f.setVisibility(8);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c2188891Aeq.itemView, new DebounceOnClickListener() { // from class: X.1Aez
                @Override // com.ss.android.ugc.aweme.utils.DebounceOnClickListener
                public final void doClick(View view3) {
                    C2188891Aeq c2188891Aeq2 = c2188891Aeq;
                    C2194521Anv c2194521Anv2 = c2194521Anv;
                    c2188891Aeq2.getClass();
                    if (C2188891Aeq.l2(c2194521Anv2)) {
                        InterfaceC2188931Aeu interfaceC2188931Aeu2 = interfaceC2188931Aeu;
                        if (interfaceC2188931Aeu2 != null) {
                            interfaceC2188931Aeu2.xk(c2194521Anv);
                            return;
                        }
                        return;
                    }
                    InterfaceC2188931Aeu interfaceC2188931Aeu3 = interfaceC2188931Aeu;
                    if (interfaceC2188931Aeu3 == null) {
                        return;
                    }
                    interfaceC2188931Aeu3.a(c2194521Anv);
                }
            });
        }
        if (interfaceC2188931Aeu == null) {
            return;
        }
        SongListInfo playlistInfo2 = interfaceC2188931Aeu.getPlaylistInfo();
        if (playlistInfo2 != null && (permission = playlistInfo2.getPermission()) != null && permission.getEditSongEnable()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(c2188891Aeq.itemView, new View.OnLongClickListener() { // from class: X.052S
                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view3) {
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        return LIZ(this, view3);
                    }
                    OperateMonitor.onLongClick(view3, C052S.class.getName());
                    return LIZ(this, view3);
                }

                public static boolean LIZ(C052S c052s, View view3) {
                    String simpleName;
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ2 = v2.LIZ();
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append(System.currentTimeMillis());
                            sb2.append(",3,");
                            sb2.append(c052s.toString());
                            sb2.append(',');
                            if (view3 == null) {
                                simpleName = null;
                            } else {
                                simpleName = view3.getClass().getSimpleName();
                            }
                            sb2.append(simpleName);
                            sb2.append(',');
                            sb2.append(strLIZ2);
                            C0XNL.LIZJ.LIZ(sb2.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ds.pla6.de.MusicPlaylistDetailSongHolder$bindData$1", "com_ss_android_ugc_aweme_dsp_playlist_detail_MusicPlaylistDetailSongHolder$bindData$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    interfaceC2188931Aeu.R1(c2194521Anv);
                    if (Boolean.TRUE != null) {
                        return true;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                }
            });
            if (interfaceC2188931Aeu == null) {
                return;
            }
        }
        interfaceC2188931Aeu.TU(c2194521Anv);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i, List<Object> payloads) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        if ((holder instanceof C2188891Aeq) && payloads.size() == 1) {
            String strValueOf = String.valueOf(payloads.get(0));
            int iHashCode = strValueOf.hashCode();
            if (iHashCode != -973344130) {
                if (iHashCode != -973102992) {
                    if (iHashCode == -101730246 && strValueOf.equals("refresh_lottie_pause")) {
                        LottieAnimationView lottieAnimationView = ((C2188891Aeq) holder).f;
                        if (lottieAnimationView.getVisibility() != 0) {
                            lottieAnimationView.setVisibility(0);
                        }
                        lottieAnimationView.pauseAnimation();
                        return;
                    }
                } else if (strValueOf.equals("refresh_lottie_play")) {
                    LottieAnimationView lottieAnimationView2 = ((C2188891Aeq) holder).f;
                    if (lottieAnimationView2.getVisibility() != 0) {
                        lottieAnimationView2.setVisibility(0);
                    }
                    lottieAnimationView2.resumeAnimation();
                    return;
                }
            } else if (strValueOf.equals("refresh_lottie_hide")) {
                ((C2188891Aeq) holder).f.setVisibility(8);
                return;
            }
            onBindViewHolder(holder, i);
            return;
        }
        onBindViewHolder(holder, i);
    }
}
