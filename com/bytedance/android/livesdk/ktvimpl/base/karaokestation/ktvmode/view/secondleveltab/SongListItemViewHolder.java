package com.bytedance.android.livesdk.ktvimpl.base.karaokestation.ktvmode.view.secondleveltab;

import X.C05F3;
import X.C0PRX;
import X.C1621630sBy;
import X.C269880Ab9;
import X.C655070Pfy;
import X.C655960PhP;
import X.InterfaceC270380Abx;
import X.InterfaceC655990PhS;
import Y.ACListenerS43S0100000_6;
import android.content.Context;
import android.graphics.Rect;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.ktv.common.ordersong.theme.KtvOrderSongThemeManager;
import com.bytedance.android.live.ktv.common.util.KtvUtilsKt;
import com.bytedance.android.livesdk.config.LIVE_KTV_SINGING_RECORD_AB_CONFIG;
import com.bytedance.android.livesdk.ktvimpl.base.karaokestation.ktvmode.view.secondleveltab.SongListItemViewHolder;
import com.bytedance.android.livesdk.message.model.KtvMusic;
import com.bytedance.android.livesdk.message.model.MusicPanel;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS846S0100000_15;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class SongListItemViewHolder extends RecyclerView.ViewHolder implements C0PRX {
    public final C655960PhP A;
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
    public final Lazy f6694m;
    public final LIVE_KTV_SINGING_RECORD_AB_CONFIG n;
    public final Lazy o;
    public final Lazy p;
    public final Lazy q;
    public final Lazy r;
    public final Lazy s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f6695t;
    public final Lazy u;
    public final Lazy v;
    public final Lazy w;
    public final Lazy x;
    public final Lazy y;
    public final Lazy z;

    public final View h2() {
        return (View) this.y.getValue();
    }

    public final TextView i2() {
        return (TextView) this.r.getValue();
    }

    public final TextView j2() {
        return (TextView) this.f6695t.getValue();
    }

    public final TextView k2() {
        return (TextView) this.z.getValue();
    }

    @Override // X.C0PRX
    public final Rect b2() {
        Rect rect = new Rect();
        int[] iArr = new int[2];
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(this.itemView, iArr);
        TextView textViewK2 = k2();
        if (textViewK2 != null) {
            rect.left = iArr[0] + ((int) textViewK2.getX());
            rect.top = iArr[1] + ((int) textViewK2.getY());
            rect.right = rect.left + textViewK2.getWidth();
            rect.bottom = rect.top + textViewK2.getHeight();
            return rect;
        }
        rect.left = -1;
        rect.top = -1;
        rect.right = -1;
        rect.bottom = -1;
        return rect;
    }

    public final void l2() {
        String strLJIJJ;
        Object objValueOf;
        long jLJIILIIL;
        KtvMusic music;
        KtvMusic music2;
        KtvMusic music3;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("trySelectSong:");
        MusicPanel musicPanel = this.b;
        if (musicPanel != null && (music3 = musicPanel.getMusic()) != null) {
            strLJIJJ = music3.LJIJJ();
        } else {
            strLJIJJ = null;
        }
        sb.append(strLJIJJ);
        sb.append('-');
        MusicPanel musicPanel2 = this.b;
        if (musicPanel2 != null && (music2 = musicPanel2.getMusic()) != null) {
            objValueOf = Long.valueOf(music2.LJIILIIL());
        } else {
            objValueOf = "null";
        }
        sb.append(objValueOf);
        String strRelease = StringBuilderCache.release(sb);
        String strLIZIZ = C269880Ab9.LIZIZ();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(strRelease);
        sb2.append(", invoke class :");
        sb2.append(SongListItemViewHolder.class.getSimpleName());
        ALogger.i(strLIZIZ, StringBuilderCache.release(sb2));
        if (this.a.LJI(this.b)) {
            Context context = this.itemView.getContext();
            MusicPanel musicPanel3 = this.b;
            if (context != null && musicPanel3 != null) {
                this.a.LJIIIIZZ(context, musicPanel3, this);
                return;
            }
            return;
        }
        MusicPanel musicPanel4 = this.b;
        if (musicPanel4 != null && (music = musicPanel4.getMusic()) != null) {
            jLJIILIIL = music.LJIILIIL();
        } else {
            jLJIILIIL = 0;
        }
        C655070Pfy.LIZ(-1, jLJIILIIL);
    }

    public final void m2(boolean z) {
        float f;
        int iLIZ;
        KtvUtilsKt.LJJIL(h2(), z);
        View viewH2 = h2();
        if (viewH2 != null) {
            if (z) {
                iLIZ = R.drawable.__res_0x7f086e2c;
            } else {
                iLIZ = KtvOrderSongThemeManager.LIZ(103);
            }
            viewH2.setBackgroundResource(iLIZ);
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

    @Override // X.C0PRX
    public final void S(MusicPanel music) {
        KtvMusic music2;
        Intrinsics.checkNotNullParameter(music, "music");
        MusicPanel musicPanel = this.b;
        if (musicPanel != null && (music2 = musicPanel.getMusic()) != null && music2.LJIILIIL() == music.getMusic().LJIILIIL()) {
            int state = music.getState();
            int progress = music.getProgress();
            if (state != 1) {
                if (state != 2) {
                    if (state != 4 && state != 5) {
                        return;
                    }
                    o2(true);
                    return;
                }
                TextView textViewK2 = k2();
                if (textViewK2 != null) {
                    KtvOrderSongThemeManager.LIZJ(102, textViewK2);
                }
                TextView textViewK22 = k2();
                if (textViewK22 != null) {
                    textViewK22.setTextColor(C1621630sBy.LJ(R.color.__res_0x7f06203c));
                }
                TextView textViewK23 = k2();
                if (textViewK23 == null) {
                    return;
                }
                textViewK23.setText(C1621630sBy.LJJIIJ(R.string.__res_0x7f119e28, Integer.valueOf(progress)));
                return;
            }
            o2(false);
        }
    }

    public final void o2(boolean z) {
        if (z) {
            TextView textViewK2 = k2();
            if (textViewK2 != null) {
                textViewK2.setClickable(false);
            }
            TextView textViewK22 = k2();
            if (textViewK22 != null) {
                KtvOrderSongThemeManager.LIZJ(102, textViewK22);
            }
            TextView textViewK23 = k2();
            if (textViewK23 != null) {
                textViewK23.setText(C1621630sBy.LJJIII(R.string.__res_0x7f119f27));
            }
            TextView textViewK24 = k2();
            if (textViewK24 != null) {
                textViewK24.setTextColor(C1621630sBy.LJ(R.color.__res_0x7f06203c));
            }
            TextView textViewK25 = k2();
            if (textViewK25 != null) {
                KtvOrderSongThemeManager.LIZLLL(106, textViewK25);
                return;
            }
            return;
        }
        TextView textViewK26 = k2();
        if (textViewK26 != null) {
            textViewK26.setClickable(true);
        }
        TextView textViewK27 = k2();
        if (textViewK27 != null) {
            textViewK27.setBackgroundResource(R.drawable.__res_0x7f0862ac);
        }
        String strLJ = this.a.LJ();
        TextView textViewK28 = k2();
        if (textViewK28 != null) {
            if (TextUtils.isEmpty(strLJ)) {
                strLJ = C1621630sBy.LJJIII(R.string.__res_0x7f119f26);
            }
            textViewK28.setText(strLJ);
        }
        TextView textViewK29 = k2();
        if (textViewK29 == null) {
            return;
        }
        textViewK29.setTextColor(C1621630sBy.LJ(R.color.__res_0x7f06203b));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v51, types: [X.0PhP] */
    public SongListItemViewHolder(View itemView, InterfaceC655990PhS songListViewCallback) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(songListViewCallback, "songListViewCallback");
        this.a = songListViewCallback;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.wk9);
        this.c = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(itemView, 359));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(itemView, 357));
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(itemView, 355));
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(itemView, 356));
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(itemView, 358));
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(itemView, 354));
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(itemView, 349));
        this.k = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._48c_res_0x7f0aca17);
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(itemView, 361));
        this.f6694m = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(itemView, 362));
        this.n = LIVE_KTV_SINGING_RECORD_AB_CONFIG.INSTANCE;
        this.o = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(itemView, 347));
        this.p = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(itemView, 345));
        this.q = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(itemView, 348));
        this.r = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(itemView, 350));
        this.s = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(itemView, 352));
        this.f6695t = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(itemView, 351));
        Lazy lazy = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(itemView, 346));
        this.u = lazy;
        this.v = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(itemView, 353));
        Lazy lazy2 = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(itemView, 344));
        this.w = lazy2;
        Lazy lazy3 = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(itemView, 342));
        this.x = lazy3;
        this.y = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(itemView, 343));
        this.z = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(itemView, 360));
        TextView textViewI2 = i2();
        if (textViewI2 != null) {
            KtvOrderSongThemeManager.LIZLLL(10, textViewI2);
        }
        TextView textView = (TextView) lazy.getValue();
        if (textView != null) {
            KtvOrderSongThemeManager.LIZLLL(101, textView);
        }
        TextView textViewJ2 = j2();
        if (textViewJ2 != null) {
            KtvOrderSongThemeManager.LIZLLL(101, textViewJ2);
        }
        TextView textView2 = (TextView) lazy2.getValue();
        if (textView2 != null) {
            KtvOrderSongThemeManager.LIZLLL(KtvOrderSongThemeManager.LJIIJ, textView2);
        }
        KtvUtilsKt.LIZIZ(i2());
        KtvUtilsKt.LIZIZ((TextView) lazy.getValue());
        View view = (View) lazy3.getValue();
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS43S0100000_6(this, 285));
        }
        View viewH2 = h2();
        if (viewH2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewH2, C05F3.LIZ(500L, new ALambdaS899S0100000_15(this, 458)));
        }
        TextView textViewK2 = k2();
        if (textViewK2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textViewK2, C05F3.LIZ(500L, new ALambdaS899S0100000_15(this, 459)));
        }
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, C05F3.LIZ(500L, new ALambdaS899S0100000_15(this, 460)));
        }
        this.A = new InterfaceC270380Abx() { // from class: X.0PhP
            @Override // X.InterfaceC270380Abx
            public final void LIZ(boolean z) {
                int i;
                SongListItemViewHolder songListItemViewHolder;
                MusicPanel musicPanel;
                KtvMusic music;
                this.LIZ.m2(z);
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
                if (z && (musicPanel = (songListItemViewHolder = this.LIZ).b) != null) {
                    Rect rect = new Rect();
                    int[] iArr = new int[2];
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(songListItemViewHolder.itemView, iArr);
                    View viewH22 = songListItemViewHolder.h2();
                    if (viewH22 != null) {
                        rect.left = iArr[0] + ((int) viewH22.getX());
                        rect.top = iArr[1] + ((int) viewH22.getY());
                        rect.right = rect.left + viewH22.getWidth();
                        rect.bottom = rect.top + viewH22.getHeight();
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

    /* JADX WARN: Removed duplicated region for block: B:236:0x0414  */
    @Override // X.C0PRX
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLLJ(com.bytedance.android.livesdk.message.model.MusicPanel r23, com.bytedance.android.livesdk.ktvimpl.base.karaokestation.ktvcomponent.view.secondleveltab.TriggerType r24) {
        /*
            Method dump skipped, instructions count: 1302
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.ktvimpl.base.karaokestation.ktvmode.view.secondleveltab.SongListItemViewHolder.LLLJ(com.bytedance.android.livesdk.message.model.MusicPanel, com.bytedance.android.livesdk.ktvimpl.base.karaokestation.ktvcomponent.view.secondleveltab.TriggerType):void");
    }
}
