package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckybird.incentive.component.pendant.ExtendType;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.goldbooster.GoldBoosterDowngradeImpl;
import com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.task.core.api.ITaskParser;
import com.ss.android.ugc.aweme.task.core.api.ITaskService;
import com.ss.android.ugc.aweme.task.core.impl.TaskServiceImpl;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.android.ugc.luckybird.api.ILuckybirdService;
import com.ss.android.ugc.luckybird.pendant.LuckyBirdServiceImpl;
import com.ss.android.ugc.pendant.normalize.NormalizedConstants$ClickLandingType;
import java.util.Arrays;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0fIX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1125980fIX {
    public static boolean LIZIZ;
    public static C1103550eiM LIZLLL;
    public static InterfaceC1102410egW LJ;
    public static final C1125980fIX LIZ = new C1125980fIX();
    public static long LIZJ = PageSessionHandleDelay.DEFAULT;
    public static boolean LJFF = true;
    public static boolean LJI = true;
    public static String LJII = "not_start";

    public final void LIZJ() {
        LIZIZ = false;
        LJII = "finish";
    }

    public final void LJFF() {
        int iIntValue;
        IGoldBoosterService iGoldBoosterServiceLIZ;
        InterfaceC1126030fIc toastService;
        C1126060fIf c1126060fIfLIZ;
        C1106490en6 c1106490en6LIZLLL;
        C1106500en7 c1106500en7LIZJ;
        Integer numLIZ;
        C1106490en6 c1106490en6LIZLLL2;
        C1106500en7 c1106500en7LIZJ2;
        C1103550eiM c1103550eiM = LIZLLL;
        String strLIZIZ = null;
        if (c1103550eiM != null && (c1106490en6LIZLLL2 = c1103550eiM.LIZLLL()) != null && (c1106500en7LIZJ2 = c1106490en6LIZLLL2.LIZJ()) != null) {
            strLIZIZ = c1106500en7LIZJ2.LIZIZ();
        }
        C1103550eiM c1103550eiM2 = LIZLLL;
        if (c1103550eiM2 != null && (c1106490en6LIZLLL = c1103550eiM2.LIZLLL()) != null && (c1106500en7LIZJ = c1106490en6LIZLLL.LIZJ()) != null && (numLIZ = c1106500en7LIZJ.LIZ()) != null) {
            iIntValue = numLIZ.intValue();
        } else {
            iIntValue = 3;
        }
        int i = iIntValue * 1000;
        if (StringUtilsKt.isNonNullOrEmpty(strLIZIZ) && (iGoldBoosterServiceLIZ = GoldBoosterDowngradeImpl.LIZ()) != null && (toastService = iGoldBoosterServiceLIZ.getToastService()) != null && (c1126060fIfLIZ = toastService.LIZ()) != null) {
            C1126010fIa c1126010fIa = new C1126010fIa();
            if (strLIZIZ == null) {
                strLIZIZ = "";
            }
            c1126010fIa.LIZLLL = strLIZIZ;
            c1126010fIa.LIZIZ = i;
            c1126060fIfLIZ.LJFF(new C1126020fIb(c1126010fIa));
        }
    }

    public final void LIZLLL() {
        String strLIZ;
        String strLIZ2;
        int iIntValue;
        NormalizedConstants$ClickLandingType normalizedConstants$ClickLandingType;
        C1103550eiM c1103550eiMLIZLLL;
        C1106490en6 c1106490en6LIZLLL;
        C1108330eq4 c1108330eq4LJI;
        C789420UrB c789420UrBLIZ;
        Integer numLIZ;
        C1103550eiM c1103550eiMLIZLLL2;
        C1106490en6 c1106490en6LIZLLL2;
        C1108330eq4 c1108330eq4LJI2;
        C789420UrB c789420UrBLIZ2;
        C1106490en6 c1106490en6LIZLLL3;
        C1108330eq4 c1108330eq4LIZIZ;
        Integer numLIZIZ;
        C1106490en6 c1106490en6LIZLLL4;
        C1108330eq4 c1108330eq4LIZIZ2;
        C404800FnH c404800FnHLIZJ;
        C1106490en6 c1106490en6LIZLLL5;
        C1108330eq4 c1108330eq4LIZIZ3;
        C404800FnH c404800FnHLIZLLL;
        C1103550eiM c1103550eiM = LIZLLL;
        if (c1103550eiM == null || (c1106490en6LIZLLL5 = c1103550eiM.LIZLLL()) == null || (c1108330eq4LIZIZ3 = c1106490en6LIZLLL5.LIZIZ()) == null || (c404800FnHLIZLLL = c1108330eq4LIZIZ3.LIZLLL()) == null || (strLIZ = c404800FnHLIZLLL.LIZ()) == null) {
            strLIZ = "任务已完成";
        }
        C1103550eiM c1103550eiM2 = LIZLLL;
        if (c1103550eiM2 == null || (c1106490en6LIZLLL4 = c1103550eiM2.LIZLLL()) == null || (c1108330eq4LIZIZ2 = c1106490en6LIZLLL4.LIZIZ()) == null || (c404800FnHLIZJ = c1108330eq4LIZIZ2.LIZJ()) == null || (strLIZ2 = c404800FnHLIZJ.LIZ()) == null) {
            strLIZ2 = "领奖励";
        }
        LIZIZ = false;
        ILuckybirdService iLuckybirdServiceLIZ = LuckyBirdServiceImpl.LIZ();
        String strLIZIZ = null;
        C1134380fW5 c1134380fW5 = new C1134380fW5(null, CollectionsKt__CollectionsJVMKt.listOf(new C1134410fW8(strLIZ, "#FFFFFF", true, null, 15.0f, null)), null, null, null, Boolean.FALSE, null, null, null, null, null, null, null, true, null);
        C1134380fW5 c1134380fW52 = new C1134380fW5(null, CollectionsKt__CollectionsJVMKt.listOf(new C1134410fW8(strLIZ2, "#FFC531", false, null, 12.0f, null)), null, null, null, Boolean.FALSE, new C1126860fJx(null, 11, 11, 0, null, Integer.valueOf(R.drawable.__res_0x7f084b76), "#FFC531"), null, null, null, null, null, null, true, null);
        C1103550eiM c1103550eiM3 = LIZLLL;
        if (c1103550eiM3 != null && (c1106490en6LIZLLL3 = c1103550eiM3.LIZLLL()) != null && (c1108330eq4LIZIZ = c1106490en6LIZLLL3.LIZIZ()) != null && (numLIZIZ = c1108330eq4LIZIZ.LIZIZ()) != null) {
            iIntValue = numLIZIZ.intValue();
        } else {
            iIntValue = 2;
        }
        C1126140fIn c1126140fIn = new C1126140fIn(Integer.valueOf(iIntValue * 1000), null);
        InterfaceC1102410egW interfaceC1102410egW = LJ;
        if (interfaceC1102410egW != null && (c1103550eiMLIZLLL2 = interfaceC1102410egW.LIZLLL()) != null && (c1106490en6LIZLLL2 = c1103550eiMLIZLLL2.LIZLLL()) != null && (c1108330eq4LJI2 = c1106490en6LIZLLL2.LJI()) != null && (c789420UrBLIZ2 = c1108330eq4LJI2.LIZ()) != null) {
            strLIZIZ = c789420UrBLIZ2.LIZIZ();
        }
        InterfaceC1102410egW interfaceC1102410egW2 = LJ;
        if (interfaceC1102410egW2 != null && (c1103550eiMLIZLLL = interfaceC1102410egW2.LIZLLL()) != null && (c1106490en6LIZLLL = c1103550eiMLIZLLL.LIZLLL()) != null && (c1108330eq4LJI = c1106490en6LIZLLL.LJI()) != null && (c789420UrBLIZ = c1108330eq4LJI.LIZ()) != null && (numLIZ = c789420UrBLIZ.LIZ()) != null && numLIZ.intValue() == 3) {
            normalizedConstants$ClickLandingType = NormalizedConstants$ClickLandingType.DETAIL;
        } else {
            normalizedConstants$ClickLandingType = NormalizedConstants$ClickLandingType.TASK_PAGE;
        }
        iLuckybirdServiceLIZ.LJIJ("task_system_finish", new C1134720fWd(new C1133690fUy(null, null, null, new C1134310fVy("bubble", c1134380fW5, c1134380fW52, null, c1126140fIn, null, null, new C1134330fW0(strLIZIZ, normalizedConstants$ClickLandingType.getType(), null, null, false, null, null), 0, null, null, null), null, "task_system", null, 0, null), (List) null, 6), null);
        LJII = "finish";
    }

    public final void LJI(String str) {
        ITaskParser taskParser;
        if (StringUtilsKt.isNonNullOrEmpty(str)) {
            try {
                JsonObject jsonObject = (JsonObject) GsonUtil.fromJson(str, JsonObject.class);
                C1103920eix c1103920eix = (C1103920eix) GsonUtil.getGson().fromJson((JsonElement) jsonObject, C1103920eix.class);
                C1103550eiM c1103550eiM = (C1103550eiM) GsonUtil.getGson().fromJson(jsonObject.get("campaign_extra"), C1103550eiM.class);
                if (c1103920eix != null) {
                    c1103920eix.LJIIJ(c1103550eiM);
                }
                ITaskService iTaskServiceLJJII = TaskServiceImpl.LJJII();
                if (iTaskServiceLJJII != null && (taskParser = iTaskServiceLJJII.getTaskParser()) != null) {
                    Intrinsics.checkNotNull(c1103920eix);
                    ITaskParser.DefaultImpls.parseTask$default(taskParser, c1103920eix, null, null, 6, null);
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.luckybird.pen1.fea.checkin.CheckInVideoTaskManager", "stvita", "java/lang/Throwable", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("startTask failed, t=");
                sb.append(th);
                C779860Ubl.LIZIZ("PendantTaskManager", StringBuilderCache.release(sb));
            }
        }
    }

    public static String LIZ(long j) {
        C1106490en6 c1106490en6LIZLLL;
        C1108320eq3 c1108320eq3LIZ;
        C404800FnH c404800FnHLIZ;
        String strLIZ;
        String strReplace$default;
        long j2 = j / 60000;
        long j3 = (j / 1000) - (60 * j2);
        int length = String.valueOf(j2).length();
        if (length <= 2) {
            length = 2;
        }
        try {
            StringBuilder sb = StringBuilderCache.get();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("%0");
            sb2.append(length);
            sb2.append('d');
            String str = String.format(StringBuilderCache.release(sb2), Arrays.copyOf(new Object[]{Long.valueOf(j2)}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            sb.append(str);
            sb.append(':');
            String str2 = String.format("%02d", Arrays.copyOf(new Object[]{Long.valueOf(j3)}, 1));
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
            sb.append(str2);
            String strRelease = StringBuilderCache.release(sb);
            C1103550eiM c1103550eiM = LIZLLL;
            if (c1103550eiM == null || (c1106490en6LIZLLL = c1103550eiM.LIZLLL()) == null || (c1108320eq3LIZ = c1106490en6LIZLLL.LIZ()) == null || (c404800FnHLIZ = c1108320eq3LIZ.LIZ()) == null || (strLIZ = c404800FnHLIZ.LIZ()) == null || (strReplace$default = StringsKt__StringsJVMKt.replace$default(strLIZ, "{count_down_time}", strRelease, false, 4, (Object) null)) == null) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(strRelease);
                sb3.append("后领");
                return StringBuilderCache.release(sb3);
            }
            return strReplace$default;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.luckybird.pen1.fea.checkin.CheckInVideoTaskManager", "gcap4te", "java/lang/Throwable", ProfileManager.VERSION);
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("t=");
            sb4.append(th);
            C779860Ubl.LIZIZ("PendantTaskManager", StringBuilderCache.release(sb4));
            return "";
        }
    }

    public static String LIZIZ(long j) {
        C1106490en6 c1106490en6LIZLLL;
        C1108330eq4 c1108330eq4LJI;
        C404800FnH c404800FnHLIZLLL;
        String strLIZ;
        String strReplace$default;
        long j2 = j / 60000;
        long j3 = (j / 1000) - (60 * j2);
        int length = String.valueOf(j2).length();
        if (length <= 2) {
            length = 2;
        }
        try {
            StringBuilder sb = StringBuilderCache.get();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("%0");
            sb2.append(length);
            sb2.append('d');
            String str = String.format(StringBuilderCache.release(sb2), Arrays.copyOf(new Object[]{Long.valueOf(j2)}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            sb.append(str);
            sb.append(':');
            String str2 = String.format("%02d", Arrays.copyOf(new Object[]{Long.valueOf(j3)}, 1));
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
            sb.append(str2);
            String strRelease = StringBuilderCache.release(sb);
            C1103550eiM c1103550eiM = LIZLLL;
            if (c1103550eiM == null || (c1106490en6LIZLLL = c1103550eiM.LIZLLL()) == null || (c1108330eq4LJI = c1106490en6LIZLLL.LJI()) == null || (c404800FnHLIZLLL = c1108330eq4LJI.LIZLLL()) == null || (strLIZ = c404800FnHLIZLLL.LIZ()) == null || (strReplace$default = StringsKt__StringsJVMKt.replace$default(strLIZ, "{count_down_time}", strRelease, false, 4, (Object) null)) == null) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(strRelease);
                sb3.append((char) 21518);
                return StringBuilderCache.release(sb3);
            }
            return strReplace$default;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.luckybird.pen1.fea.checkin.CheckInVideoTaskManager", "gstext3tit", "java/lang/Throwable", ProfileManager.VERSION);
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("t=");
            sb4.append(th);
            C779860Ubl.LIZIZ("PendantTaskManager", StringBuilderCache.release(sb4));
            return "";
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0081 A[PHI: r0
      0x0081: PHI (r0v19 long) = (r0v13 long), (r0v21 long) binds: [B:52:0x00ad, B:37:0x007d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00b0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJ(X.InterfaceC1102410egW r9) {
        /*
            r8 = this;
            X.C1125980fIX.LJ = r9
            if (r9 == 0) goto L7
            r9.LJII()
        L7:
            r5 = 0
            if (r9 == 0) goto Lba
            X.0eiM r0 = r9.LIZLLL()
        Le:
            X.C1125980fIX.LIZLLL = r0
            if (r0 == 0) goto Lb7
            X.0en6 r0 = r0.LIZLLL()
            if (r0 == 0) goto Lb7
            X.0eq4 r0 = r0.LJI()
            if (r0 == 0) goto Lb7
            java.lang.Integer r2 = r0.LIZIZ()
        L22:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "setFoldTimeSeconds, second="
            r1.append(r0)
            r1.append(r2)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "PendantTaskManager"
            X.C779860Ubl.LIZJ(r0, r1)
            if (r2 == 0) goto Lb5
            int r0 = r2.intValue()
        L3d:
            long r2 = (long) r0
            r6 = 1000(0x3e8, double:4.94E-321)
            long r2 = r2 * r6
            r0 = 5000(0x1388, double:2.4703E-320)
            long r0 = kotlin.ranges.RangesKt.coerceAtLeast(r2, r0)
            X.C1125980fIX.LIZJ = r0
            X.0eiM r0 = X.C1125980fIX.LIZLLL
            if (r0 == 0) goto L57
            X.0en6 r0 = r0.LIZLLL()
            if (r0 == 0) goto L57
            java.lang.Integer r5 = r0.LJFF()
        L57:
            r4 = 0
            r1 = 1
            if (r5 == 0) goto Lb3
            int r0 = r5.intValue()
            if (r0 == r1) goto Lb3
            r0 = 0
        L62:
            X.C1125980fIX.LIZIZ = r0
            X.C1108050epc.LIZ = r4
            X.C1108050epc.LIZIZ = r4
            if (r9 == 0) goto L71
            boolean r0 = r9.LIZJ()
            if (r0 != r1) goto L71
            r4 = 1
        L71:
            r2 = 0
            if (r4 == 0) goto L9a
            long r4 = r9.LJIIIIZZ()
            int r0 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r0 <= 0) goto L9c
            long r0 = r9.LJIIIIZZ()
        L81:
            X.0eiM r4 = r9.LIZLLL()
            if (r4 == 0) goto L91
            java.lang.Long r4 = r4.LIZJ()
            if (r4 == 0) goto L91
            long r2 = r4.longValue()
        L91:
            long r2 = r2 * r6
            r8.LJII(r0, r2)
            java.lang.String r0 = "start"
            X.C1125980fIX.LJII = r0
            return
        L9a:
            if (r9 == 0) goto Lb0
        L9c:
            X.0eiM r0 = r9.LIZLLL()
            if (r0 == 0) goto Lb0
            java.lang.Long r0 = r0.LIZJ()
            if (r0 == 0) goto Lb0
            long r0 = r0.longValue()
        Lac:
            long r0 = r0 * r6
            if (r9 == 0) goto L91
            goto L81
        Lb0:
            r0 = 0
            goto Lac
        Lb3:
            r0 = 1
            goto L62
        Lb5:
            r0 = 5
            goto L3d
        Lb7:
            r2 = r5
            goto L22
        Lba:
            r0 = r5
            goto Le
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1125980fIX.LJ(X.0egW):void");
    }

    public static void LJIIIIZZ(long j, long j2) {
        if (LJFF) {
            LJFF = false;
            LuckyBirdServiceImpl.LIZ().LJIJ("task_system", new C1134720fWd(new C1133690fUy(null, null, new C1134280fVv(new C1134320fVz(null, new C1134380fW5(LIZ(j), null, 11, "#701400", null, Boolean.FALSE, null, null, null, null, null, null, null, true, null), null, null, null, null, null), new C1134270fVu("#FFE3AE", null, null, null, null), null, null, null, null, null), null, null, "task_system", null, 2, null), (List) null, 6), null);
        } else {
            LuckyBirdServiceImpl.LIZ().LJIIJ(LIZ(j));
        }
    }

    public final void LJII(long j, long j2) {
        String strLIZ;
        NormalizedConstants$ClickLandingType normalizedConstants$ClickLandingType;
        C1103550eiM c1103550eiMLIZLLL;
        C1106490en6 c1106490en6LIZLLL;
        C1108330eq4 c1108330eq4LJI;
        C789420UrB c789420UrBLIZ;
        Integer numLIZ;
        C1103550eiM c1103550eiMLIZLLL2;
        C1106490en6 c1106490en6LIZLLL2;
        C1108330eq4 c1108330eq4LJI2;
        C789420UrB c789420UrBLIZ2;
        C1106490en6 c1106490en6LIZLLL3;
        C1108330eq4 c1108330eq4LJI3;
        C404800FnH c404800FnHLIZJ;
        long j3 = j2 - j;
        if (LIZIZ) {
            if (j3 >= LIZJ) {
                LIZIZ = false;
                LJIIIIZZ(j, j2);
                return;
            }
            if (LJI) {
                LJI = false;
                ILuckybirdService iLuckybirdServiceLIZ = LuckyBirdServiceImpl.LIZ();
                String type = ExtendType.PERMANENT.getType();
                String strLIZIZ = null;
                C1134380fW5 c1134380fW5 = new C1134380fW5(LIZIZ(j), null, 15, "#FFFFFF", null, Boolean.TRUE, null, null, null, null, null, null, null, true, null);
                C1103550eiM c1103550eiM = LIZLLL;
                if (c1103550eiM == null || (c1106490en6LIZLLL3 = c1103550eiM.LIZLLL()) == null || (c1108330eq4LJI3 = c1106490en6LIZLLL3.LJI()) == null || (c404800FnHLIZJ = c1108330eq4LJI3.LIZJ()) == null || (strLIZ = c404800FnHLIZJ.LIZ()) == null) {
                    strLIZ = "领奖励";
                }
                C1134380fW5 c1134380fW52 = new C1134380fW5(strLIZ, null, 12, "#FFFFFF", null, Boolean.FALSE, null, null, null, null, null, null, null, true, null);
                InterfaceC1102410egW interfaceC1102410egW = LJ;
                if (interfaceC1102410egW != null && (c1103550eiMLIZLLL2 = interfaceC1102410egW.LIZLLL()) != null && (c1106490en6LIZLLL2 = c1103550eiMLIZLLL2.LIZLLL()) != null && (c1108330eq4LJI2 = c1106490en6LIZLLL2.LJI()) != null && (c789420UrBLIZ2 = c1108330eq4LJI2.LIZ()) != null) {
                    strLIZIZ = c789420UrBLIZ2.LIZIZ();
                }
                InterfaceC1102410egW interfaceC1102410egW2 = LJ;
                if (interfaceC1102410egW2 != null && (c1103550eiMLIZLLL = interfaceC1102410egW2.LIZLLL()) != null && (c1106490en6LIZLLL = c1103550eiMLIZLLL.LIZLLL()) != null && (c1108330eq4LJI = c1106490en6LIZLLL.LJI()) != null && (c789420UrBLIZ = c1108330eq4LJI.LIZ()) != null && (numLIZ = c789420UrBLIZ.LIZ()) != null && numLIZ.intValue() == 3) {
                    normalizedConstants$ClickLandingType = NormalizedConstants$ClickLandingType.DETAIL;
                } else {
                    normalizedConstants$ClickLandingType = NormalizedConstants$ClickLandingType.TASK_PAGE;
                }
                iLuckybirdServiceLIZ.LJIJ("task_system", new C1134720fWd(new C1133690fUy(null, new C1134290fVw(null, null, new C1134300fVx(type, null, c1134380fW5, c1134380fW52, null, null, new C1134330fW0(strLIZIZ, normalizedConstants$ClickLandingType.getType(), null, null, false, null, null), null, null), null, null, null, null, 0, 0), null, null, null, "task_system", null, 1, null), (List) null, 6), null);
                return;
            }
            LuckyBirdServiceImpl.LIZ().LJIIJJI(LIZIZ(j));
            return;
        }
        LJIIIIZZ(j, j2);
    }
}
