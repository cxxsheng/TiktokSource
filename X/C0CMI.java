package X;

import android.content.Context;
import android.view.Surface;
import com.bytedance.android.live.liveinteract.model.LinkScreenCastType;
import com.ss.avframework.engine.IShortVideoPushManager;
import java.lang.ref.WeakReference;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* renamed from: X.0CMI, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0CMI implements InterfaceC1477200oR1 {
    public Function2<? super Integer, ? super Integer, Unit> LIZ;
    public WeakReference<C0CBI> LIZJ;
    public WeakReference<Context> LIZLLL;
    public Surface LJI;
    public IShortVideoPushManager LJII;
    public C0CMM LJIIIIZZ;
    public int LJIIJ;
    public int LJIIJJI;
    public int LJIIL;
    public int LJIILIIL;
    public float LJIILJJIL;
    public float LJIILL;
    public float LJIILLIIL;
    public float LJIIZILJ;
    public C0POG LJIJ;
    public float LJIJI;
    public float LJIJJ;
    public float LJIJJLI;
    public float LJIL;
    public boolean LJJI;
    public boolean LJJIFFI;
    public int LJJII;
    public String LIZIZ = "";
    public String LJ = "";
    public LinkScreenCastType LJFF = LinkScreenCastType.CAST_TYPE_UNKNOWN;
    public int LJIIIZ = 1;
    public int LJJ = 2;

    @Override // X.InterfaceC1477200oR1
    public final void LIZ(float f, float f2, float f3, float f4, int i, int i2) {
    }

    @Override // X.InterfaceC1477200oR1
    public final void pause() {
    }

    @Override // X.InterfaceC1477200oR1
    public final void resume() {
    }

    public static float LIZLLL() {
        Integer numLJI = C309430Bxq.LJI();
        if (numLJI != null) {
            if (numLJI.intValue() == 1) {
                return 0.7375f;
            }
            if (numLJI.intValue() == 3) {
                return 0.5f;
            }
            return 1.0f;
        }
        return 1.0f;
    }

    public static float LJFF() {
        Integer numLJI = C309430Bxq.LJI();
        if (numLJI != null) {
            if (numLJI.intValue() == 1) {
                return 0.7815f;
            }
            if (numLJI.intValue() == 3) {
                return 0.5f;
            }
            return 1.0f;
        }
        return 1.0f;
    }

    public static float LJ() {
        Integer numLJI = C309430Bxq.LJI();
        if (numLJI != null) {
            if (numLJI.intValue() == 1) {
                return 0.2625f;
            }
            if (numLJI.intValue() == 3) {
                return ((Number) C0Q6W.LJJJJLL.getValue(null, C0Q6W.LIZ[48])).floatValue();
            }
            return 1.0f;
        }
        return 1.0f;
    }

    /* JADX WARN: Removed duplicated region for block: B:75:0x0187  */
    @Override // X.InterfaceC1477200oR1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(boolean r19) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 396
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0CMI.LIZJ(boolean):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x029c  */
    /* JADX WARN: Type inference failed for: r0v10, types: [X.0CMM] */
    @Override // X.InterfaceC1477200oR1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(X.C639220OvV r22) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 681
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0CMI.LIZIZ(X.0OvV):void");
    }
}
