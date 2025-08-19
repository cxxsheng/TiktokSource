package com.bytedance.android.format.live.rips.interaction.edit.musicpanel;

import X.C827370WQy;
import X.InterfaceC827340WQv;
import X.InterfaceC827440WRf;
import Y.ACListenerS16S0200000_2;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.SeekBar;
import androidx.fragment.app.DialogFragment;
import com.GlobalProxyLancet;
import com.bytedance.android.format.live.rips.interaction.edit.musicpanel.FormatLiveChangeVolumnDialog;
import com.bytedance.android.format.live.rips.interaction.edit.musicpanel.FormatLiveMusicDuxSlider;
import com.bytedance.android.format.live.rips.servicelogic.FormatLiveServiceLogic;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.dux.slider.SeekBarFloatCompat;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.RipsScene;
import com.ss.android.ugc.aweme.rips.RipsDslKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes14.dex */
public final class FormatLiveChangeVolumnDialog extends DialogFragment {
    public static final C827370WQy Companion = new Object() { // from class: X.0WQy
    };
    public final CompositeDisposable cd = new CompositeDisposable();
    public View closeBtn;
    public Float curVolume;
    public InterfaceC827340WQv musicItemListener;
    public SeekBarFloatCompat seekBar;
    public DuxTextView tvProgress;
    public float volumnPercent;
    public FormatLiveMusicDuxSlider volunmView;

    public final float getVolumnPercent() {
        return this.volumnPercent;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDetach() {
        super.onDetach();
        InterfaceC827340WQv interfaceC827340WQv = this.musicItemListener;
        if (interfaceC827340WQv != null) {
            interfaceC827340WQv.LIZJ();
        }
        this.cd.clear();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        setNavigationBarColor(R.color.__res_0x7f060c4f);
    }

    private final FormatLiveServiceLogic getLiveServiceLogic() {
        Context context = getContext();
        if (context != null) {
            return (FormatLiveServiceLogic) RipsDslKt.getRipsService(context, FormatLiveServiceLogic.class, RipsScene.FamiliarList);
        }
        return null;
    }

    private final void initWindow() {
        Window window;
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window);
            if (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView != null) {
                viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.setPadding(0, 0, 0, 0);
            }
            WindowManager.LayoutParams attributes = window.getAttributes();
            if (attributes != null) {
                attributes.width = -1;
                attributes.gravity = 80;
                attributes.height = -2;
            }
            if (window != null) {
                window.setAttributes(attributes);
                window.setDimAmount(0.5f);
            }
        }
    }

    private final void initViews() {
        float fFloatValue;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("curVolumn:");
        sb.append(this.curVolume);
        ALogger.d("FormatLiveChangeVolumnDialog", StringBuilderCache.release(sb));
        FormatLiveMusicDuxSlider formatLiveMusicDuxSlider = this.volunmView;
        if (formatLiveMusicDuxSlider != null) {
            formatLiveMusicDuxSlider.setMinValue(0.0f);
        }
        FormatLiveMusicDuxSlider formatLiveMusicDuxSlider2 = this.volunmView;
        if (formatLiveMusicDuxSlider2 != null) {
            formatLiveMusicDuxSlider2.setMaxValue(100.0f);
        }
        FormatLiveMusicDuxSlider formatLiveMusicDuxSlider3 = this.volunmView;
        if (formatLiveMusicDuxSlider3 != null) {
            Float f = this.curVolume;
            if (f != null) {
                fFloatValue = f.floatValue();
            } else {
                fFloatValue = 1.0f;
            }
            formatLiveMusicDuxSlider3.setProgress(fFloatValue * 100.0f);
        }
        final FormatLiveMusicDuxSlider formatLiveMusicDuxSlider4 = this.volunmView;
        if (formatLiveMusicDuxSlider4 != null) {
            formatLiveMusicDuxSlider4.j = false;
            ViewExtensionsKt.LJIIIIZZ(formatLiveMusicDuxSlider4.b);
            TimonTransmit.android_view_View_post(formatLiveMusicDuxSlider4, new Runnable() { // from class: X.0WQx
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    FormatLiveMusicDuxSlider formatLiveMusicDuxSlider5 = formatLiveMusicDuxSlider4;
                    formatLiveMusicDuxSlider5.D1(formatLiveMusicDuxSlider5.a.getFloatProgress());
                }
            });
        }
        FormatLiveMusicDuxSlider formatLiveMusicDuxSlider5 = this.volunmView;
        if (formatLiveMusicDuxSlider5 != null) {
            formatLiveMusicDuxSlider5.k = true;
        }
        DuxTextView duxTextView = this.tvProgress;
        if (duxTextView != null) {
            duxTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.white));
        }
        SeekBarFloatCompat seekBarFloatCompat = this.seekBar;
        if (seekBarFloatCompat != null) {
            seekBarFloatCompat.setProgressDrawable(getResources().getDrawable(R.drawable.__res_0x7f082073));
        }
        View view = this.closeBtn;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS16S0200000_2(view, this, 11));
        }
        FormatLiveMusicDuxSlider formatLiveMusicDuxSlider6 = this.volunmView;
        if (formatLiveMusicDuxSlider6 != null) {
            formatLiveMusicDuxSlider6.setOnSeekBarChangeListenerExt(new InterfaceC827440WRf() { // from class: X.0WQw
                @Override // X.InterfaceC827440WRf
                public final void onStartTrackingTouch(SeekBar seekBar) {
                }

                @Override // X.InterfaceC827440WRf
                public final void onStopTrackingTouch(SeekBar seekBar) {
                }

                @Override // X.InterfaceC827440WRf
                public final void LIZ(SeekBar seekBar, float f2, boolean z) {
                    this.LIZ.setVolumnPercent(f2 / 100.0f);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("volumnProgress:");
                    sb2.append(this.LIZ.getVolumnPercent());
                    ALogger.d("FormatLiveChangeVolumnDialog", StringBuilderCache.release(sb2));
                    FormatLiveChangeVolumnDialog formatLiveChangeVolumnDialog = this.LIZ;
                    formatLiveChangeVolumnDialog.curVolume = Float.valueOf(formatLiveChangeVolumnDialog.getVolumnPercent());
                    FormatLiveChangeVolumnDialog formatLiveChangeVolumnDialog2 = this.LIZ;
                    InterfaceC827340WQv interfaceC827340WQv = formatLiveChangeVolumnDialog2.musicItemListener;
                    if (interfaceC827340WQv != null) {
                        interfaceC827340WQv.LIZ(formatLiveChangeVolumnDialog2.getVolumnPercent());
                    }
                }
            });
        }
    }

    public final void setCurSongVolume(Float f) {
        this.curVolume = f;
    }

    public final void setMusicItemListener(InterfaceC827340WQv interfaceC827340WQv) {
        this.musicItemListener = interfaceC827340WQv;
    }

    public final void setVolumnPercent(float f) {
        this.volumnPercent = f;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(0, R.style.__res_0x7f120bd7);
    }

    public final void setVolumnPercent(Float f) {
        float fFloatValue;
        if (f != null) {
            fFloatValue = f.floatValue();
        } else {
            fFloatValue = 1.0f;
        }
        this.volumnPercent = fFloatValue;
    }

    private final void setNavigationBarColor(int i) {
        Window window;
        Window window2;
        Dialog dialog = getDialog();
        if (dialog != null && (window2 = dialog.getWindow()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window2, Integer.MIN_VALUE);
        }
        Dialog dialog2 = getDialog();
        if (dialog2 != null && (window = dialog2.getWindow()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setNavigationBarColor(window, i);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        initWindow();
        initViews();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        DuxTextView duxTextView;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d123a, viewGroup, false);
        this.closeBtn = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.cya);
        FormatLiveMusicDuxSlider formatLiveMusicDuxSlider = (FormatLiveMusicDuxSlider) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.jhg);
        this.volunmView = formatLiveMusicDuxSlider;
        SeekBarFloatCompat seekBarFloatCompat = null;
        if (formatLiveMusicDuxSlider != null) {
            duxTextView = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(formatLiveMusicDuxSlider, R.id._1kf_res_0x7f0ab364);
        } else {
            duxTextView = null;
        }
        this.tvProgress = duxTextView;
        FormatLiveMusicDuxSlider formatLiveMusicDuxSlider2 = this.volunmView;
        if (formatLiveMusicDuxSlider2 != null) {
            seekBarFloatCompat = (SeekBarFloatCompat) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(formatLiveMusicDuxSlider2, R.id.tav);
        }
        this.seekBar = seekBarFloatCompat;
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
