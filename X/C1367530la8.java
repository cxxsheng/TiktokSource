package X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.SeekBar;
import com.ss.android.ugc.aweme.filter.widget.FilterTitleBar;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AFLambdaS378S0000000_20;
import kotlin.jvm.internal.AFLambdaS387S0000000_29;
import kotlin.jvm.internal.AFLambdaS442S0000000_29;
import kotlin.jvm.internal.AFLambdaS486S0000000_28;
import kotlin.jvm.internal.AFLambdaS487S0000000_29;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0la8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1367530la8 {
    public final Function3<? super ViewGroup, ? super SeekBar, ? super ImageView, ? extends InterfaceC1367410lZw> LIZ;
    public final Function2<? super View, ? super View, ? extends InterfaceC1367500la5> LIZIZ;
    public final Function2<? super Context, ? super InterfaceC1367450la0, ? extends InterfaceC1367570laC> LIZJ;
    public final Function1<? super View, ? extends InterfaceC1367580laD> LIZLLL;
    public final Function3<? super View, ? super View, ? super InterfaceC1367630laI, ? extends InterfaceC1367460la1> LJ;
    public final Function1<? super View, ? extends InterfaceC1367560laB> LJFF;
    public final Function1<? super ViewGroup, ? extends InterfaceC1367480la3> LJI;
    public final Function1<? super FilterTitleBar, ? extends InterfaceC1367490la4> LJII;

    public C1367530la8(Function3 defaultSeekBarViewProvider, Function1 customBottomRightBtnView, int i) {
        AFLambdaS442S0000000_29 defaultClearViewProvider;
        AFLambdaS442S0000000_29 defaultBoxEntranceViewProvider;
        AFLambdaS378S0000000_20 defaultOutsideTouchViewProvider;
        AFLambdaS487S0000000_29 defaultTransitionViewProvider;
        AFLambdaS387S0000000_29 defaultApplyToAllView;
        defaultSeekBarViewProvider = (i & 1) != 0 ? AFLambdaS486S0000000_28.get$arr$(2) : defaultSeekBarViewProvider;
        if ((i & 2) != 0) {
            defaultClearViewProvider = AFLambdaS442S0000000_29.get$arr$(3);
        } else {
            defaultClearViewProvider = null;
        }
        if ((i & 4) != 0) {
            defaultBoxEntranceViewProvider = AFLambdaS442S0000000_29.get$arr$(4);
        } else {
            defaultBoxEntranceViewProvider = null;
        }
        if ((i & 8) != 0) {
            defaultOutsideTouchViewProvider = AFLambdaS378S0000000_20.get$arr$(138);
        } else {
            defaultOutsideTouchViewProvider = null;
        }
        if ((i & 16) != 0) {
            defaultTransitionViewProvider = AFLambdaS487S0000000_29.get$arr$(3);
        } else {
            defaultTransitionViewProvider = null;
        }
        if ((i & 32) != 0) {
            defaultApplyToAllView = AFLambdaS387S0000000_29.get$arr$(93);
        } else {
            defaultApplyToAllView = null;
        }
        customBottomRightBtnView = (i & 64) != 0 ? AFLambdaS387S0000000_29.get$arr$(94) : customBottomRightBtnView;
        AFLambdaS387S0000000_29 defaultIFilterTitleBarView = (i & 128) != 0 ? AFLambdaS387S0000000_29.get$arr$(95) : null;
        Intrinsics.checkNotNullParameter(defaultSeekBarViewProvider, "defaultSeekBarViewProvider");
        Intrinsics.checkNotNullParameter(defaultClearViewProvider, "defaultClearViewProvider");
        Intrinsics.checkNotNullParameter(defaultBoxEntranceViewProvider, "defaultBoxEntranceViewProvider");
        Intrinsics.checkNotNullParameter(defaultOutsideTouchViewProvider, "defaultOutsideTouchViewProvider");
        Intrinsics.checkNotNullParameter(defaultTransitionViewProvider, "defaultTransitionViewProvider");
        Intrinsics.checkNotNullParameter(defaultApplyToAllView, "defaultApplyToAllView");
        Intrinsics.checkNotNullParameter(customBottomRightBtnView, "customBottomRightBtnView");
        Intrinsics.checkNotNullParameter(defaultIFilterTitleBarView, "defaultIFilterTitleBarView");
        this.LIZ = defaultSeekBarViewProvider;
        this.LIZIZ = defaultClearViewProvider;
        this.LIZJ = defaultBoxEntranceViewProvider;
        this.LIZLLL = defaultOutsideTouchViewProvider;
        this.LJ = defaultTransitionViewProvider;
        this.LJFF = defaultApplyToAllView;
        this.LJI = customBottomRightBtnView;
        this.LJII = defaultIFilterTitleBarView;
    }
}
