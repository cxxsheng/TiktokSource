package Y;

import X.C1729970v0i;
import X.C525130Kbs;
import X.C526780KeX;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.sdk.chat.media.EncryptUrlModel;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ImResCacheModel;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import org.json.JSONObject;

/* loaded from: classes5.dex */
public class ACallableS0S1201000_12 implements Callable {
    public final int $t;
    public int i3;
    public Object l1;
    public Object l2;
    public String s0;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            case 2:
                return call$2(this);
            default:
                return null;
        }
    }

    public static final Object call$0(ACallableS0S1201000_12 aCallableS0S1201000_12) {
        ((C526780KeX) aCallableS0S1201000_12.l1).sendEvent(aCallableS0S1201000_12.s0, (JSONObject) aCallableS0S1201000_12.l2, aCallableS0S1201000_12.i3);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0041 A[Catch: all -> 0x0045, TRY_LEAVE, TryCatch #0 {all -> 0x0045, blocks: (B:3:0x000d, B:5:0x0013, B:7:0x0038, B:8:0x003b, B:9:0x0041), top: B:17:0x000d }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object call$1(Y.ACallableS0S1201000_12 r7) {
        /*
            java.lang.String r6 = r7.s0
            java.lang.Object r4 = r7.l1
            com.ss.android.ugc.aweme.poi.bridge.xbridge.XPoiGetPresetDataMethod r4 = (com.ss.android.ugc.aweme.poi.bridge.xbridge.XPoiGetPresetDataMethod) r4
            int r3 = r7.i3
            java.lang.Object r2 = r7.l2
            bolts.TaskCompletionSource r2 = (bolts.TaskCompletionSource) r2
            r5 = 0
            boolean r0 = X.C931360aEd.LIZLLL(r6)     // Catch: java.lang.Throwable -> L45
            if (r0 == 0) goto L41
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L45
            r1.<init>()     // Catch: java.lang.Throwable -> L45
            java.lang.String r0 = r4.d     // Catch: java.lang.Throwable -> L45
            java.lang.String r0 = com.ss.android.ugc.aweme.poi.bridge.helper.PoiImageDownloadHelper.LIZLLL(r0)     // Catch: java.lang.Throwable -> L45
            r1.append(r0)     // Catch: java.lang.Throwable -> L45
            java.lang.String r0 = java.io.File.separator     // Catch: java.lang.Throwable -> L45
            r1.append(r0)     // Catch: java.lang.Throwable -> L45
            r1.append(r3)     // Catch: java.lang.Throwable -> L45
            java.lang.String r0 = ".png"
            r1.append(r0)     // Catch: java.lang.Throwable -> L45
            java.lang.String r1 = r1.toString()     // Catch: java.lang.Throwable -> L45
            boolean r0 = com.ss.android.ugc.tools.utils.FileUtils.LJFF(r6, r1)     // Catch: java.lang.Throwable -> L45
            if (r0 == 0) goto L41
            r2.LIZJ(r1)     // Catch: java.lang.Throwable -> L45
        L3b:
            kotlin.Unit r2 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L45
            kotlin.Result.m1866constructorimpl(r2)     // Catch: java.lang.Throwable -> L45
            goto L58
        L41:
            r2.trySetResult(r5)     // Catch: java.lang.Throwable -> L45
            goto L3b
        L45:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Throwable"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.p.br.xb.XPoiGetPresetDataMethod$getCopyImageTasks$1$1"
            java.lang.String r0 = "call-xLWZpok"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            java.lang.Object r2 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r2)
        L58:
            java.lang.Object r1 = r7.l2
            bolts.TaskCompletionSource r1 = (bolts.TaskCompletionSource) r1
            java.lang.Throwable r0 = kotlin.Result.m1869exceptionOrNullimpl(r2)
            if (r0 == 0) goto L68
            r1.trySetResult(r5)
            com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper.logException(r0)
        L68:
            kotlin.Result r0 = kotlin.Result.m1865boximpl(r2)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACallableS0S1201000_12.call$1(Y.ACallableS0S1201000_12):java.lang.Object");
    }

    public static final Object call$2(ACallableS0S1201000_12 aCallableS0S1201000_12) throws Throwable {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("saveToDB originPath = ");
        sb.append(aCallableS0S1201000_12.s0);
        sb.append(", encryptUrlModel = ");
        sb.append((UrlModel) aCallableS0S1201000_12.l1);
        IMLog.i("ImResCacheManager-im-media", StringBuilderCache.release(sb));
        ConcurrentHashMap<String, ImResCacheModel> concurrentHashMap = C525130Kbs.LIZ;
        String strLIZIZ = C525130Kbs.LIZIZ((Boolean) aCallableS0S1201000_12.l2, aCallableS0S1201000_12.s0);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("saveToDB with sendRaw value is ");
        sb2.append((Boolean) aCallableS0S1201000_12.l2);
        sb2.append(" md5 ");
        sb2.append(strLIZIZ);
        IMLog.i("ImResCacheManager-im-media", StringBuilderCache.release(sb2));
        if (strLIZIZ != null && strLIZIZ.length() != 0) {
            ImResCacheModel imResCacheModel = new ImResCacheModel();
            imResCacheModel.setMd5(strLIZIZ);
            imResCacheModel.setType(Integer.valueOf(aCallableS0S1201000_12.i3));
            UrlModel urlModel = (UrlModel) aCallableS0S1201000_12.l1;
            if (urlModel instanceof EncryptUrlModel) {
                imResCacheModel.setEncryptUrlModel((EncryptUrlModel) urlModel);
            } else {
                imResCacheModel.setUrlModel(urlModel);
            }
            C525130Kbs.LIZLLL(strLIZIZ, imResCacheModel, aCallableS0S1201000_12.i3);
            C1729970v0i.LJ(imResCacheModel);
        }
        return Unit.INSTANCE;
    }

    public ACallableS0S1201000_12(C526780KeX c526780KeX, JSONObject jSONObject, int i) {
        this.$t = i;
        this.l1 = c526780KeX;
        this.s0 = "notification";
        this.l2 = jSONObject;
        this.i3 = 3;
    }

    public ACallableS0S1201000_12(int i, Object obj, Object obj2, String str, int i2) {
        this.$t = i2;
        this.s0 = str;
        this.l1 = obj;
        this.l2 = obj2;
        this.i3 = i;
    }
}
