package X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.view.LayoutInflater;
import android.view.TouchDelegate;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.apibean.SongListInfo;
import com.ss.android.ugc.aweme.apibean.SongListOwnerInfo;
import com.ss.android.ugc.aweme.apibean.SongListPermission;
import com.ss.android.ugc.aweme.common.adapter.BaseAdapter;
import com.ss.android.ugc.aweme.dsp.common.api.bean.dsp.CopyrightStatus;
import com.ss.android.ugc.aweme.dsp.playlist.detail.MusicPlaylistDetailItemType;
import com.ss.android.ugc.aweme.dsp.playlist.detail.MusicPlaylistWrapper;
import com.ss.android.ugc.aweme.dsp.playlist.detail.preview.MusicPlaylistDetailPreviewHeadHolder;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.utils.DebounceOnClickListener;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.util.Arrays;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.1AeQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2188631AeQ extends BaseAdapter<MusicPlaylistWrapper> {
    public boolean A;
    public final InterfaceC2188611AeO x;
    public RecyclerView y;
    public int z;

    public C2188631AeQ(InterfaceC2188611AeO interaction) {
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
        if (viewHolderFindViewHolderForAdapterPosition instanceof MusicPlaylistDetailPreviewHeadHolder) {
            MusicPlaylistDetailPreviewHeadHolder musicPlaylistDetailPreviewHeadHolder = (MusicPlaylistDetailPreviewHeadHolder) viewHolderFindViewHolderForAdapterPosition;
            View view = musicPlaylistDetailPreviewHeadHolder.j;
            if (j <= 0) {
                i = 8;
            } else {
                i = 0;
            }
            view.setVisibility(i);
            TextView textView = musicPlaylistDetailPreviewHeadHolder.k;
            if (j <= 0) {
                i2 = 8;
            }
            textView.setVisibility(i2);
            StringBuilder sb = StringBuilderCache.get();
            sb.append((char) 65288);
            sb.append(j);
            sb.append((char) 65289);
            musicPlaylistDetailPreviewHeadHolder.k.setText(StringBuilderCache.release(sb));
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
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context3), R.layout.__res_0x7f0d2444, viewGroup, false);
        } else if (i == MusicPlaylistDetailItemType.ITEM_MUSIC.getValue()) {
            if (viewGroup != null) {
                context2 = viewGroup.getContext();
            } else {
                context2 = null;
            }
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context2), R.layout.__res_0x7f0d2445, viewGroup, false);
        } else {
            if (viewGroup != null) {
                context = viewGroup.getContext();
            } else {
                context = null;
            }
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d2444, viewGroup, false);
        }
        if (i == musicPlaylistDetailItemType.getValue()) {
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            return new MusicPlaylistDetailPreviewHeadHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        }
        if (i != MusicPlaylistDetailItemType.ITEM_MUSIC.getValue()) {
            return null;
        }
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new C2188641AeR(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final void onBindBasicViewHolder(RecyclerView.ViewHolder viewHolder, int i) throws Resources.NotFoundException {
        boolean z;
        SongListInfo playlistInfo;
        SongListPermission permission;
        SongListInfo playlistInfo2;
        MusicPlaylistWrapper playlistDetailInfo;
        int i2;
        int i3;
        int i4 = 0;
        MusicPlaylistWrapper musicWrapper = null;
        String nickname = null;
        if (viewHolder instanceof MusicPlaylistDetailPreviewHeadHolder) {
            MusicPlaylistDetailPreviewHeadHolder musicPlaylistDetailPreviewHeadHolder = (MusicPlaylistDetailPreviewHeadHolder) viewHolder;
            List<T> list = this.mItems;
            if (list != 0) {
                playlistDetailInfo = (MusicPlaylistWrapper) list.get(i);
            } else {
                playlistDetailInfo = null;
            }
            Intrinsics.checkNotNull(playlistDetailInfo, "null cannot be cast to non-null type com.ss.android.ugc.aweme.dsp.playlist.detail.MusicPlaylistHeadBeanWrapper");
            InterfaceC2188611AeO interaction = this.x;
            musicPlaylistDetailPreviewHeadHolder.getClass();
            Intrinsics.checkNotNullParameter(playlistDetailInfo, "playlistDetailInfo");
            Intrinsics.checkNotNullParameter(interaction, "interaction");
            if (playlistDetailInfo.getData() instanceof SongListInfo) {
                musicPlaylistDetailPreviewHeadHolder.l = interaction;
                Object data = playlistDetailInfo.getData();
                Intrinsics.checkNotNull(data, "null cannot be cast to non-null type com.ss.android.ugc.aweme.apibean.SongListInfo");
                SongListInfo songListInfo = (SongListInfo) data;
                musicPlaylistDetailPreviewHeadHolder.h2(songListInfo);
                musicPlaylistDetailPreviewHeadHolder.j2(songListInfo);
                musicPlaylistDetailPreviewHeadHolder.i2(songListInfo);
                TextView textView = musicPlaylistDetailPreviewHeadHolder.h;
                SongListOwnerInfo ownerInfo = songListInfo.getOwnerInfo();
                if (ownerInfo != null) {
                    nickname = ownerInfo.getNickname();
                }
                textView.setText(nickname);
                long collectedCount = songListInfo.getCollectedCount();
                TextView textView2 = musicPlaylistDetailPreviewHeadHolder.i;
                if (collectedCount == -1) {
                    i2 = 8;
                } else {
                    i2 = 0;
                }
                textView2.setVisibility(i2);
                TextView textView3 = musicPlaylistDetailPreviewHeadHolder.i;
                String string = musicPlaylistDetailPreviewHeadHolder.itemView.getContext().getResources().getString(R.string.__res_0x7f1156ee);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                String str = String.format(string, Arrays.copyOf(new Object[]{C1HGL.LIZ(collectedCount)}, 1));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                textView3.setText(str);
                long songCount = songListInfo.getSongCount();
                View view = musicPlaylistDetailPreviewHeadHolder.j;
                if (songCount <= 0) {
                    i3 = 8;
                } else {
                    i3 = 0;
                }
                view.setVisibility(i3);
                TextView textView4 = musicPlaylistDetailPreviewHeadHolder.k;
                if (songCount <= 0) {
                    i4 = 8;
                }
                textView4.setVisibility(i4);
                StringBuilder sb = StringBuilderCache.get();
                sb.append((char) 65288);
                sb.append(songCount);
                sb.append((char) 65289);
                musicPlaylistDetailPreviewHeadHolder.k.setText(StringBuilderCache.release(sb));
                final ViewGroup mExpandContainer = musicPlaylistDetailPreviewHeadHolder.e;
                Intrinsics.checkNotNullExpressionValue(mExpandContainer, "mExpandContainer");
                ViewParent parent = mExpandContainer.getParent();
                Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.View");
                final View view2 = (View) parent;
                TimonTransmit.android_view_View_post(view2, new Runnable() { // from class: X.045T
                    public CallbackRunnable _d_p;
                    public final /* synthetic */ int b = 30;

                    @Override // java.lang.Runnable
                    public final void run() {
                        Rect rect = new Rect();
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getHitRect(mExpandContainer, rect);
                        int i5 = rect.left;
                        int i6 = this.b;
                        rect.left = i5 - i6;
                        rect.top -= i6;
                        rect.right += i6;
                        rect.bottom += i6;
                        view2.setTouchDelegate(new TouchDelegate(rect, mExpandContainer));
                    }
                });
                return;
            }
            return;
        }
        if (!(viewHolder instanceof C2188641AeR)) {
            return;
        }
        C2188641AeR c2188641AeR = (C2188641AeR) viewHolder;
        List<T> list2 = this.mItems;
        if (list2 != 0) {
            musicWrapper = (MusicPlaylistWrapper) list2.get(i);
        }
        Intrinsics.checkNotNull(musicWrapper, "null cannot be cast to non-null type com.ss.android.ugc.aweme.dsp.playlist.detail.MusicPlaylistSongBeanWrapper");
        final InterfaceC2188611AeO interfaceC2188611AeO = this.x;
        int i5 = this.z;
        boolean z2 = this.A;
        c2188641AeR.getClass();
        Intrinsics.checkNotNullParameter(musicWrapper, "musicWrapper");
        if (!(musicWrapper.getData() instanceof C2194521Anv)) {
            return;
        }
        c2188641AeR.itemView.setAlpha(1.0f);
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
                c2188641AeR.d.setText(c2194521Anv.LJIIJJI);
                c2188641AeR.d.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(c2188641AeR.itemView.getContext(), R.color.TextPrimary));
                int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(c2188641AeR.itemView.getContext(), R.color.__res_0x7f060198);
                c2188641AeR.e.setTextColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
                c2188641AeR.f.setTextColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
                c2188641AeR.h2(c2194521Anv);
                c2188641AeR.k2(c2194521Anv);
                c2188641AeR.i2(c2194521Anv);
                c2188641AeR.j2(i, i5, z2);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c2188641AeR.itemView, new DebounceOnClickListener() { // from class: X.1AeS
                    @Override // com.ss.android.ugc.aweme.utils.DebounceOnClickListener
                    public final void doClick(View view3) {
                        InterfaceC2188611AeO interfaceC2188611AeO2 = interfaceC2188611AeO;
                        if (interfaceC2188611AeO2 != null) {
                            interfaceC2188611AeO2.D3(c2194521Anv);
                        }
                    }
                });
            } else {
                final boolean zLIZ = C2188241Adn.LIZ(c2194521Anv);
                c2188641AeR.d.setText(c2194521Anv.LJIIJJI);
                if (zLIZ || (interfaceC2188611AeO != null && (playlistInfo2 = interfaceC2188611AeO.getPlaylistInfo()) != null && playlistInfo2.getCategory() == 4)) {
                    c2188641AeR.d.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(c2188641AeR.itemView.getContext(), R.color.TextPrimary));
                    int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(c2188641AeR.itemView.getContext(), R.color.__res_0x7f060198);
                    c2188641AeR.e.setTextColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22);
                    c2188641AeR.f.setTextColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22);
                } else {
                    int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor23 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(c2188641AeR.itemView.getContext(), R.color.__res_0x7f060187);
                    c2188641AeR.d.setTextColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor23);
                    c2188641AeR.e.setTextColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor23);
                    c2188641AeR.f.setTextColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor23);
                }
                c2188641AeR.h2(c2194521Anv);
                c2188641AeR.k2(c2194521Anv);
                c2188641AeR.i2(c2194521Anv);
                c2188641AeR.j2(i, i5, z2);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c2188641AeR.itemView, new DebounceOnClickListener() { // from class: X.1AeP
                    @Override // com.ss.android.ugc.aweme.utils.DebounceOnClickListener
                    public final void doClick(View view3) {
                        InterfaceC2188611AeO interfaceC2188611AeO2;
                        SongListInfo playlistInfo3;
                        if (zLIZ || ((interfaceC2188611AeO2 = interfaceC2188611AeO) != null && (playlistInfo3 = interfaceC2188611AeO2.getPlaylistInfo()) != null && playlistInfo3.getCategory() == 4)) {
                            InterfaceC2188611AeO interfaceC2188611AeO3 = interfaceC2188611AeO;
                            if (interfaceC2188611AeO3 != null) {
                                interfaceC2188611AeO3.D3(c2194521Anv);
                                return;
                            }
                            return;
                        }
                        InterfaceC2188611AeO interfaceC2188611AeO4 = interfaceC2188611AeO;
                        if (interfaceC2188611AeO4 == null) {
                            return;
                        }
                        interfaceC2188611AeO4.a(c2194521Anv);
                    }
                });
            }
        } else if (C2193281Alv.LIZIZ(c2194521Anv)) {
            c2188641AeR.itemView.setAlpha(0.34f);
            c2188641AeR.d.setText(c2194521Anv.LJIIJJI);
            c2188641AeR.d.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(c2188641AeR.itemView.getContext(), R.color.TextPrimary));
            int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor24 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(c2188641AeR.itemView.getContext(), R.color.__res_0x7f060198);
            c2188641AeR.e.setTextColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor24);
            c2188641AeR.f.setTextColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor24);
            c2188641AeR.h2(c2194521Anv);
            c2188641AeR.k2(c2194521Anv);
            c2188641AeR.i2(c2194521Anv);
            c2188641AeR.j2(i, i5, z2);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c2188641AeR.itemView, new DebounceOnClickListener() { // from class: X.1AeU
                @Override // com.ss.android.ugc.aweme.utils.DebounceOnClickListener
                public final void doClick(View view3) {
                    InterfaceC2188611AeO interfaceC2188611AeO2 = interfaceC2188611AeO;
                    if (interfaceC2188611AeO2 != null) {
                        interfaceC2188611AeO2.P2(c2194521Anv);
                    }
                }
            });
        } else {
            Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
            c2188641AeR.d.setText(applicationContext.getString(R.string.__res_0x7f116085));
            c2188641AeR.b.setVisibility(0);
            c2188641AeR.a.setVisibility(4);
            c2188641AeR.e.setText(applicationContext.getString(R.string.__res_0x7f116084));
            c2188641AeR.f.setVisibility(8);
            c2188641AeR.g.setVisibility(8);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c2188641AeR.itemView, new DebounceOnClickListener() { // from class: X.1AeT
                @Override // com.ss.android.ugc.aweme.utils.DebounceOnClickListener
                public final void doClick(View view3) {
                    InterfaceC2188611AeO interfaceC2188611AeO2 = interfaceC2188611AeO;
                    if (interfaceC2188611AeO2 != null) {
                        interfaceC2188611AeO2.a(c2194521Anv);
                    }
                }
            });
        }
        if (interfaceC2188611AeO == null || (playlistInfo = interfaceC2188611AeO.getPlaylistInfo()) == null || (permission = playlistInfo.getPermission()) == null || !permission.getEditSongEnable()) {
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(c2188641AeR.itemView, new View.OnLongClickListener() { // from class: X.052R
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view3) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    return LIZ(this, view3);
                }
                OperateMonitor.onLongClick(view3, C052R.class.getName());
                return LIZ(this, view3);
            }

            public static boolean LIZ(C052R c052r, View view3) {
                String simpleName;
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(System.currentTimeMillis());
                        sb2.append(",3,");
                        sb2.append(c052r.toString());
                        sb2.append(',');
                        if (view3 == null) {
                            simpleName = null;
                        } else {
                            simpleName = view3.getClass().getSimpleName();
                        }
                        sb2.append(simpleName);
                        sb2.append(',');
                        sb2.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb2.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ds.pla6.de.pre2.MusicPlaylistDetailPreviewSongHolder$bindData$1", "com_ss_android_ugc_aweme_dsp_playlist_detail_preview_MusicPlaylistDetailPreviewSongHolder$bindData$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
                }
                interfaceC2188611AeO.R1(c2194521Anv);
                if (Boolean.TRUE != null) {
                    return true;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }
        });
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i, List<Object> payloads) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        if ((holder instanceof C2188641AeR) && payloads.size() == 1) {
            String strValueOf = String.valueOf(payloads.get(0));
            int iHashCode = strValueOf.hashCode();
            if (iHashCode != -973344130) {
                if (iHashCode != -973102992) {
                    if (iHashCode == -101730246 && strValueOf.equals("refresh_lottie_pause")) {
                        C2188641AeR c2188641AeR = (C2188641AeR) holder;
                        LottieAnimationView lottieAnimationView = c2188641AeR.g;
                        if (lottieAnimationView.getVisibility() != 0) {
                            lottieAnimationView.setVisibility(0);
                        }
                        lottieAnimationView.pauseAnimation();
                        c2188641AeR.l2(true, false);
                        return;
                    }
                } else if (strValueOf.equals("refresh_lottie_play")) {
                    C2188641AeR c2188641AeR2 = (C2188641AeR) holder;
                    LottieAnimationView lottieAnimationView2 = c2188641AeR2.g;
                    if (lottieAnimationView2.getVisibility() != 0) {
                        lottieAnimationView2.setVisibility(0);
                    }
                    lottieAnimationView2.resumeAnimation();
                    c2188641AeR2.l2(true, true);
                    return;
                }
            } else if (strValueOf.equals("refresh_lottie_hide")) {
                C2188641AeR c2188641AeR3 = (C2188641AeR) holder;
                c2188641AeR3.g.setVisibility(8);
                c2188641AeR3.l2(false, false);
                return;
            }
            onBindViewHolder(holder, i);
            return;
        }
        onBindViewHolder(holder, i);
    }
}
