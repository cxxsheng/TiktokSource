package X;

import com.ss.avframework.effect.IVideoEffectProcessor;
import com.ss.avframework.livestreamv2.render.IRenderFilter;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0OjJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C631660OjJ implements InterfaceC907550ZcE {
    public final IRenderFilter a;

    @Override // X.InterfaceC907550ZcE, X.InterfaceC406280Fpf
    /* renamed from: LIZIZ, reason: merged with bridge method [inline-methods] */
    public IRenderFilter LIZ() {
        return this.a;
    }

    @Override // X.InterfaceC907550ZcE
    public void release() {
        LIZ().release();
    }

    @Override // X.InterfaceC907550ZcE
    public int getStatus() {
        return LIZ().getStatus();
    }

    @Override // X.InterfaceC907550ZcE
    public boolean isEnable() {
        return LIZ().isEnable();
    }

    @Override // X.InterfaceC907550ZcE
    public boolean isSingleInputMode() {
        return LIZ().isSingleInputMode();
    }

    @Override // X.InterfaceC907550ZcE
    public InterfaceC631670OjK getVideoEffectManager() {
        IVideoEffectProcessor videoEffectManager = LIZ().getVideoEffectManager();
        if (videoEffectManager != null) {
            return new C629920OgV(videoEffectManager);
        }
        return null;
    }

    @Override // X.InterfaceC907550ZcE
    public void setEnable(boolean z) {
        LIZ().setEnable(z);
    }

    @Override // X.InterfaceC907550ZcE
    public void setSingleInputMode(boolean z) {
        LIZ().setSingleInputMode(z);
    }

    public C631660OjJ(IRenderFilter real) {
        Intrinsics.checkNotNullParameter(real, "real");
        this.a = real;
    }

    @Override // X.InterfaceC907550ZcE
    public void LJJLIL(AbstractC643780P6v abstractC643780P6v) {
        Object objLIZ;
        IRenderFilter iRenderFilterLIZ = LIZ();
        IRenderFilter.RequireLayoutUpdate requireLayoutUpdate = null;
        if (abstractC643780P6v != null) {
            objLIZ = abstractC643780P6v.LIZ();
        } else {
            objLIZ = null;
        }
        if (objLIZ instanceof IRenderFilter.RequireLayoutUpdate) {
            requireLayoutUpdate = (IRenderFilter.RequireLayoutUpdate) objLIZ;
        }
        iRenderFilterLIZ.requireNewLayoutUpdate(requireLayoutUpdate);
    }

    @Override // X.InterfaceC907550ZcE
    public void setMixOutput(int i, int i2) {
        LIZ().setMixOutput(i, i2);
    }
}
