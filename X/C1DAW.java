package X;

import Y.ACListenerS42S0100000_4;
import android.view.View;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.privacy.permissionpanel.PermissionDialogExitWay;
import com.ss.android.ugc.aweme.privacy.permissionpanel.PermissionPanelParams;
import com.ss.android.ugc.aweme.privacy.permissionpanel.items.interceptor.IItemClickInterceptor;
import com.ss.android.ugc.aweme.privacy.permissionpanel.viewmodel.DontSharePermissionViewModel;
import com.ss.android.ugc.aweme.privacy.permissionpanel.viewmodel.PartSeePermissionViewModel;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.ALambdaS932S0100000_48;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DAW, reason: invalid class name */
/* loaded from: classes44.dex */
public abstract class C1DAW implements InterfaceC2255711DAo, InterfaceC2255831DBa {
    public final PermissionPanelParams LIZ;
    public final C1DAR LIZIZ;
    public View LIZJ;
    public final Lazy LIZLLL;
    public final Lazy LJ;
    public final Lazy LJFF;
    public List<IItemClickInterceptor> LJI;

    public abstract C1DAJ LJIIIIZZ();

    public void LJIIJ(LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
    }

    @Override // X.C0WTE
    public void onCreate() {
    }

    @Override // X.C0WTE
    public final void onDestroyView() {
    }

    @Override // X.C0WTE
    public final void onStart() {
    }

    @Override // X.C0WTE
    public final void onStop() {
    }

    public final DontSharePermissionViewModel LJ() {
        return (DontSharePermissionViewModel) this.LJFF.getValue();
    }

    public final C1300700jqL LJI() {
        return (C1300700jqL) this.LIZLLL.getValue();
    }

    public final PartSeePermissionViewModel LJII() {
        return (PartSeePermissionViewModel) this.LJ.getValue();
    }

    public C2255821DAz LJFF() {
        Integer value;
        MutableLiveData<Integer> mutableLiveData;
        PermissionPanelParams permissionPanelParams = this.LIZ;
        C1DAR c1dar = this.LIZIZ;
        C1300700jqL c1300700jqLLJI = LJI();
        if (c1300700jqLLJI != null && (mutableLiveData = c1300700jqLLJI.a) != null) {
            value = mutableLiveData.getValue();
        } else {
            value = null;
        }
        return new C2255821DAz(permissionPanelParams, c1dar, this, value, null, 96);
    }

    public void LJIIJJI() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(getClass().getSimpleName());
        sb.append(" onItemClick");
        C23568095f.LIZ("BPIPresenter", StringBuilderCache.release(sb));
    }

    @Override // X.InterfaceC2255831DBa
    public void LIZJ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handleItemClick tempInterceptorStack-");
        sb.append(this.LJI);
        C23568095f.LIZ("BPIPresenter", StringBuilderCache.release(sb));
        if (this.LIZ.getDisablePermissionItemTypeList().contains(this.LIZIZ.LIZIZ) || LJIIIZ(LJFF())) {
            return;
        }
        LJIIJJI();
    }

    public final void LIZLLL() {
        Function0<Unit> function0;
        Function1<? super PermissionDialogExitWay, Unit> function1 = this.LIZ.getPanelContext().LIZIZ;
        if (function1 != null) {
            function1.invoke(PermissionDialogExitWay.CLICK_CONFIRM);
        }
        if (!this.LIZ.getBanDismissAfterClick() && (function0 = this.LIZ.getPanelContext().LIZ) != null) {
            function0.invoke();
        }
    }

    @Override // X.InterfaceC2255711DAo
    public final void LIZ(C1DAL view) {
        MutableLiveData<Integer> mutableLiveData;
        Intrinsics.checkNotNullParameter(view, "view");
        LJIIIIZZ().LIZ(view);
        View itemView = view.getItemView();
        this.LIZJ = itemView;
        if (itemView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(itemView, new ACListenerS42S0100000_4(this, 476));
        }
        LifecycleOwner innerLifecycleOwner = this.LIZ.getInnerLifecycleOwner();
        if (innerLifecycleOwner != null) {
            C1300700jqL c1300700jqLLJI = LJI();
            if (c1300700jqLLJI != null && (mutableLiveData = c1300700jqLLJI.a) != null) {
                mutableLiveData.observe(innerLifecycleOwner, new C2281608q3(new ALambdaS932S0100000_48(this, 346)));
            }
            LJIIJ(innerLifecycleOwner);
        }
    }

    public final boolean LJIIIZ(C2255821DAz interceptorParams) {
        Intrinsics.checkNotNullParameter(interceptorParams, "interceptorParams");
        while (!this.LJI.isEmpty()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("handlerItemInterceptor index-");
            sb.append(CollectionsKt__CollectionsKt.getLastIndex(this.LJI));
            C23568095f.LIZ("BPIPresenter", StringBuilderCache.release(sb));
            List<IItemClickInterceptor> list = this.LJI;
            IItemClickInterceptor iItemClickInterceptorRemove = list.remove(CollectionsKt__CollectionsKt.getLastIndex(list));
            if (iItemClickInterceptorRemove.LIZ(interceptorParams)) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("handlerItemInterceptor ");
                sb2.append(iItemClickInterceptorRemove.getClass().getSimpleName());
                sb2.append(" isMeetCondition");
                C23568095f.LIZ("BPIPresenter", StringBuilderCache.release(sb2));
                iItemClickInterceptorRemove.LIZIZ(interceptorParams);
                return true;
            }
        }
        return false;
    }

    public C1DAW(C1DAR permissionItemParams, PermissionPanelParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(permissionItemParams, "permissionItemParams");
        this.LIZ = params;
        this.LIZIZ = permissionItemParams;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS879S0100000_48(this, 432));
        this.LJ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS879S0100000_48(this, 433));
        this.LJFF = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS879S0100000_48(this, 431));
        this.LJI = new ArrayList();
    }
}
