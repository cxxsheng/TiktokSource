package com.bytedance.android.format.live.rips.forground.videomask;

import X.C0UU1;
import X.C2277251Dy4;
import X.C2277261Dy5;
import X.InterfaceC2277241Dy3;
import com.bytedance.android.format.live.rips.servicelogic.FormatLiveExplainServiceLogic;
import com.ss.android.ugc.aweme.rips.BasicRipsLogic;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes46.dex */
public final class FormatLiveVideoMaskLogic extends BasicRipsLogic<C0UU1> {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public static final C2277251Dy4 Companion;
    public C2277261Dy5 explainServiceListener;
    public final ReadOnlyProperty explainServiceLogic$delegate;

    private final FormatLiveExplainServiceLogic getExplainServiceLogic() {
        return (FormatLiveExplainServiceLogic) this.explainServiceLogic$delegate.getValue(this, $$delegatedProperties[0]);
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic, X.InterfaceC1738350vEE
    public void onCreate() {
        super.onCreate();
        FormatLiveExplainServiceLogic explainServiceLogic = getExplainServiceLogic();
        if (explainServiceLogic != null) {
            explainServiceLogic.LJIILLIIL(this.explainServiceListener);
        }
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.1Dy4] */
    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(FormatLiveVideoMaskLogic.class, "explainServiceLogic", "getExplainServiceLogic()Lcom/bytedance/android/format/live/rips/servicelogic/FormatLiveExplainServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl};
        Companion = new Object() { // from class: X.1Dy4
        };
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic
    public void onDestroy() {
        C2277261Dy5 c2277261Dy5;
        super.onDestroy();
        FormatLiveExplainServiceLogic explainServiceLogic = getExplainServiceLogic();
        if (explainServiceLogic != null && (c2277261Dy5 = this.explainServiceListener) != null) {
            explainServiceLogic.e.contains(c2277261Dy5);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.1Dy5] */
    public FormatLiveVideoMaskLogic(InjectionAware injectionAware) {
        super(injectionAware);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        this.explainServiceLogic$delegate = getInjectionAware().LJI(this, FormatLiveExplainServiceLogic.class, null);
        this.explainServiceListener = new InterfaceC2277241Dy3() { // from class: X.1Dy5
        };
    }
}
