package X;

import android.app.Activity;
import com.bytedance.android.live.api.KtExtFunsKt;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.JsonUtil;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.announcement.IAnnouncementService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ajh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C950620ajh extends AbstractC950640ajj<C950650ajk, Object> {
    /* JADX WARN: Can't wrap try/catch for region: R(7:9|(1:11)(5:14|(1:16)|19|20|(1:22))|12|29|13|20|(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x00b8, code lost:
    
        r4 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x00b9, code lost:
    
        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, "c.b.a.l.bro1.j.new.com118", "ti", "java/lang/Exception", com.bytedance.common.profilesdk.ProfileManager.VERSION);
        com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r4);
     */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00d1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String LJIIIIZZ(java.lang.String r13, java.util.List r14) {
        /*
            r12 = this;
            java.lang.String r0 = "scheduleTime"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r0)
            java.util.Calendar r8 = java.util.Calendar.getInstance()
            java.lang.String r0 = "getInstance(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r8, r0)
            java.lang.Object r7 = r8.clone()
            java.lang.String r6 = "null cannot be cast to non-null type java.util.Calendar"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r7, r6)
            java.util.Calendar r7 = (java.util.Calendar) r7
            if (r14 == 0) goto Le8
            java.util.Iterator r11 = r14.iterator()
            r9 = 2147483647(0x7fffffff, float:NaN)
        L22:
            boolean r0 = r11.hasNext()
            if (r0 == 0) goto Le8
            java.lang.Object r0 = r11.next()
            java.lang.Number r0 = (java.lang.Number) r0
            int r1 = r0.intValue()
            r0 = 7
            int r0 = r8.get(r0)
            int r1 = r1 - r0
            int r5 = r1 + 1
            if (r5 != 0) goto Ld2
            int r1 = r13.length()
            r0 = 3
            r2 = 4
            if (r1 != r0) goto Lb0
            java.lang.String r0 = "0"
            java.lang.String r10 = r0.concat(r13)
        L4a:
            java.text.SimpleDateFormat r1 = new java.text.SimpleDateFormat
            java.lang.String r0 = "yyyy-MM-dd"
            r1.<init>(r0)
            java.util.Date r0 = new java.util.Date
            r0.<init>()
            java.lang.String r4 = r1.format(r0)
            r0 = 0
            r1 = 2
            java.lang.String r3 = r10.substring(r0, r1)
            java.lang.String r0 = "substring(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r0)
            java.lang.String r2 = r10.substring(r1, r2)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r0)
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r4)
            r0 = 32
            r1.append(r0)
            r1.append(r3)
            r0 = 58
            r1.append(r0)
            r1.append(r2)
            java.lang.String r0 = ":00"
            r1.append(r0)
            java.lang.String r2 = r1.toString()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r0 = "fullTime："
            r1.<init>(r0)
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            java.io.PrintStream r0 = java.lang.System.out
            r0.println(r1)
            java.text.SimpleDateFormat r1 = new java.text.SimpleDateFormat     // Catch: java.lang.Exception -> Lb8
            java.lang.String r0 = "yyyy-MM-dd HH:mm:ss"
            r1.<init>(r0)     // Catch: java.lang.Exception -> Lb8
            java.util.Date r0 = r1.parse(r2)     // Catch: java.lang.Exception -> Lb8
            long r3 = r0.getTime()     // Catch: java.lang.Exception -> Lb8
            goto Lc9
        Lb0:
            int r0 = r13.length()
            if (r0 != r2) goto Lc7
            r10 = r13
            goto L4a
        Lb8:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.a.l.bro1.j.new.com118"
            java.lang.String r0 = "ti"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r4)
        Lc7:
            r3 = 0
        Lc9:
            long r1 = java.lang.System.currentTimeMillis()
            int r0 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r0 <= 0) goto Ld2
            r5 = 7
        Ld2:
            if (r5 >= 0) goto Ld6
            int r5 = r5 + 7
        Ld6:
            if (r5 >= r9) goto L22
            java.lang.Object r7 = r8.clone()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r7, r6)
            java.util.Calendar r7 = (java.util.Calendar) r7
            r0 = 5
            r7.add(r0, r5)
            r9 = r5
            goto L22
        Le8:
            java.util.Date r2 = r7.getTime()
            java.text.SimpleDateFormat r1 = new java.text.SimpleDateFormat
            java.lang.String r0 = "yyyyMMdd"
            r1.<init>(r0)
            java.lang.String r1 = r1.format(r2)
            java.lang.String r0 = "format(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C950620ajh.LJIIIIZZ(java.lang.String, java.util.List):java.lang.String");
    }

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object obj, CallContext context) {
        String string;
        List<Integer> listLJI;
        String strLIZ;
        String strLIZLLL;
        Long lValueOf;
        Long lLJFF;
        String strLIZIZ;
        Integer numLIZJ;
        IAnnouncementService iAnnouncementService;
        Boolean boolValueOf;
        int iIntValue;
        C950650ajk params = (C950650ajk) obj;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            Boolean boolLIZIZ = params.LIZIZ();
            JsonObject jsonObjectLIZ = params.LIZ();
            if (jsonObjectLIZ != null) {
                string = jsonObjectLIZ.toString();
            } else {
                string = null;
            }
            C950630aji c950630aji = (C950630aji) JsonUtil.parse(string, C950630aji.class);
            if (c950630aji != null) {
                listLJI = c950630aji.LJI();
                strLIZ = c950630aji.LIZ();
                strLIZLLL = c950630aji.LIZLLL();
                lValueOf = c950630aji.LJ();
                lLJFF = c950630aji.LJFF();
                strLIZIZ = c950630aji.LIZIZ();
                numLIZJ = c950630aji.LIZJ();
            } else {
                listLJI = null;
                strLIZ = null;
                strLIZLLL = null;
                lValueOf = null;
                lLJFF = null;
                strLIZIZ = null;
                numLIZJ = null;
            }
            try {
                if (C950550aja.LIZ.getValue().booleanValue() && ((lValueOf == null || lValueOf.longValue() == 0) && listLJI != null && (!listLJI.isEmpty()))) {
                    try {
                        lValueOf = Long.valueOf(KtExtFunsKt.parseLong(LJIIIIZZ(String.valueOf(lLJFF), listLJI)));
                    } catch (Exception e) {
                        e = e;
                        CatcherTrace.reportThrowable(e, "c.b.a.l.bro1.j.new.com118", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                        return;
                    }
                }
                Boolean bool = Boolean.TRUE;
                if (Intrinsics.areEqual(boolLIZIZ, bool)) {
                    IAnnouncementService iAnnouncementService2 = (IAnnouncementService) ServiceManager.getService(IAnnouncementService.class);
                    if (iAnnouncementService2 != null) {
                        Activity activityLIZ = C050E.LIZ();
                        String strValueOf = String.valueOf(lValueOf);
                        String strValueOf2 = String.valueOf(lLJFF);
                        if (strLIZ == null) {
                            strLIZ = "";
                        }
                        if (strLIZLLL == null) {
                            strLIZLLL = "";
                        }
                        if (numLIZJ == null) {
                            iIntValue = 0;
                        } else {
                            iIntValue = numLIZJ.intValue();
                        }
                        Pair[] pairArr = new Pair[3];
                        pairArr[0] = TuplesKt.to("enter_from_merge", "");
                        pairArr[1] = TuplesKt.to("enter_method", "jsb");
                        if (strLIZIZ == null) {
                            strLIZIZ = "";
                        }
                        pairArr[2] = TuplesKt.to("appointment_id", strLIZIZ);
                        boolValueOf = Boolean.valueOf(iAnnouncementService2.addAudienceAnnounceCalendar(activityLIZ, strValueOf, strValueOf2, strLIZ, strLIZLLL, iIntValue, MapsKt__MapsKt.mutableMapOf(pairArr), listLJI));
                    } else {
                        boolValueOf = null;
                    }
                    if (!Intrinsics.areEqual(boolValueOf, bool)) {
                        ToastUtil.centerToast("预约成功，开播时将通知你");
                        return;
                    }
                    return;
                }
                if (Intrinsics.areEqual(boolLIZIZ, Boolean.FALSE) && (iAnnouncementService = (IAnnouncementService) ServiceManager.getService(IAnnouncementService.class)) != null) {
                    iAnnouncementService.removeAudienceAnnounceCalendar(C050E.LIZ(), String.valueOf(strLIZIZ));
                }
            } catch (Exception e2) {
                e = e2;
            }
        } catch (Exception e3) {
            CatcherTrace.reportThrowable(e3, "c.b.a.l.bro1.j.new.com118", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            ALogger.e("CommunityLiveAppointmentStatusMethod", e3.toString());
        }
    }
}
