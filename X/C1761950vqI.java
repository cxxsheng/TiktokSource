package X;

import android.os.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.vesdk.TERecorder;
import com.ss.android.vesdk.VEDuetLayout;
import com.ss.android.vesdk.VEDuetSettings;
import com.ss.android.vesdk.VEInfo;
import com.ss.android.vesdk.VESize;
import com.ss.android.vesdk.filterparam.VEVideoEffectStreamFilterParam;
import com.ss.android.vesdk.filterparam.VEVideoTransformFilterParam;
import org.json.JSONException;

/* renamed from: X.0vqI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1761950vqI extends C1761960vqJ {
    public final VESize LJIIL;

    @Override // X.C1761960vqJ, X.InterfaceC1762730vrY
    public final synchronized void onDestroy() {
        VESize vESize = this.LJIIL;
        vESize.width = 0;
        vESize.height = 0;
        super.onDestroy();
    }

    @Override // X.C1761960vqJ
    public final void LJIIJJI() {
        VEVideoTransformFilterParam vEVideoTransformFilterParam = new VEVideoTransformFilterParam();
        vEVideoTransformFilterParam.filterName = "canvas blend";
        vEVideoTransformFilterParam.scaleFactor = 1.0f;
        vEVideoTransformFilterParam.transX = 0.0f;
        vEVideoTransformFilterParam.alpha = 1.0f;
        int i = this.LJIIIZ;
        if (i >= 0) {
            updateTrackFilterParam(i, vEVideoTransformFilterParam);
        } else {
            this.LJIIIZ = addTrackFilter(0, 0, vEVideoTransformFilterParam, -1, -1);
        }
    }

    @Override // X.C1761960vqJ
    public final void LJIILL(VEDuetLayout vEDuetLayout) {
        TERecorder tERecorder = this.LIZIZ;
        if (tERecorder == null) {
            C1765120vvP.LIZJ("TEDuetV2Proxy", "TERecorder is null.");
        } else {
            tERecorder.updateDuetLayout(vEDuetLayout);
        }
    }

    @Override // X.C1761960vqJ
    public final void LJIIL(int i) throws JSONException {
        int i2 = this.LJIIJ;
        if (i2 >= 0) {
            removeTrackFilter(i2);
            this.LJIIJ = -1;
        }
        VEVideoEffectStreamFilterParam vEVideoEffectStreamFilterParam = new VEVideoEffectStreamFilterParam();
        vEVideoEffectStreamFilterParam.a = 1;
        addTrackFilter(0, i, vEVideoEffectStreamFilterParam, -1, -1);
    }

    @Override // X.C1761960vqJ
    public final void LJIIIIZZ(Message message) {
        super.LJIIIIZZ(message);
        int i = message.what;
        int i2 = message.arg2;
        if (i == VEInfo.TE_INFO_DUET_DST_SIZE) {
            VESize vESize = this.LJIIL;
            int i3 = (i2 >> 15) & 65535;
            vESize.width = i3;
            int i4 = i2 & 65535;
            vESize.height = i4;
            if (i3 > 0 && i4 > 0) {
                TERecorder tERecorder = this.LIZIZ;
                if (tERecorder == null) {
                    C1765120vvP.LIZJ("TEDuetV2Proxy", "TERecorder is null.");
                    return;
                }
                tERecorder.changeVideoOutputSize(i3, i4);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("changeVideoOutputSize ");
                sb.append(this.LJIIL.width);
                sb.append(", ");
                sb.append(this.LJIIL.height);
                C1765120vvP.LJI("TEDuetV2Proxy", StringBuilderCache.release(sb));
            }
        }
    }

    public C1761950vqI(TERecorder tERecorder, VEDuetSettings vEDuetSettings, VESize vESize) {
        super(tERecorder, vEDuetSettings, vESize);
        this.LJIIL = new VESize(0, 0);
    }
}
