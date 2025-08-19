package X;

import android.text.TextUtils;
import com.bytedance.ad.common.zaid.ZAIDUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.commercialize.log.AdLogException;
import com.ss.android.ugc.aweme.commercialize.log.interceptor.AdCommonHandleDurationInterceptor;
import com.ss.android.ugc.aweme.commercialize.model.SearchData;
import com.ss.android.ugc.aweme.commercialize.pitaya.IAdShortConvertService;
import com.ss.android.ugc.aweme.commercialize.pitaya.service.ShortConvertServiceImpl;
import com.ss.android.ugc.aweme.commercialize.service.AdCommonClickExtraParamsService;
import com.ss.android.ugc.aweme.commercialize.service.ISendTrackService;
import com.ss.android.ugc.aweme.commercialize.setting.AdPowerLogSettings;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.feature.api.IMLDataCenterService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.AwemeSplashInfo;
import com.ss.android.ugc.aweme.landpage.AdLandPageServiceImpl;
import com.ss.android.ugc.aweme.ml.api.SmartOHRService;
import com.ss.android.ugc.aweme.ml.feature.MLDataCenterServiceImpl;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonService;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import defpackage.ZAIDABConfig;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt___SequencesKt;
import kotlin.text.Regex;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.12YP, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C12YP {
    public static final Object LIZ = new Object();
    public static final ConcurrentHashMap<InterfaceC970480bFj, Object> LIZIZ = new ConcurrentHashMap<>();

    static {
        LIZIZ(new AdCommonHandleDurationInterceptor());
        LIZIZ(new InterfaceC970480bFj() { // from class: X.12YO
            @Override // X.InterfaceC970480bFj
            public final void LIZ(Aweme aweme, C19818112Zc innerAdLog) {
                Intrinsics.checkNotNullParameter(innerAdLog, "innerAdLog");
                IPadCommonService iPadCommonServiceLIZJ = PadCommonServiceImpl.LIZJ();
                if (iPadCommonServiceLIZJ.isPad()) {
                    innerAdLog.LIZJ(Integer.valueOf(1 - iPadCommonServiceLIZJ.LJJIIJZLJL()), "is_portrait");
                }
            }
        });
        LIZIZ(new InterfaceC970480bFj() { // from class: X.13jb
            @Override // X.InterfaceC970480bFj
            public final void LIZ(Aweme aweme, C19818112Zc innerAdLog) {
                int iLIZ;
                float fLIZIZ;
                Intrinsics.checkNotNullParameter(innerAdLog, "innerAdLog");
                if (C231300o8.LIZ == null) {
                    try {
                        List<String> listEmptyList = (List) ABManager.getInstance().getValueSafely(true, "log_with_ohr_data_config", 31744, List.class, C231300o8.LIZ);
                        if (listEmptyList == null) {
                            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                        }
                        C231300o8.LIZ = listEmptyList;
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com1.set.oh", "gohrlabli", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                }
                List<String> list = C231300o8.LIZ;
                if (list != null && list.contains(innerAdLog.LIZIZ)) {
                    SmartOHRService smartOHRService = C1212510hY6.LIZ;
                    C962250b2S c962250b2SLIZ = smartOHRService.LIZ();
                    if (c962250b2SLIZ != null) {
                        iLIZ = c962250b2SLIZ.LIZ();
                    } else {
                        iLIZ = 0;
                    }
                    innerAdLog.LIZJ(Integer.valueOf(iLIZ), "hand");
                    DecimalFormat decimalFormat = C20134913jc.LIZ;
                    C962250b2S c962250b2SLIZ2 = smartOHRService.LIZ();
                    if (c962250b2SLIZ2 != null) {
                        fLIZIZ = c962250b2SLIZ2.LIZIZ();
                    } else {
                        fLIZIZ = 0.0f;
                    }
                    RoundingMode roundingMode = RoundingMode.FLOOR;
                    Intrinsics.checkNotNullParameter(roundingMode, "roundingMode");
                    DecimalFormat decimalFormat2 = C20134913jc.LIZ;
                    decimalFormat2.setRoundingMode(roundingMode);
                    innerAdLog.LIZJ(decimalFormat2.format(Float.valueOf(fLIZIZ)), "hand_prob");
                }
            }
        });
        LIZIZ(new InterfaceC970480bFj() { // from class: X.12Zi
            public final Map<String, String> LIZ = new LinkedHashMap();

            @Override // X.InterfaceC970480bFj
            public final void LIZ(Aweme aweme, C19818112Zc innerAdLog) {
                Boolean boolValueOf;
                Intrinsics.checkNotNullParameter(innerAdLog, "innerAdLog");
                if (Intrinsics.areEqual("show", innerAdLog.LIZIZ)) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    if (aweme != null) {
                        innerAdLog.LIZJ(Long.valueOf(jCurrentTimeMillis - aweme.getLocalCreateTime()), "receive_show_gap");
                    }
                    AdCommonClickExtraParamsService.LJ().LIZ(jCurrentTimeMillis, innerAdLog.LIZJ);
                    C21403518ik.LIZ.getClass();
                    int iCount = 0;
                    C21403518ik.LIZJ = false;
                    if (aweme != null) {
                        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
                        if (awemeRawAdLIZIZ != null) {
                            int mobShowCount = awemeRawAdLIZIZ.getMobShowCount();
                            AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme);
                            if (awemeRawAdLIZIZ2 != null) {
                                awemeRawAdLIZIZ2.setMobShowCount(mobShowCount + 1);
                            }
                        }
                        C215293197g.LIZIZ.LJIJI().LIZIZ(aweme);
                    }
                    if (!this.LIZ.containsKey(innerAdLog.LIZLLL)) {
                        this.LIZ.put(innerAdLog.LIZLLL, innerAdLog.LIZJ);
                    } else {
                        innerAdLog.LIZJ(Boolean.TRUE, "ad_aweme_has_shown");
                        AwemeRawAd awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(AwemeService.LJIJI().getAwemeById(innerAdLog.LIZLLL));
                        if (awemeRawAdLIZIZ3 != null) {
                            boolValueOf = Boolean.valueOf(awemeRawAdLIZIZ3.isEnableFilterSameVideo());
                        } else {
                            boolValueOf = null;
                        }
                        innerAdLog.LIZJ(boolValueOf, "enable_filter_same_video");
                    }
                    if (aweme != null && AwemeRawAdExtensions.LIZIZ(aweme) != null) {
                        String desc = aweme.getDesc();
                        if (desc != null) {
                            iCount = SequencesKt___SequencesKt.count(Regex.findAll$default(new Regex("(\n)"), desc, 0, 2, null));
                        }
                        innerAdLog.LIZJ(Integer.valueOf(iCount), "next_line_num");
                    }
                }
            }
        });
        LIZIZ(new InterfaceC970480bFj() { // from class: X.0tXw
            @Override // X.InterfaceC970480bFj
            public final void LIZ(Aweme aweme, C19818112Zc innerAdLog) {
                Intrinsics.checkNotNullParameter(innerAdLog, "innerAdLog");
                if (Intrinsics.areEqual("othershow", innerAdLog.LIZIZ) && CommonAdDataBaseUtils.LJLJL(aweme)) {
                    innerAdLog.LIZJ(1, "useVisibleTime");
                }
            }
        });
        LIZIZ(new InterfaceC970480bFj() { // from class: X.0qkk
            @Override // X.InterfaceC970480bFj
            public final void LIZ(Aweme aweme, C19818112Zc innerAdLog) {
                AwemeRawAd awemeRawAdLIZIZ;
                String webUrl;
                Intrinsics.checkNotNullParameter(innerAdLog, "innerAdLog");
                if (Intrinsics.areEqual("open_url_h5", innerAdLog.LIZIZ) && aweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && (webUrl = awemeRawAdLIZIZ.getWebUrl()) != null) {
                    innerAdLog.LIZJ(webUrl, "web_url");
                }
            }
        });
        LIZIZ(new InterfaceC970480bFj() { // from class: X.12Zd
            @Override // X.InterfaceC970480bFj
            public final void LIZ(Aweme aweme, C19818112Zc innerAdLog) throws JSONException {
                Object obj;
                Intrinsics.checkNotNullParameter(innerAdLog, "innerAdLog");
                if (Intrinsics.areEqual("show", innerAdLog.LIZIZ)) {
                    String str = innerAdLog.LIZJ;
                    JSONObject jSONObject = new JSONObject();
                    if (CommonAdDataBaseUtils.LIZIZ(aweme)) {
                        jSONObject.put("is_topview_twist_splash", 1);
                    }
                    AdLandPageServiceImpl.LIZ().saveCurFeedBackAdInfo(str, jSONObject);
                }
                if (Intrinsics.areEqual("othershow", innerAdLog.LIZIZ) && Intrinsics.areEqual("splash_ad", innerAdLog.LIZ)) {
                    String str2 = innerAdLog.LIZJ;
                    JSONObject jSONObject2 = new JSONObject();
                    if (!Intrinsics.areEqual(((LinkedHashMap) innerAdLog.LJI).get("refer"), "twist_guide")) {
                        JSONObject jSONObject3 = innerAdLog.LJIIIIZZ;
                        if (jSONObject3 != null) {
                            obj = jSONObject3.get("refer");
                        } else {
                            obj = null;
                        }
                        if (!Intrinsics.areEqual(obj, "twist_guide")) {
                            return;
                        }
                    }
                    jSONObject2.put("is_normal_twist_splash", 1);
                    AdLandPageServiceImpl.LIZ().saveCurFeedBackAdInfo(str2, jSONObject2);
                }
            }
        });
        LIZIZ(new InterfaceC970480bFj() { // from class: X.12YN
            @Override // X.InterfaceC970480bFj
            public final void LIZ(Aweme aweme, C19818112Zc innerAdLog) {
                Intrinsics.checkNotNullParameter(innerAdLog, "innerAdLog");
                try {
                    String string = innerAdLog.LJ;
                    if (string == null) {
                        Object objLJFF = innerAdLog.LJFF("log_extra");
                        if (objLJFF != null) {
                            string = objLJFF.toString();
                        } else {
                            string = null;
                        }
                    }
                    ISendTrackService.LIZ.getClass();
                    C930390aD4.LIZ().LIZIZ(innerAdLog.LIZIZ, Long.valueOf(Long.parseLong(innerAdLog.LIZJ)), string, innerAdLog.LJI());
                    Result.m1866constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com1.log.int2.ads27", "h", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
            }
        });
        LIZIZ(new InterfaceC970480bFj() { // from class: X.0qqP
            @Override // X.InterfaceC970480bFj
            public final void LIZ(Aweme aweme, C19818112Zc innerAdLog) {
                AwemeRawAd awemeRawAdLIZIZ;
                AwemeRawAd awemeRawAdLIZIZ2;
                String enterFromType;
                SearchData searchAdData;
                Intrinsics.checkNotNullParameter(innerAdLog, "innerAdLog");
                if (!Intrinsics.areEqual(innerAdLog.LIZIZ, "click") && !Intrinsics.areEqual(innerAdLog.LIZIZ, "realtime_click") && !Intrinsics.areEqual(innerAdLog.LIZIZ, "show")) {
                    return;
                }
                String str = innerAdLog.LIZ;
                if (aweme == null) {
                    return;
                }
                AwemeRawAd awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(aweme);
                if ((awemeRawAdLIZIZ3 == null || awemeRawAdLIZIZ3.getRit() != 40016) && (((awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) == null || awemeRawAdLIZIZ.getRit() != 40110) && ((awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme)) == null || awemeRawAdLIZIZ2.getRit() != 28016))) {
                    return;
                }
                if (!TextUtils.equals(str, "draw_ad") && !TextUtils.equals(str, "live_ad")) {
                    return;
                }
                try {
                    AwemeRawAd awemeRawAdLIZIZ4 = AwemeRawAdExtensions.LIZIZ(aweme);
                    if (awemeRawAdLIZIZ4 != null && (searchAdData = awemeRawAdLIZIZ4.getSearchAdData()) != null) {
                        enterFromType = searchAdData.getEnterFromType();
                    } else {
                        enterFromType = null;
                    }
                    innerAdLog.LIZJ(enterFromType, "enter_from_type");
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.log.int2.ads24", "aenftyfosea", "org/json/JSONException", ProfileManager.VERSION);
                }
            }
        });
        LIZIZ(new InterfaceC970480bFj() { // from class: X.0tUr
            @Override // X.InterfaceC970480bFj
            public final void LIZ(Aweme aweme, C19818112Zc innerAdLog) {
                AwemeSplashInfo awemeSplashInfoLJIILLIIL;
                Intrinsics.checkNotNullParameter(innerAdLog, "innerAdLog");
                if (!CommonAdDataBaseUtils.LJJJ(aweme)) {
                    return;
                }
                if ((Intrinsics.areEqual(innerAdLog.LIZIZ, "show") || Intrinsics.areEqual(innerAdLog.LIZIZ, "click") || Intrinsics.areEqual(innerAdLog.LIZIZ, "play")) && (awemeSplashInfoLJIILLIIL = CommonAdDataBaseUtils.LJIILLIIL(aweme)) != null) {
                    innerAdLog.LIZJ(Integer.valueOf(awemeSplashInfoLJIILLIIL.isFromRealtimeV1), "is_from_realtime_v1");
                }
            }
        });
        LIZIZ(new InterfaceC970480bFj() { // from class: X.18FV
            /* JADX WARN: Removed duplicated region for block: B:95:0x01e1  */
            @Override // X.InterfaceC970480bFj
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZ(com.ss.android.ugc.aweme.feed.model.Aweme r27, X.C19818112Zc r28) throws org.json.JSONException {
                /*
                    Method dump skipped, instructions count: 698
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C18FV.LIZ(com.ss.android.ugc.aweme.feed.model.Aweme, X.12Zc):void");
            }
        });
        LIZIZ(new InterfaceC970480bFj() { // from class: X.0bFi
            @Override // X.InterfaceC970480bFj
            public final void LIZ(Aweme aweme, C19818112Zc innerAdLog) {
                Intrinsics.checkNotNullParameter(innerAdLog, "innerAdLog");
                C966390b98 c966390b98 = (C966390b98) ZAIDABConfig.LIZIZ.getValue();
                if (c966390b98.LIZ()) {
                    if (c966390b98.LIZIZ() || c966390b98.LIZJ().contains(innerAdLog.LIZIZ)) {
                        ZAIDUtils.LIZIZ.getClass();
                        for (Map.Entry entry : ((HashMap) ZAIDUtils.LIZ.LJIIIIZZ.getValue()).entrySet()) {
                            innerAdLog.LIZJ(entry.getValue(), (String) entry.getKey());
                        }
                    }
                }
            }
        });
        LIZIZ(new InterfaceC970480bFj() { // from class: X.12YQ
            @Override // X.InterfaceC970480bFj
            public final void LIZ(Aweme aweme, C19818112Zc innerAdLog) {
                AwemeRawAd awemeRawAdLIZIZ;
                String buttonText;
                Intrinsics.checkNotNullParameter(innerAdLog, "innerAdLog");
                if (aweme == null) {
                    return;
                }
                AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme);
                if (awemeRawAdLIZIZ2 != null) {
                    innerAdLog.LIZJ(Boolean.valueOf(awemeRawAdLIZIZ2.isRealAuthor()), "is_real_author");
                }
                if ((Intrinsics.areEqual("click", innerAdLog.LIZIZ) || Intrinsics.areEqual("realtime_click", innerAdLog.LIZIZ) || Intrinsics.areEqual("show", innerAdLog.LIZIZ)) && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && (buttonText = awemeRawAdLIZIZ.getButtonText()) != null) {
                    innerAdLog.LIZJ(buttonText, "button_text_na");
                }
            }
        });
        LIZIZ(new InterfaceC970480bFj() { // from class: X.12YS
            @Override // X.InterfaceC970480bFj
            public final void LIZ(Aweme aweme, C19818112Zc innerAdLog) {
                IMLDataCenterService iMLDataCenterServiceLIZ;
                String str;
                String aid;
                Intrinsics.checkNotNullParameter(innerAdLog, "innerAdLog");
                Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IMLDataCenterService.class, false);
                if (serviceFromMap != null) {
                    iMLDataCenterServiceLIZ = (IMLDataCenterService) serviceFromMap;
                } else {
                    iMLDataCenterServiceLIZ = MLDataCenterServiceImpl.LIZ();
                }
                if (Intrinsics.areEqual("click", innerAdLog.LIZIZ)) {
                    str = "realtime_click";
                } else {
                    str = innerAdLog.LIZIZ;
                }
                if (aweme != null) {
                    aid = aweme.getAid();
                } else {
                    aid = null;
                }
                String adExtPortraits = iMLDataCenterServiceLIZ.getAdExtPortraits(str, aid);
                if (AwemeRawAdExtensions.LJIIZILJ(adExtPortraits)) {
                    innerAdLog.LIZJ(adExtPortraits, "ext_portraits");
                }
            }
        });
        LIZIZ(new InterfaceC970480bFj() { // from class: X.0teC
            @Override // X.InterfaceC970480bFj
            public final void LIZ(Aweme aweme, C19818112Zc innerAdLog) {
                boolean z;
                UrlModel clickTrackUrlList;
                List<String> urlList;
                UrlModel playTrackUrlList;
                List<String> urlList2;
                boolean z2;
                UrlModel trackUrlList;
                List<String> urlList3;
                Intrinsics.checkNotNullParameter(innerAdLog, "innerAdLog");
                AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
                boolean z3 = false;
                if (Intrinsics.areEqual(innerAdLog.LIZIZ, "click") || Intrinsics.areEqual(innerAdLog.LIZIZ, "realtime_click")) {
                    if (awemeRawAdLIZIZ != null && (clickTrackUrlList = awemeRawAdLIZIZ.getClickTrackUrlList()) != null && (urlList = clickTrackUrlList.getUrlList()) != null && (!urlList.isEmpty())) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        innerAdLog.LIZJ(Boolean.TRUE, "have_click_track_url");
                    } else {
                        innerAdLog.LIZJ(Boolean.FALSE, "have_click_track_url");
                    }
                }
                if (Intrinsics.areEqual(innerAdLog.LIZIZ, "show")) {
                    if (awemeRawAdLIZIZ != null && (trackUrlList = awemeRawAdLIZIZ.getTrackUrlList()) != null && (urlList3 = trackUrlList.getUrlList()) != null && (!urlList3.isEmpty())) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (z2) {
                        innerAdLog.LIZJ(Boolean.TRUE, "have_show_track_url");
                    } else {
                        innerAdLog.LIZJ(Boolean.FALSE, "have_show_track_url");
                    }
                }
                if (Intrinsics.areEqual(innerAdLog.LIZIZ, "play")) {
                    if (awemeRawAdLIZIZ != null && (playTrackUrlList = awemeRawAdLIZIZ.getPlayTrackUrlList()) != null && (urlList2 = playTrackUrlList.getUrlList()) != null && (!urlList2.isEmpty())) {
                        z3 = true;
                    }
                    if (z3) {
                        innerAdLog.LIZJ(Boolean.TRUE, "have_play_track_url");
                    } else {
                        innerAdLog.LIZJ(Boolean.FALSE, "have_play_track_url");
                    }
                }
            }
        });
        LIZIZ(new InterfaceC970480bFj() { // from class: X.0cNS
            @Override // X.InterfaceC970480bFj
            public final void LIZ(Aweme aweme, C19818112Zc innerAdLog) {
                Integer numValueOf;
                Intrinsics.checkNotNullParameter(innerAdLog, "innerAdLog");
                Lazy lazy = AdPowerLogSettings.LIZIZ;
                if (((C1009940cHN) lazy.getValue()).LIZ()) {
                    if (((C1009940cHN) lazy.getValue()).LIZIZ() || ArraysKt___ArraysKt.contains(((C1009940cHN) lazy.getValue()).LIZJ(), innerAdLog.LIZIZ)) {
                        C19779812Kj c19779812Kj = C19779812Kj.LIZ;
                        InterfaceC1572150quA interfaceC1572150quALIZ = c19779812Kj.LIZ();
                        Integer numValueOf2 = null;
                        if (interfaceC1572150quALIZ != null) {
                            numValueOf = Integer.valueOf(interfaceC1572150quALIZ.LJ());
                        } else {
                            numValueOf = null;
                        }
                        innerAdLog.LIZJ(numValueOf, "power_saving_mode");
                        InterfaceC1572150quA interfaceC1572150quALIZ2 = c19779812Kj.LIZ();
                        if (interfaceC1572150quALIZ2 != null) {
                            numValueOf2 = Integer.valueOf(interfaceC1572150quALIZ2.LIZLLL());
                        }
                        innerAdLog.LIZJ(numValueOf2, "thermal_mitigation_status");
                    }
                }
            }
        });
        LIZIZ(new InterfaceC970480bFj() { // from class: X.0qid
            @Override // X.InterfaceC970480bFj
            public final void LIZ(Aweme aweme, C19818112Zc innerAdLog) {
                Intrinsics.checkNotNullParameter(innerAdLog, "innerAdLog");
                if (Intrinsics.areEqual("click", innerAdLog.LIZIZ) || Intrinsics.areEqual("realtime_click", innerAdLog.LIZIZ)) {
                    synchronized (C1565020qif.LIZ) {
                        if (C1565020qif.LIZJ == null) {
                            C1565020qif.LIZJ = new C1565010qie();
                        }
                    }
                    C1565010qie c1565010qie = C1565020qif.LIZJ;
                    if (c1565010qie != null) {
                        c1565010qie.LIZLLL = System.currentTimeMillis();
                        ThreadUtils.LIZ(c1565010qie.LIZIZ);
                    }
                }
            }
        });
        LIZIZ(new InterfaceC970480bFj() { // from class: X.0qiD
            @Override // X.InterfaceC970480bFj
            public final void LIZ(Aweme aweme, C19818112Zc innerAdLog) {
                IAdShortConvertService iAdShortConvertServiceLJ;
                Intrinsics.checkNotNullParameter(innerAdLog, "innerAdLog");
                if (aweme == null) {
                    return;
                }
                if ((Intrinsics.areEqual("realtime_click", innerAdLog.LIZIZ) || Intrinsics.areEqual("click", innerAdLog.LIZIZ)) && (iAdShortConvertServiceLJ = ShortConvertServiceImpl.LJ()) != null && iAdShortConvertServiceLJ.LIZJ()) {
                    innerAdLog.LIZJ(1, "qc_cep_short");
                }
            }
        });
        LIZIZ(new InterfaceC970480bFj() { // from class: X.12WC
            @Override // X.InterfaceC970480bFj
            public final void LIZ(Aweme aweme, C19818112Zc innerAdLog) {
                Intrinsics.checkNotNullParameter(innerAdLog, "innerAdLog");
                if (Intrinsics.areEqual(innerAdLog.LIZIZ, "open_url_app") || Intrinsics.areEqual(innerAdLog.LIZIZ, "landing_open_url_app") || Intrinsics.areEqual(innerAdLog.LIZIZ, "open_wechat_click")) {
                    EventBusWrapper.post(new C19577411bt());
                }
            }
        });
    }

    public static void LIZIZ(InterfaceC970480bFj interfaceC970480bFj) {
        if (interfaceC970480bFj != null) {
            ConcurrentHashMap<InterfaceC970480bFj, Object> concurrentHashMap = LIZIZ;
            if (!concurrentHashMap.containsKey(interfaceC970480bFj)) {
                concurrentHashMap.put(interfaceC970480bFj, LIZ);
            }
        }
    }

    @JvmStatic
    public static final synchronized void LIZ(Aweme aweme, C19818112Zc innerAdLog) {
        Intrinsics.checkNotNullParameter(innerAdLog, "innerAdLog");
        ConcurrentHashMap<InterfaceC970480bFj, Object> concurrentHashMap = LIZIZ;
        if (concurrentHashMap.isEmpty()) {
            return;
        }
        Iterator<Map.Entry<InterfaceC970480bFj, Object>> it = concurrentHashMap.entrySet().iterator();
        while (it.hasNext()) {
            try {
                it.next().getKey().LIZ(aweme, innerAdLog);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.log.adl10", "hint16", "java/lang/Exception", ProfileManager.VERSION);
                EnsureManager.ensureNotReachHere(new AdLogException(e.getMessage()));
            }
        }
    }
}
