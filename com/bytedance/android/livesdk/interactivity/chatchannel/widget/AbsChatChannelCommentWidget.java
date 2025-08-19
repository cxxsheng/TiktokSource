package com.bytedance.android.livesdk.interactivity.chatchannel.widget;

import X.C05F3;
import X.C1606980roL;
import X.C1621630sBy;
import X.InterfaceC1162204Zt;
import X.InterfaceC1575560qzf;
import X.InterfaceC1576200r0h;
import X.InterfaceC1579000r5D;
import X.InterfaceC1579180r5V;
import X.InterfaceC1702406ep;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.ViewCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.arch.mvvm.PropertyOwner;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.live.core.utils.LayoutParamExtensionsKt;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.widget.RoomRecyclableWidget;
import com.bytedance.android.livesdk.interactivity.api.chatchannel.ContainerType;
import com.bytedance.android.livesdk.interactivity.api.chatchannel.utils.ChatChannelUtils;
import com.bytedance.android.livesdk.interactivity.api.ext.DataContextExtKt;
import com.bytedance.android.livesdk.skin.SkinHelper;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.android.ugc.aweme.R;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public abstract class AbsChatChannelCommentWidget extends RoomRecyclableWidget implements InterfaceC1576200r0h {
    public View a;
    public TextView b;
    public View c;
    public ViewGroup d;
    public final int e = UtilityKotlinExtentionsKt.LJIIJ(100);
    public CompositeDisposable f;
    public InterfaceC1575560qzf g;

    public abstract void Jg();

    public abstract void Kg(boolean z);

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d3e20;
    }

    @Override // com.bytedance.android.livesdk.chatroom.widget.RoomRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        CompositeDisposable compositeDisposable = this.f;
        if (compositeDisposable != null) {
            compositeDisposable.dispose();
        }
        InterfaceC1575560qzf interfaceC1575560qzf = this.g;
        if (interfaceC1575560qzf != null) {
            interfaceC1575560qzf.LIZ(ContainerType.MultiTab);
        }
        this.g = null;
    }

    @Override // X.InterfaceC1576200r0h
    public final int z1() {
        View view = this.a;
        int iLJFF = 0;
        if (view == null) {
            return 0;
        }
        int width = view.getWidth();
        TextView textView = this.b;
        if (textView != null) {
            iLJFF = LayoutParamExtensionsKt.LJFF(textView);
        }
        return (width - iLJFF) - this.e;
    }

    public static boolean Ig() {
        Boolean boolValueOf;
        PropertyOwner<String> propertyOwnerLJIIJJI;
        String str;
        InterfaceC1579180r5V interfaceC1579180r5VLIZJ = ChatChannelUtils.LIZJ(null);
        if (interfaceC1579180r5VLIZJ != null) {
            boolValueOf = Boolean.valueOf(interfaceC1579180r5VLIZJ.LJIIZILJ());
        } else {
            boolValueOf = null;
        }
        if (!Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
            InterfaceC1579180r5V interfaceC1579180r5VLIZJ2 = ChatChannelUtils.LIZJ(null);
            if (interfaceC1579180r5VLIZJ2 != null && (propertyOwnerLJIIJJI = interfaceC1579180r5VLIZJ2.LJIIJJI()) != null && (str = propertyOwnerLJIIJJI.c) != null) {
                ToastUtil.centerToast(str);
                return false;
            }
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC1576200r0h
    public final void d8(boolean z) {
        if (z) {
            ViewGroup viewGroup = this.d;
            if (viewGroup != null) {
                UtilityKotlinExtentionsKt.LJIL(viewGroup);
            }
            View view = this.c;
            if (view != null) {
                UtilityKotlinExtentionsKt.LJIJI(view);
            }
            TextView textView = this.b;
            if (textView != null) {
                textView.setText(C1621630sBy.LJJIII(R.string.__res_0x7f11931e));
                return;
            }
            return;
        }
        ViewGroup viewGroup2 = this.d;
        if (viewGroup2 != null) {
            UtilityKotlinExtentionsKt.LJIJI(viewGroup2);
        }
        View view2 = this.c;
        if (view2 != null) {
            UtilityKotlinExtentionsKt.LJIL(view2);
        }
        TextView textView2 = this.b;
        if (textView2 == null) {
            return;
        }
        textView2.setText(C1621630sBy.LJJIII(R.string.__res_0x7f11931f));
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        TextView textView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        ViewGroup viewGroup;
        ConstraintLayout.LayoutParams layoutParams;
        View view = this.contentView;
        ViewGroup.LayoutParams layoutParams2 = null;
        if (view != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.d_t_res_0x7f0a205f);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        this.a = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View view2 = this.contentView;
        if (view2 != null) {
            textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.d_v_res_0x7f0a2061);
        } else {
            textView = null;
        }
        this.b = textView;
        View view3 = this.contentView;
        if (view3 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.d_r_res_0x7f0a205d);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = null;
        }
        this.c = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View view4 = this.contentView;
        if (view4 != null) {
            viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.liy);
        } else {
            viewGroup = null;
        }
        this.d = viewGroup;
        ViewGroup viewGroup2 = this.containerView;
        if (viewGroup2 != null) {
            layoutParams2 = viewGroup2.getLayoutParams();
        }
        if ((layoutParams2 instanceof ConstraintLayout.LayoutParams) && (layoutParams = (ConstraintLayout.LayoutParams) layoutParams2) != null) {
            layoutParams.goneLeftMargin = C1621630sBy.LIZJ(12.0f);
            layoutParams.goneRightMargin = C1621630sBy.LIZJ(12.0f);
            ViewGroup viewGroup3 = this.containerView;
            if (viewGroup3 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup3, layoutParams);
            }
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        Disposable disposableLIZ;
        InterfaceC1162204Zt<Room> room;
        this.f = new CompositeDisposable();
        View view = this.a;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, C05F3.LIZ(500L, new ALambdaS916S0100000_32(this, 585)));
        }
        View view2 = this.c;
        if (view2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, C05F3.LIZ(500L, new ALambdaS916S0100000_32(this, 586)));
        }
        Jg();
        RoomContext dataContext = getDataContext();
        Room value = null;
        if (dataContext != null && (room = dataContext.getRoom()) != null) {
            value = room.getValue();
        }
        if (SkinHelper.shouldChangeSkinNew(value, 15, true)) {
            SkinHelper.renderView(15, value, this.c);
        }
        DataCenter dataCenter = this.dataCenter;
        Intrinsics.checkNotNullExpressionValue(dataCenter, "dataCenter");
        if (SkinHelper.shouldChangeSkinNew(value, 18, DataCenterExtensionsKt.isPortrait(dataCenter, true))) {
            View view3 = this.a;
            DataCenter dataCenter2 = this.dataCenter;
            Intrinsics.checkNotNullExpressionValue(dataCenter2, "dataCenter");
            SkinHelper.renderNinePatch2View(18, value, view3, DataCenterExtensionsKt.isPortrait(dataCenter2, true));
        }
        View view4 = this.a;
        if (view4 != null) {
            view4.setFocusable(true);
        }
        View view5 = this.a;
        String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11931f);
        if (view5 != null && strLJJIII != null) {
            C1606980roL c1606980roL = new C1606980roL(view5);
            c1606980roL.b = strLJJIII;
            c1606980roL.e = "编辑框";
            ViewCompat.setAccessibilityDelegate(view5, c1606980roL);
        }
        View view6 = this.c;
        if (view6 != null) {
            view6.setFocusable(true);
        }
        LiveAccessibilityHelper.LIZIZ(this.c, "表情", true);
        InterfaceC1702406ep<InterfaceC1579000r5D> interfaceC1702406epLJIILL = ChatChannelUtils.LJIILL(getDataContext());
        if (interfaceC1702406epLJIILL != null && (disposableLIZ = DataContextExtKt.LIZ(interfaceC1702406epLJIILL, new ALambdaS916S0100000_32(this, 587))) != null) {
            RxUtilKt.LIZIZ(disposableLIZ, this.f);
        }
    }
}
