package X;

import android.text.TextUtils;
import com.ss.android.ugc.aweme.simkit.api.IPlayListener;
import com.ss.android.ugc.aweme.video.PlayRequest;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayer;
import com.ss.android.ugc.playerkit.model.MediaError;
import com.ss.android.ugc.playerkit.radar.SimRadar;
import org.json.JSONObject;

/* renamed from: X.13eb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20103813eb extends AbstractC20103013eT {
    public InterfaceC20076613aD LJ;
    public ISimPlayer LJFF;
    public final C20103413eX LJI = new C1312200k8t() { // from class: X.13eX
        @Override // X.C1312200k8t, com.ss.android.ugc.aweme.simkit.api.IPlayListener
        public /* bridge */ /* synthetic */ void onPlayerInternalEvent(String str, int i, JSONObject jSONObject) {
            IPlayListener.CC.$default$onPlayerInternalEvent(this, str, i, jSONObject);
        }

        @Override // X.C1312200k8t, com.ss.android.ugc.aweme.simkit.api.IPlayListener
        public final void onPlayFailed(String str, MediaError mediaError) {
            InterfaceC20076613aD interfaceC20076613aD;
            PlayRequest playRequestLJ;
            C20103813eb c20103813eb = this.a;
            c20103813eb.getClass();
            if (TextUtils.isEmpty(str) || (interfaceC20076613aD = c20103813eb.LJ) == null || !TextUtils.equals(interfaceC20076613aD.getKey(), str) || 1 != mediaError.codecType || (playRequestLJ = C13ZU.LJ(C13ZU.LIZ(this.a.LJ, null))) == null) {
                return;
            }
            SimRadar.keyScan("ByteVC1RetryPlayHook", "onPlayFailed-retry-with-264", new Object[0]);
            this.a.LJFF.prepare(playRequestLJ);
        }
    };

    @Override // X.AbstractC20103013eT
    public final boolean LJIIL() {
        return true;
    }

    @Override // X.AbstractC20103013eT, X.InterfaceC20103613eZ
    public final IPlayListener LIZJ() {
        return this.LJI;
    }

    @Override // X.AbstractC20103013eT, X.InterfaceC20103613eZ
    public final void release() {
        super.release();
        this.LJ = null;
        this.LJFF = null;
    }

    @Override // X.AbstractC20103013eT, X.InterfaceC20103613eZ
    public final void LIZ(InterfaceC20076613aD interfaceC20076613aD) {
        this.LJ = interfaceC20076613aD;
    }

    @Override // X.AbstractC20103013eT
    public final void LJIIIIZZ(ISimPlayer iSimPlayer) {
        this.LJFF = iSimPlayer;
    }
}
