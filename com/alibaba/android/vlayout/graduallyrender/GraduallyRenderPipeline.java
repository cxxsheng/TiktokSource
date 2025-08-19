package com.alibaba.android.vlayout.graduallyrender;

import android.view.View;
import com.GlobalProxyLancet;
import com.alibaba.android.vlayout.VLayoutALogger;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Deque;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntProgression;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes46.dex */
public final class GraduallyRenderPipeline {
    public final List<GraduallyRenderComponent> components;
    public final LinearGraduallyRenderLayout container;
    public int layoutDirection;
    public int renderState;
    public final Deque<GraduallyRenderComponent> renderableComponentQueue;

    public final LinearGraduallyRenderLayout getContainer() {
        return this.container;
    }

    public final int getLayoutDirection() {
        return this.layoutDirection;
    }

    public final int getRenderState() {
        return this.renderState;
    }

    public final boolean isEmpty() {
        return this.renderableComponentQueue.isEmpty();
    }

    public final GraduallyRenderComponent peekNext() {
        GraduallyRenderComponent graduallyRenderComponentPeekLast;
        boolean z = true;
        if (this.layoutDirection != 1) {
            z = false;
        }
        Deque<GraduallyRenderComponent> deque = this.renderableComponentQueue;
        if (z) {
            graduallyRenderComponentPeekLast = deque.peekFirst();
        } else {
            graduallyRenderComponentPeekLast = deque.peekLast();
        }
        return graduallyRenderComponentPeekLast;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void restart() {
        this.renderableComponentQueue.clear();
        Iterator<T> it = this.components.iterator();
        while (it.hasNext()) {
            this.renderableComponentQueue.add(it.next());
        }
    }

    public final GraduallyRenderComponent pollNext() {
        GraduallyRenderComponent graduallyRenderComponentPollLast;
        View view = null;
        try {
            if (this.layoutDirection == 1) {
                graduallyRenderComponentPollLast = this.renderableComponentQueue.pollFirst();
            } else {
                graduallyRenderComponentPollLast = this.renderableComponentQueue.pollLast();
            }
            GraduallyRenderComponent graduallyRenderComponent = graduallyRenderComponentPollLast;
            if (isEmpty()) {
                this.renderState = 2;
            } else {
                this.renderState = 1;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.container);
            sb.append(" pollNext() view=");
            if (graduallyRenderComponent != null) {
                view = graduallyRenderComponent.getView();
            }
            sb.append(view);
            sb.append(" called renderState=");
            sb.append(this.renderState);
            VLayoutALogger.i("gradually_render_anr", StringBuilderCache.release(sb));
            return graduallyRenderComponent;
        } catch (Throwable th) {
            if (isEmpty()) {
                this.renderState = 2;
            } else {
                this.renderState = 1;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(this.container);
            sb2.append(" pollNext() view=");
            sb2.append((Object) null);
            sb2.append(" called renderState=");
            sb2.append(this.renderState);
            VLayoutALogger.i("gradually_render_anr", StringBuilderCache.release(sb2));
            throw th;
        }
    }

    public final void reset() {
        int i = this.renderState;
        if (i != -1) {
            if (i == -2) {
                Iterator<T> it = this.components.iterator();
                while (it.hasNext()) {
                    View viewTryGetView = ((GraduallyRenderComponent) it.next()).tryGetView();
                    if (viewTryGetView != null) {
                        this.container.removeDetachedView(viewTryGetView);
                    }
                }
            } else {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this.container);
            }
            if (!this.renderableComponentQueue.isEmpty()) {
                this.renderableComponentQueue.clear();
            }
            this.renderState = -1;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.container);
        sb.append(" reset() called renderState=");
        sb.append(this.renderState);
        VLayoutALogger.i("gradually_render_anr", StringBuilderCache.release(sb));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void tmpDetach() {
        this.renderState = -2;
        boolean z = true;
        if (this.layoutDirection != 1) {
            z = false;
        }
        ArrayList arrayList = new ArrayList();
        GraduallyRenderComponent graduallyRenderComponentPeekNext = peekNext();
        IntProgression indices = CollectionsKt__CollectionsKt.getIndices(this.components);
        if (!z) {
            indices = RangesKt___RangesKt.reversed(indices);
        }
        int first = indices.getFirst();
        int last = indices.getLast();
        int step = indices.getStep();
        if (step <= 0 ? !(step >= 0 || last > first) : first <= last) {
            while (true) {
                GraduallyRenderComponent graduallyRenderComponent = this.components.get(first);
                if (graduallyRenderComponentPeekNext != null && Intrinsics.areEqual(graduallyRenderComponentPeekNext, graduallyRenderComponent)) {
                    break;
                }
                View viewTryGetView = graduallyRenderComponent.tryGetView();
                if (viewTryGetView != null && GraduallyRenderComponentLayoutParams.Companion.getGraduallyRenderComponentLayoutParams(viewTryGetView).isTmpDetached()) {
                    arrayList.add(graduallyRenderComponent);
                }
                if (first == last) {
                    break;
                } else {
                    first += step;
                }
            }
        }
        int size = arrayList.size() - 1;
        if (size >= 0) {
            while (true) {
                int i = size - 1;
                if (z) {
                    this.renderableComponentQueue.addFirst(arrayList.get(size));
                } else {
                    this.renderableComponentQueue.addLast(arrayList.get(size));
                }
                if (i < 0) {
                    break;
                } else {
                    size = i;
                }
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.container);
        sb.append(" tmpDetach() called renderState=");
        sb.append(this.renderState);
        VLayoutALogger.i("gradually_render_anr", StringBuilderCache.release(sb));
    }

    public final void registerComponent(GraduallyRenderComponent component) {
        Intrinsics.checkNotNullParameter(component, "component");
        this.components.add(component);
    }

    public GraduallyRenderPipeline(LinearGraduallyRenderLayout container) {
        Intrinsics.checkNotNullParameter(container, "container");
        this.container = container;
        this.renderState = -1;
        this.components = new LinkedList();
        this.renderableComponentQueue = new LinkedList();
        this.layoutDirection = 1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void startInternal(int i) {
        reset();
        this.layoutDirection = i;
        Iterator<T> it = this.components.iterator();
        while (it.hasNext()) {
            this.renderableComponentQueue.add(it.next());
        }
        this.renderState = 1;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.container);
        sb.append(" startInternal() called renderState=");
        sb.append(this.renderState);
        VLayoutALogger.i("gradually_render_anr", StringBuilderCache.release(sb));
    }

    public final void start(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GraduallyRenderPipeline.start() called with: direction = ");
        sb.append(i);
        VLayoutALogger.i("gradually_render_anr", StringBuilderCache.release(sb));
        int i2 = this.renderState;
        if (i2 == 2) {
            if (isEmpty() && this.layoutDirection == i) {
                this.renderState = 2;
                return;
            } else {
                startInternal(i);
                return;
            }
        }
        if (i == this.layoutDirection && i2 != -1) {
            return;
        }
        startInternal(i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void startPreRender(int i) {
        reset();
        this.layoutDirection = i;
        Iterator<T> it = this.components.iterator();
        while (it.hasNext()) {
            this.renderableComponentQueue.add(it.next());
        }
        this.renderState = 3;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.container);
        sb.append(" startPreRender() called renderState=");
        sb.append(this.renderState);
        VLayoutALogger.i("gradually_render_anr", StringBuilderCache.release(sb));
    }
}
