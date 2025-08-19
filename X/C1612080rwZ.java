package X;

import Y.AConsumerS119S0100000_32;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.utils.DataCenterMiddlewareExKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.room.IMiddlewareRoomService;
import com.bytedance.android.live.room.navi.userinfo_p.UserInfoContextExtKt;
import com.bytedance.android.live.room.navi.userinfo_p.flipper.business.holder.CommonTabHolder;
import com.bytedance.android.live.room.navi.userinfo_p.viewmodel.ElementMiddleVM;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.widget.EnterpriseVerifyTagHelper;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.android.ugc.aweme.R;
import io.reactivex.disposables.Disposable;
import io.reactivex.disposables.Disposables;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;

/* renamed from: X.0rwZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1612080rwZ extends CommonTabHolder {
    public static final int k = C1621630sBy.LIZJ(32.0f);
    public TextView h;
    public HSImageView i;
    public ViewGroup.MarginLayoutParams j;

    @Override // com.bytedance.android.live.room.navi.userinfo_p.flipper.business.holder.CommonTabHolder
    public final void LJIIIZ(C1613010ry4 c1613010ry4) {
    }

    @Override // com.bytedance.android.live.room.navi.userinfo_p.flipper.business.holder.CommonTabHolder, X.InterfaceC1613920rzX
    public final InterfaceC1613910rzW LJFF() {
        return new InterfaceC1613910rzW() { // from class: X.0rxB
            public static final Disposable b;

            @Override // X.InterfaceC1613910rzW
            public final int LIZ() {
                return 0;
            }

            @Override // X.InterfaceC1613910rzW
            public final boolean LIZIZ(InterfaceC1612980ry1 callback) {
                Intrinsics.checkNotNullParameter(callback, "callback");
                return false;
            }

            @Override // X.InterfaceC1613910rzW
            public final boolean LIZJ(InterfaceC1612980ry1 callback) {
                Intrinsics.checkNotNullParameter(callback, "callback");
                return false;
            }

            @Override // X.InterfaceC1613910rzW
            public final void LIZLLL() {
            }

            @Override // X.InterfaceC1613910rzW
            public final boolean LJ(InterfaceC1612980ry1 callback) {
                Intrinsics.checkNotNullParameter(callback, "callback");
                return false;
            }

            @Override // X.InterfaceC1613910rzW
            public final Disposable execute() {
                return b;
            }

            static {
                Disposable disposableEmpty = Disposables.empty();
                Intrinsics.checkNotNullExpressionValue(disposableEmpty, "empty(...)");
                b = disposableEmpty;
            }
        };
    }

    @Override // com.bytedance.android.live.room.navi.userinfo_p.flipper.business.holder.CommonTabHolder, X.InterfaceC1613920rzX
    public final C1613940rzZ LIZ() {
        return new C1613940rzZ();
    }

    @Override // com.bytedance.android.live.room.navi.userinfo_p.flipper.business.holder.CommonTabHolder
    public final void LJIIL() {
        ElementMiddleVM elementMiddleVMNg0;
        LJIIZILJ();
        InterfaceC1612480rxD interfaceC1612480rxDLIZ = C1612450rxA.LIZ();
        if (interfaceC1612480rxDLIZ != null && (elementMiddleVMNg0 = interfaceC1612480rxDLIZ.ng0()) != null) {
            C951570alE c951570alE = elementMiddleVMNg0.l;
            KProperty<?>[] kPropertyArr = ElementMiddleVM.n;
            LJIIIIZZ(UserInfoContextExtKt.LIZIZ((InterfaceC1162704Zy) c951570alE.LIZ(elementMiddleVMNg0, kPropertyArr[10]), new ALambdaS916S0100000_32(this, 104)));
            Disposable disposableSubscribe = RxUtilKt.LJ(((InterfaceC1616790s4A) elementMiddleVMNg0.f6170m.LIZ(elementMiddleVMNg0, kPropertyArr[11])).onEvent()).subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 105), 86));
            Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
            LJIIIIZZ(disposableSubscribe);
        }
    }

    @Override // com.bytedance.android.live.room.navi.userinfo_p.flipper.business.holder.CommonTabHolder
    public final void LJIILJJIL() {
        TextView textView;
        ViewGroup.LayoutParams layoutParams;
        super.LJIILJJIL();
        ViewGroup.MarginLayoutParams marginLayoutParams = this.j;
        if (marginLayoutParams != null) {
            TextView textView2 = this.h;
            if (textView2 != null && (layoutParams = textView2.getLayoutParams()) != null) {
                layoutParams.height = marginLayoutParams.height;
            }
            UIUtils.updateLayoutMargin(this.c, marginLayoutParams.leftMargin, marginLayoutParams.topMargin, marginLayoutParams.rightMargin, marginLayoutParams.bottomMargin);
        }
        if (this.h != null && LJIILLIIL() && C1408290mds.LIZ.getValue().booleanValue() && (textView = this.h) != null) {
            textView.setIncludeFontPadding(false);
        }
        UIUtils.setViewVisibility(this.i, 8);
    }

    public final boolean LJIILLIIL() {
        if (DataCenterMiddlewareExKt.isMiddlewareBroadcastVideo(this.b) || DataCenterMiddlewareExKt.LIZIZ(this.b) || DataCenterMiddlewareExKt.isMiddlewareBroadcastAudio(this.b) || DataCenterMiddlewareExKt.LIZ(this.b)) {
            return false;
        }
        if (!((IMiddlewareRoomService) ServiceManager.LJIIJ(IMiddlewareRoomService.class)).isNewFeedStyle(this.b) && !((IMiddlewareRoomService) ServiceManager.LJIIJ(IMiddlewareRoomService.class)).isNewStyleForTTLite(this.b)) {
            return false;
        }
        return true;
    }

    public final void LJIIZILJ() {
        IBaseUser owner;
        C1612190rwk c1612190rwkZG0;
        IRoom iRoom = this.a;
        if (iRoom != null && (owner = iRoom.getOwner()) != null) {
            InterfaceC1612480rxD interfaceC1612480rxDLIZ = C1612450rxA.LIZ();
            if (interfaceC1612480rxDLIZ != null && (c1612190rwkZG0 = interfaceC1612480rxDLIZ.zG0()) != null) {
                C1612190rwk.Zk1(c1612190rwkZG0, owner.getRemarkNameOrRealNickName(), null, 2);
            }
            if (C1408290mds.LIZ.getValue().booleanValue()) {
                String remarkNameOrNickname = owner.getRemarkNameOrNickname();
                TextView textView = this.h;
                if (textView != null) {
                    textView.setText(remarkNameOrNickname);
                    if (LJIILLIIL() && !textView.getIncludeFontPadding()) {
                        boolean z = false;
                        textView.measure(0, 0);
                        if (textView.getMeasuredHeight() > C1621630sBy.LIZJ(18.0f)) {
                            z = true;
                        }
                        textView.setIncludeFontPadding(z);
                        return;
                    }
                    return;
                }
                return;
            }
            TextView textView2 = this.h;
            if (textView2 == null) {
                return;
            }
            textView2.setText(owner.getRemarkNameOrNickname());
        }
    }

    @Override // com.bytedance.android.live.room.navi.userinfo_p.flipper.business.holder.CommonTabHolder
    public final void LJIIJ() {
        TextView textView;
        View view = null;
        if (LJIILLIIL() && EnterpriseVerifyTagHelper.INSTANCE.showTag()) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.c, R.id.user_name);
            if (!(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof View)) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
            }
            UIUtils.setViewVisibility(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, 8);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.c, R.id._32q_res_0x7f0ac2e3);
            if (!(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 instanceof View)) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = null;
            }
            UIUtils.setViewVisibility(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, 0);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.c, R.id._32m_res_0x7f0ac2df);
            if (!(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 instanceof TextView)) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = null;
            }
            this.h = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.c, R.id._33e_res_0x7f0ac2ff);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 instanceof HSImageView) {
                view = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
            }
            this.i = (HSImageView) view;
        } else {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.c, R.id.user_name);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 instanceof TextView) {
                view = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
            }
            this.h = (TextView) view;
        }
        if (UIUtils.getScreenWidth(this.c.getContext()) < 500 && (textView = this.h) != null) {
            textView.setMaxWidth(100);
        }
        if (EnterpriseVerifyTagHelper.INSTANCE.showTag()) {
            int iLIZJ = C1621630sBy.LIZJ(26.0f);
            TextView textView2 = this.h;
            if (textView2 != null) {
                textView2.setMinWidth(iLIZJ);
            }
        } else {
            int i = k;
            TextView textView3 = this.h;
            if (textView3 != null) {
                textView3.setMinWidth(i);
            }
        }
        UIUtils.setViewVisibility(this.h, 0);
    }

    @Override // com.bytedance.android.live.room.navi.userinfo_p.flipper.business.holder.CommonTabHolder
    public final void LJIILIIL(IRoom iRoom) {
        IBaseUser owner;
        this.a = iRoom;
        if (iRoom != null && (owner = iRoom.getOwner()) != null) {
            EnterpriseVerifyTagHelper.INSTANCE.handleVerifyTag(this.i, owner);
        }
        LJIIZILJ();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1612080rwZ(IRoom iRoom, DataCenter dataCenter, View itemView) {
        super(dataCenter, itemView, iRoom);
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
    }
}
