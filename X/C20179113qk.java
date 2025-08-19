package X;

import android.graphics.SurfaceTexture;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.android.ugc.playerkit.utils.ScreenUtils;
import com.ss.android.ugc.playerkit.videoview.KeepSurfaceTextureView;
import com.ss.android.ugc.playerkit.videoview.VideoSurfaceHolder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: X.13qk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20179113qk implements VideoSurfaceHolder {
    public static final String i;
    public final KeepSurfaceTextureView a;
    public boolean c;
    public SurfaceTexture d;
    public InterfaceC20093313cu e;
    public KeepSurfaceTextureView f;
    public ViewGroup g;
    public final CopyOnWriteArrayList<InterfaceC20176913qO> b = new CopyOnWriteArrayList<>();
    public InterfaceC20176913qO h = null;

    @Override // com.ss.android.ugc.playerkit.videoview.VideoSurfaceHolder
    public final /* synthetic */ void LIZ() {
    }

    @Override // com.ss.android.ugc.playerkit.videoview.VideoSurfaceHolder
    public final int LIZIZ() {
        return 0;
    }

    @Override // com.ss.android.ugc.playerkit.videoview.VideoSurfaceHolder
    public final void LIZJ() {
        this.c = true;
    }

    @Override // com.ss.android.ugc.playerkit.videoview.VideoSurfaceHolder
    public final void LIZLLL() {
        this.c = false;
    }

    @Override // com.ss.android.ugc.playerkit.videoview.VideoSurfaceHolder
    public final /* synthetic */ void LJFF(boolean z, boolean z2) {
    }

    @Override // com.ss.android.ugc.playerkit.videoview.VideoSurfaceHolder
    public final /* synthetic */ void LJI(boolean z) {
    }

    @Override // com.ss.android.ugc.playerkit.videoview.VideoSurfaceHolder
    public final void LJIIL() {
    }

    @Override // com.ss.android.ugc.playerkit.videoview.VideoSurfaceHolder
    public final boolean LJIILL() {
        return false;
    }

    @Override // com.ss.android.ugc.playerkit.videoview.VideoSurfaceHolder
    public final /* synthetic */ void LJIIZILJ(View view) {
    }

    @Override // com.ss.android.ugc.playerkit.videoview.VideoSurfaceHolder
    public final /* synthetic */ void LJIJI() {
    }

    @Override // com.ss.android.ugc.playerkit.videoview.VideoSurfaceHolder
    public final void LJIL(View view) {
    }

    @Override // com.ss.android.ugc.playerkit.videoview.VideoSurfaceHolder
    public final /* synthetic */ FrameLayout LJJ() {
        return null;
    }

    @Override // com.ss.android.ugc.playerkit.videoview.VideoSurfaceHolder
    public final /* synthetic */ ImageView LJJIFFI() {
        return null;
    }

    @Override // com.ss.android.ugc.playerkit.videoview.VideoSurfaceHolder
    public final /* synthetic */ void onScrollEnd() {
    }

    @Override // com.ss.android.ugc.playerkit.videoview.VideoSurfaceHolder
    public final /* synthetic */ void onScrolling() {
    }

    @Override // com.ss.android.ugc.playerkit.videoview.VideoSurfaceHolder
    public final void onSelected(boolean z) {
    }

    @Override // com.ss.android.ugc.playerkit.videoview.VideoSurfaceHolder
    public final View getView() {
        return this.a;
    }

    @Override // com.ss.android.ugc.playerkit.videoview.VideoSurfaceHolder
    public final void LJIIIZ() {
        this.e = null;
        LJIIJ();
    }

    @Override // com.ss.android.ugc.playerkit.videoview.VideoSurfaceHolder
    public final Surface getSurface() {
        return this.a.getSurface();
    }

    @Override // com.ss.android.ugc.playerkit.videoview.VideoSurfaceHolder
    public final boolean isTextureAvailable() {
        return this.a.c;
    }

    @Override // com.ss.android.ugc.playerkit.videoview.VideoSurfaceHolder
    public final void release() {
        SurfaceTexture surfaceTexture = this.d;
        if (surfaceTexture != null) {
            surfaceTexture.release();
        }
    }

    @Override // com.ss.android.ugc.playerkit.videoview.VideoSurfaceHolder
    public final void resume() {
        this.a.LJ();
    }

    @Override // com.ss.android.ugc.playerkit.videoview.VideoSurfaceHolder
    public final View LJIJJLI() {
        if (!LJIJ()) {
            return this.a;
        }
        return this.f;
    }

    static {
        String str;
        if (PlayerSettingCenter.isFixSetLayoutParamsANR().booleanValue()) {
            str = "TextureViewWrapper<init>";
        } else {
            str = "UNKNOWN";
        }
        i = str;
    }

    public final void LJIIJ() {
        Surface surface = getSurface();
        if (surface != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("TextureView-");
            sb.append(C20093413cv.LIZ(this.e));
            C20174413pz.LIZ(StringBuilderCache.release(sb), surface);
        }
    }

    @Override // com.ss.android.ugc.playerkit.videoview.VideoSurfaceHolder
    public final void LJJII() {
        ViewGroup viewGroup = this.g;
        if (viewGroup != null) {
            ViewParent parent = viewGroup.getParent();
            if (parent instanceof ViewGroup) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) parent, this.g);
            }
        }
        this.h = null;
        this.f = null;
        this.g = null;
    }

    @Override // com.ss.android.ugc.playerkit.videoview.VideoSurfaceHolder
    public final boolean LJIJ() {
        ViewGroup viewGroup = this.g;
        if (viewGroup != null && viewGroup.getVisibility() == 0 && this.g.getTranslationX() != ScreenUtils.LIZ(this.a.getContext()) * 4 && this.a.getTranslationX() == ScreenUtils.LIZ(this.a.getContext()) * 4) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.playerkit.videoview.VideoSurfaceHolder
    public final void LJIIJJI() {
        ViewGroup viewGroup = this.g;
        if (viewGroup != null && this.f != null) {
            if (viewGroup.getVisibility() != 0) {
                this.g.setVisibility(0);
            }
            if (this.f.getVisibility() != 0) {
                this.f.setVisibility(0);
            }
            if (this.g.getTranslationX() != 0.0f) {
                this.g.setTranslationX(0.0f);
            }
            if (this.f.getTranslationX() != 0.0f) {
                this.f.setTranslationX(0.0f);
            }
            if (this.a.getTranslationX() != ScreenUtils.LIZ(this.a.getContext()) * 4) {
                this.a.setTranslationX(ScreenUtils.LIZ(r1.getContext()) * 4);
            }
        }
    }

    @Override // com.ss.android.ugc.playerkit.videoview.VideoSurfaceHolder
    public final void LJIILJJIL() {
        ViewGroup viewGroup = this.g;
        if (viewGroup != null && this.f != null) {
            if (viewGroup.getVisibility() != 4) {
                this.g.setVisibility(4);
            }
            if (this.f.getVisibility() != 4) {
                this.f.setVisibility(4);
            }
            if (this.g.getTranslationX() != ScreenUtils.LIZ(this.a.getContext()) * 4) {
                this.g.setTranslationX(ScreenUtils.LIZ(this.a.getContext()) * 4);
            }
            if (this.f.getTranslationX() != ScreenUtils.LIZ(this.a.getContext()) * 4) {
                this.f.setTranslationX(ScreenUtils.LIZ(this.a.getContext()) * 4);
            }
            if (this.a.getTranslationX() != 0.0f) {
                this.a.setTranslationX(0.0f);
            }
        }
    }

    @Override // com.ss.android.ugc.playerkit.videoview.VideoSurfaceHolder
    public final void LJ(InterfaceC20176913qO interfaceC20176913qO) {
        this.b.add(interfaceC20176913qO);
    }

    @Override // com.ss.android.ugc.playerkit.videoview.VideoSurfaceHolder
    public final void LJII(InterfaceC20176913qO interfaceC20176913qO) {
        this.b.remove(interfaceC20176913qO);
    }

    @Override // com.ss.android.ugc.playerkit.videoview.VideoSurfaceHolder
    public final void LJIIIIZZ(InterfaceC20093313cu interfaceC20093313cu) {
        this.e = interfaceC20093313cu;
        LJIIJ();
    }

    public C20179113qk(KeepSurfaceTextureView keepSurfaceTextureView) {
        this.a = keepSurfaceTextureView;
        keepSurfaceTextureView.setSurfaceTextureListener(new TextureView.SurfaceTextureListener() { // from class: X.13qj
            @Override // android.view.TextureView.SurfaceTextureListener
            public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
                List<InterfaceC20176913qO> arrayList = this.a.b;
                if (!PlayerSettingCenter.getCallbackOptModel().LIZ) {
                    arrayList = new ArrayList(this.a.b);
                }
                for (InterfaceC20176913qO interfaceC20176913qO : arrayList) {
                    C20179113qk c20179113qk = this.a;
                    interfaceC20176913qO.onSurfaceDestroyed(c20179113qk.e, c20179113qk.getSurface());
                }
                C20179113qk c20179113qk2 = this.a;
                boolean z = c20179113qk2.c;
                if (!z) {
                    surfaceTexture = null;
                }
                c20179113qk2.d = surfaceTexture;
                return !z;
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
                List arrayList = this.a.b;
                if (!PlayerSettingCenter.getCallbackOptModel().LIZ) {
                    arrayList = new ArrayList(this.a.b);
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((InterfaceC20176913qO) it.next()).onSurfaceTextureUpdated(this.a.e, surfaceTexture);
                }
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i2, int i3) {
                C20179113qk c20179113qk = this.a;
                c20179113qk.c = false;
                c20179113qk.LJIIJ();
                List<InterfaceC20176913qO> arrayList = this.a.b;
                if (!PlayerSettingCenter.getCallbackOptModel().LIZ) {
                    arrayList = new ArrayList(this.a.b);
                }
                for (InterfaceC20176913qO interfaceC20176913qO : arrayList) {
                    C20179113qk c20179113qk2 = this.a;
                    interfaceC20176913qO.onSurfaceAvailable(c20179113qk2.e, c20179113qk2.getSurface(), i2, i3);
                }
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i2, int i3) {
                List<InterfaceC20176913qO> arrayList = this.a.b;
                if (!PlayerSettingCenter.getCallbackOptModel().LIZ) {
                    arrayList = new ArrayList(this.a.b);
                }
                for (InterfaceC20176913qO interfaceC20176913qO : arrayList) {
                    C20179113qk c20179113qk = this.a;
                    interfaceC20176913qO.onSurfaceTextureSizeChanged(c20179113qk.e, c20179113qk.getSurface(), i2, i3);
                }
            }
        });
    }

    public C20179113qk(ViewGroup viewGroup) {
        KeepSurfaceTextureView keepSurfaceTextureView = new KeepSurfaceTextureView(viewGroup.getContext(), null);
        this.a = keepSurfaceTextureView;
        if (viewGroup instanceof FrameLayout) {
            keepSurfaceTextureView.Od(new FrameLayout.LayoutParams(-1, -1, 17), i);
            viewGroup.addView(keepSurfaceTextureView, 0);
        } else if (viewGroup instanceof RelativeLayout) {
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
            layoutParams.addRule(13, -1);
            keepSurfaceTextureView.Od(layoutParams, i);
            viewGroup.addView(keepSurfaceTextureView, 0);
        } else {
            keepSurfaceTextureView.Od(new ViewGroup.LayoutParams(-1, -1), i);
            viewGroup.addView(keepSurfaceTextureView, 0);
        }
        keepSurfaceTextureView.setSurfaceTextureListener(new TextureView.SurfaceTextureListener() { // from class: X.13qj
            @Override // android.view.TextureView.SurfaceTextureListener
            public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
                List<InterfaceC20176913qO> arrayList = this.a.b;
                if (!PlayerSettingCenter.getCallbackOptModel().LIZ) {
                    arrayList = new ArrayList(this.a.b);
                }
                for (InterfaceC20176913qO interfaceC20176913qO : arrayList) {
                    C20179113qk c20179113qk = this.a;
                    interfaceC20176913qO.onSurfaceDestroyed(c20179113qk.e, c20179113qk.getSurface());
                }
                C20179113qk c20179113qk2 = this.a;
                boolean z = c20179113qk2.c;
                if (!z) {
                    surfaceTexture = null;
                }
                c20179113qk2.d = surfaceTexture;
                return !z;
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
                List arrayList = this.a.b;
                if (!PlayerSettingCenter.getCallbackOptModel().LIZ) {
                    arrayList = new ArrayList(this.a.b);
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((InterfaceC20176913qO) it.next()).onSurfaceTextureUpdated(this.a.e, surfaceTexture);
                }
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i2, int i3) {
                C20179113qk c20179113qk = this.a;
                c20179113qk.c = false;
                c20179113qk.LJIIJ();
                List<InterfaceC20176913qO> arrayList = this.a.b;
                if (!PlayerSettingCenter.getCallbackOptModel().LIZ) {
                    arrayList = new ArrayList(this.a.b);
                }
                for (InterfaceC20176913qO interfaceC20176913qO : arrayList) {
                    C20179113qk c20179113qk2 = this.a;
                    interfaceC20176913qO.onSurfaceAvailable(c20179113qk2.e, c20179113qk2.getSurface(), i2, i3);
                }
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i2, int i3) {
                List<InterfaceC20176913qO> arrayList = this.a.b;
                if (!PlayerSettingCenter.getCallbackOptModel().LIZ) {
                    arrayList = new ArrayList(this.a.b);
                }
                for (InterfaceC20176913qO interfaceC20176913qO : arrayList) {
                    C20179113qk c20179113qk = this.a;
                    interfaceC20176913qO.onSurfaceTextureSizeChanged(c20179113qk.e, c20179113qk.getSurface(), i2, i3);
                }
            }
        });
        LJ(C20177013qP.a);
    }

    @Override // com.ss.android.ugc.playerkit.videoview.VideoSurfaceHolder
    public final View LJIILLIIL(ViewGroup viewGroup, AnonymousClass1455 anonymousClass1455) {
        KeepSurfaceTextureView keepSurfaceTextureView = this.a;
        if (keepSurfaceTextureView == null || !(keepSurfaceTextureView.getParent() instanceof ViewGroup)) {
            return null;
        }
        this.g = viewGroup;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup, this.a.getLayoutParams());
        viewGroup.setTranslationX(ScreenUtils.LIZ(this.a.getContext()) * 4);
        KeepSurfaceTextureView keepSurfaceTextureView2 = new KeepSurfaceTextureView(this.a.getContext(), null);
        this.f = keepSurfaceTextureView2;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(keepSurfaceTextureView2, new FrameLayout.LayoutParams(-1, -1, 17));
        this.f.setTranslationX(ScreenUtils.LIZ(this.a.getContext()) * 4);
        viewGroup.addView(this.f);
        ViewParent parent = this.a.getParent();
        if (parent instanceof ViewGroup) {
            ((ViewGroup) parent).addView(viewGroup);
        }
        this.h = anonymousClass1455;
        this.f.setSurfaceTextureListener(new TextureView.SurfaceTextureListener() { // from class: X.13ql
            @Override // android.view.TextureView.SurfaceTextureListener
            public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
                C20179113qk c20179113qk = this.a;
                InterfaceC20176913qO interfaceC20176913qO = c20179113qk.h;
                if (interfaceC20176913qO != null) {
                    interfaceC20176913qO.onSurfaceDestroyed(c20179113qk.e, c20179113qk.f.getSurface());
                    return false;
                }
                return false;
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i2, int i3) {
                C20179113qk c20179113qk = this.a;
                InterfaceC20176913qO interfaceC20176913qO = c20179113qk.h;
                if (interfaceC20176913qO != null) {
                    interfaceC20176913qO.onSurfaceAvailable(c20179113qk.e, c20179113qk.f.getSurface(), i2, i3);
                }
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i2, int i3) {
                C20179113qk c20179113qk = this.a;
                InterfaceC20176913qO interfaceC20176913qO = c20179113qk.h;
                if (interfaceC20176913qO != null) {
                    interfaceC20176913qO.onSurfaceTextureSizeChanged(c20179113qk.e, c20179113qk.f.getSurface(), i2, i3);
                }
            }
        });
        return this.f;
    }
}
