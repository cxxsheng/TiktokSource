package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lynx.hybrid.resource.model.ResourceFrom;
import com.bytedance.lynx.hybrid.resource.model.ResourceInfo;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0qeT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1562420qeT extends AbstractC1562920qfH {
    @Override // X.AbstractC1562920qfH
    public final ResourceInfo LIZIZ(ResourceInfo resourceInfo, C1562040qdr c1562040qdr) throws JSONException {
        C1563330qfw c1563330qfw = new C1563330qfw();
        C1562850qfA c1562850qfALIZJ = LIZJ(resourceInfo, c1562040qdr);
        if (c1562850qfALIZJ instanceof C1562850qfA) {
            c1562850qfALIZJ.LJIILLIIL = true;
            c1562850qfALIZJ.LIZIZ = resourceInfo.getPipelineStatus();
        } else {
            if (c1562850qfALIZJ != null) {
            }
            return c1562850qfALIZJ;
        }
        c1562850qfALIZJ.LJIILIIL = resourceInfo.getPerformanceInfo();
        JSONObject performanceInfo = c1562850qfALIZJ.getPerformanceInfo();
        if (performanceInfo != null) {
            performanceInfo.put("me_total", c1563330qfw.LIZIZ());
        }
        return c1562850qfALIZJ;
    }

    public static C1562850qfA LIZJ(ResourceInfo resourceInfo, C1562040qdr c1562040qdr) {
        byte[] bArr;
        Integer num = c1562040qdr.LIZLLL;
        C1562850qfA c1562850qfA = null;
        if (num != null && num.intValue() == 2) {
            if (resourceInfo instanceof C1562850qfA) {
                resourceInfo.getClass();
            }
            C595820NIj.LIZIZ("MemoryLoader:return null because dynamic is 2", null, null, 6);
            return null;
        }
        if (c1562040qdr.getChannel().length() != 0 && c1562040qdr.getBundle().length() != 0) {
            C1562370qeO c1562370qeO = C1563460qg9.LIZ;
            String strLIZ = C1562210qe8.LIZ(c1562040qdr);
            ResourceInfo resourceInfo2 = c1562370qeO.LIZIZ.get(strLIZ);
            if (resourceInfo2 != null) {
                c1562850qfA = new C1562850qfA(resourceInfo2.getSrcUri(), 0L, 2046);
                c1562850qfA.LJFF = resourceInfo2.getFilePath();
                c1562850qfA.LJI = resourceInfo2.LJI;
                c1562850qfA.LJII = resourceInfo2.getFrom();
                c1562850qfA.LJIIIIZZ = resourceInfo2.isCache();
                c1562850qfA.LJIIIZ = resourceInfo2.LJIIIZ;
                c1562850qfA.LJIIJ = resourceInfo2.LJIIJ;
                c1562850qfA.LJIIJJI = resourceInfo2.LJIIJJI;
                if (resourceInfo2 instanceof C1562850qfA) {
                    C1562850qfA c1562850qfA2 = (C1562850qfA) resourceInfo2;
                    c1562850qfA.LJIIZILJ = c1562850qfA2.LJIIZILJ;
                    c1562850qfA.LJIILL = c1562850qfA2.LJIILL;
                    c1562850qfA.LJIJ = c1562850qfA2.LJIJ;
                }
                c1562850qfA.LJIIL = resourceInfo2.LJIIL;
                c1562850qfA.LIZ = resourceInfo2.getWebResourceResponse();
                c1562850qfA.LJIILL = strLIZ;
                C1562380qeP c1562380qeP = c1562370qeO.LIZ;
                if (c1562380qeP != null && (bArr = c1562380qeP.get(strLIZ)) != null) {
                    c1562850qfA.LJIIJ = new ByteArrayInputStream(bArr);
                }
            }
            return c1562850qfA;
        }
        if (resourceInfo instanceof C1562850qfA) {
            resourceInfo.getClass();
        }
        C595820NIj.LIZIZ("MemoryLoader:return null because channel or bundle is empty", null, null, 6);
        return null;
    }

    @Override // X.AbstractC1562920qfH
    public final void LIZ(ResourceInfo resourceInfo, C1562040qdr c1562040qdr, Function1<? super ResourceInfo, Unit> function1, Function1<? super Throwable, Unit> function12) throws JSONException, IOException {
        C1563330qfw c1563330qfw = new C1563330qfw();
        C1562850qfA c1562850qfALIZJ = LIZJ(resourceInfo, c1562040qdr);
        if (c1562850qfALIZJ == null) {
            JSONObject performanceInfo = resourceInfo.getPerformanceInfo();
            if (performanceInfo != null) {
                performanceInfo.put("me_total", c1563330qfw.LIZIZ());
            }
            JSONArray pipelineStatus = resourceInfo.getPipelineStatus();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("name", "Memory");
            jSONObject.put("status", "fail");
            jSONObject.put("message", "not found");
            pipelineStatus.put(jSONObject);
            function12.invoke(new Throwable("memory loader return null"));
            return;
        }
        c1562850qfALIZJ.LJIILLIIL = true;
        c1562850qfALIZJ.LJIILIIL = resourceInfo.getPerformanceInfo();
        JSONObject performanceInfo2 = c1562850qfALIZJ.getPerformanceInfo();
        if (performanceInfo2 != null) {
            performanceInfo2.put("me_total", c1563330qfw.LIZIZ());
        }
        InputStream inputStreamLIZJ = c1562850qfALIZJ.LIZJ();
        if (inputStreamLIZJ != null && inputStreamLIZJ.available() > 0) {
            try {
                if (c1562850qfALIZJ.getFrom() != ResourceFrom.BUILTIN && inputStreamLIZJ != null) {
                    inputStreamLIZJ.close();
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ly.hy.res2.loa.mem27", "loasinn", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            JSONArray pipelineStatus2 = resourceInfo.getPipelineStatus();
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("name", "Memory");
            jSONObject2.put("status", "success");
            pipelineStatus2.put(jSONObject2);
            resourceInfo.LIZIZ = pipelineStatus2;
            c1562850qfALIZJ.LIZIZ = resourceInfo.getPipelineStatus();
            function1.invoke(c1562850qfALIZJ);
            return;
        }
        boolean z = resourceInfo instanceof C1562850qfA;
        JSONArray pipelineStatus3 = resourceInfo.getPipelineStatus();
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put("name", "Memory");
        jSONObject3.put("status", "failed");
        jSONObject3.put("message", "size 0");
        pipelineStatus3.put(jSONObject3);
        resourceInfo.LIZIZ = pipelineStatus3;
        function12.invoke(new Throwable("memory loader size is 0"));
    }
}
