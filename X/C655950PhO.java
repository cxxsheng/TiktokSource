package X;

import Y.ACListenerS52S0100000_15;
import android.graphics.Rect;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.ktv.common.ordersong.theme.KtvOrderSongThemeManager;
import com.bytedance.android.live.ktv.common.util.KtvUtilsKt;
import com.bytedance.android.livesdk.message.model.KtvMusic;
import com.bytedance.android.livesdk.message.model.MusicPanel;
import com.ss.android.ugc.aweme.R;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS846S0100000_15;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PhO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C655950PhO extends RecyclerView.ViewHolder implements C0PRX {
    public final InterfaceC655990PhS a;
    public final Lazy b;
    public final Lazy c;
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
    public final Lazy f1968m;
    public final Lazy n;
    public final Lazy o;
    public MusicPanel p;
    public final C655970PhQ q;
    public final View r;
    public final Lazy s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f1969t;
    public final Lazy u;
    public final Lazy v;
    public final Lazy w;
    public final Lazy x;
    public final Lazy y;

    public final TextView h2() {
        return (TextView) this.f1968m.getValue();
    }

    public final View i2() {
        return (View) this.i.getValue();
    }

    public final TextView j2() {
        return (TextView) this.j.getValue();
    }

    public final TextView k2() {
        return (TextView) this.l.getValue();
    }

    @Override // X.C0PRX
    public final Rect b2() {
        Rect rect = new Rect();
        int[] iArr = new int[2];
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(this.itemView, iArr);
        TextView textViewJ2 = j2();
        if (textViewJ2 != null) {
            rect.left = iArr[0] + ((int) textViewJ2.getX());
            rect.top = iArr[1] + ((int) textViewJ2.getY());
            rect.right = rect.left + textViewJ2.getWidth();
            rect.bottom = rect.top + textViewJ2.getHeight();
            return rect;
        }
        rect.left = -1;
        rect.top = -1;
        rect.right = -1;
        rect.bottom = -1;
        return rect;
    }

    public final void l2(boolean z) {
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

    @Override // X.C0PRX
    public final void S(MusicPanel music) {
        KtvMusic music2;
        Intrinsics.checkNotNullParameter(music, "music");
        MusicPanel musicPanel = this.p;
        if (musicPanel != null && (music2 = musicPanel.getMusic()) != null && music2.LJIILIIL() == music.getMusic().LJIILIIL()) {
            int state = music.getState();
            int progress = music.getProgress();
            if (state != 1) {
                if (state != 2) {
                    if (state != 4 && state != 5) {
                        return;
                    }
                    m2(true);
                    return;
                }
                TextView textViewJ2 = j2();
                if (textViewJ2 != null) {
                    KtvOrderSongThemeManager.LIZJ(102, textViewJ2);
                }
                TextView textViewJ22 = j2();
                if (textViewJ22 != null) {
                    textViewJ22.setTextColor(C1621630sBy.LJ(R.color.__res_0x7f06203c));
                }
                TextView textViewJ23 = j2();
                if (textViewJ23 == null) {
                    return;
                }
                textViewJ23.setText(C1621630sBy.LJJIIJ(R.string.__res_0x7f119e28, Integer.valueOf(progress)));
                return;
            }
            m2(false);
        }
    }

    public final void m2(boolean z) {
        if (z) {
            TextView textViewJ2 = j2();
            if (textViewJ2 != null) {
                textViewJ2.setClickable(false);
            }
            TextView textViewJ22 = j2();
            if (textViewJ22 != null) {
                KtvOrderSongThemeManager.LIZJ(102, textViewJ22);
            }
            TextView textViewJ23 = j2();
            if (textViewJ23 != null) {
                textViewJ23.setText(C1621630sBy.LJJIII(R.string.__res_0x7f119f27));
            }
            TextView textViewJ24 = j2();
            if (textViewJ24 != null) {
                textViewJ24.setTextColor(C1621630sBy.LJ(R.color.__res_0x7f06203c));
            }
            TextView textViewJ25 = j2();
            if (textViewJ25 != null) {
                KtvOrderSongThemeManager.LIZLLL(106, textViewJ25);
                return;
            }
            return;
        }
        TextView textViewJ26 = j2();
        if (textViewJ26 != null) {
            textViewJ26.setClickable(true);
        }
        TextView textViewJ27 = j2();
        if (textViewJ27 != null) {
            textViewJ27.setBackgroundResource(R.drawable.__res_0x7f0862ac);
        }
        String strLJ = this.a.LJ();
        TextView textViewJ28 = j2();
        if (textViewJ28 != null) {
            if (TextUtils.isEmpty(strLJ)) {
                strLJ = C1621630sBy.LJJIII(R.string.__res_0x7f119f26);
            }
            textViewJ28.setText(strLJ);
        }
        TextView textViewJ29 = j2();
        if (textViewJ29 == null) {
            return;
        }
        textViewJ29.setTextColor(C1621630sBy.LJ(R.color.__res_0x7f06203b));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v27, types: [X.0PhQ] */
    public C655950PhO(View itemView, InterfaceC655990PhS songListViewCallback) {
        super(itemView);
        Intrinsics.checkNotNullParameter(songListViewCallback, "songListViewCallback");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.a = songListViewCallback;
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(itemView, 364));
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(itemView, 367));
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(itemView, 368));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(itemView, 369));
        Lazy lazy = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(itemView, 371));
        this.f = lazy;
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(itemView, 382));
        Lazy lazy2 = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(itemView, 383));
        this.h = lazy2;
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(itemView, 365));
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(itemView, 380));
        Lazy lazy3 = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(itemView, 366));
        this.k = lazy3;
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(itemView, 381));
        this.f1968m = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(itemView, 363));
        this.n = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(itemView, 373));
        this.o = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(itemView, 372));
        this.q = new InterfaceC270380Abx() { // from class: X.0PhQ
            @Override // X.InterfaceC270380Abx
            public final void LIZ(boolean z) {
                int i;
                C655950PhO c655950PhO;
                MusicPanel musicPanel;
                KtvMusic music;
                this.LIZ.l2(z);
                if (z) {
                    i = R.string.__res_0x7f119d67;
                } else {
                    i = R.string.__res_0x7f119e1d;
                }
                ToastUtil.centerToast(i);
                MusicPanel musicPanel2 = this.LIZ.p;
                if (musicPanel2 != null && (music = musicPanel2.getMusic()) != null) {
                    music.LJJJ(z);
                }
                if (z && (musicPanel = (c655950PhO = this.LIZ).p) != null) {
                    Rect rect = new Rect();
                    int[] iArr = new int[2];
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(c655950PhO.itemView, iArr);
                    View viewI2 = c655950PhO.i2();
                    if (viewI2 != null) {
                        rect.left = iArr[0] + ((int) viewI2.getX());
                        rect.top = iArr[1] + ((int) viewI2.getY());
                        rect.right = rect.left + viewI2.getWidth();
                        rect.bottom = rect.top + viewI2.getHeight();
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
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.wk9);
        this.r = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.s = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(itemView, 379));
        this.f1969t = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(itemView, 377));
        this.u = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(itemView, 375));
        this.v = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(itemView, 376));
        this.w = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(itemView, 378));
        this.x = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(itemView, 374));
        this.y = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(itemView, 370));
        TextView textView = (TextView) lazy.getValue();
        if (textView != null) {
            KtvOrderSongThemeManager.LIZLLL(10, textView);
        }
        TextView textView2 = (TextView) lazy2.getValue();
        if (textView2 != null) {
            KtvOrderSongThemeManager.LIZLLL(101, textView2);
        }
        TextView textView3 = (TextView) lazy2.getValue();
        if (textView3 != null) {
            textView3.setMaxWidth(C1621630sBy.LIZJ(78.0f));
        }
        TextView textViewK2 = k2();
        if (textViewK2 != null) {
            KtvOrderSongThemeManager.LIZLLL(KtvOrderSongThemeManager.LIZ, textViewK2);
        }
        TextView textView4 = (TextView) lazy3.getValue();
        if (textView4 != null) {
            KtvOrderSongThemeManager.LIZLLL(KtvOrderSongThemeManager.LJIIJ, textView4);
        }
        KtvUtilsKt.LIZIZ((TextView) lazy.getValue());
        View viewI2 = i2();
        if (viewI2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewI2, new ACListenerS52S0100000_15(this, 28));
        }
        TextView textViewJ2 = j2();
        if (textViewJ2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textViewJ2, C05F3.LIZ(500L, new ALambdaS899S0100000_15(this, 461)));
        }
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, C05F3.LIZ(500L, new ALambdaS899S0100000_15(this, 462)));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:247:0x045d  */
    @Override // X.C0PRX
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLLJ(com.bytedance.android.livesdk.message.model.MusicPanel r21, com.bytedance.android.livesdk.ktvimpl.base.karaokestation.ktvcomponent.view.secondleveltab.TriggerType r22) {
        /*
            Method dump skipped, instructions count: 1418
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C655950PhO.LLLJ(com.bytedance.android.livesdk.message.model.MusicPanel, com.bytedance.android.livesdk.ktvimpl.base.karaokestation.ktvcomponent.view.secondleveltab.TriggerType):void");
    }
}
