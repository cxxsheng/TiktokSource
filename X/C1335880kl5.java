package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.AnchorInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.sticker.model.NewFaceStickerBean;
import com.ss.ugc.aweme.AwemeAigcStruct;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0kl5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1335880kl5 {
    /* JADX WARN: Removed duplicated region for block: B:12:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LIZ(com.ss.android.ugc.aweme.feed.model.Aweme r1) {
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
            java.lang.String r0 = LIZJ(r1, r0)
        L1a:
            return r0
        L1b:
            r1 = 0
            goto L14
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1335880kl5.LIZ(com.ss.android.ugc.aweme.feed.model.Aweme):java.lang.String");
    }

    public static boolean LIZIZ(Aweme aweme) {
        Object objCreateFailure;
        AwemeAigcStruct awemeAigcStruct;
        if (aweme != null) {
            AwemeAigcStruct awemeAigcStruct2 = aweme.aigcInfo;
            if (awemeAigcStruct2 != null && awemeAigcStruct2.isStickerAigc == 1 && ((awemeAigcStruct = aweme.aigcInfo) == null || awemeAigcStruct.aigcType != 3)) {
                return true;
            }
            NewFaceStickerBean stickerEntranceInfo = aweme.getStickerEntranceInfo();
            if (stickerEntranceInfo != null) {
                String str = stickerEntranceInfo.extra;
                String extra = null;
                if (str != null) {
                    try {
                        objCreateFailure = new JSONObject(str);
                        Result.m1866constructorimpl(objCreateFailure);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.d.ut.ShootUtil", "isexhaboofie", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure);
                    }
                    if (Result.m1872isFailureimpl(objCreateFailure)) {
                        objCreateFailure = null;
                    }
                    JSONObject jSONObject = (JSONObject) objCreateFailure;
                    if (jSONObject != null && jSONObject.optBoolean("isAI", false)) {
                        AnchorInfo anchorInfo = aweme.getAnchorInfo();
                        if (anchorInfo != null) {
                            extra = anchorInfo.getExtra();
                        }
                        if (!Intrinsics.areEqual("aidance", LIZJ(extra, "aigc_type"))) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    public static String LIZJ(String str, String str2) {
        Object objCreateFailure;
        JSONObject jSONObject;
        String strOptString;
        if (str != null) {
            try {
                objCreateFailure = new JSONObject(str);
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.d.ut.ShootUtil", "optexstrfie", "java/lang/Throwable", ProfileManager.VERSION);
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
        if (jSONObject == null || (strOptString = jSONObject.optString(str2, null)) == null) {
            return null;
        }
        return strOptString;
    }
}
