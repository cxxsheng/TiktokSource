package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.goldbooster.GoldBoosterDowngradeImpl;
import com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.task.core.api.ITaskParser;
import com.ss.android.ugc.aweme.task.core.api.ITaskService;
import com.ss.android.ugc.aweme.task.core.impl.TaskServiceImpl;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.android.ugc.pendant.dylite_video_task.DyVideoTaskState;
import java.util.Arrays;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS856S0100000_25;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0fIY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1125990fIY extends AbstractC1133610fUq implements InterfaceC1106330emq {
    public final Lazy c;
    public boolean d;
    public long e;
    public C1103550eiM f;
    public InterfaceC1102410egW g;

    public final InterfaceC1126000fIZ LLLIIL() {
        return (InterfaceC1126000fIZ) this.c.getValue();
    }

    public final String LLIFFJFJJ() {
        C1106490en6 c1106490en6LIZLLL;
        C1108330eq4 c1108330eq4LJI;
        C404800FnH c404800FnHLIZJ;
        String strLIZ;
        C1103550eiM c1103550eiM = this.f;
        if (c1103550eiM == null || (c1106490en6LIZLLL = c1103550eiM.LIZLLL()) == null || (c1108330eq4LJI = c1106490en6LIZLLL.LJI()) == null || (c404800FnHLIZJ = c1108330eq4LJI.LIZJ()) == null || (strLIZ = c404800FnHLIZJ.LIZ()) == null) {
            return "领奖励";
        }
        return strLIZ;
    }

    @Override // X.InterfaceC1106330emq
    public final void LLILL() {
        this.d = false;
        InterfaceC1126000fIZ interfaceC1126000fIZLLLIIL = LLLIIL();
        if (interfaceC1126000fIZLLLIIL != null) {
            interfaceC1126000fIZLLLIIL.LJJJLZIJ();
        }
        InterfaceC1126000fIZ interfaceC1126000fIZLLLIIL2 = LLLIIL();
        if (interfaceC1126000fIZLLLIIL2 != null) {
            interfaceC1126000fIZLLLIIL2.LLLILZ();
        }
        InterfaceC1126000fIZ interfaceC1126000fIZLLLIIL3 = LLLIIL();
        if (interfaceC1126000fIZLLLIIL3 != null) {
            interfaceC1126000fIZLLLIIL3.LLLLIIIILLL(DyVideoTaskState.FINISH);
        }
    }

    @Override // X.InterfaceC1106330emq
    public final void LLIL() {
        int iIntValue;
        IGoldBoosterService iGoldBoosterServiceLIZ;
        InterfaceC1126030fIc toastService;
        C1126060fIf c1126060fIfLIZ;
        C1106490en6 c1106490en6LIZLLL;
        C1106500en7 c1106500en7LIZJ;
        Integer numLIZ;
        C1106490en6 c1106490en6LIZLLL2;
        C1106500en7 c1106500en7LIZJ2;
        C1103550eiM c1103550eiM = this.f;
        String strLIZIZ = null;
        if (c1103550eiM != null && (c1106490en6LIZLLL2 = c1103550eiM.LIZLLL()) != null && (c1106500en7LIZJ2 = c1106490en6LIZLLL2.LIZJ()) != null) {
            strLIZIZ = c1106500en7LIZJ2.LIZIZ();
        }
        C1103550eiM c1103550eiM2 = this.f;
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

    @Override // X.InterfaceC1106330emq
    public final void LJFF() {
        String strLIZ;
        String strLIZ2;
        long jIntValue;
        C1106490en6 c1106490en6LIZLLL;
        C1108330eq4 c1108330eq4LIZIZ;
        Integer numLIZIZ;
        C1106490en6 c1106490en6LIZLLL2;
        C1108330eq4 c1108330eq4LIZIZ2;
        C404800FnH c404800FnHLIZJ;
        C1106490en6 c1106490en6LIZLLL3;
        C1108330eq4 c1108330eq4LIZIZ3;
        C404800FnH c404800FnHLIZLLL;
        C1103550eiM c1103550eiM = this.f;
        if (c1103550eiM == null || (c1106490en6LIZLLL3 = c1103550eiM.LIZLLL()) == null || (c1108330eq4LIZIZ3 = c1106490en6LIZLLL3.LIZIZ()) == null || (c404800FnHLIZLLL = c1108330eq4LIZIZ3.LIZLLL()) == null || (strLIZ = c404800FnHLIZLLL.LIZ()) == null) {
            strLIZ = "任务已完成";
        }
        C1103550eiM c1103550eiM2 = this.f;
        if (c1103550eiM2 == null || (c1106490en6LIZLLL2 = c1103550eiM2.LIZLLL()) == null || (c1108330eq4LIZIZ2 = c1106490en6LIZLLL2.LIZIZ()) == null || (c404800FnHLIZJ = c1108330eq4LIZIZ2.LIZJ()) == null || (strLIZ2 = c404800FnHLIZJ.LIZ()) == null) {
            strLIZ2 = "领奖励";
        }
        this.d = false;
        InterfaceC1126000fIZ interfaceC1126000fIZLLLIIL = LLLIIL();
        if (interfaceC1126000fIZLLLIIL != null) {
            interfaceC1126000fIZLLLIIL.LJJJLZIJ();
        }
        InterfaceC1126000fIZ interfaceC1126000fIZLLLIIL2 = LLLIIL();
        if (interfaceC1126000fIZLLLIIL2 != null) {
            interfaceC1126000fIZLLLIIL2.LLLILZ();
        }
        InterfaceC1126000fIZ interfaceC1126000fIZLLLIIL3 = LLLIIL();
        if (interfaceC1126000fIZLLLIIL3 != null) {
            C1103550eiM c1103550eiM3 = this.f;
            if (c1103550eiM3 != null && (c1106490en6LIZLLL = c1103550eiM3.LIZLLL()) != null && (c1108330eq4LIZIZ = c1106490en6LIZLLL.LIZIZ()) != null && (numLIZIZ = c1108330eq4LIZIZ.LIZIZ()) != null) {
                jIntValue = numLIZIZ.intValue();
            } else {
                jIntValue = 2;
            }
            interfaceC1126000fIZLLLIIL3.LJJJLIIL(strLIZ, strLIZ2, jIntValue * 1000, this.g);
        }
        InterfaceC1126000fIZ interfaceC1126000fIZLLLIIL4 = LLLIIL();
        if (interfaceC1126000fIZLLLIIL4 != null) {
            interfaceC1126000fIZLLLIIL4.LLLLIIIILLL(DyVideoTaskState.FINISH);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1125990fIY(C1126400fJD pContext_) {
        super(pContext_);
        Intrinsics.checkNotNullParameter(pContext_, "pContext_");
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS856S0100000_25(this, 454));
        this.e = PageSessionHandleDelay.DEFAULT;
    }

    @Override // X.InterfaceC1106330emq
    public final void LLJLL(String str) {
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
                CatcherTrace.reportThrowable(th, "c.s.a.u.pen.dyl3.dyl4", "stvita", "java/lang/Throwable", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("startTask failed, t=");
                sb.append(th);
                C779860Ubl.LIZIZ("DyliteVideoTaskManager", StringBuilderCache.release(sb));
            }
        }
    }

    public final String LJJLJ(long j) {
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
            C1103550eiM c1103550eiM = this.f;
            if (c1103550eiM == null || (c1106490en6LIZLLL = c1103550eiM.LIZLLL()) == null || (c1108320eq3LIZ = c1106490en6LIZLLL.LIZ()) == null || (c404800FnHLIZ = c1108320eq3LIZ.LIZ()) == null || (strLIZ = c404800FnHLIZ.LIZ()) == null || (strReplace$default = StringsKt__StringsJVMKt.replace$default(strLIZ, "{count_down_time}", strRelease, false, 4, (Object) null)) == null) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(strRelease);
                sb3.append("后领");
                return StringBuilderCache.release(sb3);
            }
            return strReplace$default;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.pen.dyl3.dyl4", "gcap4te", "java/lang/Throwable", ProfileManager.VERSION);
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("t=");
            sb4.append(th);
            C779860Ubl.LIZIZ("DyliteVideoTaskManager", StringBuilderCache.release(sb4));
            return "";
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0081 A[PHI: r0
      0x0081: PHI (r0v19 long) = (r0v13 long), (r0v21 long) binds: [B:59:0x00d2, B:37:0x007d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:66:? A[RETURN, SYNTHETIC] */
    @Override // X.InterfaceC1106330emq
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLILLJJLI(X.InterfaceC1102410egW r10) {
        /*
            r9 = this;
            r9.g = r10
            if (r10 == 0) goto L7
            r10.LJII()
        L7:
            r5 = 0
            if (r10 == 0) goto Le0
            X.0eiM r0 = r10.LIZLLL()
        Le:
            r9.f = r0
            if (r0 == 0) goto Ldd
            X.0en6 r0 = r0.LIZLLL()
            if (r0 == 0) goto Ldd
            X.0eq4 r0 = r0.LJI()
            if (r0 == 0) goto Ldd
            java.lang.Integer r2 = r0.LIZIZ()
        L22:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "setFoldTimeSeconds, second="
            r1.append(r0)
            r1.append(r2)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "DyliteVideoTaskManager"
            X.C779860Ubl.LIZJ(r0, r1)
            if (r2 == 0) goto Lda
            int r0 = r2.intValue()
        L3d:
            long r2 = (long) r0
            r6 = 1000(0x3e8, double:4.94E-321)
            long r2 = r2 * r6
            r0 = 5000(0x1388, double:2.4703E-320)
            long r0 = kotlin.ranges.RangesKt.coerceAtLeast(r2, r0)
            r9.e = r0
            X.0eiM r0 = r9.f
            if (r0 == 0) goto L57
            X.0en6 r0 = r0.LIZLLL()
            if (r0 == 0) goto L57
            java.lang.Integer r5 = r0.LJFF()
        L57:
            r4 = 0
            r1 = 1
            if (r5 == 0) goto Ld8
            int r0 = r5.intValue()
            if (r0 == r1) goto Ld8
            r0 = 0
        L62:
            r9.d = r0
            X.C1108050epc.LIZ = r4
            X.C1108050epc.LIZIZ = r4
            if (r10 == 0) goto L71
            boolean r0 = r10.LIZJ()
            if (r0 != r1) goto L71
            r4 = 1
        L71:
            r2 = 0
            if (r4 == 0) goto Lbf
            long r4 = r10.LJIIIIZZ()
            int r0 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r0 <= 0) goto Lc1
            long r0 = r10.LJIIIIZZ()
        L81:
            X.0eiM r4 = r10.LIZLLL()
            if (r4 == 0) goto L91
            java.lang.Long r4 = r4.LIZJ()
            if (r4 == 0) goto L91
            long r2 = r4.longValue()
        L91:
            java.lang.Long.signum(r2)
            long r2 = r2 * r6
            long r7 = r2 - r0
            long r5 = r9.e
            int r4 = (r7 > r5 ? 1 : (r7 == r5 ? 0 : -1))
            if (r4 >= 0) goto Lb0
            X.0fIZ r7 = r9.LLLIIL()
            if (r7 == 0) goto Lb0
            java.lang.String r6 = r9.LLLFF(r0)
            java.lang.String r5 = r9.LLIFFJFJJ()
            X.0egW r4 = r9.g
            r7.LJLZ(r6, r5, r4)
        Lb0:
            r9.LJLI(r0, r2)
            X.0fIZ r1 = r9.LLLIIL()
            if (r1 == 0) goto Lbe
            com.ss.android.ugc.pendant.dylite_video_task.DyVideoTaskState r0 = com.ss.android.ugc.pendant.dylite_video_task.DyVideoTaskState.START
            r1.LLLLIIIILLL(r0)
        Lbe:
            return
        Lbf:
            if (r10 == 0) goto Ld5
        Lc1:
            X.0eiM r0 = r10.LIZLLL()
            if (r0 == 0) goto Ld5
            java.lang.Long r0 = r0.LIZJ()
            if (r0 == 0) goto Ld5
            long r0 = r0.longValue()
        Ld1:
            long r0 = r0 * r6
            if (r10 == 0) goto L91
            goto L81
        Ld5:
            r0 = 0
            goto Ld1
        Ld8:
            r0 = 1
            goto L62
        Lda:
            r0 = 5
            goto L3d
        Ldd:
            r2 = r5
            goto L22
        Le0:
            r0 = r5
            goto Le
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1125990fIY.LLILLJJLI(X.0egW):void");
    }

    public final String LLLFF(long j) {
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
            C1103550eiM c1103550eiM = this.f;
            if (c1103550eiM == null || (c1106490en6LIZLLL = c1103550eiM.LIZLLL()) == null || (c1108330eq4LJI = c1106490en6LIZLLL.LJI()) == null || (c404800FnHLIZLLL = c1108330eq4LJI.LIZLLL()) == null || (strLIZ = c404800FnHLIZLLL.LIZ()) == null || (strReplace$default = StringsKt__StringsJVMKt.replace$default(strLIZ, "{count_down_time}", strRelease, false, 4, (Object) null)) == null) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(strRelease);
                sb3.append((char) 21518);
                return StringBuilderCache.release(sb3);
            }
            return strReplace$default;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.pen.dyl3.dyl4", "gstext3tit", "java/lang/Throwable", ProfileManager.VERSION);
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("t=");
            sb4.append(th);
            C779860Ubl.LIZIZ("DyliteVideoTaskManager", StringBuilderCache.release(sb4));
            return "";
        }
    }

    @Override // X.InterfaceC1106330emq
    public final void LJLI(long j, long j2) {
        long j3 = j2 - j;
        if (this.d) {
            if (j3 >= this.e) {
                this.d = false;
                InterfaceC1126000fIZ interfaceC1126000fIZLLLIIL = LLLIIL();
                if (interfaceC1126000fIZLLLIIL != null) {
                    interfaceC1126000fIZLLLIIL.LJJJLZIJ();
                }
                InterfaceC1126000fIZ interfaceC1126000fIZLLLIIL2 = LLLIIL();
                if (interfaceC1126000fIZLLLIIL2 != null) {
                    interfaceC1126000fIZLLLIIL2.LJJLIL(this.g, LJJLJ(j));
                    return;
                }
                return;
            }
            InterfaceC1126000fIZ interfaceC1126000fIZLLLIIL3 = LLLIIL();
            if (interfaceC1126000fIZLLLIIL3 == null) {
                return;
            }
            interfaceC1126000fIZLLLIIL3.LJLZ(LLLFF(j), LLIFFJFJJ(), this.g);
            return;
        }
        InterfaceC1126000fIZ interfaceC1126000fIZLLLIIL4 = LLLIIL();
        if (interfaceC1126000fIZLLLIIL4 == null) {
            return;
        }
        interfaceC1126000fIZLLLIIL4.LJJLIL(this.g, LJJLJ(j));
    }
}
