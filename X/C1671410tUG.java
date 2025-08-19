package X;

import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.AnchorInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0tUG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1671410tUG {
    public static final String LIZIZ(VideoItemParams videoItemParams) {
        FeedParam feedParamLJJ;
        if (videoItemParams != null && (feedParamLJJ = videoItemParams.LJJ()) != null) {
            return feedParamLJJ.getTabName();
        }
        return null;
    }

    public static final boolean LIZLLL(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "<this>");
        if (aweme.getAwemeType() == 68) {
            return true;
        }
        return false;
    }

    public static final String LIZ(Aweme aweme) {
        JSONObject extraInfoJson;
        Object objCreateFailure;
        if (aweme != null && (extraInfoJson = aweme.getExtraInfoJson()) != null) {
            try {
                objCreateFailure = extraInfoJson.optString("content_understand_info");
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.ut.AwemeExtKt", "contentUnderstandInfo", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = null;
            }
            String str = (String) objCreateFailure;
            if (str != null && StringExtKt.isNotNullOrEmpty(str)) {
                return str;
            }
        }
        return null;
    }

    public static final String LJ(Aweme aweme) {
        JSONObject extraInfoJson;
        Object objCreateFailure;
        if (aweme != null && (extraInfoJson = aweme.getExtraInfoJson()) != null) {
            try {
                objCreateFailure = extraInfoJson.optString("keyphrase_recall_type");
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.ut.AwemeExtKt", "keyphraseRecallType", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = null;
            }
            String str = (String) objCreateFailure;
            if (str != null && StringExtKt.isNotNullOrEmpty(str)) {
                return str;
            }
        }
        return null;
    }

    public static final String LJFF(Aweme aweme) {
        JSONObject extraInfoJson;
        Object objCreateFailure;
        if (aweme != null && (extraInfoJson = aweme.getExtraInfoJson()) != null) {
            try {
                objCreateFailure = extraInfoJson.optString("search_query_all");
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.ut.AwemeExtKt", "searchQuery", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = null;
            }
            String str = (String) objCreateFailure;
            if (str != null && StringExtKt.isNotNullOrEmpty(str)) {
                return str;
            }
        }
        return null;
    }

    public static final String LJI(Aweme aweme) {
        JSONObject extraInfoJson;
        Object objCreateFailure;
        if (aweme != null && (extraInfoJson = aweme.getExtraInfoJson()) != null) {
            try {
                objCreateFailure = extraInfoJson.optString("sim_score");
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.ut.AwemeExtKt", "simScore", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = null;
            }
            String str = (String) objCreateFailure;
            if (str != null && StringExtKt.isNotNullOrEmpty(str)) {
                return str;
            }
        }
        return null;
    }

    public static final String LIZJ(Aweme aweme) {
        AnchorInfo anchorInfo;
        String extra;
        boolean z;
        Object objCreateFailure;
        boolean z2;
        boolean z3;
        boolean z4;
        Integer type;
        boolean z5;
        Integer type2;
        if (aweme != null && (anchorInfo = aweme.getAnchorInfo()) != null && (extra = anchorInfo.getExtra()) != null) {
            boolean z6 = true;
            if (extra.length() > 0) {
                z = true;
            } else {
                z = false;
            }
            String titleTag = null;
            if (!z) {
                extra = null;
            }
            if (extra != null) {
                try {
                    AnchorInfo anchorInfo2 = aweme.getAnchorInfo();
                    if (anchorInfo2 != null && (type2 = anchorInfo2.getType()) != null && type2.intValue() == 1003) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (z2) {
                        String strOptString = new JSONObject(extra).optString("mv_id");
                        Intrinsics.checkNotNull(strOptString);
                        if (strOptString.length() > 0) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        if (z5) {
                            return strOptString;
                        }
                    }
                    AnchorInfo anchorInfo3 = aweme.getAnchorInfo();
                    if (anchorInfo3 != null && (type = anchorInfo3.getType()) != null && type.intValue() == 15) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (z3) {
                        AnchorInfo anchorInfo4 = aweme.getAnchorInfo();
                        if (anchorInfo4 != null) {
                            titleTag = anchorInfo4.getTitleTag();
                        }
                        if (Intrinsics.areEqual(titleTag, "剪映")) {
                            String strOptString2 = new JSONObject(new JSONObject(extra).optString("anchor")).optString("new_url");
                            Intrinsics.checkNotNull(strOptString2);
                            if (strOptString2.length() > 0) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                            if (z4) {
                                String queryParameter = Uri.parse(strOptString2).getQueryParameter("template_id");
                                if (queryParameter != null && queryParameter.length() != 0) {
                                    z6 = false;
                                }
                                if (!z6) {
                                    return queryParameter;
                                }
                            }
                        }
                    }
                    objCreateFailure = Unit.INSTANCE;
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.ut.AwemeExtKt", "gtemid", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                Result.m1865boximpl(objCreateFailure);
                return "";
            }
            return "";
        }
        return "";
    }
}
