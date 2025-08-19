package com.bytedance.android.ec.hybrid.xelement.ecomfoldview;

import X.AbstractC2294401Ekd;
import X.C2183851ASe;
import X.C2288151EaY;
import X.C361470Dza;
import X.InterfaceC361500Dzd;
import Y.ASListenerS35S0100000_49;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.hybrid.service.IECMallFeedServiceAdApter;
import com.bytedance.android.shopping.mall.feed.ECMallFeedServiceAdapter;
import com.bytedance.ies.xelement.viewpager.LynxTabBarView;
import com.bytedance.ies.xelement.viewpager.childitem.LynxFoldSlotDrag;
import com.bytedance.ies.xelement.viewpager.viewpager.LynxViewPagerNG;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.LynxProp;
import com.lynx.tasm.behavior.ui.LynxBaseUI;
import com.lynx.tasm.behavior.ui.LynxUI;
import com.lynx.tasm.behavior.ui.UIGroup;
import com.ss.android.ugc.MonsterSingleTon;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class ECLynxFoldSlot extends UIGroup<FrameLayout> {
    public static final C2288151EaY Companion = new Object() { // from class: X.1EaY
    };
    public boolean bindOffset;
    public final int coefficient;
    public FrameLayout container;
    public String curGulPageName;
    public float granularity;
    public String gylId;
    public View gylView;
    public Boolean hide;
    public int lastOffset;
    public RecyclerView listView;
    public HashMap<String, Object> logExtra;
    public boolean needBindOffset;
    public int offsetTargetTag;
    public String pageName;
    public HashMap<String, Object> passParams;
    public LynxFoldSlotDrag slotDrag;
    public LynxTabBarView tabBarView;

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void onPropsUpdated() {
        super.onPropsUpdated();
        startInitGul();
    }

    public final void scrollToTop() {
        RecyclerView recyclerView = this.listView;
        if (recyclerView != null) {
            recyclerView.scrollToPosition(0);
        }
    }

    private final void startInitGul() {
        Activity activity;
        IECMallFeedServiceAdApter iECMallFeedServiceAdApterLIZIZ;
        InterfaceC361500Dzd interfaceC361500DzdLIZ;
        FrameLayout frameLayout;
        FrameLayout frameLayout2;
        String str = this.pageName;
        int i = 0;
        if (str != null && str.length() != 0 && !Intrinsics.areEqual(this.pageName, this.curGulPageName)) {
            this.curGulPageName = this.pageName;
            HashMap linkedHashMap = this.passParams;
            if (linkedHashMap == null) {
                linkedHashMap = new LinkedHashMap();
            }
            String str2 = this.gylId;
            if (str2 != null) {
                linkedHashMap.put("id", str2);
            }
            String str3 = this.pageName;
            LynxContext lynxContext = getLynxContext();
            if (str3 != null && lynxContext != null) {
                LynxContext lynxContext2 = getLynxContext();
                AppCompatActivity appCompatActivity = null;
                if (lynxContext2 != null) {
                    activity = lynxContext2.getActivity();
                } else {
                    activity = null;
                }
                if (activity instanceof AppCompatActivity) {
                    appCompatActivity = (AppCompatActivity) activity;
                }
                Map linkedHashMap2 = this.logExtra;
                if (linkedHashMap2 == null) {
                    linkedHashMap2 = new LinkedHashMap();
                }
                C361470Dza c361470Dza = new C361470Dza(str3, lynxContext, appCompatActivity, linkedHashMap, linkedHashMap2);
                Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IECMallFeedServiceAdApter.class, false);
                if (serviceFromMap != null) {
                    iECMallFeedServiceAdApterLIZIZ = (IECMallFeedServiceAdApter) serviceFromMap;
                } else {
                    iECMallFeedServiceAdApterLIZIZ = ECMallFeedServiceAdapter.LIZIZ();
                }
                if (iECMallFeedServiceAdApterLIZIZ != null && (interfaceC361500DzdLIZ = iECMallFeedServiceAdApterLIZIZ.LIZ(c361470Dza)) != null) {
                    View view = this.gylView;
                    if (view != null && (frameLayout = this.container) != null && frameLayout.indexOfChild(view) != -1 && (frameLayout2 = this.container) != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(frameLayout2, view);
                    }
                    this.gylView = interfaceC361500DzdLIZ.o1();
                    this.listView = interfaceC361500DzdLIZ.LLLLLLL();
                    View view2 = this.gylView;
                    if (view2 != null) {
                        if (Intrinsics.areEqual(this.hide, Boolean.TRUE)) {
                            i = 8;
                        }
                        view2.setVisibility(i);
                    }
                    FrameLayout frameLayout3 = this.container;
                    if (frameLayout3 != null) {
                        frameLayout3.addView(this.gylView, new FrameLayout.LayoutParams(-1, -1));
                    }
                    bindOffset(interfaceC361500DzdLIZ.LLLLLLL());
                }
            }
        }
    }

    private final void addSlotDragView(LynxFoldSlotDrag lynxFoldSlotDrag) {
        this.slotDrag = lynxFoldSlotDrag;
    }

    private final void addTabBarView(LynxTabBarView lynxTabBarView) {
        this.tabBarView = lynxTabBarView;
    }

    @LynxProp(name = "id")
    public final void gylId(String str) {
        this.gylId = str;
    }

    @LynxProp(name = "page-name")
    public final void insertComponent(String str) {
        this.pageName = str;
    }

    public ECLynxFoldSlot(LynxContext lynxContext) {
        super(lynxContext);
        this.coefficient = 1000;
        this.granularity = 1.0f;
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI
    public FrameLayout createView(Context context) {
        Intrinsics.checkNotNull(context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.container = frameLayout;
        return frameLayout;
    }

    @LynxProp(name = "log-extra")
    public final void logExtra(ReadableMap readableMap) {
        HashMap<String, Object> mapAsHashMap;
        if (readableMap != null) {
            mapAsHashMap = readableMap.asHashMap();
        } else {
            mapAsHashMap = null;
        }
        this.logExtra = mapAsHashMap;
    }

    @LynxProp(name = "pass-params")
    public final void passParams(ReadableMap readableMap) {
        HashMap<String, Object> mapAsHashMap;
        if (readableMap != null) {
            mapAsHashMap = readableMap.asHashMap();
        } else {
            mapAsHashMap = null;
        }
        this.passParams = mapAsHashMap;
    }

    private final void bindOffset(RecyclerView recyclerView) {
        if (recyclerView != null && !this.bindOffset && this.needBindOffset) {
            recyclerView.addOnScrollListener(new ASListenerS35S0100000_49(this, 1));
            this.bindOffset = true;
        }
    }

    @LynxProp(name = "hide")
    public final void isHide(Boolean bool) {
        int i;
        if (bool != null) {
            bool.booleanValue();
            this.hide = bool;
            View view = this.gylView;
            if (view != null) {
                if (bool.booleanValue()) {
                    i = 8;
                } else {
                    i = 0;
                }
                view.setVisibility(i);
            }
        }
    }

    private final void addViewPager(View view) throws Throwable {
        if (view != null && (view instanceof C2183851ASe)) {
            LynxFoldSlotDrag lynxFoldSlotDrag = this.slotDrag;
            if (lynxFoldSlotDrag != null) {
                this.tabBarView = lynxFoldSlotDrag.getTabBarView();
                LynxFoldSlotDrag lynxFoldSlotDrag2 = this.slotDrag;
                if (lynxFoldSlotDrag2 != null) {
                    lynxFoldSlotDrag2.setViewPager((C2183851ASe) view);
                }
            }
            LynxTabBarView lynxTabBarView = this.tabBarView;
            if (lynxTabBarView != null) {
                AbstractC2294401Ekd abstractC2294401Ekd = (AbstractC2294401Ekd) view;
                abstractC2294401Ekd.setTabLayout(lynxTabBarView);
                abstractC2294401Ekd.setTabBarElementAdded(false);
            }
        }
    }

    public final void updateOffset(float f, int i) {
        this.granularity = f * this.coefficient;
        this.needBindOffset = true;
        this.offsetTargetTag = i;
        bindOffset(this.listView);
    }

    @Override // com.lynx.tasm.behavior.ui.UIGroup, com.lynx.tasm.behavior.ui.LynxBaseUI
    public void insertChild(LynxBaseUI lynxBaseUI, int i) throws Throwable {
        super.insertChild(lynxBaseUI, i);
        if (lynxBaseUI instanceof LynxUI) {
            lynxBaseUI.setParent(this);
            if (lynxBaseUI instanceof LynxViewPagerNG) {
                addViewPager(((LynxUI) lynxBaseUI).getView());
            } else if (lynxBaseUI instanceof LynxTabBarView) {
                addTabBarView((LynxTabBarView) lynxBaseUI);
            } else {
                if (!(lynxBaseUI instanceof LynxFoldSlotDrag)) {
                    return;
                }
                addSlotDragView((LynxFoldSlotDrag) lynxBaseUI);
            }
        }
    }
}
