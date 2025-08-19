package X;

import X.InterfaceC970420bFd;
import Y.ACallableS0S3301000_26;
import Y.ACallableS410S0100000_23;
import Y.ADListenerS432S0200000_26;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.ColorDrawable;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.common.applog.TeaAgent;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.discover.absettings.SearchHideUrlPrivacySettings;
import com.ss.android.ugc.aweme.discover.api.SearchApi;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.CommonConfig;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.SearchSurveyTask;
import com.ss.android.ugc.aweme.discover.model.survey.SearchSurveyItem;
import com.ss.android.ugc.aweme.discover.model.survey.SearchSurveyResponse;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feelgood.serviceimpl.FeelGoodServiceImpl;
import com.ss.android.ugc.aweme.im.sdk.providedservices.ExternalIMServiceImpl;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.search.feelgood.SearchFeelGoodDialog;
import com.ss.android.ugc.aweme.search.mob.BaseSearchMobEvent;
import com.ss.android.ugc.aweme.search.mob.SearchFeedbackErrorMobEvent;
import com.ss.android.ugc.aweme.search.mob.SearchFeelGoodClickMobEvent;
import com.ss.android.ugc.aweme.search.mob.SearchFeelGoodEntranceDelayEnd;
import com.ss.android.ugc.aweme.search.mob.SearchFeelGoodEntranceDelayStart;
import com.ss.android.ugc.aweme.search.mob.SearchFeelGoodShowMobEvent;
import com.ss.android.ugc.aweme.search.op.utils.SearchJson;
import com.ss.android.ugc.aweme.search.utils.FeelGoodEntranceParams;
import com.ss.android.ugc.aweme.search.utils.ISearchFeelGoodEntranceViewCompanion;
import com.ss.android.ugc.aweme.search.utils.ISearchFeelGoodUtils;
import com.ss.android.ugc.aweme.util.CountDownTimer;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.Observable;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.net.URLEncoder;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0h8M, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1196550h8M implements ISearchFeelGoodUtils, ByteXGenericLifecycleObserver {
    public static volatile CountDownTimer b;
    public static final C1196550h8M a = new C1196550h8M();
    public static final SimpleDateFormat c = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault());
    public static final HashMap<String, Long> d = new HashMap<>();
    public static final Map<Integer, C1196580h8P> e = new LinkedHashMap();
    public static final HashMap<String, C1014600cOt> f = MapsKt__MapsKt.hashMapOf(new Pair("search_general", new C1014600cOt("general_search", "general")), new Pair("search_user", new C1014600cOt("search_result", "user")), new Pair("search_goods", new C1014600cOt("search_result", "goods_search")), new Pair("search_live", new C1014600cOt("search_result", "live")), new Pair("search_poi", new C1014600cOt("search_result", "poi")), new Pair("search_music", new C1014600cOt("search_result", "music")), new Pair("search_video", new C1014600cOt("search_result", UGCMonitor.TYPE_VIDEO)), new Pair("search_challenge", new C1014600cOt("search_result", "challenge")), new Pair("search_video_music", new C1014600cOt("search_music", "video_music")), new Pair("search_photo", new C1014600cOt("search_result", "goods_image_search")), new Pair("search_experience", new C1014600cOt("search_experience", "experience")), new Pair("search_image", new C1014600cOt("search_result", "image")), new Pair("general_vision", new C1014600cOt("general_search_scan", "general_vision")));
    public static final HashMap<String, C1196620h8T> g = new HashMap<>();

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            reset$search_release();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void reset$search_release() {
        CountDownTimer countDownTimer = b;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        b = null;
    }

    @Override // com.ss.android.ugc.aweme.search.utils.ISearchFeelGoodUtils
    public final void LIZ(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        C1196580h8P c1196580h8P = (C1196580h8P) ((LinkedHashMap) e).get(Integer.valueOf(lifecycleOwner.hashCode()));
        if (c1196580h8P != null) {
            c1196580h8P.resume();
        }
    }

    @Override // com.ss.android.ugc.aweme.search.utils.ISearchFeelGoodUtils
    public final void LIZIZ(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        C1196580h8P c1196580h8P = (C1196580h8P) ((LinkedHashMap) e).get(Integer.valueOf(lifecycleOwner.hashCode()));
        if (c1196580h8P != null) {
            c1196580h8P.pause();
        }
    }

    public final String LJIIIIZZ(String str) {
        if (Intrinsics.areEqual(str, "search_photo") || Intrinsics.areEqual(str, "search_goods")) {
            return "0dbec5724128cd2e27267027b329a23b660e00f1";
        }
        return "ea403a19c805d2416347aab5a315c5f917c1db3c";
    }

    public final String LJIIIZ(FeelGoodEntranceParams feelGoodEntranceParams) {
        String enterFrom;
        if (feelGoodEntranceParams != null && (enterFrom = feelGoodEntranceParams.getEnterFrom()) != null && enterFrom.length() > 0) {
            return enterFrom;
        }
        return null;
    }

    public final boolean LJIJI(Integer num) {
        if (num != null) {
            if (num.intValue() == 200 || num.intValue() == 201 || num.intValue() == 400) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final C1214390hb8 LJIIJJI(String str) {
        String curUserId;
        User curUser;
        String serverDeviceId = TeaAgent.getServerDeviceId();
        IAccountUserService iAccountUserServiceUserService = AccountProxyService.userService();
        String nickname = null;
        if (iAccountUserServiceUserService != null) {
            curUserId = iAccountUserServiceUserService.getCurUserId();
        } else {
            curUserId = null;
        }
        IAccountUserService iAccountUserServiceUserService2 = AccountProxyService.userService();
        if (iAccountUserServiceUserService2 != null && (curUser = iAccountUserServiceUserService2.getCurUser()) != null) {
            nickname = curUser.getNickname();
        }
        return new C1214390hb8(str, serverDeviceId, curUserId, nickname, String.valueOf(AppContextManager.INSTANCE.getUpdateVersionCode()));
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x002c A[PHI: r0
      0x002c: PHI (r0v4 java.lang.String) = (r0v3 java.lang.String), (r0v8 java.lang.String) binds: [B:16:0x0029, B:9:0x0016] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String LJIIL(java.lang.String r4) {
        /*
            r3 = this;
            java.lang.String r2 = ""
            if (r4 == 0) goto L19
            java.util.HashMap<java.lang.String, X.0h8T> r1 = X.C1196550h8M.g
            boolean r0 = r1.containsKey(r4)
            if (r0 == 0) goto L19
            java.lang.Object r0 = r1.get(r4)
            X.0h8T r0 = (X.C1196620h8T) r0
            if (r0 == 0) goto L18
            java.lang.String r0 = r0.LIZ
            if (r0 != 0) goto L2c
        L18:
            return r2
        L19:
            X.0gfN r0 = X.C1178580gfN.LIZ
            com.ss.android.ugc.aweme.search.mob.ISearchCommonMobParamProvider r0 = r0.LIZ()
            if (r0 == 0) goto L18
            com.ss.android.ugc.aweme.search.mob.SearchCommonMobParam r0 = r0.LIZ()
            if (r0 == 0) goto L18
            java.lang.String r0 = r0.LIZ
            if (r0 != 0) goto L2c
            return r2
        L2c:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1196550h8M.LJIIL(java.lang.String):java.lang.String");
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x002c A[PHI: r0
      0x002c: PHI (r0v4 java.lang.String) = (r0v3 java.lang.String), (r0v8 java.lang.String) binds: [B:16:0x0029, B:9:0x0016] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String LJIILIIL(java.lang.String r4) {
        /*
            r3 = this;
            java.lang.String r2 = ""
            if (r4 == 0) goto L19
            java.util.HashMap<java.lang.String, X.0h8T> r1 = X.C1196550h8M.g
            boolean r0 = r1.containsKey(r4)
            if (r0 == 0) goto L19
            java.lang.Object r0 = r1.get(r4)
            X.0h8T r0 = (X.C1196620h8T) r0
            if (r0 == 0) goto L18
            java.lang.String r0 = r0.LIZIZ
            if (r0 != 0) goto L2c
        L18:
            return r2
        L19:
            X.0gfN r0 = X.C1178580gfN.LIZ
            com.ss.android.ugc.aweme.search.mob.ISearchCommonMobParamProvider r0 = r0.LIZ()
            if (r0 == 0) goto L18
            com.ss.android.ugc.aweme.search.mob.SearchCommonMobParam r0 = r0.LIZ()
            if (r0 == 0) goto L18
            java.lang.String r0 = r0.LIZIZ
            if (r0 != 0) goto L2c
            return r2
        L2c:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1196550h8M.LJIILIIL(java.lang.String):java.lang.String");
    }

    public final String LJIILJJIL(String str) {
        if (str == null) {
            return "";
        }
        HashMap<String, Long> map = d;
        if (map.containsKey(str)) {
            try {
                String str2 = c.format(map.get(str));
                Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                return str2;
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.sea.ut.sea455", "gsti", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return "";
    }

    public static JSONObject LJII(FeelGoodEntranceParams feelGoodEntranceParams) {
        String str;
        String str2;
        String curUserId;
        String nickname;
        User curUser;
        HashMap<String, C1014600cOt> map = f;
        String str3 = null;
        if (feelGoodEntranceParams != null) {
            str = feelGoodEntranceParams.LIZJ;
        } else {
            str = null;
        }
        C1014600cOt c1014600cOt = map.get(str);
        if (c1014600cOt != null) {
            str2 = c1014600cOt.LIZIZ;
        } else {
            str2 = null;
        }
        JSONObject jSONObject = new JSONObject();
        IAccountUserService iAccountUserServiceUserService = AccountProxyService.userService();
        if (iAccountUserServiceUserService != null) {
            curUserId = iAccountUserServiceUserService.getCurUserId();
        } else {
            curUserId = null;
        }
        jSONObject.put("user_id", curUserId);
        IAccountUserService iAccountUserServiceUserService2 = AccountProxyService.userService();
        if (iAccountUserServiceUserService2 != null && (curUser = iAccountUserServiceUserService2.getCurUser()) != null) {
            nickname = curUser.getNickname();
        } else {
            nickname = null;
        }
        jSONObject.put("user_name", nickname);
        jSONObject.put("web_id", TeaAgent.getServerDeviceId());
        jSONObject.put("os_name", "android");
        jSONObject.put("os_version", Build.VERSION.RELEASE);
        jSONObject.put("device_name", Build.MODEL);
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        jSONObject.put(Constants.EXTRA_KEY_APP_VERSION, String.valueOf(appContextManager.getUpdateVersionCode()));
        jSONObject.put("app_name", String.valueOf(appContextManager.getAppId()));
        C1196550h8M c1196550h8M = a;
        if (feelGoodEntranceParams != null) {
            str3 = feelGoodEntranceParams.LIZIZ;
        }
        jSONObject.put("showtime", c1196550h8M.LJIILJJIL(str3));
        jSONObject.put("search_id", c1196550h8M.LJIIL(str2));
        jSONObject.put("search_keyword", c1196550h8M.LJIILIIL(str2));
        JSONObject jSONObjectPut = jSONObject.put("search_type", str2);
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "with(...)");
        return jSONObjectPut;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    @Override // com.ss.android.ugc.aweme.search.utils.ISearchFeelGoodUtils
    public final String LIZLLL(String str) {
        if (str != null) {
            switch (str.hashCode()) {
                case -1617189999:
                    if (str.equals("vision_general")) {
                        return "general_vision";
                    }
                    break;
                case -85567126:
                    if (str.equals("experience")) {
                        return "search_experience";
                    }
                    break;
                case -80148248:
                    str.equals("general");
                    return "search_general";
                case 111178:
                    if (str.equals("poi")) {
                        return "search_poi";
                    }
                    break;
                case 3322092:
                    if (str.equals("live")) {
                        return "search_live";
                    }
                    break;
                case 3599307:
                    if (str.equals("user")) {
                        return "search_user";
                    }
                    break;
                case 98539350:
                    if (str.equals("goods")) {
                        return "search_goods";
                    }
                    break;
                case 100313435:
                    if (str.equals("image")) {
                        return "search_image";
                    }
                    break;
                case 104263205:
                    if (str.equals("music")) {
                        return "search_music";
                    }
                    break;
                case 112202875:
                    if (str.equals(UGCMonitor.TYPE_VIDEO)) {
                        return "search_video";
                    }
                    break;
                case 697547724:
                    if (str.equals("hashtag")) {
                        return "search_challenge";
                    }
                    break;
            }
        }
        return "search_general";
    }

    @Override // com.ss.android.ugc.aweme.search.utils.ISearchFeelGoodUtils
    public final void hideFeelGoodTips(FrameLayout frameLayout, Integer num) {
        int iIntValue;
        Intrinsics.checkNotNullParameter(frameLayout, "frameLayout");
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = R.id.rd4;
        }
        C1196020h7V c1196020h7V = (C1196020h7V) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout, iIntValue);
        if (c1196020h7V != null) {
            c1196020h7V.LIZLLL(true);
        }
    }

    @Override // com.ss.android.ugc.aweme.search.utils.ISearchFeelGoodUtils
    public final void removeFeelGoodEntrance(FrameLayout frameLayout, Integer num) {
        int iIntValue;
        Intrinsics.checkNotNullParameter(frameLayout, "frameLayout");
        C818440Vwt c818440Vwt = (C818440Vwt) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout, R.id._30w_res_0x7f0ac299);
        if (c818440Vwt != null) {
            c818440Vwt.LIZ();
        }
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = R.id.rd4;
        }
        C1196020h7V c1196020h7V = (C1196020h7V) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout, iIntValue);
        if (c1196020h7V != null) {
            c1196020h7V.LIZJ();
        }
        C1196560h8N c1196560h8N = (C1196560h8N) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout, R.id.w8s);
        if (c1196560h8N != null) {
            c1196560h8N.LIZ();
        }
        reset$search_release();
    }

    @Override // com.ss.android.ugc.aweme.search.utils.ISearchFeelGoodUtils
    public final void LJFF(LifecycleOwner lifecycleOwner, boolean z) {
        String str;
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Map<Integer, C1196580h8P> map = e;
        C1196580h8P c1196580h8P = (C1196580h8P) ((LinkedHashMap) map).get(Integer.valueOf(lifecycleOwner.hashCode()));
        if (c1196580h8P != null) {
            CountDownTimer countDownTimer = c1196580h8P.d;
            if (countDownTimer != null) {
                countDownTimer.cancel();
            }
            String str2 = null;
            c1196580h8P.d = null;
            if (z) {
                C1014600cOt c1014600cOt = f.get(c1196580h8P.a);
                C1196550h8M c1196550h8M = a;
                Long lValueOf = Long.valueOf(c1196580h8P.b * 1000);
                if (c1014600cOt != null) {
                    str = c1014600cOt.LIZ;
                    str2 = c1014600cOt.LIZIZ;
                } else {
                    str = null;
                }
                LJIILLIIL(c1196550h8M, false, lValueOf, str, str2, "research", "cancel", Long.valueOf((c1196580h8P.b * 1000) - c1196580h8P.e), 128);
            }
        }
        map.remove(Integer.valueOf(lifecycleOwner.hashCode()));
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00e0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJIIZILJ(X.C1196550h8M r14, com.ss.android.ugc.aweme.search.utils.FeelGoodEntranceParams r15) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 240
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1196550h8M.LJIIZILJ(X.0h8M, com.ss.android.ugc.aweme.search.utils.FeelGoodEntranceParams):void");
    }

    @Override // com.ss.android.ugc.aweme.search.utils.ISearchFeelGoodUtils
    public final void LJ(Fragment lifecycleOwner, FrameLayout container, FeelGoodEntranceParams params) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(params, "params");
        C1196570h8O.LIZ(lifecycleOwner, container, params);
    }

    public final void LJIJ(Context context, FeelGoodEntranceParams params, final Function1<? super Boolean, Unit> closeCallback) {
        C1014600cOt c1014600cOt;
        String str;
        String str2;
        String str3;
        String str4;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(closeCallback, "closeCallback");
        String str5 = params.LIZIZ;
        if (str5.length() <= 0 || (c1014600cOt = f.get(params.LIZJ)) == null) {
            return;
        }
        String str6 = c1014600cOt.LIZ;
        String str7 = c1014600cOt.LIZIZ;
        int i = params.LIZLLL;
        boolean zLJIJI = LJIJI(Integer.valueOf(i));
        String strLJIIIZ = LJIIIZ(params);
        if (strLJIIIZ == null) {
            strLJIIIZ = str6;
        }
        int i2 = params.LJIJ;
        Map<String, String> map = params.LJIIL;
        if (zLJIJI) {
            str = "h5_page";
        } else {
            str = "pop_up";
        }
        LJIILL(strLJIIIZ, str7, i2, false, map, str);
        if (!NetworkUtils.isNetworkAvailable(context)) {
            DmtToast.makeNegativeToast(context, R.string.network_unavailable).show();
            return;
        }
        if (zLJIJI) {
            if (i == 400) {
                Map<String, String> map2 = params.LJI;
                HashMap map3 = new HashMap();
                map3.put("search_id", LJIIL(str7));
                map3.put("keywords", LJIILIIL(str7));
                map3.put("task_id", str5);
                if (map2 != null && (!map2.isEmpty())) {
                    SearchJson.LIZ.getClass();
                    map3.put("feedback_entrance_params", SearchJson.LJI(map2));
                }
                C1196600h8R c1196600h8R = C1196630h8U.LIZ;
                SettingsManager settingsManager = SettingsManager.getInstance();
                C1196600h8R c1196600h8R2 = C1196630h8U.LIZ;
                C1196600h8R c1196600h8R3 = (C1196600h8R) settingsManager.getValueSafely("search_fg_add_query", C1196600h8R.class, c1196600h8R2);
                if (c1196600h8R3 == null) {
                    c1196600h8R3 = c1196600h8R2;
                }
                String strLJ = c1196600h8R3.LJ();
                C1196600h8R c1196600h8R4 = (C1196600h8R) SettingsManager.getInstance().getValueSafely("search_fg_add_query", C1196600h8R.class, c1196600h8R2);
                if (c1196600h8R4 != null) {
                    c1196600h8R2 = c1196600h8R4;
                }
                if (c1196600h8R2.LIZLLL()) {
                    map3.put("need_replace", strLJ);
                    map3.put("search_content", LJIILIIL(str7));
                }
                Uri.Builder builderBuildUpon = Uri.parse("https://survey.feelgood.cn/landing-page/douyin-test/").buildUpon();
                Set<Map.Entry> setEntrySet = map3.entrySet();
                Intrinsics.checkNotNullExpressionValue(setEntrySet, "<get-entries>(...)");
                for (Map.Entry entry : setEntrySet) {
                    builderBuildUpon.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("aweme://webview/?url=");
                sb.append(URLEncoder.encode(builderBuildUpon.build().toString(), "UTF-8"));
                SmartRouter.buildRoute(context, StringBuilderCache.release(sb)).open();
                return;
            }
            C970430bFe c970430bFe = params.LJIIZILJ;
            if (c970430bFe != null && Intrinsics.areEqual(c970430bFe.LJ, Boolean.TRUE)) {
                C970430bFe c970430bFe2 = params.LJIIZILJ;
                if (c970430bFe2 != null) {
                    str2 = c970430bFe2.LIZLLL;
                } else {
                    str2 = null;
                }
                if (AwemeRawAdExtensions.LJIIZILJ(str2)) {
                    C1196600h8R c1196600h8R5 = C1196630h8U.LIZ;
                    SettingsManager settingsManager2 = SettingsManager.getInstance();
                    C1196600h8R c1196600h8R6 = C1196630h8U.LIZ;
                    C1196600h8R c1196600h8R7 = (C1196600h8R) settingsManager2.getValueSafely("search_fg_add_query", C1196600h8R.class, c1196600h8R6);
                    if (c1196600h8R7 == null) {
                        c1196600h8R7 = c1196600h8R6;
                    }
                    String strLIZJ = c1196600h8R7.LIZJ();
                    C1196600h8R c1196600h8R8 = (C1196600h8R) SettingsManager.getInstance().getValueSafely("search_fg_add_query", C1196600h8R.class, c1196600h8R6);
                    if (c1196600h8R8 != null) {
                        c1196600h8R6 = c1196600h8R8;
                    }
                    HashMap<String, String> mapLJI = LJI(strLJIIIZ, str7, str5, true, strLIZJ, c1196600h8R6.LIZIZ());
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("SearchFeelGoodUtils.openFeelGood: openByteSurveyWebView params.responseData?.questionnaireUrl=");
                    C970430bFe c970430bFe3 = params.LJIIZILJ;
                    if (c970430bFe3 != null) {
                        str3 = c970430bFe3.LIZLLL;
                    } else {
                        str3 = null;
                    }
                    sb2.append(str3);
                    sb2.append(' ');
                    StringBuilderCache.release(sb2);
                    C970430bFe c970430bFe4 = params.LJIIZILJ;
                    if (c970430bFe4 != null) {
                        str4 = c970430bFe4.LIZLLL;
                    } else {
                        str4 = null;
                    }
                    if (AwemeRawAdExtensions.LJIIZILJ(str4)) {
                        Uri.Builder builderBuildUpon2 = Uri.parse(String.valueOf(str4)).buildUpon();
                        Set<Map.Entry<String, String>> setEntrySet2 = mapLJI.entrySet();
                        Intrinsics.checkNotNullExpressionValue(setEntrySet2, "<get-entries>(...)");
                        Iterator<T> it = setEntrySet2.iterator();
                        while (it.hasNext()) {
                            Map.Entry entry2 = (Map.Entry) it.next();
                            builderBuildUpon2.appendQueryParameter((String) entry2.getKey(), (String) entry2.getValue());
                        }
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("aweme://webview/?url=");
                        sb3.append(URLEncoder.encode(builderBuildUpon2.build().toString(), "UTF-8"));
                        SmartRouter.buildRoute(context, StringBuilderCache.release(sb3)).open();
                        return;
                    }
                    return;
                }
            }
            C1196600h8R c1196600h8R9 = C1196630h8U.LIZ;
            SettingsManager settingsManager3 = SettingsManager.getInstance();
            C1196600h8R c1196600h8R10 = C1196630h8U.LIZ;
            C1196600h8R c1196600h8R11 = (C1196600h8R) settingsManager3.getValueSafely("search_fg_add_query", C1196600h8R.class, c1196600h8R10);
            if (c1196600h8R11 == null) {
                c1196600h8R11 = c1196600h8R10;
            }
            String strLIZJ2 = c1196600h8R11.LIZJ();
            C1196600h8R c1196600h8R12 = (C1196600h8R) SettingsManager.getInstance().getValueSafely("search_fg_add_query", C1196600h8R.class, c1196600h8R10);
            if (c1196600h8R12 != null) {
                c1196600h8R10 = c1196600h8R12;
            }
            HashMap<String, String> mapLJI2 = LJI(strLJIIIZ, str7, str5, true, strLIZJ2, c1196600h8R10.LIZIZ());
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("https://survey.feelgood.cn/s/");
            sb4.append(str5);
            Uri.Builder builderBuildUpon3 = Uri.parse(StringBuilderCache.release(sb4)).buildUpon();
            Set<Map.Entry<String, String>> setEntrySet3 = mapLJI2.entrySet();
            Intrinsics.checkNotNullExpressionValue(setEntrySet3, "<get-entries>(...)");
            Iterator<T> it2 = setEntrySet3.iterator();
            while (it2.hasNext()) {
                Map.Entry entry3 = (Map.Entry) it2.next();
                builderBuildUpon3.appendQueryParameter((String) entry3.getKey(), (String) entry3.getValue());
            }
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("aweme://webview/?url=");
            sb5.append(URLEncoder.encode(builderBuildUpon3.build().toString(), "UTF-8"));
            SmartRouter.buildRoute(context, StringBuilderCache.release(sb5)).open();
            return;
        }
        HashMap<String, String> mapLJI3 = LJI(strLJIIIZ, str7, str5, false, "0", false);
        Map<String, String> map4 = params.LJIIJJI;
        if (map4 != null) {
            for (Map.Entry<String, String> entry4 : map4.entrySet()) {
                mapLJI3.put(entry4.getKey(), entry4.getValue());
            }
        }
        String strLJIIIIZZ = LJIIIIZZ(params.LIZJ);
        final C1196760h8h c1196760h8h = new C1196760h8h(context, true);
        c1196760h8h.LJFF = str5;
        c1196760h8h.LJ = mapLJI3;
        Boolean boolLIZIZ = C965310b7O.LIZ.LIZIZ();
        if (boolLIZIZ != null && !boolLIZIZ.booleanValue()) {
            FeelGoodServiceImpl.LIZIZ().LIZ();
            C818840VxX.LIZ.LIZIZ = LJIIJJI(strLJIIIIZZ);
            C818840VxX.LIZ.LIZIZ(new InterfaceC1214530hbM() { // from class: X.0h8W
                @Override // X.InterfaceC1214530hbM
                public final void LIZ() {
                }

                @Override // X.InterfaceC1214530hbM
                public final void LIZIZ() {
                }

                @Override // X.InterfaceC1214530hbM
                public final void LIZJ() {
                }

                @Override // X.InterfaceC1214530hbM
                public final void LJ(int i3, String str8) {
                }

                @Override // X.InterfaceC1214530hbM
                public final void LJFF(boolean z, C1214500hbJ c1214500hbJ, int i3, String str8) {
                }

                @Override // X.InterfaceC1214530hbM
                public final void LIZLLL(boolean z) {
                    closeCallback.invoke(Boolean.valueOf(z));
                }
            }, c1196760h8h);
            return;
        }
        C1196690h8a c1196690h8a = SearchFeelGoodDialog.Companion;
        C1214390hb8 config = LJIIJJI(strLJIIIIZZ);
        InterfaceC1214530hbM interfaceC1214530hbM = new InterfaceC1214530hbM() { // from class: X.0h8g
            @Override // X.InterfaceC1214530hbM
            public final void LIZ() {
            }

            @Override // X.InterfaceC1214530hbM
            public final void LIZIZ() {
            }

            @Override // X.InterfaceC1214530hbM
            public final void LIZJ() {
            }

            @Override // X.InterfaceC1214530hbM
            public final void LJFF(boolean z, C1214500hbJ c1214500hbJ, int i3, String str8) {
            }

            @Override // X.InterfaceC1214530hbM
            public final void LIZLLL(boolean z) {
                closeCallback.invoke(Boolean.valueOf(z));
            }

            @Override // X.InterfaceC1214530hbM
            public final void LJ(int i3, String str8) {
                SearchFeedbackErrorMobEvent searchFeedbackErrorMobEvent = new SearchFeedbackErrorMobEvent();
                Map<String, String> map5 = c1196760h8h.LJ;
                Intrinsics.checkNotNullExpressionValue(map5, "getExtraParams(...)");
                searchFeedbackErrorMobEvent.LJLJL(map5);
                searchFeedbackErrorMobEvent.LJJI("task_id", c1196760h8h.LJFF);
                searchFeedbackErrorMobEvent.LJJI("code", String.valueOf(i3));
                searchFeedbackErrorMobEvent.LJJI("error_msg", str8);
                searchFeedbackErrorMobEvent.post();
            }
        };
        c1196690h8a.getClass();
        Intrinsics.checkNotNullParameter(config, "config");
        if (!SearchFeelGoodDialog.isShowing) {
            SearchFeelGoodDialog.isShowing = true;
            if (TextUtils.isEmpty(config.LIZJ)) {
                config.LIZJ = C1214410hbA.LIZ();
            }
            SearchFeelGoodDialog searchFeelGoodDialog = new SearchFeelGoodDialog(context, c1196760h8h, config);
            searchFeelGoodDialog.setFeelGoodCallBack(interfaceC1214530hbM);
            searchFeelGoodDialog.setNeedLoading(true);
            searchFeelGoodDialog.setStatusCallBack(new InterfaceC1221550hmg() { // from class: X.0h8Z
                @Override // X.InterfaceC1221550hmg
                public final void LIZ(boolean z) {
                    if (!z) {
                        SearchFeelGoodDialog.isShowing = false;
                    }
                }
            });
            Window window = searchFeelGoodDialog.getWindow();
            if (window != null) {
                window.setBackgroundDrawable(new ColorDrawable(c1196760h8h.LIZLLL));
            }
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(searchFeelGoodDialog, new ADListenerS432S0200000_26(interfaceC1214530hbM, c1196760h8h, 1));
            if (c1196760h8h.LIZJ > 0.0d) {
                Calendar calendar = Calendar.getInstance();
                calendar.add(14, (int) Math.ceil(c1196760h8h.LIZJ * 1000));
                searchFeelGoodDialog.setRequestTimeoutAt(calendar.getTime());
            }
            searchFeelGoodDialog.loadWebUrl(searchFeelGoodDialog.getFeelGoodUrl());
            C0WDF.LIZIZ(searchFeelGoodDialog);
        }
    }

    public final void LJIJJLI(int i, LifecycleOwner lifecycleOwner, String eventId, InterfaceC970420bFd responseCallBack) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(eventId, "eventId");
        Intrinsics.checkNotNullParameter(responseCallBack, "responseCallBack");
        LJIJJ(i, lifecycleOwner, responseCallBack, null, eventId, null, null);
    }

    public final void LJIIJ(final String str, String searchType, final InterfaceC970420bFd interfaceC970420bFd, final LifecycleOwner lifecycleOwner, C1196380h85 c1196380h85) throws Throwable {
        String str2;
        Observable<SearchSurveyResponse> surveyInfoFromEcommerce;
        final long jCurrentTimeMillis = System.currentTimeMillis();
        if (!Intrinsics.areEqual(searchType, "goods_image_search") && !Intrinsics.areEqual(searchType, "goods_search")) {
            String keyword = LJIILIIL(searchType);
            String searchId = LJIIL(searchType);
            if (searchType == null) {
                searchType = "general";
            }
            String str3 = SearchApi.LIZ;
            Intrinsics.checkNotNullParameter(keyword, "keyword");
            Intrinsics.checkNotNullParameter(searchId, "searchId");
            surveyInfoFromEcommerce = SearchApi.LIZ().getSurveyInfo(keyword, searchId, searchType, 2);
        } else {
            String searchId2 = LJIIL(searchType);
            String str4 = null;
            if (c1196380h85 != null) {
                str2 = c1196380h85.LIZ;
                str4 = c1196380h85.LIZIZ;
            } else {
                str2 = null;
            }
            String str5 = SearchApi.LIZ;
            Intrinsics.checkNotNullParameter(searchId2, "searchId");
            Intrinsics.checkNotNullParameter(searchType, "searchType");
            surveyInfoFromEcommerce = SearchApi.LIZ().getSurveyInfoFromEcommerce(searchId2, searchType, str2, str4);
        }
        Single.fromObservable(surveyInfoFromEcommerce).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SingleObserver<SearchSurveyResponse>() { // from class: X.0cOr
            @Override // io.reactivex.SingleObserver
            public final void onSubscribe(Disposable d2) {
                Intrinsics.checkNotNullParameter(d2, "d");
            }

            @Override // io.reactivex.SingleObserver
            public final void onError(Throwable e2) {
                Intrinsics.checkNotNullParameter(e2, "e");
                Task.call(new ACallableS410S0100000_23(interfaceC970420bFd, 21), Task.UI_THREAD_EXECUTOR);
            }

            /* JADX WARN: Type inference failed for: r12v0, types: [X.0cOs] */
            @Override // io.reactivex.SingleObserver
            public final void onSuccess(SearchSurveyResponse searchSurveyResponse) {
                SearchSurveyTask searchSurveyTaskLIZ;
                final Integer delayDuration;
                C1014600cOt c1014600cOt;
                SearchSurveyTask searchSurveyTaskLIZ2;
                final SearchSurveyResponse surveyResponse = searchSurveyResponse;
                Intrinsics.checkNotNullParameter(surveyResponse, "surveyResponse");
                SearchSurveyItem searchSurveyItemLIZ = surveyResponse.LIZ();
                if (searchSurveyItemLIZ != null && (searchSurveyTaskLIZ = searchSurveyItemLIZ.LIZ()) != null) {
                    long j = jCurrentTimeMillis;
                    String str6 = str;
                    LifecycleOwner lifecycleOwner2 = lifecycleOwner;
                    final InterfaceC970420bFd interfaceC970420bFd2 = interfaceC970420bFd;
                    final String taskId = searchSurveyTaskLIZ.getTaskId();
                    if (taskId != null && taskId.length() != 0) {
                        Long lValueOf = Long.valueOf(j);
                        C1196550h8M c1196550h8M = C1196550h8M.a;
                        c1196550h8M.getClass();
                        C1196550h8M.d.put(taskId, lValueOf);
                        final int surveyType = searchSurveyTaskLIZ.getSurveyType();
                        SearchSurveyItem searchSurveyItemLIZ2 = surveyResponse.LIZ();
                        if (searchSurveyItemLIZ2 != null && (searchSurveyTaskLIZ2 = searchSurveyItemLIZ2.LIZ()) != null) {
                            delayDuration = searchSurveyTaskLIZ2.getDelayDuration();
                        } else {
                            delayDuration = null;
                        }
                        final Function0<Unit> function0 = new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.search.utils.SearchFeelGoodUtils$getFeelGood$1$onSuccess$1$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public /* bridge */ /* synthetic */ Unit invoke() {
                                final InterfaceC970420bFd interfaceC970420bFd3 = interfaceC970420bFd2;
                                final String str7 = taskId;
                                final int i = surveyType;
                                final SearchSurveyResponse searchSurveyResponse2 = surveyResponse;
                                Task.call(new Callable() { // from class: X.0bFf
                                    @Override // java.util.concurrent.Callable
                                    public final Object call() {
                                        String byteSurveyUrl;
                                        SearchSurveyTask searchSurveyTaskLIZ3;
                                        CommonConfig commonConfig;
                                        SearchSurveyTask searchSurveyTaskLIZ4;
                                        CommonConfig commonConfig2;
                                        try {
                                            InterfaceC970420bFd interfaceC970420bFd4 = interfaceC970420bFd3;
                                            String str8 = str7;
                                            int i2 = i;
                                            Boolean bool = Boolean.FALSE;
                                            SearchSurveyItem searchSurveyItemLIZ3 = searchSurveyResponse2.LIZ();
                                            Boolean boolValueOf = null;
                                            if (searchSurveyItemLIZ3 != null && (searchSurveyTaskLIZ4 = searchSurveyItemLIZ3.LIZ()) != null && (commonConfig2 = searchSurveyTaskLIZ4.getCommonConfig()) != null) {
                                                byteSurveyUrl = commonConfig2.getByteSurveyUrl();
                                            } else {
                                                byteSurveyUrl = null;
                                            }
                                            SearchSurveyItem searchSurveyItemLIZ4 = searchSurveyResponse2.LIZ();
                                            if (searchSurveyItemLIZ4 != null && (searchSurveyTaskLIZ3 = searchSurveyItemLIZ4.LIZ()) != null && (commonConfig = searchSurveyTaskLIZ3.getCommonConfig()) != null) {
                                                boolValueOf = Boolean.valueOf(commonConfig.getByteSurvey());
                                            }
                                            interfaceC970420bFd4.LIZ(true, str8, i2, new C970430bFe(bool, str8, i2, byteSurveyUrl, boolValueOf));
                                            return Unit.INSTANCE;
                                        } catch (Exception e2) {
                                            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.sea.ut.SearchFeelGoodUtils$getFeelGood$1$onSuccess$1$2$1", "cal", "java/lang/Exception", ProfileManager.VERSION);
                                            StringBuilder sb = StringBuilderCache.get();
                                            sb.append("resultCallBackError: ");
                                            sb.append(e2);
                                            StringBuilderCache.release(sb);
                                            return 0;
                                        }
                                    }
                                }, Task.UI_THREAD_EXECUTOR);
                                return Unit.INSTANCE;
                            }
                        };
                        if (ABManager.getInstance().getBooleanValue(true, "feelgood_need_delay", 31744, true) && delayDuration != null) {
                            if (delayDuration.intValue() == 0) {
                                function0.invoke();
                                return;
                            }
                            if (!new IntRange(1, 600).contains(delayDuration.intValue()) || (c1014600cOt = C1196550h8M.f.get(str6)) == null) {
                                return;
                            }
                            final String str7 = c1014600cOt.LIZ;
                            final String str8 = c1014600cOt.LIZIZ;
                            c1196550h8M.LJFF(lifecycleOwner2, false);
                            final int iHashCode = lifecycleOwner2.hashCode();
                            Map<Integer, C1196580h8P> map = C1196550h8M.e;
                            Integer numValueOf = Integer.valueOf(iHashCode);
                            Intrinsics.checkNotNull(delayDuration);
                            C1196580h8P c1196580h8P = new C1196580h8P(str6, delayDuration.intValue(), new InterfaceC1196670h8Y() { // from class: X.0cOs
                                @Override // X.InterfaceC1196670h8Y
                                public final void LIZ() {
                                }

                                @Override // X.InterfaceC1196670h8Y
                                public final void onStart() {
                                }

                                @Override // X.InterfaceC1196670h8Y
                                public final void onFinish() {
                                    C1196550h8M.LJIILLIIL(C1196550h8M.a, false, Long.valueOf(delayDuration.intValue() * 1000), str7, str8, null, "finish", Long.valueOf(delayDuration.intValue() * 1000), 128);
                                    function0.invoke();
                                }

                                @Override // X.InterfaceC1196670h8Y
                                public final void LIZIZ(long j2) {
                                    C1196550h8M.LJIILLIIL(C1196550h8M.a, false, Long.valueOf(delayDuration.intValue() * 1000), str7, str8, "page_destroy", "cancel", Long.valueOf((delayDuration.intValue() * 1000) - j2), 128);
                                    C1196550h8M.e.remove(Integer.valueOf(iHashCode));
                                }
                            });
                            lifecycleOwner2.getLifecycle().addObserver(c1196580h8P);
                            C1196550h8M.LJIILLIIL(c1196550h8M, true, Long.valueOf(delayDuration.intValue() * 1000), str7, str8, null, null, null, ReportExperiment.MASK_REPORT);
                            CountDownTimer countDownTimer = c1196580h8P.d;
                            if (countDownTimer != null) {
                                countDownTimer.start();
                            }
                            map.put(numValueOf, c1196580h8P);
                            return;
                        }
                        function0.invoke();
                        return;
                    }
                    Task.call(new ACallableS410S0100000_23(interfaceC970420bFd2, 22), Task.UI_THREAD_EXECUTOR);
                }
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.search.utils.ISearchFeelGoodUtils
    public final void showFeelGoodView(LifecycleOwner lifecycleOwner, FrameLayout frameLayout, FeelGoodEntranceParams params, ISearchFeelGoodEntranceViewCompanion iSearchFeelGoodEntranceViewCompanion, Integer num) throws Resources.NotFoundException {
        String string;
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(frameLayout, "frameLayout");
        Intrinsics.checkNotNullParameter(params, "params");
        int i = params.LIZ;
        if (i != 0) {
            if (i == 1 && !ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false).getInnerPushService().isInnerPushShowing()) {
                final C818440Vwt c818440Vwt = (C818440Vwt) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout, R.id._30w_res_0x7f0ac299);
                if (c818440Vwt == null) {
                    Context context = frameLayout.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    c818440Vwt = new C818440Vwt(context);
                    lifecycleOwner.getLifecycle().addObserver(c818440Vwt);
                    c818440Vwt.setId(R.id._30w_res_0x7f0ac299);
                    SceneContextHookUtil.setViewInvokePoint(c818440Vwt, "com.ss.android.ugc.aweme.discover.widget.SearchFeelGoodPopupView$Companion.showFeelGood()");
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2, 80);
                    layoutParams.bottomMargin = (int) UIUtils.dip2Px(frameLayout.getContext(), 4.0f);
                    frameLayout.addView(c818440Vwt, layoutParams);
                }
                c818440Vwt.b = params;
                c818440Vwt.setVisibility(8);
                c818440Vwt.setAlpha(0.0f);
                c818440Vwt.setTranslationY(0.0f);
                FeelGoodEntranceParams feelGoodEntranceParams = c818440Vwt.b;
                String string2 = null;
                if (feelGoodEntranceParams != null) {
                    string = feelGoodEntranceParams.LJ;
                    string2 = feelGoodEntranceParams.LJFF;
                } else {
                    string = null;
                }
                TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c818440Vwt, R.id._0mg_res_0x7f0aad5c);
                if (string == null || StringsKt__StringsKt.isBlank(string)) {
                    string = c818440Vwt.getResources().getString(R.string.__res_0x7f1178b1);
                }
                textView.setText(string);
                TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c818440Vwt, R.id.zfd);
                if (string2 == null || StringsKt__StringsKt.isBlank(string2)) {
                    string2 = c818440Vwt.getResources().getString(R.string.__res_0x7f1178ae);
                }
                textView2.setText(string2);
                c818440Vwt.animate().alpha(1.0f).translationY(UIUtils.dip2Px(c818440Vwt.getContext(), -30.0f)).setListener(new AnimatorListenerAdapter() { // from class: X.0Vwx
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationStart(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        super.onAnimationStart(animation);
                        c818440Vwt.setVisibility(0);
                    }

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animation) throws JSONException {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        super.onAnimationEnd(animation);
                        final C818440Vwt c818440Vwt2 = c818440Vwt;
                        CountDownTimer countDownTimer = c818440Vwt2.a;
                        if (countDownTimer != null) {
                            countDownTimer.cancel();
                        }
                        CountDownTimer countDownTimer2 = new CountDownTimer(5000L, 1000L, new CountDownTimer.CountDownTimerListener() { // from class: X.0Vww
                            @Override // com.ss.android.ugc.aweme.util.CountDownTimer.CountDownTimerListener
                            public final void onTick(long j) {
                            }

                            @Override // com.ss.android.ugc.aweme.util.CountDownTimer.CountDownTimerListener
                            public final void onStart() {
                                c818440Vwt2.getClass();
                            }

                            @Override // com.ss.android.ugc.aweme.util.CountDownTimer.CountDownTimerListener
                            public final void onFinish() {
                                final C818440Vwt c818440Vwt3 = c818440Vwt2;
                                c818440Vwt3.animate().alpha(0.0f).translationY(UIUtils.dip2Px(c818440Vwt3.getContext(), 30.0f)).setListener(new AnimatorListenerAdapter() { // from class: X.0Vwv
                                    public DelegateAnimatorListener _d_p;

                                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                    public final void onAnimationEnd(Animator animation2) {
                                        Intrinsics.checkNotNullParameter(animation2, "animation");
                                        super.onAnimationEnd(animation2);
                                        c818440Vwt3.LIZ();
                                    }
                                }).start();
                            }
                        });
                        c818440Vwt2.a = countDownTimer2;
                        countDownTimer2.start();
                        C1196550h8M.LJIIZILJ(C1196550h8M.a, c818440Vwt.b);
                    }
                }).start();
                return;
            }
            return;
        }
        if (iSearchFeelGoodEntranceViewCompanion == null) {
            C1196020h7V.l.showFeelGood(lifecycleOwner, frameLayout, params, num);
        } else {
            iSearchFeelGoodEntranceViewCompanion.showFeelGood(lifecycleOwner, frameLayout, params, num);
        }
    }

    public final void LJIILL(String str, String str2, int i, boolean z, Map map, String str3) {
        BaseSearchMobEvent searchFeelGoodClickMobEvent;
        String str4;
        if (z) {
            searchFeelGoodClickMobEvent = new SearchFeelGoodShowMobEvent();
        } else {
            searchFeelGoodClickMobEvent = new SearchFeelGoodClickMobEvent();
        }
        String strLJIIL = LJIIL(str2);
        searchFeelGoodClickMobEvent.LJJLIIIJL(C1972707hK.LIZ.LJFF(strLJIIL));
        searchFeelGoodClickMobEvent.LJJLIIIJ(strLJIIL);
        searchFeelGoodClickMobEvent.LJJLL(strLJIIL);
        searchFeelGoodClickMobEvent.LJJZ(LJIILIIL(str2));
        if (str2 == null) {
            str4 = "general";
        } else {
            str4 = str2;
        }
        searchFeelGoodClickMobEvent.LJLIIIL(str4);
        searchFeelGoodClickMobEvent.LJJIJIIJI(str);
        searchFeelGoodClickMobEvent.LJJI("survey_style_type", str3);
        if (Intrinsics.areEqual(str2, "general") && i != -1) {
            searchFeelGoodClickMobEvent.LJJI("max_scan_depth", String.valueOf(Integer.valueOf(i)));
            Intrinsics.checkNotNull(searchFeelGoodClickMobEvent, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.BaseSearchMobEvent");
        }
        if (map != null) {
            searchFeelGoodClickMobEvent.appendExtraParams(map);
        }
        searchFeelGoodClickMobEvent.post();
    }

    public final HashMap<String, String> LJI(String str, String str2, String str3, boolean z, String str4, boolean z2) {
        String str5;
        String str6;
        HashMap<String, String> map = new HashMap<>();
        map.put("search_id", LJIIL(str2));
        map.put("search_keyword", LJIILIIL(str2));
        map.put("source", str);
        if (str2 == null) {
            str5 = "general";
        } else {
            str5 = str2;
        }
        map.put("search_type", str5);
        map.put("os_name", "android");
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        map.put("app_name", String.valueOf(appContextManager.getAppId()));
        map.put(Constants.EXTRA_KEY_APP_VERSION, String.valueOf(appContextManager.getUpdateVersionCode()));
        if (z) {
            str6 = "h5_page";
        } else {
            str6 = "pop_up";
        }
        map.put("survey_style_type", str6);
        map.put("showtime", LJIILJJIL(str3));
        map.put("clicktime", c.format(Long.valueOf(System.currentTimeMillis())));
        if (((Boolean) SearchHideUrlPrivacySettings.LIZ.getValue()).booleanValue()) {
            map.put("show_search_more_panel_type", ProfileManager.VERSION);
        }
        if (z2) {
            map.put("need_replace", str4);
            map.put("search_content", LJIILIIL(str2));
        }
        return map;
    }

    @Override // com.ss.android.ugc.aweme.search.utils.ISearchFeelGoodUtils
    public final void LIZJ(int i, LifecycleOwner lifecycleOwner, InterfaceC970420bFd responseCallBack, C1196380h85 c1196380h85, String eventId, String str, String str2) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(eventId, "eventId");
        Intrinsics.checkNotNullParameter(responseCallBack, "responseCallBack");
        LJIJJ(i, lifecycleOwner, responseCallBack, c1196380h85, eventId, str, str2);
    }

    public final void LJIJJ(int i, LifecycleOwner lifecycleOwner, InterfaceC970420bFd responseCallBack, C1196380h85 c1196380h85, String eventId, String str, String str2) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(eventId, "eventId");
        Intrinsics.checkNotNullParameter(responseCallBack, "responseCallBack");
        Task.call(new ACallableS0S3301000_26(i, lifecycleOwner, responseCallBack, c1196380h85, eventId, str, str2, 1), Task.BACKGROUND_EXECUTOR);
    }

    public static void LJIILLIIL(C1196550h8M c1196550h8M, boolean z, Long l, String str, String str2, String str3, String str4, Long l2, int i) {
        BaseSearchMobEvent searchFeelGoodEntranceDelayEnd;
        String str5;
        if ((i & 16) != 0) {
            str3 = null;
        }
        if ((i & 32) != 0) {
            str4 = null;
        }
        if ((i & 64) != 0) {
            l2 = null;
        }
        c1196550h8M.getClass();
        if (z) {
            searchFeelGoodEntranceDelayEnd = new SearchFeelGoodEntranceDelayStart();
            searchFeelGoodEntranceDelayEnd.LJJI("column_type", String.valueOf(Long.valueOf(System.currentTimeMillis())));
            searchFeelGoodEntranceDelayEnd.LJJI("delay_time", String.valueOf(l));
        } else {
            searchFeelGoodEntranceDelayEnd = new SearchFeelGoodEntranceDelayEnd();
            searchFeelGoodEntranceDelayEnd.LJJI("delay_time", String.valueOf(l));
            searchFeelGoodEntranceDelayEnd.LJJI("cancel_type", str3);
            searchFeelGoodEntranceDelayEnd.LJJI("end_type", str4);
            searchFeelGoodEntranceDelayEnd.LJJI("real_delay_time", String.valueOf(l2));
        }
        searchFeelGoodEntranceDelayEnd.LJJLL(c1196550h8M.LJIIL(str2));
        if (str2 == null) {
            str5 = "general";
        } else {
            str5 = str2;
        }
        searchFeelGoodEntranceDelayEnd.LJJZ(c1196550h8M.LJIILIIL(str5));
        searchFeelGoodEntranceDelayEnd.LJLIIIL(str2);
        searchFeelGoodEntranceDelayEnd.LJJIJIIJI(str);
        searchFeelGoodEntranceDelayEnd.post();
    }
}
