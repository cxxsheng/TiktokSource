package X;

import android.content.Context;
import android.net.Uri;
import android.view.MotionEvent;
import android.view.TextureView;
import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.vesdk.VEEditor;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0w3a, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1770190w3a extends TextureView {
    public C1770240w3f a;
    public InterfaceC1770330w3o b;
    public C0MIA c;
    public int d;
    public int e;
    public Uri f;
    public int g;
    public int h;
    public boolean i;

    @Override // android.view.View
    public final boolean onTrackballEvent(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        return false;
    }

    public final boolean LIZ() {
        VEEditor vEEditor;
        C1770240w3f c1770240w3f = this.a;
        Intrinsics.checkNotNull(c1770240w3f);
        C1761130voy c1761130voy = c1770240w3f.LIZ;
        if (c1761130voy != null && (vEEditor = c1761130voy.LIZ) != null && vEEditor.prepare() == 0) {
            InterfaceC1770330w3o interfaceC1770330w3o = this.b;
            if (interfaceC1770330w3o != null) {
                Intrinsics.checkNotNull(interfaceC1770330w3o);
                interfaceC1770330w3o.onPrepared();
            }
            int i = this.g;
            if (i != 0) {
                LIZIZ(i);
                return true;
            }
            return true;
        }
        return false;
    }

    public final void setFixSize(boolean z) {
        this.i = z;
    }

    public final void setOnVeTextureListener(InterfaceC1770330w3o onTextureViewListener) {
        Intrinsics.checkNotNullParameter(onTextureViewListener, "onTextureViewListener");
        this.b = onTextureViewListener;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1770190w3a(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.i = true;
        this.d = 0;
        this.e = 0;
        setFocusable(true);
        setFocusableInTouchMode(true);
        requestFocus();
        this.h = UIUtils.getScreenWidth(getContext());
        int screenHeight = UIUtils.getScreenHeight(getContext());
        if (this.h > screenHeight) {
            this.h = screenHeight;
        }
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [X.0w3m] */
    public final void LIZIZ(final int i) {
        VEEditor vEEditor;
        C1770240w3f c1770240w3f = this.a;
        if (c1770240w3f != null) {
            try {
                final ?? r3 = new InterfaceC1770410w3w() { // from class: X.0w3m
                    @Override // X.InterfaceC1770410w3w
                    public final void LIZ(boolean z) {
                        InterfaceC1770330w3o interfaceC1770330w3o;
                        if (z && (interfaceC1770330w3o = this.LIZ.b) != null) {
                            Intrinsics.checkNotNull(interfaceC1770330w3o);
                            interfaceC1770330w3o.onSeekComplete(i);
                        }
                    }
                };
                C1761130voy c1761130voy = c1770240w3f.LIZ;
                if (c1761130voy != null && c1761130voy.LIZJ && (vEEditor = c1761130voy.LIZ) != null) {
                    Intrinsics.checkNotNull(vEEditor);
                    vEEditor.seek(i, VEEditor.SEEK_MODE.EDITOR_SEEK_FLAG_LastSeek, new InterfaceC730860Sev() { // from class: X.0w3n
                        @Override // X.InterfaceC730860Sev
                        public final void LIZ(int i2) {
                            boolean z;
                            InterfaceC1770410w3w interfaceC1770410w3w = r3;
                            if (interfaceC1770410w3w != null) {
                                if (i2 == 0) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                interfaceC1770410w3w.LIZ(z);
                            }
                        }
                    });
                }
                this.g = 0;
            } catch (IllegalStateException unused) {
                this.g = i;
            }
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        if (Boolean.FALSE != null) {
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    Intrinsics.checkNotNullExpressionValue(this, "This.get()");
                    v2.LIZJ(false, ev, this);
                }
            } catch (Exception unused) {
            }
            return false;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        if (this.i) {
            int defaultSize = View.getDefaultSize(this.d, i);
            int defaultSize2 = View.getDefaultSize(this.e, i2);
            int i4 = this.d;
            if (i4 > 0 && (i3 = this.e) > 0) {
                if (i4 * defaultSize2 > defaultSize * i3) {
                    defaultSize2 = (i3 * defaultSize) / i4;
                } else if (i4 * defaultSize2 < defaultSize * i3) {
                    defaultSize = (i4 * defaultSize2) / i3;
                }
            }
            setMeasuredDimension(defaultSize, defaultSize2);
            return;
        }
        super.onMeasure(i, i2);
    }
}
