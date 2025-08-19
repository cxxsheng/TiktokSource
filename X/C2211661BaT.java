package X;

import android.text.TextUtils;
import com.byted.cast.common.CastLogger;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.IOException;

/* renamed from: X.1BaT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public class C2211661BaT implements InterfaceC2211691BaW {
    public final /* synthetic */ String LIZ;
    public final /* synthetic */ boolean LIZIZ;
    public final /* synthetic */ C2211651BaS LIZJ;

    @Override // X.InterfaceC2211691BaW
    public final void onDisconnected() {
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [X.1BaU] */
    @Override // X.InterfaceC2211691BaW
    public final void onConnected() throws IOException {
        if (TextUtils.isEmpty(this.LIZ)) {
            this.LIZJ.LJJIIJ.d(C2211651BaS.LJJIIZ, " sendCmd msg is null");
            return;
        }
        C2211651BaS c2211651BaS = this.LIZJ;
        if (c2211651BaS.LJJIIJZLJL == null) {
            c2211651BaS.LJJIIJZLJL = new InterfaceC460220HuT() { // from class: X.1BaU
                @Override // X.InterfaceC460220HuT
                public final void onSuccess() {
                    this.LIZ.LIZJ.LJJIIJ.d(C2211651BaS.LJJIIZ, " send msg success ");
                    this.LIZ.LIZJ.LJJIII.LJII.LIZJ = System.currentTimeMillis();
                }

                @Override // X.InterfaceC460220HuT
                public final void LIZ(int i, String str, boolean z) {
                    CastLogger castLogger = this.LIZ.LIZJ.LJJIIJ;
                    String str2 = C2211651BaS.LJJIIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(" send msg failed errCode ");
                    sb.append(i);
                    sb.append(" errDesc ");
                    sb.append(str);
                    castLogger.d(str2, StringBuilderCache.release(sb));
                    if (z) {
                        C2211741Bab c2211741Bab = this.LIZ.LIZJ.LJJIII;
                        if (c2211741Bab != null) {
                            c2211741Bab.LIZ();
                        }
                        C2211661BaT c2211661BaT = this.LIZ;
                        c2211661BaT.LIZJ.LJIJI(i, str, c2211661BaT.LIZ);
                    }
                }
            };
        }
        C2211741Bab c2211741Bab = c2211651BaS.LJJIII;
        String str = this.LIZ;
        boolean z = this.LIZIZ;
        C2211671BaU c2211671BaU = c2211651BaS.LJJIIJZLJL;
        c2211741Bab.getClass();
        RunnableC460210HuS runnableC460210HuS = new RunnableC460210HuS(c2211741Bab.LIZ, c2211741Bab.LIZLLL, str, z);
        runnableC460210HuS.d = c2211671BaU;
        runnableC460210HuS.run();
    }

    @Override // X.InterfaceC2211691BaW
    public final void onError(int i, String str) {
        this.LIZJ.LJIJI(i, str, this.LIZ);
    }

    public C2211661BaT(C2211651BaS c2211651BaS, String str, boolean z) {
        this.LIZJ = c2211651BaS;
        this.LIZ = str;
        this.LIZIZ = z;
    }
}
