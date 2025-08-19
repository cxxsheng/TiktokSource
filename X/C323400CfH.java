package X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.ec.core.hybrid.utils.ECLiveHybridUtil;
import com.bytedance.android.ec.core.utils.EventBusWrapper;
import com.bytedance.android.ec.core.utils.ProductPoiInfoHelper;
import com.bytedance.android.shopping.anchorv4.dto.base.Action;
import com.bytedance.android.shopping.anchorv4.log.VisibleLogManager;
import com.bytedance.android.shopping.anchorv4.tracker.AnchorV4TrackerImpl;
import com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM;
import com.bytedance.android.shopping.anchorv4.voavhs.base.extensions.ExtensionsKt;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CfH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C323400CfH extends C0D60<C0CWM> implements InterfaceC327120ClH, InterfaceC319430CXi {
    public final ViewGroup b;
    public final VisibleLogManager c;
    public final Context d;
    public final AnchorV4VM e;
    public C0CWM f;
    public final Lazy g;
    public boolean h;

    @Override // X.InterfaceC319430CXi
    public final void G(Action action, Object obj) {
    }

    @Override // X.InterfaceC319430CXi
    public final Function0<Unit> I(Action action) {
        return null;
    }

    @Override // X.C0D60, com.bytedance.jedi.ext.adapter.JediSimpleViewHolder, com.bytedance.jedi.ext.adapter.JediViewHolder, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.InterfaceC327120ClH
    public final void onVisible() {
    }

    @Override // X.InterfaceC327120ClH
    public final View LJJIIZ() {
        View itemView = this.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        return itemView;
    }

    @Override // X.InterfaceC327120ClH
    public final int c0() {
        return C357840Dtj.LIZIZ(60);
    }

    @Override // com.bytedance.jedi.ext.adapter.JediViewHolder
    public final void onDestroy() {
        ProductPoiInfoHelper productPoiInfoHelper = ProductPoiInfoHelper.INSTANCE;
        ECLiveHybridUtil.unregisterJsEventSubscriber("updateSelectedShop", productPoiInfoHelper.getJsEventSubscriber());
        productPoiInfoHelper.clearSelectedData();
        EventBusWrapper.unregister(this);
        super.onDestroy();
    }

    @Override // com.bytedance.jedi.ext.adapter.JediViewHolder
    public final void onResume() {
        super.onResume();
        if (this.h) {
            ECLiveHybridUtil.registerJsEventSubscriber("updateSelectedShop", ProductPoiInfoHelper.INSTANCE.getJsEventSubscriber());
            EventBusWrapper.register(this);
            this.h = false;
        }
    }

    @Override // X.InterfaceC327120ClH
    public final void onScan() {
        View view = this.itemView;
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.bytedance.android.shopping.anchorv4.voavhs.car.AnchorV4CarAddressView");
        C323410CfI c323410CfI = (C323410CfI) view;
        c323410CfI.getClass();
        C326810Ckm c326810Ckm = C326810Ckm.LIZ;
        AnchorV4VM anchorV4VM = c323410CfI.h;
        c326810Ckm.getClass();
        AnchorV4TrackerImpl anchorV4TrackerImplLIZIZ = C326810Ckm.LIZIZ(anchorV4VM);
        if (anchorV4TrackerImplLIZIZ != null && C0D1R.LIZ(c323410CfI)) {
            anchorV4TrackerImplLIZIZ.LIZ("show_offline_store_entrance", false, "", false, null);
        }
    }

    @Override // com.bytedance.jedi.ext.adapter.JediSimpleViewHolder
    public final void onBind(Object obj) {
        C323410CfI c323410CfI;
        C0CWM item = (C0CWM) obj;
        Intrinsics.checkNotNullParameter(item, "item");
        this.f = item;
        VisibleLogManager.LIZ(this.c, this, item);
        View view = this.itemView;
        if ((view instanceof C323410CfI) && (c323410CfI = (C323410CfI) view) != null) {
            c323410CfI.LIZIZ(item.b, this.e, false);
        }
        View view2 = this.itemView;
        Intrinsics.checkNotNull(view2, "null cannot be cast to non-null type android.view.ViewGroup");
        ExtensionsKt.LJ((ViewGroup) view2, this);
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x0183  */
    @org.greenrobot.eventbus.Subscribe(threadMode = org.greenrobot.eventbus.ThreadMode.MAIN)
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onPoiInfoUpdated(com.bytedance.android.ec.model.event.RefreshSelectedPoiInfoEvent r40) {
        /*
            Method dump skipped, instructions count: 546
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C323400CfH.onPoiInfoUpdated(com.bytedance.android.ec.model.event.RefreshSelectedPoiInfoEvent):void");
    }

    @Override // X.InterfaceC319430CXi
    public final void h0(View view, Action action, Object obj) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(action, "action");
        ((C323390CfG) this.g.getValue()).h0(view, action, obj);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C323400CfH(ViewGroup viewGroup, VisibleLogManager logManager, FragmentActivity context, AnchorV4VM viewModel) {
        super(new C323410CfI(viewGroup.getContext()), true);
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        Intrinsics.checkNotNullParameter(logManager, "logManager");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.b = viewGroup;
        this.c = logManager;
        this.d = context;
        this.e = viewModel;
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 427));
        this.h = true;
    }
}
