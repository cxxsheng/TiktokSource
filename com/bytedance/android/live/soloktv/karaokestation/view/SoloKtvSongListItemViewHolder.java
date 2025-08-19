package com.bytedance.android.live.soloktv.karaokestation.view;

import X.C05F3;
import X.C655900PhJ;
import X.InterfaceC270380Abx;
import X.InterfaceC655910PhK;
import Y.ACListenerS52S0100000_15;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.ktv.common.ordersong.theme.KtvOrderSongThemeManager;
import com.bytedance.android.live.ktv.common.ordersong.view.KtvMusicTagsView;
import com.bytedance.android.live.ktv.common.util.KtvUtilsKt;
import com.bytedance.android.livesdk.config.LIVE_KTV_SINGING_RECORD_AB_CONFIG;
import com.bytedance.android.livesdk.message.model.KtvMusic;
import com.bytedance.android.livesdk.message.model.MusicPanel;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS846S0100000_15;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class SoloKtvSongListItemViewHolder extends RecyclerView.ViewHolder {
    public final InterfaceC655910PhK a;
    public MusicPanel b;
    public final LIVE_KTV_SINGING_RECORD_AB_CONFIG c;
    public final Lazy d;
    public final Lazy e;
    public final Lazy f;
    public final Lazy g;
    public final Lazy h;
    public final Lazy i;
    public final Lazy j;
    public final Lazy k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f6191m;
    public final Lazy n;
    public final Lazy o;
    public final View p;
    public final Lazy q;
    public final Lazy r;
    public final Lazy s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f6192t;
    public final Lazy u;
    public final Lazy v;
    public final Lazy w;
    public final C655900PhJ x;

    public final View h2() {
        return (View) this.n.getValue();
    }

    public final TextView i2() {
        return (TextView) this.h.getValue();
    }

    public final LinearLayout j2() {
        return (LinearLayout) this.g.getValue();
    }

    public final KtvMusicTagsView k2() {
        return (KtvMusicTagsView) this.j.getValue();
    }

    public final void l2(boolean z) {
        float f;
        int i;
        KtvUtilsKt.LJJIL(h2(), z);
        View viewH2 = h2();
        if (viewH2 != null) {
            if (z) {
                i = R.drawable.__res_0x7f086e2c;
            } else {
                i = R.drawable.__res_0x7f086e2a;
            }
            viewH2.setBackgroundResource(i);
        }
        View viewH22 = h2();
        if (viewH22 != null) {
            if (z) {
                f = 1.0f;
            } else {
                f = 0.6f;
            }
            viewH22.setAlpha(f);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v41, types: [X.0PhJ] */
    public SoloKtvSongListItemViewHolder(View itemView, InterfaceC655910PhK songListViewCallback) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(songListViewCallback, "songListViewCallback");
        this.a = songListViewCallback;
        this.c = LIVE_KTV_SINGING_RECORD_AB_CONFIG.INSTANCE;
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(itemView, 234));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(itemView, 235));
        Lazy lazy = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(itemView, 237));
        this.f = lazy;
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(itemView, 239));
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(itemView, 238));
        Lazy lazy2 = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(itemView, 232));
        this.i = lazy2;
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(itemView, ReportExperiment.MASK_REPORT));
        Lazy lazy3 = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(itemView, 231));
        this.k = lazy3;
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(itemView, 233));
        this.f6191m = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(itemView, 229));
        this.n = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(itemView, 230));
        Lazy lazy4 = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(itemView, 247));
        this.o = lazy4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.wk9);
        this.p = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.q = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(itemView, 246));
        this.r = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(itemView, 244));
        this.s = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(itemView, 242));
        this.f6192t = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(itemView, 243));
        this.u = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(itemView, 245));
        this.v = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(itemView, 241));
        this.w = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(itemView, 236));
        TextView textView = (TextView) lazy.getValue();
        if (textView != null) {
            KtvOrderSongThemeManager.LIZLLL(10, textView);
        }
        TextView textView2 = (TextView) lazy2.getValue();
        if (textView2 != null) {
            KtvOrderSongThemeManager.LIZLLL(101, textView2);
        }
        TextView textViewI2 = i2();
        if (textViewI2 != null) {
            KtvOrderSongThemeManager.LIZLLL(101, textViewI2);
        }
        TextView textView3 = (TextView) lazy3.getValue();
        if (textView3 != null) {
            KtvOrderSongThemeManager.LIZLLL(KtvOrderSongThemeManager.LJIIJ, textView3);
        }
        View viewH2 = h2();
        if (viewH2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewH2, new ACListenerS52S0100000_15(this, 24));
        }
        View view = (View) lazy4.getValue();
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, C05F3.LIZ(500L, new ALambdaS899S0100000_15(this, 338)));
        }
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, C05F3.LIZ(500L, new ALambdaS899S0100000_15(this, 339)));
        }
        this.x = new InterfaceC270380Abx() { // from class: X.0PhJ
            @Override // X.InterfaceC270380Abx
            public final void LIZ(boolean z) {
                int i;
                KtvMusic music;
                this.LIZ.l2(z);
                if (z) {
                    i = R.string.__res_0x7f119d67;
                } else {
                    i = R.string.__res_0x7f119e1d;
                }
                ToastUtil.centerToast(i);
                MusicPanel musicPanel = this.LIZ.b;
                if (musicPanel != null && (music = musicPanel.getMusic()) != null) {
                    music.LJJJ(z);
                }
            }
        };
    }
}
