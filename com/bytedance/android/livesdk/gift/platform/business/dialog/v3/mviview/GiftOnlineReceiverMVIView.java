package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.mviview;

import X.C1486800ogV;
import X.C1621630sBy;
import X.C1641050shI;
import X.C1646450sq0;
import X.C1652500szl;
import X.C1654580t37;
import X.C17AI;
import X.C17MJ;
import X.C17NE;
import X.C21108817cJ;
import X.C21108917cK;
import X.C21109117cM;
import X.C21111217ch;
import X.InterfaceC1479650oUy;
import X.InterfaceC210086172z;
import X.InterfaceC21118517ds;
import Y.ACListenerS43S0100000_6;
import Y.AConsumerS125S0100000_38;
import android.app.Activity;
import android.content.Context;
import android.graphics.Point;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.anya.MVIState;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.core.utils.ImageUtil;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.android.livesdk.chatroom.utils.LiveImageUtils;
import com.bytedance.android.livesdk.gift.framework.base.BaseGiftMVIViewChildNode;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.repo.receiver.GiftReceiverSwitchHelper;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftAction;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftReceiverStateMachineState;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftReceiverViewState;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.ReceiverUIType;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.ShowReceiverDialog;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.UpdateReceiverInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS298S0000000_2;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.AFLambdaS458S0000000_43;
import kotlin.jvm.internal.ALambdaS563S0200000_38;
import kotlin.jvm.internal.ALambdaS837S0100000_6;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.ALambdaS927S0100000_43;
import kotlin.jvm.internal.ALambdaS969S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class GiftOnlineReceiverMVIView extends BaseGiftMVIViewChildNode<GiftReceiverViewState, GiftReceiverStateMachineState, GiftAction> {
    public final ImageView LJIIL;
    public final TextView LJIILIIL;
    public C17MJ LJIILJJIL;
    public final ViewGroup LJIILL;
    public final View LJIILLIIL;
    public final Lazy LJIIZILJ;
    public final View LJIJ;
    public final View LJIJI;
    public final View LJIJJ;
    public final Lazy LJIJJLI;
    public final Lazy LJIL;

    @Override // com.bytedance.android.anya.BaseMVIView
    public final void LJIIIIZZ() {
    }

    @Override // com.bytedance.android.anya.BaseMVIView
    public final void LJI() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LJIIZILJ(), new ACListenerS43S0100000_6(this, 247));
    }

    @Override // com.bytedance.android.livesdk.gift.framework.base.BaseGiftMVIViewChildNode
    public final int LJIJ() {
        if (GiftReceiverSwitchHelper.LIZ()) {
            return R.layout.__res_0x7f0d3aad;
        }
        return R.layout.__res_0x7f0d3aae;
    }

    public final RecyclerView LJIJJ() {
        Object value = this.LJIIZILJ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (RecyclerView) value;
    }

    public final int LJIJI() {
        if (C1646450sq0.LJIIIZ().LIZJ()) {
            return C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070bf8);
        }
        int[] iArr = new int[2];
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(this.LJIIIIZZ, iArr);
        Point point = new Point();
        Context context = this.LJII;
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
        ((Activity) context).getWindowManager().getDefaultDisplay().getSize(point);
        return (int) C1621630sBy.LJJIJ((point.y - iArr[1]) - this.LJIIIIZZ.getHeight());
    }

    @Override // X.InterfaceC21107417c5
    public final void LIZ(C21108917cK<GiftReceiverViewState> c21108917cK) {
        Intrinsics.checkNotNullParameter(c21108917cK, "<this>");
        AFLambdaS458S0000000_43 aFLambdaS458S0000000_43 = AFLambdaS458S0000000_43.get$arr$(48);
        ((ArrayList) c21108917cK.LIZ).add(new C21108817cJ(this, aFLambdaS458S0000000_43));
    }

    @Override // com.bytedance.android.anya.BaseMVIView
    public final void LJIIJ(C21109117cM<GiftReceiverStateMachineState, GiftAction> c21109117cM) {
        Intrinsics.checkNotNullParameter(c21109117cM, "<this>");
        c21109117cM.LIZ(AFLambdaS458S0000000_43.get$arr$(49), new ALambdaS969S0100000_32(this, 31), LJIJJ(), new ALambdaS927S0100000_43(this, 13));
    }

    @Override // com.bytedance.android.anya.BaseMVIView
    public final boolean LIZLLL(InterfaceC1479650oUy e) {
        C17NE<?> c17neM8;
        Intrinsics.checkNotNullParameter(e, "e");
        if (e instanceof ShowReceiverDialog) {
            try {
                this.LJIILJJIL = ((InterfaceC210086172z) C1486800ogV.LIZ(C17AI.class)).W7(this.LJII, ((ShowReceiverDialog) e).getDialogUri(), null);
                return true;
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.b.a.li.gi.pla.bu.di.v3.mvi.gif21", "opnedi", "java/lang/Exception", ProfileManager.VERSION);
                C17MJ c17mj = this.LJIILJJIL;
                if (c17mj != null) {
                    c17mj.dispose();
                }
                this.LJIILJJIL = null;
                return true;
            }
        }
        if (e instanceof UpdateReceiverInfo) {
            C17MJ c17mj2 = this.LJIILJJIL;
            if (c17mj2 != null && (c17neM8 = c17mj2.m8()) != null) {
                c17neM8.sendJsEvent("H5_linkerContributeDidUpdate", ((UpdateReceiverInfo) e).getData());
                return true;
            }
            return true;
        }
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GiftOnlineReceiverMVIView(Context context, ViewGroup containerView) {
        super(context, containerView);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(containerView, "containerView");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIIZILJ(), R.id.user_avatar);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.LJIIL = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIIZILJ(), R.id.user_name);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.LJIILIIL = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.LJIIZILJ = LazyKt__LazyJVMKt.lazy(new ALambdaS563S0200000_38(this, context, 0));
        this.LJIJJLI = LazyKt__LazyJVMKt.lazy(new ALambdaS837S0100000_6(this, 201));
        this.LJIL = LazyKt__LazyJVMKt.lazy(AFLambdaS298S0000000_2.get$arr$(75));
        if (GiftReceiverSwitchHelper.LIZ()) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIIZILJ(), R.id.j1v);
            this.LJIJ = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
            this.LJIILLIIL = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIIZILJ(), R.id.vi9);
            this.LJIILL = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIIZILJ(), R.id.vi8);
            this.LJIJI = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIIZILJ(), R.id.v_j_res_0x7f0a9190);
            this.LJIJJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIIZILJ(), R.id.space);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, new ACListenerS43S0100000_6(this, 246));
                return;
            }
            return;
        }
        this.LJIILL = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIIZILJ(), R.id.vi8);
    }

    @Override // com.bytedance.android.anya.BaseMVIView
    public final void LIZIZ(C21111217ch c21111217ch, MVIState mVIState) {
        ViewGroup viewGroup;
        GiftReceiverStateMachineState state = (GiftReceiverStateMachineState) mVIState;
        Intrinsics.checkNotNullParameter(c21111217ch, "<this>");
        Intrinsics.checkNotNullParameter(state, "state");
        InterfaceC21118517ds<GiftReceiverStateMachineState, IImageModel> avatarThumb = state.getAvatarThumb();
        Object objLIZ = c21111217ch.LIZJ.LIZ(avatarThumb);
        if (objLIZ != null) {
            c21111217ch.LIZIZ.LIZ.invoke(avatarThumb);
            IImageModel iImageModel = (IImageModel) objLIZ;
            if (iImageModel.isValid()) {
                ImageView imageView = this.LJIIL;
                LiveImageUtils.LJJ(imageView, iImageModel, imageView.getWidth(), this.LJIIL.getHeight(), R.drawable.__res_0x7f086941);
            } else {
                ImageUtil.LJIILL(this.LJIIL, R.drawable.__res_0x7f086941, -1, -1);
            }
        }
        InterfaceC21118517ds<GiftReceiverStateMachineState, String> nickname = state.getNickname();
        Object objLIZ2 = c21111217ch.LIZJ.LIZ(nickname);
        if (objLIZ2 != null) {
            c21111217ch.LIZIZ.LIZ.invoke(nickname);
            String str = (String) objLIZ2;
            this.LJIILIIL.setText(str);
            ViewGroup viewGroup2 = this.LJIILL;
            if (viewGroup2 != null) {
                viewGroup2.setContentDescription(C1621630sBy.LJJIIJ(R.string.__res_0x7f11a4bf, str));
            }
            LiveAccessibilityHelper.LIZIZ(this.LJIILL, this.LJII.getString(R.string.__res_0x7f11a4bf, str), true);
        }
        InterfaceC21118517ds<GiftReceiverStateMachineState, Integer> avatarVisibility = state.getAvatarVisibility();
        Object objLIZ3 = c21111217ch.LIZJ.LIZ(avatarVisibility);
        if (objLIZ3 != null) {
            c21111217ch.LIZIZ.LIZ.invoke(avatarVisibility);
            int iIntValue = ((Number) objLIZ3).intValue();
            if (!GiftReceiverSwitchHelper.LIZ()) {
                this.LJIIL.setVisibility(iIntValue);
            }
        }
        InterfaceC21118517ds<GiftReceiverStateMachineState, IImageModel> background = state.getBackground();
        Object objLIZ4 = c21111217ch.LIZJ.LIZ(background);
        if (objLIZ4 != null) {
            c21111217ch.LIZIZ.LIZ.invoke(background);
            IImageModel iImageModel2 = (IImageModel) objLIZ4;
            if (iImageModel2.isValid()) {
                if (C1646450sq0.LJIIIZ().LIZIZ()) {
                    LiveImageUtils.LJIIJ(iImageModel2).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS125S0100000_38((Function1) new ALambdaS916S0100000_32(this, 319), 5), new AConsumerS125S0100000_38((Function1) AFLambdaS383S0000000_25.get$arr$(NitaOptAB.OPEN_ALL), 5));
                }
            } else if (C1646450sq0.LJIIIZ().LIZIZ() && (viewGroup = this.LJIILL) != null) {
                viewGroup.setBackgroundResource(R.drawable.__res_0x7f086220);
            }
        }
        InterfaceC21118517ds<GiftReceiverStateMachineState, ReceiverUIType> receiverUIType = state.getReceiverUIType();
        Object objLIZ5 = c21111217ch.LIZJ.LIZ(receiverUIType);
        if (objLIZ5 != null) {
            c21111217ch.LIZIZ.LIZ.invoke(receiverUIType);
            ReceiverUIType receiverUIType2 = (ReceiverUIType) objLIZ5;
            if (GiftReceiverSwitchHelper.LIZ()) {
                int i = C1652500szl.LIZ[receiverUIType2.ordinal()];
                if (i != 1) {
                    if (i != 2) {
                        if (i == 3) {
                            ViewGroup viewGroup3 = this.LJIILL;
                            if (viewGroup3 != null) {
                                C1654580t37.LIZ(viewGroup3, C1641050shI.LIZIZ(CameraPositionSearchWaitTime.DEFAULT));
                            }
                            UtilityKotlinExtentionsKt.LJIL(LJIJJ());
                            UtilityKotlinExtentionsKt.LJIL(this.LJIILIIL);
                            View view = this.LJIJJ;
                            if (view != null) {
                                UtilityKotlinExtentionsKt.LJIL(view);
                            }
                            View view2 = this.LJIJI;
                            if (view2 != null) {
                                UtilityKotlinExtentionsKt.LJIL(view2);
                            }
                            UtilityKotlinExtentionsKt.LJIL(this.LJIILIIL);
                            View view3 = this.LJIILLIIL;
                            if (view3 != null) {
                                view3.setBackground(C1621630sBy.LJIIJJI(R.drawable.__res_0x7f08602e));
                            }
                            View view4 = this.LJIJ;
                            if (view4 != null) {
                                UtilityKotlinExtentionsKt.LJIJI(view4);
                            }
                            RecyclerView recyclerViewLJIJJ = LJIJJ();
                            recyclerViewLJIJJ.removeItemDecoration((RecyclerView.ItemDecoration) this.LJIL.getValue());
                            recyclerViewLJIJJ.addItemDecoration((RecyclerView.ItemDecoration) this.LJIJJLI.getValue());
                            LinearLayoutManager linearLayoutManager = new LinearLayoutManager(recyclerViewLJIJJ.getContext(), 0, false);
                            linearLayoutManager.setStackFromEnd(true);
                            linearLayoutManager.setReverseLayout(true);
                            recyclerViewLJIJJ.setLayoutManager(linearLayoutManager);
                            return;
                        }
                        throw new NoWhenBranchMatchedException();
                    }
                    ViewGroup viewGroup4 = this.LJIILL;
                    if (viewGroup4 != null) {
                        C1654580t37.LIZ(viewGroup4, C1641050shI.LIZIZ(CameraPositionSearchWaitTime.DEFAULT));
                    }
                    UtilityKotlinExtentionsKt.LJIL(LJIJJ());
                    View view5 = this.LJIJJ;
                    if (view5 != null) {
                        UtilityKotlinExtentionsKt.LJIL(view5);
                    }
                    View view6 = this.LJIJI;
                    if (view6 != null) {
                        UtilityKotlinExtentionsKt.LJIL(view6);
                    }
                    UtilityKotlinExtentionsKt.LJIL(this.LJIILIIL);
                    View view7 = this.LJIILLIIL;
                    if (view7 != null) {
                        view7.setBackground(C1621630sBy.LJIIJJI(R.drawable.__res_0x7f08602e));
                    }
                    View view8 = this.LJIJ;
                    if (view8 != null) {
                        UtilityKotlinExtentionsKt.LJIJI(view8);
                    }
                    RecyclerView recyclerViewLJIJJ2 = LJIJJ();
                    recyclerViewLJIJJ2.removeItemDecoration((RecyclerView.ItemDecoration) this.LJIL.getValue());
                    recyclerViewLJIJJ2.removeItemDecoration((RecyclerView.ItemDecoration) this.LJIJJLI.getValue());
                    return;
                }
                ViewGroup viewGroup5 = this.LJIILL;
                if (viewGroup5 != null) {
                    C1654580t37.LIZ(viewGroup5, -2);
                }
                View view9 = this.LJIJ;
                if (view9 != null) {
                    UtilityKotlinExtentionsKt.LJIL(view9);
                }
                UtilityKotlinExtentionsKt.LJIL(LJIJJ());
                UtilityKotlinExtentionsKt.LJIJI(this.LJIILIIL);
                View view10 = this.LJIJI;
                if (view10 != null) {
                    UtilityKotlinExtentionsKt.LJIJI(view10);
                }
                View view11 = this.LJIILLIIL;
                if (view11 != null) {
                    view11.setBackground(null);
                }
                RecyclerView recyclerViewLJIJJ3 = LJIJJ();
                recyclerViewLJIJJ3.removeItemDecoration((RecyclerView.ItemDecoration) this.LJIJJLI.getValue());
                recyclerViewLJIJJ3.addItemDecoration((RecyclerView.ItemDecoration) this.LJIL.getValue());
                recyclerViewLJIJJ3.setLayoutManager(new LinearLayoutManager(recyclerViewLJIJJ3.getContext(), 0, false));
            }
        }
    }
}
