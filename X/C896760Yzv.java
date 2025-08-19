package X;

import Y.ACListenerS22S0300000_21;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS7S0301000_21;
import android.animation.Animator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.airbnb.lottie.ImageAssetDelegate;
import com.airbnb.lottie.LottieAnimationView;
import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.LottieCompositionFactory;
import com.airbnb.lottie.LottieImageAsset;
import com.airbnb.lottie.LottieListener;
import com.airbnb.lottie.LottieTask;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.geckox.utils.ResLoadUtils;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.ScaleType;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.service.AccountService;
import com.ss.android.ugc.aweme.account.service.IAccountService;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.discover.mixfeed.player.video.SearchVideoView;
import com.ss.android.ugc.aweme.discover.model.Commodity;
import com.ss.android.ugc.aweme.discover.model.DislikeInfoList;
import com.ss.android.ugc.aweme.discover.model.FreeChargeInfoStruct;
import com.ss.android.ugc.aweme.discover.model.GoodsCardFrameStruct;
import com.ss.android.ugc.aweme.discover.model.LongPressPanel;
import com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity;
import com.ss.android.ugc.aweme.feed.ui.LongPressLayout;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.search.components.filter.FilterViewModel;
import com.ss.android.ugc.aweme.search.mob.BaseSearchResultMobEvent;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.mob.SearchFeedBackEntranceShowMobEvent;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.io.File;
import java.io.FileInputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0Yzv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C896760Yzv implements InterfaceC889750Yoc {
    public final View LIZ;
    public final Fragment LIZIZ;
    public final boolean LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final ViewGroup LJI;
    public final ViewGroup LJII;
    public final LottieAnimationView LJIIIIZZ;
    public final ImageView LJIIIZ;
    public final ViewGroup LJIIJ;
    public final LinearLayout LJIIJJI;
    public final ViewGroup LJIIL;
    public final ViewGroup LJIILIIL;
    public final SmartImageView LJIILJJIL;
    public SearchAggregateCommodity LJIILL;
    public ItemMobParam LJIILLIIL;
    public final FilterViewModel LJIIZILJ;
    public final C896770Yzw LJIJ;

    @Override // X.InterfaceC889750Yoc
    public final void LJ() {
        ViewGroup viewGroup = this.LJI;
        if (viewGroup != null) {
            viewGroup.setVisibility(8);
        }
        ViewGroup viewGroup2 = this.LJIILIIL;
        if (viewGroup2 != null) {
            viewGroup2.setVisibility(8);
        }
    }

    public final void LJI() {
        SearchVideoView searchVideoView;
        LongPressLayout longPressLayout;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(this.LIZ, null);
        if (!this.LIZJ && (searchVideoView = (SearchVideoView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZ, R.id._4aw_res_0x7f0ac4cc)) != null && (longPressLayout = searchVideoView.k) != null) {
            longPressLayout.setListener(null);
        }
    }

    public final void LJIIJ() {
        ViewGroup viewGroup = this.LJI;
        if (viewGroup != null) {
            viewGroup.setVisibility(0);
        }
        ViewGroup viewGroup2 = this.LJII;
        if (viewGroup2 != null) {
            viewGroup2.setVisibility(8);
        }
        LottieAnimationView lottieAnimationView = this.LJIIIIZZ;
        if (lottieAnimationView != null) {
            lottieAnimationView.setVisibility(8);
        }
        ViewGroup viewGroup3 = this.LJIIJ;
        if (viewGroup3 != null) {
            viewGroup3.setVisibility(8);
        }
        ViewGroup viewGroup4 = this.LJIILIIL;
        if (viewGroup4 != null) {
            viewGroup4.setVisibility(0);
        }
        ImageView imageView = this.LJIIIZ;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
    }

    public final void LJIIJJI() {
        ViewGroup viewGroup = this.LJI;
        if (viewGroup != null && viewGroup.getVisibility() == 8) {
            return;
        }
        View view = this.LIZ;
        if (view != null) {
            view.getContext();
        }
        if (ABManager.getInstance().getIntValue(true, "ecom_search_long_press_dismiss", 31744, 0) == 1) {
            Animation animationLoadAnimation = AnimationUtils.loadAnimation(this.LIZ.getContext(), R.anim.__res_0x7f0102a7);
            ViewGroup viewGroup2 = this.LJI;
            if (viewGroup2 != null) {
                viewGroup2.startAnimation(animationLoadAnimation);
            }
        }
        ViewGroup viewGroup3 = this.LJI;
        if (viewGroup3 != null) {
            viewGroup3.setVisibility(8);
        }
    }

    public static String LJII(SearchAggregateCommodity searchAggregateCommodity) {
        Integer resultType;
        String str;
        if (searchAggregateCommodity != null && (resultType = searchAggregateCommodity.getResultType()) != null && resultType.intValue() == 99) {
            Map<String, Object> logInfo = searchAggregateCommodity.getLogInfo();
            Object obj = null;
            if (logInfo != null) {
                obj = logInfo.get("search_result_id");
            }
            if (!(obj instanceof String) || (str = (String) obj) == null) {
                return "";
            }
            return str;
        }
        return C0YNF.LJIIIIZZ(searchAggregateCommodity);
    }

    @Override // X.InterfaceC889750Yoc
    public final void LIZIZ(Long l) {
        ViewGroup viewGroup = this.LJIILIIL;
        if (viewGroup != null && viewGroup.getVisibility() == 0) {
            return;
        }
        ViewGroup viewGroup2 = this.LJII;
        if (viewGroup2 != null && viewGroup2.getVisibility() == 0) {
            return;
        }
        SearchAggregateCommodity searchAggregateCommodity = this.LJIILL;
        if (searchAggregateCommodity != null && Long.valueOf(searchAggregateCommodity.getDocId()).equals(l)) {
            return;
        }
        LJIIJJI();
    }

    public static String LJIIIIZZ(SearchAggregateCommodity searchAggregateCommodity) {
        Integer resultType;
        String str;
        if (C0YNF.LJIIZILJ(searchAggregateCommodity)) {
            return "live_ing_ad";
        }
        if (C0YNF.LJIJ(searchAggregateCommodity)) {
            return "video_ad_qianchuan";
        }
        if (C0YNF.LJIJI(searchAggregateCommodity)) {
            return "video_ad_303";
        }
        if (C0YNF.LJIILLIIL(searchAggregateCommodity)) {
            return "commodity_ad";
        }
        if (searchAggregateCommodity != null && (resultType = searchAggregateCommodity.getResultType()) != null && resultType.intValue() == 99) {
            Map<String, Object> logInfo = searchAggregateCommodity.getLogInfo();
            Object obj = null;
            if (logInfo != null) {
                obj = logInfo.get("token_type");
            }
            if (!(obj instanceof String) || (str = (String) obj) == null) {
                return "";
            }
            return str;
        }
        return C0YNF.LJIILL(searchAggregateCommodity);
    }

    @Override // X.InterfaceC889750Yoc
    public final boolean LIZJ(SearchAggregateCommodity searchAggregateCommodity) {
        String name;
        FreeChargeInfoStruct freeChargeInfo;
        String absolutePath;
        File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir;
        Commodity commodity;
        Commodity commodity2;
        String str = this.LJFF;
        StringBuilder sb = new StringBuilder("name ");
        GoodsCardFrameStruct goodsCardFrameStruct = null;
        if (searchAggregateCommodity != null && (commodity2 = searchAggregateCommodity.getCommodity()) != null) {
            name = commodity2.getName();
        } else {
            name = null;
        }
        sb.append(name);
        C1181120gjT.LIZ(str, sb.toString());
        if (searchAggregateCommodity != null && (commodity = searchAggregateCommodity.getCommodity()) != null) {
            freeChargeInfo = commodity.getFreeChargeInfo();
        } else {
            freeChargeInfo = null;
        }
        if (freeChargeInfo != null) {
            return false;
        }
        if (searchAggregateCommodity != null) {
            goodsCardFrameStruct = searchAggregateCommodity.getGoodsCardFrameStruct();
        }
        if (goodsCardFrameStruct == null) {
            return true;
        }
        ViewGroup viewGroup = this.LJI;
        if (viewGroup != null && viewGroup.getVisibility() == 0) {
            C1181120gjT.LIZ(this.LJFF, "longPressLayout?.visibility == View.VISIBLE");
            return true;
        }
        try {
            Context context = this.LIZ.getContext();
            if (context == null || (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context)) == null || (absolutePath = fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir.getAbsolutePath()) == null) {
                absolutePath = "";
            }
            StringBuilder sb2 = new StringBuilder();
            sb2.append(absolutePath);
            String str2 = File.separator;
            sb2.append(str2);
            sb2.append("offlineX");
            File file = new File(sb2.toString());
            C1181120gjT.LIZ(this.LJFF, "rootDirFile " + file.getPath());
            String channelPath = ResLoadUtils.getChannelPath(file, C1532150pre.LJ.LIZ(), "ecom_search_resources_native");
            C1181120gjT.LIZ(this.LJFF, "resourcePath " + channelPath);
            if (channelPath != null && channelPath.length() != 0) {
                final String str3 = channelPath + str2 + "user_guide_long_press" + str2 + "images";
                String str4 = channelPath + str2 + "user_guide_long_press" + str2 + "user_guide_long_press.json";
                LottieAnimationView lottieAnimationView = this.LJIIIIZZ;
                if (lottieAnimationView != null) {
                    lottieAnimationView.setImageAssetDelegate(new ImageAssetDelegate() { // from class: X.0fel
                        @Override // com.airbnb.lottie.ImageAssetDelegate
                        public final Bitmap fetchBitmap(LottieImageAsset lottieImageAsset) {
                            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(new File(str3, lottieImageAsset.getFileName()).getAbsolutePath());
                        }
                    });
                }
                LottieTask<LottieComposition> lottieTaskFromJsonInputStream = LottieCompositionFactory.fromJsonInputStream(new FileInputStream(str4), "cachelongpresslottie");
                lottieTaskFromJsonInputStream.addListener(new LottieListener() { // from class: X.0Yzx
                    @Override // com.airbnb.lottie.LottieListener
                    public final void onResult(Object obj) {
                        String curUserId;
                        IAccountUserService iAccountUserServiceUserService;
                        LottieComposition lottieComposition = (LottieComposition) obj;
                        C1181120gjT.LIZ(this.LIZ.LJFF, "LottieCompositionFactory addListener");
                        C896760Yzv c896760Yzv = this.LIZ;
                        ViewGroup viewGroup2 = c896760Yzv.LJI;
                        if (viewGroup2 != null) {
                            viewGroup2.setVisibility(0);
                        }
                        ViewGroup viewGroup3 = c896760Yzv.LJII;
                        if (viewGroup3 != null) {
                            viewGroup3.setVisibility(0);
                        }
                        LottieAnimationView lottieAnimationView2 = c896760Yzv.LJIIIIZZ;
                        if (lottieAnimationView2 != null) {
                            lottieAnimationView2.setVisibility(0);
                        }
                        ImageView imageView = c896760Yzv.LJIIIZ;
                        if (imageView != null) {
                            imageView.setVisibility(8);
                        }
                        ViewGroup viewGroup4 = c896760Yzv.LJIIJ;
                        if (viewGroup4 != null) {
                            viewGroup4.setVisibility(8);
                        }
                        ViewGroup viewGroup5 = c896760Yzv.LJIILIIL;
                        if (viewGroup5 != null) {
                            viewGroup5.setVisibility(8);
                        }
                        LottieAnimationView lottieAnimationView3 = this.LIZ.LJIIIIZZ;
                        if (lottieAnimationView3 != null) {
                            lottieAnimationView3.setComposition(lottieComposition);
                        }
                        LottieAnimationView lottieAnimationView4 = this.LIZ.LJIIIIZZ;
                        if (lottieAnimationView4 != null) {
                            lottieAnimationView4.setRepeatCount(-1);
                        }
                        C896760Yzv c896760Yzv2 = this.LIZ;
                        LottieAnimationView lottieAnimationView5 = c896760Yzv2.LJIIIIZZ;
                        if (lottieAnimationView5 != null) {
                            lottieAnimationView5.addAnimatorListener(c896760Yzv2.LJIJ);
                        }
                        LottieAnimationView lottieAnimationView6 = this.LIZ.LJIIIIZZ;
                        if (lottieAnimationView6 != null) {
                            lottieAnimationView6.playAnimation();
                        }
                        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                        QmiHandler.setName2(transmitHandler, "SearchCommodityLongPressContent$loadLottie$2_onResult_handler");
                        final C896760Yzv c896760Yzv3 = this.LIZ;
                        transmitHandler.postDelayed(new Runnable() { // from class: X.0Z00
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                LottieAnimationView lottieAnimationView7 = c896760Yzv3.LJIIIIZZ;
                                if (lottieAnimationView7 != null) {
                                    lottieAnimationView7.cancelAnimation();
                                }
                            }
                        }, 5000L);
                        StringBuilder sb3 = StringBuilderCache.get();
                        C896760Yzv c896760Yzv4 = this.LIZ;
                        c896760Yzv4.getClass();
                        IAccountService iAccountServiceLIZLLL = AccountService.LIZLLL();
                        if (iAccountServiceLIZLLL != null && (iAccountUserServiceUserService = iAccountServiceLIZLLL.userService()) != null && iAccountUserServiceUserService.isLogin()) {
                            curUserId = iAccountUserServiceUserService.getCurUserId();
                        } else {
                            curUserId = c896760Yzv4.LIZLLL;
                        }
                        sb3.append(curUserId);
                        sb3.append('_');
                        sb3.append(this.LIZ.LJ);
                        C2201991Azy.LJ().LJIIJ(Boolean.TRUE, StringBuilderCache.release(sb3));
                    }
                });
                lottieTaskFromJsonInputStream.addFailureListener(new LottieListener() { // from class: X.0Yzy
                    @Override // com.airbnb.lottie.LottieListener
                    public final void onResult(Object obj) {
                        ViewGroup viewGroup2 = this.LIZ.LJI;
                        if (viewGroup2 != null) {
                            ViewExtensionsKt.LJIIJJI(viewGroup2, false);
                        }
                        C1181120gjT.LIZ(this.LIZ.LJFF, "lottieGeckoJsonFile 解析失败");
                    }
                });
                return true;
            }
            C1181120gjT.LIZ(this.LJFF, "resourcePath is null");
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.com5.hol.opt.sea449", "lolot", "java/lang/Exception", ProfileManager.VERSION);
            C1181120gjT.LIZ(this.LJFF, "lottie 播放失败 " + e);
            return true;
        }
    }

    public final void LJFF(String str, SmartImageView smartImageView) {
        if (smartImageView != null && str != null && !StringsKt__StringsKt.isBlank(str)) {
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(new C2226908hE(str, CollectionsKt__CollectionsJVMKt.listOf(str)));
            lightenImageRequestBuilderLoad.callerId(this.LJFF);
            lightenImageRequestBuilderLoad.actualImageScaleType(ScaleType.CENTER_CROP);
            lightenImageRequestBuilderLoad.into(smartImageView);
            lightenImageRequestBuilderLoad.display();
        }
    }

    public final void LJIIIZ(BaseSearchResultMobEvent<?> baseSearchResultMobEvent, ItemMobParam itemMobParam) {
        baseSearchResultMobEvent.LJJLL(itemMobParam.LJIIL);
        baseSearchResultMobEvent.LJJZ(itemMobParam.LJFF);
        baseSearchResultMobEvent.LJJLIIIJL(itemMobParam.LJIILLIIL);
        baseSearchResultMobEvent.LJJLIIIJ(itemMobParam.LJIILJJIL);
        baseSearchResultMobEvent.LJJIJIIJI(C0YNF.LIZLLL(this.LIZ.getContext()));
        baseSearchResultMobEvent.LJJLIIJ(Integer.valueOf(itemMobParam.LJIIZILJ));
    }

    /* JADX WARN: Type inference failed for: r0v21, types: [X.0Yzw] */
    public C896760Yzv(View itemView, Fragment fragment, boolean z) {
        ViewGroup viewGroup;
        LottieAnimationView lottieAnimationView;
        ImageView imageView;
        ViewGroup viewGroup2;
        LinearLayout linearLayout;
        ViewGroup viewGroup3;
        ViewGroup viewGroup4;
        SmartImageView smartImageView;
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.LIZ = itemView;
        this.LIZIZ = fragment;
        this.LIZJ = z;
        this.LIZLLL = "FAKE_USER";
        this.LJ = "BEGINNER_GUIDE";
        this.LJFF = "SearchCommodityLongPressContent";
        ViewGroup viewGroup5 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.p2u);
        this.LJI = viewGroup5;
        FilterViewModel filterViewModelLIZIZ = null;
        if (viewGroup5 != null) {
            viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup5, R.id.p2s);
        } else {
            viewGroup = null;
        }
        this.LJII = viewGroup;
        if (viewGroup5 != null) {
            lottieAnimationView = (LottieAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup5, R.id.p2t);
        } else {
            lottieAnimationView = null;
        }
        this.LJIIIIZZ = lottieAnimationView;
        if (viewGroup5 != null) {
            imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup5, R.id.p2v);
        } else {
            imageView = null;
        }
        this.LJIIIZ = imageView;
        if (viewGroup5 != null) {
            viewGroup2 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup5, R.id.ieb);
        } else {
            viewGroup2 = null;
        }
        this.LJIIJ = viewGroup2;
        if (viewGroup5 != null) {
            linearLayout = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup5, R.id.iek);
        } else {
            linearLayout = null;
        }
        this.LJIIJJI = linearLayout;
        if (viewGroup5 != null) {
            viewGroup3 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup5, R.id.iqo);
        } else {
            viewGroup3 = null;
        }
        this.LJIIL = viewGroup3;
        if (viewGroup5 != null) {
            viewGroup4 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup5, R.id.f8o);
        } else {
            viewGroup4 = null;
        }
        this.LJIILIIL = viewGroup4;
        if (viewGroup5 != null) {
            smartImageView = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup5, R.id.iqm);
        } else {
            smartImageView = null;
        }
        this.LJIILJJIL = smartImageView;
        if (fragment != null && C888150Ym2.LIZIZ(fragment)) {
            filterViewModelLIZIZ = C1187770guC.LIZIZ(fragment);
        }
        this.LJIIZILJ = filterViewModelLIZIZ;
        this.LJIJ = new Animator.AnimatorListener() { // from class: X.0Yzw
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                C1181120gjT.LIZ(this.a.LJFF, "onAnimationStart");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                C1181120gjT.LIZ(this.a.LJFF, "onAnimationEnd");
                this.a.LJIIJJI();
                LottieAnimationView lottieAnimationView2 = this.a.LJIIIIZZ;
                if (lottieAnimationView2 != null) {
                    lottieAnimationView2.removeAllAnimatorListeners();
                }
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) {
                ViewGroup viewGroup6;
                Intrinsics.checkNotNullParameter(animation, "animation");
                C1181120gjT.LIZ(this.a.LJFF, "onAnimationCancel");
                ViewGroup viewGroup7 = this.a.LJIIJ;
                if ((viewGroup7 != null && viewGroup7.getVisibility() == 0) || ((viewGroup6 = this.a.LJIILIIL) != null && viewGroup6.getVisibility() == 0)) {
                    ViewGroup viewGroup8 = this.a.LJII;
                    if (viewGroup8 != null) {
                        viewGroup8.setVisibility(8);
                    }
                    LottieAnimationView lottieAnimationView2 = this.a.LJIIIIZZ;
                    if (lottieAnimationView2 != null) {
                        lottieAnimationView2.setVisibility(8);
                    }
                } else {
                    this.a.LJIIJJI();
                }
                LottieAnimationView lottieAnimationView3 = this.a.LJIIIIZZ;
                if (lottieAnimationView3 != null) {
                    lottieAnimationView3.removeAllAnimatorListeners();
                }
            }
        };
    }

    /* JADX WARN: Removed duplicated region for block: B:61:0x00ea  */
    @Override // X.InterfaceC889750Yoc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity r8, com.ss.android.ugc.aweme.search.mob.ItemMobParam r9, final boolean r10) {
        /*
            r7 = this;
            r2 = 0
            if (r8 == 0) goto Lee
            com.ss.android.ugc.aweme.discover.model.GoodsCardFrameStruct r0 = r8.getGoodsCardFrameStruct()
            if (r0 == 0) goto Lee
            if (r8 == 0) goto L46
            java.lang.Integer r0 = r8.getResultType()
            if (r0 == 0) goto L46
            int r1 = r0.intValue()
            r0 = 99
            if (r1 != r0) goto L46
            com.ss.android.ugc.aweme.discover.model.SearchShopWindowControlInfo r0 = r8.getControlInfo()
            if (r0 == 0) goto L3f
            if (r8 == 0) goto L3f
            com.ss.android.ugc.aweme.discover.model.SearchShopWindowControlInfo r0 = r8.getControlInfo()
            if (r0 == 0) goto L3f
            boolean r0 = r0.getHasLynxLongPressAbility()
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            if (r0 == 0) goto L3f
            if (r8 == 0) goto L46
            com.ss.android.ugc.aweme.discover.model.SearchShopWindowControlInfo r0 = r8.getControlInfo()
            if (r0 == 0) goto L46
            boolean r0 = r0.getHasLynxLongPressAbility()
            if (r0 != 0) goto L46
        L3f:
            r7.LJIIJJI()
            r7.LJI()
            return
        L46:
            r7.LJIILL = r8
            r7.LJIILLIIL = r9
            com.ss.android.ugc.aweme.search.components.filter.FilterViewModel r0 = r7.LJIIZILJ
            r6 = 95
            java.lang.String r5 = ""
            if (r0 == 0) goto Lea
            java.util.HashMap<java.lang.String, java.lang.Boolean> r4 = r0.f12090t
            if (r4 == 0) goto Lea
            java.lang.StringBuilder r3 = com.bytedance.memoryx.StringBuilderCache.get()
            if (r9 == 0) goto L60
            java.lang.String r0 = r9.LJIIL
            if (r0 != 0) goto L61
        L60:
            r0 = r5
        L61:
            r3.append(r0)
            r3.append(r6)
            if (r8 == 0) goto Le8
            long r0 = r8.getDocId()
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
        L71:
            r3.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r3)
            java.lang.Object r1 = r4.get(r0)
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto Lea
            java.lang.String r4 = r7.LJFF
            java.lang.StringBuilder r3 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "searchid_doc_id "
            r3.append(r0)
            if (r9 == 0) goto L96
            java.lang.String r0 = r9.LJIIL
            if (r0 == 0) goto L96
            r5 = r0
        L96:
            r3.append(r5)
            r3.append(r6)
            if (r8 == 0) goto Le6
            long r0 = r8.getDocId()
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
        La6:
            r3.append(r0)
            java.lang.String r0 = " name "
            r3.append(r0)
            if (r8 == 0) goto Lba
            com.ss.android.ugc.aweme.discover.model.Commodity r0 = r8.getCommodity()
            if (r0 == 0) goto Lba
            java.lang.String r2 = r0.getName()
        Lba:
            r3.append(r2)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r3)
            X.C1181120gjT.LIZ(r4, r0)
            r7.LJIIJ()
        Lc7:
            X.051c r2 = new X.051c
            r2.<init>()
            android.view.View r0 = r7.LIZ
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(r0, r2)
            boolean r0 = r7.LIZJ
            if (r0 != 0) goto Le5
            android.view.View r1 = r7.LIZ
            r0 = 2131412172(0x7f0ac4cc, float:1.844553E38)
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r1, r0)
            com.ss.android.ugc.aweme.discover.mixfeed.player.video.SearchVideoView r0 = (com.ss.android.ugc.aweme.discover.mixfeed.player.video.SearchVideoView) r0
            if (r0 == 0) goto Le5
            r0.setPressLayoutLongListener(r2)
        Le5:
            return
        Le6:
            r0 = r2
            goto La6
        Le8:
            r0 = r2
            goto L71
        Lea:
            r7.LJIIJJI()
            goto Lc7
        Lee:
            r7.LJIIJJI()
            r7.LJI()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C896760Yzv.LIZ(com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity, com.ss.android.ugc.aweme.search.mob.ItemMobParam, boolean):void");
    }

    @Override // X.InterfaceC889750Yoc
    public final void LIZLLL(boolean z, Long l, Commodity commodity) throws Resources.NotFoundException {
        int size;
        float f;
        float f2;
        String dislikeReason;
        String iconHeaderUrl;
        GoodsCardFrameStruct goodsCardFrameStruct;
        LongPressPanel longPressPanel;
        List<DislikeInfoList> dislikeInfoList;
        DislikeInfoList dislikeInfoList2;
        GoodsCardFrameStruct goodsCardFrameStruct2;
        LongPressPanel longPressPanel2;
        List<DislikeInfoList> dislikeInfoList3;
        DislikeInfoList dislikeInfoList4;
        GoodsCardFrameStruct goodsCardFrameStruct3;
        LongPressPanel longPressPanel3;
        List<DislikeInfoList> dislikeInfoList5;
        String dislikeReason2;
        GoodsCardFrameStruct goodsCardFrameStruct4;
        LongPressPanel longPressPanel4;
        List<DislikeInfoList> dislikeInfoList6;
        DislikeInfoList dislikeInfoList7;
        Commodity commodity2;
        GoodsCardFrameStruct goodsCardFrameStruct5;
        LongPressPanel longPressPanel5;
        List<DislikeInfoList> dislikeInfoList8;
        ViewGroup viewGroup;
        SearchAggregateCommodity searchAggregateCommodity = this.LJIILL;
        if (searchAggregateCommodity == null) {
            return;
        }
        if (l != null && commodity != null) {
            searchAggregateCommodity.setCommodity(commodity);
        }
        EventBusWrapper.post(new C0Z07(l));
        Animation animationLoadAnimation = AnimationUtils.loadAnimation(this.LIZ.getContext(), R.anim.__res_0x7f0102a6);
        ViewGroup viewGroup2 = this.LJI;
        if (viewGroup2 != null) {
            viewGroup2.startAnimation(animationLoadAnimation);
        }
        ViewGroup viewGroup3 = this.LJI;
        if (viewGroup3 != null) {
            viewGroup3.setVisibility(0);
        }
        ViewGroup viewGroup4 = this.LJII;
        if (viewGroup4 != null) {
            viewGroup4.setVisibility(8);
        }
        LottieAnimationView lottieAnimationView = this.LJIIIIZZ;
        if (lottieAnimationView != null) {
            lottieAnimationView.setVisibility(8);
        }
        ImageView imageView = this.LJIIIZ;
        if (imageView != null) {
            imageView.setVisibility(0);
        }
        ViewGroup viewGroup5 = this.LJIIJ;
        if (viewGroup5 != null) {
            viewGroup5.setVisibility(0);
        }
        LinearLayout linearLayout = this.LJIIJJI;
        if (linearLayout != null) {
            linearLayout.setVisibility(0);
        }
        ViewGroup viewGroup6 = this.LJIIL;
        if (viewGroup6 != null) {
            viewGroup6.setVisibility(0);
        }
        ViewGroup viewGroup7 = this.LJIILIIL;
        if (viewGroup7 != null) {
            viewGroup7.setVisibility(8);
        }
        if (C0Z05.LIZ().LIZIZ() && (viewGroup = this.LJI) != null && !viewGroup.hasOnClickListeners()) {
            ViewOnClickListenerC1206604h3 viewOnClickListenerC1206604h3 = new View.OnClickListener() { // from class: X.04h3
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view);
                    } else {
                        OperateMonitor.onClick(view, ViewOnClickListenerC1206604h3.class.getName());
                        LIZ(this, view);
                    }
                }

                public static void LIZ(ViewOnClickListenerC1206604h3 viewOnClickListenerC1206604h32, View view) {
                    String simpleName;
                    viewOnClickListenerC1206604h32.getClass();
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(viewOnClickListenerC1206604h32.toString());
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
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.com5.hol.opt.SearchCommodityLongPressContent$handleLongClick$onClickListener$1", "com_ss_android_ugc_aweme_discover_commodity_holder_optimize_SearchCommodityLongPressContent$handleLongClick$onClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            };
            ViewGroup viewGroup8 = this.LJI;
            if (viewGroup8 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewGroup8, viewOnClickListenerC1206604h3);
            }
        }
        ImageView imageView2 = this.LJIIIZ;
        if (imageView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView2, new ACListenerS40S0100000_2(this, 1845));
        }
        SearchAggregateCommodity searchAggregateCommodity2 = this.LJIILL;
        ItemMobParam itemMobParam = this.LJIILLIIL;
        LinearLayout linearLayout2 = this.LJIIJJI;
        if (linearLayout2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(linearLayout2);
        }
        if (searchAggregateCommodity2 != null && (goodsCardFrameStruct5 = searchAggregateCommodity2.getGoodsCardFrameStruct()) != null && (longPressPanel5 = goodsCardFrameStruct5.getLongPressPanel()) != null && (dislikeInfoList8 = longPressPanel5.getDislikeInfoList()) != null) {
            size = dislikeInfoList8.size();
        } else {
            size = 0;
        }
        String image = null;
        if (size <= 0) {
            LinearLayout linearLayout3 = this.LJIIJJI;
            if (linearLayout3 != null) {
                linearLayout3.setVisibility(8);
            }
        } else {
            if (size > 3) {
                size = 3;
            }
            if (z) {
                f = 8.0f;
                f2 = 12.0f;
            } else {
                f = 6.0f;
                f2 = 7.0f;
            }
            int i = 0;
            loop1: while (true) {
                int iDip2Px = 0;
                while (true) {
                    LinearLayout linearLayout4 = this.LJIIJJI;
                    if (linearLayout4 != null) {
                        View viewInflate = LayoutInflater.from(this.LIZ.getContext()).inflate(R.layout.__res_0x7f0d3162, (ViewGroup) null);
                        viewInflate.setPadding(0, (int) UIUtils.dip2Px(this.LIZ.getContext(), f), 0, (int) UIUtils.dip2Px(this.LIZ.getContext(), f));
                        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.iet);
                        if (searchAggregateCommodity2 == null || (goodsCardFrameStruct2 = searchAggregateCommodity2.getGoodsCardFrameStruct()) == null || (longPressPanel2 = goodsCardFrameStruct2.getLongPressPanel()) == null || (dislikeInfoList3 = longPressPanel2.getDislikeInfoList()) == null || (dislikeInfoList4 = dislikeInfoList3.get(i)) == null || (dislikeReason = dislikeInfoList4.getDislikeReason()) == null) {
                            dislikeReason = "";
                        }
                        textView.setText(dislikeReason);
                        SmartImageView smartImageView = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.iej);
                        if (searchAggregateCommodity2 != null && (goodsCardFrameStruct = searchAggregateCommodity2.getGoodsCardFrameStruct()) != null && (longPressPanel = goodsCardFrameStruct.getLongPressPanel()) != null && (dislikeInfoList = longPressPanel.getDislikeInfoList()) != null && (dislikeInfoList2 = dislikeInfoList.get(i)) != null) {
                            iconHeaderUrl = dislikeInfoList2.getIconHeaderUrl();
                        } else {
                            iconHeaderUrl = null;
                        }
                        LJFF(iconHeaderUrl, smartImageView);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewInflate, new ACListenerS7S0301000_21(this, searchAggregateCommodity2, itemMobParam, i, 2));
                        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
                        layoutParams.gravity = 17;
                        layoutParams.topMargin = iDip2Px;
                        linearLayout4.addView(viewInflate, layoutParams);
                    }
                    i++;
                    if (i >= size) {
                        break loop1;
                    } else if (i != 0) {
                        iDip2Px = (int) UIUtils.dip2Px(this.LIZ.getContext(), f2);
                    }
                }
            }
        }
        SearchAggregateCommodity searchAggregateCommodity3 = this.LJIILL;
        ItemMobParam itemMobParam2 = this.LJIILLIIL;
        SmartImageView smartImageView2 = this.LJIILJJIL;
        if (searchAggregateCommodity3 != null && (commodity2 = searchAggregateCommodity3.getCommodity()) != null) {
            image = commodity2.getImage();
        }
        LJFF(image, smartImageView2);
        ViewGroup viewGroup9 = this.LJIIL;
        if (viewGroup9 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewGroup9, new ACListenerS22S0300000_21(searchAggregateCommodity3, this, itemMobParam2, 6));
        }
        ViewGroup viewGroup10 = this.LJIIJ;
        if (viewGroup10 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewGroup10, new ACListenerS40S0100000_2(this, 1844));
        }
        SearchAggregateCommodity searchAggregateCommodity4 = this.LJIILL;
        ItemMobParam itemMobParam3 = this.LJIILLIIL;
        ArrayList arrayList = new ArrayList();
        if (searchAggregateCommodity4 != null && (goodsCardFrameStruct3 = searchAggregateCommodity4.getGoodsCardFrameStruct()) != null && (longPressPanel3 = goodsCardFrameStruct3.getLongPressPanel()) != null && (dislikeInfoList5 = longPressPanel3.getDislikeInfoList()) != null) {
            int size2 = dislikeInfoList5.size();
            for (int i2 = 0; i2 < size2; i2++) {
                if (searchAggregateCommodity4 == null || (goodsCardFrameStruct4 = searchAggregateCommodity4.getGoodsCardFrameStruct()) == null || (longPressPanel4 = goodsCardFrameStruct4.getLongPressPanel()) == null || (dislikeInfoList6 = longPressPanel4.getDislikeInfoList()) == null || (dislikeInfoList7 = dislikeInfoList6.get(i2)) == null || (dislikeReason2 = dislikeInfoList7.getDislikeReason()) == null) {
                    dislikeReason2 = "";
                }
                arrayList.add(dislikeReason2);
            }
        }
        if (itemMobParam3 != null) {
            SearchFeedBackEntranceShowMobEvent searchFeedBackEntranceShowMobEvent = new SearchFeedBackEntranceShowMobEvent(itemMobParam3);
            LJIIIZ(searchFeedBackEntranceShowMobEvent, itemMobParam3);
            searchFeedBackEntranceShowMobEvent.LJLI(LJII(searchAggregateCommodity4));
            searchFeedBackEntranceShowMobEvent.LJZ(LJIIIIZZ(searchAggregateCommodity4));
            searchFeedBackEntranceShowMobEvent.LJJI("feed_back_list", arrayList.toString());
            searchFeedBackEntranceShowMobEvent.post();
        }
    }
}
