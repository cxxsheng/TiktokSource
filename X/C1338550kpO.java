package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModelKt;
import com.ss.android.ugc.aweme.sticker.model.NewFaceStickerBean;
import com.ss.ugc.aweme.AwemeAigcStruct;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0kpO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1338550kpO {
    /* JADX WARN: Removed duplicated region for block: B:12:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.String LIZ(com.ss.android.ugc.aweme.feed.model.Aweme r1) {
        /*
            if (r1 == 0) goto L1b
            com.ss.ugc.aweme.AwemeAigcStruct r0 = r1.aigcInfo
            if (r0 == 0) goto La
            java.lang.String r0 = r0.aigcStickerId
            if (r0 != 0) goto L1a
        La:
            com.ss.android.ugc.aweme.feed.model.AnchorInfo r0 = r1.getAnchorInfo()
            if (r0 == 0) goto L1b
            java.lang.String r1 = r0.getExtra()
        L14:
            java.lang.String r0 = "stickers"
            java.lang.String r0 = LJFF(r1, r0)
        L1a:
            return r0
        L1b:
            r1 = 0
            goto L14
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1338550kpO.LIZ(com.ss.android.ugc.aweme.feed.model.Aweme):java.lang.String");
    }

    public static final boolean LIZJ(Aweme aweme) {
        if (aweme != null) {
            AwemeAigcStruct awemeAigcStruct = aweme.aigcInfo;
            if (awemeAigcStruct != null && awemeAigcStruct.isStickerAigc == 1) {
                return true;
            }
            NewFaceStickerBean stickerEntranceInfo = aweme.getStickerEntranceInfo();
            if (stickerEntranceInfo != null && LIZLLL(stickerEntranceInfo.extra)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static final Integer LIZIZ(Aweme aweme) {
        String str;
        int iAigcType;
        NewFaceStickerBean stickerEntranceInfo;
        AwemeAigcStruct awemeAigcStruct;
        if (aweme != null && (awemeAigcStruct = aweme.aigcInfo) != null) {
            iAigcType = awemeAigcStruct.aigcType;
        } else {
            if (aweme != null && (stickerEntranceInfo = aweme.getStickerEntranceInfo()) != null) {
                str = stickerEntranceInfo.extra;
            } else {
                str = null;
            }
            String strLJFF = LJFF(str, "aigc_type");
            if (strLJFF == null) {
                return null;
            }
            iAigcType = EditReportModelKt.aigcType(strLJFF);
        }
        return Integer.valueOf(iAigcType);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final boolean LIZLLL(String str) {
        JSONObject jSONObject;
        JSONObject jSONObject2 = null;
        if (str != null) {
            try {
                JSONObject jSONObject3 = new JSONObject(str);
                Result.m1866constructorimpl(jSONObject3);
                jSONObject = jSONObject3;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.ext.mp.sta19.aig3", "isexhaboofie", "java/lang/Throwable", ProfileManager.VERSION);
                Object objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
                jSONObject = objCreateFailure;
            }
            if (!Result.m1872isFailureimpl(jSONObject)) {
                jSONObject2 = jSONObject;
            }
            jSONObject2 = jSONObject2;
        }
        if (jSONObject2 == null) {
            return false;
        }
        return jSONObject2.optBoolean("isAI", false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final int LJ(String str, String key) {
        JSONObject jSONObject;
        Intrinsics.checkNotNullParameter(key, "key");
        JSONObject jSONObject2 = null;
        if (str != null) {
            try {
                JSONObject jSONObject3 = new JSONObject(str);
                Result.m1866constructorimpl(jSONObject3);
                jSONObject = jSONObject3;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.ext.mp.sta19.aig3", "optexint3fie", "java/lang/Throwable", ProfileManager.VERSION);
                Object objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
                jSONObject = objCreateFailure;
            }
            if (!Result.m1872isFailureimpl(jSONObject)) {
                jSONObject2 = jSONObject;
            }
            jSONObject2 = jSONObject2;
        }
        if (jSONObject2 == null) {
            return -1;
        }
        return jSONObject2.optInt(key, -1);
    }

    public static final String LJFF(String str, String key) {
        Object objCreateFailure;
        JSONObject jSONObject;
        String strOptString;
        Intrinsics.checkNotNullParameter(key, "key");
        if (str != null) {
            try {
                objCreateFailure = new JSONObject(str);
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.ext.mp.sta19.aig3", "optexstrfie", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = null;
            }
            jSONObject = (JSONObject) objCreateFailure;
        } else {
            jSONObject = null;
        }
        if (jSONObject == null || (strOptString = jSONObject.optString(key, null)) == null) {
            return null;
        }
        return strOptString;
    }
}
