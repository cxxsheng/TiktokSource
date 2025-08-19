package com.bytedance.android.livesdk.ktvimpl.base.karaokestation.ktvcomponent.view.secondleveltab;

import X.C05F3;
import X.C0PRX;
import X.C1621630sBy;
import X.C269210Aa4;
import X.C655980PhR;
import X.InterfaceC270380Abx;
import X.InterfaceC655990PhS;
import Y.ACListenerS52S0100000_15;
import android.graphics.Rect;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.ktv.common.ordersong.theme.KtvOrderSongThemeManager;
import com.bytedance.android.live.ktv.common.util.KtvUtilsKt;
import com.bytedance.android.livesdk.ktvimpl.base.karaokestation.ktvcomponent.view.secondleveltab.WantListenItemViewHolder;
import com.bytedance.android.livesdk.message.model.KtvMusic;
import com.bytedance.android.livesdk.message.model.MusicPanel;
import com.bytedance.android.livesdk.message.model.WantListenInfo;
import com.ss.android.ugc.aweme.R;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS846S0100000_15;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class WantListenItemViewHolder extends RecyclerView.ViewHolder implements C0PRX {
    public final InterfaceC655990PhS a;
    public MusicPanel b;
    public final View c;
    public final Lazy d;
    public final Lazy e;
    public final Lazy f;
    public final Lazy g;
    public final Lazy h;
    public final Lazy i;
    public final Lazy j;
    public final View k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f6687m;
    public final Lazy n;
    public final Lazy o;
    public final Lazy p;
    public final Lazy q;
    public final Lazy r;
    public final Lazy s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f6688t;
    public final Lazy u;
    public final Lazy v;
    public final Lazy w;
    public final Lazy x;
    public final C655980PhR y;

    @Override // X.C0PRX
    public final Rect b2() {
        return new Rect(-1, -1, -1, -1);
    }

    public final View i2() {
        return (View) this.w.getValue();
    }

    public final TextView j2() {
        return (TextView) this.x.getValue();
    }

    @Override // X.C0PRX
    public final void S(MusicPanel music) {
        KtvMusic music2;
        Intrinsics.checkNotNullParameter(music, "music");
        MusicPanel musicPanel = this.b;
        if (musicPanel != null && (music2 = musicPanel.getMusic()) != null && music2.LJIILIIL() == music.getMusic().LJIILIIL()) {
            if (this.a.LJI(this.b)) {
                l2(false);
            } else {
                l2(true);
            }
        }
    }

    public final void k2(boolean z) {
        float f;
        int iLIZ;
        KtvUtilsKt.LJJIL(i2(), z);
        View viewI2 = i2();
        if (viewI2 != null) {
            if (z) {
                iLIZ = R.drawable.__res_0x7f086e2c;
            } else {
                iLIZ = KtvOrderSongThemeManager.LIZ(103);
            }
            viewI2.setBackgroundResource(iLIZ);
        }
        View viewI22 = i2();
        if (viewI22 != null) {
            if (z) {
                f = 1.0f;
            } else {
                f = 0.6f;
            }
            viewI22.setAlpha(f);
        }
    }

    public final void h2(MusicPanel musicPanel) {
        KtvMusic music;
        WantListenInfo wantListenInfoLJJIIZ;
        if (musicPanel != null && (music = musicPanel.getMusic()) != null && (wantListenInfoLJJIIZ = music.LJJIIZ()) != null && wantListenInfoLJJIIZ.getWantListenCount() > 0) {
            View view = this.k;
            if (view != null) {
                UtilityKotlinExtentionsKt.LJIL(view);
            }
            View view2 = (View) this.f6688t.getValue();
            if (view2 != null) {
                UtilityKotlinExtentionsKt.LJIJI(view2);
            }
            TextView textView = (TextView) this.f6687m.getValue();
            if (textView != null) {
                textView.setText(C269210Aa4.LIZ(musicPanel));
                return;
            }
            return;
        }
        View view3 = this.k;
        if (view3 == null) {
            return;
        }
        UtilityKotlinExtentionsKt.LJIJI(view3);
    }

    public final void l2(boolean z) {
        if (z) {
            TextView textViewJ2 = j2();
            if (textViewJ2 != null) {
                KtvOrderSongThemeManager.LIZJ(102, textViewJ2);
            }
            TextView textViewJ22 = j2();
            if (textViewJ22 != null) {
                textViewJ22.setText(C1621630sBy.LJJIII(R.string.__res_0x7f119f27));
            }
            TextView textViewJ23 = j2();
            if (textViewJ23 != null) {
                textViewJ23.setTextColor(C1621630sBy.LJ(R.color.__res_0x7f06203c));
            }
            TextView textViewJ24 = j2();
            if (textViewJ24 != null) {
                KtvOrderSongThemeManager.LIZLLL(106, textViewJ24);
                return;
            }
            return;
        }
        TextView textViewJ25 = j2();
        if (textViewJ25 != null) {
            textViewJ25.setBackgroundResource(R.drawable.__res_0x7f0862ac);
        }
        String strLJ = this.a.LJ();
        TextView textViewJ26 = j2();
        if (textViewJ26 != null) {
            if (TextUtils.isEmpty(strLJ)) {
                strLJ = C1621630sBy.LJJIII(R.string.__res_0x7f119f26);
            }
            textViewJ26.setText(strLJ);
        }
        TextView textViewJ27 = j2();
        if (textViewJ27 == null) {
            return;
        }
        textViewJ27.setTextColor(C1621630sBy.LJ(R.color.__res_0x7f06203b));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v48, types: [X.0PhR] */
    public WantListenItemViewHolder(View itemView, InterfaceC655990PhS songListViewCallback) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(songListViewCallback, "songListViewCallback");
        this.a = songListViewCallback;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.wk9);
        this.c = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(itemView, 306));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(itemView, 304));
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(itemView, 302));
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(itemView, 303));
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(itemView, 305));
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(itemView, 301));
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(itemView, 296));
        this.k = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._48c_res_0x7f0aca17);
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(itemView, 308));
        this.f6687m = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(itemView, 309));
        this.n = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(itemView, 294));
        this.o = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(itemView, 295));
        Lazy lazy = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(itemView, 297));
        this.p = lazy;
        Lazy lazy2 = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(itemView, 299));
        this.q = lazy2;
        this.r = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(itemView, 298));
        Lazy lazy3 = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(itemView, 293));
        this.s = lazy3;
        Lazy lazy4 = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(itemView, 300));
        this.f6688t = lazy4;
        Lazy lazy5 = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(itemView, 292));
        this.u = lazy5;
        this.v = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(itemView, 290));
        this.w = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(itemView, 291));
        this.x = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(itemView, 307));
        TextView textView = (TextView) lazy.getValue();
        if (textView != null) {
            KtvOrderSongThemeManager.LIZLLL(10, textView);
        }
        TextView textView2 = (TextView) lazy3.getValue();
        if (textView2 != null) {
            KtvOrderSongThemeManager.LIZLLL(101, textView2);
        }
        TextView textView3 = (TextView) lazy5.getValue();
        if (textView3 != null) {
            KtvOrderSongThemeManager.LIZLLL(KtvOrderSongThemeManager.LJIIJ, textView3);
        }
        KtvUtilsKt.LIZIZ((TextView) lazy.getValue());
        KtvUtilsKt.LIZIZ((TextView) lazy3.getValue());
        View view = (View) lazy2.getValue();
        if (view != null) {
            view.setVisibility(8);
        }
        View view2 = (View) lazy4.getValue();
        if (view2 != null) {
            view2.setVisibility(8);
        }
        View viewI2 = i2();
        if (viewI2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewI2, new ACListenerS52S0100000_15(this, 27));
        }
        TextView textViewJ2 = j2();
        if (textViewJ2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textViewJ2, C05F3.LIZ(500L, new ALambdaS899S0100000_15(this, 437)));
        }
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, C05F3.LIZ(500L, new ALambdaS899S0100000_15(this, 438)));
        }
        this.y = new InterfaceC270380Abx() { // from class: X.0PhR
            @Override // X.InterfaceC270380Abx
            public final void LIZ(boolean z) {
                int i;
                WantListenItemViewHolder wantListenItemViewHolder;
                MusicPanel musicPanel;
                KtvMusic music;
                this.LIZ.k2(z);
                if (z) {
                    i = R.string.__res_0x7f119d67;
                } else {
                    i = R.string.__res_0x7f119e1d;
                }
                ToastUtil.centerToast(i);
                MusicPanel musicPanel2 = this.LIZ.b;
                if (musicPanel2 != null && (music = musicPanel2.getMusic()) != null) {
                    music.LJJJ(z);
                }
                if (z && (musicPanel = (wantListenItemViewHolder = this.LIZ).b) != null) {
                    Rect rect = new Rect();
                    int[] iArr = new int[2];
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(wantListenItemViewHolder.itemView, iArr);
                    View viewI22 = wantListenItemViewHolder.i2();
                    if (viewI22 != null) {
                        rect.left = iArr[0] + ((int) viewI22.getX());
                        rect.top = iArr[1] + ((int) viewI22.getY());
                        rect.right = rect.left + viewI22.getWidth();
                        rect.bottom = rect.top + viewI22.getHeight();
                    } else {
                        rect.left = -1;
                        rect.top = -1;
                        rect.right = -1;
                        rect.bottom = -1;
                    }
                    musicPanel.setRectForVisible(rect);
                }
            }
        };
    }

    /* JADX WARN: Removed duplicated region for block: B:172:0x02d7  */
    @Override // X.C0PRX
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLLJ(com.bytedance.android.livesdk.message.model.MusicPanel r19, com.bytedance.android.livesdk.ktvimpl.base.karaokestation.ktvcomponent.view.secondleveltab.TriggerType r20) {
        /*
            Method dump skipped, instructions count: 784
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.ktvimpl.base.karaokestation.ktvcomponent.view.secondleveltab.WantListenItemViewHolder.LLLJ(com.bytedance.android.livesdk.message.model.MusicPanel, com.bytedance.android.livesdk.ktvimpl.base.karaokestation.ktvcomponent.view.secondleveltab.TriggerType):void");
    }
}
