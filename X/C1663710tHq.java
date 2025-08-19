package X;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.horizon.adapter.BaseHorizonHolderDsl;
import com.bytedance.android.horizon.adapter.HorizonPagerAdapter;
import com.bytedance.android.horizon.adapter.IHorizonProvider;
import com.bytedance.android.horizon.base.model.HorizonParams;
import com.bytedance.android.horizon.base.model.HorizonStruct;
import com.bytedance.android.horizon.vm.HorizonVHOwner;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tHq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1663710tHq extends AbstractC1663720tHr<C1663630tHi> {
    public Function3<? super Integer, ? super ViewGroup, ? super Boolean, ? extends View> LIZIZ;
    public final C1663730tHs LIZJ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1663710tHq(final C1663730tHs dsl) {
        new IHorizonProvider<VH>(dsl) { // from class: X.0tHr
            public final BaseHorizonHolderDsl<VH> LIZ;

            {
                Intrinsics.checkNotNullParameter(dsl, "dsl");
                this.LIZ = dsl;
                dsl.LIZ();
            }

            @Override // com.bytedance.android.horizon.adapter.IHorizonProvider
            public final void LIZ(VH holder) {
                Intrinsics.checkNotNullParameter(holder, "holder");
                this.LIZ.LJFF.invoke(holder);
                InterfaceC1660870tDG interfaceC1660870tDG = holder.h;
                if (interfaceC1660870tDG instanceof InterfaceC1663610tHg) {
                    ((InterfaceC1660690tCy) interfaceC1660870tDG).onViewHolderSelected(holder.f);
                }
            }

            @Override // X.InterfaceC1664070tIQ
            public final InterfaceC1660870tDG LIZIZ(C1662890tGW vhContext) {
                InterfaceC1660870tDG interfaceC1660870tDGInvoke;
                Intrinsics.checkNotNullParameter(vhContext, "vhContext");
                Function1<? super C1662890tGW, ? extends InterfaceC1660870tDG> function1 = this.LIZ.LIZJ;
                if (function1 == null || (interfaceC1660870tDGInvoke = function1.invoke(vhContext)) == null) {
                    return new C1662350tFe(vhContext);
                }
                return interfaceC1660870tDGInvoke;
            }

            @Override // com.bytedance.android.horizon.adapter.IHorizonProvider
            public final void LJIIIIZZ(VH holder) {
                Intrinsics.checkNotNullParameter(holder, "holder");
                this.LIZ.LJI.invoke(holder);
                InterfaceC1660870tDG interfaceC1660870tDG = holder.h;
                if (interfaceC1660870tDG instanceof InterfaceC1663610tHg) {
                    ((InterfaceC1660690tCy) interfaceC1660870tDG).onViewHolderUnSelected();
                }
            }

            @Override // com.bytedance.android.horizon.adapter.IHorizonProvider
            public final String LJIILIIL(VH holder) {
                Intrinsics.checkNotNullParameter(holder, "holder");
                Function1<? super HorizonPagerAdapter.Holder, String> function1 = this.LIZ.LJIIJ;
                if (function1 != null) {
                    return function1.invoke(holder);
                }
                return null;
            }

            @Override // X.InterfaceC1664060tIP
            public final AbstractC1663820tI1 LIZLLL(HorizonStruct item, HorizonParams params) {
                Intrinsics.checkNotNullParameter(item, "item");
                Intrinsics.checkNotNullParameter(params, "params");
                Function2<? super HorizonStruct, ? super HorizonParams, ? extends AbstractC1663820tI1> function2 = this.LIZ.LIZIZ;
                if (function2 != null) {
                    return function2.invoke(item, params);
                }
                return null;
            }

            @Override // com.bytedance.android.horizon.adapter.IHorizonProvider
            public final void LJIIJ(VH holder, boolean z) {
                Intrinsics.checkNotNullParameter(holder, "holder");
                this.LIZ.LJ.invoke(holder, Boolean.valueOf(z));
                InterfaceC1660870tDG interfaceC1660870tDG = holder.h;
                if (interfaceC1660870tDG instanceof InterfaceC1663610tHg) {
                    ((InterfaceC1663700tHp) interfaceC1660870tDG).LIZLLL(z);
                }
            }

            @Override // com.bytedance.android.horizon.adapter.IHorizonProvider
            public final void LJIIJJI(VH holder, int i) {
                Intrinsics.checkNotNullParameter(holder, "holder");
                this.LIZ.LJII.invoke(holder, Integer.valueOf(i));
                InterfaceC1660870tDG interfaceC1660870tDG = holder.h;
                if (interfaceC1660870tDG instanceof InterfaceC1663610tHg) {
                    ((InterfaceC1663610tHg) interfaceC1660870tDG).onPageScrollStateChanged(i);
                }
            }

            @Override // com.bytedance.android.horizon.adapter.IHorizonProvider
            public final void LJIILL(VH holder, int i) {
                Intrinsics.checkNotNullParameter(holder, "holder");
                this.LIZ.LJIIIZ.invoke(holder, Integer.valueOf(i));
                InterfaceC1660870tDG interfaceC1660870tDG = holder.h;
                if (interfaceC1660870tDG instanceof InterfaceC1663610tHg) {
                    ((InterfaceC1663610tHg) interfaceC1660870tDG).onPageSelected(i);
                }
            }

            @Override // X.InterfaceC1664060tIP
            public final boolean LIZJ(HorizonStruct item, int i, HorizonParams params) {
                Intrinsics.checkNotNullParameter(item, "item");
                Intrinsics.checkNotNullParameter(params, "params");
                return this.LIZ.LIZ.invoke(item, Integer.valueOf(i), params).booleanValue();
            }

            @Override // com.bytedance.android.horizon.adapter.IHorizonProvider
            public final void LJIIIZ(VH holder, HorizonStruct data, HorizonParams params) {
                Intrinsics.checkNotNullParameter(holder, "holder");
                Intrinsics.checkNotNullParameter(data, "data");
                Intrinsics.checkNotNullParameter(params, "params");
                this.LIZ.LIZLLL.invoke(holder, data, params);
                InterfaceC1660870tDG interfaceC1660870tDG = holder.h;
                if (interfaceC1660870tDG instanceof InterfaceC1663610tHg) {
                    ((InterfaceC1663700tHp) interfaceC1660870tDG).LIZIZ(data, holder.f);
                }
            }

            @Override // com.bytedance.android.horizon.adapter.IHorizonProvider
            public final void LJIILJJIL(VH holder, int i, float f, int i2) {
                Intrinsics.checkNotNullParameter(holder, "holder");
                this.LIZ.LJIIIIZZ.invoke(holder, Integer.valueOf(i), Float.valueOf(f), Integer.valueOf(i2));
                InterfaceC1660870tDG interfaceC1660870tDG = holder.h;
                if (interfaceC1660870tDG instanceof InterfaceC1663610tHg) {
                    ((InterfaceC1663610tHg) interfaceC1660870tDG).onPageScrolled(i, f, i2);
                }
            }
        };
        Intrinsics.checkNotNullParameter(dsl, "dsl");
        this.LIZJ = dsl;
    }

    @Override // com.bytedance.android.horizon.adapter.IHorizonProvider
    public final HorizonPagerAdapter.Holder LJIIL(ViewGroup parent, HorizonParams params) throws Throwable {
        View itemView;
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(params, "params");
        Function3<? super Integer, ? super ViewGroup, ? super Boolean, ? extends View> function3 = this.LIZIZ;
        if (function3 == null || (itemView = function3.invoke(Integer.valueOf(this.LIZJ.LJIIL), parent, Boolean.FALSE)) == null) {
            itemView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), this.LIZJ.LJIIL, parent, false);
        }
        InterfaceC1660220tCD interfaceC1660220tCDLIZLLL = params.LIZLLL();
        HorizonVHOwner horizonVHOwner = new HorizonVHOwner(interfaceC1660220tCDLIZLLL);
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        C1663630tHi c1663630tHi = new C1663630tHi(new C1662890tGW(itemView, interfaceC1660220tCDLIZLLL, params, horizonVHOwner));
        Function1<? super C1663630tHi, Unit> function1 = this.LIZJ.LJIIJJI;
        Intrinsics.checkNotNull(function1);
        function1.invoke(c1663630tHi);
        return c1663630tHi;
    }
}
