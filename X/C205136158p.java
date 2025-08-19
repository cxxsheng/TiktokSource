package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.socialnotice.bean.MessageExtraStruct;

/* renamed from: X.158p, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C205136158p {
    public static MessageExtraStruct LIZ(BaseNotice baseNotice) {
        C205137158q generalNoticeStruct;
        String strLJIIIZ;
        if (baseNotice != null && (generalNoticeStruct = baseNotice.getGeneralNoticeStruct()) != null && (strLJIIIZ = generalNoticeStruct.LJIIIZ()) != null) {
            try {
                return (MessageExtraStruct) new Gson().fromJson(strLJIIIZ, MessageExtraStruct.class);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.soc.ut.not68", "gmeexori1", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:27:? A[RETURN, SYNTHETIC] */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Long LIZIZ(com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice r3) {
        /*
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.socialnotice.expriment.NoticeProcessDataUtilOptExp.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            r2 = 0
            if (r0 != 0) goto L1a
            com.ss.android.ugc.aweme.socialnotice.bean.MessageExtraStruct r0 = LIZ(r3)
        L13:
            if (r0 == 0) goto L19
            java.lang.Long r2 = r0.LIZLLL()
        L19:
            return r2
        L1a:
            if (r3 == 0) goto L19
            X.158q r0 = r3.getGeneralNoticeStruct()
            if (r0 == 0) goto L28
            com.ss.android.ugc.aweme.socialnotice.bean.MessageExtraStruct r0 = r0.LJIIIIZZ
            if (r0 != 0) goto L3d
            if (r3 == 0) goto L19
        L28:
            X.158q r1 = r3.getGeneralNoticeStruct()
            if (r1 == 0) goto L34
            com.ss.android.ugc.aweme.socialnotice.bean.MessageExtraStruct r0 = LIZ(r3)
            r1.LJIIIIZZ = r0
        L34:
            X.158q r0 = r3.getGeneralNoticeStruct()
            if (r0 == 0) goto L19
            com.ss.android.ugc.aweme.socialnotice.bean.MessageExtraStruct r0 = r0.LJIIIIZZ
            goto L13
        L3d:
            if (r3 == 0) goto L19
            X.158q r0 = r3.getGeneralNoticeStruct()
            if (r0 == 0) goto L19
            com.ss.android.ugc.aweme.socialnotice.bean.MessageExtraStruct r0 = r0.LJIIIIZZ
            goto L13
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C205136158p.LIZIZ(com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice):java.lang.Long");
    }
}
