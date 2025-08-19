package X;

import Y.ACListenerS59S0200000_48;
import Y.ATListenerS250S0000000_16;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.LinearLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatSeekBar;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.video.IAVPublishService;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.musicprovider.dependencies.IMusicExternalServiceKt;

/* renamed from: X.1DTg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2260571DTg extends AbstractC2260551DTe {
    public LinearLayout LJJIFFI;
    public LinearLayout LJJII;
    public LinearLayout LJJIII;
    public final FragmentActivity LJJIIJ;
    public AppCompatImageView LJJIIJZLJL;
    public AppCompatImageView LJJIIZ;
    public AppCompatTextView LJJIIZI;
    public AppCompatImageView LJJIJ;
    public boolean LJJIJIIJI;
    public LifecycleOwner LJJIJIIJIL;
    public final C2260711DTu LJJIJIL = new ByteXGenericLifecycleObserver() { // from class: X.1DTu
        @Override // androidx.lifecycle.LifecycleEventObserver
        public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
            if (event == Lifecycle.Event.ON_RESUME) {
                onResume();
            }
        }

        @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
        public void onResume() {
            this.a.LJIIJJI();
        }
    };

    @Override // X.AbstractC2260551DTe
    public final void LJI() {
        LifecycleOwner lifecycleOwner = this.LJJIJIIJIL;
        if (lifecycleOwner != null) {
            lifecycleOwner.getLifecycle().removeObserver(this.LJJIJIL);
        }
    }

    public final void LJIIJJI() {
        boolean zCheckMusicPanelAudioPermission = IExternalService.Companion.getOrDefault().publishService().checkMusicPanelAudioPermission(this.LJJIIJ);
        if (!this.LJIL && !zCheckMusicPanelAudioPermission) {
            this.LJJII.setVisibility(8);
            this.LJJIFFI.setVisibility(0);
            if (this.LJJIJIIJI) {
                this.LJJIJ.setImageResource(R.drawable.__res_0x7f08297e);
                return;
            } else {
                this.LJJIJ.setImageResource(R.drawable.__res_0x7f082981);
                return;
            }
        }
        this.LJJII.setVisibility(0);
        this.LJJIFFI.setVisibility(8);
    }

    @Override // X.AbstractC2260551DTe
    public final void LJIIIIZZ(boolean z) {
        this.LJIL = z;
        LJIIJJI();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.1DTu] */
    public C2260571DTg(FragmentActivity fragmentActivity) {
        this.LJJIIJ = fragmentActivity;
    }

    @Override // X.AbstractC2260551DTe
    public final void LJ(final C2260541DTd c2260541DTd) {
        this.LIZJ.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() { // from class: X.1DTk
            public float a;

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public final void onStopTrackingTouch(SeekBar seekBar) {
                InterfaceC2260691DTs interfaceC2260691DTs = this.b.LJIJI;
                if (interfaceC2260691DTs != null) {
                    interfaceC2260691DTs.q(this.a);
                }
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public final void onStartTrackingTouch(SeekBar seekBar) {
                InterfaceC2260691DTs interfaceC2260691DTs = this.b.LJIJI;
                if (interfaceC2260691DTs != null) {
                    InterfaceC2260691DTs.A2.getClass();
                    interfaceC2260691DTs.v("music");
                }
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public final void onProgressChanged(SeekBar seekBar, int i, boolean z) {
                float fLIZ = C729370ScW.LIZ(i);
                InterfaceC2260691DTs interfaceC2260691DTs = this.b.LJIJI;
                if (interfaceC2260691DTs != null) {
                    interfaceC2260691DTs.f(fLIZ, z);
                }
                this.b.getClass();
                C2260571DTg c2260571DTg = this.b;
                c2260571DTg.LJIILJJIL = i;
                this.a = fLIZ;
                TextView textView = c2260571DTg.LJI;
                if (textView != null) {
                    textView.setText(String.valueOf(i));
                }
                if (this.b.LIZJ.isEnabled()) {
                    this.b.LJII(i);
                }
            }
        });
        this.LIZIZ.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() { // from class: X.1DTj
            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public final void onStopTrackingTouch(SeekBar seekBar) {
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public final void onStartTrackingTouch(SeekBar seekBar) {
                InterfaceC2260691DTs interfaceC2260691DTs = this.b.LJIJI;
                if (interfaceC2260691DTs != null) {
                    InterfaceC2260691DTs.A2.getClass();
                    interfaceC2260691DTs.v("origin");
                }
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public final void onProgressChanged(SeekBar seekBar, int i, boolean z) {
                float fLIZ = C729370ScW.LIZ(i);
                InterfaceC2260691DTs interfaceC2260691DTs = this.b.LJIJI;
                if (interfaceC2260691DTs != null) {
                    interfaceC2260691DTs.LJJIIJZLJL(fLIZ, z);
                }
                if (z) {
                    C2260571DTg c2260571DTg = this.b;
                    c2260571DTg.LJIILLIIL = i;
                    if (c2260571DTg.LJJ) {
                        c2260541DTd.LIZ(i);
                    }
                }
                C2260571DTg c2260571DTg2 = this.b;
                c2260571DTg2.LJIIZILJ = fLIZ;
                c2260571DTg2.LJIILL = i;
                TextView textView = c2260571DTg2.LJFF;
                if (textView != null) {
                    textView.setText(String.valueOf(i));
                }
                if (this.b.LIZIZ.isEnabled()) {
                    this.b.LJII(i);
                }
            }
        });
    }

    @Override // X.AbstractC2260551DTe
    public final AbstractC2260551DTe LIZ(boolean z) {
        int i;
        if (this.LJIJ) {
            this.LIZJ.setEnabled(z);
            if (!z) {
                i = 0;
            } else {
                i = this.LJIILJJIL;
            }
            this.LIZJ.setProgress(i);
            if (z) {
                this.LJJIIZ.setImageResource(R.drawable.__res_0x7f08297d);
                this.LIZJ.setThumb(ContextCompat.getDrawable(this.LJJIIJ, R.drawable.__res_0x7f082972));
            } else {
                this.LJJIIZ.setImageResource(R.drawable.__res_0x7f08297c);
                this.LIZJ.setThumb(ContextCompat.getDrawable(this.LJJIIJ, R.drawable.__res_0x7f082973));
            }
            this.LJI.setText(String.valueOf(i));
        }
        return this;
    }

    @Override // X.AbstractC2260551DTe
    public final void LJFF(LifecycleOwner lifecycleOwner) {
        this.LIZIZ = (AppCompatSeekBar) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZ, R.id.xmj);
        this.LIZJ = (AppCompatSeekBar) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZ, R.id.xml);
        this.LIZIZ.setMax(CameraPositionSearchWaitTime.DEFAULT);
        this.LIZJ.setMax(CameraPositionSearchWaitTime.DEFAULT);
        this.LJFF = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZ, R.id._21b_res_0x7f0abc5b);
        this.LJI = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZ, R.id._20__res_0x7f0abc56);
        this.LJIIJJI = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZ, R.id.os__res_0x7f0a62cc);
        this.LJJIFFI = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZ, R.id.s_b_res_0x7f0a7edc);
        this.LJJII = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZ, R.id.s_m_res_0x7f0a7e9d);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZ, R.id.s___res_0x7f0a7eda);
        this.LJJIII = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZ, R.id.s_5);
        this.LJJIIJZLJL = (AppCompatImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZ, R.id.m_3_res_0x7f0a597c);
        this.LJJIIZ = (AppCompatImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZ, R.id.m_1);
        this.LJJIIZI = (AppCompatTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZ, R.id._2qn_res_0x7f0abaab);
        this.LJJIJ = (AppCompatImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZ, R.id.m_4_res_0x7f0a597d);
        this.LJIIJJI.setVisibility(8);
        if (IMusicExternalServiceKt.LIZ().LJIIIIZZ().LIZIZ()) {
            this.LJJIIZI.setText(R.string.__res_0x7f115f90);
        }
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(this.LIZIZ, new ATListenerS250S0000000_16(3));
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(this.LIZJ, new ATListenerS250S0000000_16(4));
        this.LIZIZ.setAccessibilityDelegate(new View.AccessibilityDelegate() { // from class: X.1CUA
            @Override // android.view.View.AccessibilityDelegate
            public final void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
                super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
                view.setContentDescription("原声");
            }
        });
        this.LIZJ.setAccessibilityDelegate(new View.AccessibilityDelegate() { // from class: X.0hi8
            @Override // android.view.View.AccessibilityDelegate
            public final void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
                super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
                view.setContentDescription("音乐");
            }
        });
        IAVPublishService iAVPublishServicePublishService = IExternalService.Companion.getOrDefault().publishService();
        textView.setText(iAVPublishServicePublishService.musicPanelNoMicPermissionTips());
        textView.setContentDescription(iAVPublishServicePublishService.musicPanelNoMicPermissionTips());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.LJJIII, new ACListenerS59S0200000_48(this, iAVPublishServicePublishService, 11));
        this.LJJIJIIJIL = lifecycleOwner;
        lifecycleOwner.getLifecycle().addObserver(this.LJJIJIL);
    }

    public final void LJIIJ(int i, boolean z) {
        if (this.LJJIJIIJI) {
            if (z) {
                this.LJJIIJZLJL.setImageResource(R.drawable.__res_0x7f08297f);
                this.LIZIZ.setThumb(ContextCompat.getDrawable(this.LJJIIJ, R.drawable.__res_0x7f082972));
            } else {
                this.LJJIIJZLJL.setImageResource(R.drawable.__res_0x7f08297e);
                this.LIZIZ.setThumb(ContextCompat.getDrawable(this.LJJIIJ, R.drawable.__res_0x7f082973));
            }
        } else if (z) {
            this.LJJIIJZLJL.setImageResource(R.drawable.__res_0x7f082982);
            this.LIZIZ.setThumb(ContextCompat.getDrawable(this.LJJIIJ, R.drawable.__res_0x7f082972));
        } else {
            this.LJJIIJZLJL.setImageResource(R.drawable.__res_0x7f082980);
            this.LIZIZ.setThumb(ContextCompat.getDrawable(this.LJJIIJ, R.drawable.__res_0x7f082973));
        }
        if (i >= 0) {
            this.LJFF.setText(String.valueOf(i));
        }
    }

    @Override // X.AbstractC2260551DTe
    public final void LJIIIZ(int i, boolean z, boolean z2) {
        this.LJJ = z2;
        this.LJIILLIIL = i;
        this.LJJIJIIJI = z;
    }

    @Override // X.AbstractC2260551DTe
    public final AbstractC2260551DTe LIZIZ(boolean z, boolean z2, boolean z3) {
        boolean z4;
        int i = 0;
        if (z && z2) {
            z4 = true;
        } else {
            z4 = false;
        }
        if (this.LJIJ) {
            this.LIZIZ.setEnabled(z4);
            if (!z4) {
                this.LIZIZ.setProgress(0);
            } else if (z3) {
                i = this.LJIILLIIL;
                this.LIZIZ.setProgress(i);
            } else {
                i = -1;
            }
            LJIIJ(i, z4);
        }
        return this;
    }

    @Override // X.AbstractC2260551DTe
    public final AbstractC2260551DTe LIZJ(boolean z, boolean z2, boolean z3) {
        if (this.LJIJ) {
            this.LIZIZ.setEnabled(z);
            int i = 0;
            if (!z) {
                this.LIZIZ.setProgress(0);
                LJIIJ(0, false);
                return this;
            }
            int i2 = 100;
            if (z2 && (i = this.LJIILL) <= 0) {
                i = 100;
            }
            if (!z3 || !z2) {
                i2 = i;
            }
            this.LIZIZ.setProgress(i2);
            LJIIJ(i2, true);
        }
        return this;
    }
}
