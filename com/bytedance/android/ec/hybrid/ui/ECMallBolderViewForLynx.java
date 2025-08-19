package com.bytedance.android.ec.hybrid.ui;

import X.C0X48;
import X.C0X49;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.android.anniex.utils.UnitExtKt;
import com.bytedance.android.ec.hybrid.list.util.ECDensityUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.react.bridge.Dynamic;
import com.lynx.react.bridge.ReadableArray;
import com.lynx.react.bridge.ReadableType;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.LynxProp;
import com.lynx.tasm.behavior.ui.view.UISimpleView;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class ECMallBolderViewForLynx extends UISimpleView<ECMallBolderView> {
    public static final C0X49 Companion = new Object() { // from class: X.0X49
    };
    public ECMallBolderView bolderView;
    public String borderColor;
    public int borderWidth;
    public Integer fadeInDuration;
    public float[] radiusFromLynx;

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void onPropsUpdated() {
        ECMallBolderView eCMallBolderView;
        long jIntValue;
        Object objCreateFailure;
        super.onPropsUpdated();
        ECMallBolderView eCMallBolderView2 = this.bolderView;
        if (eCMallBolderView2 != null) {
            int i = this.borderWidth;
            String str = this.borderColor;
            float[] fArr = this.radiusFromLynx;
            Integer num = this.fadeInDuration;
            if (num != null) {
                jIntValue = num.intValue();
            } else {
                jIntValue = 0;
            }
            C0X48 c0x48 = new C0X48(jIntValue, str, fArr, i);
            float fLIZIZ = UnitExtKt.LIZIZ(i);
            eCMallBolderView2.k = fLIZIZ;
            eCMallBolderView2.a.setStrokeWidth(fLIZIZ);
            if (str != null) {
                try {
                    eCMallBolderView2.h = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str));
                    objCreateFailure = Unit.INSTANCE;
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.e.hy.ui.ECMallBolderView", "initByConfig", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                Result.m1865boximpl(objCreateFailure);
            }
            long j = c0x48.LIZLLL;
            if (j > 0) {
                eCMallBolderView2.l = j;
            } else {
                eCMallBolderView2.f = 1.0f;
            }
            float[] fArr2 = c0x48.LIZJ;
            if (fArr2 == null) {
                fArr2 = new float[0];
            }
            int length = fArr2.length;
            if (length != 1) {
                if (length != 2) {
                    if (length != 4) {
                        float fLIZIZ2 = UnitExtKt.LIZIZ(12);
                        float fLIZIZ3 = UnitExtKt.LIZIZ(8);
                        eCMallBolderView2.i = new float[]{fLIZIZ2, fLIZIZ2, fLIZIZ2, fLIZIZ2, fLIZIZ3, fLIZIZ3, fLIZIZ3, fLIZIZ3};
                    } else {
                        ECDensityUtil eCDensityUtil = ECDensityUtil.INSTANCE;
                        Float fValueOf = Float.valueOf(fArr2[0]);
                        Context context = eCMallBolderView2.getContext();
                        eCDensityUtil.getClass();
                        eCMallBolderView2.i = new float[]{ECDensityUtil.LIZJ(fValueOf, context, true), ECDensityUtil.LIZJ(Float.valueOf(fArr2[0]), eCMallBolderView2.getContext(), true), ECDensityUtil.LIZJ(Float.valueOf(fArr2[1]), eCMallBolderView2.getContext(), true), ECDensityUtil.LIZJ(Float.valueOf(fArr2[1]), eCMallBolderView2.getContext(), true), ECDensityUtil.LIZJ(Float.valueOf(fArr2[2]), eCMallBolderView2.getContext(), true), ECDensityUtil.LIZJ(Float.valueOf(fArr2[2]), eCMallBolderView2.getContext(), true), ECDensityUtil.LIZJ(Float.valueOf(fArr2[3]), eCMallBolderView2.getContext(), true), ECDensityUtil.LIZJ(Float.valueOf(fArr2[3]), eCMallBolderView2.getContext(), true)};
                    }
                } else {
                    ECDensityUtil eCDensityUtil2 = ECDensityUtil.INSTANCE;
                    Float fValueOf2 = Float.valueOf(fArr2[0]);
                    Context context2 = eCMallBolderView2.getContext();
                    eCDensityUtil2.getClass();
                    float fLIZJ = ECDensityUtil.LIZJ(fValueOf2, context2, true);
                    float fLIZJ2 = ECDensityUtil.LIZJ(Float.valueOf(fArr2[1]), eCMallBolderView2.getContext(), true);
                    float[] fArr3 = eCMallBolderView2.i;
                    fArr3[0] = fLIZJ;
                    fArr3[1] = fLIZJ;
                    fArr3[2] = fLIZJ;
                    fArr3[3] = fLIZJ;
                    fArr3[4] = fLIZJ2;
                    fArr3[5] = fLIZJ2;
                    fArr3[6] = fLIZJ2;
                    fArr3[7] = fLIZJ2;
                }
            } else {
                ECDensityUtil eCDensityUtil3 = ECDensityUtil.INSTANCE;
                Float fValueOf3 = Float.valueOf(fArr2[0]);
                Context context3 = eCMallBolderView2.getContext();
                eCDensityUtil3.getClass();
                ArraysKt___ArraysJvmKt.fill$default(eCMallBolderView2.i, ECDensityUtil.LIZJ(fValueOf3, context3, true), 0, 0, 6, (Object) null);
            }
            int length2 = eCMallBolderView2.i.length;
            for (int i2 = 0; i2 < length2; i2++) {
                float[] fArr4 = eCMallBolderView2.i;
                float f = fArr4[i2] - eCMallBolderView2.k;
                fArr4[i2] = f;
                if (f < 0.0f) {
                    fArr4[i2] = 0.0f;
                }
            }
        }
        Integer num2 = this.fadeInDuration;
        if (num2 != null && num2.intValue() > 0 && (eCMallBolderView = this.bolderView) != null) {
            eCMallBolderView.LIZIZ();
        }
    }

    @LynxProp(name = "border_color")
    public final void updateBorderColor(String str) {
        this.borderColor = str;
    }

    @LynxProp(name = "animation_duration")
    public final void fadeInDuration(Integer num) {
        if (num != null) {
            num.intValue();
            this.fadeInDuration = num;
        }
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI
    public ECMallBolderView createView(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        ECMallBolderView eCMallBolderView = new ECMallBolderView(context);
        this.bolderView = eCMallBolderView;
        return eCMallBolderView;
    }

    @LynxProp(name = "border_width")
    public final void updateBorderWidth(Integer num) {
        if (num != null) {
            this.borderWidth = num.intValue();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECMallBolderViewForLynx(LynxContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.borderWidth = 2;
        this.fadeInDuration = 267;
    }

    @LynxProp(name = "border_radius")
    public final void updateBorderRadius(Dynamic dynamic) {
        ReadableType type;
        ReadableArray readableArrayAsArray;
        ArrayList<Object> arrayListAsArrayList;
        float[] fArr;
        if (dynamic != null) {
            type = dynamic.getType();
        } else {
            type = null;
        }
        if (type == ReadableType.Array && (readableArrayAsArray = dynamic.asArray()) != null && (arrayListAsArrayList = readableArrayAsArray.asArrayList()) != null) {
            this.radiusFromLynx = new float[arrayListAsArrayList.size()];
            Iterator<Object> it = arrayListAsArrayList.iterator();
            int i = 0;
            while (it.hasNext()) {
                Object next = it.next();
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                if ((next instanceof Long) && (fArr = this.radiusFromLynx) != null) {
                    fArr[i] = ((Number) next).longValue();
                }
                i = i2;
            }
        }
    }
}
