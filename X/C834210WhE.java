package X;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.live.photoviewer.photoviewer.PhotoViewerListener;
import com.bytedance.live.photoviewer.transition.TransitionLayout;
import com.bytedance.live.photoviewer.ui.LoadingLayout;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WhE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C834210WhE extends RecyclerView.ViewHolder {
    public final TransitionLayout a;
    public boolean b;
    public final FrameLayout c;
    public final LoadingLayout d;
    public final SeekBar e;
    public final TextView f;
    public final TextView g;
    public final ImageView h;
    public final ImageView i;
    public final View j;
    public final ImageView k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public int f2376m;
    public boolean n;
    public PhotoViewerListener o;
    public final C834220WhF p;

    public static String h2(int i) {
        String strValueOf;
        String strValueOf2;
        int i2 = i / 60;
        int i3 = i - (i2 * 60);
        StringBuilder sb = StringBuilderCache.get();
        if (i2 < 10) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append('0');
            sb2.append(i2);
            strValueOf = StringBuilderCache.release(sb2);
        } else {
            strValueOf = String.valueOf(i2);
        }
        sb.append(strValueOf);
        sb.append(':');
        if (i3 < 10) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append('0');
            sb3.append(i3);
            strValueOf2 = StringBuilderCache.release(sb3);
        } else {
            strValueOf2 = String.valueOf(i3);
        }
        sb.append(strValueOf2);
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Type inference failed for: r0v18, types: [X.0WhF] */
    public C834210WhE(TransitionLayout transitionLayout) {
        super(transitionLayout);
        this.a = transitionLayout;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(transitionLayout, R.id.zd1);
        Intrinsics.checkExpressionValueIsNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "itemView.findViewById(R.id.video_container)");
        this.c = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(transitionLayout, R.id.loading_view);
        Intrinsics.checkExpressionValueIsNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "itemView.findViewById(R.id.loading_view)");
        this.d = (LoadingLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(transitionLayout, R.id.wuc);
        Intrinsics.checkExpressionValueIsNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "itemView.findViewById(R.id.sb_video_progress)");
        this.e = (SeekBar) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(transitionLayout, R.id._3jz_res_0x7f0abfed);
        Intrinsics.checkExpressionValueIsNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "itemView.findViewById(R.id.tv_video_progress)");
        this.f = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(transitionLayout, R.id._3jp_res_0x7f0abfe1);
        Intrinsics.checkExpressionValueIsNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "itemView.findViewById(R.id.tv_video_duration)");
        this.g = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(transitionLayout, R.id.m9h);
        Intrinsics.checkExpressionValueIsNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "itemView.findViewById(R.id.iv_load_failed)");
        this.h = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(transitionLayout, R.id.iv_play);
        Intrinsics.checkExpressionValueIsNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "itemView.findViewById(R.id.iv_play)");
        this.i = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(transitionLayout, R.id.cj5);
        Intrinsics.checkExpressionValueIsNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, "itemView.findViewById(R.id.cl_bottom)");
        this.j = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(transitionLayout, R.id.j6u);
        Intrinsics.checkExpressionValueIsNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9, "itemView.findViewById(R.id.iv_mute)");
        this.k = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9;
        this.p = new SeekBar.OnSeekBarChangeListener() { // from class: X.0WhF
            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public final void onStartTrackingTouch(SeekBar seekBar) {
                PhotoViewerListener photoViewerListener = this.a.o;
                if (photoViewerListener != null) {
                    photoViewerListener.onUserChangeProgress();
                }
                this.a.getClass();
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public final void onStopTrackingTouch(SeekBar seekBar) {
                if (seekBar != null) {
                    seekBar.getProgress();
                }
                this.a.getClass();
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public final void onProgressChanged(SeekBar seekBar, int i, boolean z) {
                int i2;
                if (z) {
                    C834210WhE c834210WhE = this.a;
                    int i3 = c834210WhE.f2376m;
                    int i4 = (i * i3) / 100;
                    c834210WhE.l = i4;
                    if (i4 != 0 && i3 != 0) {
                        i2 = (int) ((i4 * 100.0f) / i3);
                    } else {
                        i2 = 1;
                    }
                    c834210WhE.e.setProgress(i2);
                    if (c834210WhE.f2376m != i3) {
                        c834210WhE.f2376m = i3;
                        c834210WhE.g.setText(C834210WhE.h2(i3 / 1000));
                    }
                    c834210WhE.f.setText(C834210WhE.h2(c834210WhE.l / 1000));
                }
            }
        };
    }
}
