package X;

import android.view.View;
import android.widget.TextSwitcher;
import android.widget.TextView;
import android.widget.ViewAnimator;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.uisize.utils.UiSizeChangeExtKt;
import com.ss.android.ugc.aweme.feed.quick.helper.uisize.FeedRightMenu;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS318S0300000_44;
import kotlin.jvm.internal.ALambdaS569S0200000_44;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.19dr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21628019dr {
    public static final Map<FeedRightMenu, InterfaceC21628119ds> LIZ;

    static {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LIZ = linkedHashMap;
        new LinkedHashMap();
        linkedHashMap.put(FeedRightMenu.DIGG, new C1EPE() { // from class: X.1EPC
            @Override // X.C1EPE
            public final void LIZIZ(View view) {
                TextView textView;
                View viewLJIIZILJ = UiSizeChangeExtKt.LJIIZILJ(R.id.f6g, view);
                if ((viewLJIIZILJ instanceof TextView) && (textView = (TextView) viewLJIIZILJ) != null) {
                    textView.setTextColor(-1);
                    textView.setShadowLayer(7.5f, 0.0f, 0.5f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#80000000"));
                }
            }
        });
        linkedHashMap.put(FeedRightMenu.COLLECT, new C1EPE() { // from class: X.1EPB
            @Override // X.C1EPE
            public final void LIZIZ(View view) {
                TextView textView;
                View viewLJIIZILJ = UiSizeChangeExtKt.LJIIZILJ(R.id.d5x, view);
                if ((viewLJIIZILJ instanceof TextView) && (textView = (TextView) viewLJIIZILJ) != null) {
                    textView.setTextColor(-1);
                    textView.setShadowLayer(7.5f, 0.0f, 0.5f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#80000000"));
                }
            }
        });
        linkedHashMap.put(FeedRightMenu.COMMENT, new C1EPE() { // from class: X.1EP8
            @Override // X.C1EPE
            public final void LIZIZ(View view) {
                View viewLJIIZILJ;
                TextView textView;
                ViewAnimator viewAnimator;
                View currentView = null;
                if (view != null) {
                    viewLJIIZILJ = UiSizeChangeExtKt.LJIIZILJ(R.id.d_k, view);
                } else {
                    viewLJIIZILJ = null;
                }
                if ((viewLJIIZILJ instanceof TextSwitcher) && (viewAnimator = (ViewAnimator) viewLJIIZILJ) != null) {
                    currentView = viewAnimator.getCurrentView();
                }
                if ((currentView instanceof DuxTextView) && (textView = (TextView) currentView) != null) {
                    textView.setTextColor(-1);
                    textView.setShadowLayer(7.5f, 0.0f, 0.5f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#80000000"));
                }
            }
        });
        linkedHashMap.put(FeedRightMenu.SHARE, new C1EPE() { // from class: X.1EPD
            @Override // X.C1EPE
            public final void LIZIZ(View view) {
                TextView textView;
                View viewLJIIZILJ = UiSizeChangeExtKt.LJIIZILJ(R.id.x1__res_0x7f0a9cee, view);
                if ((viewLJIIZILJ instanceof TextView) && (textView = (TextView) viewLJIIZILJ) != null) {
                    textView.setTextColor(-1);
                    textView.setShadowLayer(7.5f, 0.0f, 0.5f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#80000000"));
                }
            }
        });
        linkedHashMap.put(FeedRightMenu.DISLIKE, new C1EPE() { // from class: X.1EP9
            @Override // X.C1EPE
            public final void LIZIZ(View view) {
                TextView textView;
                View viewLJIIZILJ = UiSizeChangeExtKt.LJIIZILJ(R.id.f8__res_0x7f0a2c3b, view);
                if ((viewLJIIZILJ instanceof DuxTextView) && (textView = (TextView) viewLJIIZILJ) != null) {
                    textView.setTextColor(-1);
                    textView.setShadowLayer(7.5f, 0.0f, 0.5f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#80000000"));
                }
            }
        });
        linkedHashMap.put(FeedRightMenu.GOLD_LIKE, new C1EPE() { // from class: X.1EPA
            @Override // X.C1EPE
            public final void LIZIZ(View view) {
                TextView textView;
                View viewLJIIZILJ = UiSizeChangeExtKt.LJIIZILJ(R.id.j5__res_0x7f0a44dd, view);
                if ((viewLJIIZILJ instanceof DuxTextView) && (textView = (TextView) viewLJIIZILJ) != null) {
                    textView.setTextColor(-1);
                    textView.setShadowLayer(7.5f, 0.0f, 0.5f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#80000000"));
                }
            }
        });
    }

    public static void LIZ(FeedRightMenu type, View view, Aweme aweme) {
        Intrinsics.checkNotNullParameter(type, "type");
        new ALambdaS569S0200000_44(type, view, 48);
        ALambdaS318S0300000_44 aLambdaS318S0300000_44 = new ALambdaS318S0300000_44(type, view, aweme, 13);
        if (C192240102p.LIZ(aweme)) {
            aLambdaS318S0300000_44.invoke();
        }
    }
}
