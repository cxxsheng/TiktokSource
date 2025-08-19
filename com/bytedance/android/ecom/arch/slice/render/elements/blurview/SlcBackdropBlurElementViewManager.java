package com.bytedance.android.ecom.arch.slice.render.elements.blurview;

import X.C0DZ4;
import X.C283300Awn;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.android.ecom.arch.slice.debug.SlcDebug;
import com.bytedance.android.ecom.arch.slice.render.context.SlcTemplateContext;
import com.bytedance.android.ecom.arch.slice.render.elements.flexbox.SlcFlexElementViewManager;
import java.util.Map;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class SlcBackdropBlurElementViewManager extends SlcFlexElementViewManager {
    public Object M4;
    public Object N4;
    public Object O4;

    public SlcBackdropBlurElementViewManager(SlcTemplateContext slcTemplateContext) {
        super(slcTemplateContext);
    }

    @Override // com.bytedance.android.ecom.arch.slice.render.elements.flexbox.SlcFlexElementViewManager, com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager
    public final View onCreateView(Context context) {
        return new SlcBackdropBlurElementView(context);
    }

    @Override // com.bytedance.android.ecom.arch.slice.render.elements.flexbox.SlcFlexElementViewManager, com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager
    public final C283300Awn onCreateView(Context context) {
        return new SlcBackdropBlurElementView(context);
    }

    @Override // com.bytedance.android.ecom.arch.slice.render.elements.flexbox.SlcFlexElementViewManager, com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager
    public final void onUpdateProp(Map<String, ? extends Object> map) {
        super.onUpdateStyle(map);
        ViewGroup viewGroupOnGetRealContainer = onGetRealContainer();
        if (viewGroupOnGetRealContainer instanceof SlcBackdropBlurElementView) {
            for (Map.Entry<String, ? extends Object> entry : map.entrySet()) {
                String key = entry.getKey();
                Object value = entry.getValue();
                int iHashCode = key.hashCode();
                float f = 0.0f;
                if (iHashCode != -579185473) {
                    if (iHashCode != 1925084521) {
                        if (iHashCode == 2106804074 && key.equals("blur_radius") && (!Intrinsics.areEqual(this.M4, value))) {
                            this.M4 = value;
                            float fLIZJ = C0DZ4.LIZJ(0.0f, value);
                            if (fLIZJ >= 0.0f) {
                                f = fLIZJ;
                            }
                            ((SlcBackdropBlurElementView) viewGroupOnGetRealContainer).setBlurRadius(f);
                        }
                    } else if (key.equals("in_scroll_container") && (!Intrinsics.areEqual(this.O4, value))) {
                        this.O4 = value;
                        ((SlcBackdropBlurElementView) viewGroupOnGetRealContainer).setInScrollContainer(C0DZ4.LIZ(value));
                    }
                } else if (key.equals("blur_sampling") && (!Intrinsics.areEqual(this.N4, value))) {
                    this.N4 = value;
                    int iLJFF = C0DZ4.LJFF(value, 0);
                    if (iLJFF <= 0.0f) {
                        iLJFF = 6;
                    }
                    ((SlcBackdropBlurElementView) viewGroupOnGetRealContainer).setBlurSampling(iLJFF);
                }
            }
            return;
        }
        SlcDebug.assertNotPossible(null, AFLambdaS303S0000000_7.get$arr$(236));
    }
}
