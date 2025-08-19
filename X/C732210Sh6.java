package X;

import Y.ACListenerS53S0100000_16;
import android.view.KeyEvent;
import android.view.View;
import android.widget.SeekBar;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.tools.view.style.StyleSeekBar;

/* renamed from: X.0Sh6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C732210Sh6 {
    public View LIZ;
    public StyleSeekBar LIZIZ;
    public StyleSeekBar LIZJ;
    public TextView LIZLLL;
    public TextView LJ;
    public View LJFF;
    public boolean LJIIIZ;
    public InterfaceC732270ShC LJIIJ;
    public InterfaceC674140QPp LJIIJJI;
    public C0GX3 LJIIL;
    public int LJI = 100;
    public int LJII = 100;
    public int LJIIIIZZ = 100;
    public final C0GR3 LJIILIIL = new C0GR3() { // from class: X.0QPq
        @Override // X.C0GR3
        public final boolean onKeyDown(int i, KeyEvent keyEvent) {
            InterfaceC674140QPp interfaceC674140QPp;
            C732210Sh6 c732210Sh6 = this.a;
            if (i == 4) {
                if (c732210Sh6.LJIIIZ && (interfaceC674140QPp = c732210Sh6.LJIIJJI) != null) {
                    interfaceC674140QPp.LJJJJIZL();
                    return true;
                }
                return false;
            }
            c732210Sh6.getClass();
            return false;
        }
    };

    public C732210Sh6() {
    }

    public final void LIZJ() {
        if (this.LJIIIZ) {
            return;
        }
        this.LIZIZ = (StyleSeekBar) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZ, R.id.xmh);
        this.LIZJ = (StyleSeekBar) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZ, R.id.xmk);
        this.LIZIZ.setDisplayPercent(true);
        this.LIZJ.setDisplayPercent(true);
        this.LIZLLL = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZ, R.id._2vo_res_0x7f0abb75);
        this.LJ = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZ, R.id._2vp_res_0x7f0abb76);
        this.LJFF = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZ, R.id.mpx);
        this.LIZIZ.setMax(CameraPositionSearchWaitTime.DEFAULT);
        this.LIZJ.setMax(CameraPositionSearchWaitTime.DEFAULT);
        this.LIZJ.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() { // from class: X.0ShA
            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public final void onStartTrackingTouch(SeekBar seekBar) {
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public final void onStopTrackingTouch(SeekBar seekBar) {
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public final void onProgressChanged(SeekBar seekBar, int i, boolean z) {
                float fLIZ = C729370ScW.LIZ(i);
                InterfaceC732270ShC interfaceC732270ShC = this.a.LJIIJ;
                if (interfaceC732270ShC != null) {
                    interfaceC732270ShC.LIZ(fLIZ);
                }
                C732210Sh6 c732210Sh6 = this.a;
                c732210Sh6.LJI = ((int) fLIZ) * 100;
                c732210Sh6.LJIIIIZZ = i;
            }
        });
        this.LIZIZ.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() { // from class: X.0ShB
            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public final void onStartTrackingTouch(SeekBar seekBar) {
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public final void onStopTrackingTouch(SeekBar seekBar) {
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public final void onProgressChanged(SeekBar seekBar, int i, boolean z) {
                float fLIZ = C729370ScW.LIZ(i);
                InterfaceC732270ShC interfaceC732270ShC = this.a.LJIIJ;
                if (interfaceC732270ShC != null) {
                    interfaceC732270ShC.LJJIIJZLJL(fLIZ, z);
                }
                this.a.LJII = ((int) fLIZ) * 100;
            }
        });
        View view = this.LJFF;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS53S0100000_16(this, 107));
        }
        this.LJIIIZ = true;
    }

    public C732210Sh6(int i) {
    }

    public final void LIZ(boolean z) {
        float f;
        if (this.LJIIIZ) {
            this.LIZJ.setEnabled(z);
            StyleSeekBar styleSeekBar = this.LIZJ;
            if (z) {
                f = 1.0f;
            } else {
                f = 0.5f;
            }
            styleSeekBar.setAlpha(f);
            if (!z) {
                this.LIZJ.setProgress(0);
            }
        }
    }

    public final void LIZIZ(boolean z) {
        float f;
        if (this.LJIIIZ) {
            this.LIZIZ.setEnabled(z);
            StyleSeekBar styleSeekBar = this.LIZIZ;
            if (z) {
                f = 1.0f;
            } else {
                f = 0.5f;
            }
            styleSeekBar.setAlpha(f);
            if (!z) {
                this.LIZIZ.setProgress(0);
            }
        }
    }

    public final void LIZLLL(boolean z) {
        if (!this.LJIIIZ) {
            return;
        }
        if (z) {
            this.LIZ.setAlpha(0.0f);
            this.LIZ.setVisibility(0);
            this.LIZ.animate().alpha(1.0f).setDuration(200L).start();
            C0GX3 c0gx3 = this.LJIIL;
            if (c0gx3 != null) {
                c0gx3.LJJLIL(this.LJIILIIL);
                return;
            }
            return;
        }
        this.LIZ.setAlpha(1.0f);
        this.LIZ.animate().alpha(1.0f).setDuration(200L).start();
        this.LIZ.setVisibility(4);
        C0GX3 c0gx32 = this.LJIIL;
        if (c0gx32 == null) {
            return;
        }
        c0gx32.LJJIJIIJIL(this.LJIILIIL);
    }
}
