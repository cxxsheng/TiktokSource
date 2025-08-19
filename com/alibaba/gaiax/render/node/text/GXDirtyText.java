package com.alibaba.gaiax.render.node.text;

import com.alibaba.gaiax.context.GXTemplateContext;
import com.alibaba.gaiax.render.node.GXNode;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes46.dex */
public final class GXDirtyText {
    public final GXNode gxNode;
    public final GXTemplateContext gxTemplateContext;
    public final JSONObject templateData;

    private Object[] getObjects() {
        return new Object[]{this.gxTemplateContext, this.gxNode, this.templateData};
    }

    public final GXDirtyText copy(GXTemplateContext gxTemplateContext, GXNode gxNode, JSONObject templateData) {
        Intrinsics.checkNotNullParameter(gxTemplateContext, "gxTemplateContext");
        Intrinsics.checkNotNullParameter(gxNode, "gxNode");
        Intrinsics.checkNotNullParameter(templateData, "templateData");
        return new GXDirtyText(gxTemplateContext, gxNode, templateData);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof GXDirtyText) {
            return CheckNpe.checkEqual(((GXDirtyText) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("GXDirtyText:%s,%s,%s", getObjects());
    }

    public final GXNode getGxNode() {
        return this.gxNode;
    }

    public final GXTemplateContext getGxTemplateContext() {
        return this.gxTemplateContext;
    }

    public final JSONObject getTemplateData() {
        return this.templateData;
    }

    public GXDirtyText(GXTemplateContext gxTemplateContext, GXNode gxNode, JSONObject templateData) {
        Intrinsics.checkNotNullParameter(gxTemplateContext, "gxTemplateContext");
        Intrinsics.checkNotNullParameter(gxNode, "gxNode");
        Intrinsics.checkNotNullParameter(templateData, "templateData");
        this.gxTemplateContext = gxTemplateContext;
        this.gxNode = gxNode;
        this.templateData = templateData;
    }
}
