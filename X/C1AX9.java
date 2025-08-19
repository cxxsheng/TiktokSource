package X;

import Y.ACListenerS16S0200000_2;
import Y.ACListenerS33S0200000_20;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.fund.transfer.TransferReceiveActivity;
import com.ss.android.ugc.aweme.fund.transfer.def.TransferDetailStatus;
import com.ss.android.ugc.aweme.fund.transfer.model.TransferDetailResponse;
import com.ss.android.ugc.aweme.fund.transfer.model.TransferReceiveParams;
import com.ss.android.ugc.aweme.fund.transfer.panel.BaseTransferReceivePanel;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AX9, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1AX9 extends BaseTransferReceivePanel {
    public final TransferReceiveActivity LJJIIJ;
    public final ViewGroup LJJIIJZLJL;
    public final DuxTextView LJJIIZ;

    @Override // com.ss.android.ugc.aweme.fund.transfer.panel.BaseTransferReceivePanel
    public final int LJII() {
        return R.layout.__res_0x7f0d1b66;
    }

    @Override // com.ss.android.ugc.aweme.fund.transfer.panel.BaseTransferReceivePanel
    public final void LJIILIIL(TransferReceiveParams params) throws Resources.NotFoundException {
        Integer numValueOf;
        Long lValueOf;
        Long lValueOf2;
        String refundDesc;
        String userAvatar;
        Long lValueOf3;
        Long lValueOf4;
        String refundDesc2;
        String userAvatar2;
        int transferStatus;
        Long lValueOf5;
        Long lValueOf6;
        Intrinsics.checkNotNullParameter(params, "params");
        super.LJIILIIL(params);
        TransferDetailResponse transferDetailResponse = this.LJJIFFI;
        String refundDesc3 = null;
        Long lValueOf7 = null;
        String refundDesc4 = null;
        Long lValueOf8 = null;
        if (transferDetailResponse != null) {
            numValueOf = Integer.valueOf(transferDetailResponse.getTransferStatus());
        } else {
            numValueOf = null;
        }
        int value = TransferDetailStatus.STATUS_SUCCESS.getValue();
        if (numValueOf != null && numValueOf.intValue() == value) {
            LJI().setBackgroundResource(R.drawable.__res_0x7f08288c);
            TransferDetailResponse transferDetailResponse2 = this.LJJIFFI;
            if (transferDetailResponse2 != null) {
                lValueOf5 = Long.valueOf(transferDetailResponse2.getSucceedTime());
            } else {
                lValueOf5 = null;
            }
            LJIILJJIL(R.string.__res_0x7f114736, lValueOf5);
            TransferDetailResponse transferDetailResponse3 = this.LJJIFFI;
            if (transferDetailResponse3 != null) {
                lValueOf6 = Long.valueOf(transferDetailResponse3.getCreateUid());
            } else {
                lValueOf6 = null;
            }
            if (!C568800MCl.LJII(String.valueOf(lValueOf6))) {
                LJIIIIZZ().setText(C23435090c.LIZJ(R.string.__res_0x7f114c18));
                DuxTextView duxTextView = (DuxTextView) this.LJIIJJI.getValue();
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView, new ACListenerS33S0200000_20(this, duxTextView, 65));
                duxTextView.setVisibility(0);
            } else {
                String strLJIIJ = LJIIJ(null);
                if (strLJIIJ.length() == 0) {
                    strLJIIJ = C23435090c.LIZJ(R.string.__res_0x7f1147d3);
                }
                LIZ(LJIIIIZZ(), strLJIIJ, C23435090c.LIZJ(R.string.__res_0x7f114c30));
            }
        } else {
            int value2 = TransferDetailStatus.STATUS_REFUSED.getValue();
            if (numValueOf != null && numValueOf.intValue() == value2) {
                LJI().setBackgroundResource(R.drawable.__res_0x7f08288b);
                TransferDetailResponse transferDetailResponse4 = this.LJJIFFI;
                if (transferDetailResponse4 != null) {
                    lValueOf3 = Long.valueOf(transferDetailResponse4.getRefuseTime());
                } else {
                    lValueOf3 = null;
                }
                LJIILJJIL(R.string.__res_0x7f11486a, lValueOf3);
                TransferDetailResponse transferDetailResponse5 = this.LJJIFFI;
                if (transferDetailResponse5 != null) {
                    lValueOf4 = Long.valueOf(transferDetailResponse5.getCreateUid());
                } else {
                    lValueOf4 = null;
                }
                if (!C568800MCl.LJII(String.valueOf(lValueOf4))) {
                    LJIIIIZZ().setText(C23435090c.LIZJ(R.string.__res_0x7f114c1f));
                    TextView textView = (TextView) this.LJIJJ.getValue();
                    String strLJIIIZ = LJIIIZ(null);
                    if (strLJIIIZ.length() == 0) {
                        strLJIIIZ = C23435090c.LIZ(R.string.__res_0x7f1147d3);
                    }
                    textView.setText(strLJIIIZ);
                    SimpleDraweeView simpleDraweeView = (SimpleDraweeView) this.LJIJI.getValue();
                    TransferDetailResponse transferDetailResponse6 = this.LJJIFFI;
                    if (transferDetailResponse6 != null) {
                        userAvatar2 = transferDetailResponse6.getUserAvatar();
                    } else {
                        userAvatar2 = null;
                    }
                    ImFrescoHelper.LIZIZ(simpleDraweeView, userAvatar2, "TransferDetailPanel");
                    RelativeLayout relativeLayoutLJIIJJI = LJIIJJI();
                    Function1<String, Function1<View, Unit>> function1 = this.LJJIII;
                    TransferDetailResponse transferDetailResponse7 = this.LJJIFFI;
                    if (transferDetailResponse7 != null) {
                        lValueOf7 = Long.valueOf(transferDetailResponse7.getCreateUid());
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(relativeLayoutLJIIJJI, new ACListenerS16S0200000_2(relativeLayoutLJIIJJI, function1.invoke(String.valueOf(lValueOf7)), 593));
                    LJIIJJI().setVisibility(0);
                } else {
                    String strLJIIJ2 = LJIIJ(null);
                    if (strLJIIJ2.length() == 0) {
                        strLJIIJ2 = C23435090c.LIZJ(R.string.__res_0x7f1147d3);
                    }
                    LIZ(LJIIIIZZ(), strLJIIJ2, C23435090c.LIZJ(R.string.__res_0x7f114c31));
                    TransferDetailResponse transferDetailResponse8 = this.LJJIFFI;
                    if (transferDetailResponse8 != null) {
                        refundDesc2 = transferDetailResponse8.getRefundDesc();
                    } else {
                        refundDesc2 = null;
                    }
                    if (StringExtKt.isNotNullOrEmpty(refundDesc2)) {
                        DuxTextView duxTextView2 = this.LJJIIZ;
                        TransferDetailResponse transferDetailResponse9 = this.LJJIFFI;
                        if (transferDetailResponse9 != null) {
                            refundDesc4 = transferDetailResponse9.getRefundDesc();
                        }
                        duxTextView2.setText(refundDesc4);
                        this.LJJIIZ.setVisibility(0);
                    }
                    LJIIJJI().setVisibility(8);
                }
            } else {
                int value3 = TransferDetailStatus.STATUS_OVERDUE.getValue();
                if (numValueOf != null && numValueOf.intValue() == value3) {
                    LJI().setBackgroundResource(R.drawable.__res_0x7f082889);
                    TransferDetailResponse transferDetailResponse10 = this.LJJIFFI;
                    if (transferDetailResponse10 != null) {
                        lValueOf = Long.valueOf(transferDetailResponse10.getExpireTime());
                    } else {
                        lValueOf = null;
                    }
                    LJIILJJIL(R.string.__res_0x7f11486a, lValueOf);
                    TransferDetailResponse transferDetailResponse11 = this.LJJIFFI;
                    if (transferDetailResponse11 != null) {
                        lValueOf2 = Long.valueOf(transferDetailResponse11.getCreateUid());
                    } else {
                        lValueOf2 = null;
                    }
                    if (!C568800MCl.LJII(String.valueOf(lValueOf2))) {
                        LJIIIIZZ().setText(C23435090c.LIZJ(R.string.__res_0x7f114c10));
                        TextView textView2 = (TextView) this.LJIJJ.getValue();
                        String strLJIIIZ2 = LJIIIZ(null);
                        if (strLJIIIZ2.length() == 0) {
                            strLJIIIZ2 = C23435090c.LIZ(R.string.__res_0x7f1147d3);
                        }
                        textView2.setText(strLJIIIZ2);
                        SimpleDraweeView simpleDraweeView2 = (SimpleDraweeView) this.LJIJI.getValue();
                        TransferDetailResponse transferDetailResponse12 = this.LJJIFFI;
                        if (transferDetailResponse12 != null) {
                            userAvatar = transferDetailResponse12.getUserAvatar();
                        } else {
                            userAvatar = null;
                        }
                        ImFrescoHelper.LIZIZ(simpleDraweeView2, userAvatar, "TransferDetailPanel1");
                        RelativeLayout relativeLayoutLJIIJJI2 = LJIIJJI();
                        Function1<String, Function1<View, Unit>> function12 = this.LJJIII;
                        TransferDetailResponse transferDetailResponse13 = this.LJJIFFI;
                        if (transferDetailResponse13 != null) {
                            lValueOf8 = Long.valueOf(transferDetailResponse13.getCreateUid());
                        }
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(relativeLayoutLJIIJJI2, new ACListenerS16S0200000_2(relativeLayoutLJIIJJI2, function12.invoke(String.valueOf(lValueOf8)), 592));
                        LJIIJJI().setVisibility(0);
                    } else {
                        LJIIIIZZ().setText(C23435090c.LIZJ(R.string.__res_0x7f114c09));
                        TransferDetailResponse transferDetailResponse14 = this.LJJIFFI;
                        if (transferDetailResponse14 != null) {
                            refundDesc = transferDetailResponse14.getRefundDesc();
                        } else {
                            refundDesc = null;
                        }
                        if (StringExtKt.isNotNullOrEmpty(refundDesc)) {
                            DuxTextView duxTextView3 = this.LJJIIZ;
                            TransferDetailResponse transferDetailResponse15 = this.LJJIFFI;
                            if (transferDetailResponse15 != null) {
                                refundDesc3 = transferDetailResponse15.getRefundDesc();
                            }
                            duxTextView3.setText(refundDesc3);
                            this.LJJIIZ.setVisibility(0);
                        }
                        LJIIJJI().setVisibility(8);
                    }
                }
            }
        }
        TransferDetailResponse transferDetailResponse16 = this.LJJIFFI;
        if (transferDetailResponse16 != null) {
            transferStatus = transferDetailResponse16.getTransferStatus();
        } else {
            transferStatus = -1;
        }
        C1AXP.LJIIIIZZ(transferStatus, params);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1AX9(TransferReceiveActivity activity, ViewGroup rootView) {
        super(activity, rootView);
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        this.LJJIIJ = activity;
        this.LJJIIJZLJL = rootView;
        this.LJJIIZ = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id._25c_res_0x7f0abcfd);
    }
}
