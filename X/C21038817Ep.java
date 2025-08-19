package X;

import Y.AObjectS134S0000000_43;
import android.graphics.RectF;
import com.bytedance.android.live.link.player.DeviceType;
import com.bytedance.android.live.revenue.common.player.vendor.link.RevSeiFrame;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.17Ep, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21038817Ep implements InterfaceC21038517Em {
    public int LIZ;
    public int LIZIZ;
    public int LIZJ;
    public int LIZLLL;
    public C17DR LJ = C17DV.LIZ;
    public DeviceType LJFF = DeviceType.NORMAL_MOBILE;
    public boolean LJI = true;
    public boolean LJII;
    public boolean LJIIIIZZ;
    public boolean LJIIIZ;
    public RevSeiFrame LJIIJ;
    public C21038917Eq LJIIJJI;
    public int LJIIL;
    public InterfaceC21039017Er LJIILIIL;
    public float LJIILJJIL;
    public final C21039117Es LJIILL;

    @Override // X.InterfaceC21038517Em
    public final int LJIJJLI() {
        return this.LIZ;
    }

    @Override // X.InterfaceC21038517Em
    public final int getContainerHeight() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC21038517Em
    public final RectF LIZIZ() {
        RectF rectF;
        C21038917Eq c21038917Eq = this.LJIIJJI;
        if (c21038917Eq == null || (rectF = c21038917Eq.LIZ) == null) {
            return new RectF(0.0f, 0.0f, 0.0f, 0.0f);
        }
        return rectF;
    }

    @Override // X.InterfaceC21038517Em
    public final C17FV LIZ() {
        C17FV c17fv;
        C21038917Eq c21038917Eq = this.LJIIJJI;
        if (c21038917Eq == null || (c17fv = c21038917Eq.LIZIZ) == null) {
            return new C17FW(1.0f, 0, 0.0f);
        }
        return c17fv;
    }

    public C21038817Ep() {
        Lazy<RevSeiFrame> lazy = RevSeiFrame.LJJIIJ;
        this.LJIIJ = RevSeiFrame.LJJIIJ.getValue();
        this.LJIILJJIL = 1.0f;
        this.LJIILL = new C21039117Es(new AObjectS134S0000000_43(58));
    }

    public final void LIZJ() {
        boolean z;
        C21038917Eq c21038917Eq;
        Object next;
        RectF rectFLIZIZ;
        C17DR c17dr = this.LJ;
        boolean zLIZ = C17DP.LIZ(this.LJFF);
        DeviceType deviceType = this.LJFF;
        Intrinsics.checkNotNullParameter(deviceType, "<this>");
        if (deviceType == DeviceType.FOLD_FULL) {
            z = true;
        } else {
            z = false;
        }
        C17FS c17fs = new C17FS(zLIZ, z, this.LJI, this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJIIL, this.LJIIJ, this.LJII, this.LJIIIIZZ, this.LJIIIZ);
        C21039117Es c21039117Es = this.LJIILL;
        c21039117Es.getClass();
        Iterator it = ((ArrayList) c21039117Es.LIZ).iterator();
        while (true) {
            c21038917Eq = null;
            if (it.hasNext()) {
                next = it.next();
                if (((InterfaceC21039017Er) next).LIZJ(c17fs)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        this.LJIILIIL = (InterfaceC21039017Er) next;
        if (Intrinsics.areEqual(c17dr, C17DV.LIZ)) {
            InterfaceC21039017Er interfaceC21039017Er = this.LJIILIIL;
            if (interfaceC21039017Er != null) {
                c21038917Eq = interfaceC21039017Er.LIZ(c17fs);
            }
        } else if (c17dr instanceof C17DO) {
            RectF rectF = ((C17DO) c17dr).LIZ;
            InterfaceC21039017Er interfaceC21039017Er2 = this.LJIILIIL;
            if (interfaceC21039017Er2 != null && (rectFLIZIZ = interfaceC21039017Er2.LIZIZ(c17fs)) != null) {
                C21038717Eo c21038717Eo = new C21038717Eo(rectF);
                float fCenterX = rectFLIZIZ.centerX();
                float fCenterY = rectFLIZIZ.centerY();
                float fWidth = (rectFLIZIZ.width() * this.LJIILJJIL) / 2.0f;
                float fHeight = (rectFLIZIZ.height() * this.LJIILJJIL) / 2.0f;
                c21038917Eq = new C21038917Eq(new RectF(RangesKt___RangesKt.coerceAtLeast(fCenterX - fWidth, 0.0f), RangesKt___RangesKt.coerceAtLeast(fCenterY - fHeight, 0.0f), RangesKt___RangesKt.coerceAtMost(fCenterX + fWidth, 1.0f), RangesKt___RangesKt.coerceAtMost(fCenterY + fHeight, 1.0f)), c21038717Eo, null);
            }
        } else {
            throw new NoWhenBranchMatchedException();
        }
        this.LJIIJJI = c21038917Eq;
    }
}
