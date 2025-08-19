package X;

import android.graphics.Bitmap;
import android.os.Looper;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.lighten.core.listener.BitmapSupplier;
import com.bytedance.lighten.core.listener.IBitmapFactory;
import com.bytedance.lighten.core.listener.ITransform;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.bean.FaceDetectResult;
import com.ss.android.ugc.aweme.utils.RelationLog;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0L0Q, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0L0Q implements ITransform {
    public final String LIZ;
    public final float LIZIZ;
    public final String LIZJ;

    @Override // com.bytedance.lighten.core.listener.ITransform
    public final String getKey() {
        return "relation_post_aweme_crop_by_face";
    }

    @Override // com.bytedance.lighten.core.listener.ITransform
    public final BitmapSupplier transform(Bitmap bitmap, IBitmapFactory iBitmapFactory) {
        Object objCreateFailure;
        List listEmptyList;
        Object objCreateFailure2;
        Object next;
        int i;
        Object obj = null;
        if (Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            EnsureManager.ensureNotReachHere("transform called in main thread!");
            return null;
        }
        if (bitmap == null || iBitmapFactory == null) {
            return null;
        }
        boolean z = true;
        if (SettingsManager.getInstance().getBooleanValue("relation_post_aweme_layout_face_detect_switch", true)) {
            try {
                objCreateFailure = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).imageService().scanPictureFaceDetect(bitmap, this.LIZ, this.LIZJ);
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.rec7.co.ut.rel19", "tra2", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                RelationLog.i("RelationPostAwemeCropByFaceTransform", "transform: detect fail, throwable=" + thM1869exceptionOrNullimpl);
            }
            List listEmptyList2 = CollectionsKt__CollectionsKt.emptyList();
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = listEmptyList2;
            }
            listEmptyList = (List) objCreateFailure;
        } else {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        try {
            if (listEmptyList.isEmpty()) {
                float f = this.LIZIZ;
                int iMin = Math.min(bitmap.getWidth(), bitmap.getHeight());
                float f2 = iMin;
                float fMax = Math.max(bitmap.getWidth(), bitmap.getHeight());
                if (f2 >= fMax * f) {
                    objCreateFailure2 = iBitmapFactory.createBitmap(bitmap);
                    Intrinsics.checkNotNullExpressionValue(objCreateFailure2, "createBitmap(...)");
                } else {
                    if (bitmap.getHeight() <= bitmap.getWidth()) {
                        z = false;
                    }
                    int iAbs = (int) (Math.abs(fMax - (f2 / f)) / 2);
                    if (z) {
                        i = 0;
                    } else {
                        i = iAbs;
                        iAbs = 0;
                    }
                    objCreateFailure2 = iBitmapFactory.createBitmap(bitmap, i, iAbs, iMin, iMin);
                    Intrinsics.checkNotNullExpressionValue(objCreateFailure2, "createBitmap(...)");
                }
            } else {
                Iterator it = listEmptyList.iterator();
                if (!it.hasNext()) {
                    next = null;
                } else {
                    next = it.next();
                    if (it.hasNext()) {
                        float score = ((FaceDetectResult) next).getScore();
                        do {
                            Object next2 = it.next();
                            float score2 = ((FaceDetectResult) next2).getScore();
                            if (Float.compare(score, score2) < 0) {
                                next = next2;
                                score = score2;
                            }
                        } while (it.hasNext());
                    }
                }
                FaceDetectResult faceDetectResult = (FaceDetectResult) next;
                if (faceDetectResult == null) {
                    return null;
                }
                objCreateFailure2 = LIZ(bitmap, iBitmapFactory, faceDetectResult);
            }
            Result.m1866constructorimpl(objCreateFailure2);
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.rec7.co.ut.rel19", "tra2", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure2 = ResultKt.createFailure(th2);
            Result.m1866constructorimpl(objCreateFailure2);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure2)) {
            obj = objCreateFailure2;
        }
        return (BitmapSupplier) obj;
    }

    public C0L0Q(String str, float f, String str2) {
        this.LIZ = str;
        this.LIZIZ = f;
        this.LIZJ = str2;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x00bb A[PHI: r9
      0x00bb: PHI (r9v3 int) = (r9v1 int), (r9v2 int), (r9v5 int), (r9v5 int) binds: [B:25:0x00bf, B:22:0x00ba, B:10:0x0091, B:17:0x00a8] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.bytedance.lighten.core.listener.BitmapSupplier LIZ(android.graphics.Bitmap r14, com.bytedance.lighten.core.listener.IBitmapFactory r15, com.ss.android.ugc.aweme.services.bean.FaceDetectResult r16) {
        /*
            r13 = this;
            r8 = r14
            int r1 = r8.getWidth()
            int r0 = r8.getHeight()
            int r11 = java.lang.Math.min(r1, r0)
            int r1 = r8.getWidth()
            int r0 = r8.getHeight()
            int r5 = java.lang.Math.max(r1, r0)
            float r2 = (float) r11
            float r0 = (float) r5
            float r1 = r13.LIZIZ
            float r0 = r0 * r1
            int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            java.lang.String r4 = "createBitmap(...)"
            r7 = r15
            if (r0 < 0) goto L2d
            com.bytedance.lighten.core.listener.BitmapSupplier r0 = r7.createBitmap(r8)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r4)
            return r0
        L2d:
            float r2 = r2 / r1
            int r12 = (int) r2
            android.graphics.RectF r0 = r16.getRect()
            float r6 = r0.left
            android.graphics.RectF r0 = r16.getRect()
            float r0 = r0.right
            float r6 = r6 + r0
            int r0 = r8.getWidth()
            float r0 = (float) r0
            float r6 = r6 * r0
            r0 = 2
            float r1 = (float) r0
            float r6 = r6 / r1
            android.graphics.RectF r0 = r16.getRect()
            float r3 = r0.top
            android.graphics.RectF r0 = r16.getRect()
            float r0 = r0.bottom
            float r3 = r3 + r0
            int r0 = r8.getHeight()
            float r0 = (float) r0
            float r3 = r3 * r0
            float r3 = r3 / r1
            kotlin.Pair r2 = new kotlin.Pair
            int r0 = (int) r6
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            int r0 = (int) r3
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r2.<init>(r1, r0)
            java.lang.Object r0 = r2.getFirst()
            java.lang.Number r0 = (java.lang.Number) r0
            int r9 = r0.intValue()
            java.lang.Object r0 = r2.getSecond()
            java.lang.Number r0 = (java.lang.Number) r0
            int r10 = r0.intValue()
            kotlin.ranges.IntRange r6 = new kotlin.ranges.IntRange
            int r3 = r12 / 2
            int r0 = r5 - r3
            r6.<init>(r3, r0)
            int r1 = r8.getHeight()
            int r0 = r8.getWidth()
            if (r1 <= r0) goto Lad
            r2 = 1
        L90:
            r9 = 0
            if (r2 == 0) goto Lbb
            int r1 = r6.getFirst()
            int r0 = r6.getLast()
            if (r10 > r0) goto La8
            if (r1 > r10) goto La8
            int r10 = r10 - r3
        La0:
            com.bytedance.lighten.core.listener.BitmapSupplier r0 = r7.createBitmap(r8, r9, r10, r11, r12)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r4)
            return r0
        La8:
            if (r10 < r3) goto Lbb
            int r5 = r5 - r12
            r10 = r5
            goto La0
        Lad:
            r2 = 0
            int r1 = r6.getFirst()
            int r0 = r6.getLast()
            if (r9 > r0) goto Lbd
            if (r1 > r9) goto Lbd
            int r9 = r9 - r3
        Lbb:
            r10 = 0
            goto La0
        Lbd:
            if (r9 < r3) goto L90
            int r9 = r5 - r12
            goto Lbb
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0L0Q.LIZ(android.graphics.Bitmap, com.bytedance.lighten.core.listener.IBitmapFactory, com.ss.android.ugc.aweme.services.bean.FaceDetectResult):com.bytedance.lighten.core.listener.BitmapSupplier");
    }
}
