package X;

import android.os.SystemClock;
import com.bytedance.android.monitorV2.entity.CustomInfo;
import com.bytedance.lynx.hybrid.param.HybridContext;
import com.bytedance.lynx.hybrid.resource.config.TaskConfig;
import com.bytedance.lynx.hybrid.resource.model.ResourceInfo;
import java.io.File;
import java.util.Locale;
import kotlin.TypeCastException;
import kotlin.io.FilesKt__UtilsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0qeL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1562340qeL {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Removed duplicated region for block: B:22:0x004e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LIZ(com.bytedance.lynx.hybrid.resource.model.ResourceInfo r3, com.bytedance.lynx.hybrid.resource.config.TaskConfig r4) {
        /*
            java.lang.String r0 = r4.getBundle()
            boolean r0 = X.C1562170qe4.LIZLLL(r0)
            if (r0 == 0) goto Lf
            java.lang.String r1 = r4.getBundle()
            goto L41
        Lf:
            X.0qdx r0 = r3.LJIIJJI
            r1 = 0
            if (r0 == 0) goto L27
            java.lang.String r0 = r0.LIZIZ()
        L18:
            boolean r0 = X.C1562170qe4.LIZLLL(r0)
            if (r0 == 0) goto L29
            X.0qdx r0 = r3.LJIIJJI
            if (r0 == 0) goto L41
            java.lang.String r1 = r0.LIZIZ()
            goto L41
        L27:
            r0 = r1
            goto L18
        L29:
            android.net.Uri r0 = r3.getSrcUri()
            java.lang.String r0 = r0.toString()
            boolean r0 = X.C1562170qe4.LIZLLL(r0)
            if (r0 == 0) goto L41
            android.net.Uri r1 = r3.getSrcUri()
            java.lang.String r0 = "surl"
            java.lang.String r1 = X.C1351700lAb.LIZ(r1, r0)
        L41:
            java.lang.String r1 = android.webkit.MimeTypeMap.getFileExtensionFromUrl(r1)     // Catch: java.lang.Throwable -> L50
            if (r1 == 0) goto L4e
            int r0 = r1.length()     // Catch: java.lang.Throwable -> L50
            if (r0 == 0) goto L4e
            goto L5d
        L4e:
            r0 = 1
            goto L5e
        L50:
            r4 = move-exception
            java.lang.String r3 = "c.b.ly.hy.res2.mon.ResourceLoadMonitor"
            java.lang.String r2 = "getResType"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            goto L60
        L5d:
            r0 = 0
        L5e:
            if (r0 == 0) goto L62
        L60:
            java.lang.String r1 = "unknown"
        L62:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1562340qeL.LIZ(com.bytedance.lynx.hybrid.resource.model.ResourceInfo, com.bytedance.lynx.hybrid.resource.config.TaskConfig):java.lang.String");
    }

    public static void LIZIZ(JSONObject jSONObject, ResourceInfo resourceInfo, TaskConfig taskConfig, boolean z) {
        boolean z2;
        String str;
        String str2;
        String str3;
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("res_url", resourceInfo.getSrcUri().toString());
        jSONObject2.put("res_version", resourceInfo.LJIIIZ);
        if (taskConfig.getChannel().length() > 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        String containerId = null;
        if (z2) {
            jSONObject2.put("res_channel", taskConfig.getChannel());
        } else {
            C1562100qdx c1562100qdx = resourceInfo.LJIIJJI;
            if (c1562100qdx != null && c1562100qdx.LIZJ) {
                str = c1562100qdx.LIZ;
            } else {
                str = null;
            }
            jSONObject2.put("res_channel", str);
        }
        if (C1562170qe4.LIZLLL(resourceInfo.getFilePath())) {
            String filePath = resourceInfo.getFilePath();
            if (filePath == null) {
                Intrinsics.throwNpe();
            }
            String extension = FilesKt__UtilsKt.getExtension(new File(filePath));
            Locale locale = Locale.ROOT;
            Intrinsics.checkExpressionValueIsNotNull(locale, "Locale.ROOT");
            if (extension != null) {
                String lowerCase = extension.toLowerCase(locale);
                Intrinsics.checkExpressionValueIsNotNull(lowerCase, "(this as java.lang.String).toLowerCase(locale)");
                jSONObject2.put("res_type", lowerCase);
            } else {
                throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
            }
        } else {
            jSONObject2.put("res_type", LIZ(resourceInfo, taskConfig));
        }
        if (z) {
            str2 = "success";
        } else {
            str2 = "failed";
        }
        jSONObject2.put("res_state", str2);
        jSONObject2.put("res_from", resourceInfo.LIZ());
        if (resourceInfo instanceof C1562850qfA) {
            jSONObject2.put("res_memory", ((C1562850qfA) resourceInfo).LJIILLIIL);
        }
        CustomInfo.Builder builder = new CustomInfo.Builder("hybrid_monitor_resourceloader_performance");
        builder.setCategory(jSONObject2);
        builder.setMetric(jSONObject);
        if (taskConfig.getHybridContext() == null) {
            str3 = "hybridkit_default_bid";
        } else {
            HybridContext hybridContext = taskConfig.getHybridContext();
            if (hybridContext != null) {
                str3 = hybridContext.LIZIZ;
            } else {
                str3 = null;
            }
        }
        builder.setBid(str3);
        CustomInfo resultInfo = builder.build();
        HybridContext hybridContext2 = taskConfig.getHybridContext();
        if (hybridContext2 != null) {
            containerId = hybridContext2.getContainerId();
        }
        Intrinsics.checkExpressionValueIsNotNull(resultInfo, "resultInfo");
        C1562740qez.LIZIZ(containerId, resultInfo);
    }

    public static void LIZJ(TaskConfig taskConfig, ResourceInfo resourceInfo, String str, boolean z) throws JSONException {
        boolean z2;
        String str2;
        String strLIZIZ;
        String str3;
        String str4;
        String str5;
        JSONObject jSONObject = new JSONObject();
        String strLIZ = resourceInfo.LIZ();
        jSONObject.put("res_loader_name", "resource_loader");
        jSONObject.put("res_src", resourceInfo.getSrcUri().toString());
        jSONObject.put("res_version", resourceInfo.LJIIIZ);
        jSONObject.put("res_tag", taskConfig.getResTag());
        boolean z3 = true;
        if (taskConfig.getChannel().length() > 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        String containerId = null;
        if (z2) {
            jSONObject.put("res_channel", taskConfig.getChannel());
        } else {
            C1562100qdx c1562100qdx = resourceInfo.LJIIJJI;
            if (c1562100qdx != null && c1562100qdx.LIZJ) {
                str2 = c1562100qdx.LIZ;
            } else {
                str2 = null;
            }
            jSONObject.put("res_channel", str2);
        }
        if (taskConfig.getBundle().length() <= 0) {
            z3 = false;
        }
        if (z3) {
            jSONObject.put("res_bundle", taskConfig.getBundle());
        } else {
            C1562100qdx c1562100qdx2 = resourceInfo.LJIIJJI;
            if (c1562100qdx2 != null) {
                strLIZIZ = c1562100qdx2.LIZIZ();
            } else {
                strLIZIZ = null;
            }
            jSONObject.put("res_bundle", strLIZIZ);
        }
        if (C1562170qe4.LIZLLL(resourceInfo.getFilePath())) {
            String filePath = resourceInfo.getFilePath();
            if (filePath == null) {
                Intrinsics.throwNpe();
            }
            String extension = FilesKt__UtilsKt.getExtension(new File(filePath));
            Locale locale = Locale.ROOT;
            Intrinsics.checkExpressionValueIsNotNull(locale, "Locale.ROOT");
            if (extension != null) {
                String lowerCase = extension.toLowerCase(locale);
                Intrinsics.checkExpressionValueIsNotNull(lowerCase, "(this as java.lang.String).toLowerCase(locale)");
                jSONObject.put("res_type", lowerCase);
            } else {
                throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
            }
        } else {
            jSONObject.put("res_type", LIZ(resourceInfo, taskConfig));
        }
        if (resourceInfo instanceof C1562850qfA) {
            jSONObject.put("res_memory", ((C1562850qfA) resourceInfo).LJIILLIIL);
        }
        jSONObject.put("res_from", strLIZ);
        if (z) {
            str3 = "success";
        } else {
            str3 = "failed";
        }
        jSONObject.put("res_state", str3);
        if (!z && str != null) {
            jSONObject.put("res_error_msg", str);
        }
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("res_load_start", resourceInfo.LJIIL);
        jSONObject2.put("res_load_finish", SystemClock.uptimeMillis());
        CustomInfo.Builder builder = new CustomInfo.Builder("hybrid_monitor_resource_load");
        builder.setCategory(jSONObject);
        builder.setMetric(jSONObject2);
        if (taskConfig.getHybridContext() == null) {
            str4 = "hybridkit_default_bid";
        } else {
            HybridContext hybridContext = taskConfig.getHybridContext();
            if (hybridContext != null) {
                str4 = hybridContext.LIZIZ;
            } else {
                str4 = null;
            }
        }
        builder.setBid(str4);
        HybridContext hybridContext2 = taskConfig.getHybridContext();
        if (hybridContext2 != null) {
            str5 = hybridContext2.LIZJ;
        } else {
            str5 = null;
        }
        builder.setVirtualAID(str5);
        CustomInfo resultInfo = builder.build();
        HybridContext hybridContext3 = taskConfig.getHybridContext();
        if (hybridContext3 != null) {
            containerId = hybridContext3.getContainerId();
        }
        Intrinsics.checkExpressionValueIsNotNull(resultInfo, "resultInfo");
        C1562740qez.LIZIZ(containerId, resultInfo);
    }
}
