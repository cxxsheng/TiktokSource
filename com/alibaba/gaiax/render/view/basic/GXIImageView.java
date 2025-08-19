package com.alibaba.gaiax.render.view.basic;

import com.alibaba.gaiax.context.GXTemplateContext;
import com.alibaba.gaiax.render.view.GXIRoundCorner;
import com.alibaba.gaiax.render.view.GXIViewBindData;
import com.alibaba.gaiax.template.GXCss;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes46.dex */
public interface GXIImageView extends GXIViewBindData, GXIRoundCorner {

    public static final class DefaultImpls {
        public static void setImageStyle(GXIImageView gXIImageView, GXTemplateContext gxTemplateContext, GXCss gxCss) {
            Intrinsics.checkNotNullParameter(gxTemplateContext, "gxTemplateContext");
            Intrinsics.checkNotNullParameter(gxCss, "gxCss");
        }

        public static void setRoundCornerBorder(GXIImageView gXIImageView, int i, float f, float[] radius) {
            Intrinsics.checkNotNullParameter(radius, "radius");
        }

        public static void setRoundCornerRadius(GXIImageView gXIImageView, float[] radius) {
            Intrinsics.checkNotNullParameter(radius, "radius");
        }
    }

    @Override // com.alibaba.gaiax.render.view.GXIViewBindData
    void onBindData(JSONObject jSONObject);

    void setImageStyle(GXTemplateContext gXTemplateContext, GXCss gXCss);

    @Override // com.alibaba.gaiax.render.view.GXIRoundCorner
    void setRoundCornerBorder(int i, float f, float[] fArr);

    @Override // com.alibaba.gaiax.render.view.GXIRoundCorner
    void setRoundCornerRadius(float[] fArr);
}
