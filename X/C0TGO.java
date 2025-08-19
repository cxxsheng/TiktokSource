package X;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.edit.multiedit.data.MultiEditVideoRecordData;
import com.ss.android.ugc.aweme.shortvideo.edit.multiedit.data.MultiEditVideoStatusRecordData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackDataReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.payment.PaymentSettingPageRouter$getPermissionInfo$1;
import com.ss.android.ugc.aweme.shortvideo.payment.model.AuthorSettingData;
import com.ss.android.ugc.aweme.shortvideo.payment.model.PaymentChargePermissionResponse;
import com.ss.android.ugc.aweme.shortvideo.payment.util.PaymentEntranceShowUtils;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;

/* renamed from: X.0TGO, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TGO {
    public static final /* synthetic */ int LJFF = 0;
    public final Context LIZ;
    public boolean LIZIZ;
    public PaymentChargePermissionResponse LIZJ;
    public AuthorSettingData LIZLLL;
    public final C0TF3 LJ;

    public C0TGO(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
        this.LJ = new C0TF3("PaymentPageRouter");
    }

    public static long LIZIZ(BaseShortVideoContext baseShortVideoContext) {
        InfiniPackData infiniPackData;
        int iLIZJ;
        MultiEditVideoRecordData multiEditVideoRecordData;
        if (baseShortVideoContext instanceof VideoPublishEditModel) {
            VideoPublishEditModel videoPublishEditModel = (VideoPublishEditModel) baseShortVideoContext;
            MultiEditVideoStatusRecordData multiEditVideoStatusRecordData = videoPublishEditModel.multiEditVideoRecordData;
            if (multiEditVideoStatusRecordData != null && (multiEditVideoRecordData = multiEditVideoStatusRecordData.curMultiEditVideoRecordData) != null) {
                return multiEditVideoRecordData.endTime;
            }
            iLIZJ = videoPublishEditModel.getVideoLength();
        } else if ((baseShortVideoContext instanceof CreationData) && (infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) ((CreationData) baseShortVideoContext).getEditorData().getPackData())) != null) {
            iLIZJ = InfiniPackDataReviewerExtKt.LIZJ(infiniPackData);
        } else {
            return 0L;
        }
        return iLIZJ;
    }

    public final void LIZ(BaseShortVideoContext model, HashMap<String, String> mobParams) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(mobParams, "mobParams");
        if (!this.LIZIZ) {
            this.LIZIZ = true;
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "PaymentSettingPageRouter_checkoutOpenPayment");
            transmitHandler.postDelayed(new Runnable() { // from class: X.0TGP
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LIZIZ = false;
                }
            }, 5000L);
            boolean zLIZJ = PaymentEntranceShowUtils.LIZJ();
            C0TF3 c0tf3 = this.LJ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getPermissionInfo videoType =");
            sb.append(zLIZJ ? 1 : 0);
            c0tf3.LIZJ(StringBuilderCache.release(sb));
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new PaymentSettingPageRouter$getPermissionInfo$1(zLIZJ ? 1 : 0, this, model, mobParams, null), 3, null);
            return;
        }
        PaymentChargePermissionResponse paymentChargePermissionResponse = this.LIZJ;
        if (paymentChargePermissionResponse == null) {
            return;
        }
        LIZJ(model, this.LIZLLL, paymentChargePermissionResponse, mobParams);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(25:5|(26:7|(1:9)|10|(1:73)(1:14)|15|(1:(1:20))(1:(0)(1:72))|(21:66|(0)(2:37|(2:39|(1:49))(0))|50|(1:52)(1:65)|53|(17:62|(0)|61|156|76|77|(2:84|(1:86)(1:87))(1:83)|157|88|93|(8:95|(1:97)|98|(1:131)(1:102)|103|(1:154)|105|(1:(1:130)(1:112)))(2:132|(9:134|(1:138)|139|(1:141)(1:153)|(1:149)|150|(0)|105|(2:107|(2:110|130)(0))(0))(2:155|(0)(0)))|113|(2:115|(2:117|(1:119)(1:129))(2:126|(0)(0)))(0)|120|(1:122)(1:125)|123|124)(1:57)|58|(1:60)|61|156|76|77|(5:79|84|(0)(0)|157|88)(0)|93|(0)(0)|113|(0)(0)|120|(0)(0)|123|124)(1:26)|27|(0)(0)|50|(0)(0)|53|(3:55|62|(2:58|(0)))(0)|61|156|76|77|(0)(0)|93|(0)(0)|113|(0)(0)|120|(0)(0)|123|124)(1:74)|75|10|(2:12|73)(0)|15|(0)(0)|(3:22|66|(0)(2:27|(3:29|37|(0)(0))(0)))(0)|50|(0)(0)|53|(0)(0)|61|156|76|77|(0)(0)|93|(0)(0)|113|(0)(0)|120|(0)(0)|123|124) */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x0103, code lost:
    
        r11 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x0104, code lost:
    
        r9 = "";
     */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0142 A[PHI: r2 r28 r36
      0x0142: PHI (r2v13 java.lang.String) = (r2v4 java.lang.String), (r2v16 java.lang.String), (r2v16 java.lang.String) binds: [B:155:0x0231, B:106:0x013a, B:108:0x0140] A[DONT_GENERATE, DONT_INLINE]
      0x0142: PHI (r28v5 java.lang.String) = (r28v0 java.lang.String), (r28v7 java.lang.String), (r28v7 java.lang.String) binds: [B:155:0x0231, B:106:0x013a, B:108:0x0140] A[DONT_GENERATE, DONT_INLINE]
      0x0142: PHI (r36v2 java.lang.String) = (r36v0 java.lang.String), (r36v4 java.lang.String), (r36v4 java.lang.String) binds: [B:155:0x0231, B:106:0x013a, B:108:0x0140] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0158 A[PHI: r10
      0x0158: PHI (r10v6 boolean) = (r10v3 boolean), (r10v7 boolean) binds: [B:127:0x01b3, B:116:0x0156] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:122:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x01af  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x01b2  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x01b6 A[PHI: r10
      0x01b6: PHI (r10v4 boolean) = (r10v3 boolean), (r10v6 boolean) binds: [B:127:0x01b3, B:118:0x015a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:130:0x01bd  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x01c7  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x022d A[PHI: r0 r2 r8 r28
      0x022d: PHI (r0v30 long) = (r0v27 long), (r0v43 long) binds: [B:151:0x0226, B:104:0x0134] A[DONT_GENERATE, DONT_INLINE]
      0x022d: PHI (r2v12 java.lang.String) = (r2v11 java.lang.String), (r2v4 java.lang.String) binds: [B:151:0x0226, B:104:0x0134] A[DONT_GENERATE, DONT_INLINE]
      0x022d: PHI (r8v5 java.lang.String) = (r8v4 java.lang.String), (r8v13 java.lang.String) binds: [B:151:0x0226, B:104:0x0134] A[DONT_GENERATE, DONT_INLINE]
      0x022d: PHI (r28v4 java.lang.String) = (r28v2 java.lang.String), (r28v9 java.lang.String) binds: [B:151:0x0226, B:104:0x0134] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006b A[PHI: r2
      0x006b: PHI (r2v2 java.lang.String) = 
      (r2v1 java.lang.String)
      (r2v18 java.lang.String)
      (r2v18 java.lang.String)
      (r2v18 java.lang.String)
      (r2v18 java.lang.String)
      (r2v18 java.lang.String)
     binds: [B:67:0x00b2, B:28:0x0057, B:30:0x005b, B:32:0x0061, B:34:0x0065, B:36:0x0069] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x006f A[PHI: r2 r15
      0x006f: PHI (r2v17 java.lang.String) = (r2v2 java.lang.String), (r2v18 java.lang.String) binds: [B:38:0x006d, B:36:0x0069] A[DONT_GENERATE, DONT_INLINE]
      0x006f: PHI (r15v3 java.lang.String) = (r15v0 java.lang.String), (r15v4 java.lang.String) binds: [B:38:0x006d, B:36:0x0069] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0085 A[PHI: r2 r15
      0x0085: PHI (r2v3 java.lang.String) = 
      (r2v2 java.lang.String)
      (r2v17 java.lang.String)
      (r2v17 java.lang.String)
      (r2v17 java.lang.String)
      (r2v17 java.lang.String)
      (r2v17 java.lang.String)
     binds: [B:38:0x006d, B:40:0x0071, B:42:0x0075, B:44:0x007b, B:46:0x007f, B:48:0x0083] A[DONT_GENERATE, DONT_INLINE]
      0x0085: PHI (r15v1 java.lang.String) = 
      (r15v0 java.lang.String)
      (r15v3 java.lang.String)
      (r15v3 java.lang.String)
      (r15v3 java.lang.String)
      (r15v3 java.lang.String)
      (r15v3 java.lang.String)
     binds: [B:38:0x006d, B:40:0x0071, B:42:0x0075, B:44:0x007b, B:46:0x007f, B:48:0x0083] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00f3 A[Catch: all -> 0x0103, TryCatch #0 {all -> 0x0103, blocks: (B:76:0x00d7, B:83:0x00e7, B:86:0x00f3), top: B:156:0x00d7 }] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x011e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL(com.ss.android.ugc.aweme.shortvideo.publish.pageparams.reeditmedia.PaymentReeditData r48, com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext r49, java.util.HashMap<java.lang.String, java.lang.String> r50) {
        /*
            Method dump skipped, instructions count: 565
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0TGO.LIZLLL(com.ss.android.ugc.aweme.shortvideo.publish.pageparams.reeditmedia.PaymentReeditData, com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext, java.util.HashMap):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:115:0x0238 A[Catch: all -> 0x024c, TryCatch #1 {all -> 0x024c, blocks: (B:115:0x0238, B:117:0x023e, B:102:0x0212, B:104:0x0218, B:106:0x021e, B:108:0x0222, B:109:0x0226, B:112:0x0231), top: B:279:0x0212 }] */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0244  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0263  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x027f  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x028b A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:148:0x02b9  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x02ce  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x02e6 A[PHI: r4 r19 r28
      0x02e6: PHI (r4v15 long) = (r4v12 long), (r4v17 long) binds: [B:253:0x044e, B:164:0x02e4] A[DONT_GENERATE, DONT_INLINE]
      0x02e6: PHI (r19v9 java.lang.String) = (r19v5 java.lang.String), (r19v4 java.lang.String) binds: [B:253:0x044e, B:164:0x02e4] A[DONT_GENERATE, DONT_INLINE]
      0x02e6: PHI (r28v5 java.lang.String) = (r28v2 java.lang.String), (r28v7 java.lang.String) binds: [B:253:0x044e, B:164:0x02e4] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:167:0x02e9  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x02f6 A[PHI: r8
      0x02f6: PHI (r8v3 boolean) = (r8v1 boolean), (r8v4 boolean) binds: [B:232:0x03e6, B:170:0x02f4] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:174:0x02ff  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x030b  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x031c  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x0323  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x032b  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x0337  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x035b  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x036d  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x03b7  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x03ba  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x03d0  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x03d2  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x03d6  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x03da  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x03dd  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x03e5  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x03f1  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x045c  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x0483  */
    /* JADX WARN: Removed duplicated region for block: B:269:0x0487  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x048d A[PHI: r26
      0x048d: PHI (r26v2 long) = (r26v0 long), (r26v3 long), (r26v3 long), (r26v3 long) binds: [B:270:0x0489, B:144:0x02ad, B:141:0x02a5, B:142:0x02a7] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:273:0x0491  */
    /* JADX WARN: Removed duplicated region for block: B:276:0x0497 A[PHI: r20
      0x0497: PHI (r20v1 java.lang.String) = (r20v0 java.lang.String), (r20v3 java.lang.String) binds: [B:274:0x0493, B:130:0x027d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0169  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext r48, com.ss.android.ugc.aweme.shortvideo.payment.model.AuthorSettingData r49, com.ss.android.ugc.aweme.shortvideo.payment.model.PaymentChargePermissionResponse r50, final java.util.HashMap r51) {
        /*
            Method dump skipped, instructions count: 1179
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0TGO.LIZJ(com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext, com.ss.android.ugc.aweme.shortvideo.payment.model.AuthorSettingData, com.ss.android.ugc.aweme.shortvideo.payment.model.PaymentChargePermissionResponse, java.util.HashMap):void");
    }
}
