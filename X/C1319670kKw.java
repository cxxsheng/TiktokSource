package X;

import Y.AObjectS144S0100000_4;
import Y.AObjectS165S0100000_28;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.lifecycle.GenericLifecycleObserver;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.DmtMarqueeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.discover.model.HotSearchItem;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.hotspot.viewmodel.HotSpotMainViewModel;
import com.ss.android.ugc.aweme.jingxuan.core.api.IAwemeJingxuanService;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import kotlin.jvm.internal.ALambdaS910S0100000_26;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kKw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1319670kKw extends AbstractC1319510kKg {
    public HotSearchItem a;
    public String b;
    public boolean c;
    public boolean d;
    public DmtMarqueeView e;
    public LinearLayout f;
    public HotSpotMainViewModel g;
    public C1319610kKq h;
    public C1319720kL1 i;

    @Override // X.AbstractC1319510kKg
    public final void U(C1319820kLB hotSpotDetailPageContext) {
        Intrinsics.checkNotNullParameter(hotSpotDetailPageContext, "hotSpotDetailPageContext");
        this.g = hotSpotDetailPageContext.f;
        this.h = hotSpotDetailPageContext.h;
        this.i = hotSpotDetailPageContext.i;
        hotSpotDetailPageContext.a.tW();
        getView().setVisibility(8);
        this.e = (DmtMarqueeView) getQuery().find(R.id.yvb).viewNullable();
        this.f = (LinearLayout) getQuery().find(R.id.yu7).viewNullable();
        DmtMarqueeView dmtMarqueeView = this.e;
        if (dmtMarqueeView != null) {
            dmtMarqueeView.setVisibility(8);
        }
        View viewViewNullable = getQuery().find(R.id.ka__res_0x7f0a4648).viewNullable();
        if (viewViewNullable != null) {
            ViewExtensionFunctionsKt.onDebounceClick(500L, viewViewNullable, new ALambdaS910S0100000_26(this, 214));
        }
        C1319610kKq c1319610kKq = this.h;
        C1319720kL1 c1319720kL1 = null;
        if (c1319610kKq == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stateViewModel");
            c1319610kKq = null;
        }
        c1319610kKq.w.observe(getQContext().lifecycleOwner(), new C2279408ph(new ALambdaS912S0100000_28(this, 166)));
        C1319610kKq c1319610kKq2 = this.h;
        if (c1319610kKq2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stateViewModel");
            c1319610kKq2 = null;
        }
        T(c1319610kKq2.r, new AObjectS144S0100000_4(this, 82));
        C1319610kKq c1319610kKq3 = this.h;
        if (c1319610kKq3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stateViewModel");
            c1319610kKq3 = null;
        }
        T(c1319610kKq3.p, new AObjectS144S0100000_4(this, 83));
        C1319610kKq c1319610kKq4 = this.h;
        if (c1319610kKq4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stateViewModel");
            c1319610kKq4 = null;
        }
        T(c1319610kKq4.e, new AObjectS144S0100000_4(this, 84));
        C1319720kL1 c1319720kL12 = this.i;
        if (c1319720kL12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("quickViewModel");
            c1319720kL12 = null;
        }
        c1319720kL12.f.observe(getQContext().lifecycleOwner(), new AObjectS165S0100000_28(this, 77));
        C1319720kL1 c1319720kL13 = this.i;
        if (c1319720kL13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("quickViewModel");
        } else {
            c1319720kL1 = c1319720kL13;
        }
        c1319720kL1.e.observe(getQContext().lifecycleOwner(), new AObjectS144S0100000_4(this, 85));
        getQContext().lifecycleOwner().getLifecycle().addObserver(new GenericLifecycleObserver() { // from class: X.0AnR
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner source, Lifecycle.Event event) {
                Intrinsics.checkNotNullParameter(source, "source");
                Intrinsics.checkNotNullParameter(event, "event");
                int i = C277490AnQ.LIZ[event.ordinal()];
                if (i != 1) {
                    if (i == 2) {
                        source.getLifecycle().removeObserver(this);
                        return;
                    }
                    return;
                }
                this.a.getClass();
            }
        });
    }

    public final void W(HotSearchItem hotSearchItem) {
        String groupId;
        String authorUid;
        TextPaint paint;
        float f;
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        if (!Intrinsics.areEqual(this.a, hotSearchItem) && !TextUtils.isEmpty(hotSearchItem.getWord())) {
            this.a = hotSearchItem;
            if (hotSearchItem.getTimeLineItemType() != 0) {
                this.b = hotSearchItem.getWord();
                DmtMarqueeView dmtMarqueeView = this.e;
                if (dmtMarqueeView != null && (paint = dmtMarqueeView.getPaint()) != null) {
                    float f2 = 18.0f;
                    paint.setTextSize(UIUtils.dip2Px(getView().getContext(), 18.0f));
                    if (paint.measureText(hotSearchItem.getWord()) > ((int) (UIUtils.getScreenWidth(getView().getContext()) - UIUtils.dip2Px(getView().getContext(), 120.0f)))) {
                        f2 = 16.0f;
                        f = 3.0f;
                    } else {
                        f = 1.5f;
                    }
                    LinearLayout linearLayout = this.f;
                    if (linearLayout != null) {
                        layoutParams = linearLayout.getLayoutParams();
                    } else {
                        layoutParams = null;
                    }
                    if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                        marginLayoutParams.topMargin = (int) UIUtils.dip2Px(getView().getContext(), f);
                    }
                    DmtMarqueeView dmtMarqueeView2 = this.e;
                    if (dmtMarqueeView2 != null) {
                        dmtMarqueeView2.setTextSize(1, f2);
                        dmtMarqueeView2.setText(hotSearchItem.getWord());
                    }
                }
                if (!this.c) {
                    this.c = true;
                    C1319610kKq c1319610kKq = this.h;
                    if (c1319610kKq == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("stateViewModel");
                        c1319610kKq = null;
                    }
                    String value = c1319610kKq.v.getValue();
                    C1319610kKq c1319610kKq2 = this.h;
                    if (c1319610kKq2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("stateViewModel");
                        c1319610kKq2 = null;
                    }
                    Aweme value2 = c1319610kKq2.l.getValue();
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam("enter_from", "{\"trending_page\":\"热点内流\"}");
                    eventMapBuilderNewBuilder.appendParam("trending_topic", value);
                    if (value2 != null) {
                        groupId = value2.getGroupId();
                    } else {
                        groupId = null;
                    }
                    eventMapBuilderNewBuilder.appendParam("group_id", groupId);
                    if (value2 != null) {
                        authorUid = value2.getAuthorUid();
                    } else {
                        authorUid = null;
                    }
                    eventMapBuilderNewBuilder.appendParam("author_id", authorUid);
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("trending_shoot_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.hotspot.utils.MobUtils", "com.ss.android.ugc.aweme.hotspot.utils.MobUtils", "mobVoteShow", "(Ljava/lang/String;Lcom/ss/android/ugc/aweme/feed/model/Aweme;)V", "0");
                }
            }
            C1270840j4B.LIZ(null);
        }
        V(false, true, true);
    }

    public final void V(boolean z, boolean z2, boolean z3) {
        CharSequence text;
        if (!z) {
            C1319610kKq c1319610kKq = this.h;
            C1319610kKq c1319610kKq2 = null;
            if (c1319610kKq == null) {
                Intrinsics.throwUninitializedPropertyAccessException("stateViewModel");
                c1319610kKq = null;
            }
            Integer value = c1319610kKq.e.getValue();
            if (value != null && value.intValue() == 1 && this.a != null) {
                DmtMarqueeView dmtMarqueeView = this.e;
                if (dmtMarqueeView != null) {
                    text = dmtMarqueeView.getText();
                } else {
                    text = null;
                }
                if (!TextUtils.isEmpty(text)) {
                    C1319610kKq c1319610kKq3 = this.h;
                    if (c1319610kKq3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("stateViewModel");
                    } else {
                        c1319610kKq2 = c1319610kKq3;
                    }
                    if (Intrinsics.areEqual(c1319610kKq2.g.getValue(), Boolean.TRUE)) {
                        return;
                    }
                } else {
                    return;
                }
            } else {
                return;
            }
        }
        ((IAwemeJingxuanService) ServiceManager.get().getService(IAwemeJingxuanService.class)).LJIIIZ();
        if (z2) {
            C03ZF.LIZ(getView(), z, 0L, z3, null, null, 26);
        } else {
            C03ZF.LIZ(getView(), z, 0L, z3, null, null, 24);
        }
    }
}
