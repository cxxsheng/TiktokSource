package Y;

import X.C1062680deR;
import X.C13EC;
import X.C13EJ;
import X.C14C3;
import X.C191S;
import X.InterfaceC1067880dmp;
import X.InterfaceC19932112s0;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdUtilsKt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.AwemeStatistics;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.quick.component.digg.GlobalDiggStateManager;
import com.ss.android.ugc.aweme.rank.impl.feature.AdFeatureDelegate;
import com.ss.android.ugc.aweme.simkit.api.ISimReporterListener;
import com.ss.android.ugc.aweme.simkit.impl.player.OnUIPlayListenerImpl;
import com.ss.ugc.aweme.AnchorAnimation;
import com.ss.ugc.aweme.CommonAnchorBasicInfoStruct;
import com.ss.ugc.aweme.CommonAnchorStruct;
import java.util.Iterator;
import java.util.List;
import java.util.WeakHashMap;
import java.util.concurrent.Callable;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public class ACallableS24S1100000_40 implements Callable {
    public final int $t;
    public Object l1;
    public String s0;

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
            default:
                return null;
        }
    }

    public static final Object call$0(ACallableS24S1100000_40 aCallableS24S1100000_40) {
        WeakHashMap<InterfaceC1067880dmp, C14C3> weakHashMap = GlobalDiggStateManager.LIZ;
        GlobalDiggStateManager.LIZ(aCallableS24S1100000_40.s0, ((C1062680deR) aCallableS24S1100000_40.l1).LIZIZ);
        return Unit.INSTANCE;
    }

    public static final Object call$2(ACallableS24S1100000_40 aCallableS24S1100000_40) {
        ISimReporterListener iSimReporterListener = ((OnUIPlayListenerImpl) aCallableS24S1100000_40.l1).e;
        if (iSimReporterListener != null) {
            return iSimReporterListener.onReportPlayResponse(aCallableS24S1100000_40.s0);
        }
        return null;
    }

    public static final Object call$3(ACallableS24S1100000_40 aCallableS24S1100000_40) {
        ISimReporterListener iSimReporterListener = ((OnUIPlayListenerImpl) aCallableS24S1100000_40.l1).e;
        if (iSimReporterListener != null) {
            return iSimReporterListener.onReportPlayResponse(aCallableS24S1100000_40.s0);
        }
        return null;
    }

    public static final Object call$4(ACallableS24S1100000_40 aCallableS24S1100000_40) {
        ISimReporterListener iSimReporterListener = ((OnUIPlayListenerImpl) aCallableS24S1100000_40.l1).e;
        if (iSimReporterListener != null) {
            return iSimReporterListener.onReportPlayResponse(aCallableS24S1100000_40.s0);
        }
        return null;
    }

    public static final Object call$1(ACallableS24S1100000_40 aCallableS24S1100000_40) throws JSONException {
        String aid;
        boolean z;
        Object objCreateFailure;
        Object objCreateFailure2;
        InterfaceC19932112s0 interfaceC19932112s0;
        float f;
        InterfaceC19932112s0 interfaceC19932112s02;
        Long lValueOf;
        Long lValueOf2;
        Long lValueOf3;
        int adSourceType;
        Integer numValueOf;
        InterfaceC19932112s0 interfaceC19932112s03;
        float f2;
        InterfaceC19932112s0 interfaceC19932112s04;
        Integer numValueOf2;
        Integer numValueOf3;
        Long lValueOf4;
        CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct;
        AnchorAnimation anchorAnimation;
        CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct2;
        AnchorAnimation anchorAnimation2;
        CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct3;
        int length;
        float f3;
        String logExtra;
        float groupType;
        float f4;
        float duration;
        float adSourceType2;
        float shareCount;
        float diggCount;
        float commentCount;
        Object objCreateFailure3;
        InterfaceC19932112s0 interfaceC19932112s05;
        float f5;
        InterfaceC19932112s0 interfaceC19932112s06;
        if (AdFeatureDelegate.LIZLLL == null) {
            AdFeatureDelegate.LIZLLL = C13EC.LIZIZ.registerFeatureService((C13EJ) AdFeatureDelegate.LIZJ.getValue());
        }
        String str = aCallableS24S1100000_40.s0;
        boolean z2 = true;
        if (str != null && str.length() != 0) {
            try {
                objCreateFailure3 = new JSONObject(str);
                Result.m1866constructorimpl(objCreateFailure3);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ra.im.fea.adf3", "storeUserParamFeature", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure3 = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure3);
            }
            if (Result.m1872isFailureimpl(objCreateFailure3)) {
                objCreateFailure3 = null;
            }
            JSONObject jSONObject = (JSONObject) objCreateFailure3;
            if (jSONObject != null) {
                Iterator<String> itKeys = jSONObject.keys();
                Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    Object objOpt = jSONObject.opt(next);
                    if (AdFeatureDelegate.LIZIZ.contains(next)) {
                        if (objOpt != null && (interfaceC19932112s05 = AdFeatureDelegate.LIZLLL) != null) {
                            Intrinsics.checkNotNull(next);
                            interfaceC19932112s05.LJIIIZ(next, objOpt.toString());
                        }
                    } else if (objOpt != null) {
                        if (objOpt instanceof Boolean) {
                            InterfaceC19932112s0 interfaceC19932112s07 = AdFeatureDelegate.LIZLLL;
                            if (interfaceC19932112s07 != null) {
                                Intrinsics.checkNotNull(next);
                                if (((Boolean) objOpt).booleanValue()) {
                                    f5 = 1.0f;
                                } else {
                                    f5 = 0.0f;
                                }
                                interfaceC19932112s07.LJII(f5, next);
                            }
                        } else if (objOpt instanceof Integer) {
                            InterfaceC19932112s0 interfaceC19932112s08 = AdFeatureDelegate.LIZLLL;
                            if (interfaceC19932112s08 != null) {
                                Intrinsics.checkNotNull(next);
                                interfaceC19932112s08.LJII(((Number) objOpt).intValue(), next);
                            }
                        } else if (objOpt instanceof Long) {
                            InterfaceC19932112s0 interfaceC19932112s09 = AdFeatureDelegate.LIZLLL;
                            if (interfaceC19932112s09 != null) {
                                Intrinsics.checkNotNull(next);
                                interfaceC19932112s09.LJIIIZ(next, String.valueOf(((Number) objOpt).longValue()));
                            }
                        } else if (objOpt instanceof Double) {
                            InterfaceC19932112s0 interfaceC19932112s010 = AdFeatureDelegate.LIZLLL;
                            if (interfaceC19932112s010 != null) {
                                Intrinsics.checkNotNull(next);
                                interfaceC19932112s010.LJII((float) ((Number) objOpt).doubleValue(), next);
                            }
                        } else if (objOpt instanceof Float) {
                            InterfaceC19932112s0 interfaceC19932112s011 = AdFeatureDelegate.LIZLLL;
                            if (interfaceC19932112s011 != null) {
                                Intrinsics.checkNotNull(next);
                                interfaceC19932112s011.LJII(((Number) objOpt).floatValue(), next);
                            }
                        } else if (objOpt instanceof String) {
                            InterfaceC19932112s0 interfaceC19932112s012 = AdFeatureDelegate.LIZLLL;
                            if (interfaceC19932112s012 != null) {
                                Intrinsics.checkNotNull(next);
                                interfaceC19932112s012.LJIIIZ(next, (String) objOpt);
                            }
                        } else if (objOpt instanceof JSONObject) {
                            InterfaceC19932112s0 interfaceC19932112s013 = AdFeatureDelegate.LIZLLL;
                            if (interfaceC19932112s013 != null) {
                                Intrinsics.checkNotNull(next);
                                interfaceC19932112s013.LJI(next, (JSONObject) objOpt);
                            }
                        } else if ((objOpt instanceof JSONArray) && (interfaceC19932112s06 = AdFeatureDelegate.LIZLLL) != null) {
                            Intrinsics.checkNotNull(next);
                            interfaceC19932112s06.LIZJ(next, (JSONArray) objOpt);
                        }
                    }
                }
            }
        }
        List<Aweme> list = (List) aCallableS24S1100000_40.l1;
        if (list == null) {
            return null;
        }
        for (Aweme aweme : list) {
            if (aweme.isAd() && (aid = aweme.getAid()) != null) {
                AdFeatureDelegate adFeatureDelegate = AdFeatureDelegate.LIZ;
                if (aid.length() == 0) {
                    z = true;
                } else {
                    z = false;
                }
                String str2 = "";
                if (!z) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("item id ");
                    sb.append(aid);
                    sb.append(": comment: ");
                    AwemeStatistics statistics = aweme.getStatistics();
                    if (statistics != null) {
                        lValueOf = Long.valueOf(statistics.getCommentCount());
                    } else {
                        lValueOf = null;
                    }
                    sb.append(lValueOf);
                    sb.append(", digg ");
                    AwemeStatistics statistics2 = aweme.getStatistics();
                    if (statistics2 != null) {
                        lValueOf2 = Long.valueOf(statistics2.getDiggCount());
                    } else {
                        lValueOf2 = null;
                    }
                    sb.append(lValueOf2);
                    sb.append(", share: ");
                    AwemeStatistics statistics3 = aweme.getStatistics();
                    if (statistics3 != null) {
                        lValueOf3 = Long.valueOf(statistics3.getShareCount());
                    } else {
                        lValueOf3 = null;
                    }
                    sb.append(lValueOf3);
                    sb.append("source type: ");
                    AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
                    if (awemeRawAdLIZIZ != null) {
                        adSourceType = awemeRawAdLIZIZ.getAdSourceType();
                    } else {
                        adSourceType = -1;
                    }
                    sb.append(adSourceType);
                    sb.append(", duration: ");
                    Video video = aweme.getVideo();
                    if (video != null) {
                        numValueOf = Integer.valueOf(video.getDuration());
                    } else {
                        numValueOf = null;
                    }
                    sb.append(numValueOf);
                    StringBuilderCache.release(sb);
                    InterfaceC19932112s0 interfaceC19932112s014 = AdFeatureDelegate.LIZLLL;
                    if (interfaceC19932112s014 != null) {
                        AwemeStatistics statistics4 = aweme.getStatistics();
                        if (statistics4 != null) {
                            commentCount = statistics4.getCommentCount();
                        } else {
                            commentCount = 0.0f;
                        }
                        interfaceC19932112s014.LJIIJ("comment_statistics", commentCount, aid);
                    }
                    InterfaceC19932112s0 interfaceC19932112s015 = AdFeatureDelegate.LIZLLL;
                    if (interfaceC19932112s015 != null) {
                        AwemeStatistics statistics5 = aweme.getStatistics();
                        if (statistics5 != null) {
                            diggCount = statistics5.getDiggCount();
                        } else {
                            diggCount = 0.0f;
                        }
                        interfaceC19932112s015.LJIIJ("like_statistics", diggCount, aid);
                    }
                    InterfaceC19932112s0 interfaceC19932112s016 = AdFeatureDelegate.LIZLLL;
                    if (interfaceC19932112s016 != null) {
                        AwemeStatistics statistics6 = aweme.getStatistics();
                        if (statistics6 != null) {
                            shareCount = statistics6.getShareCount();
                        } else {
                            shareCount = 0.0f;
                        }
                        interfaceC19932112s016.LJIIJ("share_statistics", shareCount, aid);
                    }
                    InterfaceC19932112s0 interfaceC19932112s017 = AdFeatureDelegate.LIZLLL;
                    if (interfaceC19932112s017 != null) {
                        AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme);
                        if (awemeRawAdLIZIZ2 != null) {
                            adSourceType2 = awemeRawAdLIZIZ2.getAdSourceType();
                        } else {
                            adSourceType2 = -1.0f;
                        }
                        interfaceC19932112s017.LJIIJ("ad_source_type", adSourceType2, aid);
                    }
                    InterfaceC19932112s0 interfaceC19932112s018 = AdFeatureDelegate.LIZLLL;
                    if (interfaceC19932112s018 != null) {
                        Video video2 = aweme.getVideo();
                        if (video2 != null) {
                            duration = video2.getDuration();
                        } else {
                            duration = 0.0f;
                        }
                        interfaceC19932112s018.LJIIJ("ad_duration", duration, aid);
                    }
                    InterfaceC19932112s0 interfaceC19932112s019 = AdFeatureDelegate.LIZLLL;
                    if (interfaceC19932112s019 != null) {
                        if (CommonAdUtilsKt.LJIIJ(aweme)) {
                            f4 = 1.0f;
                        } else {
                            f4 = 0.0f;
                        }
                        interfaceC19932112s019.LJIIJ("is_brand_ad", f4, aid);
                    }
                    InterfaceC19932112s0 interfaceC19932112s020 = AdFeatureDelegate.LIZLLL;
                    if (interfaceC19932112s020 != null) {
                        AwemeRawAd awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(aweme);
                        if (awemeRawAdLIZIZ3 != null) {
                            groupType = awemeRawAdLIZIZ3.getGroupType();
                        } else {
                            groupType = 0.0f;
                        }
                        interfaceC19932112s020.LJIIJ("group_type", groupType, aid);
                    }
                    InterfaceC19932112s0 interfaceC19932112s021 = AdFeatureDelegate.LIZLLL;
                    if (interfaceC19932112s021 != null) {
                        AwemeRawAd awemeRawAdLIZIZ4 = AwemeRawAdExtensions.LIZIZ(aweme);
                        if (awemeRawAdLIZIZ4 == null || (logExtra = awemeRawAdLIZIZ4.getLogExtra()) == null) {
                            logExtra = "";
                        }
                        interfaceC19932112s021.LIZ("log_extra", logExtra, aid);
                    }
                    InterfaceC19932112s0 interfaceC19932112s022 = AdFeatureDelegate.LIZLLL;
                    if (interfaceC19932112s022 != null) {
                        interfaceC19932112s022.LJIIJ("input_min_show_button_second", C191S.LIZJ(aweme).LIZ, aid);
                    }
                    InterfaceC19932112s0 interfaceC19932112s023 = AdFeatureDelegate.LIZLLL;
                    if (interfaceC19932112s023 != null) {
                        AwemeRawAd awemeRawAdLIZIZ5 = AwemeRawAdExtensions.LIZIZ(aweme);
                        if (awemeRawAdLIZIZ5 != null && awemeRawAdLIZIZ5.isRealAuthor() == z2) {
                            f3 = 1.0f;
                        } else {
                            f3 = 0.0f;
                        }
                        interfaceC19932112s023.LJIIJ("is_real_author", f3, aid);
                    }
                    InterfaceC19932112s0 interfaceC19932112s024 = AdFeatureDelegate.LIZLLL;
                    if (interfaceC19932112s024 != null) {
                        interfaceC19932112s024.LJIIJ("input_component_size", C191S.LIZJ(aweme).LJIIIIZZ, aid);
                    }
                    InterfaceC19932112s0 interfaceC19932112s025 = AdFeatureDelegate.LIZLLL;
                    if (interfaceC19932112s025 != null) {
                        String desc = aweme.getDesc();
                        if (desc != null) {
                            length = desc.length();
                        } else {
                            length = 0;
                        }
                        interfaceC19932112s025.LJIIJ("desc_length", length, aid);
                    }
                    InterfaceC19932112s0 interfaceC19932112s026 = AdFeatureDelegate.LIZLLL;
                    if (interfaceC19932112s026 != null) {
                        JSONObject jSONObject2 = new JSONObject();
                        CommonAnchorStruct commonAnchorStruct = aweme.commonAnchor;
                        if (commonAnchorStruct != null && (commonAnchorBasicInfoStruct3 = commonAnchorStruct.basicInfo) != null) {
                            numValueOf2 = Integer.valueOf(commonAnchorBasicInfoStruct3.type);
                        } else {
                            numValueOf2 = null;
                        }
                        jSONObject2.put("anchor_type", numValueOf2);
                        CommonAnchorStruct commonAnchorStruct2 = aweme.commonAnchor;
                        if (commonAnchorStruct2 != null && (commonAnchorBasicInfoStruct2 = commonAnchorStruct2.basicInfo) != null && (anchorAnimation2 = commonAnchorBasicInfoStruct2.animation) != null) {
                            numValueOf3 = Integer.valueOf(anchorAnimation2.type);
                        } else {
                            numValueOf3 = null;
                        }
                        jSONObject2.put("anchor_animate_type", numValueOf3);
                        CommonAnchorStruct commonAnchorStruct3 = aweme.commonAnchor;
                        if (commonAnchorStruct3 != null && (commonAnchorBasicInfoStruct = commonAnchorStruct3.basicInfo) != null && (anchorAnimation = commonAnchorBasicInfoStruct.animation) != null) {
                            lValueOf4 = Long.valueOf(anchorAnimation.delay);
                        } else {
                            lValueOf4 = null;
                        }
                        jSONObject2.put("anchor_animate_delay", lValueOf4);
                        interfaceC19932112s026.LJIIJJI("anchor_struct_info", aid, jSONObject2);
                    }
                    JSONObject metaJson = aweme.getMetaJson();
                    if (metaJson != null && aid.length() != 0 && metaJson.length() != 0) {
                        Iterator<String> itKeys2 = metaJson.keys();
                        Intrinsics.checkNotNullExpressionValue(itKeys2, "keys(...)");
                        while (itKeys2.hasNext()) {
                            String next2 = itKeys2.next();
                            Object objOpt2 = metaJson.opt(next2);
                            if (AdFeatureDelegate.LIZIZ.contains(next2)) {
                                if (objOpt2 != null && (interfaceC19932112s03 = AdFeatureDelegate.LIZLLL) != null) {
                                    Intrinsics.checkNotNull(next2);
                                    interfaceC19932112s03.LIZ(next2, objOpt2.toString(), aid);
                                }
                            } else if (objOpt2 != null) {
                                if (objOpt2 instanceof Boolean) {
                                    InterfaceC19932112s0 interfaceC19932112s027 = AdFeatureDelegate.LIZLLL;
                                    if (interfaceC19932112s027 != null) {
                                        Intrinsics.checkNotNull(next2);
                                        if (((Boolean) objOpt2).booleanValue()) {
                                            f2 = 1.0f;
                                        } else {
                                            f2 = 0.0f;
                                        }
                                        interfaceC19932112s027.LJIIJ(next2, f2, aid);
                                    }
                                } else if (objOpt2 instanceof Integer) {
                                    InterfaceC19932112s0 interfaceC19932112s028 = AdFeatureDelegate.LIZLLL;
                                    if (interfaceC19932112s028 != null) {
                                        Intrinsics.checkNotNull(next2);
                                        interfaceC19932112s028.LJIIJ(next2, ((Number) objOpt2).intValue(), aid);
                                    }
                                } else if (objOpt2 instanceof Double) {
                                    InterfaceC19932112s0 interfaceC19932112s029 = AdFeatureDelegate.LIZLLL;
                                    if (interfaceC19932112s029 != null) {
                                        Intrinsics.checkNotNull(next2);
                                        interfaceC19932112s029.LJIIJ(next2, (float) ((Number) objOpt2).doubleValue(), aid);
                                    }
                                } else if (objOpt2 instanceof Long) {
                                    InterfaceC19932112s0 interfaceC19932112s030 = AdFeatureDelegate.LIZLLL;
                                    if (interfaceC19932112s030 != null) {
                                        Intrinsics.checkNotNull(next2);
                                        interfaceC19932112s030.LJIIJ(next2, ((Number) objOpt2).longValue(), aid);
                                    }
                                } else if (objOpt2 instanceof Float) {
                                    InterfaceC19932112s0 interfaceC19932112s031 = AdFeatureDelegate.LIZLLL;
                                    if (interfaceC19932112s031 != null) {
                                        Intrinsics.checkNotNull(next2);
                                        interfaceC19932112s031.LJIIJ(next2, ((Number) objOpt2).floatValue(), aid);
                                    }
                                } else if (objOpt2 instanceof String) {
                                    InterfaceC19932112s0 interfaceC19932112s032 = AdFeatureDelegate.LIZLLL;
                                    if (interfaceC19932112s032 != null) {
                                        Intrinsics.checkNotNull(next2);
                                        interfaceC19932112s032.LIZ(next2, (String) objOpt2, aid);
                                    }
                                } else if (objOpt2 instanceof JSONObject) {
                                    InterfaceC19932112s0 interfaceC19932112s033 = AdFeatureDelegate.LIZLLL;
                                    if (interfaceC19932112s033 != null) {
                                        Intrinsics.checkNotNull(next2);
                                        interfaceC19932112s033.LJIIJJI(next2, aid, (JSONObject) objOpt2);
                                    }
                                } else if ((objOpt2 instanceof JSONArray) && (interfaceC19932112s04 = AdFeatureDelegate.LIZLLL) != null) {
                                    Intrinsics.checkNotNull(next2);
                                    interfaceC19932112s04.LJFF(next2, (JSONArray) objOpt2, aid);
                                }
                            }
                        }
                    }
                }
                try {
                    String str3 = aweme.extraInfo;
                    if (str3 == null) {
                        str3 = "";
                    }
                    objCreateFailure = new JSONObject(str3);
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.ra.im.fea.AdFeatureDelegate$setSatiAndItemFeature$1", "cal", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th2);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                if (Result.m1872isFailureimpl(objCreateFailure)) {
                    objCreateFailure = null;
                }
                JSONObject jSONObject3 = (JSONObject) objCreateFailure;
                if (jSONObject3 != null) {
                    String strOptString = jSONObject3.optString("item_pitaya_param");
                    AdFeatureDelegate adFeatureDelegate2 = AdFeatureDelegate.LIZ;
                    if (strOptString != null) {
                        str2 = strOptString;
                    }
                    if (aid.length() != 0 && str2.length() != 0) {
                        try {
                            objCreateFailure2 = new JSONObject(str2);
                            Result.m1866constructorimpl(objCreateFailure2);
                        } catch (Throwable th3) {
                            CatcherTrace.reportThrowable(th3, "c.s.a.u.aw.ra.im.fea.adf3", "storeItemParamFeature", "java/lang/Throwable", ProfileManager.VERSION);
                            objCreateFailure2 = ResultKt.createFailure(th3);
                            Result.m1866constructorimpl(objCreateFailure2);
                        }
                        if (Result.m1872isFailureimpl(objCreateFailure2)) {
                            objCreateFailure2 = null;
                        }
                        JSONObject jSONObject4 = (JSONObject) objCreateFailure2;
                        if (jSONObject4 != null) {
                            Iterator<String> itKeys3 = jSONObject4.keys();
                            Intrinsics.checkNotNullExpressionValue(itKeys3, "keys(...)");
                            while (itKeys3.hasNext()) {
                                String next3 = itKeys3.next();
                                Object objOpt3 = jSONObject4.opt(next3);
                                if (AdFeatureDelegate.LIZIZ.contains(next3)) {
                                    if (objOpt3 != null && (interfaceC19932112s0 = AdFeatureDelegate.LIZLLL) != null) {
                                        Intrinsics.checkNotNull(next3);
                                        interfaceC19932112s0.LIZ(next3, objOpt3.toString(), aid);
                                    }
                                } else if (objOpt3 != null) {
                                    if (objOpt3 instanceof Boolean) {
                                        InterfaceC19932112s0 interfaceC19932112s034 = AdFeatureDelegate.LIZLLL;
                                        if (interfaceC19932112s034 != null) {
                                            Intrinsics.checkNotNull(next3);
                                            if (((Boolean) objOpt3).booleanValue()) {
                                                f = 1.0f;
                                            } else {
                                                f = 0.0f;
                                            }
                                            interfaceC19932112s034.LJIIJ(next3, f, aid);
                                        }
                                    } else if (objOpt3 instanceof Integer) {
                                        InterfaceC19932112s0 interfaceC19932112s035 = AdFeatureDelegate.LIZLLL;
                                        if (interfaceC19932112s035 != null) {
                                            Intrinsics.checkNotNull(next3);
                                            interfaceC19932112s035.LJIIJ(next3, ((Number) objOpt3).intValue(), aid);
                                        }
                                    } else if (objOpt3 instanceof Double) {
                                        InterfaceC19932112s0 interfaceC19932112s036 = AdFeatureDelegate.LIZLLL;
                                        if (interfaceC19932112s036 != null) {
                                            Intrinsics.checkNotNull(next3);
                                            interfaceC19932112s036.LJIIJ(next3, (float) ((Number) objOpt3).doubleValue(), aid);
                                        }
                                    } else if (objOpt3 instanceof Long) {
                                        InterfaceC19932112s0 interfaceC19932112s037 = AdFeatureDelegate.LIZLLL;
                                        if (interfaceC19932112s037 != null) {
                                            Intrinsics.checkNotNull(next3);
                                            interfaceC19932112s037.LJIIJ(next3, ((Number) objOpt3).longValue(), aid);
                                        }
                                    } else if (objOpt3 instanceof Float) {
                                        InterfaceC19932112s0 interfaceC19932112s038 = AdFeatureDelegate.LIZLLL;
                                        if (interfaceC19932112s038 != null) {
                                            Intrinsics.checkNotNull(next3);
                                            interfaceC19932112s038.LJIIJ(next3, ((Number) objOpt3).floatValue(), aid);
                                        }
                                    } else if (objOpt3 instanceof String) {
                                        InterfaceC19932112s0 interfaceC19932112s039 = AdFeatureDelegate.LIZLLL;
                                        if (interfaceC19932112s039 != null) {
                                            Intrinsics.checkNotNull(next3);
                                            interfaceC19932112s039.LIZ(next3, (String) objOpt3, aid);
                                        }
                                    } else if (objOpt3 instanceof JSONObject) {
                                        InterfaceC19932112s0 interfaceC19932112s040 = AdFeatureDelegate.LIZLLL;
                                        if (interfaceC19932112s040 != null) {
                                            Intrinsics.checkNotNull(next3);
                                            interfaceC19932112s040.LJIIJJI(next3, aid, (JSONObject) objOpt3);
                                        }
                                    } else if ((objOpt3 instanceof JSONArray) && (interfaceC19932112s02 = AdFeatureDelegate.LIZLLL) != null) {
                                        Intrinsics.checkNotNull(next3);
                                        interfaceC19932112s02.LJFF(next3, (JSONArray) objOpt3, aid);
                                    }
                                }
                            }
                        }
                    }
                }
            }
            z2 = true;
        }
        return Unit.INSTANCE;
    }

    public ACallableS24S1100000_40(Object obj, String str, int i) {
        this.$t = i;
        this.l1 = obj;
        this.s0 = str;
    }
}
