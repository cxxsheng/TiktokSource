package com.bytedance.android.livesdk.chatroom.widget.landscape;

import X.C1625106Hu;
import X.C1634230sWI;
import X.InterfaceC1162204Zt;
import X.InterfaceC918970Zue;
import Y.AConsumerS91S0100000_3;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.event.VrLandscapeEnterImmersedMode;
import com.bytedance.android.livesdk.chatroom.utils.VrUtils;
import com.bytedance.android.livesdk.chatroom.widget.RoomRecyclableWidget;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.utils.landscape.LandscapeNewStyleUtils;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.android.ugc.aweme.R;
import io.reactivex.android.schedulers.AndroidSchedulers;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class LandscapeMaskWidget extends RoomRecyclableWidget {
    public View a;
    public View b;

    @Override // com.bytedance.android.livesdk.chatroom.widget.RoomRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        if (!LandscapeNewStyleUtils.LIZIZ() && !LandscapeNewStyleUtils.isNewLandscapeInMedia(this.dataCenter)) {
            return R.layout.__res_0x7f0d3dcd;
        }
        return R.layout.__res_0x7f0d3dce;
    }

    public final void onEvent(VrLandscapeEnterImmersedMode vrLandscapeEnterImmersedMode) {
        View view;
        int i = 0;
        if (!VrUtils.LJIILL() && (view = this.contentView) != null) {
            view.setVisibility(0);
        }
        if (!VrUtils.LJIILLIIL(this.dataCenter, false)) {
            View view2 = this.contentView;
            if (view2 != null) {
                view2.setVisibility(0);
                return;
            }
            return;
        }
        View view3 = this.contentView;
        if (view3 != null) {
            if (vrLandscapeEnterImmersedMode != null && vrLandscapeEnterImmersedMode.isHide()) {
                i = 8;
            }
            view3.setVisibility(i);
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
        View viewFindViewById = findViewById(R.id.z2u);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.a = viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.n7x);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.b = viewFindViewById2;
        View view = this.contentView;
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.view.ViewGroup");
        ((ViewGroup) view).setClipToPadding(false);
        View view2 = this.contentView;
        Intrinsics.checkNotNull(view2, "null cannot be cast to non-null type android.view.ViewGroup");
        ((ViewGroup) view2).setClipChildren(false);
    }

    public final void onEvent(C1625106Hu c1625106Hu) {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtJn1;
        RoomContext dataContext = getDataContext();
        int i = 0;
        if (dataContext != null && (interfaceC1162204ZtJn1 = dataContext.Jn1()) != null && interfaceC1162204ZtJn1.getValue().booleanValue()) {
            i = 1;
        }
        UIUtils.updateLayoutMargin(this.contentView, (-c1625106Hu.LIZJ) - i, -3, -c1625106Hu.LIZLLL, -3);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        InterfaceC1162204Zt<C1625106Hu> interfaceC1162204ZtUl1;
        View view = this.a;
        View view2 = null;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("topMaskView");
            view = null;
        }
        view.setTranslationY(0.0f);
        View view3 = this.b;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bottomMaskView");
            view3 = null;
        }
        view3.setTranslationY(0.0f);
        DataCenter dataCenter = this.dataCenter;
        Intrinsics.checkNotNullExpressionValue(dataCenter, "dataCenter");
        if (DataCenterExtensionsKt.room(dataCenter).isMediaRoom()) {
            View view4 = this.b;
            if (view4 != null) {
                view2 = view4;
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("bottomMaskView");
            }
            view2.setVisibility(8);
        } else {
            View view5 = this.b;
            if (view5 != null) {
                view2 = view5;
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("bottomMaskView");
            }
            view2.setVisibility(0);
        }
        RoomContext dataContext = getDataContext();
        if (dataContext != null && (interfaceC1162204ZtUl1 = dataContext.Ul1()) != null) {
            onEvent(interfaceC1162204ZtUl1.getValue());
            ((InterfaceC918970Zue) interfaceC1162204ZtUl1.onValueChanged().observeOn(AndroidSchedulers.mainThread()).as(autoDispose())).LIZ(new AConsumerS91S0100000_3((Function1) new LandscapeMaskWidget$onLoad$1$1(this), 466));
        }
        if (VrUtils.LJIILLIIL(this.dataCenter, false)) {
            ((InterfaceC918970Zue) RxBus.LIZJ().LIZIZ(VrLandscapeEnterImmersedMode.class).observeOn(AndroidSchedulers.mainThread()).as(C1634230sWI.LJFF(this))).LIZ(new AConsumerS91S0100000_3(this, 465));
        }
        if (VrUtils.LJIILL() && VrUtils.LJIILLIIL(this.dataCenter, false)) {
            View view6 = this.contentView;
            if (view6 != null) {
                view6.setVisibility(8);
                return;
            }
            return;
        }
        View view7 = this.contentView;
        if (view7 == null) {
            return;
        }
        view7.setVisibility(0);
    }
}
