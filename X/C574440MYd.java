package X;

import Y.ACallableS5S0000100_13;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.im.core.model.Message;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx;
import com.ss.android.ugc.aweme.im.sdk.abtest.ABContentParseOptExperiment;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImContentParseExp;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.TextContent;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.thread.ImTask;
import com.ss.android.ugc.aweme.split.mv_api.ksp.KspMsgContentResolver;
import java.util.LinkedHashMap;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MYd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C574440MYd {
    public static int LIZ;
    public static long LIZIZ;
    public static boolean LIZJ = true;

    @JvmStatic
    public static final SplitDataEx<?> LIZJ(Message msg) {
        C0MXR c0mxr;
        Intrinsics.checkNotNullParameter(msg, "msg");
        KspMsgContentResolver kspMsgContentResolver = KspMsgContentResolver.LIZ;
        Object objLIZ = KspMsgContentResolver.LIZ(msg, true);
        if (objLIZ instanceof C0MXR) {
            c0mxr = (C0MXR) objLIZ;
        } else {
            c0mxr = null;
        }
        if (!(c0mxr instanceof SplitDataEx)) {
            return null;
        }
        return (SplitDataEx) c0mxr;
    }

    @JvmStatic
    public static final Class<? extends BaseContent> LIZLLL(Message msg) {
        KspMsgContentResolver kspMsgContentResolver = KspMsgContentResolver.LIZ;
        Intrinsics.checkNotNullParameter(msg, "msg");
        Object objLIZ = KspMsgContentResolver.LIZ(msg, false);
        Class<? extends BaseContent> cls = null;
        if ((objLIZ instanceof Class) && objLIZ != null) {
            cls = (Class) ((LinkedHashMap) KspMsgContentResolver.LIZLLL).get(objLIZ);
        }
        if (!(cls instanceof Class) || cls == null) {
            return TextContent.class;
        }
        return cls;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Class<? extends com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent> LJFF(com.bytedance.im.core.model.Message r3) {
        /*
            com.ss.android.ugc.aweme.split.mv_api.ksp.KspMsgContentResolver r0 = com.ss.android.ugc.aweme.split.mv_api.ksp.KspMsgContentResolver.LIZ
            java.lang.String r0 = "msg"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            java.util.Map<java.lang.Integer, java.lang.Class<?>> r1 = com.ss.android.ugc.aweme.split.mv_api.ksp.KspMsgContentResolver.LJ
            r2 = 0
            if (r1 == 0) goto L23
            int r0 = r3.getMsgType()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.util.LinkedHashMap r1 = (java.util.LinkedHashMap) r1
            java.lang.Object r1 = r1.get(r0)
            java.lang.Class r1 = (java.lang.Class) r1
            if (r1 == 0) goto L23
        L1e:
            boolean r0 = r1 instanceof java.lang.Class
            if (r0 == 0) goto L25
            return r1
        L23:
            r1 = r2
            goto L1e
        L25:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C574440MYd.LJFF(com.bytedance.im.core.model.Message):java.lang.Class");
    }

    @JvmStatic
    public static final BaseContent LJ(Message message) {
        BaseContent baseContent;
        if (message != null && !message.isContentEmpty()) {
            try {
                if (!ABContentParseOptExperiment.LIZ() && !ImContentParseExp.LIZ()) {
                    return (BaseContent) GsonUtil.LJ(LIZLLL(message), message.getContent());
                }
                if (message.isRecalled()) {
                    return C577340Mdt.LJ(message, true);
                }
                if (C576750Mcw.LIZJ(message)) {
                    IMLog.i("msg is resolved");
                    return C576750Mcw.LIZ(message);
                }
                Class<? extends BaseContent> clsLJFF = LJFF(message);
                if (clsLJFF != null) {
                    if ((!ImContentParseExp.LIZ() || (baseContent = (BaseContent) C1750310vXW.LIZ(message, clsLJFF)) == null) && (baseContent = (BaseContent) GsonUtil.LJ(clsLJFF, message.getContent())) == null) {
                        return null;
                    }
                    return baseContent.fillContent(message);
                }
                return (BaseContent) GsonUtil.LJ(LIZLLL(message), message.getContent());
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.msgcell.msg6", "res5onlcon2", "java/lang/Exception", ProfileManager.VERSION);
                IMLog.i(e.toString());
                return null;
            }
        }
        IMLog.i("msg is null or content is empty");
        return null;
    }

    @JvmStatic
    public static final BaseContent LIZ(Message msg, StringBuilder sb) {
        BaseContent baseContentLIZIZ;
        BaseContent baseContent;
        Object contentObj;
        Intrinsics.checkNotNullParameter(msg, "msg");
        long jNanoTime = System.nanoTime();
        if (!ABContentParseOptExperiment.LIZ() && !ImContentParseExp.LIZ()) {
            baseContentLIZIZ = LIZIZ(msg, sb);
        } else if (msg.isRecalled()) {
            baseContentLIZIZ = C577340Mdt.LJ(msg, true);
        } else if (C576750Mcw.LIZJ(msg)) {
            baseContentLIZIZ = C576750Mcw.LIZ(msg);
        } else {
            boolean z = !msg.isRecalled();
            if (z && (contentObj = msg.getContentObj()) != null && (contentObj instanceof BaseContent)) {
                baseContentLIZIZ = ((BaseContent) contentObj).fillContent(msg);
                msg.setContentObj(baseContentLIZIZ);
            } else {
                try {
                    Class<? extends BaseContent> clsLJFF = LJFF(msg);
                    if (clsLJFF != null) {
                        if ((ImContentParseExp.LIZ() && (baseContent = (BaseContent) C1750310vXW.LIZ(msg, clsLJFF)) != null) || (baseContent = (BaseContent) GsonUtil.LJ(clsLJFF, msg.getContent())) != null) {
                            baseContent.setCreatedAt(msg.getCreatedAt());
                            baseContentLIZIZ = baseContent.fillContent(msg);
                        } else {
                            baseContentLIZIZ = null;
                        }
                        if (z) {
                            msg.setContentObj(baseContentLIZIZ);
                        }
                    } else {
                        baseContentLIZIZ = LIZIZ(msg, sb);
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.bu.cha.msgcell.msg6", "pacon2inn", "java/lang/Throwable", ProfileManager.VERSION);
                    C559630LqQ.LJI(th, false, false, 12);
                    baseContentLIZIZ = null;
                }
            }
        }
        try {
            if (SettingsManager.getInstance().getBooleanValue("im_content_time_calculate", true)) {
                try {
                    long jNanoTime2 = System.nanoTime();
                    long j = jNanoTime2 - jNanoTime;
                    int i = LIZ + 1;
                    LIZ = i;
                    if (i > 20 && (jNanoTime2 - LIZIZ) / 1000000 > ImSdkSlowDbOpCostLimitSettings.DEFAULT) {
                        LIZIZ = jNanoTime2;
                        LIZ = 0;
                        ImTask.callInBackground("MsgContentResolverWrapper_calculateParseTime", new ACallableS5S0000100_13(j, 0));
                        return baseContentLIZIZ;
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.msgcell.msg6", "cal2pati", "java/lang/Exception", ProfileManager.VERSION);
                    C559630LqQ.LIZLLL(e, false);
                    return baseContentLIZIZ;
                }
            }
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.i.ab.imc34", "isena", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return baseContentLIZIZ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:13:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0081  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent LIZIZ(com.bytedance.im.core.model.Message r8, java.lang.StringBuilder r9) {
        /*
            java.lang.String r7 = "1"
            java.lang.String r6 = "pacon2wspld"
            java.lang.String r5 = "c.s.a.u.aw.i.bu.cha.msgcell.msg6"
            r2 = 32
            r4 = 0
            com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx r3 = LIZJ(r8)     // Catch: java.lang.Throwable -> Le java.lang.Exception -> L15
            goto L4b
        Le:
            r1 = move-exception
            java.lang.String r0 = "java/lang/Throwable"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r5, r6, r0, r7)
            goto L4a
        L15:
            r3 = move-exception
            java.lang.String r0 = "java/lang/Exception"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r3, r5, r6, r0, r7)
            if (r9 == 0) goto L35
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r0 = "MsgContentResolverWrapper parse split exception "
            r1.<init>(r0)
            java.lang.String r0 = r3.getMessage()
            r1.append(r0)
            r1.append(r2)
            java.lang.String r0 = r1.toString()
            r9.append(r0)
        L35:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r0 = "MsgContentResolverWrapper parse content error -> "
            r1.<init>(r0)
            java.lang.String r0 = r3.getMessage()
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            com.ss.android.ugc.aweme.im.service.utils.IMLog.LIZJ(r0)
        L4a:
            r3 = r4
        L4b:
            if (r9 == 0) goto L6d
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r0 = "MsgContentResolverWrapper parse "
            r1.<init>(r0)
            r1.append(r3)
            java.lang.String r0 = ", and content is "
            r1.append(r0)
            if (r3 == 0) goto L7d
            T r0 = r3.LIZIZ
        L60:
            r1.append(r0)
            r1.append(r2)
            java.lang.String r0 = r1.toString()
            r9.append(r0)
        L6d:
            if (r3 == 0) goto L7f
            T r2 = r3.LIZIZ
            if (r2 == 0) goto L7f
            com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent r2 = (com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent) r2
            long r0 = r8.getCreatedAt()
            r2.setCreatedAt(r0)
            return r2
        L7d:
            r0 = r4
            goto L60
        L7f:
            if (r9 == 0) goto L86
            java.lang.String r0 = "MsgContentResolverWrapper parse not found "
            r9.append(r0)
        L86:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C574440MYd.LIZIZ(com.bytedance.im.core.model.Message, java.lang.StringBuilder):com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent");
    }
}
