package X;

import Y.ARunnableS90S0300000_40;
import android.graphics.SurfaceTexture;
import android.text.TextUtils;
import android.view.Surface;
import com.ss.android.ugc.aweme.player.sdk.impl.SimplifyPlayerImpl;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.playerkit.radar.SimRadar;

/* renamed from: X.13aF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public class C20076813aF implements InterfaceC20176913qO {
    public final /* synthetic */ SimplifyPlayerImpl a;

    @Override // X.InterfaceC20176913qO
    public final /* synthetic */ void onSurfaceAvailable(int i, int i2) {
    }

    @Override // X.InterfaceC20176913qO
    public final /* synthetic */ void onSurfaceDestroyed() {
    }

    @Override // X.InterfaceC20176913qO
    public final void onSurfaceDestroyed(InterfaceC20093313cu interfaceC20093313cu, Surface surface) {
    }

    @Override // X.InterfaceC20176913qO
    public final /* synthetic */ void onSurfaceTextureSizeChanged(int i, int i2) {
    }

    @Override // X.InterfaceC20176913qO
    public final void onSurfaceTextureSizeChanged(InterfaceC20093313cu interfaceC20093313cu, Surface surface, int i, int i2) {
    }

    @Override // X.InterfaceC20176913qO
    public final void onSurfaceTextureUpdated(InterfaceC20093313cu interfaceC20093313cu, SurfaceTexture surfaceTexture) {
    }

    @Override // X.InterfaceC20176913qO
    public final /* synthetic */ void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    public C20076813aF(SimplifyPlayerImpl simplifyPlayerImpl) {
        this.a = simplifyPlayerImpl;
    }

    @Override // X.InterfaceC20176913qO
    public final void onSurfaceAvailable(InterfaceC20093313cu interfaceC20093313cu, Surface surface, int i, int i2) {
        this.a.LJJZZIII();
        if (this.a.f == null && surface != null && interfaceC20093313cu != null && !TextUtils.isEmpty(this.a.g)) {
            String sourceId = interfaceC20093313cu.getSourceId();
            if (TextUtils.isEmpty(sourceId)) {
                sourceId = interfaceC20093313cu.LIZIZ();
            }
            if (TextUtils.isEmpty(sourceId)) {
                return;
            }
            if (TextUtils.equals(sourceId, this.a.g) || TextUtils.equals(sourceId, this.a.h) || TextUtils.equals(sourceId, this.a.I)) {
                SimRadar.keyScan(this.a, "onSurfaceAvailable: auto set surface", new Object[0]);
                TransmitHandler transmitHandler = this.a.B;
                if (transmitHandler == null) {
                    if (C13XX.LIZLLL(interfaceC20093313cu.LIZ())) {
                        this.a.setSurface(surface);
                        return;
                    }
                    return;
                }
                transmitHandler.post(new ARunnableS90S0300000_40(this, interfaceC20093313cu, surface, 2));
            }
        }
    }
}
