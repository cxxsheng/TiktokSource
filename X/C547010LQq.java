package X;

import android.net.Uri;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.creativex.mediaimport.repository.api.BuiltInMaterialType;
import com.bytedance.creativex.mediaimport.view.internal.MaterialSelectedState;
import com.bytedance.creativex.mediaimport.view.internal.base.BaseMaterialSelectorViewModel;
import com.bytedance.creativex.mediaimport.view.internal.validator.MediaDimensionUpdatePreSelectValidator$preCheck$2;
import java.util.ArrayList;
import java.util.List;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;

/* renamed from: X.0LQq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public class C547010LQq extends BaseMaterialSelectorViewModel<InterfaceC568000M9j> {
    public final /* synthetic */ C0LWV q;
    public final boolean r;

    @Override // com.bytedance.creativex.mediaimport.view.internal.base.BaseMaterialSelectorViewModel, com.ss.android.ugc.tools.view.base.HumbleViewModel, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.creativex.mediaimport.view.internal.base.BaseMaterialSelectorViewModel
    public final InterfaceC546920LQh<InterfaceC568000M9j> il1() {
        if (this.r) {
            return new C547020LQr();
        }
        return new C547030LQs();
    }

    @Override // com.bytedance.creativex.mediaimport.view.internal.base.BaseMaterialSelectorViewModel
    public final AbstractC547050LQu jl1() {
        if (this.r) {
            return new C547090LQy();
        }
        return new AbstractC547050LQu<InterfaceC568000M9j>() { // from class: X.0LQt
            public final /* synthetic */ C0LWV e = InterfaceC547080LQx.LLLLIL;

            @Override // X.InterfaceC547080LQx
            public String R91(Object obj) {
                InterfaceC568000M9j data = (InterfaceC568000M9j) obj;
                Intrinsics.checkNotNullParameter(data, "data");
                return this.e.R91(data);
            }

            @Override // X.InterfaceC547080LQx
            public Uri Nq0(Object obj) {
                InterfaceC568000M9j data = (InterfaceC568000M9j) obj;
                Intrinsics.checkNotNullParameter(data, "data");
                this.e.getClass();
                return data.getUri();
            }

            @Override // X.InterfaceC547080LQx
            public final String n71(Object obj) {
                InterfaceC568000M9j data = (InterfaceC568000M9j) obj;
                Intrinsics.checkNotNullParameter(data, "data");
                this.e.getClass();
                return data.getPath();
            }

            @Override // X.InterfaceC547080LQx
            public final boolean nz0(Object obj) {
                InterfaceC568000M9j data = (InterfaceC568000M9j) obj;
                Intrinsics.checkNotNullParameter(data, "data");
                this.e.getClass();
                return C0M9E.LIZLLL(data);
            }

            @Override // X.InterfaceC547080LQx
            public final C0GRD us0(Object obj) {
                InterfaceC568000M9j data = (InterfaceC568000M9j) obj;
                Intrinsics.checkNotNullParameter(data, "data");
                this.e.getClass();
                return data.getSourceType();
            }
        };
    }

    @Override // X.InterfaceC547080LQx
    public String R91(Object obj) {
        InterfaceC568000M9j data = (InterfaceC568000M9j) obj;
        Intrinsics.checkNotNullParameter(data, "data");
        return this.q.R91(data);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C547010LQq(LifecycleOwner lifecycleOwner) {
        super(lifecycleOwner);
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        this.q = InterfaceC547080LQx.LLLLIL;
        this.r = false;
        kl(new InterfaceC546900LQf<InterfaceC568000M9j>() { // from class: X.0LQv
            @Override // X.InterfaceC546900LQf
            public final boolean LIZIZ() {
                return false;
            }

            @Override // X.InterfaceC546900LQf
            public final void LIZJ() {
            }

            @Override // X.InterfaceC546900LQf
            public final boolean LIZLLL() {
                return false;
            }

            @Override // X.InterfaceC546900LQf
            public final Object LJ(InterfaceC568000M9j interfaceC568000M9j, List<? extends InterfaceC568000M9j> list, List<? extends InterfaceC568000M9j> list2, List<? extends InterfaceC568000M9j> list3, boolean z, Continuation continuation) {
                InterfaceC568000M9j interfaceC568000M9j2 = interfaceC568000M9j;
                if (interfaceC568000M9j2.getWidth() != 0 && interfaceC568000M9j2.getHeight() != 0) {
                    return Boxing.boxBoolean(true);
                }
                return BuildersKt.withContext(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), new MediaDimensionUpdatePreSelectValidator$preCheck$2(interfaceC568000M9j2, null), continuation);
            }
        });
    }

    @Override // X.InterfaceC547080LQx
    public Uri Nq0(Object obj) {
        InterfaceC568000M9j data = (InterfaceC568000M9j) obj;
        Intrinsics.checkNotNullParameter(data, "data");
        this.q.getClass();
        return data.getUri();
    }

    @Override // X.InterfaceC547080LQx
    public String n71(Object obj) {
        InterfaceC568000M9j data = (InterfaceC568000M9j) obj;
        Intrinsics.checkNotNullParameter(data, "data");
        this.q.getClass();
        return data.getPath();
    }

    @Override // X.InterfaceC547080LQx
    public final boolean nz0(Object obj) {
        InterfaceC568000M9j data = (InterfaceC568000M9j) obj;
        Intrinsics.checkNotNullParameter(data, "data");
        this.q.getClass();
        return C0M9E.LIZLLL(data);
    }

    @Override // X.InterfaceC547080LQx
    public C0GRD us0(Object obj) {
        InterfaceC568000M9j data = (InterfaceC568000M9j) obj;
        Intrinsics.checkNotNullParameter(data, "data");
        this.q.getClass();
        return data.getSourceType();
    }

    @Override // com.bytedance.creativex.mediaimport.view.internal.base.BaseMaterialSelectorViewModel
    public final MaterialSelectedState cl1(InterfaceC568000M9j data, MaterialSelectedState currentState) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(currentState, "currentState");
        if (this.r) {
            return MaterialSelectedState.SELECTED;
        }
        return currentState.toggle();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.creativex.mediaimport.view.internal.base.BaseMaterialSelectorViewModel
    public final List<InterfaceC568000M9j> Zk1(List<? extends InterfaceC568000M9j> rawList, InterfaceC546960LQl categoryType) {
        Intrinsics.checkNotNullParameter(rawList, "rawList");
        Intrinsics.checkNotNullParameter(categoryType, "categoryType");
        if (categoryType != BuiltInMaterialType.ALL) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : rawList) {
                if (Intrinsics.areEqual(((InterfaceC568000M9j) obj).getSourceType(), categoryType)) {
                    arrayList.add(obj);
                }
            }
            return arrayList;
        }
        return rawList;
    }
}
