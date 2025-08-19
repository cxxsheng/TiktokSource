package com.bytedance.android.live.ktv.common.karaokestation.view.secondleveltab;

import X.C05F3;
import X.C1621630sBy;
import X.C655810PhA;
import X.InterfaceC270380Abx;
import X.InterfaceC655790Ph8;
import Y.ACListenerS52S0100000_15;
import android.graphics.Rect;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.ktv.common.karaokestation.view.secondleveltab.CommonSongListItemViewHolder;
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

/* loaded from: classes8.dex */
public final class CommonSongListItemViewHolder extends RecyclerView.ViewHolder {
    public final InterfaceC655790Ph8 a;
    public final Lazy b;
    public final Lazy c;
    public final Lazy d;
    public final Lazy e;
    public final Lazy f;
    public final Lazy g;
    public final Lazy h;
    public final Lazy i;
    public MusicPanel j;
    public final C655810PhA k;

    public final TextView h2() {
        return (TextView) this.h.getValue();
    }

    public final void i2(boolean z) {
        float f;
        int iLIZ;
        View view = (View) this.g.getValue();
        if (view != null) {
            if (z) {
                iLIZ = R.drawable.__res_0x7f086e2c;
            } else {
                iLIZ = KtvOrderSongThemeManager.LIZ(103);
            }
            view.setBackgroundResource(iLIZ);
        }
        KtvUtilsKt.LJJIL((View) this.g.getValue(), z);
        View view2 = (View) this.g.getValue();
        if (view2 != null) {
            if (z) {
                f = 1.0f;
            } else {
                f = 0.6f;
            }
            view2.setAlpha(f);
        }
    }

    public final void j2(boolean z) {
        if (z) {
            TextView textViewH2 = h2();
            if (textViewH2 != null) {
                textViewH2.setClickable(false);
            }
            TextView textViewH22 = h2();
            if (textViewH22 != null) {
                KtvOrderSongThemeManager.LIZJ(102, textViewH22);
            }
            TextView textViewH23 = h2();
            if (textViewH23 != null) {
                textViewH23.setText(C1621630sBy.LJJIII(R.string.__res_0x7f119f27));
            }
            TextView textViewH24 = h2();
            if (textViewH24 != null) {
                textViewH24.setTextColor(C1621630sBy.LJ(R.color.__res_0x7f06203c));
            }
            TextView textViewH25 = h2();
            if (textViewH25 != null) {
                KtvOrderSongThemeManager.LIZLLL(106, textViewH25);
                return;
            }
            return;
        }
        TextView textViewH26 = h2();
        if (textViewH26 != null) {
            textViewH26.setClickable(true);
        }
        TextView textViewH27 = h2();
        if (textViewH27 != null) {
            textViewH27.setBackgroundResource(R.drawable.__res_0x7f0862ac);
        }
        TextView textViewH28 = h2();
        if (textViewH28 != null) {
            textViewH28.setText(C1621630sBy.LJJIII(R.string.__res_0x7f119f26));
        }
        TextView textViewH29 = h2();
        if (textViewH29 == null) {
            return;
        }
        textViewH29.setTextColor(C1621630sBy.LJ(R.color.__res_0x7f06203b));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v17, types: [X.0PhA] */
    public CommonSongListItemViewHolder(View itemView, InterfaceC655790Ph8 interfaceC655790Ph8) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.a = interfaceC655790Ph8;
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(itemView, 65));
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(itemView, 69));
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(itemView, 70));
        Lazy lazy = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(itemView, 71));
        this.e = lazy;
        Lazy lazy2 = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(itemView, 68));
        this.f = lazy2;
        Lazy lazy3 = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(itemView, 66));
        this.g = lazy3;
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(itemView, 72));
        Lazy lazy4 = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(itemView, 67));
        this.i = lazy4;
        TextView textView = (TextView) lazy.getValue();
        if (textView != null) {
            KtvOrderSongThemeManager.LIZLLL(10, textView);
        }
        TextView textView2 = (TextView) lazy2.getValue();
        if (textView2 != null) {
            KtvOrderSongThemeManager.LIZLLL(101, textView2);
        }
        TextView textView3 = (TextView) lazy4.getValue();
        if (textView3 != null) {
            KtvOrderSongThemeManager.LIZLLL(KtvOrderSongThemeManager.LJIIJ, textView3);
        }
        KtvUtilsKt.LIZIZ((TextView) lazy.getValue());
        KtvUtilsKt.LIZIZ((TextView) lazy2.getValue());
        View view = (View) lazy3.getValue();
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS52S0100000_15(this, 2));
        }
        TextView textViewH2 = h2();
        if (textViewH2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textViewH2, C05F3.LIZ(500L, new ALambdaS899S0100000_15(this, 86)));
        }
        this.k = new InterfaceC270380Abx() { // from class: X.0PhA
            @Override // X.InterfaceC270380Abx
            public final void LIZ(boolean z) {
                int i;
                CommonSongListItemViewHolder commonSongListItemViewHolder;
                MusicPanel musicPanel;
                KtvMusic music;
                this.LIZ.i2(z);
                if (z) {
                    i = R.string.__res_0x7f119d67;
                } else {
                    i = R.string.__res_0x7f119e1d;
                }
                ToastUtil.centerToast(i);
                MusicPanel musicPanel2 = this.LIZ.j;
                if (musicPanel2 != null && (music = musicPanel2.getMusic()) != null) {
                    music.LJJJ(z);
                }
                if (z && (musicPanel = (commonSongListItemViewHolder = this.LIZ).j) != null) {
                    Rect rect = new Rect();
                    int[] iArr = new int[2];
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(commonSongListItemViewHolder.itemView, iArr);
                    View view2 = commonSongListItemViewHolder.itemView;
                    rect.left = iArr[0] + ((int) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.ibr).getX());
                    rect.top = iArr[1] + ((int) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.ibr).getY());
                    rect.right = rect.left + GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.ibr).getWidth();
                    rect.bottom = rect.top + GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.ibr).getHeight();
                    musicPanel.setRectForVisible(rect);
                }
            }
        };
    }
}
