package com.alibaba.gaiax.render.view.container.slider;

import X.C2296541Eo5;
import android.view.View;
import android.view.ViewGroup;
import androidx.viewpager.widget.PagerAdapter;
import com.alibaba.gaiax.GXTemplateEngine;
import com.alibaba.gaiax.api.GXIDataListener;
import com.alibaba.gaiax.api.GXIEventListener;
import com.alibaba.gaiax.api.GXITrackListener;
import com.alibaba.gaiax.api.IGXTemplateEngine;
import com.alibaba.gaiax.context.GXTemplateContext;
import com.alibaba.gaiax.model.GXAnimation;
import com.alibaba.gaiax.model.GXGesture;
import com.alibaba.gaiax.model.GXScroll;
import com.alibaba.gaiax.model.GXTemplateData;
import com.alibaba.gaiax.model.GXTextData;
import com.alibaba.gaiax.model.GXTrack;
import com.alibaba.gaiax.render.node.GXNode;
import com.alibaba.gaiax.render.node.GXTemplateNode;
import com.alibaba.gaiax.template.GXMeasureSize;
import com.alibaba.gaiax.template.GXSliderConfig;
import com.alibaba.gaiax.template.GXTemplateItem;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes46.dex */
public final class GXSliderViewAdapter extends PagerAdapter {
    public GXSliderConfig config;
    public JSONArray data;
    public final GXNode gxNode;
    public final GXTemplateContext gxTemplateContext;

    @Override // androidx.viewpager.widget.PagerAdapter
    public void destroyItem(ViewGroup container, int i, Object obj) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(obj, "obj");
    }

    public final GXNode getGxNode() {
        return this.gxNode;
    }

    public final GXTemplateContext getGxTemplateContext() {
        return this.gxTemplateContext;
    }

    private final GXTemplateItem getTemplateItem() {
        Pair pair;
        List<Pair<GXTemplateItem, GXTemplateNode>> childTemplateItems = this.gxNode.getChildTemplateItems();
        if (childTemplateItems != null && (pair = (Pair) CollectionsKt___CollectionsKt.firstOrNull((List) childTemplateItems)) != null) {
            return (GXTemplateItem) pair.getFirst();
        }
        return null;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public int getCount() {
        GXSliderConfig gXSliderConfig = this.config;
        if (gXSliderConfig != null && !gXSliderConfig.getInfinityScroll()) {
            return this.data.length();
        }
        return UserPublishActiveness.INVALID_VALUE;
    }

    public final void setConfig(GXSliderConfig gXSliderConfig) {
        this.config = gXSliderConfig;
    }

    public final void setData(JSONArray data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.data = data;
        notifyDataSetChanged();
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public boolean isViewFromObject(View view, Object obj) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(obj, "obj");
        return Intrinsics.areEqual(view, obj);
    }

    public GXSliderViewAdapter(GXTemplateContext gxTemplateContext, GXNode gxNode) {
        Intrinsics.checkNotNullParameter(gxTemplateContext, "gxTemplateContext");
        Intrinsics.checkNotNullParameter(gxNode, "gxNode");
        this.gxTemplateContext = gxTemplateContext;
        this.gxNode = gxNode;
        this.data = new JSONArray();
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public Object instantiateItem(ViewGroup container, final int i) {
        Float fValueOf;
        Intrinsics.checkNotNullParameter(container, "container");
        if (this.data.length() > 0) {
            i %= this.data.length();
        }
        GXTemplateItem templateItem = getTemplateItem();
        if (templateItem != null) {
            JSONObject jSONObjectOptJSONObject = this.data.optJSONObject(i);
            if (jSONObjectOptJSONObject == null) {
                jSONObjectOptJSONObject = new JSONObject();
            }
            C2296541Eo5 layoutByBind = this.gxNode.getStretchNode().getLayoutByBind();
            if (layoutByBind == null) {
                layoutByBind = this.gxNode.getStretchNode().getLayoutByCreate();
            }
            GXTemplateEngine.Companion companion = GXTemplateEngine.Companion;
            GXTemplateEngine companion2 = companion.getInstance();
            Float fValueOf2 = null;
            if (layoutByBind != null) {
                fValueOf = Float.valueOf(layoutByBind.LIZJ);
                fValueOf2 = Float.valueOf(layoutByBind.LIZLLL);
            } else {
                fValueOf = null;
            }
            View viewCreateView = companion2.createView(templateItem, new GXMeasureSize(fValueOf, fValueOf2));
            if (viewCreateView != null) {
                GXTemplateEngine companion3 = companion.getInstance();
                GXTemplateData gXTemplateData = new GXTemplateData(jSONObjectOptJSONObject);
                gXTemplateData.setEventListener(new GXIEventListener() { // from class: com.alibaba.gaiax.render.view.container.slider.GXSliderViewAdapter$instantiateItem$$inlined$apply$lambda$1
                    @Override // com.alibaba.gaiax.api.GXIEventListener
                    public void onAnimationEvent(GXAnimation gxAnimation) {
                        GXIEventListener eventListener;
                        Intrinsics.checkNotNullParameter(gxAnimation, "gxAnimation");
                        GXIEventListener.DefaultImpls.onAnimationEvent(this, gxAnimation);
                        GXTemplateData templateData = this.this$0.getGxTemplateContext().getTemplateData();
                        if (templateData != null && (eventListener = templateData.getEventListener()) != null) {
                            eventListener.onAnimationEvent(gxAnimation);
                        }
                    }

                    @Override // com.alibaba.gaiax.api.GXIEventListener
                    public void onScrollEvent(GXScroll gxScroll) {
                        GXIEventListener eventListener;
                        Intrinsics.checkNotNullParameter(gxScroll, "gxScroll");
                        GXIEventListener.DefaultImpls.onScrollEvent(this, gxScroll);
                        GXTemplateData templateData = this.this$0.getGxTemplateContext().getTemplateData();
                        if (templateData != null && (eventListener = templateData.getEventListener()) != null) {
                            eventListener.onScrollEvent(gxScroll);
                        }
                    }

                    @Override // com.alibaba.gaiax.api.GXIEventListener
                    public void onGestureEvent(GXGesture gxGesture) {
                        GXIEventListener eventListener;
                        Intrinsics.checkNotNullParameter(gxGesture, "gxGesture");
                        GXIEventListener.DefaultImpls.onGestureEvent(this, gxGesture);
                        gxGesture.setIndex(Integer.valueOf(i));
                        GXTemplateData templateData = this.this$0.getGxTemplateContext().getTemplateData();
                        if (templateData != null && (eventListener = templateData.getEventListener()) != null) {
                            eventListener.onGestureEvent(gxGesture);
                        }
                    }
                });
                gXTemplateData.setTrackListener(new GXITrackListener() { // from class: com.alibaba.gaiax.render.view.container.slider.GXSliderViewAdapter$instantiateItem$$inlined$apply$lambda$2
                    @Override // com.alibaba.gaiax.api.GXITrackListener
                    public void onManualClickTrackEvent(GXTrack gxTrack) {
                        GXITrackListener trackListener;
                        Intrinsics.checkNotNullParameter(gxTrack, "gxTrack");
                        gxTrack.setIndex(Integer.valueOf(i));
                        GXTemplateData templateData = this.this$0.getGxTemplateContext().getTemplateData();
                        if (templateData != null && (trackListener = templateData.getTrackListener()) != null) {
                            trackListener.onManualClickTrackEvent(gxTrack);
                        }
                    }

                    @Override // com.alibaba.gaiax.api.GXITrackListener
                    public void onManualExposureTrackEvent(GXTrack gxTrack) {
                        GXITrackListener trackListener;
                        Intrinsics.checkNotNullParameter(gxTrack, "gxTrack");
                        gxTrack.setIndex(Integer.valueOf(i));
                        GXTemplateData templateData = this.this$0.getGxTemplateContext().getTemplateData();
                        if (templateData != null && (trackListener = templateData.getTrackListener()) != null) {
                            trackListener.onManualExposureTrackEvent(gxTrack);
                        }
                    }

                    @Override // com.alibaba.gaiax.api.GXITrackListener
                    public void onTrackEvent(GXTrack gxTrack) {
                        GXITrackListener trackListener;
                        Intrinsics.checkNotNullParameter(gxTrack, "gxTrack");
                        gxTrack.setIndex(Integer.valueOf(i));
                        GXTemplateData templateData = this.this$0.getGxTemplateContext().getTemplateData();
                        if (templateData != null && (trackListener = templateData.getTrackListener()) != null) {
                            trackListener.onTrackEvent(gxTrack);
                        }
                    }
                });
                gXTemplateData.setDataListener(new GXIDataListener() { // from class: com.alibaba.gaiax.render.view.container.slider.GXSliderViewAdapter$instantiateItem$$inlined$apply$lambda$3
                    @Override // com.alibaba.gaiax.api.GXIDataListener
                    public CharSequence onTextProcess(GXTextData gxTextData) {
                        GXIDataListener dataListener;
                        Intrinsics.checkNotNullParameter(gxTextData, "gxTextData");
                        GXTemplateData templateData = this.this$0.getGxTemplateContext().getTemplateData();
                        if (templateData != null && (dataListener = templateData.getDataListener()) != null) {
                            return dataListener.onTextProcess(gxTextData);
                        }
                        return null;
                    }
                });
                IGXTemplateEngine.DefaultImpls.bindData$default(companion3, viewCreateView, gXTemplateData, null, false, null, 28, null);
                container.addView(viewCreateView);
                return viewCreateView;
            }
            throw new IllegalArgumentException("Create Item View error");
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GXTemplateItem not exist, gxNode = ");
        sb.append(this.gxNode);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }
}
