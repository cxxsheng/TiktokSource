package X;

import android.content.Context;
import android.content.res.Configuration;
import android.net.Uri;
import com.bytedance.android.anniex.base.depend.AnnieXRuntime;
import com.bytedance.ies.bullet.base.core.common.PadAdapterStyle;
import com.bytedance.ies.bullet.base.utils.logger.HybridLogger;
import com.bytedance.ies.bullet.core.common.Scenes;
import com.bytedance.ies.bullet.core.device.BulletDeviceUtils;
import com.bytedance.ies.bullet.core.device.UIUtils;
import com.bytedance.ies.bullet.service.base.BulletLogger;
import com.bytedance.ies.bullet.service.base.IConditionCallKt;
import com.bytedance.ies.bullet.service.base.IMonitorReportService;
import com.bytedance.ies.bullet.service.base.MonitorConfig;
import com.bytedance.ies.bullet.service.base.api.LogLevel;
import com.bytedance.ies.bullet.service.base.impl.ServiceCenter;
import com.bytedance.ies.bullet.service.base.settings.CommonConfig;
import com.bytedance.ies.bullet.service.base.settings.IBulletSettingsService;
import com.bytedance.ies.bullet.service.base.standard.StandardServiceManager;
import com.bytedance.ies.bullet.service.monitor.MonitorReportService;
import com.bytedance.ies.bullet.service.schema.ISchemaData;
import com.bytedance.ies.bullet.service.schema.SchemaModelUnion;
import com.bytedance.ies.bullet.service.sdk.param.BooleanParam;
import com.bytedance.ies.bullet.service.sdk.param.DoubleParam;
import com.bytedance.ies.bullet.service.sdk.param.StringParam;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0pwA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1534950pwA {
    public static Integer LIZ;
    public static Integer LIZIZ;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0304 A[PHI: r2 r9
      0x0304: PHI (r2v57 ??) = (r2v84 ??), (r2v59 ??) binds: [B:166:0x043b, B:117:0x02f8] A[DONT_GENERATE, DONT_INLINE]
      0x0304: PHI (r9v26 java.lang.Double) = (r9v1 java.lang.Double), (r9v29 java.lang.Double) binds: [B:166:0x043b, B:117:0x02f8] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0308  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0317  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0326  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0335  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0344  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x039c  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x043f A[PHI: r2 r9
      0x043f: PHI (r2v44 java.lang.Double) = (r2v95 java.lang.Double), (r2v96 java.lang.Double) binds: [B:166:0x043b, B:119:0x0306] A[DONT_GENERATE, DONT_INLINE]
      0x043f: PHI (r9v2 java.lang.Double) = (r9v1 java.lang.Double), (r9v26 java.lang.Double) binds: [B:166:0x043b, B:119:0x0306] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0069 A[PHI: r8 r9
      0x0069: PHI (r8v46 java.lang.Double) = (r8v31 java.lang.Double), (r8v49 java.lang.Double) binds: [B:64:0x0190, B:15:0x005d] A[DONT_GENERATE, DONT_INLINE]
      0x0069: PHI (r9v48 ??) = (r9v51 ??), (r9v50 ??) binds: [B:64:0x0190, B:15:0x005d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0444 A[PHI: r2 r9 r14
      0x0444: PHI (r2v45 java.lang.Double) = (r2v93 java.lang.Double), (r2v94 java.lang.Double) binds: [B:169:0x0440, B:122:0x0315] A[DONT_GENERATE, DONT_INLINE]
      0x0444: PHI (r9v3 java.lang.Double) = (r9v2 java.lang.Double), (r9v25 java.lang.Double) binds: [B:169:0x0440, B:122:0x0315] A[DONT_GENERATE, DONT_INLINE]
      0x0444: PHI (r14v28 ??) = (r14v27 ??), (r14v41 ??) binds: [B:169:0x0440, B:122:0x0315] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0449 A[PHI: r2 r8 r9 r14
      0x0449: PHI (r2v46 java.lang.Double) = (r2v91 java.lang.Double), (r2v92 java.lang.Double) binds: [B:172:0x0445, B:125:0x0324] A[DONT_GENERATE, DONT_INLINE]
      0x0449: PHI (r8v15 java.lang.Double) = (r8v14 java.lang.Double), (r8v25 java.lang.Double) binds: [B:172:0x0445, B:125:0x0324] A[DONT_GENERATE, DONT_INLINE]
      0x0449: PHI (r9v4 java.lang.Double) = (r9v3 java.lang.Double), (r9v24 java.lang.Double) binds: [B:172:0x0445, B:125:0x0324] A[DONT_GENERATE, DONT_INLINE]
      0x0449: PHI (r14v29 ??) = (r14v28 ??), (r14v40 ??) binds: [B:172:0x0445, B:125:0x0324] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:177:0x044e A[PHI: r4 r8 r9 r14
      0x044e: PHI (r4v16 java.lang.Object) = (r4v15 java.lang.Object), (r4v29 java.lang.Object) binds: [B:175:0x044a, B:128:0x0333] A[DONT_GENERATE, DONT_INLINE]
      0x044e: PHI (r8v16 java.lang.Double) = (r8v15 java.lang.Double), (r8v24 java.lang.Double) binds: [B:175:0x044a, B:128:0x0333] A[DONT_GENERATE, DONT_INLINE]
      0x044e: PHI (r9v5 java.lang.Double) = (r9v4 java.lang.Double), (r9v23 java.lang.Double) binds: [B:175:0x044a, B:128:0x0333] A[DONT_GENERATE, DONT_INLINE]
      0x044e: PHI (r14v30 ??) = (r14v29 ??), (r14v39 ??) binds: [B:175:0x044a, B:128:0x0333] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0453 A[PHI: r3 r4 r8 r9 r14
      0x0453: PHI (r3v16 java.lang.Double) = (r3v15 java.lang.Double), (r3v24 java.lang.Double), (r3v24 java.lang.Double) binds: [B:178:0x044f, B:131:0x0342, B:136:0x0359] A[DONT_GENERATE, DONT_INLINE]
      0x0453: PHI (r4v17 java.lang.Object) = (r4v16 java.lang.Object), (r4v28 java.lang.Object), (r4v28 java.lang.Object) binds: [B:178:0x044f, B:131:0x0342, B:136:0x0359] A[DONT_GENERATE, DONT_INLINE]
      0x0453: PHI (r8v17 java.lang.Double) = (r8v16 java.lang.Double), (r8v23 java.lang.Double), (r8v23 java.lang.Double) binds: [B:178:0x044f, B:131:0x0342, B:136:0x0359] A[DONT_GENERATE, DONT_INLINE]
      0x0453: PHI (r9v6 java.lang.Double) = (r9v5 java.lang.Double), (r9v22 java.lang.Double), (r9v22 java.lang.Double) binds: [B:178:0x044f, B:131:0x0342, B:136:0x0359] A[DONT_GENERATE, DONT_INLINE]
      0x0453: PHI (r14v31 ??) = (r14v30 ??), (r14v38 ??), (r14v38 ??) binds: [B:178:0x044f, B:131:0x0342, B:136:0x0359] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0459 A[PHI: r3 r4 r8 r9 r14 r16
      0x0459: PHI (r3v17 java.lang.Double) = (r3v16 java.lang.Double), (r3v23 java.lang.Double), (r3v23 java.lang.Double) binds: [B:181:0x0455, B:139:0x0361, B:141:0x0370] A[DONT_GENERATE, DONT_INLINE]
      0x0459: PHI (r4v18 java.lang.Object) = (r4v17 java.lang.Object), (r4v27 java.lang.Object), (r4v27 java.lang.Object) binds: [B:181:0x0455, B:139:0x0361, B:141:0x0370] A[DONT_GENERATE, DONT_INLINE]
      0x0459: PHI (r8v18 java.lang.Double) = (r8v17 java.lang.Double), (r8v22 java.lang.Double), (r8v22 java.lang.Double) binds: [B:181:0x0455, B:139:0x0361, B:141:0x0370] A[DONT_GENERATE, DONT_INLINE]
      0x0459: PHI (r9v7 java.lang.Double) = (r9v6 java.lang.Double), (r9v21 java.lang.Double), (r9v21 java.lang.Double) binds: [B:181:0x0455, B:139:0x0361, B:141:0x0370] A[DONT_GENERATE, DONT_INLINE]
      0x0459: PHI (r14v32 ??) = (r14v31 ??), (r14v37 ??), (r14v37 ??) binds: [B:181:0x0455, B:139:0x0361, B:141:0x0370] A[DONT_GENERATE, DONT_INLINE]
      0x0459: PHI (r16v3 boolean) = (r16v2 boolean), (r16v7 boolean), (r16v7 boolean) binds: [B:181:0x0455, B:139:0x0361, B:141:0x0370] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:186:0x045e A[PHI: r3 r4 r8 r9 r11 r14 r16
      0x045e: PHI (r3v18 java.lang.Double) = (r3v17 java.lang.Double), (r3v22 java.lang.Double), (r3v22 java.lang.Double) binds: [B:184:0x045a, B:144:0x0378, B:146:0x0387] A[DONT_GENERATE, DONT_INLINE]
      0x045e: PHI (r4v19 java.lang.Object) = (r4v18 java.lang.Object), (r4v26 java.lang.Object), (r4v26 java.lang.Object) binds: [B:184:0x045a, B:144:0x0378, B:146:0x0387] A[DONT_GENERATE, DONT_INLINE]
      0x045e: PHI (r8v19 java.lang.Double) = (r8v18 java.lang.Double), (r8v21 java.lang.Double), (r8v21 java.lang.Double) binds: [B:184:0x045a, B:144:0x0378, B:146:0x0387] A[DONT_GENERATE, DONT_INLINE]
      0x045e: PHI (r9v8 java.lang.Double) = (r9v7 java.lang.Double), (r9v20 java.lang.Double), (r9v20 java.lang.Double) binds: [B:184:0x045a, B:144:0x0378, B:146:0x0387] A[DONT_GENERATE, DONT_INLINE]
      0x045e: PHI (r11v7 boolean) = (r11v6 boolean), (r11v12 boolean), (r11v12 boolean) binds: [B:184:0x045a, B:144:0x0378, B:146:0x0387] A[DONT_GENERATE, DONT_INLINE]
      0x045e: PHI (r14v33 ??) = (r14v32 ??), (r14v36 ??), (r14v36 ??) binds: [B:184:0x045a, B:144:0x0378, B:146:0x0387] A[DONT_GENERATE, DONT_INLINE]
      0x045e: PHI (r16v4 boolean) = (r16v3 boolean), (r16v6 boolean), (r16v6 boolean) binds: [B:184:0x045a, B:144:0x0378, B:146:0x0387] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x05a2  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x05b5  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x05c8  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x05db  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x05ec  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x05fd  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x0613  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x0622  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x0633  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x0640  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x068e  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:296:0x0739  */
    /* JADX WARN: Removed duplicated region for block: B:298:0x0747  */
    /* JADX WARN: Removed duplicated region for block: B:301:0x0759  */
    /* JADX WARN: Removed duplicated region for block: B:306:0x07f4  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:330:0x0874  */
    /* JADX WARN: Removed duplicated region for block: B:335:0x088e  */
    /* JADX WARN: Removed duplicated region for block: B:358:0x091f A[PHI: r5 r14
      0x091f: PHI (r5v6 int) = (r5v1 int), (r5v7 int) binds: [B:357:0x091e, B:295:0x0737] A[DONT_GENERATE, DONT_INLINE]
      0x091f: PHI (r14v10 java.lang.Integer) = (r14v9 java.lang.Integer), (r14v12 java.lang.Integer) binds: [B:357:0x091e, B:295:0x0737] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:360:0x0929  */
    /* JADX WARN: Removed duplicated region for block: B:361:0x092b  */
    /* JADX WARN: Removed duplicated region for block: B:362:0x0940  */
    /* JADX WARN: Removed duplicated region for block: B:367:0x096c  */
    /* JADX WARN: Removed duplicated region for block: B:370:0x0971 A[PHI: r13
      0x0971: PHI (r13v2 java.lang.Integer) = (r13v1 java.lang.Integer), (r13v4 java.lang.Integer), (r13v4 java.lang.Integer) binds: [B:368:0x096d, B:362:0x0940, B:363:0x0942] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:375:0x097d A[PHI: r25
      0x097d: PHI (r25v2 java.lang.Double) = (r25v1 java.lang.Double), (r25v20 java.lang.Double) binds: [B:373:0x0979, B:225:0x058d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:378:0x0983 A[PHI: r24 r25
      0x0983: PHI (r24v2 java.lang.Integer) = (r24v1 java.lang.Integer), (r24v18 java.lang.Integer) binds: [B:376:0x097f, B:228:0x05a0] A[DONT_GENERATE, DONT_INLINE]
      0x0983: PHI (r25v3 java.lang.Double) = (r25v2 java.lang.Double), (r25v19 java.lang.Double) binds: [B:376:0x097f, B:228:0x05a0] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:381:0x0989 A[PHI: r23 r24 r25
      0x0989: PHI (r23v2 java.lang.Double) = (r23v1 java.lang.Double), (r23v16 java.lang.Double) binds: [B:379:0x0985, B:231:0x05b3] A[DONT_GENERATE, DONT_INLINE]
      0x0989: PHI (r24v3 java.lang.Integer) = (r24v2 java.lang.Integer), (r24v17 java.lang.Integer) binds: [B:379:0x0985, B:231:0x05b3] A[DONT_GENERATE, DONT_INLINE]
      0x0989: PHI (r25v4 java.lang.Double) = (r25v3 java.lang.Double), (r25v18 java.lang.Double) binds: [B:379:0x0985, B:231:0x05b3] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:384:0x098f A[PHI: r22 r23 r24 r25
      0x098f: PHI (r22v2 java.lang.Integer) = (r22v1 java.lang.Integer), (r22v14 java.lang.Integer) binds: [B:382:0x098b, B:234:0x05c6] A[DONT_GENERATE, DONT_INLINE]
      0x098f: PHI (r23v3 java.lang.Double) = (r23v2 java.lang.Double), (r23v15 java.lang.Double) binds: [B:382:0x098b, B:234:0x05c6] A[DONT_GENERATE, DONT_INLINE]
      0x098f: PHI (r24v4 java.lang.Integer) = (r24v3 java.lang.Integer), (r24v16 java.lang.Integer) binds: [B:382:0x098b, B:234:0x05c6] A[DONT_GENERATE, DONT_INLINE]
      0x098f: PHI (r25v5 java.lang.Double) = (r25v4 java.lang.Double), (r25v17 java.lang.Double) binds: [B:382:0x098b, B:234:0x05c6] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:387:0x0995 A[PHI: r21 r22 r23 r24 r25
      0x0995: PHI (r21v2 java.lang.Double) = (r21v1 java.lang.Double), (r21v12 java.lang.Double) binds: [B:385:0x0991, B:237:0x05d9] A[DONT_GENERATE, DONT_INLINE]
      0x0995: PHI (r22v3 java.lang.Integer) = (r22v2 java.lang.Integer), (r22v13 java.lang.Integer) binds: [B:385:0x0991, B:237:0x05d9] A[DONT_GENERATE, DONT_INLINE]
      0x0995: PHI (r23v4 java.lang.Double) = (r23v3 java.lang.Double), (r23v14 java.lang.Double) binds: [B:385:0x0991, B:237:0x05d9] A[DONT_GENERATE, DONT_INLINE]
      0x0995: PHI (r24v5 java.lang.Integer) = (r24v4 java.lang.Integer), (r24v15 java.lang.Integer) binds: [B:385:0x0991, B:237:0x05d9] A[DONT_GENERATE, DONT_INLINE]
      0x0995: PHI (r25v6 java.lang.Double) = (r25v5 java.lang.Double), (r25v16 java.lang.Double) binds: [B:385:0x0991, B:237:0x05d9] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:390:0x099a A[PHI: r7 r21 r22 r23 r24 r25
      0x099a: PHI (r7v2 java.lang.Double) = (r7v1 java.lang.Double), (r7v10 java.lang.Double) binds: [B:388:0x0996, B:240:0x05ea] A[DONT_GENERATE, DONT_INLINE]
      0x099a: PHI (r21v3 java.lang.Double) = (r21v2 java.lang.Double), (r21v11 java.lang.Double) binds: [B:388:0x0996, B:240:0x05ea] A[DONT_GENERATE, DONT_INLINE]
      0x099a: PHI (r22v4 java.lang.Integer) = (r22v3 java.lang.Integer), (r22v12 java.lang.Integer) binds: [B:388:0x0996, B:240:0x05ea] A[DONT_GENERATE, DONT_INLINE]
      0x099a: PHI (r23v5 java.lang.Double) = (r23v4 java.lang.Double), (r23v13 java.lang.Double) binds: [B:388:0x0996, B:240:0x05ea] A[DONT_GENERATE, DONT_INLINE]
      0x099a: PHI (r24v6 java.lang.Integer) = (r24v5 java.lang.Integer), (r24v14 java.lang.Integer) binds: [B:388:0x0996, B:240:0x05ea] A[DONT_GENERATE, DONT_INLINE]
      0x099a: PHI (r25v7 java.lang.Double) = (r25v6 java.lang.Double), (r25v15 java.lang.Double) binds: [B:388:0x0996, B:240:0x05ea] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:393:0x09a1 A[PHI: r7 r8 r19 r21 r22 r23 r24 r25
      0x09a1: PHI (r7v3 java.lang.Double) = (r7v2 java.lang.Double), (r7v9 java.lang.Double) binds: [B:391:0x099d, B:249:0x0611] A[DONT_GENERATE, DONT_INLINE]
      0x09a1: PHI (r8v1 java.lang.String) = (r8v0 java.lang.String), (r8v12 java.lang.String) binds: [B:391:0x099d, B:249:0x0611] A[DONT_GENERATE, DONT_INLINE]
      0x09a1: PHI (r19v2 java.lang.Boolean) = (r19v1 java.lang.Boolean), (r19v9 java.lang.Boolean) binds: [B:391:0x099d, B:249:0x0611] A[DONT_GENERATE, DONT_INLINE]
      0x09a1: PHI (r21v4 java.lang.Double) = (r21v3 java.lang.Double), (r21v10 java.lang.Double) binds: [B:391:0x099d, B:249:0x0611] A[DONT_GENERATE, DONT_INLINE]
      0x09a1: PHI (r22v5 java.lang.Integer) = (r22v4 java.lang.Integer), (r22v11 java.lang.Integer) binds: [B:391:0x099d, B:249:0x0611] A[DONT_GENERATE, DONT_INLINE]
      0x09a1: PHI (r23v6 java.lang.Double) = (r23v5 java.lang.Double), (r23v12 java.lang.Double) binds: [B:391:0x099d, B:249:0x0611] A[DONT_GENERATE, DONT_INLINE]
      0x09a1: PHI (r24v7 java.lang.Integer) = (r24v6 java.lang.Integer), (r24v13 java.lang.Integer) binds: [B:391:0x099d, B:249:0x0611] A[DONT_GENERATE, DONT_INLINE]
      0x09a1: PHI (r25v8 java.lang.Double) = (r25v7 java.lang.Double), (r25v14 java.lang.Double) binds: [B:391:0x099d, B:249:0x0611] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:396:0x09a6 A[PHI: r7 r8 r14 r19 r21 r22 r23 r24 r25
      0x09a6: PHI (r7v4 java.lang.Double) = (r7v3 java.lang.Double), (r7v8 java.lang.Double) binds: [B:394:0x09a2, B:252:0x0620] A[DONT_GENERATE, DONT_INLINE]
      0x09a6: PHI (r8v2 java.lang.String) = (r8v1 java.lang.String), (r8v11 java.lang.String) binds: [B:394:0x09a2, B:252:0x0620] A[DONT_GENERATE, DONT_INLINE]
      0x09a6: PHI (r14v2 java.lang.Boolean) = (r14v1 java.lang.Boolean), (r14v25 java.lang.Boolean) binds: [B:394:0x09a2, B:252:0x0620] A[DONT_GENERATE, DONT_INLINE]
      0x09a6: PHI (r19v3 java.lang.Boolean) = (r19v2 java.lang.Boolean), (r19v7 java.lang.Boolean) binds: [B:394:0x09a2, B:252:0x0620] A[DONT_GENERATE, DONT_INLINE]
      0x09a6: PHI (r21v5 java.lang.Double) = (r21v4 java.lang.Double), (r21v9 java.lang.Double) binds: [B:394:0x09a2, B:252:0x0620] A[DONT_GENERATE, DONT_INLINE]
      0x09a6: PHI (r22v6 java.lang.Integer) = (r22v5 java.lang.Integer), (r22v10 java.lang.Integer) binds: [B:394:0x09a2, B:252:0x0620] A[DONT_GENERATE, DONT_INLINE]
      0x09a6: PHI (r23v7 java.lang.Double) = (r23v6 java.lang.Double), (r23v11 java.lang.Double) binds: [B:394:0x09a2, B:252:0x0620] A[DONT_GENERATE, DONT_INLINE]
      0x09a6: PHI (r24v8 java.lang.Integer) = (r24v7 java.lang.Integer), (r24v12 java.lang.Integer) binds: [B:394:0x09a2, B:252:0x0620] A[DONT_GENERATE, DONT_INLINE]
      0x09a6: PHI (r25v9 java.lang.Double) = (r25v8 java.lang.Double), (r25v13 java.lang.Double) binds: [B:394:0x09a2, B:252:0x0620] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:399:0x09ab A[PHI: r7 r8 r12 r14 r19 r21 r22 r23 r24 r25
      0x09ab: PHI (r7v5 java.lang.Double) = (r7v4 java.lang.Double), (r7v7 java.lang.Double) binds: [B:397:0x09a7, B:255:0x0631] A[DONT_GENERATE, DONT_INLINE]
      0x09ab: PHI (r8v3 java.lang.String) = (r8v2 java.lang.String), (r8v10 java.lang.String) binds: [B:397:0x09a7, B:255:0x0631] A[DONT_GENERATE, DONT_INLINE]
      0x09ab: PHI (r12v2 java.lang.Boolean) = (r12v1 java.lang.Boolean), (r12v7 java.lang.Boolean) binds: [B:397:0x09a7, B:255:0x0631] A[DONT_GENERATE, DONT_INLINE]
      0x09ab: PHI (r14v3 java.lang.Boolean) = (r14v2 java.lang.Boolean), (r14v24 java.lang.Boolean) binds: [B:397:0x09a7, B:255:0x0631] A[DONT_GENERATE, DONT_INLINE]
      0x09ab: PHI (r19v4 java.lang.Boolean) = (r19v3 java.lang.Boolean), (r19v6 java.lang.Boolean) binds: [B:397:0x09a7, B:255:0x0631] A[DONT_GENERATE, DONT_INLINE]
      0x09ab: PHI (r21v6 java.lang.Double) = (r21v5 java.lang.Double), (r21v8 java.lang.Double) binds: [B:397:0x09a7, B:255:0x0631] A[DONT_GENERATE, DONT_INLINE]
      0x09ab: PHI (r22v7 java.lang.Integer) = (r22v6 java.lang.Integer), (r22v9 java.lang.Integer) binds: [B:397:0x09a7, B:255:0x0631] A[DONT_GENERATE, DONT_INLINE]
      0x09ab: PHI (r23v8 java.lang.Double) = (r23v7 java.lang.Double), (r23v10 java.lang.Double) binds: [B:397:0x09a7, B:255:0x0631] A[DONT_GENERATE, DONT_INLINE]
      0x09ab: PHI (r24v9 java.lang.Integer) = (r24v8 java.lang.Integer), (r24v11 java.lang.Integer) binds: [B:397:0x09a7, B:255:0x0631] A[DONT_GENERATE, DONT_INLINE]
      0x09ab: PHI (r25v10 java.lang.Double) = (r25v9 java.lang.Double), (r25v12 java.lang.Double) binds: [B:397:0x09a7, B:255:0x0631] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0194 A[PHI: r8 r9
      0x0194: PHI (r8v32 java.lang.Double) = (r8v31 java.lang.Double), (r8v46 java.lang.Double) binds: [B:64:0x0190, B:17:0x006b] A[DONT_GENERATE, DONT_INLINE]
      0x0194: PHI (r9v32 java.lang.Double) = (r9v62 java.lang.Double), (r9v63 java.lang.Double) binds: [B:64:0x0190, B:17:0x006b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0199 A[PHI: r4 r8 r9
      0x0199: PHI (r4v35 ??) = (r4v34 ??), (r4v53 ??) binds: [B:67:0x0195, B:20:0x007a] A[DONT_GENERATE, DONT_INLINE]
      0x0199: PHI (r8v33 java.lang.Double) = (r8v32 java.lang.Double), (r8v45 java.lang.Double) binds: [B:67:0x0195, B:20:0x007a] A[DONT_GENERATE, DONT_INLINE]
      0x0199: PHI (r9v33 java.lang.Double) = (r9v60 java.lang.Double), (r9v61 java.lang.Double) binds: [B:67:0x0195, B:20:0x007a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x019e A[PHI: r2 r4 r8 r9
      0x019e: PHI (r2v63 java.lang.Double) = (r2v62 java.lang.Double), (r2v76 java.lang.Double) binds: [B:70:0x019a, B:23:0x0089] A[DONT_GENERATE, DONT_INLINE]
      0x019e: PHI (r4v36 ??) = (r4v35 ??), (r4v52 ??) binds: [B:70:0x019a, B:23:0x0089] A[DONT_GENERATE, DONT_INLINE]
      0x019e: PHI (r8v34 java.lang.Double) = (r8v33 java.lang.Double), (r8v44 java.lang.Double) binds: [B:70:0x019a, B:23:0x0089] A[DONT_GENERATE, DONT_INLINE]
      0x019e: PHI (r9v34 java.lang.Double) = (r9v58 java.lang.Double), (r9v59 java.lang.Double) binds: [B:70:0x019a, B:23:0x0089] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x01a3 A[PHI: r2 r3 r4 r8
      0x01a3: PHI (r2v64 java.lang.Double) = (r2v63 java.lang.Double), (r2v75 java.lang.Double) binds: [B:73:0x019f, B:26:0x0098] A[DONT_GENERATE, DONT_INLINE]
      0x01a3: PHI (r3v32 java.lang.Object) = (r3v31 java.lang.Object), (r3v45 java.lang.Object) binds: [B:73:0x019f, B:26:0x0098] A[DONT_GENERATE, DONT_INLINE]
      0x01a3: PHI (r4v37 ??) = (r4v36 ??), (r4v51 ??) binds: [B:73:0x019f, B:26:0x0098] A[DONT_GENERATE, DONT_INLINE]
      0x01a3: PHI (r8v35 java.lang.Double) = (r8v34 java.lang.Double), (r8v43 java.lang.Double) binds: [B:73:0x019f, B:26:0x0098] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x01a8 A[PHI: r2 r3 r4 r8 r9
      0x01a8: PHI (r2v65 java.lang.Double) = (r2v64 java.lang.Double), (r2v74 java.lang.Double), (r2v74 java.lang.Double) binds: [B:76:0x01a4, B:29:0x00a7, B:34:0x00be] A[DONT_GENERATE, DONT_INLINE]
      0x01a8: PHI (r3v33 java.lang.Object) = (r3v32 java.lang.Object), (r3v44 java.lang.Object), (r3v44 java.lang.Object) binds: [B:76:0x01a4, B:29:0x00a7, B:34:0x00be] A[DONT_GENERATE, DONT_INLINE]
      0x01a8: PHI (r4v38 ??) = (r4v37 ??), (r4v50 ??), (r4v50 ??) binds: [B:76:0x01a4, B:29:0x00a7, B:34:0x00be] A[DONT_GENERATE, DONT_INLINE]
      0x01a8: PHI (r8v36 java.lang.Double) = (r8v35 java.lang.Double), (r8v42 java.lang.Double), (r8v42 java.lang.Double) binds: [B:76:0x01a4, B:29:0x00a7, B:34:0x00be] A[DONT_GENERATE, DONT_INLINE]
      0x01a8: PHI (r9v36 java.lang.Double) = (r9v35 java.lang.Double), (r9v42 java.lang.Double), (r9v42 java.lang.Double) binds: [B:76:0x01a4, B:29:0x00a7, B:34:0x00be] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01ad A[PHI: r2 r3 r4 r8 r9 r14
      0x01ad: PHI (r2v66 java.lang.Double) = (r2v65 java.lang.Double), (r2v73 java.lang.Double), (r2v73 java.lang.Double) binds: [B:79:0x01a9, B:37:0x00c6, B:39:0x00d5] A[DONT_GENERATE, DONT_INLINE]
      0x01ad: PHI (r3v34 java.lang.Object) = (r3v33 java.lang.Object), (r3v43 java.lang.Object), (r3v43 java.lang.Object) binds: [B:79:0x01a9, B:37:0x00c6, B:39:0x00d5] A[DONT_GENERATE, DONT_INLINE]
      0x01ad: PHI (r4v39 ??) = (r4v38 ??), (r4v49 ??), (r4v49 ??) binds: [B:79:0x01a9, B:37:0x00c6, B:39:0x00d5] A[DONT_GENERATE, DONT_INLINE]
      0x01ad: PHI (r8v37 java.lang.Double) = (r8v36 java.lang.Double), (r8v41 java.lang.Double), (r8v41 java.lang.Double) binds: [B:79:0x01a9, B:37:0x00c6, B:39:0x00d5] A[DONT_GENERATE, DONT_INLINE]
      0x01ad: PHI (r9v37 java.lang.Double) = (r9v36 java.lang.Double), (r9v41 java.lang.Double), (r9v41 java.lang.Double) binds: [B:79:0x01a9, B:37:0x00c6, B:39:0x00d5] A[DONT_GENERATE, DONT_INLINE]
      0x01ad: PHI (r14v46 boolean) = (r14v45 boolean), (r14v52 boolean), (r14v52 boolean) binds: [B:79:0x01a9, B:37:0x00c6, B:39:0x00d5] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01b2 A[PHI: r2 r3 r4 r8 r9 r11 r14
      0x01b2: PHI (r2v67 java.lang.Double) = (r2v66 java.lang.Double), (r2v72 java.lang.Double), (r2v72 java.lang.Double) binds: [B:82:0x01ae, B:42:0x00dd, B:44:0x00ec] A[DONT_GENERATE, DONT_INLINE]
      0x01b2: PHI (r3v35 java.lang.Object) = (r3v34 java.lang.Object), (r3v42 java.lang.Object), (r3v42 java.lang.Object) binds: [B:82:0x01ae, B:42:0x00dd, B:44:0x00ec] A[DONT_GENERATE, DONT_INLINE]
      0x01b2: PHI (r4v40 ??) = (r4v39 ??), (r4v48 ??), (r4v48 ??) binds: [B:82:0x01ae, B:42:0x00dd, B:44:0x00ec] A[DONT_GENERATE, DONT_INLINE]
      0x01b2: PHI (r8v38 java.lang.Double) = (r8v37 java.lang.Double), (r8v40 java.lang.Double), (r8v40 java.lang.Double) binds: [B:82:0x01ae, B:42:0x00dd, B:44:0x00ec] A[DONT_GENERATE, DONT_INLINE]
      0x01b2: PHI (r9v38 java.lang.Double) = (r9v37 java.lang.Double), (r9v40 java.lang.Double), (r9v40 java.lang.Double) binds: [B:82:0x01ae, B:42:0x00dd, B:44:0x00ec] A[DONT_GENERATE, DONT_INLINE]
      0x01b2: PHI (r11v15 boolean) = (r11v14 boolean), (r11v25 boolean), (r11v25 boolean) binds: [B:82:0x01ae, B:42:0x00dd, B:44:0x00ec] A[DONT_GENERATE, DONT_INLINE]
      0x01b2: PHI (r14v47 boolean) = (r14v46 boolean), (r14v51 boolean), (r14v51 boolean) binds: [B:82:0x01ae, B:42:0x00dd, B:44:0x00ec] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Type inference failed for: r11v20, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r13v7, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r13v9, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r14v27 */
    /* JADX WARN: Type inference failed for: r14v28 */
    /* JADX WARN: Type inference failed for: r14v29 */
    /* JADX WARN: Type inference failed for: r14v30 */
    /* JADX WARN: Type inference failed for: r14v31 */
    /* JADX WARN: Type inference failed for: r14v32 */
    /* JADX WARN: Type inference failed for: r14v33 */
    /* JADX WARN: Type inference failed for: r14v34, types: [java.lang.Integer, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v36 */
    /* JADX WARN: Type inference failed for: r14v37 */
    /* JADX WARN: Type inference failed for: r14v38 */
    /* JADX WARN: Type inference failed for: r14v39 */
    /* JADX WARN: Type inference failed for: r14v40 */
    /* JADX WARN: Type inference failed for: r14v41 */
    /* JADX WARN: Type inference failed for: r14v44, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r2v55, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r2v57, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r2v59 */
    /* JADX WARN: Type inference failed for: r2v84 */
    /* JADX WARN: Type inference failed for: r2v87 */
    /* JADX WARN: Type inference failed for: r2v88 */
    /* JADX WARN: Type inference failed for: r4v34 */
    /* JADX WARN: Type inference failed for: r4v35 */
    /* JADX WARN: Type inference failed for: r4v36 */
    /* JADX WARN: Type inference failed for: r4v37 */
    /* JADX WARN: Type inference failed for: r4v38 */
    /* JADX WARN: Type inference failed for: r4v39 */
    /* JADX WARN: Type inference failed for: r4v40 */
    /* JADX WARN: Type inference failed for: r4v41, types: [java.lang.Integer, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v48 */
    /* JADX WARN: Type inference failed for: r4v49 */
    /* JADX WARN: Type inference failed for: r4v50 */
    /* JADX WARN: Type inference failed for: r4v51 */
    /* JADX WARN: Type inference failed for: r4v52 */
    /* JADX WARN: Type inference failed for: r4v53 */
    /* JADX WARN: Type inference failed for: r4v55, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r5v11, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r9v46, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r9v48, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r9v50 */
    /* JADX WARN: Type inference failed for: r9v51 */
    /* JADX WARN: Type inference failed for: r9v54 */
    /* JADX WARN: Type inference failed for: r9v55 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static kotlin.Pair LJII(java.lang.String r28, android.content.Context r29, com.bytedance.ies.bullet.service.schema.SchemaModelUnion r30, com.bytedance.ies.bullet.core.common.Scenes r31, android.content.res.Configuration r32, boolean r33) {
        /*
            Method dump skipped, instructions count: 2483
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1534950pwA.LJII(java.lang.String, android.content.Context, com.bytedance.ies.bullet.service.schema.SchemaModelUnion, com.bytedance.ies.bullet.core.common.Scenes, android.content.res.Configuration, boolean):kotlin.Pair");
    }

    public static PadAdapterStyle LJI(ISchemaData iSchemaData) {
        if (iSchemaData != null) {
            if ((AnnieXRuntime.LIZIZ().LJFF() || AnnieXRuntime.LIZIZ().LJ()) && IConditionCallKt.enablePadPopupMigrationToUniformStyle(iSchemaData) && Intrinsics.areEqual(C1534810pvw.LIZIZ(iSchemaData.getOriginUrl()), "_popup")) {
                HybridLogger.INSTANCE.getClass();
                HybridLogger.LIZIZ("BulletPadAdapterUtil", "getPadAdapterStyle：popup migration To UNIFORM_STYLE", null, null);
                return PadAdapterStyle.UNIFORM_STYLE;
            }
            String value = new StringParam(iSchemaData, "pad_adapter", null).getValue();
            if (value != null) {
                int iHashCode = value.hashCode();
                if (iHashCode != -2126048564) {
                    if (iHashCode != 1779691381) {
                        if (iHashCode == 1911047014 && value.equals("uniform_style")) {
                            if (IConditionCallKt.enablePadAdapterUniformStyle()) {
                                HybridLogger.INSTANCE.getClass();
                                HybridLogger.LIZIZ("BulletPadAdapterUtil", "getPadAdapterStyle：UNIFORM_STYLE", null, null);
                                return PadAdapterStyle.UNIFORM_STYLE;
                            }
                            HybridLogger.INSTANCE.getClass();
                            HybridLogger.LIZIZ("BulletPadAdapterUtil", "getPadAdapterStyle：disable UNIFORM_STYLE，replace to WIDTH_PERCENT", null, null);
                            return PadAdapterStyle.WIDTH_PERCENT;
                        }
                    } else if (value.equals("channel_style")) {
                        if (IConditionCallKt.enablePadAdapterChannelStyle()) {
                            HybridLogger.INSTANCE.getClass();
                            HybridLogger.LIZIZ("BulletPadAdapterUtil", "getPadAdapterStyle：CHANNEL_STYLE", null, null);
                            return PadAdapterStyle.CHANNEL_STYLE;
                        }
                        HybridLogger.INSTANCE.getClass();
                        HybridLogger.LIZIZ("BulletPadAdapterUtil", "getPadAdapterStyle：disable CHANNEL_STYLE，replace to WIDTH_PERCENT", null, null);
                        return PadAdapterStyle.NONE;
                    }
                } else if (value.equals("width_percent")) {
                    if (IConditionCallKt.enablePadAdapterMigrationToUniformStyle(iSchemaData)) {
                        HybridLogger.INSTANCE.getClass();
                        HybridLogger.LIZIZ("BulletPadAdapterUtil", "getPadAdapterStyle：migration To UNIFORM_STYLE", null, null);
                        return PadAdapterStyle.UNIFORM_STYLE;
                    }
                    HybridLogger.INSTANCE.getClass();
                    HybridLogger.LIZIZ("BulletPadAdapterUtil", "getPadAdapterStyle：WIDTH_PERCENT", null, null);
                    return PadAdapterStyle.WIDTH_PERCENT;
                }
            }
        }
        HybridLogger.INSTANCE.getClass();
        HybridLogger.LIZIZ("BulletPadAdapterUtil", "getPadAdapterStyle：NONE", null, null);
        return PadAdapterStyle.NONE;
    }

    public static boolean LJ(ISchemaData iSchemaData, Scenes scenes) {
        if (LJI(iSchemaData) == PadAdapterStyle.CHANNEL_STYLE && scenes != Scenes.PopupFragment) {
            return true;
        }
        return false;
    }

    public static boolean LJFF(ISchemaData iSchemaData, Scenes scenes) {
        if (LJI(iSchemaData) == PadAdapterStyle.UNIFORM_STYLE && scenes != Scenes.PopupFragment) {
            return true;
        }
        return false;
    }

    public static int LIZIZ(int i, Integer num) {
        BulletLogger bulletLogger = BulletLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("calculateSize: calculatedSchemeSize=");
        sb.append(num);
        sb.append(",padRatioSize=");
        sb.append(i);
        bulletLogger.printLog(StringBuilderCache.release(sb), LogLevel.I, "");
        if (num != null && num.intValue() != 0) {
            return Math.min(num.intValue(), i);
        }
        return i;
    }

    public static boolean LIZLLL(SchemaModelUnion schemaModelUnion, Scenes scenes, boolean z) {
        Boolean boolLJZL;
        CommonConfig commonConfig;
        Intrinsics.checkNotNullParameter(schemaModelUnion, "schemaModelUnion");
        if (!AnnieXRuntime.LIZIZ().LJFF() && !AnnieXRuntime.LIZIZ().LJ()) {
            return false;
        }
        String strName = null;
        String value = new StringParam(schemaModelUnion.LIZ, "pad_adapter", null).getValue();
        if (LJFF(schemaModelUnion.LIZ, scenes) || LJ(schemaModelUnion.LIZ, scenes)) {
            return true;
        }
        if (IConditionCallKt.disablePopupPadAdapter()) {
            if (Intrinsics.areEqual(value, "width_percent") && scenes != Scenes.PopupFragment) {
                return true;
            }
        } else if (Intrinsics.areEqual(value, "width_percent")) {
            return true;
        }
        if (IConditionCallKt.disableAnnieXPopupPadAdapter() && scenes == Scenes.PopupFragment && z) {
            return false;
        }
        IBulletSettingsService iBulletSettingsService = (IBulletSettingsService) StandardServiceManager.INSTANCE.get(IBulletSettingsService.class);
        if (iBulletSettingsService != null && (commonConfig = (CommonConfig) iBulletSettingsService.obtainSettings(CommonConfig.class)) != null) {
            boolLJZL = commonConfig.LJZL();
        } else {
            boolLJZL = null;
        }
        Boolean value2 = new BooleanParam(schemaModelUnion.LIZ, "enable_pad_adapter", null).getValue();
        Double value3 = new DoubleParam(schemaModelUnion.LIZ, "pad_ratio", null).getValue();
        BulletLogger bulletLogger = BulletLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("enableAdapterPad : enableIpadAdapter=");
        sb.append(boolLJZL);
        sb.append(",schemeEnableIpadAdapter=");
        sb.append(value2);
        sb.append(",padRatio=");
        sb.append(value3);
        sb.append(",scenes=");
        if (scenes != null) {
            strName = scenes.name();
        }
        sb.append(strName);
        bulletLogger.printLog(StringBuilderCache.release(sb), LogLevel.I, "");
        Boolean bool = Boolean.TRUE;
        if (!Intrinsics.areEqual(boolLJZL, bool) || !Intrinsics.areEqual(value2, bool) || value3 == null) {
            return false;
        }
        if (scenes != Scenes.AbsActivity && scenes != Scenes.PopupFragment) {
            return false;
        }
        return true;
    }

    public static Integer LIZJ(Context context, int i, Double d, Integer num) {
        if (num != null && num.intValue() != 0) {
            return Integer.valueOf((num.intValue() * UIUtils.LIZIZ(i, context)) / 100);
        }
        if (d != null) {
            BulletDeviceUtils bulletDeviceUtils = BulletDeviceUtils.INSTANCE;
            float fDoubleValue = (float) d.doubleValue();
            bulletDeviceUtils.getClass();
            return Integer.valueOf((int) BulletDeviceUtils.LIZ(context, fDoubleValue));
        }
        return null;
    }

    public static void LJIIIZ(String str, SchemaModelUnion schemaModelUnion, Configuration configuration, boolean z) {
        Function2<String, JSONObject, Unit> teaReporter;
        ISchemaData iSchemaData;
        ISchemaData iSchemaData2;
        MonitorConfig monitorConfig;
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        IMonitorReportService iMonitorReportService = (IMonitorReportService) ServiceCenter.Companion.instance().get(IMonitorReportService.class);
        if (iMonitorReportService == null || (monitorConfig = iMonitorReportService.getMonitorConfig()) == null || (teaReporter = monitorConfig.getTeaReporter()) == null) {
            MonitorReportService.Companion.getClass();
            teaReporter = C1526940pjF.LIZ().getMonitorConfig().getTeaReporter();
            if (teaReporter == null) {
                return;
            }
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("bid", str);
        Uri originUrl = null;
        if (schemaModelUnion != null) {
            iSchemaData = schemaModelUnion.LIZ;
        } else {
            iSchemaData = null;
        }
        jSONObject.put("pad_adapter", LJI(iSchemaData).getStyle());
        if (schemaModelUnion != null && (iSchemaData2 = schemaModelUnion.LIZ) != null) {
            originUrl = iSchemaData2.getOriginUrl();
        }
        jSONObject.put("schema", originUrl);
        jSONObject.put("from_bullet", z);
        teaReporter.invoke("cross_container_pad_adaptation", jSONObject);
    }

    public static Integer LIZ(Context context, int i, Double d, Integer num, Double d2, Integer num2) {
        if (num != null && num.intValue() != 0) {
            return Integer.valueOf((num.intValue() * i) / 100);
        }
        if (d != null) {
            BulletDeviceUtils bulletDeviceUtils = BulletDeviceUtils.INSTANCE;
            float fDoubleValue = (float) d.doubleValue();
            bulletDeviceUtils.getClass();
            return Integer.valueOf((int) BulletDeviceUtils.LIZ(context, fDoubleValue));
        }
        if (d2 != null && num2 != null) {
            return Integer.valueOf((int) (d2.doubleValue() * num2.intValue()));
        }
        return null;
    }
}
