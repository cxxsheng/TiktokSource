package X;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import com.GlobalProxyLancet;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateList;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.tools.utils.FileUtils;
import com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener;
import com.ss.ugc.effectplatform.model.ExceptionResult;
import java.io.File;
import java.util.List;
import kotlin.Result;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;

/* renamed from: X.0LCM, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0LCM {
    public static final List<String> LIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"7124180188295858178", "7165766811928004609", "6967641650940086274", "7008806636772919298", "7108363427629778946", "6907550512367864584", "7038856781140854785", "6948448264500807720", "7143493631726913537", "7290934566985026360"});

    public static String LIZ() {
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(100, 100, Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
        Canvas canvas = new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
        Paint paint = new Paint();
        paint.setColor(0);
        float f = 100;
        canvas.drawRect(0.0f, 0.0f, f, f, paint);
        String strLJ = C2268221DjV.LIZ().LIZ().getFileProvider().LJ("annual_user_avatar");
        if (!FileUtils.LIZJ(strLJ)) {
            new File(strLJ).mkdirs();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(strLJ);
        sb.append(System.nanoTime());
        sb.append("_transparent.png");
        String strRelease = StringBuilderCache.release(sb);
        C540660L2f.LJII(100, Bitmap.CompressFormat.PNG, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, FileUtils.LJII(strRelease, true));
        return strRelease;
    }

    public static Object LIZIZ(List list, Continuation continuation) {
        final CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).pixelPlasticService().fetchPixelPlasticModel(list, false, null, new IEffectPlatformBaseListener<Object>() { // from class: X.0LCP
            @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
            public final void onSuccess(Object response) {
                Integer numValueOf;
                CKGenericTemplateList cKGenericTemplateList;
                CKGenericTemplateModel cKGenericTemplateModel;
                CKGenericTemplateList cKGenericTemplateList2;
                List<CKGenericTemplateModel> template_list;
                Intrinsics.checkNotNullParameter(response, "response");
                C761090Tma c761090Tma = C761090Tma.LIZJ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("fetchPixelPlasticModel onSuccess: ");
                boolean z = response instanceof CKGenericTemplateList;
                if (z && (cKGenericTemplateList2 = (CKGenericTemplateList) response) != null && (template_list = cKGenericTemplateList2.getTemplate_list()) != null) {
                    numValueOf = Integer.valueOf(template_list.size());
                } else {
                    numValueOf = null;
                }
                sb.append(numValueOf);
                c761090Tma.LJIIJ(StringBuilderCache.release(sb));
                if (z && (cKGenericTemplateList = (CKGenericTemplateList) response) != null) {
                    CancellableContinuation<CKGenericTemplateModel> cancellableContinuation = cancellableContinuationImpl;
                    List<CKGenericTemplateModel> template_list2 = cKGenericTemplateList.getTemplate_list();
                    if (template_list2 != null && (cKGenericTemplateModel = template_list2.get(0)) != null && cancellableContinuation.isActive() && !cancellableContinuation.isCancelled() && !cancellableContinuation.isCompleted()) {
                        Result.m1866constructorimpl(cKGenericTemplateModel);
                        cancellableContinuation.resumeWith(cKGenericTemplateModel);
                    }
                }
                if (cancellableContinuationImpl.isActive() && !cancellableContinuationImpl.isCancelled() && !cancellableContinuationImpl.isCompleted()) {
                    CancellableContinuation<CKGenericTemplateModel> cancellableContinuation2 = cancellableContinuationImpl;
                    Result.m1866constructorimpl(null);
                    cancellableContinuation2.resumeWith(null);
                }
            }

            @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
            public final void onFail(Object obj, ExceptionResult exception) {
                Intrinsics.checkNotNullParameter(exception, "exception");
                C761090Tma c761090Tma = C761090Tma.LIZJ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("fetchPixelPlasticModel onFail: ");
                sb.append(exception);
                c761090Tma.LJ(StringBuilderCache.release(sb));
                if (cancellableContinuationImpl.isActive() && !cancellableContinuationImpl.isCancelled() && !cancellableContinuationImpl.isCompleted()) {
                    CancellableContinuation<CKGenericTemplateModel> cancellableContinuation = cancellableContinuationImpl;
                    Result.m1866constructorimpl(null);
                    cancellableContinuation.resumeWith(null);
                }
            }
        });
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x00c6, code lost:
    
        if (r4 == null) goto L35;
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0037 A[PHI: r1
      0x0037: PHI (r1v29 java.lang.Object) = (r1v25 java.lang.Object), (r1v0 java.lang.Object) binds: [B:87:0x0319, B:13:0x0034] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x01e8  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x01ed A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x01ee  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0212  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0316  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x031b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x031c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZJ(android.app.Activity r32, com.ss.ugc.aweme.EditorComposer r33, com.ss.android.ugc.aweme.services.composer.common.BizDataSchemaCompat r34, kotlin.coroutines.Continuation r35) {
        /*
            Method dump skipped, instructions count: 874
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0LCM.LIZJ(android.app.Activity, com.ss.ugc.aweme.EditorComposer, com.ss.android.ugc.aweme.services.composer.common.BizDataSchemaCompat, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
