package Y;

import android.content.Context;
import bolts.TaskCompletionSource;
import java.util.concurrent.Callable;

/* loaded from: classes9.dex */
public class ACallableS0S1210000_16 implements Callable {
    public final int $t;
    public Object l1;
    public Object l2;
    public String s0;
    public boolean z3;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            default:
                return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x008a A[Catch: Exception -> 0x00a5, TryCatch #0 {Exception -> 0x00a5, blocks: (B:3:0x000e, B:5:0x0045, B:10:0x0050, B:12:0x0054, B:13:0x0082, B:15:0x008a, B:16:0x008f, B:18:0x0095, B:19:0x00a1), top: B:24:0x000e }] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0095 A[Catch: Exception -> 0x00a5, TryCatch #0 {Exception -> 0x00a5, blocks: (B:3:0x000e, B:5:0x0045, B:10:0x0050, B:12:0x0054, B:13:0x0082, B:15:0x008a, B:16:0x008f, B:18:0x0095, B:19:0x00a1), top: B:24:0x000e }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object call$0(Y.ACallableS0S1210000_16 r16) {
        /*
            r0 = r16
            java.lang.String r1 = r0.s0
            java.lang.Object r3 = r0.l1
            android.content.Context r3 = (android.content.Context) r3
            java.lang.Object r5 = r0.l2
            bolts.TaskCompletionSource r5 = (bolts.TaskCompletionSource) r5
            boolean r4 = r0.z3
            X.0U2g r0 = X.C2317371Fga.LIZLLL     // Catch: java.lang.Exception -> La5
            com.ss.android.ugc.aweme.shortvideo.AVChallenge r1 = r0.LJ(r1)     // Catch: java.lang.Exception -> La5
            X.C701580RXd.LIZ = r1     // Catch: java.lang.Exception -> La5
            java.lang.String r7 = com.ss.android.ugc.aweme.shortvideo.model.RecordScene.LIZ(r1)     // Catch: java.lang.Exception -> La5
            android.app.Application r6 = X.C2268221DjV.LIZIZ()     // Catch: java.lang.Exception -> La5
            java.lang.String r2 = "publish"
            r0 = 0
            android.content.SharedPreferences r0 = com.ss.android.ugc.aweme.keva.KevaSpAopHook.getSharedPreferences(r6, r2, r0)     // Catch: java.lang.Exception -> La5
            android.content.SharedPreferences$Editor r2 = r0.edit()     // Catch: java.lang.Exception -> La5
            java.lang.String r0 = "challenge"
            r2.putString(r0, r7)     // Catch: java.lang.Exception -> La5
            com.bytedance.common.utility.persistent.SharedPrefsEditorCompat.apply(r2)     // Catch: java.lang.Exception -> La5
            android.os.Bundle r2 = new android.os.Bundle     // Catch: java.lang.Exception -> La5
            r2.<init>()     // Catch: java.lang.Exception -> La5
            java.lang.String r0 = "extra_open_record_challenge"
            r2.putParcelable(r0, r1)     // Catch: java.lang.Exception -> La5
            java.lang.String r6 = X.C702220RZp.LIZLLL(r1)     // Catch: java.lang.Exception -> La5
            boolean r0 = android.text.TextUtils.isEmpty(r6)     // Catch: java.lang.Exception -> La5
            if (r0 != 0) goto L4d
            java.lang.String r0 = "task_id"
            r2.putString(r0, r6)     // Catch: java.lang.Exception -> La5
            if (r1 == 0) goto La1
            goto L50
        L4d:
            if (r1 == 0) goto La1
            goto L82
        L50:
            boolean r0 = r1.isCommerce     // Catch: java.lang.Exception -> La5
            if (r0 == 0) goto L82
            com.ss.android.ugc.aweme.shortvideo.NationalTask r6 = X.C702220RZp.LIZJ(r1)     // Catch: java.lang.Exception -> La5
            java.util.ArrayList r14 = new java.util.ArrayList     // Catch: java.lang.Exception -> La5
            r14.<init>()     // Catch: java.lang.Exception -> La5
            java.lang.String r0 = r1.getChallengeName()     // Catch: java.lang.Exception -> La5
            r14.add(r0)     // Catch: java.lang.Exception -> La5
            X.0RXo r0 = X.C701690RXo.LJ()     // Catch: java.lang.Exception -> La5
            X.0RWh r7 = new X.0RWh     // Catch: java.lang.Exception -> La5
            java.lang.String r8 = r6.getTaskId()     // Catch: java.lang.Exception -> La5
            java.lang.String r9 = r1.stickerId     // Catch: java.lang.Exception -> La5
            r10 = 0
            java.lang.String r12 = r1.mvId     // Catch: java.lang.Exception -> La5
            java.util.List r15 = r6.getMentionedUsers()     // Catch: java.lang.Exception -> La5
            java.util.List r16 = r6.getOptionalMaterials()     // Catch: java.lang.Exception -> La5
            r11 = r10
            r13 = r10
            r7.<init>(r8, r9, r10, r11, r12, r13, r14, r15, r16)     // Catch: java.lang.Exception -> La5
            r0.LJFF = r7     // Catch: java.lang.Exception -> La5
        L82:
            java.lang.String r6 = r1.dynamicRecordLynxChannel     // Catch: java.lang.Exception -> La5
            boolean r0 = android.text.TextUtils.isEmpty(r6)     // Catch: java.lang.Exception -> La5
            if (r0 != 0) goto L8f
            java.lang.String r0 = "dynamic_recorder_lynx_channel"
            r2.putString(r0, r6)     // Catch: java.lang.Exception -> La5
        L8f:
            java.lang.String r0 = r1.getStickerId()     // Catch: java.lang.Exception -> La5
            if (r0 == 0) goto La1
            java.lang.String r1 = r1.getStickerId()     // Catch: java.lang.Exception -> La5
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r4)     // Catch: java.lang.Exception -> La5
            X.C702060RYz.LIZJ(r3, r1, r2, r5, r0)     // Catch: java.lang.Exception -> La5
            goto Lb7
        La1:
            r5.trySetResult(r2)     // Catch: java.lang.Exception -> La5
            goto Lb7
        La5:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.sho.uti.avt"
            java.lang.String r2 = "lambda$fetchChallengeDetail$21"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r4)
            r5.LIZLLL(r4)
        Lb7:
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACallableS0S1210000_16.call$0(Y.ACallableS0S1210000_16):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x008a A[Catch: Exception -> 0x00a5, TryCatch #0 {Exception -> 0x00a5, blocks: (B:3:0x000e, B:5:0x0045, B:10:0x0050, B:12:0x0054, B:13:0x0082, B:15:0x008a, B:16:0x008f, B:18:0x0095, B:19:0x00a1), top: B:24:0x000e }] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0095 A[Catch: Exception -> 0x00a5, TryCatch #0 {Exception -> 0x00a5, blocks: (B:3:0x000e, B:5:0x0045, B:10:0x0050, B:12:0x0054, B:13:0x0082, B:15:0x008a, B:16:0x008f, B:18:0x0095, B:19:0x00a1), top: B:24:0x000e }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object call$1(Y.ACallableS0S1210000_16 r16) {
        /*
            r0 = r16
            java.lang.String r1 = r0.s0
            java.lang.Object r3 = r0.l1
            android.content.Context r3 = (android.content.Context) r3
            java.lang.Object r5 = r0.l2
            bolts.TaskCompletionSource r5 = (bolts.TaskCompletionSource) r5
            boolean r4 = r0.z3
            X.0U2g r0 = X.C2317371Fga.LIZLLL     // Catch: java.lang.Exception -> La5
            com.ss.android.ugc.aweme.shortvideo.AVChallenge r1 = r0.LJ(r1)     // Catch: java.lang.Exception -> La5
            X.C701580RXd.LIZ = r1     // Catch: java.lang.Exception -> La5
            java.lang.String r7 = com.ss.android.ugc.aweme.shortvideo.model.RecordScene.LIZ(r1)     // Catch: java.lang.Exception -> La5
            android.app.Application r6 = X.C2268221DjV.LIZIZ()     // Catch: java.lang.Exception -> La5
            java.lang.String r2 = "publish"
            r0 = 0
            android.content.SharedPreferences r0 = com.ss.android.ugc.aweme.keva.KevaSpAopHook.getSharedPreferences(r6, r2, r0)     // Catch: java.lang.Exception -> La5
            android.content.SharedPreferences$Editor r2 = r0.edit()     // Catch: java.lang.Exception -> La5
            java.lang.String r0 = "challenge"
            r2.putString(r0, r7)     // Catch: java.lang.Exception -> La5
            com.bytedance.common.utility.persistent.SharedPrefsEditorCompat.apply(r2)     // Catch: java.lang.Exception -> La5
            android.os.Bundle r2 = new android.os.Bundle     // Catch: java.lang.Exception -> La5
            r2.<init>()     // Catch: java.lang.Exception -> La5
            java.lang.String r0 = "extra_open_record_challenge"
            r2.putParcelable(r0, r1)     // Catch: java.lang.Exception -> La5
            java.lang.String r6 = X.C702220RZp.LIZLLL(r1)     // Catch: java.lang.Exception -> La5
            boolean r0 = android.text.TextUtils.isEmpty(r6)     // Catch: java.lang.Exception -> La5
            if (r0 != 0) goto L4d
            java.lang.String r0 = "task_id"
            r2.putString(r0, r6)     // Catch: java.lang.Exception -> La5
            if (r1 == 0) goto La1
            goto L50
        L4d:
            if (r1 == 0) goto La1
            goto L82
        L50:
            boolean r0 = r1.isCommerce     // Catch: java.lang.Exception -> La5
            if (r0 == 0) goto L82
            com.ss.android.ugc.aweme.shortvideo.NationalTask r6 = X.C702220RZp.LIZJ(r1)     // Catch: java.lang.Exception -> La5
            java.util.ArrayList r14 = new java.util.ArrayList     // Catch: java.lang.Exception -> La5
            r14.<init>()     // Catch: java.lang.Exception -> La5
            java.lang.String r0 = r1.getChallengeName()     // Catch: java.lang.Exception -> La5
            r14.add(r0)     // Catch: java.lang.Exception -> La5
            X.0RXo r0 = X.C701690RXo.LJ()     // Catch: java.lang.Exception -> La5
            X.0RWh r7 = new X.0RWh     // Catch: java.lang.Exception -> La5
            java.lang.String r8 = r6.getTaskId()     // Catch: java.lang.Exception -> La5
            java.lang.String r9 = r1.stickerId     // Catch: java.lang.Exception -> La5
            r10 = 0
            java.lang.String r12 = r1.mvId     // Catch: java.lang.Exception -> La5
            java.util.List r15 = r6.getMentionedUsers()     // Catch: java.lang.Exception -> La5
            java.util.List r16 = r6.getOptionalMaterials()     // Catch: java.lang.Exception -> La5
            r11 = r10
            r13 = r10
            r7.<init>(r8, r9, r10, r11, r12, r13, r14, r15, r16)     // Catch: java.lang.Exception -> La5
            r0.LJFF = r7     // Catch: java.lang.Exception -> La5
        L82:
            java.lang.String r6 = r1.dynamicRecordLynxChannel     // Catch: java.lang.Exception -> La5
            boolean r0 = android.text.TextUtils.isEmpty(r6)     // Catch: java.lang.Exception -> La5
            if (r0 != 0) goto L8f
            java.lang.String r0 = "dynamic_recorder_lynx_channel"
            r2.putString(r0, r6)     // Catch: java.lang.Exception -> La5
        L8f:
            java.lang.String r0 = r1.getStickerId()     // Catch: java.lang.Exception -> La5
            if (r0 == 0) goto La1
            java.lang.String r1 = r1.getStickerId()     // Catch: java.lang.Exception -> La5
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r4)     // Catch: java.lang.Exception -> La5
            X.C0RZ0.LIZJ(r3, r1, r2, r5, r0)     // Catch: java.lang.Exception -> La5
            goto Lb7
        La1:
            r5.trySetResult(r2)     // Catch: java.lang.Exception -> La5
            goto Lb7
        La5:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.sho.uti.sca3"
            java.lang.String r2 = "lam15cha4det14"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r4)
            r5.LIZLLL(r4)
        Lb7:
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACallableS0S1210000_16.call$1(Y.ACallableS0S1210000_16):java.lang.Object");
    }

    public ACallableS0S1210000_16(String str, Context context, TaskCompletionSource taskCompletionSource, boolean z, int i) {
        this.$t = i;
        this.s0 = str;
        this.l1 = context;
        this.l2 = taskCompletionSource;
        this.z3 = z;
    }
}
