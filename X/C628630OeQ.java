package X;

import O.O;
import android.content.Context;
import android.os.Bundle;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.InstanceCreator;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxH;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;
import java.lang.reflect.Type;
import org.json.JSONObject;

/* renamed from: X.0OeQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C628630OeQ {
    public Context LIZIZ;
    public JSONObject LIZJ;
    public boolean LJFF;
    public Gson LJII;
    public final C628920Oet LIZ = new C628920Oet();
    public int LIZLLL = OpenOptimizeTakePhotoMaxW.OPTION_W;
    public int LJ = OpenOptimizeTakePhotoMaxH.OPTION_H;
    public boolean LJI = false;

    public final C628640OeR LIZIZ() {
        return this.LIZ.LIZIZ.LJIILL;
    }

    public final int LIZJ() {
        return LIZLLL().LIZ;
    }

    public final C628530OeG LIZLLL() {
        return this.LIZ.LIZ.LIZ;
    }

    public final int LJ() {
        return LIZLLL().LIZIZ;
    }

    public final int LJFF() {
        return this.LIZ.LIZIZ.LJIIIZ;
    }

    public final void LJI(String str) {
        int i;
        if (str != null && !str.isEmpty()) {
            if (this.LJII == null) {
                GsonBuilder gsonBuilder = new GsonBuilder();
                final C628920Oet c628920Oet = this.LIZ;
                gsonBuilder.registerTypeAdapter(C628920Oet.class, new InstanceCreator<C628920Oet>() { // from class: X.0Of9
                    @Override // com.google.gson.InstanceCreator
                    public final C628920Oet createInstance(Type type) {
                        return c628920Oet;
                    }
                });
                final C628970Oey c628970Oey = c628920Oet.LIZ;
                gsonBuilder.registerTypeAdapter(C628970Oey.class, new InstanceCreator<C628970Oey>() { // from class: X.0Of8
                    @Override // com.google.gson.InstanceCreator
                    public final C628970Oey createInstance(Type type) {
                        return c628970Oey;
                    }
                });
                gsonBuilder.registerTypeAdapter(C628530OeG.class, new InstanceCreator<C628530OeG>() { // from class: X.0Of6
                    @Override // com.google.gson.InstanceCreator
                    public final C628530OeG createInstance(Type type) {
                        return c628970Oey.LIZ;
                    }
                });
                final C628620OeP c628620OeP = c628920Oet.LIZIZ;
                gsonBuilder.registerTypeAdapter(C628620OeP.class, new InstanceCreator<C628620OeP>() { // from class: X.0OfA
                    @Override // com.google.gson.InstanceCreator
                    public final C628620OeP createInstance(Type type) {
                        return c628620OeP;
                    }
                });
                gsonBuilder.registerTypeAdapter(C628640OeR.class, new InstanceCreator<C628640OeR>() { // from class: X.0Of7
                    @Override // com.google.gson.InstanceCreator
                    public final C628640OeR createInstance(Type type) {
                        return c628620OeP.LJIILL;
                    }
                });
                this.LJII = gsonBuilder.create();
            }
            try {
                ALogger.i("LiveStreamBuilder", "before fetchStrategyCenterConfig sdkparams:".concat(str));
                JSONObject jSONObject = new JSONObject(str);
                this.LJII.fromJson(str, C628920Oet.class);
                ALogger.i("LiveStreamBuilder", O.C("after fetchStrategyCenterConfig sdkparams:", new Gson().toJson(this.LIZ)));
                this.LIZJ = jSONObject;
                C628620OeP c628620OeP2 = this.LIZ.LIZIZ;
                int i2 = c628620OeP2.LIZ;
                if (i2 > 0 && (i = c628620OeP2.LIZIZ) > 0) {
                    if (c628620OeP2.LJIILIIL == 1) {
                        this.LIZLLL = i2;
                        this.LJ = i;
                    }
                    if (this.LIZLLL > this.LJ) {
                        this.LIZLLL = Math.max(i2, i);
                        this.LJ = Math.min(c628620OeP2.LIZ, c628620OeP2.LIZIZ);
                    } else {
                        this.LIZLLL = Math.min(i2, i);
                        this.LJ = Math.max(c628620OeP2.LIZ, c628620OeP2.LIZIZ);
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.vid.liv441", "set3sdp", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                ALogger.e("LiveStreamBuilder", "parse sdkParams json failed", e);
            }
        }
    }

    public static int LIZ(Bundle bundle, String str, int i, Boolean[] boolArr) {
        int i2;
        if (bundle.containsKey(str) && i != (i2 = bundle.getInt(str))) {
            boolArr[0] = Boolean.TRUE;
            return i2;
        }
        return i;
    }
}
