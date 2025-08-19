package X;

import com.bytedance.android.live.base.model.user.FollowInfo;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nV8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1441310nV8 implements InterfaceC1438060nPt {
    public InterfaceC1441300nV7 LIZJ;
    public int LIZLLL;
    public boolean LJ;
    public int LJI;
    public int LJII;
    public final ArrayList<C1441350nVC> LIZ = new ArrayList<>();
    public final HashMap<String, C1441350nVC> LIZIZ = new HashMap<>();
    public final int LJFF = 30;
    public final C1441340nVB LJIIIIZZ = new C1441340nVB("接收全部开播通知");
    public final C1441340nVB LJIIIZ = new C1441340nVB("关闭通知");

    @Override // X.InterfaceC1438060nPt
    public final void onFailure() {
    }

    public final void LIZ(C1441380nVF c1441380nVF, boolean z) {
        int i = this.LJI;
        if (i == 0) {
            this.LIZ.add(0, c1441380nVF);
            this.LIZ.add(0, this.LJIIIIZZ);
        } else if (z) {
            this.LIZ.add(1, c1441380nVF);
        } else {
            this.LIZ.add(i + 1, c1441380nVF);
        }
        this.LIZIZ.put(c1441380nVF.LIZLLL(), c1441380nVF);
        this.LJI++;
    }

    public final void LIZIZ(C1441380nVF c1441380nVF, boolean z) {
        int i;
        if (this.LJII == 0) {
            this.LIZ.add(this.LJIIIZ);
        }
        if (z) {
            int i2 = this.LJI;
            if (i2 > 0) {
                i = 1;
            } else {
                i = 0;
            }
            this.LIZ.add(i2 + i + 1, c1441380nVF);
        } else {
            this.LIZ.add(c1441380nVF);
        }
        this.LIZIZ.put(c1441380nVF.LIZLLL(), c1441380nVF);
        this.LJII++;
    }

    @Override // X.InterfaceC1438060nPt
    public final void onSuccess(String anchorId, long j) {
        boolean z;
        Intrinsics.checkNotNullParameter(anchorId, "anchorId");
        C1441350nVC c1441350nVC = this.LIZIZ.get(anchorId);
        if (c1441350nVC == null) {
            return;
        }
        if (c1441350nVC instanceof C1441380nVF) {
            C1441380nVF c1441380nVF = (C1441380nVF) c1441350nVC;
            FollowInfo followInfoLIZIZ = c1441380nVF.LIZIZ();
            if (followInfoLIZIZ != null && followInfoLIZIZ.getPushStatus() == j) {
                return;
            }
            FollowInfo followInfoLIZIZ2 = c1441380nVF.LIZIZ();
            if (followInfoLIZIZ2 != null && followInfoLIZIZ2.getPushStatus() == 1) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                this.LIZ.remove(c1441380nVF);
                this.LIZIZ.remove(c1441380nVF.LIZLLL());
                int i = this.LJI - 1;
                this.LJI = i;
                if (i == 0) {
                    this.LIZ.remove(this.LJIIIIZZ);
                }
            } else {
                FollowInfo followInfoLIZIZ3 = c1441380nVF.LIZIZ();
                if (followInfoLIZIZ3 != null && followInfoLIZIZ3.getPushStatus() == 3) {
                    this.LIZ.remove(c1441380nVF);
                    this.LIZIZ.remove(c1441380nVF.LIZLLL());
                    int i2 = this.LJII - 1;
                    this.LJII = i2;
                    if (i2 == 0) {
                        this.LIZ.remove(this.LJIIIZ);
                    }
                }
            }
            FollowInfo followInfoLIZIZ4 = c1441380nVF.LIZIZ();
            if (followInfoLIZIZ4 != null) {
                followInfoLIZIZ4.setPushStatus(j);
            }
            if (j == 1) {
                LIZ(c1441380nVF, true);
            } else if (j == 3) {
                LIZIZ(c1441380nVF, true);
            }
            if (this.LIZ.size() == 0) {
                C1407890mdE.LIZIZ();
            }
        }
        InterfaceC1441300nV7 interfaceC1441300nV7 = this.LIZJ;
        if (interfaceC1441300nV7 != null) {
            interfaceC1441300nV7.LIZ(this.LIZ, this.LJ);
        }
    }
}
