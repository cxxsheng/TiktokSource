package X;

import Y.ARunnableS165S0200000_33;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosService;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.commercialize.DouplusToastNewApi;
import com.ss.android.ugc.aweme.commercialize.model.DouPlusNewToastResponse;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.DateUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0tSe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class RunnableC1670410tSe implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ VideoItemParams a;
    public final /* synthetic */ C1666750tMk b;

    @Override // java.lang.Runnable
    public final void run() {
        long j;
        C1666750tMk c1666750tMk = this.b;
        final FeedItemFragmentVM feedItemFragmentVM = c1666750tMk.g;
        final Context context = c1666750tMk.qContext.context();
        final View rootView = this.b.view.getRootView();
        final VideoItemParams videoItemParams = this.a;
        final ARunnableS165S0200000_33 aRunnableS165S0200000_33 = new ARunnableS165S0200000_33(this, videoItemParams, 9);
        Aweme aweme = videoItemParams.getAweme();
        if (aweme.isMeteor()) {
            C1670170tSG.LIZIZ(feedItemFragmentVM, aRunnableS165S0200000_33);
            return;
        }
        if (FamiliarFeedService.INSTANCE.getFamiliarStoryService().LJJ(aweme)) {
            C1670170tSG.LIZIZ(feedItemFragmentVM, aRunnableS165S0200000_33);
            return;
        }
        long j2 = 0;
        if (TextUtils.equals(videoItemParams.LJJ().getEventType(), "message")) {
            Aweme aweme2 = videoItemParams.getAweme();
            if (aweme2 != null && C21629519e6.LJJJJLL(aweme2) && !C10W6.LJIIIZ()) {
                PrivacyPermissionService privacyPermissionService = PrivacyPermissionService.LIZIZ;
                if (!privacyPermissionService.LIZ(aweme2) && !privacyPermissionService.LJIIJJI(aweme2)) {
                    try {
                        j2 = Long.parseLong(aweme2.getAid());
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.uti.vid9", "trsdouplu1act2gufome", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                    String curSecUserId = AccountProxyService.userService().getCurSecUserId();
                    if (C1670440tSh.LIZ("last_limit_time_for_message_toast_%s")) {
                        C1670170tSG.LIZIZ(feedItemFragmentVM, aRunnableS165S0200000_33);
                        return;
                    } else {
                        DouplusToastNewApi.LIZ(5, j2, curSecUserId, false, false, new InterfaceC1670480tSl() { // from class: X.0tSg
                            @Override // X.InterfaceC1670480tSl
                            public final void onFail() {
                                C1670170tSG.LIZIZ(feedItemFragmentVM, aRunnableS165S0200000_33);
                            }

                            @Override // X.InterfaceC1670480tSl
                            public final void LIZ(DouPlusNewToastResponse douPlusNewToastResponse) {
                                if (douPlusNewToastResponse == null) {
                                    return;
                                }
                                C1670450tSi c1670450tSiLJJLIIJ = douPlusNewToastResponse.LJJLIIJ();
                                C1670460tSj c1670460tSjLJJLIIIJLLLLLLLZ = douPlusNewToastResponse.LJJLIIIJLLLLLLLZ();
                                int iLJJLIIIJLJLI = douPlusNewToastResponse.LJJLIIIJLJLI();
                                if (c1670450tSiLJJLIIJ != null && c1670450tSiLJJLIIJ.LIZJ().intValue() == 4 && c1670460tSjLJJLIIIJLLLLLLLZ != null && c1670460tSjLJJLIIIJLLLLLLLZ.LIZ() != null) {
                                    C1670440tSh.LIZJ("last_limit_time_for_message_toast_%s");
                                    if (TextUtils.isEmpty(c1670450tSiLJJLIIJ.LIZ()) && c1670460tSjLJJLIIIJLLLLLLLZ.LIZIZ()) {
                                        C1670170tSG.LIZIZ(feedItemFragmentVM, aRunnableS165S0200000_33);
                                        return;
                                    }
                                    int iLIZ = C200400j9.LIZ();
                                    if (iLIZ != 1) {
                                        if (iLIZ != 2) {
                                            if ((iLIZ != 3 && iLIZ != 4) || c1670460tSjLJJLIIIJLLLLLLLZ.LIZIZ()) {
                                                return;
                                            }
                                            C1670170tSG.LJIJJ(feedItemFragmentVM, videoItemParams, iLJJLIIIJLJLI);
                                            return;
                                        }
                                        if (!TextUtils.isEmpty(c1670450tSiLJJLIIJ.LIZ())) {
                                            C1670170tSG.LJJI(c1670450tSiLJJLIIJ.LIZ(), c1670450tSiLJJLIIJ.LIZJ().intValue(), c1670450tSiLJJLIIJ.LIZIZ().longValue(), feedItemFragmentVM, context, rootView, videoItemParams, true, iLJJLIIIJLJLI, 5);
                                        }
                                        if (c1670460tSjLJJLIIIJLLLLLLLZ.LIZIZ()) {
                                            return;
                                        }
                                        C1670170tSG.LJIJJ(feedItemFragmentVM, videoItemParams, iLJJLIIIJLJLI);
                                        return;
                                    }
                                    if (TextUtils.isEmpty(c1670450tSiLJJLIIJ.LIZ())) {
                                        return;
                                    }
                                    C1670170tSG.LJJI(c1670450tSiLJJLIIJ.LIZ(), c1670450tSiLJJLIIJ.LIZJ().intValue(), c1670450tSiLJJLIIJ.LIZIZ().longValue(), feedItemFragmentVM, context, rootView, videoItemParams, true, iLJJLIIIJLJLI, 5);
                                    return;
                                }
                                C1670170tSG.LIZIZ(feedItemFragmentVM, aRunnableS165S0200000_33);
                            }
                        });
                        return;
                    }
                }
            }
            C1670170tSG.LIZIZ(feedItemFragmentVM, aRunnableS165S0200000_33);
            return;
        }
        boolean zLJJJJZ = videoItemParams.LJJJJZ();
        boolean z = videoItemParams.isFromPostList;
        if (AccountProxyService.userService().isLogin() && z && !aweme.isLiveReplay()) {
            if (!zLJJJJZ) {
                User user = C1670500tSn.LIZ;
                if (user != null && user.isStar()) {
                    C1221010hlo c1221010hloLIZIZ = C2201991Azy.LIZIZ();
                    int iLIZ = c1221010hloLIZIZ.LIZ(String.format("dou_other_profile_show_pop_count_%s", AccountProxyService.userService().getCurUser().getUid()), 0);
                    long jLIZIZ = c1221010hloLIZIZ.LIZIZ("dou_other_profile_show_pop_time", 0L);
                    if (iLIZ < 3 && !DateUtils.LJFF(jLIZIZ)) {
                        C1670170tSG.LJJI(context.getString(R.string.__res_0x7f118398), 0, -1L, feedItemFragmentVM, context, rootView, videoItemParams, true, 1, 1);
                        C1221010hlo c1221010hloLIZIZ2 = C2201991Azy.LIZIZ();
                        String str = String.format("dou_other_profile_show_pop_count_%s", AccountProxyService.userService().getCurUser().getUid());
                        c1221010hloLIZIZ2.LJI(str, c1221010hloLIZIZ2.LIZ(str, 0) + 1);
                        C2201991Azy.LIZIZ().LJII("dou_other_profile_show_pop_time", System.currentTimeMillis());
                        return;
                    }
                }
                C1670170tSG.LIZIZ(feedItemFragmentVM, aRunnableS165S0200000_33);
                return;
            }
            if (videoItemParams.isFromPostList && videoItemParams.LJJJJZ() && videoItemParams.getAweme().getAuthor() != null && TextUtils.equals(videoItemParams.getAweme().getAuthor().getUid(), AccountProxyService.userService().getCurUserId()) && CommonAdDataBaseUtils.LJLJJI(videoItemParams.getAweme()) && !PhotosService.LIZIZ.LJIIL(videoItemParams.getAweme()) && !C21629519e6.LJJJLIIL(videoItemParams.getAweme())) {
                final boolean zLIZ = C1670440tSh.LIZ("last_limit_time_for_common_toast_%s");
                final boolean zLIZ2 = C1670440tSh.LIZ("last_limit_time_for_model_toast_%s");
                if (zLIZ && zLIZ2) {
                    C1670170tSG.LIZIZ(feedItemFragmentVM, aRunnableS165S0200000_33);
                    return;
                }
                try {
                    j = Long.parseLong(aweme.getAid());
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.uti.vid9", "trsdouplu1act2gufnetoaapi", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                    j = 0;
                }
                String curSecUserId2 = AccountProxyService.userService().getCurSecUserId();
                InterfaceC1670480tSl interfaceC1670480tSl = new InterfaceC1670480tSl() { // from class: X.0tSf
                    @Override // X.InterfaceC1670480tSl
                    public final void onFail() {
                        C1670170tSG.LIZIZ(feedItemFragmentVM, aRunnableS165S0200000_33);
                    }

                    @Override // X.InterfaceC1670480tSl
                    public final void LIZ(DouPlusNewToastResponse douPlusNewToastResponse) {
                        boolean z2;
                        if (douPlusNewToastResponse == null) {
                            return;
                        }
                        C1670450tSi c1670450tSiLJJLIIJ = douPlusNewToastResponse.LJJLIIJ();
                        int iLJJLIIIJLJLI = douPlusNewToastResponse.LJJLIIIJLJLI();
                        if (c1670450tSiLJJLIIJ == null || (c1670450tSiLJJLIIJ.LIZJ().intValue() != 1 && c1670450tSiLJJLIIJ.LIZJ().intValue() != 3)) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (Boolean.valueOf(z2).booleanValue()) {
                            C1670170tSG.LIZIZ(feedItemFragmentVM, aRunnableS165S0200000_33);
                            return;
                        }
                        if (!zLIZ && c1670450tSiLJJLIIJ.LIZJ().intValue() == 1) {
                            C1670170tSG.LJJI(c1670450tSiLJJLIIJ.LIZ(), c1670450tSiLJJLIIJ.LIZJ().intValue(), c1670450tSiLJJLIIJ.LIZIZ().longValue(), feedItemFragmentVM, context, rootView, videoItemParams, false, iLJJLIIIJLJLI, 1);
                            C1670440tSh.LIZJ("last_limit_time_for_common_toast_%s");
                            return;
                        }
                        if (zLIZ2 || c1670450tSiLJJLIIJ.LIZJ().intValue() != 3) {
                            return;
                        }
                        FeedItemFragmentVM feedItemFragmentVM2 = feedItemFragmentVM;
                        Context context2 = context;
                        View view = rootView;
                        VideoItemParams videoItemParams2 = videoItemParams;
                        Runnable runnable = aRunnableS165S0200000_33;
                        if (!TextUtils.isEmpty(c1670450tSiLJJLIIJ.LIZ())) {
                            C1670170tSG.LJJI(c1670450tSiLJJLIIJ.LIZ(), c1670450tSiLJJLIIJ.LIZJ().intValue(), c1670450tSiLJJLIIJ.LIZIZ().longValue(), feedItemFragmentVM2, context2, view, videoItemParams2, true, iLJJLIIIJLJLI, 1);
                            C1670170tSG.LJIJJ(feedItemFragmentVM2, videoItemParams2, iLJJLIIIJLJLI);
                        } else {
                            C1670170tSG.LIZIZ(feedItemFragmentVM2, runnable);
                        }
                        C1670440tSh.LIZJ("last_limit_time_for_model_toast_%s");
                    }
                };
                if (zLIZ2 && !zLIZ) {
                    int i = 10;
                    int intValue = SettingsManager.getInstance().getIntValue("dou_plus_common_toast_request_threshold", 10);
                    if (intValue != 0) {
                        i = intValue;
                    }
                    long j3 = i * 60 * 1000;
                    long jCurrentTimeMillis = System.currentTimeMillis() - C2201991Azy.LIZIZ().LIZIZ(String.format("last_request_common_toast_time_%s", AccountProxyService.userService().getCurUser().getUid()), 0L);
                    if (jCurrentTimeMillis <= j3 && jCurrentTimeMillis >= 0) {
                        C1670170tSG.LIZIZ(feedItemFragmentVM, aRunnableS165S0200000_33);
                        return;
                    } else {
                        DouplusToastNewApi.LIZ(1, j, curSecUserId2, zLIZ, zLIZ2, interfaceC1670480tSl);
                        C1670440tSh.LIZIZ();
                        return;
                    }
                }
                DouplusToastNewApi.LIZ(1, j, curSecUserId2, zLIZ, zLIZ2, interfaceC1670480tSl);
                C1670440tSh.LIZIZ();
                return;
            }
            C1670170tSG.LIZIZ(feedItemFragmentVM, aRunnableS165S0200000_33);
            return;
        }
        C1670170tSG.LIZIZ(feedItemFragmentVM, aRunnableS165S0200000_33);
    }

    public RunnableC1670410tSe(C1666750tMk c1666750tMk, VideoItemParams videoItemParams) {
        this.b = c1666750tMk;
        this.a = videoItemParams;
    }
}
