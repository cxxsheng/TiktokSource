package com.alibaba.gaiax.context;

import android.content.Context;
import android.view.View;
import com.alibaba.gaiax.api.GXITrackListener;
import com.alibaba.gaiax.model.GXTemplateData;
import com.alibaba.gaiax.model.GXTrack;
import com.alibaba.gaiax.render.node.GXNode;
import com.alibaba.gaiax.render.node.GXTemplateNode;
import com.alibaba.gaiax.render.node.text.GXDirtyText;
import com.alibaba.gaiax.render.view.GXIRootView;
import com.alibaba.gaiax.render.view.basic.GXImageView;
import com.alibaba.gaiax.render.view.basic.GXView;
import com.alibaba.gaiax.render.view.container.GXContainer;
import com.alibaba.gaiax.template.GXMeasureSize;
import com.alibaba.gaiax.template.GXTemplateInfo;
import com.alibaba.gaiax.template.GXTemplateItem;
import com.alibaba.gaiax.utils.ThreadPoolUtils;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.ThreadPoolExecutor;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class GXTemplateContext {
    public static final Companion Companion = new Companion();
    public Set<GXView> blurViews;
    public CopyOnWriteArraySet<GXContainer> containers;
    public final Context context;
    public Set<GXDirtyText> dirtyTexts;
    public boolean isAppear;
    public boolean isDirty;
    public boolean isFlexGrowLayout;
    public Map<String, GXTrack> manualTrackMap;
    public GXImageView.GXImageViewListener onImageDrawableListener;
    public GXNode rootNode;
    public View rootView;
    public GXMeasureSize size;
    public GXTemplateData templateData;
    public final GXTemplateInfo templateInfo;
    public final GXTemplateItem templateItem;
    public GXTemplateNode visualTemplateNode;
    public int indexPosition = -1;
    public final ThreadPoolExecutor threadPoolExecutor = ThreadPoolUtils.INSTANCE.newSingleThreadPool();

    public final Set<GXView> getBlurViews() {
        return this.blurViews;
    }

    public final CopyOnWriteArraySet<GXContainer> getContainers() {
        return this.containers;
    }

    public final Context getContext() {
        return this.context;
    }

    public final Set<GXDirtyText> getDirtyTexts() {
        return this.dirtyTexts;
    }

    public final int getIndexPosition() {
        return this.indexPosition;
    }

    public final Map<String, GXTrack> getManualTrackMap() {
        return this.manualTrackMap;
    }

    public final GXImageView.GXImageViewListener getOnImageDrawableListener() {
        return this.onImageDrawableListener;
    }

    public final GXNode getRootNode() {
        return this.rootNode;
    }

    public final View getRootView() {
        return this.rootView;
    }

    public final GXMeasureSize getSize() {
        return this.size;
    }

    public final GXTemplateData getTemplateData() {
        return this.templateData;
    }

    public final GXTemplateInfo getTemplateInfo() {
        return this.templateInfo;
    }

    public final GXTemplateItem getTemplateItem() {
        return this.templateItem;
    }

    public final ThreadPoolExecutor getThreadPoolExecutor() {
        return this.threadPoolExecutor;
    }

    public final GXTemplateNode getVisualTemplateNode() {
        return this.visualTemplateNode;
    }

    public final boolean isAppear() {
        return this.isAppear;
    }

    public final boolean isDirty() {
        return this.isDirty;
    }

    public final boolean isFlexGrowLayout() {
        return this.isFlexGrowLayout;
    }

    public final void initBlurViews() {
        if (this.blurViews == null) {
            this.blurViews = new LinkedHashSet();
        }
    }

    public final void initContainers() {
        if (this.containers == null) {
            this.containers = new CopyOnWriteArraySet<>();
        }
    }

    public final void initImageDrawableListener() {
        if (this.onImageDrawableListener == null) {
            this.onImageDrawableListener = new GXImageView.GXImageViewListener() { // from class: com.alibaba.gaiax.context.GXTemplateContext.initImageDrawableListener.1
                @Override // com.alibaba.gaiax.render.view.basic.GXImageView.GXImageViewListener
                public void onDrawableChanged(GXImageView gxImageView) {
                    Intrinsics.checkNotNullParameter(gxImageView, "gxImageView");
                    Set<GXView> blurViews = GXTemplateContext.this.getBlurViews();
                    if (blurViews != null) {
                        Iterator<T> it = blurViews.iterator();
                        while (it.hasNext()) {
                            ((GXView) it.next()).onBlurChanged(GXTemplateContext.this, gxImageView);
                        }
                    }
                }
            };
        }
    }

    public final void manualExposure() {
        GXITrackListener trackListener;
        Map<String, GXTrack> map = this.manualTrackMap;
        if (map != null) {
            for (Map.Entry<String, GXTrack> entry : map.entrySet()) {
                GXTemplateData gXTemplateData = this.templateData;
                if (gXTemplateData != null && (trackListener = gXTemplateData.getTrackListener()) != null) {
                    trackListener.onManualExposureTrackEvent(entry.getValue());
                }
            }
        }
    }

    public final void release() {
        Set<GXView> set = this.blurViews;
        if (set != null) {
            set.clear();
        }
        CopyOnWriteArraySet<GXContainer> copyOnWriteArraySet = this.containers;
        if (copyOnWriteArraySet != null) {
            copyOnWriteArraySet.clear();
        }
        this.isDirty = false;
        Set<GXDirtyText> set2 = this.dirtyTexts;
        if (set2 != null) {
            set2.clear();
        }
        this.dirtyTexts = null;
        this.templateData = null;
        this.rootView = null;
        this.visualTemplateNode = null;
        GXNode gXNode = this.rootNode;
        if (gXNode != null) {
            gXNode.release();
        }
        this.rootNode = null;
        this.threadPoolExecutor.shutdownNow();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GXTemplateContext(context=");
        sb.append(this.context);
        sb.append(", isDirty=");
        sb.append(this.isDirty);
        sb.append(", size=");
        sb.append(this.size);
        sb.append(", templateItem='");
        sb.append(this.templateItem);
        sb.append("' rootView=");
        sb.append(this.rootView);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final void setAppear(boolean z) {
        this.isAppear = z;
    }

    public final void setBlurViews(Set<GXView> set) {
        this.blurViews = set;
    }

    public final void setContainers(CopyOnWriteArraySet<GXContainer> copyOnWriteArraySet) {
        this.containers = copyOnWriteArraySet;
    }

    public final void setDirty(boolean z) {
        this.isDirty = z;
    }

    public final void setDirtyTexts(Set<GXDirtyText> set) {
        this.dirtyTexts = set;
    }

    public final void setFlexGrowLayout(boolean z) {
        this.isFlexGrowLayout = z;
    }

    public final void setIndexPosition(int i) {
        this.indexPosition = i;
    }

    public final void setManualTrackMap(Map<String, GXTrack> map) {
        this.manualTrackMap = map;
    }

    public final void setOnImageDrawableListener(GXImageView.GXImageViewListener gXImageViewListener) {
        this.onImageDrawableListener = gXImageViewListener;
    }

    public final void setRootNode(GXNode gXNode) {
        this.rootNode = gXNode;
    }

    public final void setRootView(View view) {
        this.rootView = view;
    }

    public final void setTemplateData(GXTemplateData gXTemplateData) {
        this.templateData = gXTemplateData;
    }

    public final void setVisualTemplateNode(GXTemplateNode gXTemplateNode) {
        this.visualTemplateNode = gXTemplateNode;
    }

    public final void setSize(GXMeasureSize gXMeasureSize) {
        Intrinsics.checkNotNullParameter(gXMeasureSize, "<set-?>");
        this.size = gXMeasureSize;
    }

    public static final class Companion {
        /* JADX WARN: Multi-variable type inference failed */
        public final void clearContext(View view) {
            if (view instanceof GXIRootView) {
                ((GXIRootView) view).setTemplateContext(null);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final GXTemplateContext getContext(View view) {
            if (view instanceof GXIRootView) {
                return ((GXIRootView) view).getTemplateContext();
            }
            return null;
        }

        public final GXTemplateContext createContext(GXTemplateItem gxTemplateItem, GXMeasureSize gxMeasureSize, GXTemplateInfo gxTemplateInfo, GXTemplateNode gXTemplateNode) {
            Intrinsics.checkNotNullParameter(gxTemplateItem, "gxTemplateItem");
            Intrinsics.checkNotNullParameter(gxMeasureSize, "gxMeasureSize");
            Intrinsics.checkNotNullParameter(gxTemplateInfo, "gxTemplateInfo");
            return new GXTemplateContext(gxTemplateItem.getContext(), gxMeasureSize, gxTemplateItem, gxTemplateInfo, gXTemplateNode);
        }
    }

    public GXTemplateContext(Context context, GXMeasureSize gXMeasureSize, GXTemplateItem gXTemplateItem, GXTemplateInfo gXTemplateInfo, GXTemplateNode gXTemplateNode) {
        this.context = context;
        this.size = gXMeasureSize;
        this.templateItem = gXTemplateItem;
        this.templateInfo = gXTemplateInfo;
        this.visualTemplateNode = gXTemplateNode;
    }
}
