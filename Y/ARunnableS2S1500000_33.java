package Y;

import X.C1678790tgA;
import X.C1EH0;
import X.InterfaceC2322921FpX;
import Y.ARunnableS56S1100000_50;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import com.bytedance.android.anniex.ui.IAnnieXLifeCycle;
import com.bytedance.ies.bullet.core.IBulletLifeCycle;
import com.bytedance.ies.bullet.core.IBulletPerfClient;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.hunter.ability.IHunterAbility;
import com.bytedance.ies.hunter.base.HunterContainerView;
import com.bytedance.ies.hunter.base.HunterContext;
import com.bytedance.ies.hunter.base.IHunterUri;
import com.bytedance.ies.hunter.cache.HunterCachePool;
import com.bytedance.ies.hunter.data.HunterConfig;
import com.bytedance.ies.hunter.data.HunterDynamicData;
import com.bytedance.ies.hunter.model.HunterBindParams;
import com.bytedance.ies.hunter.model.HunterCreateViewParams;
import com.bytedance.ies.hunter.model.HunterLoadParams;
import com.bytedance.ies.hunter.model.HunterProcessParams;
import com.bytedance.ies.lynx.lynx_adapter.wrapper.LynxInitDataWrapper;
import java.util.List;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public class ARunnableS2S1500000_33 implements Runnable {
    public final int $t;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;
    public Object l5;
    public String s0;

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$t) {
            case 0:
                run$0(this);
                break;
            case 1:
                run$1(this);
                break;
        }
    }

    public String toString() {
        return this.$t + "_" + super.toString();
    }

    public static final void run$0(ARunnableS2S1500000_33 aRunnableS2S1500000_33) {
        int iIntValue;
        final HunterContainerView view = (HunterContainerView) aRunnableS2S1500000_33.l1;
        Uri uri = (Uri) aRunnableS2S1500000_33.l2;
        HunterDynamicData hunterDynamicData = (HunterDynamicData) aRunnableS2S1500000_33.l3;
        Integer num = (Integer) aRunnableS2S1500000_33.l4;
        HunterCachePool hunterCachePool = (HunterCachePool) aRunnableS2S1500000_33.l5;
        final String str = aRunnableS2S1500000_33.s0;
        Intrinsics.checkNotNullParameter(view, "$view");
        Intrinsics.checkNotNullParameter(uri, "$uri");
        C1EH0 c1eh0 = new C1EH0(uri);
        c1eh0.LIZLLL = Boolean.FALSE;
        C1678790tgA c1678790tgA = new C1678790tgA(uri);
        c1678790tgA.LIZ = true;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        HunterConfig hunterConfig = new HunterConfig(Integer.valueOf(iIntValue), c1eh0, c1678790tgA, hunterCachePool, true, str, null, 64);
        hunterConfig.LJIIIIZZ = new InterfaceC2322921FpX() { // from class: X.0teE
            @Override // X.InterfaceC2322921FpX
            public final Boolean LIZ(HunterContext newHunterContext) {
                Intrinsics.checkNotNullParameter(newHunterContext, "newHunterContext");
                return Boolean.TRUE;
            }

            @Override // X.InterfaceC2322921FpX
            public final Boolean LIZIZ(HunterContext oldHunterContext, HunterContext newHunterContext) {
                Intrinsics.checkNotNullParameter(oldHunterContext, "oldHunterContext");
                Intrinsics.checkNotNullParameter(newHunterContext, "newHunterContext");
                return null;
            }

            @Override // X.InterfaceC2322921FpX
            public final Boolean LIZJ(HunterContext oldHunterContext, HunterContext newHunterContext) {
                Intrinsics.checkNotNullParameter(oldHunterContext, "oldHunterContext");
                Intrinsics.checkNotNullParameter(newHunterContext, "newHunterContext");
                return null;
            }

            @Override // X.InterfaceC2322921FpX
            public final Boolean LIZLLL(HunterContext oldHunterContext, HunterContext newHunterContext) {
                Intrinsics.checkNotNullParameter(oldHunterContext, "oldHunterContext");
                Intrinsics.checkNotNullParameter(newHunterContext, "newHunterContext");
                return null;
            }
        };
        view.LIZ(uri, hunterDynamicData, hunterConfig, new IHunterAbility() { // from class: X.1Fp9
            @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
            public final IAnnieXLifeCycle getAnnieXLifecycle() {
                return null;
            }

            @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
            public final void onLoadFail(Throwable th) {
            }

            @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
            public final void onDestroy() {
                IHunterAbility.DefaultImpls.onDestroy(this);
            }

            @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
            public final void onJSRuntimeReady() {
                IHunterAbility.DefaultImpls.onJSRuntimeReady(this);
            }

            @Override // com.bytedance.ies.hunter.ability.IHunterAbility
            public final String getAbilityId() {
                return IHunterAbility.DefaultImpls.getAbilityId(this);
            }

            @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
            public final IBulletLifeCycle getBulletLifecycle() {
                return IHunterAbility.DefaultImpls.getBulletLifecycle(this);
            }

            @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
            public final IBulletPerfClient getBulletPerfClient() {
                return IHunterAbility.DefaultImpls.getBulletPerfClient(this);
            }

            @Override // com.bytedance.ies.hunter.ability.IHunterAbility
            public final List<View> getChildViews() {
                return IHunterAbility.DefaultImpls.getChildViews(this);
            }

            @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
            public final void onHunterBind(HunterContext hunterContext) {
                IHunterAbility.DefaultImpls.onHunterBind(this, hunterContext);
            }

            @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
            public final void onHunterBindEnd(HunterBindParams hunterBindParams) {
                IHunterAbility.DefaultImpls.onHunterBindEnd(this, hunterBindParams);
            }

            @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
            public final void onHunterBindStart(HunterBindParams hunterBindParams) {
                IHunterAbility.DefaultImpls.onHunterBindStart(this, hunterBindParams);
            }

            @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
            public final void onHunterCreateViewEnd(HunterCreateViewParams hunterCreateViewParams) {
                IHunterAbility.DefaultImpls.onHunterCreateViewEnd(this, hunterCreateViewParams);
            }

            @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
            public final void onHunterCreateViewStart(HunterCreateViewParams hunterCreateViewParams) {
                IHunterAbility.DefaultImpls.onHunterCreateViewStart(this, hunterCreateViewParams);
            }

            @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
            public final void onHunterLoadEnd(HunterLoadParams hunterLoadParams) {
                IHunterAbility.DefaultImpls.onHunterLoadEnd(this, hunterLoadParams);
            }

            @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
            public final void onHunterLoadStart(HunterLoadParams hunterLoadParams) {
                IHunterAbility.DefaultImpls.onHunterLoadStart(this, hunterLoadParams);
            }

            @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
            @Deprecated(message = "废弃，不建议使用")
            public final void onHunterProcessContextProviderFactory(ContextProviderFactory contextProviderFactory) {
                IHunterAbility.DefaultImpls.onHunterProcessContextProviderFactory(this, contextProviderFactory);
            }

            @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
            public final void onHunterProcessEnd(HunterProcessParams hunterProcessParams) {
                IHunterAbility.DefaultImpls.onHunterProcessEnd(this, hunterProcessParams);
            }

            @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
            public final void onHunterProcessStart(HunterProcessParams hunterProcessParams) {
                IHunterAbility.DefaultImpls.onHunterProcessStart(this, hunterProcessParams);
            }

            @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
            public final void onHunterProcessTemplateData(LynxInitDataWrapper lynxInitDataWrapper) {
                IHunterAbility.DefaultImpls.onHunterProcessTemplateData(this, lynxInitDataWrapper);
            }

            @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
            public final void onHunterProcessUri(IHunterUri iHunterUri) {
                IHunterAbility.DefaultImpls.onHunterProcessUri(this, iHunterUri);
            }

            @Override // com.bytedance.ies.hunter.ability.IHunterAbility
            public final void processRawSchema(IHunterUri iHunterUri) {
                IHunterAbility.DefaultImpls.processRawSchema(this, iHunterUri);
            }

            @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
            @Deprecated(message = "废弃，不建议使用")
            public final void LLIZ(Bundle bundle) {
                Intrinsics.checkNotNullParameter(bundle, "bundle");
            }

            @Override // com.bytedance.ies.hunter.ability.IHunterAbility
            public final boolean matchRules(HunterContext hunterContext) {
                return IHunterAbility.DefaultImpls.matchRules(this, hunterContext);
            }

            @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
            public final void onLoadSuccess(String str2) {
                IHunterAbility.DefaultImpls.onLoadSuccess(this, str2);
                view.LJIILLIIL(str);
            }
        });
    }

    public static final void run$1(ARunnableS2S1500000_33 aRunnableS2S1500000_33) {
        int iIntValue;
        Uri uri = (Uri) aRunnableS2S1500000_33.l1;
        Integer num = (Integer) aRunnableS2S1500000_33.l2;
        HunterCachePool hunterCachePool = (HunterCachePool) aRunnableS2S1500000_33.l3;
        final String str = aRunnableS2S1500000_33.s0;
        final HunterContainerView view = (HunterContainerView) aRunnableS2S1500000_33.l4;
        HunterDynamicData hunterDynamicData = (HunterDynamicData) aRunnableS2S1500000_33.l5;
        Intrinsics.checkNotNullParameter(uri, "$uri");
        Intrinsics.checkNotNullParameter(view, "$view");
        C1EH0 c1eh0 = new C1EH0(uri);
        c1eh0.LIZLLL = Boolean.FALSE;
        C1678790tgA c1678790tgA = new C1678790tgA(uri);
        c1678790tgA.LIZJ = true;
        c1678790tgA.LIZLLL = true;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        HunterConfig hunterConfig = new HunterConfig(Integer.valueOf(iIntValue), c1eh0, c1678790tgA, hunterCachePool, true, str, null, 64);
        hunterConfig.LJIIIIZZ = new InterfaceC2322921FpX() { // from class: X.0teF
            @Override // X.InterfaceC2322921FpX
            public final Boolean LIZ(HunterContext newHunterContext) {
                Intrinsics.checkNotNullParameter(newHunterContext, "newHunterContext");
                return Boolean.TRUE;
            }

            @Override // X.InterfaceC2322921FpX
            public final Boolean LIZIZ(HunterContext oldHunterContext, HunterContext newHunterContext) {
                Intrinsics.checkNotNullParameter(oldHunterContext, "oldHunterContext");
                Intrinsics.checkNotNullParameter(newHunterContext, "newHunterContext");
                return null;
            }

            @Override // X.InterfaceC2322921FpX
            public final Boolean LIZJ(HunterContext oldHunterContext, HunterContext newHunterContext) {
                Intrinsics.checkNotNullParameter(oldHunterContext, "oldHunterContext");
                Intrinsics.checkNotNullParameter(newHunterContext, "newHunterContext");
                return null;
            }

            @Override // X.InterfaceC2322921FpX
            public final Boolean LIZLLL(HunterContext oldHunterContext, HunterContext newHunterContext) {
                Intrinsics.checkNotNullParameter(oldHunterContext, "oldHunterContext");
                Intrinsics.checkNotNullParameter(newHunterContext, "newHunterContext");
                return null;
            }
        };
        view.LIZ(uri, hunterDynamicData, hunterConfig, new IHunterAbility() { // from class: X.1FpE
            @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
            public final IAnnieXLifeCycle getAnnieXLifecycle() {
                return null;
            }

            @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
            public final void onLoadFail(Throwable th) {
            }

            @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
            public final void onDestroy() {
                IHunterAbility.DefaultImpls.onDestroy(this);
            }

            @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
            public final void onJSRuntimeReady() {
                IHunterAbility.DefaultImpls.onJSRuntimeReady(this);
            }

            @Override // com.bytedance.ies.hunter.ability.IHunterAbility
            public final String getAbilityId() {
                return IHunterAbility.DefaultImpls.getAbilityId(this);
            }

            @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
            public final IBulletLifeCycle getBulletLifecycle() {
                return IHunterAbility.DefaultImpls.getBulletLifecycle(this);
            }

            @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
            public final IBulletPerfClient getBulletPerfClient() {
                return IHunterAbility.DefaultImpls.getBulletPerfClient(this);
            }

            @Override // com.bytedance.ies.hunter.ability.IHunterAbility
            public final List<View> getChildViews() {
                return IHunterAbility.DefaultImpls.getChildViews(this);
            }

            @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
            public final void onHunterBind(HunterContext hunterContext) {
                IHunterAbility.DefaultImpls.onHunterBind(this, hunterContext);
            }

            @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
            public final void onHunterBindEnd(HunterBindParams hunterBindParams) {
                IHunterAbility.DefaultImpls.onHunterBindEnd(this, hunterBindParams);
            }

            @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
            public final void onHunterBindStart(HunterBindParams hunterBindParams) {
                IHunterAbility.DefaultImpls.onHunterBindStart(this, hunterBindParams);
            }

            @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
            public final void onHunterCreateViewEnd(HunterCreateViewParams hunterCreateViewParams) {
                IHunterAbility.DefaultImpls.onHunterCreateViewEnd(this, hunterCreateViewParams);
            }

            @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
            public final void onHunterCreateViewStart(HunterCreateViewParams hunterCreateViewParams) {
                IHunterAbility.DefaultImpls.onHunterCreateViewStart(this, hunterCreateViewParams);
            }

            @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
            public final void onHunterLoadEnd(HunterLoadParams hunterLoadParams) {
                IHunterAbility.DefaultImpls.onHunterLoadEnd(this, hunterLoadParams);
            }

            @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
            public final void onHunterLoadStart(HunterLoadParams hunterLoadParams) {
                IHunterAbility.DefaultImpls.onHunterLoadStart(this, hunterLoadParams);
            }

            @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
            @Deprecated(message = "废弃，不建议使用")
            public final void onHunterProcessContextProviderFactory(ContextProviderFactory contextProviderFactory) {
                IHunterAbility.DefaultImpls.onHunterProcessContextProviderFactory(this, contextProviderFactory);
            }

            @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
            public final void onHunterProcessEnd(HunterProcessParams hunterProcessParams) {
                IHunterAbility.DefaultImpls.onHunterProcessEnd(this, hunterProcessParams);
            }

            @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
            public final void onHunterProcessStart(HunterProcessParams hunterProcessParams) {
                IHunterAbility.DefaultImpls.onHunterProcessStart(this, hunterProcessParams);
            }

            @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
            public final void onHunterProcessTemplateData(LynxInitDataWrapper lynxInitDataWrapper) {
                IHunterAbility.DefaultImpls.onHunterProcessTemplateData(this, lynxInitDataWrapper);
            }

            @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
            public final void onHunterProcessUri(IHunterUri iHunterUri) {
                IHunterAbility.DefaultImpls.onHunterProcessUri(this, iHunterUri);
            }

            @Override // com.bytedance.ies.hunter.ability.IHunterAbility
            public final void processRawSchema(IHunterUri iHunterUri) {
                IHunterAbility.DefaultImpls.processRawSchema(this, iHunterUri);
            }

            @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
            @Deprecated(message = "废弃，不建议使用")
            public final void LLIZ(Bundle bundle) {
                Intrinsics.checkNotNullParameter(bundle, "bundle");
            }

            @Override // com.bytedance.ies.hunter.ability.IHunterAbility
            public final boolean matchRules(HunterContext hunterContext) {
                return IHunterAbility.DefaultImpls.matchRules(this, hunterContext);
            }

            @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
            public final void onLoadSuccess(String str2) {
                IHunterAbility.DefaultImpls.onLoadSuccess(this, str2);
                C1802810wuC.LIZIZ(new ARunnableS56S1100000_50(view, str, 1));
            }
        });
    }

    public ARunnableS2S1500000_33(Uri uri, HunterContainerView hunterContainerView, HunterCachePool hunterCachePool, HunterDynamicData hunterDynamicData, Integer num, String str, int i) {
        this.$t = i;
        if (i != 0) {
            this.l1 = uri;
            this.l2 = num;
            this.l3 = hunterCachePool;
            this.s0 = str;
            this.l4 = hunterContainerView;
            this.l5 = hunterDynamicData;
            return;
        }
        this.l1 = hunterContainerView;
        this.l2 = uri;
        this.l3 = hunterDynamicData;
        this.l4 = num;
        this.l5 = hunterCachePool;
        this.s0 = str;
    }
}
