package com.bytedance.android.live.lynx.element.pullrefresh;

import X.C2287621EZh;
import X.C2287631EZi;
import X.C2386209Gn;
import X.C619810OCq;
import X.InterfaceC564930Lyy;
import android.content.Context;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.tasm.EventEmitter;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.LynxUIMethod;
import com.lynx.tasm.behavior.ui.LynxBaseUI;
import com.lynx.tasm.behavior.ui.LynxUI;
import com.lynx.tasm.behavior.ui.UIGroup;
import com.lynx.tasm.event.LynxCustomEvent;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.scwang.smartrefresh.layout.api.RefreshLayout;
import com.scwang.smartrefresh.layout.listener.OnLoadMoreListener;
import com.scwang.smartrefresh.layout.listener.OnRefreshListener;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public class LynxPullRefreshView extends UIGroup<SmartRefreshLayout> {
    public static final C2287621EZh Companion = new Object() { // from class: X.1EZh
    };
    public boolean mEnableLoadMore;
    public boolean mEnableRefresh;

    @Override // com.lynx.tasm.behavior.ui.UIGroup, com.lynx.tasm.behavior.ui.LynxBaseUI, com.lynx.tasm.behavior.ui.UIParent
    public boolean needCustomLayout() {
        return true;
    }

    public LynxPullRefreshView(LynxContext lynxContext) {
        super(lynxContext);
        this.mEnableRefresh = true;
        this.mEnableLoadMore = true;
    }

    @Override // com.lynx.tasm.behavior.ui.UIGroup, com.lynx.tasm.behavior.ui.LynxBaseUI, com.lynx.tasm.behavior.ui.UIParent
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams != null) {
            layoutParams.width = -1;
            layoutParams.height = -2;
        }
        return new RelativeLayout.LayoutParams(-1, -2);
    }

    @Override // com.lynx.tasm.behavior.ui.UIGroup, com.lynx.tasm.behavior.ui.LynxBaseUI
    public void removeChild(LynxBaseUI child) {
        Intrinsics.checkNotNullParameter(child, "child");
        if (child instanceof LynxUI) {
            this.mChildren.remove(child);
        }
    }

    @LynxUIMethod
    public void finishRefresh(ReadableMap params) {
        Intrinsics.checkNotNullParameter(params, "params");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("finishRefresh -> params = ");
        sb.append(params);
        ALogger.i("LynxPullRefreshView", StringBuilderCache.release(sb));
        ((SmartRefreshLayout) this.mView).finishRefresh();
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI
    public SmartRefreshLayout createView(Context context) {
        if (context == null) {
            return null;
        }
        this.mEnableRefresh = true;
        this.mEnableLoadMore = false;
        SmartRefreshLayout smartRefreshLayout = new SmartRefreshLayout(context, null);
        smartRefreshLayout.setEnableRefresh(this.mEnableRefresh);
        smartRefreshLayout.LIZIZ(this.mEnableLoadMore);
        smartRefreshLayout.LIZ(new C619810OCq(context));
        smartRefreshLayout.LJJ(60.5f);
        smartRefreshLayout.Q = true;
        smartRefreshLayout.P1 = 1.25f;
        InterfaceC564930Lyy interfaceC564930Lyy = smartRefreshLayout.g2;
        if (interfaceC564930Lyy != null && smartRefreshLayout.V2) {
            C2287631EZi c2287631EZi = smartRefreshLayout.y2;
            int i = smartRefreshLayout.v1;
            interfaceC564930Lyy.LJIILJJIL(c2287631EZi, i, (int) (i * 1.25f));
        } else {
            smartRefreshLayout.x1 = smartRefreshLayout.x1.LIZIZ();
        }
        smartRefreshLayout.l = 0.9f;
        smartRefreshLayout.H0 = new OnRefreshListener() { // from class: X.1EZe
            @Override // com.scwang.smartrefresh.layout.listener.OnRefreshListener
            public final void onRefresh(RefreshLayout it) {
                EventEmitter eventEmitter;
                Intrinsics.checkNotNullParameter(it, "it");
                ALogger.i("LynxPullRefreshView", "OnRefreshListener -> start refresh");
                LynxContext lynxContext = this.a.getLynxContext();
                if (lynxContext != null && (eventEmitter = lynxContext.getEventEmitter()) != null) {
                    eventEmitter.sendCustomEvent(new LynxCustomEvent(this.a.getSign(), "startrefresh"));
                }
            }
        };
        smartRefreshLayout.LJJIFFI(new OnLoadMoreListener() { // from class: X.1EZf
            @Override // com.scwang.smartrefresh.layout.listener.OnLoadMoreListener
            public final void onLoadMore(RefreshLayout it) {
                EventEmitter eventEmitter;
                Intrinsics.checkNotNullParameter(it, "it");
                ALogger.i("LynxPullRefreshView", "OnLoadMoreListener -> start load more");
                LynxContext lynxContext = this.a.getLynxContext();
                if (lynxContext != null && (eventEmitter = lynxContext.getEventEmitter()) != null) {
                    eventEmitter.sendCustomEvent(new LynxCustomEvent(this.a.getSign(), "startloadmore"));
                }
            }
        });
        smartRefreshLayout.P0 = new C2386209Gn() { // from class: X.1EZd
            @Override // X.C2386209Gn, X.InterfaceC2287811Ea0
            public final void LIZJ() {
                ALogger.d("LynxPullRefreshView", "MultiPurposeListener -> onHeaderStartAnimator");
            }

            @Override // X.C2386209Gn, X.InterfaceC2287811Ea0
            public final void LIZLLL() {
                EventEmitter eventEmitter;
                ALogger.d("LynxPullRefreshView", "MultiPurposeListener -> onHeaderReleased");
                LynxContext lynxContext = this.a.getLynxContext();
                if (lynxContext != null && (eventEmitter = lynxContext.getEventEmitter()) != null) {
                    eventEmitter.sendCustomEvent(new LynxCustomEvent(this.a.getSign(), "headerreleased"));
                }
            }

            @Override // X.C2386209Gn, X.InterfaceC2287811Ea0
            public final void LJIIIZ(int i2) {
                ALogger.d("LynxPullRefreshView", "MultiPurposeListener -> onHeaderMoving");
            }

            @Override // X.C2386209Gn, X.InterfaceC2287811Ea0
            public final void LJIIL(boolean z) {
                ALogger.d("LynxPullRefreshView", "MultiPurposeListener -> onHeaderFinish");
            }
        };
        return smartRefreshLayout;
    }

    @Override // com.lynx.tasm.behavior.ui.UIGroup, com.lynx.tasm.behavior.ui.LynxBaseUI
    public void insertChild(LynxBaseUI child, int i) {
        Intrinsics.checkNotNullParameter(child, "child");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("insertChild ");
        sb.append(child);
        sb.append(' ');
        sb.append(i);
        ALogger.d("LynxPullRefreshView", StringBuilderCache.release(sb));
        onInsertChild(child, i);
        if (child instanceof LynxUI) {
            ((SmartRefreshLayout) this.mView).LJJII(((LynxUI) child).getView());
        }
    }
}
