package X;

import com.bytedance.ies.xelement.viewpager.LynxTabBarView;
import com.bytedance.scene.Scene;
import com.google.android.material.tabs.TabLayout;
import com.lynx.tasm.EventEmitter;
import com.lynx.tasm.event.LynxDetailEvent;

/* renamed from: X.1Eke, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2294411Eke implements TabLayout.OnTabSelectedListener {
    public final /* synthetic */ LynxTabBarView a;

    @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
    public final void onTabReselected(TabLayout.Tab tab) {
    }

    @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
    public final void onTabUnselected(TabLayout.Tab tab) {
    }

    public C2294411Eke(LynxTabBarView lynxTabBarView) {
        this.a = lynxTabBarView;
    }

    @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
    public final void onTabSelected(TabLayout.Tab tab) {
        String str;
        LynxTabBarView lynxTabBarView = this.a;
        if (lynxTabBarView.mEnableTabChangedEvent) {
            int iFindTabIndex = lynxTabBarView.findTabIndex(tab);
            EventEmitter eventEmitter = this.a.getLynxContext().getEventEmitter();
            LynxDetailEvent lynxDetailEvent = new LynxDetailEvent(this.a.getSign(), "change");
            LynxTabBarView lynxTabBarView2 = this.a;
            String str2 = lynxTabBarView2.mTag.get(Integer.valueOf(iFindTabIndex));
            if (str2 == null) {
                str2 = "";
            }
            lynxDetailEvent.addDetail("tag", str2);
            lynxDetailEvent.addDetail("index", Integer.valueOf(iFindTabIndex));
            if (lynxTabBarView2.mClickedTab == tab) {
                str = "click";
            } else {
                str = "slide";
            }
            lynxDetailEvent.addDetail(Scene.SCENE_SERVICE, str);
            eventEmitter.sendCustomEvent(lynxDetailEvent);
            this.a.mClickedTab = null;
        }
    }
}
