package com.alibaba.gaiax.render;

import android.view.View;
import com.alibaba.gaiax.context.GXTemplateContext;
import com.alibaba.gaiax.render.node.GXNode;
import com.alibaba.gaiax.render.node.GXNodeTreeCreator;
import com.alibaba.gaiax.render.node.GXNodeTreeUpdate;
import com.alibaba.gaiax.render.view.GXIRootView;
import com.alibaba.gaiax.render.view.GXViewTreeCreator;
import com.alibaba.gaiax.render.view.GXViewTreeUpdate;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class GXRenderImpl {
    public final GXNode createNode(GXTemplateContext gxTemplateContext) {
        Intrinsics.checkNotNullParameter(gxTemplateContext, "gxTemplateContext");
        GXNode gXNodeCreate = GXNodeTreeCreator.INSTANCE.create(gxTemplateContext);
        gxTemplateContext.setRootNode(gXNodeCreate);
        return gXNodeCreate;
    }

    public final GXNode createViewOnlyNodeTree(GXTemplateContext gxTemplateContext) {
        Intrinsics.checkNotNullParameter(gxTemplateContext, "gxTemplateContext");
        GXNode gXNodeCreate = GXNodeTreeCreator.INSTANCE.create(gxTemplateContext);
        gxTemplateContext.setRootNode(gXNodeCreate);
        return gXNodeCreate;
    }

    public final void bindNodeData(GXTemplateContext gxTemplateContext) {
        Intrinsics.checkNotNullParameter(gxTemplateContext, "gxTemplateContext");
        gxTemplateContext.setDirty(false);
        new GXNodeTreeUpdate(gxTemplateContext).buildLayoutAndStyle();
    }

    public final void bindViewDataOnlyNodeTree(GXTemplateContext gxTemplateContext) {
        Intrinsics.checkNotNullParameter(gxTemplateContext, "gxTemplateContext");
        gxTemplateContext.setDirty(false);
        new GXNodeTreeUpdate(gxTemplateContext).buildNodeLayout();
    }

    public final void bindViewDataOnlyViewTree(GXTemplateContext gxTemplateContext) {
        Intrinsics.checkNotNullParameter(gxTemplateContext, "gxTemplateContext");
        GXNode rootNode = gxTemplateContext.getRootNode();
        if (rootNode != null) {
            new GXViewTreeUpdate(gxTemplateContext, rootNode).build();
            new GXNodeTreeUpdate(gxTemplateContext).buildViewStyleAndData();
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("RootNode is null(bindViewDataOnlyViewTree) gxTemplateContext = ");
            sb.append(gxTemplateContext);
            throw new IllegalArgumentException(StringBuilderCache.release(sb));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final View createViewOnlyViewTree(GXTemplateContext gxTemplateContext) {
        Intrinsics.checkNotNullParameter(gxTemplateContext, "gxTemplateContext");
        GXNode rootNode = gxTemplateContext.getRootNode();
        if (rootNode != null) {
            View viewBuild = new GXViewTreeCreator(gxTemplateContext, rootNode).build();
            if (viewBuild != 0) {
                ((GXIRootView) viewBuild).setTemplateContext(gxTemplateContext);
                gxTemplateContext.setRootView(viewBuild);
                View rootView = gxTemplateContext.getRootView();
                if (rootView != null) {
                    return rootView;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Create template view exception, gxTemplateContext = ");
                sb.append(gxTemplateContext);
                throw new IllegalArgumentException(StringBuilderCache.release(sb));
            }
            throw new NullPointerException("null cannot be cast to non-null type com.alibaba.gaiax.render.view.GXIRootView");
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("Create template view exception, root node null, ");
        sb2.append(gxTemplateContext);
        throw new IllegalArgumentException(StringBuilderCache.release(sb2));
    }
}
