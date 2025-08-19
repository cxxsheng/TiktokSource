package X;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.aweme.commercialize.splash.ab.DisableTopLiveApiOptSettings;
import com.bytedance.ies.ugc.aweme.commercialize.splash.ab.SplashAdClickLiveOptExperiment;
import com.bytedance.ies.ugc.aweme.commercialize.splash.core.state.LiveStateChecker;
import com.bytedance.ies.ugc.aweme.commercialize.splash.util.SplashAdLogger;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.Callback;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.base.log.AdALogHelper;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.feed.api.FeedLiveRoomApi;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.AwemeSplashInfo;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.live.feedpage.LiveStateManagerV2;
import com.ss.android.ugc.aweme.live.response.BaseResponse;
import com.ss.android.ugc.aweme.live.response.Extra;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.GsonProvider;
import java.util.HashMap;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0aJc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C934450aJc {
    public static boolean LIZ;

    public static void LIZIZ(Aweme aweme) throws JSONException {
        long j;
        String liveActionExtra;
        AwemeRawAd awemeRawAdLIZIZ;
        if (C928880aAd.LIZ.LIZIZ() != null) {
            User author = aweme.getAuthor();
            if (author != null) {
                j = author.roomId;
            } else {
                j = 0;
            }
            AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme);
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
            if (awemeRawAdLIZIZ2 != null) {
                liveActionExtra = awemeRawAdLIZIZ2.getLiveActionExtra();
            } else {
                liveActionExtra = null;
            }
            if (!TextUtils.isEmpty(liveActionExtra) && j != 0 && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null) {
                awemeRawAdLIZIZ.setActionExtra(liveActionExtra);
            }
            try {
                Gson gson = GsonProvider.CC.get().getGson();
                if (gson != null) {
                    strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = gson.toJson(AwemeRawAdExtensions.LIZIZ(aweme));
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.com1.spl.uti.top9", "seadent", "java/lang/Exception", ProfileManager.VERSION);
                LIZ(AwemeRawAdExtensions.LIZIZ(aweme), e);
                AwemeRawAd awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(aweme);
                JSONObject jSONObject = new JSONObject();
                if (awemeRawAdLIZIZ3 != null) {
                    try {
                        String actionExtra = awemeRawAdLIZIZ3.getActionExtra();
                        if (actionExtra != null && actionExtra.length() != 0) {
                            jSONObject.put("action_extra", awemeRawAdLIZIZ3.getActionExtra());
                        }
                        Long creativeId = awemeRawAdLIZIZ3.getCreativeId();
                        if (creativeId == null || creativeId.longValue() != 0) {
                            jSONObject.put("creative_id", awemeRawAdLIZIZ3.getCreativeId());
                        }
                        String logExtra = awemeRawAdLIZIZ3.getLogExtra();
                        if (logExtra != null && logExtra.length() != 0) {
                            jSONObject.put("log_extra", awemeRawAdLIZIZ3.getLogExtra());
                        }
                        Long groupId = awemeRawAdLIZIZ3.getGroupId();
                        if (groupId == null || groupId.longValue() != 0) {
                            jSONObject.put("group_id", awemeRawAdLIZIZ3.getGroupId());
                        }
                        strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                    } catch (Exception e2) {
                        CatcherTrace.reportThrowable(e2, "c.b.ie.u.aw.com1.spl.uti.top9", "paraadtlivadit", "java/lang/Exception", ProfileManager.VERSION);
                        LIZ(awemeRawAdLIZIZ3, e2);
                    }
                } else {
                    strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                }
            }
            InterfaceC927250a80 interfaceC927250a80LIZIZ = C928880aAd.LIZ.LIZIZ();
            if (interfaceC927250a80LIZIZ != null) {
                interfaceC927250a80LIZIZ.putFeedRawAdStr(j, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            }
        }
    }

    public static void LIZ(AwemeRawAd awemeRawAd, Exception exc) {
        String logExtra;
        String creativeIdStr = null;
        if (awemeRawAd != null) {
            creativeIdStr = awemeRawAd.getCreativeIdStr();
            logExtra = awemeRawAd.getLogExtra();
        } else {
            logExtra = null;
        }
        C1572920qvP c1572920qvP = new C1572920qvP("draw_ad", "toplive_click_exception", creativeIdStr, logExtra, null, null, null, 112);
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("exception_message", String.valueOf(exc.getMessage())));
        C1570200qr1 c1570200qr1LIZ = C1572940qvR.LIZ(c1572920qvP);
        c1570200qr1LIZ.LJIILIIL.LIZ(mapMutableMapOf);
        c1570200qr1LIZ.LIZIZ();
    }

    @JvmStatic
    public static final boolean LIZJ(final Context context, final Aweme aweme, final C21615119bm c21615119bm, final int i, final InterfaceC934420aJZ callback) throws JSONException {
        String string;
        String couponToken;
        Object objCreateFailure;
        String logExtra;
        String creativeIdStr;
        String logExtra2;
        AwemeSplashInfo splashInfo;
        AwemeSplashInfo.QcpxInfo qcpxInfo;
        Object objCreateFailure2;
        String logExtra3;
        final long jLJII;
        Long lValueOf;
        String awesomeSplashId;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (!CommonAdDataBaseUtils.LJJLJ(aweme)) {
            return false;
        }
        if (LIZ) {
            return true;
        }
        if (aweme.getAuthor() == null) {
            return false;
        }
        Long lValueOf2 = null;
        String str = "";
        if (CommonAdDataBaseUtils.LJJLL(aweme)) {
            long jLJII2 = 0;
            if (C304500zw.LIZ() <= 0 && ((Boolean) DisableTopLiveApiOptSettings.LIZ.getValue()).booleanValue()) {
                if (((Boolean) SplashAdClickLiveOptExperiment.LIZ.getValue()).booleanValue()) {
                    C490401op c490401op = C490401op.LJ;
                    AwemeSplashInfo awemeSplashInfoLJIILLIIL = CommonAdDataBaseUtils.LJIILLIIL(aweme);
                    if (awemeSplashInfoLJIILLIIL != null && (awesomeSplashId = awemeSplashInfoLJIILLIIL.getAwesomeSplashId()) != null) {
                        str = awesomeSplashId;
                    }
                    C490501oq c490501oqLIZJ = c490401op.LIZJ(str);
                    if (c490501oqLIZJ != null && !c490501oqLIZJ.LIZ()) {
                        callback.LIZIZ();
                        return true;
                    }
                }
                final User author = aweme.getAuthor();
                if (author == null) {
                    return true;
                }
                if (!TextUtils.isEmpty(author.getUid())) {
                    String uid = author.getUid();
                    if (uid != null) {
                        lValueOf2 = Long.valueOf(Long.parseLong(uid));
                    }
                    jLJII2 = C0G0D.LJII(lValueOf2);
                }
                LIZ = true;
                final long jCurrentTimeMillis = System.currentTimeMillis();
                final long j = jLJII2;
                FeedLiveRoomApi.LIZ.queryTopViewLiveRoomInfo(jLJII2, author.getSecUid()).enqueue(new Callback<BaseResponse<Room, Extra>>() { // from class: X.0aJY
                    @Override // com.bytedance.retrofit2.Callback
                    public final void onFailure(Call<BaseResponse<Room, Extra>> call, Throwable th) {
                        String message;
                        callback.LIZ();
                        C934450aJc.LIZ = false;
                        DmtToast.makeNeutralToast(context, R.string.__res_0x7f115387).show();
                        C21615119bm c21615119bm2 = c21615119bm;
                        if (c21615119bm2 != null) {
                            c21615119bm2.LIZ(i);
                        }
                        Context context2 = context;
                        Aweme aweme2 = aweme;
                        AnonymousClass1980.onRawAdEvent(context2, "live_show_failed", aweme2, AnonymousClass1980.LJIIL(context2, aweme2));
                        Aweme aweme3 = aweme;
                        if (th == null || (message = th.getMessage()) == null) {
                            message = "";
                        }
                        C18UY.LJFF(0L, System.currentTimeMillis() - jCurrentTimeMillis, aweme3, message);
                    }

                    /* JADX WARN: Removed duplicated region for block: B:82:0x01d1  */
                    @Override // com.bytedance.retrofit2.Callback
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final void onResponse(com.bytedance.retrofit2.Call<com.ss.android.ugc.aweme.live.response.BaseResponse<com.bytedance.android.livesdkapi.depend.model.live.Room, com.ss.android.ugc.aweme.live.response.Extra>> r15, com.bytedance.retrofit2.SsResponse<com.ss.android.ugc.aweme.live.response.BaseResponse<com.bytedance.android.livesdkapi.depend.model.live.Room, com.ss.android.ugc.aweme.live.response.Extra>> r16) throws org.json.JSONException {
                        /*
                            Method dump skipped, instructions count: 471
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C934410aJY.onResponse(com.bytedance.retrofit2.Call, com.bytedance.retrofit2.SsResponse):void");
                    }
                });
                return true;
            }
            final User author2 = aweme.getAuthor();
            if (author2 == null) {
                return true;
            }
            if (TextUtils.isEmpty(author2.getUid())) {
                jLJII = 0;
            } else {
                String uid2 = author2.getUid();
                if (uid2 != null) {
                    lValueOf2 = Long.valueOf(Long.parseLong(uid2));
                }
                jLJII = C0G0D.LJII(lValueOf2);
            }
            LIZ = true;
            final long jCurrentTimeMillis2 = System.currentTimeMillis();
            new LiveStateChecker();
            InterfaceC934490aJg interfaceC934490aJg = new InterfaceC934490aJg() { // from class: X.0aJa
                @Override // X.InterfaceC934490aJg
                public final void onFallback() {
                    C934450aJc.LIZ = false;
                }

                @Override // X.InterfaceC934490aJg
                public final void LIZ(C934460aJd liveState) throws JSONException {
                    String string2;
                    String creativeIdStr2;
                    String logExtra4;
                    AwemeRawAd awemeRawAdLIZIZ;
                    AwemeSplashInfo splashInfo2;
                    AwemeSplashInfo.QcpxInfo qcpxInfo2;
                    String token;
                    AwemeSplashInfo splashInfo3;
                    Intrinsics.checkNotNullParameter(liveState, "liveState");
                    C934450aJc.LIZ = false;
                    String str2 = "";
                    if (liveState.LIZIZ()) {
                        AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme);
                        if (awemeRawAdLIZIZ2 != null && (splashInfo3 = awemeRawAdLIZIZ2.getSplashInfo()) != null) {
                            splashInfo3.hasUpdateLiving = true;
                        }
                        Long l = liveState.LIZ;
                        long jLongValue = 0;
                        if (liveState.LIZ()) {
                            SplashAdLogger splashAdLogger = SplashAdLogger.SHOW;
                            splashAdLogger.i("TopLiveRouterHelper", "直播间开播");
                            InterfaceC787010UnI interfaceC787010UnILIZIZ = C786380UmH.LIZIZ();
                            LiveOuterService.LLLLLLIL().LJJLIIIJLJLI();
                            ((LiveStateManagerV2) interfaceC787010UnILIZIZ).LJIIJ(2, jLJII);
                            User author3 = aweme.getAuthor();
                            if (author3 != null) {
                                Intrinsics.checkNotNull(l);
                                author3.roomId = l.longValue();
                            }
                            C934450aJc.LIZIZ(aweme);
                            Bundle bundle = new Bundle();
                            if (l != null) {
                                jLongValue = l.longValue();
                            }
                            bundle.putLong("live.intent.extra.ROOM_ID", jLongValue);
                            bundle.putBoolean("enter_from_effect_ad", true);
                            bundle.putString("enter_method", "video_head");
                            AwemeRawAd awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(aweme);
                            if (awemeRawAdLIZIZ3 == null || (string2 = Integer.valueOf(awemeRawAdLIZIZ3.getLiveAdType()).toString()) == null) {
                                string2 = "0";
                            }
                            bundle.putString("live_ad_type", string2);
                            if (i == 42 && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && (splashInfo2 = awemeRawAdLIZIZ.getSplashInfo()) != null && (qcpxInfo2 = splashInfo2.getQcpxInfo()) != null && (token = qcpxInfo2.getToken()) != null) {
                                bundle.putString("live_ad_coupon_token", token);
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("qcpx token: ");
                                sb.append(token);
                                splashAdLogger.i("TopLiveRouterHelper", StringBuilderCache.release(sb));
                            }
                            HashMap map = new HashMap();
                            AwemeRawAd awemeRawAdLIZIZ4 = AwemeRawAdExtensions.LIZIZ(aweme);
                            if (awemeRawAdLIZIZ4 == null || (creativeIdStr2 = awemeRawAdLIZIZ4.getCreativeIdStr()) == null) {
                                creativeIdStr2 = "";
                            }
                            map.put("value", creativeIdStr2);
                            AwemeRawAd awemeRawAdLIZIZ5 = AwemeRawAdExtensions.LIZIZ(aweme);
                            if (awemeRawAdLIZIZ5 == null || (logExtra4 = awemeRawAdLIZIZ5.getLogExtra()) == null) {
                                logExtra4 = "";
                            }
                            map.put("log_extra", logExtra4);
                            bundle.putSerializable("live_effect_ad_log_extra_map", map);
                            String strLJJIIJ = CommonAdDataBaseUtils.LJJIIJ(aweme, "topview");
                            String strLJJIII = CommonAdDataBaseUtils.LJJIII(aweme, "topview");
                            map.put("enter_from_merge", strLJJIIJ);
                            map.put("enter_from_ad_type", strLJJIII);
                            map.put("is_other_channel", CommonAdDataBaseUtils.LJJIIZ(aweme));
                            map.put("IESLiveEffectAdTrackExtraServiceKey", CommonAdDataBaseUtils.LJIL(aweme));
                            C928740aAP.LJII(context, null, author2, strLJJIIJ, bundle);
                            C21615119bm c21615119bm2 = c21615119bm;
                            if (c21615119bm2 != null) {
                                c21615119bm2.LIZ(i);
                            }
                            callback.LIZJ();
                        } else {
                            SplashAdLogger.SHOW.i("SplashAdActivity", "直播间未开播");
                            User author4 = aweme.getAuthor();
                            if (author4 != null) {
                                author4.roomId = 0L;
                            }
                            DmtToast.makeNeutralToast(context.getApplicationContext(), R.string.__res_0x7f118cff).show();
                            callback.LIZIZ();
                            Context context2 = context;
                            Aweme aweme2 = aweme;
                            AnonymousClass1980.onRawAdEvent(context2, "live_show_failed", aweme2, AnonymousClass1980.LJIIL(context2, aweme2));
                        }
                    } else {
                        callback.LIZ();
                        C934450aJc.LIZ = false;
                        DmtToast.makeNeutralToast(context, R.string.__res_0x7f115387).show();
                        C21615119bm c21615119bm3 = c21615119bm;
                        if (c21615119bm3 != null) {
                            c21615119bm3.LIZ(i);
                        }
                        Context context3 = context;
                        Aweme aweme3 = aweme;
                        AnonymousClass1980.onRawAdEvent(context3, "live_show_failed", aweme3, AnonymousClass1980.LJIIL(context3, aweme3));
                    }
                    Aweme aweme4 = aweme;
                    String str3 = liveState.LIZIZ;
                    if (str3 != null) {
                        str2 = str3;
                    }
                    C18UY.LJFF(0L, System.currentTimeMillis() - jCurrentTimeMillis2, aweme4, str2);
                }
            };
            User author3 = aweme.getAuthor();
            if (author3 == null) {
                LIZ = false;
                return true;
            }
            String uid3 = author3.getUid();
            if (uid3 != null && uid3.length() != 0) {
                String uid4 = author3.getUid();
                if (uid4 != null) {
                    lValueOf = Long.valueOf(Long.parseLong(uid4));
                } else {
                    lValueOf = null;
                }
                long jLJII3 = C0G0D.LJII(lValueOf);
                if (jLJII3 > 0) {
                    LIZ = true;
                    LiveStateChecker.LIZ(jLJII3, 0L, interfaceC934490aJg);
                    return true;
                }
            }
            LIZ = false;
            return true;
        }
        User author4 = aweme.getAuthor();
        if (author4 == null || !author4.isLive()) {
            return false;
        }
        AdALogHelper.LIZIZ("TopLiveRouterHelper", "topViewLiveOpen is live");
        LIZIZ(aweme);
        Bundle bundle = new Bundle();
        bundle.putString("live.intent.extra.ENTER_AWEME_ID", aweme.getAid());
        bundle.putString("live.intent.extra.REQUEST_ID", aweme.getRequestId());
        bundle.putString("enter_method", "video_head");
        bundle.putBoolean("enter_from_effect_ad", true);
        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
        if (awemeRawAdLIZIZ == null || (string = Integer.valueOf(awemeRawAdLIZIZ.getLiveAdType()).toString()) == null) {
            string = "0";
        }
        bundle.putString("live_ad_type", string);
        if (i == 42) {
            AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme);
            if (awemeRawAdLIZIZ2 != null && (splashInfo = awemeRawAdLIZIZ2.getSplashInfo()) != null && (qcpxInfo = splashInfo.getQcpxInfo()) != null) {
                String token = qcpxInfo.getToken();
                if (token != null) {
                    bundle.putString("live_ad_coupon_token", token);
                }
                try {
                    AwemeRawAd awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(aweme);
                    if (awemeRawAdLIZIZ3 != null && (logExtra3 = awemeRawAdLIZIZ3.getLogExtra()) != null) {
                        objCreateFailure2 = new JSONObject(logExtra3).optString("req_id");
                    } else {
                        objCreateFailure2 = null;
                    }
                    Result.m1866constructorimpl(objCreateFailure2);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.com1.spl.uti.top9", "topvlivop", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure2 = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure2);
                }
                if (Result.m1872isFailureimpl(objCreateFailure2)) {
                    objCreateFailure2 = null;
                }
                String str2 = (String) objCreateFailure2;
                if (str2 != null) {
                    bundle.putString("live.intent.extra.REQUEST_ID", str2);
                }
                AdALogHelper.LIZIZ("TopLiveRouterHelper", "requestCouponIfNeedForSplash topViewLiveOpen qcpx");
            }
        } else {
            AwemeRawAd awemeRawAdLIZIZ4 = AwemeRawAdExtensions.LIZIZ(aweme);
            if (awemeRawAdLIZIZ4 != null && (couponToken = awemeRawAdLIZIZ4.getCouponToken()) != null) {
                bundle.putString("live_ad_coupon_token", couponToken);
                try {
                    AwemeRawAd awemeRawAdLIZIZ5 = AwemeRawAdExtensions.LIZIZ(aweme);
                    if (awemeRawAdLIZIZ5 != null && (logExtra = awemeRawAdLIZIZ5.getLogExtra()) != null) {
                        objCreateFailure = new JSONObject(logExtra).optString("req_id");
                    } else {
                        objCreateFailure = null;
                    }
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.b.ie.u.aw.com1.spl.uti.top9", "topvlivop", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th2);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                if (Result.m1872isFailureimpl(objCreateFailure)) {
                    objCreateFailure = null;
                }
                String str3 = (String) objCreateFailure;
                if (str3 != null) {
                    bundle.putString("live.intent.extra.REQUEST_ID", str3);
                }
            }
        }
        HashMap map = new HashMap();
        AwemeRawAd awemeRawAdLIZIZ6 = AwemeRawAdExtensions.LIZIZ(aweme);
        if (awemeRawAdLIZIZ6 == null || (creativeIdStr = awemeRawAdLIZIZ6.getCreativeIdStr()) == null) {
            creativeIdStr = "";
        }
        map.put("value", creativeIdStr);
        AwemeRawAd awemeRawAdLIZIZ7 = AwemeRawAdExtensions.LIZIZ(aweme);
        if (awemeRawAdLIZIZ7 != null && (logExtra2 = awemeRawAdLIZIZ7.getLogExtra()) != null) {
            str = logExtra2;
        }
        map.put("log_extra", str);
        String strLJJIIJ = CommonAdDataBaseUtils.LJJIIJ(aweme, "topview");
        String strLJJIII = CommonAdDataBaseUtils.LJJIII(aweme, "topview");
        map.put("enter_from_merge", strLJJIIJ);
        map.put("enter_from_ad_type", strLJJIII);
        map.put("is_other_channel", CommonAdDataBaseUtils.LJJIIZ(aweme));
        map.put("IESLiveEffectAdTrackExtraServiceKey", CommonAdDataBaseUtils.LJIL(aweme));
        bundle.putSerializable("live_effect_ad_log_extra_map", map);
        C928740aAP.LJII(context, null, aweme.getAuthor(), strLJJIIJ, bundle);
        if (c21615119bm != null) {
            c21615119bm.LIZ(i);
        }
        return true;
    }
}
