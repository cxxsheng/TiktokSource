package com.bytedance.android.livehostapi.business.depend.openplatform.dux;

import android.util.TypedValue;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes25.dex */
public final class DuxPopupNoticeConfig {
    public Function1<? super ImageView, Unit> LIZ;
    public String LIZIZ;
    public String LIZJ;
    public Function1<? super ImageView, Unit> LIZLLL;
    public String LJ;
    public Function1<? super Button, Unit> LJFF;
    public boolean LJI;
    public View LJII;
    public final int LJIIIIZZ = 81;
    public int LJIIIZ = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    public final long LJIIJ = 5000;
    public boolean LJIIJJI = true;
    public HideCallback LJIIL;

    public final void setAnchorView(View view) {
        this.LJII = view;
    }

    public final void setEnableAutoDismiss(boolean z) {
        this.LJIIJJI = z;
    }

    public final void setHideCallback(HideCallback hideCallback) {
        this.LJIIL = hideCallback;
    }

    public final void setLeftIconAttrs(Function1<? super ImageView, Unit> function1) {
        this.LIZ = function1;
    }

    public final void setLeftSubTitle(String str) {
        this.LIZJ = str;
    }

    public final void setLeftTitle(String str) {
        this.LIZIZ = str;
    }

    public final void setRightIconAttrs(Function1<? super ImageView, Unit> function1) {
        this.LIZLLL = function1;
    }

    public final void setRightTextAttrs(Function1<? super Button, Unit> function1) {
        this.LJFF = function1;
    }

    public final void setRightTitle(String str) {
        this.LJ = str;
    }

    public final void setUseButtonStyleAtEnd(boolean z) {
        this.LJI = z;
    }

    public final void setYOffset(int i) {
        this.LJIIIZ = i;
    }

    /* loaded from: classes48.dex */
    public interface HideCallback {

        /* renamed from: com.bytedance.android.livehostapi.business.depend.openplatform.dux.DuxPopupNoticeConfig$HideCallback$-CC, reason: invalid class name */
        /* loaded from: classes25.dex */
        public final /* synthetic */ class CC {
        }

        void beforeHide(ILiveDuxPopupNotice iLiveDuxPopupNotice, int i);

        void onHide(ILiveDuxPopupNotice iLiveDuxPopupNotice, int i);

        public static final class DefaultImpls {
            public static void beforeHide(HideCallback hideCallback, ILiveDuxPopupNotice obj, int i) {
                Intrinsics.checkNotNullParameter(obj, "obj");
                hideCallback.beforeHide(obj, i);
            }
        }
    }
}
