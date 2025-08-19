package X;

import com.bytedance.creativex.camerakit.camera.recorder.VERecordPreInitManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.vesdk.VERecorderCommonCallBack;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.0vuC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1764370vuC implements VERecorderCommonCallBack {
    public final List<AbstractC1764420vuH> a = new ArrayList();
    public volatile VERecorderCommonCallBack b;
    public volatile boolean c;

    public final void LIZ(C1764350vuA c1764350vuA) {
        double dDoubleValue;
        Iterator it = ((ArrayList) this.a).iterator();
        while (it.hasNext()) {
            AbstractC1764420vuH abstractC1764420vuH = (AbstractC1764420vuH) it.next();
            C705580RfF c705580RfF = C705580RfF.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("VERecordPreInitManager resumeState observer=");
            sb.append(abstractC1764420vuH);
            sb.append(", size=");
            sb.append(((ArrayList) this.a).size());
            c705580RfF.LIZ(StringBuilderCache.release(sb));
            if (abstractC1764420vuH instanceof C1764380vuD) {
                C1764380vuD c1764380vuD = (C1764380vuD) abstractC1764420vuH;
                int i = c1764380vuD.LIZ;
                int i2 = c1764380vuD.LIZIZ;
                Double d = c1764380vuD.LIZJ;
                if (d != null) {
                    dDoubleValue = d.doubleValue();
                } else {
                    dDoubleValue = 0.0d;
                }
                c1764350vuA.onInfo(i, i2, dDoubleValue, c1764380vuD.LIZLLL, c1764380vuD.LJ);
            } else if (abstractC1764420vuH instanceof C1764390vuE) {
                C1764390vuE c1764390vuE = (C1764390vuE) abstractC1764420vuH;
                c1764350vuA.onError(c1764390vuE.LIZ, c1764390vuE.LIZIZ, c1764390vuE.LIZJ, c1764390vuE.LIZLLL);
            }
        }
    }

    @Override // com.ss.android.vesdk.VERecorderCommonCallBack
    public final synchronized void onError(int i, int i2, double d, String str) {
        VERecorderCommonCallBack vERecorderCommonCallBack = this.b;
        if (vERecorderCommonCallBack != null) {
            vERecorderCommonCallBack.onError(i, i2, d, str);
        } else {
            List<AbstractC1764420vuH> list = this.a;
            C1764390vuE c1764390vuE = new C1764390vuE(i, i2, d, str);
            C705580RfF c705580RfF = C705580RfF.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("VERecordPreInitManager send: onError=");
            sb.append(c1764390vuE);
            c705580RfF.LIZ(StringBuilderCache.release(sb));
            ((ArrayList) list).add(c1764390vuE);
        }
    }

    @Override // com.ss.android.vesdk.VERecorderCommonCallBack
    public final synchronized void onInfo(int i, int i2, double d, String str, Object obj) {
        if (i == 1000) {
            this.c = true;
        }
        VERecorderCommonCallBack vERecorderCommonCallBack = this.b;
        if (vERecorderCommonCallBack != null) {
            vERecorderCommonCallBack.onInfo(i, i2, d, str, obj);
        } else {
            List<AbstractC1764420vuH> list = this.a;
            C1764380vuD c1764380vuD = new C1764380vuD(i, i2, Double.valueOf(d), str, obj);
            C705580RfF c705580RfF = C705580RfF.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("VERecordPreInitManager send: onInfo=");
            sb.append(c1764380vuD);
            c705580RfF.LIZ(StringBuilderCache.release(sb));
            ((ArrayList) list).add(c1764380vuD);
            if (i == 1000) {
                c705580RfF.LIZ("VERecordPreInitManager  tryStartCameraPreview::TET_RENDER_CREATED BizApiCommonCallBackProxy");
                VERecordPreInitManager.LJ(null, true);
            }
        }
    }
}
