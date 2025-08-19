package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.mviview.topview;

import X.C1621630sBy;
import X.C1644670sn8;
import X.C1649570sv2;
import X.C1651860syj;
import X.C1774606qT;
import X.C20586615aH;
import X.C20605315dI;
import X.C21108817cJ;
import X.C21108917cK;
import X.C21109117cM;
import X.C21111217ch;
import X.C2140208Jx;
import X.C658270Pl8;
import X.C774580UJx;
import X.C781420UeH;
import X.InterfaceC1479650oUy;
import X.InterfaceC1644390smg;
import X.InterfaceC21118517ds;
import Y.ACListenerS23S0301000_32;
import android.content.Context;
import android.content.DialogInterface;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.anya.MVIState;
import com.bytedance.android.live.core.utils.rxutils.ObservableCompat;
import com.bytedance.android.livesdk.gift.framework.base.BaseGiftMVIViewChildNode;
import com.bytedance.android.livesdk.gift.platform.business.config.DiamondConfig;
import com.bytedance.android.livesdk.gift.platform.business.config.GiftConfigKey;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.mviview.topview.GiftMVIGroupView;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.AnimMoveType;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.FirstSendType;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftAction;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftPanelState;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GroupViewState;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.OpenGiftBuffGroupConfirmDialog;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.OpenGiftGroupConfirmDialog;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.ShowGroupView;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS458S0000000_43;
import kotlin.jvm.internal.ALambdaS567S0200000_42;
import kotlin.jvm.internal.ALambdaS927S0100000_43;
import kotlin.jvm.internal.ALambdaS980S0100000_43;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes39.dex */
public final class GiftMVIGroupView extends BaseGiftMVIViewChildNode<GiftPanelState, GroupViewState, GiftAction> {
    public final DataCenter LJIIL;
    public final Lazy LJIILIIL;
    public View LJIILJJIL;
    public View LJIILL;
    public Disposable LJIILLIIL;
    public boolean LJIIZILJ;
    public final C20605315dI LJIJ;
    public int LJIJI;

    @Override // com.bytedance.android.livesdk.gift.framework.base.BaseGiftMVIViewChildNode
    public final int LJIJ() {
        return R.layout.__res_0x7f0d41c1;
    }

    @Override // com.bytedance.android.anya.BaseMVIView
    public final void LJIIIIZZ() {
        Disposable disposable = this.LJIILLIIL;
        if (disposable != null) {
            disposable.dispose();
        }
        this.LJIJ.LIZ();
    }

    public final void LJIJI() {
        Disposable disposable = this.LJIILLIIL;
        if (disposable != null && (!disposable.isDisposed())) {
            disposable.dispose();
        }
    }

    public final RecyclerView LJIJJ() {
        return (RecyclerView) this.LJIILIIL.getValue();
    }

    public final boolean LJIJJLI() {
        Boolean bool = (Boolean) this.LJIIL.get("data_is_portrait", (String) Boolean.TRUE);
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    @Override // com.bytedance.android.anya.BaseMVIView
    public final void LJI() {
        this.LJIILJJIL = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIIZILJ(), R.id.yyb);
        this.LJIILL = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIIZILJ(), R.id.hp0);
        if (!LJIJJLI()) {
            View view = this.LJIILJJIL;
            if (view != null) {
                view.setVisibility(8);
            }
            View view2 = this.LJIILL;
            if (view2 != null) {
                view2.setVisibility(0);
            }
            RecyclerView recyclerViewLJIJJ = LJIJJ();
            if (recyclerViewLJIJJ != null) {
                recyclerViewLJIJJ.setFadingEdgeLength(C1621630sBy.LIZJ(40.0f));
            }
            RecyclerView recyclerViewLJIJJ2 = LJIJJ();
            if (recyclerViewLJIJJ2 != null) {
                recyclerViewLJIJJ2.setHorizontalFadingEdgeEnabled(true);
            }
        }
        this.LJIIZILJ = true;
        LJIJJ().setVisibility(0);
        this.LJIIIIZZ.setVisibility(8);
    }

    @Override // X.InterfaceC21107417c5
    public final void LIZ(C21108917cK<GiftPanelState> c21108917cK) {
        Intrinsics.checkNotNullParameter(c21108917cK, "<this>");
        AFLambdaS458S0000000_43 aFLambdaS458S0000000_43 = AFLambdaS458S0000000_43.get$arr$(70);
        ((ArrayList) c21108917cK.LIZ).add(new C21108817cJ(this, aFLambdaS458S0000000_43));
    }

    @Override // com.bytedance.android.anya.BaseMVIView
    public final void LJIIJ(C21109117cM<GroupViewState, GiftAction> c21109117cM) {
        Intrinsics.checkNotNullParameter(c21109117cM, "<this>");
        AFLambdaS458S0000000_43 aFLambdaS458S0000000_43 = AFLambdaS458S0000000_43.get$arr$(71);
        ALambdaS980S0100000_43 aLambdaS980S0100000_43 = new ALambdaS980S0100000_43(this, 58);
        RecyclerView recyclerViewLJIJJ = LJIJJ();
        Intrinsics.checkNotNullExpressionValue(recyclerViewLJIJJ, "<get-mGiftGroupRecyclerView>(...)");
        c21109117cM.LIZ(aFLambdaS458S0000000_43, aLambdaS980S0100000_43, recyclerViewLJIJJ, new ALambdaS927S0100000_43(this, 330));
    }

    @Override // com.bytedance.android.anya.BaseMVIView
    public final boolean LIZLLL(InterfaceC1479650oUy e) {
        Intrinsics.checkNotNullParameter(e, "e");
        if (e instanceof ShowGroupView) {
            if (((ShowGroupView) e).getVisible()) {
                this.LJIIIIZZ.setVisibility(0);
                this.LJIJI = 0;
            } else {
                this.LJIIIIZZ.setVisibility(8);
                this.LJIJI = 8;
                return false;
            }
        } else {
            if (e instanceof OpenGiftGroupConfirmDialog) {
                Context context = this.LJII;
                OpenGiftGroupConfirmDialog openGiftGroupConfirmDialog = (OpenGiftGroupConfirmDialog) e;
                C781420UeH c781420UeHLIZ = C1644670sn8.LIZ();
                GiftConfigKey giftConfigKey = GiftConfigKey.KEY_GIFT_DIALOG_DIAMOND;
                Lazy<DiamondConfig> lazy = DiamondConfig.LIZJ;
                String string = context.getString(R.string.__res_0x7f11a189, Integer.valueOf(openGiftGroupConfirmDialog.getGroupCount() * openGiftGroupConfirmDialog.getIconModel().LIZ.getDiamondCount()), ((DiamondConfig) c781420UeHLIZ.LIZJ(giftConfigKey, C774580UJx.LIZ())).LIZIZ);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                LJIL(string, openGiftGroupConfirmDialog.getPosition(), null, FirstSendType.NORMAL_DIALOG);
                return true;
            }
            if (e instanceof OpenGiftBuffGroupConfirmDialog) {
                Context context2 = this.LJII;
                OpenGiftBuffGroupConfirmDialog openGiftBuffGroupConfirmDialog = (OpenGiftBuffGroupConfirmDialog) e;
                C781420UeH c781420UeHLIZ2 = C1644670sn8.LIZ();
                GiftConfigKey giftConfigKey2 = GiftConfigKey.KEY_GIFT_DIALOG_DIAMOND;
                Lazy<DiamondConfig> lazy2 = DiamondConfig.LIZJ;
                String string2 = context2.getString(R.string.__res_0x7f11a069, Integer.valueOf(openGiftBuffGroupConfirmDialog.getGroupCount()), openGiftBuffGroupConfirmDialog.getHintText(), Long.valueOf(openGiftBuffGroupConfirmDialog.getTotalDiamond()), ((DiamondConfig) c781420UeHLIZ2.LIZJ(giftConfigKey2, C774580UJx.LIZ())).LIZIZ);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                LJIL(string2, openGiftBuffGroupConfirmDialog.getPosition(), Long.valueOf(openGiftBuffGroupConfirmDialog.getGiftId()), openGiftBuffGroupConfirmDialog.getSendCheck());
                return true;
            }
        }
        return false;
    }

    @Override // com.bytedance.android.anya.BaseMVIView
    public final void LIZIZ(C21111217ch c21111217ch, MVIState mVIState) {
        RecyclerView.Adapter adapter;
        View view;
        RecyclerView.Adapter adapter2;
        View view2;
        C20586615aH c20586615aH;
        View view3;
        int i;
        GroupViewState state = (GroupViewState) mVIState;
        Intrinsics.checkNotNullParameter(c21111217ch, "<this>");
        Intrinsics.checkNotNullParameter(state, "state");
        InterfaceC21118517ds<GroupViewState, Integer> selectedPosition = state.getSelectedPosition();
        Object objLIZ = c21111217ch.LIZJ.LIZ(selectedPosition);
        if (objLIZ != null) {
            c21111217ch.LIZIZ.LIZ.invoke(selectedPosition);
            int iIntValue = ((Number) objLIZ).intValue();
            RecyclerView.LayoutManager layoutManager = LJIJJ().getLayoutManager();
            if (layoutManager instanceof C20586615aH) {
                c20586615aH = (C20586615aH) layoutManager;
            } else {
                c20586615aH = null;
            }
            if (iIntValue == -1) {
                if (!(!LJIJJLI())) {
                    if (c20586615aH != null) {
                        int iFindFirstCompletelyVisibleItemPosition = c20586615aH.findFirstCompletelyVisibleItemPosition();
                        View view4 = this.LJIILJJIL;
                        if (view4 != null) {
                            if (iFindFirstCompletelyVisibleItemPosition == 0) {
                                i = 8;
                            } else {
                                i = 0;
                            }
                            view4.setVisibility(i);
                        }
                        c20586615aH.a = true;
                    }
                } else if (c20586615aH != null) {
                    c20586615aH.a = true;
                }
            } else {
                if (!(!LJIJJLI()) && (view3 = this.LJIILJJIL) != null) {
                    view3.setVisibility(0);
                }
                LJIJJ().scrollToPosition(iIntValue);
                if (c20586615aH != null) {
                    c20586615aH.a = false;
                }
            }
        }
        InterfaceC21118517ds<GroupViewState, C1651860syj> iconModel = state.getIconModel();
        if (c21111217ch.LIZJ.LIZ(iconModel) != null) {
            c21111217ch.LIZIZ.LIZ.invoke(iconModel);
            if (this.LJIJI != 8) {
                this.LJIJ.LIZ();
                this.LJIIZILJ = true;
                final Ref.IntRef intRef = new Ref.IntRef();
                LJIJI();
                RecyclerView.LayoutManager layoutManager2 = LJIJJ().getLayoutManager();
                if ((layoutManager2 instanceof LinearLayoutManager) && layoutManager2 != null) {
                    layoutManager2.scrollToPosition(0);
                }
                ObservableCompat observableCompat = ObservableCompat.LIZ;
                TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                observableCompat.getClass();
                ObservableCompat.LIZ(100L, 100L, timeUnit).observeOn(AndroidSchedulers.mainThread()).subscribe(new Observer<Long>() { // from class: X.15cr
                    @Override // io.reactivex.Observer
                    public final void onComplete() {
                        this.a.LJIJI();
                    }

                    @Override // io.reactivex.Observer
                    public final void onError(Throwable e) {
                        Intrinsics.checkNotNullParameter(e, "e");
                        this.a.LJIJI();
                    }

                    @Override // io.reactivex.Observer
                    public final void onSubscribe(Disposable d) {
                        Intrinsics.checkNotNullParameter(d, "d");
                        this.a.LJIILLIIL = d;
                    }

                    @Override // io.reactivex.Observer
                    public final void onNext(Long l) {
                        View view5;
                        l.longValue();
                        GiftMVIGroupView giftMVIGroupView = this.a;
                        int i2 = intRef.element;
                        if (giftMVIGroupView.LJIJJ().getAdapter() != null) {
                            RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = giftMVIGroupView.LJIJJ().findViewHolderForAdapterPosition(i2);
                            if (viewHolderFindViewHolderForAdapterPosition != null && (view5 = viewHolderFindViewHolderForAdapterPosition.itemView) != null) {
                                giftMVIGroupView.LJIJ.LJ(view5);
                            } else {
                                giftMVIGroupView.LJIIZILJ = false;
                                giftMVIGroupView.LJIJI();
                            }
                        }
                        Ref.IntRef intRef2 = intRef;
                        int i3 = intRef2.element + 1;
                        intRef2.element = i3;
                        if (i3 > 5) {
                            GiftMVIGroupView giftMVIGroupView2 = this.a;
                            giftMVIGroupView2.LJIIZILJ = false;
                            giftMVIGroupView2.LJIJI();
                        }
                    }
                });
            }
        }
        InterfaceC21118517ds<GroupViewState, Integer> comboStartAnimPosition = state.getComboStartAnimPosition();
        Object objLIZ2 = c21111217ch.LIZJ.LIZ(comboStartAnimPosition);
        if (objLIZ2 != null) {
            c21111217ch.LIZIZ.LIZ.invoke(comboStartAnimPosition);
            int iIntValue2 = ((Number) objLIZ2).intValue();
            if (iIntValue2 != -1 && (adapter2 = LJIJJ().getAdapter()) != null) {
                int itemCount = adapter2.getItemCount();
                for (int i2 = 0; i2 < itemCount; i2++) {
                    RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = LJIJJ().findViewHolderForAdapterPosition(i2);
                    if (viewHolderFindViewHolderForAdapterPosition != null && (view2 = viewHolderFindViewHolderForAdapterPosition.itemView) != null) {
                        if (i2 < iIntValue2) {
                            this.LJIJ.LIZLLL(view2, AnimMoveType.Left);
                        } else if (i2 > iIntValue2) {
                            this.LJIJ.LIZLLL(view2, AnimMoveType.Right);
                        }
                    }
                }
            }
        }
        InterfaceC21118517ds<GroupViewState, Integer> comboEndAnimPosition = state.getComboEndAnimPosition();
        Object objLIZ3 = c21111217ch.LIZJ.LIZ(comboEndAnimPosition);
        if (objLIZ3 != null) {
            c21111217ch.LIZIZ.LIZ.invoke(comboEndAnimPosition);
            int iIntValue3 = ((Number) objLIZ3).intValue();
            if (iIntValue3 != -1 && (adapter = LJIJJ().getAdapter()) != null) {
                int itemCount2 = adapter.getItemCount();
                for (int i3 = 0; i3 < itemCount2; i3++) {
                    RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition2 = LJIJJ().findViewHolderForAdapterPosition(i3);
                    if (viewHolderFindViewHolderForAdapterPosition2 != null && (view = viewHolderFindViewHolderForAdapterPosition2.itemView) != null) {
                        if (i3 < iIntValue3) {
                            this.LJIJ.LIZJ(view, AnimMoveType.Left);
                        } else if (i3 > iIntValue3) {
                            this.LJIJ.LIZJ(view, AnimMoveType.Right);
                        }
                    }
                }
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GiftMVIGroupView(Context context, ViewGroup containerView, DataCenter dataCenter) {
        super(context, containerView);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(containerView, "containerView");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.LJIIL = dataCenter;
        this.LJIILIIL = LazyKt__LazyJVMKt.lazy(new ALambdaS567S0200000_42(this, context, 1));
        this.LJIJ = new C20605315dI();
        this.LJIJI = 8;
    }

    public final void LJIL(String str, int i, Long l, FirstSendType firstSendType) {
        Intrinsics.checkNotNullParameter(firstSendType, "firstSendType");
        C2140208Jx c2140208Jx = new C2140208Jx(this.LJII);
        c2140208Jx.setTitle(str);
        C1774606qT.LIZIZ().LIZ();
        C1649570sv2 c1649570sv2Uv = ((InterfaceC1644390smg) C658270Pl8.LIZ(InterfaceC1644390smg.class)).Uv(6, this.LJII);
        c1649570sv2Uv.LIZLLL(c2140208Jx);
        c1649570sv2Uv.LIZ(0, R.string.__res_0x7f11a138, new ACListenerS23S0301000_32(this, l, i, firstSendType, 1));
        c1649570sv2Uv.LIZ(1, R.string.__res_0x7f11a12f, new DialogInterface.OnClickListener() { // from class: X.17cg
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i2) {
                dialogInterface.dismiss();
            }
        });
        c1649570sv2Uv.LJIIIZ();
    }
}
