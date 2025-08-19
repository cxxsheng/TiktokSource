package com.alibaba.gaiax.render.node;

import android.view.View;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class GXNodeExtKt {
    public static final GXNode getGXNodeById(GXNode getGXNodeById, String id) {
        Intrinsics.checkNotNullParameter(getGXNodeById, "$this$getGXNodeById");
        Intrinsics.checkNotNullParameter(id, "id");
        return findNodeById(getGXNodeById, getGXNodeById, id);
    }

    public static final View getGXViewById(GXNode getGXViewById, String id) {
        Intrinsics.checkNotNullParameter(getGXViewById, "$this$getGXViewById");
        Intrinsics.checkNotNullParameter(id, "id");
        return findViewById(getGXViewById, getGXViewById, id);
    }

    public static final GXNode findNodeById(GXNode gXNode, GXNode gXNode2, String str) {
        if (Intrinsics.areEqual(gXNode2.getTemplateNode().getLayer().getId(), str)) {
            return gXNode2;
        }
        List<GXNode> children = gXNode2.getChildren();
        if (children != null) {
            Iterator<T> it = children.iterator();
            while (it.hasNext()) {
                GXNode gXNodeFindNodeById = findNodeById(gXNode, (GXNode) it.next(), str);
                if (gXNodeFindNodeById != null) {
                    return gXNodeFindNodeById;
                }
            }
            return null;
        }
        return null;
    }

    public static final View findViewById(GXNode gXNode, GXNode gXNode2, String str) {
        if (Intrinsics.areEqual(gXNode2.getTemplateNode().getLayer().getId(), str)) {
            return gXNode2.getView();
        }
        List<GXNode> children = gXNode2.getChildren();
        if (children != null) {
            Iterator<T> it = children.iterator();
            while (it.hasNext()) {
                View viewFindViewById = findViewById(gXNode, (GXNode) it.next(), str);
                if (viewFindViewById != null) {
                    return viewFindViewById;
                }
            }
            return null;
        }
        return null;
    }
}
