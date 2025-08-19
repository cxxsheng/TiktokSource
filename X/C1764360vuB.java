package X;

import com.bytedance.creativex.camerakit.camera.recorder.VERecordPreInitManager;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: X.0vuB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1764360vuB implements InterfaceC1763150vsE {
    public final CopyOnWriteArrayList<AbstractC1764420vuH> LIZ = new CopyOnWriteArrayList<>();
    public volatile InterfaceC1763150vsE LIZIZ;
    public volatile boolean LIZJ;

    @Override // X.InterfaceC1763140vsD
    public final void LIZIZ(boolean z) {
        InterfaceC1763150vsE interfaceC1763150vsE = this.LIZIZ;
        if (interfaceC1763150vsE != null) {
            interfaceC1763150vsE.LIZIZ(z);
            return;
        }
        CopyOnWriteArrayList<AbstractC1764420vuH> copyOnWriteArrayList = this.LIZ;
        C1764410vuG c1764410vuG = new C1764410vuG(z);
        C705580RfF c705580RfF = C705580RfF.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VERecordPreInitManager, send: HardEncoderInitState=");
        sb.append(c1764410vuG);
        c705580RfF.LIZ(StringBuilderCache.release(sb));
        copyOnWriteArrayList.add(c1764410vuG);
    }

    @Override // X.InterfaceC1763140vsD
    public final void LIZJ(int i, String str) {
        InterfaceC1763150vsE interfaceC1763150vsE = this.LIZIZ;
        if (interfaceC1763150vsE != null) {
            interfaceC1763150vsE.LIZJ(i, str);
            return;
        }
        CopyOnWriteArrayList<AbstractC1764420vuH> copyOnWriteArrayList = this.LIZ;
        C1764400vuF c1764400vuF = new C1764400vuF(i, str);
        C705580RfF c705580RfF = C705580RfF.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VERecordPreInitManager, send: NativeInitState=");
        sb.append(c1764400vuF);
        c705580RfF.LIZ(StringBuilderCache.release(sb));
        copyOnWriteArrayList.add(c1764400vuF);
    }

    @Override // X.InterfaceC1763150vsE
    public final void onInfo(int i, int i2, String str) {
        if (i == 1000) {
            this.LIZJ = true;
        }
        C705580RfF c705580RfF = C705580RfF.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VERecordPreInitManager, send: infoType=");
        sb.append(i);
        sb.append(", ext=");
        sb.append(i2);
        sb.append(", msg=");
        sb.append(str);
        c705580RfF.LIZ(StringBuilderCache.release(sb));
        InterfaceC1763150vsE interfaceC1763150vsE = this.LIZIZ;
        if (interfaceC1763150vsE != null) {
            interfaceC1763150vsE.onInfo(i, i2, str);
            return;
        }
        CopyOnWriteArrayList<AbstractC1764420vuH> copyOnWriteArrayList = this.LIZ;
        C1764380vuD c1764380vuD = new C1764380vuD(i, i2, null, str, null);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("VERecordPreInitManager, send: InfoState=");
        sb2.append(c1764380vuD);
        c705580RfF.LIZ(StringBuilderCache.release(sb2));
        copyOnWriteArrayList.add(c1764380vuD);
        if (i != 1000) {
            return;
        }
        VERecordPreInitManager.LJ(null, true);
    }
}
