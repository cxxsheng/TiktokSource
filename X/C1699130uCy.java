package X;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.MixStatusStruct;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import com.ss.android.ugc.aweme.feed.model.search.SearchExtraStruct;
import com.ss.android.ugc.aweme.feed.model.search.SearchViewControlStruct;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.mix.model.MixVideoParam;
import com.ss.android.ugc.aweme.mix.service.IMixInternalService;
import com.ss.android.ugc.aweme.mix.service.MixInternalService;
import com.ss.android.ugc.aweme.payment.MixNewPaymentStatusType;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchBottomBarShowSwitchAB;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.ugc.aweme.MixChargeStruct;
import com.ss.ugc.aweme.MixVipInfoStruct;
import defpackage.v2;
import java.util.List;
import java.util.Set;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0uCy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1699130uCy {
    public static final IMixInternalService LIZ = MixInternalService.LJIIIIZZ();
    public static final Set<String> LIZIZ = SetsKt__SetsKt.setOf((Object[]) new String[]{"trending_page", "compilation_play", "playlist_detail", "from_playback_list", "video_playlist_play"});

    public static final boolean LIZJ() {
        return LIZ.LIZLLL();
    }

    public static final boolean LJJIII(Aweme aweme) {
        return LIZ.LJI(aweme);
    }

    public static final boolean LIZLLL(MixStruct mixStruct) {
        MixStruct.MixExtra extraData;
        if (mixStruct == null || (extraData = mixStruct.getExtraData()) == null || extraData.isAuthorSetSelfSee != 1) {
            return false;
        }
        return true;
    }

    public static final boolean LJI(Aweme aweme) {
        MixStruct mixInfo;
        if (aweme != null) {
            mixInfo = aweme.getMixInfo();
        } else {
            mixInfo = null;
        }
        return LJII(mixInfo);
    }

    public static final boolean LJII(MixStruct mixStruct) {
        if (!LJIIIZ(mixStruct) || mixStruct == null || mixStruct.mixType != 1) {
            return false;
        }
        return true;
    }

    public static final boolean LJIIIIZZ(Aweme aweme) {
        MixStruct mixInfo;
        if (aweme != null) {
            mixInfo = aweme.getMixInfo();
        } else {
            mixInfo = null;
        }
        return LJIIIZ(mixInfo);
    }

    public static final boolean LJIIIZ(MixStruct mixStruct) {
        String str;
        if (mixStruct == null || (str = mixStruct.mixId) == null || str.length() <= 0) {
            return false;
        }
        return true;
    }

    public static final boolean LJIIJJI(Aweme aweme) {
        MixStruct mixInfo;
        if (aweme != null) {
            mixInfo = aweme.getMixInfo();
        } else {
            mixInfo = null;
        }
        return LJIIL(mixInfo);
    }

    public static final boolean LJIILIIL(Aweme aweme) {
        MixStruct mixInfo;
        if (aweme != null) {
            mixInfo = aweme.getMixInfo();
        } else {
            mixInfo = null;
        }
        return LJIILJJIL(mixInfo);
    }

    public static final boolean LJIILJJIL(MixStruct mixStruct) {
        if (!LJIIIZ(mixStruct) || mixStruct == null || mixStruct.mixType != 0) {
            return false;
        }
        return true;
    }

    public static final boolean LJIILLIIL(Aweme aweme) {
        MixStruct mixInfo;
        if (aweme != null) {
            mixInfo = aweme.getMixInfo();
        } else {
            mixInfo = null;
        }
        return LJIIZILJ(mixInfo);
    }

    public static final boolean LJIJI(Aweme aweme) {
        MixStruct mixInfo;
        if (aweme != null) {
            mixInfo = aweme.getMixInfo();
        } else {
            mixInfo = null;
        }
        return LJIJJ(mixInfo);
    }

    public static final boolean LJIJJ(MixStruct mixStruct) {
        if (!LJIIIZ(mixStruct) || mixStruct == null || mixStruct.mixType != 5) {
            return false;
        }
        return true;
    }

    public static final boolean LJIL(Aweme aweme) {
        MixStruct mixInfo;
        if (aweme != null) {
            mixInfo = aweme.getMixInfo();
        } else {
            mixInfo = null;
        }
        return LJJ(mixInfo);
    }

    public static final boolean LJJ(MixStruct mixStruct) {
        if (!LJIIIZ(mixStruct) || mixStruct == null || mixStruct.mixType != 7) {
            return false;
        }
        return true;
    }

    public static final boolean LJ(Aweme aweme) {
        MixStruct mixInfo;
        MixStruct.MixExtra extraData;
        if (aweme == null || (mixInfo = aweme.getMixInfo()) == null || (extraData = mixInfo.getExtraData()) == null || extraData.chanWholeView != 1) {
            return false;
        }
        return true;
    }

    public static final boolean LJIIJ(Aweme aweme) {
        MixStruct mixInfo;
        MixStruct mixInfo2;
        if (aweme != null) {
            mixInfo = aweme.getMixInfo();
        } else {
            mixInfo = null;
        }
        if (!LJIIIZ(mixInfo) || aweme == null || (mixInfo2 = aweme.getMixInfo()) == null || mixInfo2.disableDisplay != 1) {
            return false;
        }
        return true;
    }

    public static final boolean LJIIL(MixStruct mixStruct) {
        if (!LJIIIZ(mixStruct) || mixStruct == null) {
            return false;
        }
        if (mixStruct.mixType != 8 && mixStruct.mixType != 9) {
            return false;
        }
        return true;
    }

    public static final boolean LJIILL(Aweme aweme) {
        MixStruct mixInfo;
        if (aweme != null) {
            mixInfo = aweme.getMixInfo();
        } else {
            mixInfo = null;
        }
        if (!LJIIIZ(mixInfo) || mixInfo == null || mixInfo.mixType != 2) {
            return false;
        }
        return true;
    }

    public static final boolean LJIIZILJ(MixStruct mixStruct) {
        if (!LJIIIZ(mixStruct) || mixStruct == null) {
            return false;
        }
        if (mixStruct.mixType != 3 && mixStruct.mixType != 4) {
            return false;
        }
        return true;
    }

    public static final boolean LJIJJLI(MixStruct mixStruct) {
        if (!LJIIIZ(mixStruct) || mixStruct == null || mixStruct.mixType != 12) {
            return false;
        }
        return true;
    }

    public static final boolean LJJI(String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        String[] strArr = C803802yH.LIZ;
        String[] strArr2 = C803802yH.LIZIZ;
        if (strArr2 != null) {
            return ArraysKt___ArraysKt.contains(strArr2, scene);
        }
        return ArraysKt___ArraysKt.contains(C803802yH.LIZ, scene);
    }

    public static final boolean LJJIIZ(MixChargeStruct mixChargeStruct) {
        int i = mixChargeStruct.sellType;
        if (i == 0 || i == 2) {
            if (mixChargeStruct.chargeType == MixNewPaymentStatusType.PAYMENT_MIX.getValue() || mixChargeStruct.chargeType == MixNewPaymentStatusType.PAYMENT_MIX_WITHOUT_PAY.getValue()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static final boolean LJJIIZI(MixStruct mixStruct) {
        if (mixStruct != null) {
            if (LJIILJJIL(mixStruct) || LJII(mixStruct) || LJIIL(mixStruct) || LJIJJLI(mixStruct)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static final String LIZIZ(MixStruct mixStruct) {
        if (mixStruct != null) {
            if (LJIIZILJ(mixStruct)) {
                return "playlist_detail";
            }
            if (LJIIL(mixStruct)) {
                return "video_playlist_play";
            }
            String str = mixStruct.gdLabel;
            if (str != null && str.length() > 0) {
                String str2 = mixStruct.gdLabel;
                Intrinsics.checkNotNull(str2);
                return str2;
            }
            return "compilation_play";
        }
        return "compilation_play";
    }

    public static final boolean LJFF(MixStruct mixStruct) {
        MixVipInfoStruct mixVipInfoStruct;
        Integer vipCount;
        int iIntValue;
        Integer vipCount2;
        if (!LJIIIZ(mixStruct) || mixStruct == null || mixStruct.mixType != 0) {
            return false;
        }
        MixVipInfoStruct mixVipInfoStruct2 = mixStruct.vipInfo;
        if (mixVipInfoStruct2 != null && (vipCount2 = mixVipInfoStruct2.getVipCount()) != null) {
            iIntValue = vipCount2.intValue();
        } else {
            MixStruct.MixExtra extraData = mixStruct.getExtraData();
            if (extraData == null || (mixVipInfoStruct = extraData.vipInfo) == null || (vipCount = mixVipInfoStruct.getVipCount()) == null) {
                return false;
            }
            iIntValue = vipCount.intValue();
        }
        if (iIntValue <= 0) {
            return false;
        }
        return true;
    }

    public static final boolean LJIJ(MixStruct mixStruct) {
        String seriesType;
        String seriesType2;
        if (!LJIIIZ(mixStruct) || mixStruct == null || (seriesType = mixStruct.getSeriesType()) == null || seriesType.length() == 0) {
            return false;
        }
        if (mixStruct != null) {
            seriesType2 = mixStruct.getSeriesType();
        } else {
            seriesType2 = null;
        }
        if (StringsKt__StringsJVMKt.equals$default(seriesType2, "3", false, 2, null)) {
            return false;
        }
        return true;
    }

    public static final boolean LJJIIJZLJL(MixStruct mixStruct) {
        MixStatusStruct mixStatusStruct;
        if (mixStruct != null) {
            if (LJIILJJIL(mixStruct) || LJJ(mixStruct) || LJII(mixStruct) || (((mixStatusStruct = mixStruct.status) != null && mixStatusStruct.isCollected() == 1) || LJIIL(mixStruct) || LJIJJLI(mixStruct))) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static final boolean LJJIFFI(Aweme aweme, String str) {
        if (aweme == null || str == null || !LIZJ() || LIZIZ.contains(str)) {
            return false;
        }
        if (Intrinsics.areEqual("homepage_hot", str) && aweme.getHideMixEntry()) {
            return false;
        }
        MixStruct mixInfo = aweme.getMixInfo();
        if (mixInfo != null && LIZLLL(mixInfo) && !AccountProxyService.userService().isMe(aweme.getAuthorUid())) {
            return false;
        }
        if (!LJIILIIL(aweme) && !LJIL(aweme) && !LJI(aweme) && !LJIIJJI(aweme) && !LJIJJLI(aweme.getMixInfo())) {
            return false;
        }
        return true;
    }

    public static final boolean LJJII(Aweme aweme, boolean z) {
        boolean z2;
        SearchExtraStruct searchExtraStruct;
        SearchViewControlStruct searchViewControlStruct;
        if (aweme == null || !LIZJ() || !LJIIIIZZ(aweme) || LJIILL(aweme) || ((searchExtraStruct = aweme.getSearchExtraStruct()) != null && (searchViewControlStruct = searchExtraStruct.getSearchViewControlStruct()) != null && searchViewControlStruct.getHideMixBar())) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (z) {
            if (LJIJI(aweme)) {
                if (z2 && !LJIIJ(aweme)) {
                    return true;
                }
                return false;
            }
            if (SearchBottomBarShowSwitchAB.LIZ()) {
                if (z2 && !LJIIJ(aweme)) {
                    return true;
                }
                return false;
            }
            return z2;
        }
        return z2;
    }

    public static final boolean LIZ(Aweme aweme, TextView textView, boolean z) {
        return LIZ.LIZ(aweme, textView, z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LJJIIJ(Context context, MixVideoParam mixVideoParam, Aweme aweme, List list, int i) {
        List list2 = list;
        Aweme aweme2 = aweme;
        if ((i & 4) != 0) {
            aweme2 = null;
        }
        if ((i & 8) != 0) {
            list2 = null;
        }
        LIZ.LIZJ(context, mixVideoParam, aweme2, list2, null);
    }

    public static final boolean LJJIJ(final Context context, final View incomeAnalyseBtn, final String contentType, final String contentId, final String authorId, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(incomeAnalyseBtn, "incomeAnalyseBtn");
        Intrinsics.checkNotNullParameter(contentType, "contentType");
        Intrinsics.checkNotNullParameter(contentId, "contentId");
        Intrinsics.checkNotNullParameter(authorId, "authorId");
        ViewExtensionsKt.makeGone(incomeAnalyseBtn);
        if (Intrinsics.areEqual("playlet", contentType) || !AccountProxyService.get().userService().isLogin() || !AccountProxyService.get().userService().isMe(authorId) || !z) {
            return false;
        }
        ViewExtensionsKt.LJIIIIZZ(incomeAnalyseBtn);
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("spu_type", contentType);
        eventMapBuilderNewBuilder.appendParam("author_id", authorId);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("income_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.mix.MixExportExtensionKt", "com.ss.android.ugc.aweme.mix.MixExportExtensionKt", "tryMakeIncomeAnalyseBtnVisible", "(Landroid/content/Context;Landroid/view/View;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)Z", ProfileManager.VERSION);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(incomeAnalyseBtn, new View.OnClickListener() { // from class: X.052b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, ViewOnClickListenerC13294052b.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(ViewOnClickListenerC13294052b viewOnClickListenerC13294052b, View view) {
                String simpleName;
                if (!NoDoubleClickUtils.isDoubleClick(incomeAnalyseBtn)) {
                    EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder2.appendParam("spu_type", contentType);
                    eventMapBuilderNewBuilder2.appendParam("author_id", authorId);
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("income_click", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.mix.MixExportExtensionKt", "com.ss.android.ugc.aweme.mix.MixExportExtensionKt$tryMakeIncomeAnalyseBtnVisible$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_mix_MixExportExtensionKt$tryMakeIncomeAnalyseBtnVisible$$inlined$setDebounceClickListener$1__onClick$___twin___", "(Landroid/view/View;)V", "0");
                    SmartRouter.buildRoute(context, "sslocal://webcast_redirect?entry=collection_data&work_type=" + contentType + "&work_id=" + contentId).open();
                }
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(viewOnClickListenerC13294052b.toString());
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
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mix1.MixExportExtensionKt$tryMakeIncomeAnalyseBtnVisible$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_mix_MixExportExtensionKt$tryMakeIncomeAnalyseBtnVisible$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        return true;
    }
}
