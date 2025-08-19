package Y;

import X.AbstractC928140a9R;
import X.C0AGR;
import X.C0Y4L;
import X.C18UY;
import X.C19818112Zc;
import X.C906910ZbC;
import X.C906950ZbG;
import X.C913330ZlY;
import X.C928130a9Q;
import X.C932260aG5;
import X.C932290aG8;
import X.C938420aQ1;
import X.C938530aQC;
import X.C938660aQP;
import X.C939140aRB;
import X.C941620aVB;
import X.C943040aXT;
import X.C943070aXW;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Handler;
import android.view.View;
import android.widget.ImageView;
import androidx.core.view.MotionEventCompat;
import com.bytedance.android.live.core.setting.TTLiveSettingUtil;
import com.bytedance.android.live.core.utils.MainThreadPostUtils;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostShare;
import com.bytedance.android.livesdk.player.LivePlayerService;
import com.bytedance.android.livesdkapi.depend.message.SubscribeRequest;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.host.ILivePlayerHostService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.aweme.commercialize.splash.core.mask.TopViewMaskManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.pitaya.api.IPitayaCore;
import com.bytedance.pitaya.api.PitayaCoreFactory;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.commercialize.log.AdLogService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.experiment.LiveMultiDeviceExperiment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.live.vs.ItemDetail;
import com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomArticleAnchorPresenter;
import com.ss.android.ugc.aweme.kiwi.util.QExecutor;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.live.feedpage.CheckLiveStatusComponent;
import com.ss.android.ugc.aweme.live.feedpage.LiveFeedHelper;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.mob.vs.VsVideoPlayWindowCardEvent;
import com.ss.android.ugc.aweme.search.mob.vs.VsVideoTryEndPageGoBuyClickEvent;
import com.ss.android.ugc.aweme.search.mob.vs.VsVideoTryEndPageShowEvent;
import com.ss.android.ugc.aweme.search.router.SearchSchemaErrorEvent;
import com.ss.android.ugc.aweme.search.router.SearchSchemaParamsEvent;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.xsearch.livereplay.LiveReplayPaidSearchResultClickEvent;
import com.ss.android.ugc.aweme.xsearch.livereplay.LiveReplayPlayWindowCardEvent;
import com.ss.android.ugc.aweme.xsearch.livereplay.LiveReplayShowCardEvent;
import com.ss.android.ugc.aweme.xsearch.livereplay.LiveReplayShowWindowCardEvent;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.DcmInfo;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import t.TimonTransmit;

/* loaded from: classes16.dex */
public class ACallableS409S0100000_22 implements Callable {
    public final int $t;
    public Object l0;

    public static final Object call$3(ACallableS409S0100000_22 aCallableS409S0100000_22) {
        return TTLiveSettingUtil.lambda$updateSettingsV2FromFrontier$3((JsonObject) aCallableS409S0100000_22.l0);
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            case 2:
                return call$2(this);
            case 3:
                return call$3(this);
            case 4:
                return call$4(this);
            case 5:
                return call$5(this);
            case 6:
                return call$6(this);
            case 7:
                return call$7(this);
            case 8:
                return call$8(this);
            case 9:
                return call$9(this);
            case 10:
                return call$10(this);
            case 11:
                return call$11(this);
            case 12:
                return call$12(this);
            case 13:
                return call$13(this);
            case 14:
                return call$14(this);
            case 15:
                return call$15(this);
            case 16:
                return call$16(this);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return call$17(this);
            case 18:
                return call$18(this);
            case 19:
                return call$19(this);
            default:
                return null;
        }
    }

    public static final Object call$13(ACallableS409S0100000_22 aCallableS409S0100000_22) throws JSONException {
        C928130a9Q.LIZ.LJIJJ((AbstractC928140a9R) aCallableS409S0100000_22.l0);
        return Unit.INSTANCE;
    }

    public static final Object call$10(ACallableS409S0100000_22 aCallableS409S0100000_22) {
        Handler handlerMain = QExecutor.INSTANCE.main();
        final FeedBottomArticleAnchorPresenter feedBottomArticleAnchorPresenter = (FeedBottomArticleAnchorPresenter) aCallableS409S0100000_22.l0;
        handlerMain.post(new Runnable() { // from class: X.0aR9
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                View viewLJJIJIL = feedBottomArticleAnchorPresenter.getQuery().LJJIJIL();
                if (viewLJJIJIL != null && viewLJJIJIL.getGlobalVisibleRect(new Rect())) {
                    Handler handlerLIZIZ = QExecutor.INSTANCE.LIZIZ();
                    final FeedBottomArticleAnchorPresenter feedBottomArticleAnchorPresenter2 = feedBottomArticleAnchorPresenter;
                    handlerLIZIZ.post(new Runnable() { // from class: X.0aR8
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            feedBottomArticleAnchorPresenter2.LJJLIIIJLJLI();
                        }
                    });
                }
            }
        });
        return null;
    }

    public static final Object call$11(ACallableS409S0100000_22 aCallableS409S0100000_22) {
        Handler handlerMain = QExecutor.INSTANCE.main();
        final C939140aRB c939140aRB = (C939140aRB) aCallableS409S0100000_22.l0;
        handlerMain.post(new Runnable() { // from class: X.0aRC
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                View viewLJJIJIL = c939140aRB.getQuery().LJJIJIL();
                if (viewLJJIJIL != null && viewLJJIJIL.getVisibility() == 0) {
                    Handler handlerLIZIZ = QExecutor.INSTANCE.LIZIZ();
                    final C939140aRB c939140aRB2 = c939140aRB;
                    handlerLIZIZ.post(new Runnable() { // from class: X.0aRD
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            C939140aRB c939140aRB3 = c939140aRB2;
                            c939140aRB3.getClass();
                            LiveOuterService.LLLLLLIL().LLILIL(c939140aRB3.r);
                        }
                    });
                }
            }
        });
        return null;
    }

    public static final Object call$19(ACallableS409S0100000_22 aCallableS409S0100000_22) {
        final Bitmap publishCover;
        IHostShare iHostShare = (IHostShare) ServiceManager.getService(IHostShare.class);
        if (iHostShare != null && (publishCover = iHostShare.getPublishCover()) != null) {
            final C913330ZlY c913330ZlY = (C913330ZlY) aCallableS409S0100000_22.l0;
            ImageView imageView = c913330ZlY.b;
            if (imageView != null) {
                TimonTransmit.android_view_View_post(imageView, new Runnable() { // from class: X.0ZlZ
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C913330ZlY c913330ZlY2 = c913330ZlY;
                        Bitmap bitmap = publishCover;
                        c913330ZlY2.d = bitmap;
                        ImageView imageView2 = c913330ZlY2.b;
                        if (imageView2 != null) {
                            imageView2.setImageBitmap(bitmap);
                        }
                    }
                });
            }
            return publishCover;
        }
        return null;
    }

    public static final Object call$5(ACallableS409S0100000_22 aCallableS409S0100000_22) {
        Aweme aweme = ((TopViewMaskManager) aCallableS409S0100000_22.l0).LIZIZ;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        C19818112Zc c19818112ZcLJ = AdLogService.LJI().LJ("draw_ad", AwemeRawAdExtensions.LIZIZ(aweme), "top_ad_show", null);
        c19818112ZcLJ.LIZLLL(C18UY.LIZLLL(aweme), "refer");
        c19818112ZcLJ.LJIIIZ();
        C18UY.LJIIJ();
        return Unit.INSTANCE;
    }

    public static final Object call$6(ACallableS409S0100000_22 aCallableS409S0100000_22) {
        IPitayaCore core = PitayaCoreFactory.getCore(String.valueOf(AppContextManager.INSTANCE.getAppId()));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("search_ad_feed_search_bar_");
        sb.append(((AwemeRawAd) aCallableS409S0100000_22.l0).getCreativeIdStr());
        core.removeMessageHandler(StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static final Object call$14(ACallableS409S0100000_22 aCallableS409S0100000_22) {
        DcmInfo dcmInfo;
        Map<String, Object> mapLIZ;
        String string;
        Map<String, String> mutableMap = MapsKt__MapsKt.toMutableMap(C941620aVB.LJFF(((C943070aXW) aCallableS409S0100000_22.l0).a.f));
        mutableMap.put("button_type", "click_buy_button");
        C943070aXW c943070aXW = (C943070aXW) aCallableS409S0100000_22.l0;
        ItemMobParam itemMobParam = c943070aXW.a.g;
        if (itemMobParam != null) {
            LiveReplayPaidSearchResultClickEvent liveReplayPaidSearchResultClickEvent = new LiveReplayPaidSearchResultClickEvent(itemMobParam);
            liveReplayPaidSearchResultClickEvent.appendExtraParams(itemMobParam.LJJIIJZLJL);
            liveReplayPaidSearchResultClickEvent.appendExtraParams(mutableMap);
            LiveReplayPaidSearchResultClickEvent liveReplayPaidSearchResultClickEvent2 = liveReplayPaidSearchResultClickEvent;
            Aweme aweme = c943070aXW.a.f;
            if (aweme != null) {
                dcmInfo = aweme.getDcmInfo();
            } else {
                dcmInfo = null;
            }
            liveReplayPaidSearchResultClickEvent2.LJJIJ(dcmInfo, false);
            C0Y4L c0y4l = c943070aXW.a.o;
            if (c0y4l != null && (mapLIZ = c0y4l.LIZ()) != null) {
                for (Map.Entry<String, Object> entry : mapLIZ.entrySet()) {
                    String key = entry.getKey();
                    Object value = entry.getValue();
                    if (value != null) {
                        string = value.toString();
                    } else {
                        string = null;
                    }
                    liveReplayPaidSearchResultClickEvent2.LIZLLL(key, string);
                }
            }
            liveReplayPaidSearchResultClickEvent2.post();
        }
        return Unit.INSTANCE;
    }

    public static final Object call$15(ACallableS409S0100000_22 aCallableS409S0100000_22) {
        DcmInfo dcmInfo;
        Map<String, Object> mapLIZ;
        String string;
        C943070aXW c943070aXW = (C943070aXW) aCallableS409S0100000_22.l0;
        ItemMobParam itemMobParam = c943070aXW.a.g;
        if (itemMobParam != null) {
            LiveReplayShowCardEvent liveReplayShowCardEvent = new LiveReplayShowCardEvent(itemMobParam);
            liveReplayShowCardEvent.appendExtraParams(itemMobParam.LJJIIJZLJL);
            liveReplayShowCardEvent.appendExtraParams(C941620aVB.LJFF(c943070aXW.a.f));
            LiveReplayShowCardEvent liveReplayShowCardEvent2 = liveReplayShowCardEvent;
            Aweme aweme = c943070aXW.a.f;
            if (aweme != null) {
                dcmInfo = aweme.getDcmInfo();
            } else {
                dcmInfo = null;
            }
            liveReplayShowCardEvent2.LJJIJ(dcmInfo, false);
            C0Y4L c0y4l = c943070aXW.a.o;
            if (c0y4l != null && (mapLIZ = c0y4l.LIZ()) != null) {
                for (Map.Entry<String, Object> entry : mapLIZ.entrySet()) {
                    String key = entry.getKey();
                    Object value = entry.getValue();
                    if (value != null) {
                        string = value.toString();
                    } else {
                        string = null;
                    }
                    liveReplayShowCardEvent2.LIZLLL(key, string);
                }
            }
            liveReplayShowCardEvent2.post();
        }
        return Unit.INSTANCE;
    }

    public static final Object call$16(ACallableS409S0100000_22 aCallableS409S0100000_22) {
        DcmInfo dcmInfo;
        Map<String, Object> mapLIZ;
        String string;
        C943070aXW c943070aXW = (C943070aXW) aCallableS409S0100000_22.l0;
        ItemMobParam itemMobParam = c943070aXW.a.g;
        if (itemMobParam != null) {
            LiveReplayShowWindowCardEvent liveReplayShowWindowCardEvent = new LiveReplayShowWindowCardEvent(itemMobParam);
            liveReplayShowWindowCardEvent.appendExtraParams(itemMobParam.LJJIIJZLJL);
            liveReplayShowWindowCardEvent.appendExtraParams(C941620aVB.LJFF(c943070aXW.a.f));
            LiveReplayShowWindowCardEvent liveReplayShowWindowCardEvent2 = liveReplayShowWindowCardEvent;
            Aweme aweme = c943070aXW.a.f;
            if (aweme != null) {
                dcmInfo = aweme.getDcmInfo();
            } else {
                dcmInfo = null;
            }
            liveReplayShowWindowCardEvent2.LJJIJ(dcmInfo, false);
            C0Y4L c0y4l = c943070aXW.a.o;
            if (c0y4l != null && (mapLIZ = c0y4l.LIZ()) != null) {
                for (Map.Entry<String, Object> entry : mapLIZ.entrySet()) {
                    String key = entry.getKey();
                    Object value = entry.getValue();
                    if (value != null) {
                        string = value.toString();
                    } else {
                        string = null;
                    }
                    liveReplayShowWindowCardEvent2.LIZLLL(key, string);
                }
            }
            liveReplayShowWindowCardEvent2.post();
        }
        return Unit.INSTANCE;
    }

    public static final Object call$17(ACallableS409S0100000_22 aCallableS409S0100000_22) {
        DcmInfo dcmInfo;
        Map<String, Object> mapLIZ;
        String string;
        C943070aXW c943070aXW = (C943070aXW) aCallableS409S0100000_22.l0;
        ItemMobParam itemMobParam = c943070aXW.a.g;
        if (itemMobParam != null) {
            LiveReplayPlayWindowCardEvent liveReplayPlayWindowCardEvent = new LiveReplayPlayWindowCardEvent(itemMobParam);
            liveReplayPlayWindowCardEvent.appendExtraParams(itemMobParam.LJJIIJZLJL);
            liveReplayPlayWindowCardEvent.appendExtraParams(C941620aVB.LJFF(c943070aXW.a.f));
            LiveReplayPlayWindowCardEvent liveReplayPlayWindowCardEvent2 = liveReplayPlayWindowCardEvent;
            Aweme aweme = c943070aXW.a.f;
            if (aweme != null) {
                dcmInfo = aweme.getDcmInfo();
            } else {
                dcmInfo = null;
            }
            liveReplayPlayWindowCardEvent2.LJJIJ(dcmInfo, false);
            C0Y4L c0y4l = c943070aXW.a.o;
            if (c0y4l != null && (mapLIZ = c0y4l.LIZ()) != null) {
                for (Map.Entry<String, Object> entry : mapLIZ.entrySet()) {
                    String key = entry.getKey();
                    Object value = entry.getValue();
                    if (value != null) {
                        string = value.toString();
                    } else {
                        string = null;
                    }
                    liveReplayPlayWindowCardEvent2.LIZLLL(key, string);
                }
            }
            liveReplayPlayWindowCardEvent2.post();
        }
        return Unit.INSTANCE;
    }

    public static final Object call$4(ACallableS409S0100000_22 aCallableS409S0100000_22) {
        long jLongValue;
        TransmitHandler transmitHandler;
        C906910ZbC c906910ZbC = (C906910ZbC) aCallableS409S0100000_22.l0;
        c906910ZbC.getClass();
        ILivePlayerHostService iLivePlayerHostServiceHostService = LivePlayerService.INSTANCE.hostService();
        if (iLivePlayerHostServiceHostService != null) {
            Map<String, Long> pssInfo = iLivePlayerHostServiceHostService.getPssInfo(true, true);
            if (pssInfo != null && pssInfo.containsKey("mem_pss_total") && pssInfo.get("mem_pss_total").longValue() > 0) {
                jLongValue = pssInfo.get("mem_pss_total").longValue() / 1024;
            } else {
                jLongValue = -1;
            }
            C906950ZbG c906950ZbGLJI = C906950ZbG.LJI();
            ARunnableS7S0100100_22 aRunnableS7S0100100_22 = new ARunnableS7S0100100_22(c906910ZbC, jLongValue, 0);
            if (c906950ZbGLJI.LIZ && (transmitHandler = c906950ZbGLJI.LIZJ) != null) {
                transmitHandler.post(aRunnableS7S0100100_22);
                return null;
            }
            return null;
        }
        return null;
    }

    public static final Object call$8(ACallableS409S0100000_22 aCallableS409S0100000_22) {
        DcmInfo dcmInfo;
        Map<String, Object> mapLIZ;
        String string;
        C943040aXT c943040aXT = (C943040aXT) aCallableS409S0100000_22.l0;
        ItemMobParam itemMobParam = c943040aXT.a.g;
        if (itemMobParam != null) {
            VsVideoPlayWindowCardEvent vsVideoPlayWindowCardEvent = new VsVideoPlayWindowCardEvent(itemMobParam);
            vsVideoPlayWindowCardEvent.appendExtraParams(itemMobParam.LJJIIJZLJL);
            VsVideoPlayWindowCardEvent vsVideoPlayWindowCardEvent2 = vsVideoPlayWindowCardEvent;
            Aweme aweme = c943040aXT.a.f;
            if (aweme != null) {
                dcmInfo = aweme.getDcmInfo();
            } else {
                dcmInfo = null;
            }
            vsVideoPlayWindowCardEvent2.LJJIJ(dcmInfo, false);
            C0Y4L c0y4l = c943040aXT.a.o;
            if (c0y4l != null && (mapLIZ = c0y4l.LIZ()) != null) {
                for (Map.Entry<String, Object> entry : mapLIZ.entrySet()) {
                    String key = entry.getKey();
                    Object value = entry.getValue();
                    if (value != null) {
                        string = value.toString();
                    } else {
                        string = null;
                    }
                    vsVideoPlayWindowCardEvent2.LIZLLL(key, string);
                }
            }
            vsVideoPlayWindowCardEvent2.post();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x004f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object call$1(Y.ACallableS409S0100000_22 r7) {
        /*
            org.json.JSONArray r6 = new org.json.JSONArray
            r6.<init>()
            java.lang.Object r0 = r7.l0
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = (com.ss.android.ugc.aweme.feed.model.Aweme) r0
            java.lang.String r4 = "1"
            if (r0 == 0) goto L49
            com.ss.ugc.aweme.CommonAnchorStruct r0 = r0.commonAnchor
            if (r0 == 0) goto L49
            com.ss.ugc.aweme.CommonAnchorBasicInfoStruct r0 = r0.basicInfo
            if (r0 == 0) goto L49
            java.lang.String r0 = r0.extra
            if (r0 == 0) goto L49
            org.json.JSONObject r2 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L33
            r2.<init>(r0)     // Catch: java.lang.Throwable -> L33
            org.json.JSONArray r5 = new org.json.JSONArray     // Catch: java.lang.Throwable -> L33
            java.lang.String r1 = "simple_game_info_msg"
            java.lang.String r0 = "[]"
            java.lang.String r0 = r2.optString(r1, r0)     // Catch: java.lang.Throwable -> L33
            r5.<init>(r0)     // Catch: java.lang.Throwable -> L33
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L31
            kotlin.Result.m1866constructorimpl(r0)     // Catch: java.lang.Throwable -> L31
            goto L45
        L31:
            r3 = move-exception
            goto L35
        L33:
            r3 = move-exception
            r5 = r6
        L35:
            java.lang.String r2 = "c.b.a.gam3.se.an.GamePromoteCommentAnchorImpl$monitorAnchorGameInfo$1"
            java.lang.String r1 = "cal"
            java.lang.String r0 = "java/lang/Throwable"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r3, r2, r1, r0, r4)
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r3)
            kotlin.Result.m1866constructorimpl(r0)
        L45:
            kotlin.Result.m1865boximpl(r0)
            r6 = r5
        L49:
            int r0 = r6.length()
            if (r0 > 0) goto L94
            X.0cDO r3 = new X.0cDO
            r3.<init>()
            java.lang.Object r0 = r7.l0
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = (com.ss.android.ugc.aweme.feed.model.Aweme) r0
            java.lang.String r2 = ""
            if (r0 == 0) goto L66
            java.lang.Long r0 = r0.authorUserId
            if (r0 == 0) goto L66
            java.lang.String r1 = r0.toString()
            if (r1 != 0) goto L67
        L66:
            r1 = r2
        L67:
            java.lang.String r0 = "promote_id"
            r3.LJFF(r0, r1)
            java.lang.Object r0 = r7.l0
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = (com.ss.android.ugc.aweme.feed.model.Aweme) r0
            if (r0 == 0) goto L79
            java.lang.String r0 = r0.getAid()
            if (r0 == 0) goto L79
            r2 = r0
        L79:
            java.lang.String r0 = "video_id"
            r3.LJFF(r0, r2)
            java.lang.String r0 = "is_comment"
            r3.LJFF(r0, r4)
            java.lang.String r0 = "dygame_anchor_data_null"
            java.util.Map<java.lang.String, java.lang.String> r1 = r3.LIZ
            java.lang.String r2 = "com.bytedance.android.gamecp_business_impl.service.anchor.GamePromoteCommentAnchorImpl"
            java.lang.String r3 = "com.bytedance.android.gamecp_business_impl.service.anchor.GamePromoteCommentAnchorImpl$monitorAnchorGameInfo$1"
            java.lang.String r4 = "call"
            java.lang.String r5 = "()V"
            java.lang.String r6 = "0"
            com.ss.android.ugc.aweme.common.TrackerAttributionWrapper.mobClickHelperOnEventV3(r0, r1, r2, r3, r4, r5, r6)
        L94:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACallableS409S0100000_22.call$1(Y.ACallableS409S0100000_22):java.lang.Object");
    }

    public static final Object call$18(ACallableS409S0100000_22 aCallableS409S0100000_22) {
        boolean z;
        C932260aG5 c932260aG5 = ((C932290aG8) aCallableS409S0100000_22.l0).LIZ;
        c932260aG5.getClass();
        HashMap map = new HashMap();
        int i = c932260aG5.LIZ;
        if (i >= 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            map.put("open", String.valueOf(i));
        }
        if (c932260aG5.LIZIZ.length() > 0) {
            map.put("enter_from", c932260aG5.LIZIZ);
        }
        int i2 = c932260aG5.LIZJ;
        if (i2 >= 0) {
            map.put("skylight_count", String.valueOf(i2));
        }
        int i3 = c932260aG5.LIZLLL;
        if (i3 >= 0) {
            map.put("appoint_living", String.valueOf(i3));
        }
        int i4 = c932260aG5.LJ;
        if (i4 >= 0) {
            map.put("multi_tab_count", String.valueOf(i4));
        }
        int i5 = c932260aG5.LJFF;
        if (i5 >= 0) {
            map.put("cur_tab_id", String.valueOf(i5));
        }
        int i6 = c932260aG5.LJI;
        if (i6 >= 0) {
            map.put("to_tab_id", String.valueOf(i6));
        }
        int i7 = c932260aG5.LJII;
        if (i7 >= 0) {
            map.put("operate_biz", String.valueOf(i7));
        }
        if (c932260aG5.LJIIIIZZ.length() > 0) {
            map.put("feed_room_id", c932260aG5.LJIIIIZZ);
        }
        int i8 = c932260aG5.LJIIIZ;
        if (i8 >= 0) {
            map.put("feed_order", String.valueOf(i8));
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_live_tab_revisit_area_fold_change", map, "com.ss.android.ugc.aweme.xtab.newtab.helper.RevisitAreaManualOpenEvent", "com.ss.android.ugc.aweme.xtab.newtab.helper.RevisitAreaManualOpenEvent$sendTask$1$1", "call", "()V", "0");
        final C932290aG8 c932290aG8 = (C932290aG8) aCallableS409S0100000_22.l0;
        MainThreadPostUtils.LIZIZ(new Runnable() { // from class: X.0aG7
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C932290aG8 c932290aG82 = c932290aG8;
                Function1<? super C932290aG8, Unit> function1 = c932290aG82.LIZIZ;
                if (function1 != null) {
                    function1.invoke(c932290aG82);
                }
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x004f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object call$2(Y.ACallableS409S0100000_22 r6) {
        /*
            org.json.JSONArray r3 = new org.json.JSONArray
            r3.<init>()
            java.lang.Object r0 = r6.l0
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = (com.ss.android.ugc.aweme.feed.model.Aweme) r0
            if (r0 == 0) goto L49
            com.ss.ugc.aweme.CommonAnchorStruct r0 = r0.commonAnchor
            if (r0 == 0) goto L49
            com.ss.ugc.aweme.CommonAnchorBasicInfoStruct r0 = r0.basicInfo
            if (r0 == 0) goto L49
            java.lang.String r0 = r0.extra
            if (r0 == 0) goto L49
            org.json.JSONObject r2 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L31
            r2.<init>(r0)     // Catch: java.lang.Throwable -> L31
            org.json.JSONArray r5 = new org.json.JSONArray     // Catch: java.lang.Throwable -> L31
            java.lang.String r1 = "simple_game_info_msg"
            java.lang.String r0 = "[]"
            java.lang.String r0 = r2.optString(r1, r0)     // Catch: java.lang.Throwable -> L31
            r5.<init>(r0)     // Catch: java.lang.Throwable -> L31
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L2f
            kotlin.Result.m1866constructorimpl(r0)     // Catch: java.lang.Throwable -> L2f
            goto L45
        L2f:
            r4 = move-exception
            goto L33
        L31:
            r4 = move-exception
            r5 = r3
        L33:
            java.lang.String r3 = "java/lang/Throwable"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.a.gam3.se.an.GamePromoteFeedAnchorImpl$monitorAnchorGameInfo$1"
            java.lang.String r0 = "cal"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r0)
        L45:
            kotlin.Result.m1865boximpl(r0)
            r3 = r5
        L49:
            int r0 = r3.length()
            if (r0 > 0) goto L90
            X.0cDO r3 = new X.0cDO
            r3.<init>()
            java.lang.Object r0 = r6.l0
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = (com.ss.android.ugc.aweme.feed.model.Aweme) r0
            java.lang.String r2 = ""
            if (r0 == 0) goto L66
            java.lang.Long r0 = r0.authorUserId
            if (r0 == 0) goto L66
            java.lang.String r1 = r0.toString()
            if (r1 != 0) goto L67
        L66:
            r1 = r2
        L67:
            java.lang.String r0 = "promote_id"
            r3.LJFF(r0, r1)
            java.lang.Object r0 = r6.l0
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = (com.ss.android.ugc.aweme.feed.model.Aweme) r0
            if (r0 == 0) goto L79
            java.lang.String r0 = r0.getAid()
            if (r0 == 0) goto L79
            r2 = r0
        L79:
            java.lang.String r0 = "video_id"
            r3.LJFF(r0, r2)
            java.lang.String r1 = "is_comment"
            java.lang.String r0 = "0"
            r3.LJFF(r1, r0)
            com.bytedance.ies.android.base.runtime.depend.IAppLogDepend r2 = X.C1544500qBZ.LIZIZ
            if (r2 == 0) goto L90
            java.util.Map<java.lang.String, java.lang.String> r1 = r3.LIZ
            java.lang.String r0 = "dygame_anchor_data_null"
            r2.onEventV3Map(r0, r1)
        L90:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACallableS409S0100000_22.call$2(Y.ACallableS409S0100000_22):java.lang.Object");
    }

    public static final Object call$7(ACallableS409S0100000_22 aCallableS409S0100000_22) {
        String str;
        String string;
        DcmInfo dcmInfo;
        Map<String, Object> mapLIZ;
        String string2;
        C943040aXT c943040aXT = (C943040aXT) aCallableS409S0100000_22.l0;
        ItemMobParam itemMobParam = c943040aXT.a.g;
        if (itemMobParam != null) {
            VsVideoTryEndPageGoBuyClickEvent vsVideoTryEndPageGoBuyClickEvent = new VsVideoTryEndPageGoBuyClickEvent(itemMobParam);
            vsVideoTryEndPageGoBuyClickEvent.appendExtraParams(itemMobParam.LJJIIJZLJL);
            VsVideoTryEndPageGoBuyClickEvent vsVideoTryEndPageGoBuyClickEvent2 = vsVideoTryEndPageGoBuyClickEvent;
            ItemDetail itemDetailLIZJ = C941620aVB.LIZJ(c943040aXT.a.f);
            if (itemDetailLIZJ != null) {
                str = itemDetailLIZJ.skuId;
            } else {
                str = null;
            }
            vsVideoTryEndPageGoBuyClickEvent2.LJJI("vs_sku_id", str);
            Intrinsics.checkNotNull(vsVideoTryEndPageGoBuyClickEvent2, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.vs.BaseVsMobEvent");
            ItemDetail itemDetailLIZJ2 = C941620aVB.LIZJ(c943040aXT.a.f);
            if (itemDetailLIZJ2 != null) {
                string = Integer.valueOf(itemDetailLIZJ2.itemSaleType).toString();
            } else {
                string = null;
            }
            vsVideoTryEndPageGoBuyClickEvent2.LJJI("vs_ticket_type", string);
            Intrinsics.checkNotNull(vsVideoTryEndPageGoBuyClickEvent2, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.vs.BaseVsMobEvent");
            Aweme aweme = c943040aXT.a.f;
            if (aweme != null) {
                dcmInfo = aweme.getDcmInfo();
            } else {
                dcmInfo = null;
            }
            vsVideoTryEndPageGoBuyClickEvent2.LJJIJ(dcmInfo, false);
            C0Y4L c0y4l = c943040aXT.a.o;
            if (c0y4l != null && (mapLIZ = c0y4l.LIZ()) != null) {
                for (Map.Entry<String, Object> entry : mapLIZ.entrySet()) {
                    String key = entry.getKey();
                    Object value = entry.getValue();
                    if (value != null) {
                        string2 = value.toString();
                    } else {
                        string2 = null;
                    }
                    vsVideoTryEndPageGoBuyClickEvent2.LIZLLL(key, string2);
                }
            }
            vsVideoTryEndPageGoBuyClickEvent2.post();
        }
        return Unit.INSTANCE;
    }

    public static final Object call$9(ACallableS409S0100000_22 aCallableS409S0100000_22) {
        String str;
        String string;
        DcmInfo dcmInfo;
        Map<String, Object> mapLIZ;
        String string2;
        C943040aXT c943040aXT = (C943040aXT) aCallableS409S0100000_22.l0;
        ItemMobParam itemMobParam = c943040aXT.a.g;
        if (itemMobParam != null) {
            VsVideoTryEndPageShowEvent vsVideoTryEndPageShowEvent = new VsVideoTryEndPageShowEvent(itemMobParam);
            vsVideoTryEndPageShowEvent.appendExtraParams(itemMobParam.LJJIIJZLJL);
            VsVideoTryEndPageShowEvent vsVideoTryEndPageShowEvent2 = vsVideoTryEndPageShowEvent;
            ItemDetail itemDetailLIZJ = C941620aVB.LIZJ(c943040aXT.a.f);
            if (itemDetailLIZJ != null) {
                str = itemDetailLIZJ.skuId;
            } else {
                str = null;
            }
            vsVideoTryEndPageShowEvent2.LJJI("vs_sku_id", str);
            Intrinsics.checkNotNull(vsVideoTryEndPageShowEvent2, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.vs.BaseVsMobEvent");
            ItemDetail itemDetailLIZJ2 = C941620aVB.LIZJ(c943040aXT.a.f);
            if (itemDetailLIZJ2 != null) {
                string = Integer.valueOf(itemDetailLIZJ2.itemSaleType).toString();
            } else {
                string = null;
            }
            vsVideoTryEndPageShowEvent2.LJJI("vs_ticket_type", string);
            Intrinsics.checkNotNull(vsVideoTryEndPageShowEvent2, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.vs.BaseVsMobEvent");
            Aweme aweme = c943040aXT.a.f;
            if (aweme != null) {
                dcmInfo = aweme.getDcmInfo();
            } else {
                dcmInfo = null;
            }
            vsVideoTryEndPageShowEvent2.LJJIJ(dcmInfo, false);
            C0Y4L c0y4l = c943040aXT.a.o;
            if (c0y4l != null && (mapLIZ = c0y4l.LIZ()) != null) {
                for (Map.Entry<String, Object> entry : mapLIZ.entrySet()) {
                    String key = entry.getKey();
                    Object value = entry.getValue();
                    if (value != null) {
                        string2 = value.toString();
                    } else {
                        string2 = null;
                    }
                    vsVideoTryEndPageShowEvent2.LIZLLL(key, string2);
                }
            }
            vsVideoTryEndPageShowEvent2.post();
        }
        return Unit.INSTANCE;
    }

    public static final Object call$0(ACallableS409S0100000_22 aCallableS409S0100000_22) {
        Object obj;
        int i;
        String queryParameter;
        Uri uri = (Uri) aCallableS409S0100000_22.l0;
        Intrinsics.checkNotNullParameter(uri, "<this>");
        try {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Set<String> queryParameterNames = uri.getQueryParameterNames();
            Intrinsics.checkNotNullExpressionValue(queryParameterNames, "getQueryParameterNames(...)");
            for (String str : queryParameterNames) {
                if (str != null && !StringsKt__StringsKt.isBlank(str) && (queryParameter = uri.getQueryParameter(str)) != null && !StringsKt__StringsKt.isBlank(queryParameter)) {
                    linkedHashMap.put(str, queryParameter);
                }
            }
            Result.m1866constructorimpl(linkedHashMap);
            obj = linkedHashMap;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sea.ro.sea390", "gqma", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            obj = objCreateFailure;
        }
        boolean zM1872isFailureimpl = Result.m1872isFailureimpl(obj);
        String str2 = null;
        Object obj2 = obj;
        if (zM1872isFailureimpl) {
            obj2 = null;
        }
        Map mapEmptyMap = (Map) obj2;
        if (mapEmptyMap == null) {
            mapEmptyMap = MapsKt__MapsKt.emptyMap();
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        String str3 = (String) mapEmptyMap.get("search_style");
        CharSequence charSequence = (CharSequence) mapEmptyMap.get("keyword");
        if (charSequence != null && !StringsKt__StringsKt.isBlank(charSequence)) {
            i = 0;
        } else {
            i = 1;
        }
        int i2 = i ^ 1;
        String str4 = (String) mapEmptyMap.get("enter_from");
        CharSequence charSequence2 = (CharSequence) mapEmptyMap.get("enter_method");
        if (charSequence2 != null && !StringsKt__StringsKt.isBlank(charSequence2)) {
            str2 = (String) mapEmptyMap.get("enter_method");
        } else {
            CharSequence charSequence3 = (CharSequence) mapEmptyMap.get("search_from");
            if (charSequence3 != null && !StringsKt__StringsKt.isBlank(charSequence3)) {
                str2 = (String) mapEmptyMap.get("search_from");
            } else {
                CharSequence charSequence4 = (CharSequence) mapEmptyMap.get("from");
                if (charSequence4 != null && !StringsKt__StringsKt.isBlank(charSequence4)) {
                    str2 = (String) mapEmptyMap.get("from");
                }
            }
        }
        if (str3 == null || StringsKt__StringsKt.isBlank(str3)) {
            linkedHashSet.add("search_style");
        }
        if (str4 == null || StringsKt__StringsKt.isBlank(str4)) {
            linkedHashSet.add("enter_from");
        }
        if (i2 == 1 && (str2 == null || StringsKt__StringsKt.isBlank(str2))) {
            linkedHashSet.add("enter_method");
        }
        SearchSchemaParamsEvent searchSchemaParamsEvent = new SearchSchemaParamsEvent();
        searchSchemaParamsEvent.LJFF("search_style", str3);
        Intrinsics.checkNotNull(searchSchemaParamsEvent, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.router.BaseSearchRouterMobEvent");
        searchSchemaParamsEvent.LJFF("is_passive_search", String.valueOf(i2));
        Intrinsics.checkNotNull(searchSchemaParamsEvent, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.router.BaseSearchRouterMobEvent");
        searchSchemaParamsEvent.LJJIJIIJI(str4);
        searchSchemaParamsEvent.LJJJLZIJ(str2);
        searchSchemaParamsEvent.LJFF("keys", mapEmptyMap.toString());
        Intrinsics.checkNotNull(searchSchemaParamsEvent, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.router.BaseSearchRouterMobEvent");
        searchSchemaParamsEvent.LJFF("count", String.valueOf(mapEmptyMap.size()));
        Intrinsics.checkNotNull(searchSchemaParamsEvent, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.router.BaseSearchRouterMobEvent");
        searchSchemaParamsEvent.post();
        if (!linkedHashSet.isEmpty()) {
            SearchSchemaErrorEvent searchSchemaErrorEvent = new SearchSchemaErrorEvent();
            searchSchemaErrorEvent.LJFF("type", String.valueOf(CameraPositionSearchWaitTime.DEFAULT));
            searchSchemaErrorEvent.LJFF("search_style", str3);
            Intrinsics.checkNotNull(searchSchemaErrorEvent, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.router.BaseSearchRouterMobEvent");
            searchSchemaErrorEvent.LJJIJIIJI(str4);
            searchSchemaErrorEvent.LJJJLZIJ(str2);
            searchSchemaErrorEvent.LJFF("keys", linkedHashSet.toString());
            Intrinsics.checkNotNull(searchSchemaErrorEvent, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.router.BaseSearchRouterMobEvent");
            searchSchemaErrorEvent.LJFF("count", String.valueOf(linkedHashSet.size()));
            Intrinsics.checkNotNull(searchSchemaErrorEvent, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.router.BaseSearchRouterMobEvent");
            searchSchemaErrorEvent.post();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("SearchSchemaErrorEvent type: ");
            sb.append(CameraPositionSearchWaitTime.DEFAULT);
            sb.append(": ");
            sb.append(linkedHashSet);
            StringBuilderCache.release(sb);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [X.0aPy, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v2, types: [X.0aQ0] */
    public static final Object call$12(ACallableS409S0100000_22 aCallableS409S0100000_22) {
        SubscribeRequest request;
        String uid;
        Long longOrNull;
        IRoom liveRoom;
        List<C0AGR> list;
        ArrayList arrayList;
        CheckLiveStatusComponent checkLiveStatusComponent = (CheckLiveStatusComponent) aCallableS409S0100000_22.l0;
        if (!checkLiveStatusComponent.u) {
            checkLiveStatusComponent.u = true;
            LiveFeedHelper liveFeedHelper = checkLiveStatusComponent.s;
            String sceneType = checkLiveStatusComponent.getEventType();
            C938530aQC callBack = ((CheckLiveStatusComponent) aCallableS409S0100000_22.l0).x;
            liveFeedHelper.getClass();
            Intrinsics.checkNotNullParameter(sceneType, "sceneType");
            Intrinsics.checkNotNullParameter(callBack, "callBack");
            liveFeedHelper.LJI().registerCallback(sceneType, callBack);
            CheckLiveStatusComponent checkLiveStatusComponent2 = (CheckLiveStatusComponent) aCallableS409S0100000_22.l0;
            checkLiveStatusComponent2.s.LIZ(checkLiveStatusComponent2.getEventType(), ((CheckLiveStatusComponent) aCallableS409S0100000_22.l0).y);
        }
        if (Intrinsics.areEqual(((CheckLiveStatusComponent) aCallableS409S0100000_22.l0).getEventType(), "homepage_follow")) {
            request = ((CheckLiveStatusComponent) aCallableS409S0100000_22.l0).LJJZ();
            SubscribeRequest subscribeRequest = ((CheckLiveStatusComponent) aCallableS409S0100000_22.l0).f11026t;
            if (subscribeRequest != null && (list = subscribeRequest.a) != null) {
                List<C0AGR> list2 = request.a;
                if ((list2 instanceof ArrayList) && (arrayList = (ArrayList) list2) != null) {
                    arrayList.addAll(list);
                }
            }
        } else {
            request = ((CheckLiveStatusComponent) aCallableS409S0100000_22.l0).LJJZ();
        }
        CheckLiveStatusComponent checkLiveStatusComponent3 = (CheckLiveStatusComponent) aCallableS409S0100000_22.l0;
        LiveFeedHelper liveFeedHelper2 = checkLiveStatusComponent3.s;
        String sceneType2 = checkLiveStatusComponent3.getEventType();
        liveFeedHelper2.getClass();
        Intrinsics.checkNotNullParameter(sceneType2, "sceneType");
        Intrinsics.checkNotNullParameter(request, "request");
        if (!liveFeedHelper2.LJFF) {
            liveFeedHelper2.LJFF = true;
            liveFeedHelper2.LJIL();
        }
        liveFeedHelper2.LJI().LJIILL(sceneType2, request, "force_http");
        if (((C938420aQ1) LiveMultiDeviceExperiment.LIZIZ.getValue()).LIZIZ() && Intrinsics.areEqual(((CheckLiveStatusComponent) aCallableS409S0100000_22.l0).getEventType(), "homepage_hot")) {
            CheckLiveStatusComponent checkLiveStatusComponent4 = (CheckLiveStatusComponent) aCallableS409S0100000_22.l0;
            checkLiveStatusComponent4.getClass();
            ?? r2 = new Object() { // from class: X.0aPy

                @SerializedName("params")
                public C938410aQ0 LIZIZ;

                @SerializedName("event")
                public String LIZ = "";

                @SerializedName("expire_at")
                public long LIZJ = 60;

                public final void LIZ() {
                    this.LIZ = "live_preview_info_update";
                }

                public final void LIZIZ(long j) {
                    this.LIZJ = j;
                }

                public final void LIZJ(C938410aQ0 c938410aQ0) {
                    this.LIZIZ = c938410aQ0;
                }
            };
            r2.LIZ();
            ?? r5 = new Object() { // from class: X.0aQ0

                @SerializedName("anchor_list")
                public List<Long> LIZ;

                public final void LIZ(List<Long> list3) {
                    this.LIZ = list3;
                }
            };
            CopyOnWriteArrayList<Aweme> copyOnWriteArrayList = checkLiveStatusComponent4.p;
            ArrayList arrayList2 = new ArrayList();
            Iterator<Aweme> it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                Aweme next = it.next();
                Aweme aweme = next;
                if (aweme.isLive() && !CollectionsKt___CollectionsKt.contains(checkLiveStatusComponent4.q, aweme.getAid()) && (liveRoom = aweme.getLiveRoom()) != null && liveRoom.getUserCount() >= 800) {
                    arrayList2.add(next);
                }
            }
            ArrayList arrayList3 = new ArrayList();
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                User author = ((Aweme) it2.next()).getAuthor();
                if (author != null && (uid = author.getUid()) != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(uid)) != null) {
                    arrayList3.add(longOrNull);
                }
            }
            List<Long> list3 = checkLiveStatusComponent4.v;
            if ((list3 != null && !((ArrayList) list3).isEmpty()) || !arrayList3.isEmpty()) {
                checkLiveStatusComponent4.v = arrayList3;
                r5.LIZ(arrayList3);
                r2.LIZJ(r5);
                r2.LIZIZ(((C938420aQ1) LiveMultiDeviceExperiment.LIZIZ.getValue()).LIZJ());
                ArrayList arrayList4 = new ArrayList();
                arrayList4.add(r2);
                C938660aQP c938660aQP = new C938660aQP();
                c938660aQP.LIZJ(arrayList4);
                CheckLiveStatusComponent checkLiveStatusComponent5 = (CheckLiveStatusComponent) aCallableS409S0100000_22.l0;
                LiveFeedHelper liveFeedHelper3 = checkLiveStatusComponent5.s;
                String sceneType3 = checkLiveStatusComponent5.getEventType();
                liveFeedHelper3.getClass();
                Intrinsics.checkNotNullParameter(sceneType3, "sceneType");
                liveFeedHelper3.LJI().V0(sceneType3, c938660aQP);
            }
        }
        return Unit.INSTANCE;
    }

    public ACallableS409S0100000_22(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }
}
