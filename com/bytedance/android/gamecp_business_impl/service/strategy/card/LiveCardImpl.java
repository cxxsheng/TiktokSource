package com.bytedance.android.gamecp_business_impl.service.strategy.card;

import X.C0BT1;
import X.C0L54;
import X.C0YU2;
import X.C192194100v;
import X.C20233013zR;
import X.C266140AOj;
import X.InterfaceC19710611xN;
import X.InterfaceC19711611xX;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.host_api.strategy.IFeedPlayerController;
import com.bytedance.android.gamecp.host_api.strategy.card.LiveAction$ActionResult;
import com.bytedance.android.gamecp.host_api.strategy.card.LiveAction$ActionType;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.ModelUtilsKt;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.StreamUrl;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.LivePlayerView;
import com.bytedance.android.livesdkapi.roomplayer.LiveRequest;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.watson.assist.utils.DebugLog;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.AvatarImageView;
import com.ss.android.ugc.aweme.feed.ui.LiveCircleView;
import com.ss.android.ugc.tools.utils.UIUtils;
import com.ss.ttm.player.MediaPlayer;
import java.util.EnumMap;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes36.dex */
public final class LiveCardImpl implements InterfaceC19710611xN {
    public View a;
    public AvatarImageView b;
    public LiveCircleView c;
    public C0YU2 d;
    public View e;
    public CardView f;
    public TextView g;
    public LivePlayerView h;
    public SimpleDraweeView i;
    public ImageView j;
    public Room k;
    public Context l;

    /* renamed from: m, reason: collision with root package name */
    public C20233013zR f5532m;
    public final EnumMap<LiveAction$ActionType, Function1<LiveAction$ActionResult, Unit>> n = new EnumMap<>(LiveAction$ActionType.class);

    @Override // X.InterfaceC20233313zU
    public final void LIZIZ() {
    }

    @Override // X.InterfaceC20233313zU
    public final String getAid() {
        Long lValueOf;
        Room room = this.k;
        if (room != null) {
            lValueOf = Long.valueOf(room.getId());
        } else {
            lValueOf = null;
        }
        return String.valueOf(lValueOf);
    }

    public final void LJIILJJIL() {
        Boolean boolValueOf;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("optMute mFeedPlayerController = ");
        sb.append(this.f5532m);
        sb.append("  isMute = ");
        C20233013zR c20233013zR = this.f5532m;
        if (c20233013zR != null) {
            boolValueOf = Boolean.valueOf(c20233013zR.isMute());
        } else {
            boolValueOf = null;
        }
        sb.append(boolValueOf);
        DebugLog.LIZLLL("LiveCard", StringBuilderCache.release(sb));
        C20233013zR c20233013zR2 = this.f5532m;
        if (c20233013zR2 != null && c20233013zR2.isMute()) {
            mute();
        } else {
            unMute();
        }
    }

    @Override // X.InterfaceC20233313zU
    public final void mute() {
        String title;
        ILivePlayerClient client;
        StringBuilder sb = StringBuilderCache.get();
        Room room = this.k;
        if (room != null) {
            title = room.getTitle();
        } else {
            title = null;
        }
        sb.append(title);
        sb.append("  mute");
        DebugLog.LIZLLL("LiveCard", StringBuilderCache.release(sb));
        LivePlayerView livePlayerView = this.h;
        if (livePlayerView != null && (client = livePlayerView.getClient()) != null) {
            client.mute("LiveCardImpl.mute");
        }
        Function1<LiveAction$ActionResult, Unit> function1 = this.n.get(LiveAction$ActionType.ACTION_MUTE);
        if (function1 != null) {
            function1.invoke(LiveAction$ActionResult.SUCCESS);
        }
    }

    @Override // X.InterfaceC20233313zU
    public final void release() {
        String title;
        StringBuilder sb = StringBuilderCache.get();
        Room room = this.k;
        if (room != null) {
            title = room.getTitle();
        } else {
            title = null;
        }
        sb.append(title);
        sb.append("  release");
        DebugLog.LIZLLL("LiveCard", StringBuilderCache.release(sb));
        LivePlayerView livePlayerView = this.h;
        if (livePlayerView != null) {
            livePlayerView.release();
        }
    }

    @Override // X.InterfaceC20233313zU
    public final void reset() {
        String title;
        StringBuilder sb = StringBuilderCache.get();
        Room room = this.k;
        if (room != null) {
            title = room.getTitle();
        } else {
            title = null;
        }
        sb.append(title);
        sb.append("  reset");
        DebugLog.LIZLLL("LiveCard", StringBuilderCache.release(sb));
        LivePlayerView livePlayerView = this.h;
        if (livePlayerView != null) {
            livePlayerView.stop();
        }
        LivePlayerView livePlayerView2 = this.h;
        if (livePlayerView2 != null) {
            livePlayerView2.release();
        }
    }

    @Override // X.InterfaceC20233313zU
    public final void stop() {
        String title;
        StringBuilder sb = StringBuilderCache.get();
        Room room = this.k;
        if (room != null) {
            title = room.getTitle();
        } else {
            title = null;
        }
        sb.append(title);
        sb.append("  stop");
        DebugLog.LIZLLL("LiveCard", StringBuilderCache.release(sb));
        LivePlayerView livePlayerView = this.h;
        if (livePlayerView != null) {
            livePlayerView.stop();
        }
        SimpleDraweeView simpleDraweeView = this.i;
        if (simpleDraweeView != null) {
            simpleDraweeView.setVisibility(0);
        }
    }

    @Override // X.InterfaceC20233313zU
    public final void unMute() {
        String title;
        ILivePlayerClient client;
        StringBuilder sb = StringBuilderCache.get();
        Room room = this.k;
        if (room != null) {
            title = room.getTitle();
        } else {
            title = null;
        }
        sb.append(title);
        sb.append("  unMute");
        DebugLog.LIZLLL("LiveCard", StringBuilderCache.release(sb));
        LivePlayerView livePlayerView = this.h;
        if (livePlayerView != null && (client = livePlayerView.getClient()) != null) {
            client.unmute("LiveCardImpl.unMute");
        }
        Function1<LiveAction$ActionResult, Unit> function1 = this.n.get(LiveAction$ActionType.ACTION_MUTE);
        if (function1 != null) {
            function1.invoke(LiveAction$ActionResult.SUCCESS);
        }
    }

    public final void LJIILIIL() {
        String title;
        C20233013zR c20233013zR;
        StringBuilder sb = StringBuilderCache.get();
        Room room = this.k;
        Long lValueOf = null;
        if (room != null) {
            title = room.getTitle();
        } else {
            title = null;
        }
        sb.append(title);
        sb.append("  enterDetail");
        DebugLog.LIZLLL("LiveCard", StringBuilderCache.release(sb));
        Context context = this.l;
        if (context != null && (c20233013zR = this.f5532m) != null) {
            Room room2 = this.k;
            if (room2 != null) {
                lValueOf = Long.valueOf(room2.getId());
            }
            C20233013zR.LJIIIIZZ(c20233013zR, context, String.valueOf(lValueOf), this, null, null, true, null, 0, null, false, null, 2008);
        }
    }

    @Override // X.InterfaceC20233313zU
    public final void play() {
        String title;
        String streamData;
        String str;
        ILivePlayerClient client;
        LiveCoreSDKData.Options options;
        LiveCoreSDKData.Quality defaultQuality;
        StreamUrl streamUrl;
        LiveCoreSDKData liveCoreSDKData;
        StringBuilder sb = StringBuilderCache.get();
        Room room = this.k;
        LiveCoreSDKData.PullData pullData = null;
        if (room != null) {
            title = room.getTitle();
        } else {
            title = null;
        }
        sb.append(title);
        sb.append(" play");
        DebugLog.LIZLLL("LiveCard", StringBuilderCache.release(sb));
        Room room2 = this.k;
        if (room2 == null || (streamUrl = room2.getStreamUrl()) == null || (liveCoreSDKData = streamUrl.getLiveCoreSDKData()) == null || (pullData = liveCoreSDKData.getPullData()) == null || (streamData = pullData.getStreamData()) == null) {
            streamData = "";
        }
        boolean z = true;
        if (streamData.length() == 0) {
            return;
        }
        LiveRequest.Builder builder = new LiveRequest.Builder();
        builder.streamData(streamData);
        if (pullData == null || (options = pullData.getOptions()) == null || (defaultQuality = options.getDefaultQuality()) == null || (str = defaultQuality.sdkKey) == null) {
            str = "origin";
        }
        builder.getClass();
        builder.LIZIZ = str;
        C20233013zR c20233013zR = this.f5532m;
        if (c20233013zR == null || !c20233013zR.isMute()) {
            z = false;
        }
        builder.mute(z);
        LiveRequest liveRequestBuild = builder.build();
        LivePlayerView livePlayerView = this.h;
        if (livePlayerView != null) {
            livePlayerView.setScaleType(2);
        }
        LivePlayerView livePlayerView2 = this.h;
        if (livePlayerView2 != null && (client = livePlayerView2.getClient()) != null) {
            client.stream(liveRequestBuild, new ALambdaS922S0100000_38(this, 5));
        }
    }

    @Override // X.InterfaceC19710611xN
    public final void LJI(LiveAction$ActionType type, Function1<? super LiveAction$ActionResult, Unit> callback) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (C192194100v.LIZIZ[type.ordinal()] == 1) {
            this.n.put((EnumMap<LiveAction$ActionType, Function1<LiveAction$ActionResult, Unit>>) LiveAction$ActionType.ACTION_MUTE, (LiveAction$ActionType) callback);
        } else {
            DebugLog.LIZLLL("LiveCard", "registerAction type unKnown");
        }
    }

    @Override // X.InterfaceC19710611xN
    public final void LIZ(FrameLayout content, boolean z) {
        int i;
        AvatarImageView avatarImageView;
        Intrinsics.checkNotNullParameter(content, "content");
        if (z) {
            i = R.layout.__res_0x7f0d1f96;
        } else {
            i = R.layout.__res_0x7f0d1f95;
        }
        this.a = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(content.getContext()), i, content, true);
        if (this.l == null) {
            this.l = content.getContext();
        }
        View view = this.a;
        LiveCircleView liveCircleView = null;
        if (view != null) {
            avatarImageView = (AvatarImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.m84);
        } else {
            avatarImageView = null;
        }
        this.b = avatarImageView;
        View view2 = this.a;
        if (view2 != null) {
            liveCircleView = (LiveCircleView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.m83);
        }
        this.c = liveCircleView;
    }

    @Override // X.InterfaceC19710611xN
    public final void LJIIL(FrameLayout content, boolean z) {
        int i;
        TextView textView;
        CardView cardView;
        LivePlayerView livePlayerView;
        SimpleDraweeView simpleDraweeView;
        Intrinsics.checkNotNullParameter(content, "content");
        if (z) {
            i = R.layout.__res_0x7f0d1f98;
        } else {
            i = R.layout.__res_0x7f0d1f97;
        }
        this.e = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(content.getContext()), i, content, true);
        if (this.l == null) {
            this.l = content.getContext();
        }
        View view = this.e;
        ImageView imageView = null;
        if (view != null) {
            textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.o2w);
        } else {
            textView = null;
        }
        this.g = textView;
        View view2 = this.e;
        if (view2 != null) {
            cardView = (CardView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.fk8);
        } else {
            cardView = null;
        }
        this.f = cardView;
        View view3 = this.e;
        if (view3 != null) {
            livePlayerView = (LivePlayerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.o2s);
        } else {
            livePlayerView = null;
        }
        this.h = livePlayerView;
        View view4 = this.e;
        if (view4 != null) {
            simpleDraweeView = (SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.o2q);
        } else {
            simpleDraweeView = null;
        }
        this.i = simpleDraweeView;
        View view5 = this.e;
        if (view5 != null) {
            imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view5, R.id.o2r);
        }
        this.j = imageView;
    }

    @Override // X.InterfaceC19710611xN
    public final void LJFF(InterfaceC19711611xX room, IFeedPlayerController feedPlayerController) throws NumberFormatException {
        Room room2;
        String title;
        String size;
        String uri;
        List<String> urls;
        int i;
        User owner;
        ImageModel avatarMedium;
        User owner2;
        ImageModel avatarMedium2;
        User owner3;
        ImageModel avatarMedium3;
        User owner4;
        ImageModel avatarMedium4;
        float fDip2Px;
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2;
        ViewGroup.LayoutParams layoutParams3;
        Resources resources;
        Configuration configuration;
        StreamUrl streamUrl;
        LiveCoreSDKData liveCoreSDKData;
        String uri2;
        List<String> urls2;
        int i2;
        int i3;
        ImageModel cover;
        ImageModel cover2;
        ImageModel cover3;
        ImageModel cover4;
        String title2;
        Intrinsics.checkNotNullParameter(room, "room");
        Intrinsics.checkNotNullParameter(feedPlayerController, "feedPlayerController");
        C266140AOj c266140AOj = (C266140AOj) ModelUtilsKt.LIZ(C266140AOj.class, room);
        if (c266140AOj != null) {
            room2 = c266140AOj.LIZ;
        } else {
            room2 = null;
        }
        this.k = room2;
        if (feedPlayerController instanceof C20233013zR) {
            this.f5532m = (C20233013zR) feedPlayerController;
        }
        StringBuilder sb = StringBuilderCache.get();
        Room room3 = this.k;
        if (room3 != null) {
            title = room3.getTitle();
        } else {
            title = null;
        }
        sb.append(title);
        sb.append("  bind");
        DebugLog.LIZLLL("LiveCard", StringBuilderCache.release(sb));
        TextView textView = this.g;
        if (textView != null) {
            Room room4 = this.k;
            if (room4 != null) {
                title2 = room4.getTitle();
            } else {
                title2 = null;
            }
            textView.setText(title2);
        }
        SimpleDraweeView simpleDraweeView = this.i;
        int i4 = 0;
        if (simpleDraweeView != null) {
            com.bytedance.android.gamecp.host_api.model.ImageModel imageModel = new com.bytedance.android.gamecp.host_api.model.ImageModel();
            Room room5 = this.k;
            if (room5 != null && (cover4 = room5.getCover()) != null) {
                uri2 = cover4.getUri();
            } else {
                uri2 = null;
            }
            imageModel.setUri(uri2);
            Room room6 = this.k;
            if (room6 != null && (cover3 = room6.getCover()) != null) {
                urls2 = cover3.getUrls();
            } else {
                urls2 = null;
            }
            imageModel.setUrls(urls2);
            Room room7 = this.k;
            if (room7 != null && (cover2 = room7.getCover()) != null) {
                i2 = cover2.width;
            } else {
                i2 = 0;
            }
            imageModel.setWidth(i2);
            Room room8 = this.k;
            if (room8 != null && (cover = room8.getCover()) != null) {
                i3 = cover.height;
            } else {
                i3 = 0;
            }
            imageModel.setHeight(i3);
            C0L54.LIZ(simpleDraweeView, imageModel);
        }
        Room room9 = this.k;
        if (room9 != null && (streamUrl = room9.getStreamUrl()) != null && (liveCoreSDKData = streamUrl.getLiveCoreSDKData()) != null) {
            size = liveCoreSDKData.getSize();
        } else {
            size = null;
        }
        if (size != null && size.length() != 0) {
            List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) size, new String[]{"x"}, false, 0, 6, (Object) null);
            if (listSplit$default.size() >= 2) {
                try {
                    int i5 = Integer.parseInt((String) listSplit$default.get(0));
                    int i6 = Integer.parseInt((String) listSplit$default.get(1));
                    if (i6 != 0 && i5 != 0) {
                        Context context = this.l;
                        if (context != null && (resources = context.getResources()) != null && (configuration = resources.getConfiguration()) != null && configuration.orientation == 2) {
                            Context context2 = this.l;
                            Intrinsics.checkNotNull(context2);
                            fDip2Px = UIUtils.dip2Px(context2, 339.0f);
                        } else {
                            float fLIZ = C0BT1.LIZ();
                            Context context3 = this.l;
                            Intrinsics.checkNotNull(context3);
                            fDip2Px = fLIZ - UIUtils.dip2Px(context3, 36.0f);
                        }
                        float f = (i6 * fDip2Px) / i5;
                        Context context4 = this.l;
                        Intrinsics.checkNotNull(context4);
                        float fDip2Px2 = UIUtils.dip2Px(context4, 260.0f);
                        if (f > fDip2Px2) {
                            f = fDip2Px2;
                        }
                        if (fDip2Px > 0.0f && f > 0.0f) {
                            CardView cardView = this.f;
                            if (cardView != null) {
                                layoutParams = cardView.getLayoutParams();
                                if (layoutParams != null) {
                                    layoutParams.width = (int) fDip2Px;
                                    layoutParams.height = (int) f;
                                }
                            } else {
                                layoutParams = null;
                            }
                            CardView cardView2 = this.f;
                            if (cardView2 != null) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(cardView2, layoutParams);
                            }
                            LivePlayerView livePlayerView = this.h;
                            if (livePlayerView != null) {
                                layoutParams2 = livePlayerView.getLayoutParams();
                                if (layoutParams2 != null) {
                                    layoutParams2.width = (int) fDip2Px;
                                    layoutParams2.height = (int) f;
                                }
                            } else {
                                layoutParams2 = null;
                            }
                            LivePlayerView livePlayerView2 = this.h;
                            if (livePlayerView2 != null) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(livePlayerView2, layoutParams2);
                            }
                            SimpleDraweeView simpleDraweeView2 = this.i;
                            if (simpleDraweeView2 != null) {
                                layoutParams3 = simpleDraweeView2.getLayoutParams();
                                if (layoutParams3 != null) {
                                    layoutParams3.width = (int) fDip2Px;
                                    layoutParams3.height = (int) f;
                                }
                            } else {
                                layoutParams3 = null;
                            }
                            SimpleDraweeView simpleDraweeView3 = this.i;
                            if (simpleDraweeView3 != null) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(simpleDraweeView3, layoutParams3);
                            }
                        }
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.gam3.se.str.car.liv680", "res9medcon4", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        }
        AvatarImageView avatarImageView = this.b;
        if (avatarImageView != null) {
            com.bytedance.android.gamecp.host_api.model.ImageModel imageModel2 = new com.bytedance.android.gamecp.host_api.model.ImageModel();
            Room room10 = this.k;
            if (room10 != null && (owner4 = room10.getOwner()) != null && (avatarMedium4 = owner4.getAvatarMedium()) != null) {
                uri = avatarMedium4.getUri();
            } else {
                uri = null;
            }
            imageModel2.setUri(uri);
            Room room11 = this.k;
            if (room11 != null && (owner3 = room11.getOwner()) != null && (avatarMedium3 = owner3.getAvatarMedium()) != null) {
                urls = avatarMedium3.getUrls();
            } else {
                urls = null;
            }
            imageModel2.setUrls(urls);
            Room room12 = this.k;
            if (room12 != null && (owner2 = room12.getOwner()) != null && (avatarMedium2 = owner2.getAvatarMedium()) != null) {
                i = avatarMedium2.width;
            } else {
                i = 0;
            }
            imageModel2.setWidth(i);
            Room room13 = this.k;
            if (room13 != null && (owner = room13.getOwner()) != null && (avatarMedium = owner.getAvatarMedium()) != null) {
                i4 = avatarMedium.height;
            }
            imageModel2.setHeight(i4);
            C0L54.LIZ(avatarImageView, imageModel2);
        }
        LiveCircleView liveCircleView = this.c;
        if (liveCircleView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(liveCircleView, new ACListenerS40S0100000_2(this, 149));
        }
        if (this.d == null) {
            this.d = new C0YU2(true, this.b, null, this.c);
        }
        C0YU2 c0yu2 = this.d;
        if (c0yu2 != null) {
            c0yu2.LJFF();
        }
        CardView cardView3 = this.f;
        if (cardView3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(cardView3, new ACListenerS40S0100000_2(this, MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO));
        }
        ImageView imageView = this.j;
        if (imageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS40S0100000_2(this, 148));
        }
        LJIILJJIL();
    }
}
