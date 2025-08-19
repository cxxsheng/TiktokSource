package com.alibaba.gaiax.render.utils;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.alibaba.gaiax.GXTemplateEngine;
import com.alibaba.gaiax.context.GXTemplateContext;
import com.alibaba.gaiax.render.view.container.GXContainer;
import com.alibaba.gaiax.render.view.container.GXViewHolder;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS408S0000000_49;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class GXContainerUtils {
    public static final GXContainerUtils INSTANCE = new GXContainerUtils();

    public final void notifyOnAppear(GXTemplateContext gxTemplateContext) {
        Intrinsics.checkNotNullParameter(gxTemplateContext, "gxTemplateContext");
        CopyOnWriteArraySet<GXContainer> containers = gxTemplateContext.getContainers();
        if (containers != null) {
            Iterator<GXContainer> it = containers.iterator();
            while (it.hasNext()) {
                GXContainer next = it.next();
                if (next != null) {
                    INSTANCE.findVisibleItems(next, AFLambdaS408S0000000_49.get$arr$(0));
                }
            }
        }
    }

    public final void notifyOnDisappear(GXTemplateContext gxTemplateContext) {
        Intrinsics.checkNotNullParameter(gxTemplateContext, "gxTemplateContext");
        CopyOnWriteArraySet<GXContainer> containers = gxTemplateContext.getContainers();
        if (containers != null) {
            Iterator<GXContainer> it = containers.iterator();
            while (it.hasNext()) {
                GXContainer next = it.next();
                if (next != null) {
                    INSTANCE.findVisibleItems(next, AFLambdaS408S0000000_49.get$arr$(1));
                }
            }
        }
    }

    public final void onAppear(GXViewHolder gXViewHolder) {
        View view = gXViewHolder.itemView;
        Intrinsics.checkNotNullExpressionValue(view, "holder.itemView");
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            if (viewGroup.getChildCount() > 0) {
                GXTemplateEngine companion = GXTemplateEngine.Companion.getInstance();
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, 0);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, "itemView.getChildAt(0)");
                companion.onAppear(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt);
            }
        }
    }

    public final void onDisappear(GXViewHolder gXViewHolder) {
        View view = gXViewHolder.itemView;
        Intrinsics.checkNotNullExpressionValue(view, "holder.itemView");
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            if (viewGroup.getChildCount() > 0) {
                GXTemplateEngine companion = GXTemplateEngine.Companion.getInstance();
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, 0);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, "itemView.getChildAt(0)");
                companion.onDisappear(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt);
            }
        }
    }

    private final void findVisibleItems(GXContainer gXContainer, Function1<? super GXViewHolder, Unit> function1) {
        try {
            if (gXContainer.getLayoutManager() instanceof LinearLayoutManager) {
                RecyclerView.LayoutManager layoutManager = gXContainer.getLayoutManager();
                if (layoutManager != null) {
                    LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
                    int iFindFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition();
                    int iFindLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition() + 1;
                    if (iFindFirstVisibleItemPosition > iFindLastVisibleItemPosition) {
                        return;
                    }
                    while (true) {
                        RecyclerView.ViewHolder viewHolderFindViewHolderForLayoutPosition = gXContainer.findViewHolderForLayoutPosition(iFindFirstVisibleItemPosition);
                        if (!(viewHolderFindViewHolderForLayoutPosition instanceof GXViewHolder)) {
                            viewHolderFindViewHolderForLayoutPosition = null;
                        }
                        GXViewHolder gXViewHolder = (GXViewHolder) viewHolderFindViewHolderForLayoutPosition;
                        if (gXViewHolder != null) {
                            function1.invoke(gXViewHolder);
                        }
                        if (iFindFirstVisibleItemPosition != iFindLastVisibleItemPosition) {
                            iFindFirstVisibleItemPosition++;
                        } else {
                            return;
                        }
                    }
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
                }
            } else if (gXContainer.getLayoutManager() instanceof GridLayoutManager) {
                RecyclerView.LayoutManager layoutManager2 = gXContainer.getLayoutManager();
                if (layoutManager2 != null) {
                    GridLayoutManager gridLayoutManager = (GridLayoutManager) layoutManager2;
                    int iFindFirstVisibleItemPosition2 = gridLayoutManager.findFirstVisibleItemPosition();
                    int iFindLastVisibleItemPosition2 = gridLayoutManager.findLastVisibleItemPosition() + 1;
                    if (iFindFirstVisibleItemPosition2 > iFindLastVisibleItemPosition2) {
                        return;
                    }
                    while (true) {
                        RecyclerView.ViewHolder viewHolderFindViewHolderForLayoutPosition2 = gXContainer.findViewHolderForLayoutPosition(iFindFirstVisibleItemPosition2);
                        if (!(viewHolderFindViewHolderForLayoutPosition2 instanceof GXViewHolder)) {
                            viewHolderFindViewHolderForLayoutPosition2 = null;
                        }
                        GXViewHolder gXViewHolder2 = (GXViewHolder) viewHolderFindViewHolderForLayoutPosition2;
                        if (gXViewHolder2 != null) {
                            function1.invoke(gXViewHolder2);
                        }
                        if (iFindFirstVisibleItemPosition2 != iFindLastVisibleItemPosition2) {
                            iFindFirstVisibleItemPosition2++;
                        } else {
                            return;
                        }
                    }
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type androidx.recyclerview.widget.GridLayoutManager");
                }
            }
        } catch (Exception e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }
}
