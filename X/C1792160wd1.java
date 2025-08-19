package X;

import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.TextureView;
import android.view.View;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0wd1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1792160wd1 implements InterfaceC1778670wHG {
    public final float LIZ;
    public final Surface LIZIZ;
    public View.OnTouchListener LIZJ;
    public int LIZLLL;
    public int LJ;
    public final SurfaceHolderC1792190wd4 LJFF;

    @Override // X.InterfaceC1778670wHG
    public final float getDensity() {
        return this.LIZ;
    }

    @Override // X.InterfaceC1778670wHG
    public final int getHeight() {
        return this.LJ;
    }

    @Override // X.InterfaceC1778670wHG
    public final SurfaceHolder getHolder() {
        return this.LJFF;
    }

    @Override // X.InterfaceC1778670wHG
    public final int getWidth() {
        return this.LIZLLL;
    }

    @Override // X.InterfaceC1778670wHG
    public final void LIZ(ViewOnTouchListenerC1778660wHF viewOnTouchListenerC1778660wHF) {
        this.LIZJ = viewOnTouchListenerC1778660wHF;
    }

    public C1792160wd1(float f, TextureView textureView) {
        Intrinsics.checkNotNullParameter(textureView, "textureView");
        this.LIZ = f;
        this.LIZIZ = new Surface(textureView.getSurfaceTexture());
        this.LIZLLL = 0;
        this.LJ = 0;
        this.LJFF = new SurfaceHolderC1792190wd4(this);
    }
}
