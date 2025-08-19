package com.bytedance.android.livesdk.interactivity.api.publicscreen.highlight;

import X.C04YF;
import X.C1588990rLK;
import X.C1594130rTc;
import X.C1610470rty;
import X.C1674706aM;
import X.C1963307fo;
import X.InterfaceC1583400rCJ;
import X.InterfaceC1585630rFu;
import X.InterfaceC1588880rL9;
import X.InterfaceC1702406ep;
import android.view.View;
import android.widget.TextView;
import com.bytedance.android.live.core.utils.ScreenUtils;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext;
import com.bytedance.android.livesdk.utils.ManyAnimator;
import com.bytedance.ies.sdk.widgets.DataCenter;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS330S0000000_32;
import kotlin.jvm.internal.ALambdaS476S0200000_3;
import kotlin.jvm.internal.ALambdaS56S0210000_32;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class PSHighlightRenderHelper {
    public static final int LIZ = UtilityKotlinExtentionsKt.LJIIJ(100);
    public static final int LIZIZ = UtilityKotlinExtentionsKt.LJIIJ(8);
    public static final int LIZJ = UtilityKotlinExtentionsKt.LJIIJ(3);
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS330S0000000_32.get$arr$(280));

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class AnimType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ AnimType[] $VALUES;
        public static final AnimType None;
        public static final AnimType VerticalFadeSlide;

        public static EnumEntries<AnimType> getEntries() {
            return $ENTRIES;
        }

        public static AnimType[] values() {
            return (AnimType[]) $VALUES.clone();
        }

        static {
            AnimType animType = new AnimType("None", 0);
            None = animType;
            AnimType animType2 = new AnimType("VerticalFadeSlide", 1);
            VerticalFadeSlide = animType2;
            AnimType[] animTypeArr = {animType, animType2};
            $VALUES = animTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(animTypeArr);
        }

        public static AnimType valueOf(String str) {
            return (AnimType) Enum.valueOf(AnimType.class, str);
        }

        public AnimType(String str, int i) {
        }
    }

    public static float LIZJ(View view) {
        int measuredHeight = view.getMeasuredHeight();
        if (measuredHeight <= 0) {
            view.measure(View.MeasureSpec.makeMeasureSpec(ScreenUtils.getScreenWidth(), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(LIZ, Integer.MIN_VALUE));
            measuredHeight = view.getMeasuredHeight();
        }
        return measuredHeight;
    }

    @JvmStatic
    public static final void LIZ(DataCenter dataCenter, TextView textView) {
        InterfaceC1702406ep<InterfaceC1585630rFu> interfaceC1702406epQf;
        InterfaceC1585630rFu value;
        InterfaceC1588880rL9 interfaceC1588880rL9LLJI;
        C1588990rLK c1588990rLKLLJI;
        MiddlewareRoomContext.y8.getClass();
        InterfaceC1583400rCJ interfaceC1583400rCJLIZ = C1674706aM.LIZ(dataCenter, C04YF.LIZ(0L, dataCenter));
        if (interfaceC1583400rCJLIZ != null && (interfaceC1702406epQf = interfaceC1583400rCJLIZ.Qf()) != null && (value = interfaceC1702406epQf.getValue()) != null && (interfaceC1588880rL9LLJI = value.LLJI()) != null && (c1588990rLKLLJI = interfaceC1588880rL9LLJI.LLJI()) != null && textView != null) {
            c1588990rLKLLJI.LIZ(textView, true);
            int i = LIZIZ;
            int i2 = LIZJ;
            textView.setPadding(i, i2, i, i2);
        }
    }

    @JvmStatic
    public static final ManyAnimator.Controller LIZIZ(View view, boolean z, AnimType animType, Function0<Unit> onEnd) {
        Intrinsics.checkNotNullParameter(animType, "animType");
        Intrinsics.checkNotNullParameter(onEnd, "onEnd");
        if (view == null) {
            ALambdaS916S0100000_32 aLambdaS916S0100000_32 = new ALambdaS916S0100000_32(onEnd, (Function0<Unit>) 497);
            ManyAnimator.Companion.getClass();
            return C1963307fo.LIZIZ(aLambdaS916S0100000_32, C1610470rty.LIZ());
        }
        int i = C1594130rTc.LIZ[animType.ordinal()];
        if (i != 1) {
            if (i == 2) {
                ALambdaS56S0210000_32 aLambdaS56S0210000_32 = new ALambdaS56S0210000_32((Function0) onEnd, (Function0<Unit>) view, (View) z, true);
                ManyAnimator.Companion.getClass();
                return C1963307fo.LIZIZ(aLambdaS56S0210000_32, C1610470rty.LIZ());
            }
            throw new NoWhenBranchMatchedException();
        }
        ALambdaS476S0200000_3 aLambdaS476S0200000_3 = new ALambdaS476S0200000_3(view, (View) onEnd, (Function0<Unit>) 107);
        ManyAnimator.Companion.getClass();
        return C1963307fo.LIZIZ(aLambdaS476S0200000_3, C1610470rty.LIZ());
    }
}
