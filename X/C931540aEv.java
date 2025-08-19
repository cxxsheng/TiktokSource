package X;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.widget.FrameLayout;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.feed.FeedItem;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.utils.MainThreadPostUtils;
import com.bytedance.android.livesdkapi.depend.model.live.LabelInfo;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.RoomFeedData;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.converter.BaseImageUrlModel;
import com.bytedance.lighten.core.listener.DummyImageLoadListener;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.model.AppImageUri;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.CircleImageView;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.live.ILiveOuterService;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.live.log.LiveLogParam;
import com.ss.android.ugc.aweme.live.log.LiveLogParamUtilKt;
import com.ss.android.ugc.aweme.plugin.OldPluginService;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.views.DmtGradientDrawableTextView;
import com.ss.android.ugc.aweme.xtab.newtab.experiments.LiveTabPerformanceOptEnhancedSetting;
import com.ss.android.ugc.aweme.xtab.newtab.experiments.LiveTabPerformanceOptSetting;
import com.ss.android.ugc.aweme.xtab.newtab.revisitarea.skylight.model.LiveSkyLightBizType;
import com.ss.android.ugc.aweme.xtab.newtab.revisitarea.skylight.ui.MainTabLiveSkylightCircleView;
import com.ss.android.ugc.aweme.xtab.newtab.revisitarea.skylight.util.LiveMainTabSkyLightAnimHelper;
import com.ss.android.ugc.aweme.xtab.newtab.revisitarea.skylight.util.LiveMainTabSkyLightRoomEnterHelper;
import com.ss.android.ugc.aweme.xtab.newtab.util.LiveChannelLogger;
import com.ss.android.ugc.aweme.xtab.newtab.viewmodel.LiveTabFeedCommonViewModel;
import com.ss.android.ugc.aweme.xtab.newtab.viewmodel.RevisitAreaBizTag;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aEv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C931540aEv extends AbstractC931660aF7 {
    public static final /* synthetic */ int n = 0;
    public final String c;
    public final CircleImageView d;
    public final MainTabLiveSkylightCircleView e;
    public final DmtGradientDrawableTextView f;
    public final DmtGradientDrawableTextView g;
    public final DuxTextView h;
    public final boolean i;
    public boolean j;
    public final CircleImageView k;
    public final FrameLayout l;

    /* renamed from: m, reason: collision with root package name */
    public final RunnableC931500aEr f2730m;

    @Override // X.AbstractC931660aF7
    public final void i2() {
        MainThreadPostUtils.LIZLLL(this.f2730m);
    }

    @Override // X.AbstractC931660aF7
    public final void h2() {
        if (this.j) {
            o2(false);
        }
    }

    @Override // X.AbstractC931660aF7
    public final boolean isAnimating() {
        Set<InterfaceC931650aF6> set = LiveMainTabSkyLightAnimHelper.LIZ;
        Intrinsics.checkNotNullParameter(this, "callback");
        if (LiveMainTabSkyLightAnimHelper.LIZ.contains(this) && LiveMainTabSkyLightAnimHelper.LIZ().isRunning()) {
            return true;
        }
        return false;
    }

    @Override // X.AbstractC931660aF7
    public final void j2() {
        if (this.itemView.getVisibility() != 0) {
            this.itemView.setVisibility(0);
        }
        o2(true);
    }

    @Override // X.AbstractC931660aF7
    public final void l2() {
        Set<InterfaceC931650aF6> set = LiveMainTabSkyLightAnimHelper.LIZ;
        Intrinsics.checkNotNullParameter(this, "callback");
        Set<InterfaceC931650aF6> set2 = LiveMainTabSkyLightAnimHelper.LIZ;
        set2.remove(this);
        if (set2.isEmpty()) {
            LiveMainTabSkyLightAnimHelper.LIZIZ();
        }
    }

    @Override // X.AbstractC931660aF7
    public final void onCellShow() {
        LiveSkyLightBizType liveSkyLightBizType;
        C931600aF1 c931600aF1 = this.a;
        if (c931600aF1 != null) {
            liveSkyLightBizType = c931600aF1.LIZJ;
        } else {
            liveSkyLightBizType = null;
        }
        if (liveSkyLightBizType == LiveSkyLightBizType.FAKE) {
            return;
        }
        MainThreadPostUtils.LIZJ(this.f2730m, C932210aG0.LIZJ);
    }

    @Override // X.AbstractC931660aF7
    public final void bind() {
        LiveSkyLightBizType liveSkyLightBizType;
        C931600aF1 c931600aF1 = this.a;
        if (c931600aF1 != null) {
            liveSkyLightBizType = c931600aF1.LIZJ;
        } else {
            liveSkyLightBizType = null;
        }
        if (liveSkyLightBizType == LiveSkyLightBizType.FAKE) {
            this.itemView.setVisibility(4);
            m2();
            DuxTextView duxTextView = this.h;
            if (duxTextView != null) {
                duxTextView.setText("");
                return;
            }
            return;
        }
        if (this.itemView.getVisibility() != 0) {
            this.itemView.setVisibility(0);
        }
        o2(true);
    }

    public final void m2() {
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FF1764");
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#ED3495");
        DmtGradientDrawableTextView dmtGradientDrawableTextView = this.g;
        if (dmtGradientDrawableTextView != null) {
            dmtGradientDrawableTextView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
            dmtGradientDrawableTextView.LJIL(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor, iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor2, GradientDrawable.Orientation.LEFT_RIGHT);
            dmtGradientDrawableTextView.setText("直播中");
        }
        DmtGradientDrawableTextView dmtGradientDrawableTextView2 = this.f;
        if (dmtGradientDrawableTextView2 != null) {
            dmtGradientDrawableTextView2.setVisibility(8);
        }
        DmtGradientDrawableTextView dmtGradientDrawableTextView3 = this.g;
        if (dmtGradientDrawableTextView3 != null) {
            dmtGradientDrawableTextView3.setVisibility(0);
        }
    }

    @Override // X.AbstractC931660aF7
    public final void k2() {
        LiveSkyLightBizType liveSkyLightBizType;
        InterfaceC931920aFX interfaceC931920aFX;
        LiveTabFeedCommonViewModel liveTabFeedCommonViewModelLIZ;
        MutableLiveData<Boolean> mutableLiveData;
        C931600aF1 c931600aF1 = this.a;
        if (c931600aF1 != null) {
            liveSkyLightBizType = c931600aF1.LIZJ;
        } else {
            liveSkyLightBizType = null;
        }
        if (liveSkyLightBizType != LiveSkyLightBizType.FAKE && (interfaceC931920aFX = this.b) != null && (liveTabFeedCommonViewModelLIZ = interfaceC931920aFX.LIZ()) != null && (mutableLiveData = liveTabFeedCommonViewModelLIZ.a) != null && Intrinsics.areEqual(mutableLiveData.getValue(), Boolean.TRUE)) {
            Set<InterfaceC931650aF6> set = LiveMainTabSkyLightAnimHelper.LIZ;
            LiveMainTabSkyLightAnimHelper.LIZ.add(this);
            if (!LiveMainTabSkyLightAnimHelper.LIZ().isRunning()) {
                LiveMainTabSkyLightAnimHelper.LIZ().start();
                C932530aGW.LJ("LiveMainTabSkyLightAnimHelper", "breath anim started");
            }
        }
    }

    @Override // X.AbstractC931660aF7
    public final void LLJLL() {
        LiveSkyLightBizType liveSkyLightBizType;
        LiveTabFeedCommonViewModel liveTabFeedCommonViewModelLIZ;
        MutableLiveData<RevisitAreaBizTag> mutableLiveData;
        Room room;
        LiveTabFeedCommonViewModel liveTabFeedCommonViewModelLIZ2;
        MutableLiveData<Boolean> mutableLiveData2;
        FeedItem feedItem;
        Long lValueOf;
        LabelInfo relationLabel;
        C931600aF1 c931600aF1 = this.a;
        final FeedItem feedItem2 = null;
        if (c931600aF1 != null) {
            liveSkyLightBizType = c931600aF1.LIZJ;
        } else {
            liveSkyLightBizType = null;
        }
        if (liveSkyLightBizType == LiveSkyLightBizType.FAKE) {
            return;
        }
        if (c931600aF1 != null && (feedItem = c931600aF1.LIZ) != null) {
            LiveChannelLogger liveChannelLogger = LiveChannelLogger.LIZ;
            int adapterPosition = getAdapterPosition();
            HashMap map = new HashMap();
            map.put("module_name", "live_cover");
            map.put("order", String.valueOf(adapterPosition));
            map.put("pre_enter_from_tag", LiveChannelLogger.LIZIZ);
            Room room2 = feedItem.getRoom();
            if (room2 != null) {
                map.put("anchor_id", room2.getOwnerUserIdString());
                LabelInfo labelInfo = room2.dynamicLabel;
                if (labelInfo != null) {
                    lValueOf = Long.valueOf(labelInfo.getLabelType());
                } else {
                    lValueOf = null;
                }
                map.put("tag_type", String.valueOf(lValueOf));
                RoomFeedData roomFeedData = room2.roomFeedData;
                if (roomFeedData != null && (relationLabel = roomFeedData.getRelationLabel()) != null) {
                    Long lValueOf2 = Long.valueOf(relationLabel.getLabelType());
                    if (lValueOf2.longValue() > 0) {
                        map.put("sub_tag_type", String.valueOf(lValueOf2.longValue()));
                    }
                }
            }
            LiveChannelLogger.LJIIJJI("livesdk_tab_module_click", map);
        }
        InterfaceC931920aFX interfaceC931920aFX = this.b;
        if (interfaceC931920aFX != null && (liveTabFeedCommonViewModelLIZ2 = interfaceC931920aFX.LIZ()) != null && (mutableLiveData2 = liveTabFeedCommonViewModelLIZ2.f13754t) != null) {
            mutableLiveData2.setValue(Boolean.TRUE);
        }
        InterfaceC931920aFX interfaceC931920aFX2 = this.b;
        if (interfaceC931920aFX2 != null && interfaceC931920aFX2.getContext() != null) {
            if (!LiveOuterService.LLLLLLIL().isLiveAvailable()) {
                final C1281390jLC c1281390jLC = new C1281390jLC("homepage_tablive", "live_cover", "");
                final InterfaceC931920aFX interfaceC931920aFX3 = this.b;
                C931600aF1 c931600aF12 = this.a;
                if (c931600aF12 != null) {
                    feedItem2 = c931600aF12.LIZ;
                }
                OldPluginService.createIPluginServicebyMonsterPlugin(false).reportPluginsTrigger(new String[]{"m.l.live.plugin"}, c1281390jLC);
                if (feedItem2 != null && (room = feedItem2.getRoom()) != null) {
                    final LiveLogParam liveLogParamFromRoom = LiveLogParamUtilKt.fromRoom(LiveLogParam.LJIIIZ, room);
                    liveLogParamFromRoom.LIZ = "homepage_tablive";
                    liveLogParamFromRoom.LIZIZ = "live_cover";
                    LiveOuterService.LLLLLLIL().LLIIIJ();
                    C921650Zyy.LIZ.LIZIZ("livesdk_plugin_dialog_show", liveLogParamFromRoom);
                    ILiveOuterService iLiveOuterServiceLLLLLLIL = LiveOuterService.LLLLLLIL();
                    if (iLiveOuterServiceLLLLLLIL != null) {
                        iLiveOuterServiceLLLLLLIL.LLIILZL();
                        C2329561G0p.LIZ.LJ(new InterfaceC2270331Dmu() { // from class: X.0a1o
                            @Override // X.InterfaceC2270331Dmu
                            public final void onSuccess() {
                                LiveOuterService.LLLLLLIL().LLIIIJ();
                                C921650Zyy.LIZ.LIZIZ("livesdk_plugin_dialog_load_success", liveLogParamFromRoom);
                                LiveMainTabSkyLightRoomEnterHelper.LIZIZ(interfaceC931920aFX3, feedItem2);
                            }

                            @Override // X.InterfaceC2270331Dmu
                            public final void onFail(int i) {
                                liveLogParamFromRoom.LIZ(Integer.valueOf(i), "error_code");
                                LiveOuterService.LLLLLLIL().LLIIIJ();
                                C921650Zyy.LIZ.LIZIZ("livesdk_plugin_dialog_load_fail", liveLogParamFromRoom);
                                LiveOuterService.LLLLLLIL().LLIILZL();
                                C2329561G0p.LIZ.LIZLLL(c1281390jLC);
                            }
                        }, c1281390jLC);
                    }
                }
            } else {
                InterfaceC931920aFX interfaceC931920aFX4 = this.b;
                C931600aF1 c931600aF13 = this.a;
                if (c931600aF13 != null) {
                    feedItem2 = c931600aF13.LIZ;
                }
                LiveMainTabSkyLightRoomEnterHelper.LIZIZ(interfaceC931920aFX4, feedItem2);
            }
        }
        InterfaceC931920aFX interfaceC931920aFX5 = this.b;
        if (interfaceC931920aFX5 != null && (liveTabFeedCommonViewModelLIZ = interfaceC931920aFX5.LIZ()) != null && (mutableLiveData = liveTabFeedCommonViewModelLIZ.A) != null) {
            mutableLiveData.setValue(RevisitAreaBizTag.OFTEN_WATCH);
        }
    }

    @Override // X.AbstractC931660aF7, X.InterfaceC931650aF6
    public final void LJJIJLIJ(float f) {
        MainTabLiveSkylightCircleView mainTabLiveSkylightCircleView = this.e;
        if (mainTabLiveSkylightCircleView != null) {
            mainTabLiveSkylightCircleView.setFraction(f);
        }
        if (f >= 0.5d) {
            f = Math.abs(f - 1);
        }
        float f2 = (float) ((f * (-0.1d)) + 1);
        FrameLayout frameLayout = this.l;
        if (frameLayout != null) {
            frameLayout.setScaleX(f2);
            frameLayout.setScaleY(f2);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v25, types: [X.0aEr] */
    public C931540aEv(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.c = "LiveMainTabSkylightViewHolder";
        this.d = (CircleImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.yin);
        this.e = (MainTabLiveSkylightCircleView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.mnv);
        this.f = (DmtGradientDrawableTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._1su_res_0x7f0ab4b7);
        this.g = (DmtGradientDrawableTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._1s4_res_0x7f0ab4c1);
        this.h = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.r_3_res_0x7f0a7877);
        this.i = LiveTabPerformanceOptEnhancedSetting.LIZ().LJI();
        this.k = (CircleImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.yix);
        this.l = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.lvz);
        this.f2730m = new Runnable() { // from class: X.0aEr
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                final FeedItem feedItem;
                C931540aEv c931540aEv = this.a;
                C931600aF1 c931600aF1 = c931540aEv.a;
                if (c931600aF1 != null && (feedItem = c931600aF1.LIZ) != null) {
                    LiveChannelLogger liveChannelLogger = LiveChannelLogger.LIZ;
                    final int adapterPosition = c931540aEv.getAdapterPosition();
                    if (LiveTabPerformanceOptSetting.LIZ(16)) {
                        ThreadPoolHelper.getIOExecutor().execute(new Runnable() { // from class: X.0aDH
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                LiveChannelLogger liveChannelLogger2 = LiveChannelLogger.LIZ;
                                LiveChannelLogger.LJIIJ(adapterPosition, feedItem);
                            }
                        });
                    } else {
                        LiveChannelLogger.LJIIJ(adapterPosition, feedItem);
                    }
                }
            }
        };
    }

    public final void o2(boolean z) {
        List<String> urls;
        FeedItem feedItem;
        Room room;
        RoomFeedData roomFeedData;
        LabelInfo relationLabel;
        ImageModel wholeLabel;
        List<String> list;
        String str;
        String remarkNameOrNickname;
        FeedItem feedItem2;
        Room room2;
        User owner;
        FeedItem feedItem3;
        Room room3;
        LabelInfo labelInfo;
        ImageModel wholeLabel2;
        List<String> list2;
        GenericDraweeHierarchy hierarchy;
        FeedItem feedItem4;
        Room room4;
        User owner2;
        ImageModel avatarMedium;
        InterfaceC931920aFX interfaceC931920aFX;
        LiveTabFeedCommonViewModel liveTabFeedCommonViewModelLIZ;
        MutableLiveData<Boolean> mutableLiveData;
        InterfaceC931920aFX interfaceC931920aFX2;
        LiveTabFeedCommonViewModel liveTabFeedCommonViewModelLIZ2;
        C904480ZTn<Boolean> c904480ZTn;
        this.j = false;
        if (this.i && (interfaceC931920aFX = this.b) != null && (liveTabFeedCommonViewModelLIZ = interfaceC931920aFX.LIZ()) != null && (mutableLiveData = liveTabFeedCommonViewModelLIZ.a) != null && Intrinsics.areEqual(mutableLiveData.getValue(), Boolean.FALSE) && (interfaceC931920aFX2 = this.b) != null && (liveTabFeedCommonViewModelLIZ2 = interfaceC931920aFX2.LIZ()) != null && (c904480ZTn = liveTabFeedCommonViewModelLIZ2.d) != null && Intrinsics.areEqual(c904480ZTn.getValue(), Boolean.FALSE) && z) {
            this.j = true;
            return;
        }
        UrlModel urlModel = new UrlModel();
        C931600aF1 c931600aF1 = this.a;
        if (c931600aF1 != null && (feedItem4 = c931600aF1.LIZ) != null && (room4 = feedItem4.getRoom()) != null && (owner2 = room4.getOwner()) != null && (avatarMedium = owner2.getAvatarMedium()) != null) {
            urls = avatarMedium.getUrls();
        } else {
            urls = null;
        }
        urlModel.setUrlList(urls);
        CircleImageView circleImageView = this.d;
        if (circleImageView != null && (hierarchy = circleImageView.getHierarchy()) != null) {
            hierarchy.setPlaceholderImage(R.drawable.__res_0x7f081861);
        }
        FrescoHelper.LIZIZ(this.d, AppImageUri.LJ(urlModel), null);
        DmtGradientDrawableTextView dmtGradientDrawableTextView = this.f;
        if (dmtGradientDrawableTextView != null) {
            final Context context = dmtGradientDrawableTextView.getContext();
            C931600aF1 c931600aF12 = this.a;
            if (c931600aF12 != null && (feedItem3 = c931600aF12.LIZ) != null && (room3 = feedItem3.getRoom()) != null && (labelInfo = room3.dynamicLabel) != null && (wholeLabel2 = labelInfo.getWholeLabel()) != null && (list2 = wholeLabel2.mUrls) != null) {
                LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(new BaseImageUrlModel(list2));
                lightenImageRequestBuilderLoad.with(context);
                lightenImageRequestBuilderLoad.callerId("LiveMainTabSkylightViewHolder");
                lightenImageRequestBuilderLoad.loadBitmap(new DummyImageLoadListener() { // from class: X.0aEw
                    @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                    public final void onFailed(Throwable th) {
                        if (th != null) {
                            C932530aGW.LIZLLL(this.a.c, "load skylight tag failed", th);
                        }
                        this.a.m2();
                    }

                    @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                    public final void onCompleted(Bitmap bitmap) {
                        if (bitmap == null) {
                            this.a.m2();
                            return;
                        }
                        this.a.f.setBackground(null);
                        this.a.f.setVisibility(0);
                        DmtGradientDrawableTextView dmtGradientDrawableTextView2 = this.a.g;
                        if (dmtGradientDrawableTextView2 != null) {
                            dmtGradientDrawableTextView2.setVisibility(8);
                        }
                        BitmapDrawable bitmapDrawable = new BitmapDrawable(context.getResources(), bitmap);
                        int iDip2Px = (int) UIUtils.dip2Px(context, 16.0f);
                        bitmapDrawable.setBounds(0, 0, (int) ((bitmap.getWidth() / bitmap.getHeight()) * iDip2Px), iDip2Px);
                        this.a.f.setCompoundDrawables(bitmapDrawable, null, null, null);
                    }
                });
            } else {
                m2();
            }
        }
        DuxTextView duxTextView = this.h;
        if (duxTextView != null) {
            C931600aF1 c931600aF13 = this.a;
            if (c931600aF13 == null || (feedItem2 = c931600aF13.LIZ) == null || (room2 = feedItem2.getRoom()) == null || (owner = room2.getOwner()) == null || (remarkNameOrNickname = owner.getRemarkNameOrNickname()) == null) {
                remarkNameOrNickname = "";
            }
            duxTextView.setText(remarkNameOrNickname);
        }
        C931600aF1 c931600aF14 = this.a;
        if (c931600aF14 != null && (feedItem = c931600aF14.LIZ) != null && (room = feedItem.getRoom()) != null && (roomFeedData = room.roomFeedData) != null && (relationLabel = roomFeedData.getRelationLabel()) != null && (wholeLabel = relationLabel.getWholeLabel()) != null && (list = wholeLabel.mUrls) != null && (str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) list)) != null) {
            UIUtils.setViewVisibility(this.k, 0);
            FrescoHelper.bindImage((RemoteImageView) this.k, str);
        } else {
            UIUtils.setViewVisibility(this.k, 8);
        }
        String str2 = this.c;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("tryBindInner shouldCheck:");
        sb.append(z);
        C932530aGW.LIZ(str2, StringBuilderCache.release(sb));
    }
}
