package com.bytedance.android.ec.hybrid.ui;

import X.C2270208oD;
import X.C2270508oG;
import X.C2270908oK;
import X.C780102uS;
import android.content.Context;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.hybrid.tools.UIToolsKt;
import com.lynx.react.bridge.Callback;
import com.lynx.react.bridge.JavaOnlyMap;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.LynxUIMethod;
import com.lynx.tasm.behavior.ui.view.UISimpleView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes45.dex */
public final class ECMarqueeViewForLynx extends UISimpleView<C2270508oG> {
    public static final C2270908oK Companion = new Object() { // from class: X.08oK
    };

    /* JADX WARN: Multi-variable type inference failed */
    @LynxUIMethod
    public final void cancelAnim() {
        ViewGroup viewGroup = (ViewGroup) getView();
        if (viewGroup != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECMarqueeViewForLynx(LynxContext lynxContext) {
        super(lynxContext);
        Intrinsics.checkNotNullParameter(lynxContext, "lynxContext");
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI
    public C2270508oG createView(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new C2270508oG(context);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @LynxUIMethod
    public final void setMarqueeStyle(ReadableMap readableMap, Callback callback) {
        HashMap<String, Object> hashMap;
        int iDoubleValue;
        int iDoubleValue2;
        int iDoubleValue3;
        int iDoubleValue4;
        Double d;
        long jDoubleValue;
        long jDoubleValue2;
        int iDoubleValue5;
        int i;
        int i2;
        Double d2;
        Double d3;
        Double d4;
        Double d5;
        Double d6;
        Double d7;
        if (readableMap != null && (hashMap = readableMap.toHashMap()) != null) {
            Object obj = hashMap.get("width");
            if ((obj instanceof Double) && (d7 = (Double) obj) != null) {
                iDoubleValue = (int) d7.doubleValue();
            } else {
                iDoubleValue = 0;
            }
            Object obj2 = hashMap.get("height");
            if ((obj2 instanceof Double) && (d6 = (Double) obj2) != null) {
                iDoubleValue2 = (int) d6.doubleValue();
            } else {
                iDoubleValue2 = 0;
            }
            Object obj3 = hashMap.get("x_position");
            if ((obj3 instanceof Double) && (d5 = (Double) obj3) != null) {
                iDoubleValue3 = (int) d5.doubleValue();
            } else {
                iDoubleValue3 = 0;
            }
            Object obj4 = hashMap.get("y_position");
            if ((obj4 instanceof Double) && (d4 = (Double) obj4) != null) {
                iDoubleValue4 = (int) d4.doubleValue();
            } else {
                iDoubleValue4 = 0;
            }
            Object obj5 = hashMap.get("alpha_anim_duration");
            if (obj5 instanceof Double) {
                d = (Double) obj5;
            } else {
                d = null;
            }
            if (d != null) {
                jDoubleValue = (long) d.doubleValue();
            } else {
                jDoubleValue = 0;
            }
            Object obj6 = hashMap.get("marquee_anim_duration");
            if ((obj6 instanceof Double) && (d3 = (Double) obj6) != null) {
                jDoubleValue2 = (long) d3.doubleValue();
            } else {
                jDoubleValue2 = 0;
            }
            Object obj7 = hashMap.get("position_type");
            if ((obj7 instanceof Double) && (d2 = (Double) obj7) != null) {
                iDoubleValue5 = (int) d2.doubleValue();
            } else {
                iDoubleValue5 = 0;
            }
            JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
            if (iDoubleValue > 0 && iDoubleValue2 >= 0 && iDoubleValue3 >= 0 && iDoubleValue4 >= 0 && jDoubleValue > 0 && jDoubleValue2 > 0 && iDoubleValue5 >= 0) {
                final C2270508oG c2270508oG = (C2270508oG) getView();
                if (c2270508oG != null) {
                    int iLIZ = UIToolsKt.LIZ(Integer.valueOf(iDoubleValue));
                    int iLIZ2 = UIToolsKt.LIZ(Integer.valueOf(iDoubleValue2));
                    int iLIZ3 = UIToolsKt.LIZ(Integer.valueOf(iDoubleValue3));
                    int iLIZ4 = UIToolsKt.LIZ(Integer.valueOf(iDoubleValue4));
                    final C780102uS c780102uS = new C780102uS(iLIZ, iLIZ2, iLIZ3, iLIZ4, jDoubleValue, jDoubleValue2, iDoubleValue5);
                    if (iLIZ > 0 && iLIZ2 > 0) {
                        c2270508oG.addView(c2270508oG.a);
                        ApertureView apertureView = c2270508oG.b;
                        int i3 = C2270508oG.f;
                        int i4 = i3 * 2;
                        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(iLIZ + i4, i4 + iLIZ2);
                        layoutParams.topMargin = iLIZ4;
                        layoutParams.leftMargin = iLIZ3;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(apertureView, layoutParams);
                        c2270508oG.addView(c2270508oG.b);
                        C2270208oD c2270208oD = c2270508oG.c;
                        int i5 = C2270508oG.g;
                        int i6 = i5 * 2;
                        int i7 = i6 + iLIZ;
                        if (iDoubleValue5 == 1) {
                            int i8 = C2270508oG.e;
                            c2270508oG.d = i8;
                            if (i8 > iLIZ3) {
                                c2270508oG.d = iLIZ3;
                            }
                            i7 = iLIZ + i5 + c2270508oG.d;
                            i2 = iLIZ3;
                        } else {
                            i2 = i5;
                        }
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c2270208oD, new FrameLayout.LayoutParams(i7, i6 + iLIZ2));
                        float f = i5;
                        c2270508oG.c.a.set(i2, f, f, f);
                        c2270508oG.addView(c2270508oG.c);
                        c2270508oG.a.LIZ(iLIZ3, iLIZ4 + 2, iLIZ, iLIZ2);
                        i = 2;
                        UIToolsKt.LIZJ(c2270508oG.b, iLIZ3 - i3, (iLIZ4 - i3) + 2);
                        int i9 = iLIZ3 - i5;
                        if (iDoubleValue5 == 1) {
                            i9 = iLIZ3 - c2270508oG.d;
                        }
                        UIToolsKt.LIZJ(c2270508oG.c, i9, (iLIZ4 - i5) + 2);
                        TimonTransmit.android_view_View_postDelayed(c2270508oG, new Runnable() { // from class: X.08oI
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                C2270508oG c2270508oG2 = c2270508oG;
                                c2270508oG2.LIZ(c780102uS.LJ, c2270508oG2.a);
                                C2270508oG c2270508oG3 = c2270508oG;
                                c2270508oG3.LIZ(c780102uS.LJ, c2270508oG3.b);
                                C2270508oG c2270508oG4 = c2270508oG;
                                c2270508oG4.LIZ(c780102uS.LJ, c2270508oG4.c);
                            }
                        }, jDoubleValue2);
                    } else {
                        i = 2;
                    }
                } else {
                    i = 2;
                }
                if (callback != null) {
                    Object[] objArr = new Object[i];
                    objArr[0] = 0;
                    objArr[1] = AFLambdaS300S0000000_4.get$arr$(6);
                    callback.invoke(objArr);
                    return;
                }
                return;
            }
            javaOnlyMap.putString("message:", "跑马灯组件传入的参数不合法");
            if (callback != null) {
                callback.invoke(4, javaOnlyMap);
            }
        }
    }
}
