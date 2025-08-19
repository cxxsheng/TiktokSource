package com.bytedance.android.gamecp.business.gamedetail.view.intro;

import X.C0XNL;
import X.C11U6;
import X.C1618880s7X;
import X.C1627510sLS;
import X.C1753206n1;
import X.C183P;
import X.C1884240z1X;
import X.C19545111Sc;
import X.C19602411fv;
import X.C19603311g4;
import X.C19617511iM;
import X.C19687211tb;
import X.C19687311tc;
import X.C826900WPd;
import X.C830940Wbx;
import X.C831700WdB;
import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.business.gamedetail.base.model.VideoRotation;
import com.bytedance.android.gamecp.common.track.GamecpTracker;
import com.bytedance.android.gamecp.common.track.TrackRegisterStrategy;
import com.bytedance.android.gamecp.common.ui.HSImageView;
import com.bytedance.android.gamecp.common.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.android.gamecp.host_api.model.GameImageBundler;
import com.bytedance.android.gamecp.host_api.model.ImageModel;
import com.bytedance.android.gamecp.host_api.model.Room;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.live.photoviewer.photoviewer.PVMediaModel;
import com.bytedance.live.photoviewer.photoviewer.PhotoViewerListener;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class GameIntroMediaAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public final boolean a = true;
    public final String b = "";
    public final List<C19687311tc> c = new ArrayList();
    public final ArrayList<PVMediaModel> d = new ArrayList<>();
    public C19687211tb e;
    public boolean f;
    public C831700WdB g;
    public boolean h;
    public int i;
    public final String j;
    public final String k;
    public final String l;

    /* renamed from: m, reason: collision with root package name */
    public final int f5483m;
    public final String n;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((ArrayList) this.c).size();
    }

    public GameIntroMediaAdapter() {
        String str;
        String ownerUserId;
        int i;
        String string;
        String str2 = "";
        C1627510sLS c1627510sLSLJFF = C183P.LJFF(C19617511iM.class);
        C19617511iM c19617511iM = (C19617511iM) (c1627510sLSLJFF instanceof C19617511iM ? c1627510sLSLJFF : null);
        if (c19617511iM != null) {
            str = c19617511iM.h;
        } else {
            str = null;
        }
        this.j = str;
        this.k = c19617511iM != null ? c19617511iM.i : null;
        if (C19603311g4.LIZLLL()) {
            ownerUserId = C19603311g4.LIZJ();
        } else {
            Room roomLIZJ = HostProxy.getHostService().getLiveService().LIZJ();
            if (roomLIZJ == null || (ownerUserId = roomLIZJ.getOwnerUserId()) == null) {
                ownerUserId = "";
            }
        }
        this.l = ownerUserId;
        if (c19617511iM != null) {
            i = c19617511iM.e;
        } else {
            i = 0;
        }
        this.f5483m = i;
        Room roomLIZJ2 = HostProxy.getHostService().getLiveService().LIZJ();
        if (roomLIZJ2 != null && (string = Long.valueOf(roomLIZJ2.getId()).toString()) != null) {
            str2 = string;
        }
        this.n = str2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        return ((C19687311tc) ((ArrayList) this.c).get(i)).LIZIZ;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewDetachedFromWindow(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewDetachedFromWindow(holder);
        if (holder instanceof C19687211tb) {
            C19687211tb c19687211tb = (C19687211tb) holder;
            if (c19687211tb.c) {
                c19687211tb.c = false;
                UIUtils.setViewVisibility(c19687211tb.b, 0);
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewAttachedToWindow(RecyclerView.ViewHolder holder) {
        String str;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewAttachedToWindow(holder);
        if (holder instanceof C19687211tb) {
            C19687211tb c19687211tb = (C19687211tb) holder;
            this.e = c19687211tb;
            if (!c19687211tb.d) {
                Object model = ((ArrayList) this.c).get(c19687211tb.getPosition());
                new Object() { // from class: X.11th
                };
                c19687211tb.d = true;
                Intrinsics.checkNotNullParameter(model, "model");
            } else if (!c19687211tb.c) {
                c19687211tb.c = true;
                UIUtils.setViewVisibility(c19687211tb.b, 8);
            }
        }
        C19687311tc c19687311tc = (C19687311tc) ((ArrayList) this.c).get(holder.getPosition());
        GamecpTracker gamecpTracker = GamecpTracker.LIZ;
        View itemView = holder.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        Pair[] pairArr = new Pair[2];
        pairArr[0] = TuplesKt.to("show_order", String.valueOf(holder.getAdapterPosition() + 1));
        if (c19687311tc.LIZJ == VideoRotation.Vertical) {
            str = "portrait";
        } else {
            str = "landscape";
        }
        pairArr[1] = TuplesKt.to("player_direction", str);
        GamecpTracker.LJIIZILJ(itemView, "intro_pic", MapsKt__MapsKt.mapOf(pairArr), new TrackRegisterStrategy() { // from class: X.11tf
            @Override // com.bytedance.android.gamecp.common.track.TrackRegisterStrategy
            public final int getAutoReportStrategy() {
                return 3;
            }
        }, false, 48);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        int i2;
        Intrinsics.checkNotNullParameter(parent, "parent");
        int i3 = R.layout.__res_0x7f0d140b;
        if (i != 1) {
            if (i != 2) {
                if (this.h) {
                    i3 = R.layout.__res_0x7f0d140c;
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), i3, parent, false);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
                return new GameIntroImageVH(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            }
            if (!this.h) {
                i2 = R.layout.__res_0x7f0d140d;
            } else {
                i2 = R.layout.__res_0x7f0d140e;
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), i2, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, "inflate(...)");
            return new C19687211tb(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
        }
        if (this.h) {
            i3 = R.layout.__res_0x7f0d140c;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), i3, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3, "inflate(...)");
        return new GameIntroImageVH(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(final RecyclerView.ViewHolder holder, final int i) {
        Object obj;
        Object obj2;
        String str;
        String str2;
        String thumbHeifImageUrl;
        String thumbImageUrl;
        Intrinsics.checkNotNullParameter(holder, "holder");
        final C19687311tc c19687311tc = (C19687311tc) ((ArrayList) this.c).get(i);
        boolean z = holder instanceof GameIntroImageVH;
        String str3 = ProfileManager.VERSION;
        if (z) {
            GameIntroImageVH gameIntroImageVH = (GameIntroImageVH) holder;
            HSImageView hSImageView = gameIntroImageVH.g;
            if (this.a && C1884240z1X.LIZ) {
                GameImageBundler gameImageBundler = c19687311tc.LJ;
                if (gameImageBundler == null || (thumbImageUrl = gameImageBundler.getThumbImageUrl()) == null || thumbImageUrl.length() <= 0) {
                    obj = "0";
                } else {
                    obj = ProfileManager.VERSION;
                }
                GameImageBundler gameImageBundler2 = c19687311tc.LJ;
                if (gameImageBundler2 == null || (thumbHeifImageUrl = gameImageBundler2.getThumbHeifImageUrl()) == null || thumbHeifImageUrl.length() <= 0) {
                    obj2 = "0";
                } else {
                    obj2 = ProfileManager.VERSION;
                }
                Pair[] pairArr = new Pair[6];
                C831700WdB c831700WdB = this.g;
                String str4 = "";
                if (c831700WdB == null || (str = c831700WdB.LIZIZ) == null) {
                    str = "";
                }
                pairArr[0] = TuplesKt.to("game_id", str);
                C831700WdB c831700WdB2 = this.g;
                if (c831700WdB2 != null && (str2 = c831700WdB2.LIZ) != null) {
                    str4 = str2;
                }
                pairArr[1] = TuplesKt.to("game_name", str4);
                pairArr[2] = TuplesKt.to("index", String.valueOf(i));
                pairArr[3] = TuplesKt.to("is_anchor", "0");
                pairArr[4] = TuplesKt.to("has_thumb_image", obj);
                pairArr[5] = TuplesKt.to("has_thumb_heif_image", obj2);
                Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
                GameImageBundler gameImageBundler3 = c19687311tc.LJ;
                if (gameImageBundler3 != null) {
                    C11U6.LIZ(hSImageView, gameImageBundler3, C1884240z1X.LIZJ("dygame_tech_detail_image_load", mapMutableMapOf), c19687311tc.LIZ);
                }
            } else {
                ImageModel imageModel = new ImageModel();
                imageModel.setUrls(CollectionsKt__CollectionsKt.arrayListOf(c19687311tc.LIZ));
                C1618880s7X.LIZIZ(hSImageView, imageModel);
            }
            int i2 = this.i;
            boolean z2 = this.h;
            ViewGroup.LayoutParams layoutParams = gameIntroImageVH.g.getLayoutParams();
            int iIntValue = ((Number) gameIntroImageVH.b.getValue()).intValue();
            if (C826900WPd.LJII() * 9 > C826900WPd.LJIIIIZZ() * 16) {
                iIntValue = ((Number) gameIntroImageVH.e.getValue()).intValue();
            }
            int iMax = Math.max(((int) UtilityKotlinExtentionsKt.LIZIZ(iIntValue)) - i2, (int) UtilityKotlinExtentionsKt.LIZIZ(((Number) gameIntroImageVH.a.getValue()).intValue()));
            layoutParams.height = iMax;
            if (z2) {
                layoutParams.width = Math.max((iMax * ((Number) gameIntroImageVH.d.getValue()).intValue()) / ((Number) gameIntroImageVH.a.getValue()).intValue(), (int) UtilityKotlinExtentionsKt.LIZIZ(((Number) gameIntroImageVH.d.getValue()).intValue()));
            } else {
                layoutParams.width = Math.max((iMax * ((Number) gameIntroImageVH.c.getValue()).intValue()) / ((Number) gameIntroImageVH.a.getValue()).intValue(), (int) UtilityKotlinExtentionsKt.LIZIZ(((Number) gameIntroImageVH.c.getValue()).intValue()));
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(gameIntroImageVH.g, layoutParams);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.itemView, new View.OnClickListener() { // from class: com.bytedance.android.gamecp.business.gamedetail.view.intro.GameIntroMediaAdapter.onBindViewHolder.1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view);
                    } else {
                        OperateMonitor.onClick(view, AnonymousClass1.class.getName());
                        LIZ(this, view);
                    }
                }

                public static void LIZ(AnonymousClass1 anonymousClass1, View view) {
                    String simpleName;
                    GameIntroMediaAdapter gameIntroMediaAdapter = this;
                    gameIntroMediaAdapter.getClass();
                    if (!gameIntroMediaAdapter.f || i != 0) {
                        GameIntroMediaAdapter.LLLLIL(gameIntroMediaAdapter, "livesdk_game_promote_user_promote_detail_video_click", c19687311tc, 0, "promote_detail", null, "fullscreen", null, 84);
                        Context context = holder.itemView.getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                        final GameIntroMediaAdapter gameIntroMediaAdapter2 = this;
                        ArrayList<PVMediaModel> arrayList = gameIntroMediaAdapter2.d;
                        int i3 = i - (gameIntroMediaAdapter2.f ? 1 : 0);
                        final RecyclerView.ViewHolder viewHolder = holder;
                        View view2 = viewHolder.itemView;
                        final C19687311tc c19687311tc2 = c19687311tc;
                        C830940Wbx.LIZ(context, arrayList, i3, view2, null, new PhotoViewerListener() { // from class: com.bytedance.android.gamecp.business.gamedetail.view.intro.GameIntroMediaAdapter.onBindViewHolder.1.1
                            public boolean hasTrackShow;

                            @Override // com.bytedance.live.photoviewer.photoviewer.PhotoViewerListener
                            public void onPrepared() {
                            }

                            @Override // com.bytedance.live.photoviewer.photoviewer.PhotoViewerListener
                            public void onRenderStart() {
                            }

                            @Override // com.bytedance.live.photoviewer.photoviewer.PhotoViewerListener
                            public void onShow(Activity activity, View view3) {
                            }

                            @Override // com.bytedance.live.photoviewer.photoviewer.PhotoViewerListener
                            public void onUserChangeProgress() {
                            }

                            @Override // com.bytedance.live.photoviewer.photoviewer.PhotoViewerListener
                            public void onVideoCompleted() {
                            }

                            @Override // com.bytedance.live.photoviewer.photoviewer.PhotoViewerListener
                            public void onVideoMuteStateChange(boolean z3) {
                            }

                            @Override // com.bytedance.live.photoviewer.photoviewer.PhotoViewerListener
                            public void onVideoPause() {
                            }

                            @Override // com.bytedance.live.photoviewer.photoviewer.PhotoViewerListener
                            public void onVideoPlay() {
                            }

                            @Override // com.bytedance.live.photoviewer.photoviewer.PhotoViewerListener
                            public void onVideoRePlay() {
                            }

                            @Override // com.bytedance.live.photoviewer.photoviewer.PhotoViewerListener
                            public void onDestroy(int i4) {
                                GameIntroMediaAdapter.LLLLIL(gameIntroMediaAdapter2, "livesdk_game_promote_user_promote_detail_video_click", c19687311tc2, 0, "os_player", null, "fullscreen_off", null, 84);
                            }

                            @Override // com.bytedance.live.photoviewer.photoviewer.PhotoViewerListener
                            public void onPageSelected(int i4) {
                                int i5 = i4 + (gameIntroMediaAdapter2.f ? 1 : 0);
                                if (i5 == viewHolder.getPosition() && !this.hasTrackShow) {
                                    GameIntroMediaAdapter.LLLLIL(gameIntroMediaAdapter2, "livesdk_game_promote_user_promote_detail_fullscreen_show", c19687311tc2, i5, "promote_detail", null, null, null, 112);
                                    this.hasTrackShow = true;
                                } else {
                                    GameIntroMediaAdapter.LLLLIL(gameIntroMediaAdapter2, "livesdk_game_promote_user_promote_detail_fullscreen_show", c19687311tc2, i5, "draw", null, null, null, 112);
                                }
                            }
                        }, 144);
                    }
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(anonymousClass1.toString());
                            sb.append(',');
                            if (view == null) {
                                simpleName = null;
                            } else {
                                simpleName = view.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.g.bu.gam2.v.int14.GameIntroMediaAdapter$onBindViewHolder$1", "com_bytedance_android_gamecp_business_gamedetail_view_intro_GameIntroMediaAdapter$onBindViewHolder$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        } else if (holder instanceof C19687211tb) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.itemView, new View.OnClickListener() { // from class: com.bytedance.android.gamecp.business.gamedetail.view.intro.GameIntroMediaAdapter.onBindViewHolder.2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view);
                    } else {
                        OperateMonitor.onClick(view, AnonymousClass2.class.getName());
                        LIZ(this, view);
                    }
                }

                public static void LIZ(AnonymousClass2 anonymousClass2, View view) {
                    String str5;
                    String simpleName;
                    GameIntroMediaAdapter.LLLLIL(this, "livesdk_game_promote_user_promote_detail_video_click", c19687311tc, 0, "promote_detail", null, "fullscreen", null, 84);
                    HostProxy.getHostService().getLiveService().muteLivePlayerClient();
                    Context context = holder.itemView.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    ArrayList arrayList = new ArrayList();
                    C19687311tc c19687311tc2 = c19687311tc;
                    RecyclerView.ViewHolder viewHolder = holder;
                    String str6 = c19687311tc2.LIZ;
                    int i3 = c19687311tc2.LIZIZ;
                    viewHolder.getClass();
                    arrayList.add(new PVMediaModel(str6, i3, 0L));
                    int i4 = i;
                    final RecyclerView.ViewHolder viewHolder2 = holder;
                    View view2 = viewHolder2.itemView;
                    final GameIntroMediaAdapter gameIntroMediaAdapter = this;
                    C831700WdB c831700WdB3 = gameIntroMediaAdapter.g;
                    if (c831700WdB3 == null || (str5 = c831700WdB3.LIZ) == null) {
                        str5 = "";
                    }
                    final C19687311tc c19687311tc3 = c19687311tc;
                    C830940Wbx.LIZ(context, arrayList, i4, view2, str5, new PhotoViewerListener() { // from class: com.bytedance.android.gamecp.business.gamedetail.view.intro.GameIntroMediaAdapter.onBindViewHolder.2.2
                        public boolean hasTrackShow;

                        @Override // com.bytedance.live.photoviewer.photoviewer.PhotoViewerListener
                        public void onRenderStart() {
                        }

                        @Override // com.bytedance.live.photoviewer.photoviewer.PhotoViewerListener
                        public void onShow(Activity activity, View view3) {
                        }

                        @Override // com.bytedance.live.photoviewer.photoviewer.PhotoViewerListener
                        public void onPrepared() {
                            GameIntroMediaAdapter.LLLLIL(gameIntroMediaAdapter, "livesdk_game_promote_user_promote_detail_video_start", c19687311tc3, 0, "os_player", null, null, null, 116);
                        }

                        @Override // com.bytedance.live.photoviewer.photoviewer.PhotoViewerListener
                        public void onUserChangeProgress() {
                            GameIntroMediaAdapter.LLLLIL(gameIntroMediaAdapter, "livesdk_game_promote_user_promote_detail_video_click", c19687311tc3, 0, "os_player", null, "process", null, 84);
                        }

                        @Override // com.bytedance.live.photoviewer.photoviewer.PhotoViewerListener
                        public void onVideoCompleted() {
                            GameIntroMediaAdapter.LLLLIL(gameIntroMediaAdapter, "livesdk_game_promote_user_promote_detail_video_end", c19687311tc3, 0, "os_player", null, null, null, 116);
                        }

                        @Override // com.bytedance.live.photoviewer.photoviewer.PhotoViewerListener
                        public void onVideoPause() {
                            GameIntroMediaAdapter.LLLLIL(gameIntroMediaAdapter, "livesdk_game_promote_user_promote_detail_video_click", c19687311tc3, 0, "os_player", null, "pause", null, 84);
                        }

                        @Override // com.bytedance.live.photoviewer.photoviewer.PhotoViewerListener
                        public void onVideoPlay() {
                            GameIntroMediaAdapter.LLLLIL(gameIntroMediaAdapter, "livesdk_game_promote_user_promote_detail_video_click", c19687311tc3, 0, "os_player", null, "continue", null, 84);
                        }

                        @Override // com.bytedance.live.photoviewer.photoviewer.PhotoViewerListener
                        public void onVideoRePlay() {
                            GameIntroMediaAdapter.LLLLIL(gameIntroMediaAdapter, "livesdk_game_promote_user_promote_detail_video_click", c19687311tc3, 0, "os_player", null, "replay", null, 84);
                        }

                        @Override // com.bytedance.live.photoviewer.photoviewer.PhotoViewerListener
                        public void onVideoMuteStateChange(boolean z3) {
                            String str7;
                            GameIntroMediaAdapter gameIntroMediaAdapter2 = gameIntroMediaAdapter;
                            C19687311tc c19687311tc4 = c19687311tc3;
                            if (z3) {
                                str7 = "sound_off";
                            } else {
                                str7 = "sound_on";
                            }
                            GameIntroMediaAdapter.LLLLIL(gameIntroMediaAdapter2, "livesdk_game_promote_user_promote_detail_video_click", c19687311tc4, 0, "os_player", null, str7, null, 84);
                        }

                        @Override // com.bytedance.live.photoviewer.photoviewer.PhotoViewerListener
                        public void onDestroy(int i5) {
                            GameIntroMediaAdapter.LLLLIL(gameIntroMediaAdapter, "livesdk_game_promote_user_promote_detail_video_click", c19687311tc3, 0, "os_player", String.valueOf(i5), "fullscreen_off", null, 68);
                            if (HostProxy.getHostService().getLiveService().isLivePlayerClientMute()) {
                                HostProxy.getHostService().getLiveService().unMuteLivePlayerClient();
                            }
                        }

                        @Override // com.bytedance.live.photoviewer.photoviewer.PhotoViewerListener
                        public void onPageSelected(int i5) {
                            if (i5 == viewHolder2.getPosition() && !this.hasTrackShow) {
                                GameIntroMediaAdapter.LLLLIL(gameIntroMediaAdapter, "livesdk_game_promote_user_promote_detail_fullscreen_show", c19687311tc3, i5, "promote_detail", null, null, null, 112);
                                this.hasTrackShow = true;
                            } else {
                                GameIntroMediaAdapter.LLLLIL(gameIntroMediaAdapter, "livesdk_game_promote_user_promote_detail_fullscreen_show", c19687311tc3, i5, "draw", null, null, null, 112);
                            }
                        }
                    }, 128);
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(anonymousClass2.toString());
                            sb.append(',');
                            if (view == null) {
                                simpleName = null;
                            } else {
                                simpleName = view.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.g.bu.gam2.v.int14.GameIntroMediaAdapter$onBindViewHolder$2", "com_bytedance_android_gamecp_business_gamedetail_view_intro_GameIntroMediaAdapter$onBindViewHolder$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
        ViewGroup.LayoutParams layoutParams2 = holder.itemView.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.LayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2;
        if (i != 0) {
            marginLayoutParams.leftMargin = C826900WPd.LIZIZ(8.0f);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(holder.itemView, marginLayoutParams);
        if (!C19545111Sc.LIZIZ(this.b)) {
            str3 = "0";
        }
        LLLLIL(this, "livesdk_game_promote_user_promote_detail_card_show", c19687311tc, i, null, null, null, str3, 56);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static void LLLLIL(GameIntroMediaAdapter gameIntroMediaAdapter, String str, C19687311tc c19687311tc, int i, String str2, String str3, String str4, String str5, int i2) {
        String str6;
        String str7;
        String str8;
        String str9 = str3;
        String str10 = str2;
        if ((i2 & 4) != 0) {
            i = 0;
        }
        String str11 = "";
        if ((i2 & 8) != 0) {
            str10 = "";
        }
        String str12 = "0";
        if ((i2 & 16) != 0) {
            str9 = "0";
        }
        if ((i2 & 32) == 0) {
            str11 = str4;
        }
        if ((i2 & 64) == 0) {
            str12 = str5;
        }
        gameIntroMediaAdapter.getClass();
        if (c19687311tc != null) {
            if (Intrinsics.areEqual(str, "livesdk_game_promote_user_promote_detail_card_show") && c19687311tc.LIZLLL) {
                return;
            }
            Pair[] pairArr = new Pair[9];
            pairArr[0] = TuplesKt.to("anchor_id", gameIntroMediaAdapter.l);
            pairArr[1] = TuplesKt.to("room_id", gameIntroMediaAdapter.n);
            pairArr[2] = TuplesKt.to("live_type", C19603311g4.LIZ());
            C831700WdB c831700WdB = gameIntroMediaAdapter.g;
            if (c831700WdB != null) {
                str6 = c831700WdB.LIZ;
            } else {
                str6 = null;
            }
            pairArr[3] = TuplesKt.to("game_name", str6);
            C831700WdB c831700WdB2 = gameIntroMediaAdapter.g;
            if (c831700WdB2 != null) {
                str7 = c831700WdB2.LIZIZ;
            } else {
                str7 = null;
            }
            pairArr[4] = TuplesKt.to("game_id", str7);
            pairArr[5] = TuplesKt.to("user_id", C19603311g4.LIZJ());
            pairArr[6] = TuplesKt.to("enter_from", gameIntroMediaAdapter.j);
            pairArr[7] = TuplesKt.to("game_ad_type", gameIntroMediaAdapter.k);
            VideoRotation videoRotation = c19687311tc.LIZJ;
            VideoRotation videoRotation2 = VideoRotation.Vertical;
            String str13 = "landscape";
            if (videoRotation != videoRotation2) {
                str8 = "landscape";
            } else {
                str8 = "verticle";
            }
            pairArr[8] = TuplesKt.to("player_direction", str8);
            Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
            int iHashCode = str.hashCode();
            String str14 = UGCMonitor.TYPE_VIDEO;
            switch (iHashCode) {
                case 174860086:
                    if (str.equals("livesdk_game_promote_user_promote_detail_card_show")) {
                        c19687311tc.LIZLLL = true;
                        if (c19687311tc.LIZIZ != 2) {
                            str14 = "picture";
                        }
                        mapMutableMapOf.put("show_type", str14);
                        mapMutableMapOf.put("show_order", String.valueOf(i + 1));
                        mapMutableMapOf.put("is_active", str12);
                        mapMutableMapOf.put("tab_list", Arrays.toString((Object[]) null));
                        break;
                    }
                    break;
                case 1082221035:
                    if (str.equals("livesdk_game_promote_user_promote_detail_fullscreen_show")) {
                        if (c19687311tc.LIZIZ != 2) {
                            str14 = "picture";
                        }
                        mapMutableMapOf.put("show_type", str14);
                        mapMutableMapOf.put("show_from", str10);
                        int i3 = i + 1;
                        mapMutableMapOf.put("show_order", String.valueOf(i3));
                        GamecpTracker gamecpTracker = GamecpTracker.LIZ;
                        Pair[] pairArr2 = new Pair[2];
                        pairArr2[0] = TuplesKt.to("page_name", "intro_player");
                        Pair[] pairArr3 = new Pair[2];
                        pairArr3[0] = TuplesKt.to("show_order", String.valueOf(i3));
                        if (c19687311tc.LIZJ == videoRotation2) {
                            str13 = "portrait";
                        }
                        pairArr3[1] = TuplesKt.to("player_direction", str13);
                        pairArr2[1] = TuplesKt.to("attr", C1753206n1.LIZ(MapsKt__MapsKt.mutableMapOf(pairArr3)));
                        GamecpTracker.LJJII("dygame_page_show", MapsKt__MapsKt.mutableMapOf(pairArr2));
                        break;
                    }
                    break;
                case 1197598382:
                    if (str.equals("livesdk_game_promote_user_promote_detail_video_click")) {
                        mapMutableMapOf.put("click_location", str10);
                        mapMutableMapOf.put("click_type", str11);
                        mapMutableMapOf.put("duration", str9);
                        break;
                    }
                    break;
                case 1212605832:
                    if (str.equals("livesdk_game_promote_user_promote_detail_video_start")) {
                        mapMutableMapOf.put("video_start_from", str10);
                        break;
                    }
                    break;
                case 1753201537:
                    if (str.equals("livesdk_game_promote_user_promote_detail_video_end")) {
                        mapMutableMapOf.put("video_end_from", str10);
                        break;
                    }
                    break;
            }
            gameIntroMediaAdapter.getClass();
            int i4 = gameIntroMediaAdapter.f5483m;
            gameIntroMediaAdapter.getClass();
            C19602411fv.LIZIZ(false, i4, str, mapMutableMapOf, null);
        }
    }
}
