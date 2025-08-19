package com.alibaba.gaiax.api;

import android.content.Context;
import android.view.View;
import com.alibaba.gaiax.model.GXTemplateData;
import com.alibaba.gaiax.template.GXMeasureSize;
import com.alibaba.gaiax.template.GXTemplateItem;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes46.dex */
public interface IGXTemplateEngine {
    void bindData(View view, GXTemplateData gXTemplateData, GXMeasureSize gXMeasureSize, boolean z, Function0<Unit> function0);

    View createView(GXTemplateItem gXTemplateItem, GXMeasureSize gXMeasureSize);

    void destroyView(View view);

    View getGXViewById(View view, String str);

    IGXTemplateEngine init(Context context);

    void onAppear(View view);

    void onDisappear(View view);

    public static final class DefaultImpls {
        public static /* synthetic */ void bindData$default(IGXTemplateEngine iGXTemplateEngine, View view, GXTemplateData gXTemplateData, GXMeasureSize gXMeasureSize, boolean z, Function0 function0, int i, Object obj) {
            boolean z2 = z;
            GXMeasureSize gXMeasureSize2 = gXMeasureSize;
            if (obj == null) {
                Function0 function02 = null;
                if ((i & 4) != 0) {
                    gXMeasureSize2 = null;
                }
                if ((i & 8) != 0) {
                    z2 = false;
                }
                if ((i & 16) == 0) {
                    function02 = function0;
                }
                iGXTemplateEngine.bindData(view, gXTemplateData, gXMeasureSize2, z2, function02);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: bindData");
        }
    }
}
