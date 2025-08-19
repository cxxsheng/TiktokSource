package com.bytedance.android.gamecp.hybrid_impl.lynx.ui.gamecpWaveProgress;

import X.C835390Wj8;
import X.C835410WjA;
import Y.AUListenerS205S0100000_20;
import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.view.animation.LinearInterpolator;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.react.bridge.ReadableArray;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.LynxProp;
import com.lynx.tasm.behavior.ui.LynxUI;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class GamecpWaveProgressLynxView extends LynxUI<C835390Wj8> {
    @Override // com.lynx.tasm.behavior.ui.LynxUI, com.lynx.tasm.behavior.ui.LynxBaseUI
    public final void destroy() {
        C835390Wj8 view = getView();
        ValueAnimator valueAnimator = view.h;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        view.h = null;
        super.destroy();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GamecpWaveProgressLynxView(LynxContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @LynxProp(name = "progress")
    public final void setProgress(float f) {
        getView().setProgress(f);
    }

    @LynxProp(name = "gradient-direction")
    public final void setGradientDirection(int i) {
        C835410WjA c835410WjA = GradientDirection.Companion;
        Integer numValueOf = Integer.valueOf(i);
        c835410WjA.getClass();
        for (GradientDirection gradientDirection : GradientDirection.values()) {
            int value = gradientDirection.getValue();
            if (numValueOf != null && value == numValueOf.intValue()) {
                getView().setGradientDirection(gradientDirection);
                return;
            }
        }
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI
    public final View createView(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        C835390Wj8 c835390Wj8 = new C835390Wj8(context);
        if (c835390Wj8.h == null) {
            ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, c835390Wj8.d);
            c835390Wj8.h = valueAnimatorOfInt;
            if (valueAnimatorOfInt != null) {
                valueAnimatorOfInt.setDuration(2000L);
            }
            ValueAnimator valueAnimator = c835390Wj8.h;
            if (valueAnimator != null) {
                valueAnimator.setRepeatCount(-1);
            }
            ValueAnimator valueAnimator2 = c835390Wj8.h;
            if (valueAnimator2 != null) {
                valueAnimator2.setInterpolator(new LinearInterpolator());
            }
            ValueAnimator valueAnimator3 = c835390Wj8.h;
            if (valueAnimator3 != null) {
                valueAnimator3.addUpdateListener(new AUListenerS205S0100000_20(c835390Wj8, 138));
            }
            ValueAnimator valueAnimator4 = c835390Wj8.h;
            if (valueAnimator4 != null) {
                valueAnimator4.start();
            }
        }
        return c835390Wj8;
    }

    @LynxProp(name = "colors")
    public final void setColors(ReadableArray colors) {
        String str;
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor;
        Intrinsics.checkNotNullParameter(colors, "colors");
        ArrayList<Object> arrayListAsArrayList = colors.asArrayList();
        if (arrayListAsArrayList != null) {
            ArrayList arrayList = new ArrayList();
            Iterator<Object> it = arrayListAsArrayList.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                if (next instanceof String) {
                    str = (String) next;
                } else {
                    str = null;
                }
                if (str != null) {
                    try {
                        if (str.length() == 9) {
                            iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#" + ((Object) str.subSequence(7, 9)) + ((Object) str.subSequence(1, 7)));
                        } else {
                            iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str);
                        }
                        Integer numValueOf = Integer.valueOf(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
                        if (numValueOf != null) {
                            arrayList.add(numValueOf);
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.g.hyb.ly.ui.gam104.gam105", "pacol", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            }
            int[] intArray = CollectionsKt___CollectionsKt.toIntArray(arrayList);
            if (intArray != null && intArray.length != 0) {
                getView().setColors(intArray);
            }
        }
    }
}
