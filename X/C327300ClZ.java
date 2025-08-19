package X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.ecom.arch.slice.BaseSlice;
import com.bytedance.android.ecom.arch.slice.adapter.ISlcAdapterItem;
import com.bytedance.android.ecom.arch.slice.slices.template.TemplateSlice;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.anchorv4.dto.ScrollNode;
import com.bytedance.android.shopping.anchorv4.voavhs.VOIdentifier;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.android.material.tabs.TabLayout;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import defpackage.v2;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ClZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C327300ClZ extends FrameLayout implements TabLayout.BaseOnTabSelectedListener<TabLayout.Tab> {
    public static final C318240CSt i = new Object() { // from class: X.0CSt
    };
    public static final int j = C357840Dtj.LIZIZ(Integer.valueOf(CameraPositionSearchWaitTime.DEFAULT));
    public static int k;
    public final TabLayout a;
    public final C2199708cq b;
    public Function2<? super String, ? super Integer, Unit> c;
    public Function2<? super Integer, ? super List<ScrollNode>, Unit> d;
    public Function1<? super String, Unit> e;
    public List<ScrollNode> f;
    public boolean g;
    public boolean h;

    @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
    public final void onTabUnselected(TabLayout.Tab tab) {
        Intrinsics.checkNotNullParameter(tab, "tab");
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        if (this.h) {
            return super.dispatchTouchEvent(ev);
        }
        return false;
    }

    @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
    public final void onTabReselected(TabLayout.Tab tab) {
        Intrinsics.checkNotNullParameter(tab, "tab");
        setTabSelected(tab);
    }

    @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
    public final void onTabSelected(TabLayout.Tab tab) {
        Intrinsics.checkNotNullParameter(tab, "tab");
        setTabSelected(tab);
    }

    private final void setTabSelected(TabLayout.Tab tab) {
        C327360Clf c327360Clf;
        Object tag = tab.getTag();
        if ((tag instanceof C327360Clf) && (c327360Clf = (C327360Clf) tag) != null) {
            LIZ(c327360Clf.LIZ, c327360Clf.LIZJ, c327360Clf.LIZIZ);
            TabLayout tabLayout = this.a;
            if (tabLayout != null) {
                tabLayout.setScrollPosition(c327360Clf.LIZ, 0.0f, true);
            }
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.sh.anc1.nav2.AnchorV4TabArea", "com_bytedance_android_shopping_anchorv4_nav_AnchorV4TabArea_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C327300ClZ(Context context) throws Throwable {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.g = true;
        this.h = true;
        setAlpha(0.0f);
        if (C337140D3l.LIZJ()) {
            C2199708cq c2199708cq = new C2199708cq(context);
            this.b = c2199708cq;
            c2199708cq.setCallback(new InterfaceC2199808cr() { // from class: X.0Cli
                @Override // X.InterfaceC2199808cr
                public final void LIZ(int i2, ScrollNode node) {
                    Intrinsics.checkNotNullParameter(node, "node");
                    this.LIZ.LIZ(i2, node.getLogName(), node.getId());
                }
            });
            addView(c2199708cq, -1, C357840Dtj.LIZ(44));
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(PluginResourcesKt.pluginContext(context, false)), R.layout.__res_0x7f0d0ce1, this, true);
        TabLayout tabLayout = (TabLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.avq);
        this.a = tabLayout;
        if (tabLayout == null) {
            return;
        }
        tabLayout.addOnTabSelectedListener(this);
    }

    public final void setDockTab(ISlcAdapterItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        Object obj = null;
        if (item instanceof VOIdentifier) {
            obj = ((VOIdentifier) item).config().LIZ;
        } else if (item instanceof TemplateSlice) {
            Map<String, Object> config = ((BaseSlice) item).getConfig();
            if (config != null) {
                obj = config.get("scroll_id");
            }
        } else {
            obj = "";
        }
        List<ScrollNode> list = this.f;
        if (list != null) {
            Iterator<ScrollNode> it = list.iterator();
            int i2 = 0;
            while (true) {
                if (it.hasNext()) {
                    if (Intrinsics.areEqual(it.next().getId(), obj)) {
                        break;
                    } else {
                        i2++;
                    }
                } else {
                    i2 = -1;
                    break;
                }
            }
            Integer numValueOf = Integer.valueOf(i2);
            if (numValueOf.intValue() >= 0) {
                int iIntValue = numValueOf.intValue();
                Function2<? super Integer, ? super List<ScrollNode>, Unit> function2 = this.d;
                if (function2 != null) {
                    function2.invoke(Integer.valueOf(iIntValue), this.f);
                }
                C2199708cq c2199708cq = this.b;
                if (c2199708cq != null) {
                    c2199708cq.setSelectedIndex(iIntValue);
                    return;
                }
                TabLayout tabLayout = this.a;
                if (tabLayout == null) {
                    return;
                }
                tabLayout.setScrollPosition(iIntValue, 0.0f, true);
            }
        }
    }

    public final void LIZ(int i2, String str, String str2) {
        Function2<? super String, ? super Integer, Unit> function2;
        Function1<? super String, Unit> function1 = this.e;
        if (function1 != null && this.h && !this.g) {
            function1.invoke(str);
        }
        this.g = false;
        if (str2 != null && (function2 = this.c) != null) {
            function2.invoke(str2, Integer.valueOf(i2));
        }
    }
}
