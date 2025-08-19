package Y;

import X.C1723450uqC;
import X.C1727090uw4;
import X.C1836410xmO;
import X.C1841180xu5;
import X.C1849320y7D;
import X.C1866710yZG;
import X.C1I11;
import X.C5609020m;
import X.C970390bFa;
import X.InterfaceC1841320xuJ;
import X.InterfaceC1841800xv5;
import android.content.DialogInterface;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentTransaction;
import androidx.recyclerview.widget.RecyclerView;
import com.bd.im.model.share.MobParams;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.window.DuxWindowAdaptManager;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.im.group.impl.business.dispatch.dialog.GroupCreateLinkShareBottomSheet;
import com.ss.android.ugc.aweme.im.group.impl.business.dispatch.dialog.GroupInvitePasswordBottomSheetV3;
import com.ss.android.ugc.aweme.im.picker.rips.container.FullPickerFragment;
import com.ss.android.ugc.aweme.im.picker.rips.container.HalfPickerFragment;
import com.ss.android.ugc.aweme.im.sdk.chat.fanscoupon.JoinGroupGiftBottomDialog;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.group.ImShareGroupDialog;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.batchoperation.SelfFansBatchFragment;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.batchoperation.send.SelfFansGroupBatchSendDialog;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.batchoperation.setting.SelfFansBatchOperationDialog;
import com.ss.android.ugc.aweme.im.sdk.searchshare.SearchShareFragment;
import com.ss.android.ugc.aweme.im.service.model.EnterRelationParams;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import kotlin.Triple;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes31.dex */
public class ADListenerS718S0100000_36 implements DialogInterface.OnDismissListener {
    public final int $t;
    public Object l0;

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        switch (this.$t) {
            case 0:
                onDismiss$0(this, dialogInterface);
                break;
            case 1:
                onDismiss$1(this, dialogInterface);
                break;
            case 2:
                onDismiss$2(this, dialogInterface);
                break;
            case 3:
                onDismiss$3(this, dialogInterface);
                break;
            case 4:
                onDismiss$4(this, dialogInterface);
                break;
            case 5:
                onDismiss$5(this, dialogInterface);
                break;
            case 6:
                onDismiss$6(this, dialogInterface);
                break;
            case 7:
                onDismiss$7(this, dialogInterface);
                break;
            case 8:
                onDismiss$8(this, dialogInterface);
                break;
            case 9:
                onDismiss$9(this, dialogInterface);
                break;
            case 10:
                onDismiss$10(this, dialogInterface);
                break;
            case 11:
                onDismiss$11(this, dialogInterface);
                break;
            case 12:
                onDismiss$12(this, dialogInterface);
                break;
            case 13:
                onDismiss$13(this, dialogInterface);
                break;
        }
    }

    public static final void onDismiss$10(ADListenerS718S0100000_36 aDListenerS718S0100000_36, DialogInterface dialogInterface) {
        ((SelfFansBatchOperationDialog) aDListenerS718S0100000_36.l0).alertDialog = null;
    }

    public static final void onDismiss$5(ADListenerS718S0100000_36 aDListenerS718S0100000_36, DialogInterface dialogInterface) {
        ((JoinGroupGiftBottomDialog) aDListenerS718S0100000_36.l0).alertDialog = null;
    }

    public static final void onDismiss$7(ADListenerS718S0100000_36 aDListenerS718S0100000_36, DialogInterface dialogInterface) {
        ((SelfFansBatchFragment) aDListenerS718S0100000_36.l0).d = null;
    }

    public static final void onDismiss$8(ADListenerS718S0100000_36 aDListenerS718S0100000_36, DialogInterface dialogInterface) {
        ((SelfFansBatchFragment) aDListenerS718S0100000_36.l0).d = null;
    }

    public static final void onDismiss$9(ADListenerS718S0100000_36 aDListenerS718S0100000_36, DialogInterface dialogInterface) {
        ((SelfFansGroupBatchSendDialog) aDListenerS718S0100000_36.l0).alertDialog = null;
    }

    public ADListenerS718S0100000_36(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onDismiss$11(ADListenerS718S0100000_36 aDListenerS718S0100000_36, DialogInterface dialogInterface) {
        if (!((Ref.BooleanRef) aDListenerS718S0100000_36.l0).element) {
            C1727090uw4.LIZIZ("cancel");
        }
    }

    public static final void onDismiss$1(ADListenerS718S0100000_36 aDListenerS718S0100000_36, DialogInterface dialogInterface) {
        DialogInterface.OnDismissListener dismissListener = ((GroupInvitePasswordBottomSheetV3) aDListenerS718S0100000_36.l0).getDismissListener();
        if (dismissListener != null) {
            dismissListener.onDismiss((GroupInvitePasswordBottomSheetV3) aDListenerS718S0100000_36.l0);
        }
    }

    public static final void onDismiss$3(ADListenerS718S0100000_36 aDListenerS718S0100000_36, DialogInterface dialogInterface) {
        FragmentTransaction fragmentTransactionBeginTransaction = ((FullPickerFragment) aDListenerS718S0100000_36.l0).getParentFragmentManager().beginTransaction();
        fragmentTransactionBeginTransaction.remove((FullPickerFragment) aDListenerS718S0100000_36.l0);
        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
    }

    public static final void onDismiss$0(ADListenerS718S0100000_36 aDListenerS718S0100000_36, DialogInterface dialogInterface) {
        DialogInterface.OnDismissListener dismissListener = ((GroupCreateLinkShareBottomSheet) aDListenerS718S0100000_36.l0).getDismissListener();
        if (dismissListener != null) {
            dismissListener.onDismiss((GroupCreateLinkShareBottomSheet) aDListenerS718S0100000_36.l0);
        }
        DuxWindowAdaptManager duxWindowAdaptManager = DuxWindowAdaptManager.INSTANCE;
        Observer<C1I11> observer = ((GroupCreateLinkShareBottomSheet) aDListenerS718S0100000_36.l0).mConfigurationObserver;
        duxWindowAdaptManager.getClass();
        DuxWindowAdaptManager.LJIJJ(observer);
        ((GroupCreateLinkShareBottomSheet) aDListenerS718S0100000_36.l0).mConfigurationObserver = null;
    }

    public static final void onDismiss$4(ADListenerS718S0100000_36 aDListenerS718S0100000_36, DialogInterface dialogInterface) {
        InterfaceC1841320xuJ interfaceC1841320xuJ;
        InterfaceC1841800xv5 interfaceC1841800xv5LIZJ;
        try {
            FragmentTransaction fragmentTransactionBeginTransaction = ((HalfPickerFragment) aDListenerS718S0100000_36.l0).getParentFragmentManager().beginTransaction();
            fragmentTransactionBeginTransaction.remove((HalfPickerFragment) aDListenerS718S0100000_36.l0);
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.pic.ri.con.HalfPickerFragment$initDialogListener$1", "odis", "java/lang/Exception", ProfileManager.VERSION);
        }
        C1841180xu5 c1841180xu5 = ((HalfPickerFragment) aDListenerS718S0100000_36.l0).e;
        if (c1841180xu5 != null && (interfaceC1841320xuJ = c1841180xu5.LIZIZ) != null && (interfaceC1841800xv5LIZJ = interfaceC1841320xuJ.LIZJ()) != null) {
            Intrinsics.checkNotNull(dialogInterface);
            interfaceC1841800xv5LIZJ.onDismiss(dialogInterface);
        }
    }

    public static final void onDismiss$13(ADListenerS718S0100000_36 aDListenerS718S0100000_36, DialogInterface dialogInterface) {
        int childCount;
        Integer numValueOf;
        SearchShareFragment searchShareFragment = (SearchShareFragment) aDListenerS718S0100000_36.l0;
        List<Triple<IMContact, Integer, Integer>> list = searchShareFragment.choiceOperationList;
        RecyclerView memberListView = searchShareFragment.getMemberListView();
        if (memberListView != null) {
            childCount = memberListView.getChildCount();
        } else {
            childCount = 0;
        }
        EnterRelationParams mEnterRelationParams = ((SearchShareFragment) aDListenerS718S0100000_36.l0).getMEnterRelationParams();
        if (mEnterRelationParams != null) {
            numValueOf = Integer.valueOf(mEnterRelationParams.d);
        } else {
            numValueOf = null;
        }
        C5609020m.LIZ(list, childCount, numValueOf, false);
        EnterRelationParams mEnterRelationParams2 = ((SearchShareFragment) aDListenerS718S0100000_36.l0).getMEnterRelationParams();
        if (mEnterRelationParams2 != null && mEnterRelationParams2.f10891J) {
            ((SearchShareFragment) aDListenerS718S0100000_36.l0).dismiss();
        } else if (((SearchShareFragment) aDListenerS718S0100000_36.l0).getMIsFinishActivity()) {
            final SearchShareFragment searchShareFragment2 = (SearchShareFragment) aDListenerS718S0100000_36.l0;
            searchShareFragment2.uiHandler.postDelayed(new Runnable() { // from class: X.0jm6
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    FragmentActivity activity = searchShareFragment2.getActivity();
                    if (activity != null) {
                        activity.finish();
                    }
                }
            }, 200L);
        }
    }

    public static final void onDismiss$6(ADListenerS718S0100000_36 aDListenerS718S0100000_36, DialogInterface dialogInterface) {
        String enterFrom;
        String strLJJJJ;
        int iIntValue;
        ImShareGroupDialog imShareGroupDialog = (ImShareGroupDialog) aDListenerS718S0100000_36.l0;
        String conversationId = imShareGroupDialog.conversationId;
        MobParams mobParams = imShareGroupDialog.mobParams;
        if (mobParams == null || (enterFrom = mobParams.getEnterFrom()) == null) {
            enterFrom = "";
        }
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(conversationId);
        if (conversationLJII != null) {
            strLJJJJ = ConversationExtKt.LJJJJ(conversationLJII);
        } else {
            strLJJJJ = null;
        }
        C1836410xmO c1836410xmO = C1836410xmO.LIZIZ;
        Integer numRemove = C970390bFa.LIZ.remove(conversationId);
        if (numRemove != null) {
            iIntValue = numRemove.intValue();
        } else {
            iIntValue = 0;
        }
        c1836410xmO.getClass();
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("conversation_id", conversationId);
        c1849320y7D.LJJIFFI("group_create_type", strLJJJJ);
        c1849320y7D.LJJIFFI("enter_from", enterFrom);
        c1849320y7D.LJIL(iIntValue, "action_type");
        C1866710yZG.LJFF("im_group_invite_panel_dismiss", c1849320y7D.builder());
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x005c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void onDismiss$2(Y.ADListenerS718S0100000_36 r12, android.content.DialogInterface r13) {
        /*
            java.lang.String r1 = "DialogV2"
            java.lang.String r0 = "onDissmiss"
            com.ss.android.ugc.aweme.im.service.utils.IMLog.e(r1, r0)
            java.lang.Object r0 = r12.l0
            com.ss.android.ugc.aweme.im.group.impl.business.dispatch.dialog.opt.GroupInvitePasswordBottomSheetV2Opt r0 = (com.ss.android.ugc.aweme.im.group.impl.business.dispatch.dialog.opt.GroupInvitePasswordBottomSheetV2Opt) r0
            android.content.DialogInterface$OnDismissListener r1 = r0.getDismissListener()
            if (r1 == 0) goto L18
            java.lang.Object r0 = r12.l0
            com.ss.android.ugc.aweme.im.group.impl.business.dispatch.dialog.opt.GroupInvitePasswordBottomSheetV2Opt r0 = (com.ss.android.ugc.aweme.im.group.impl.business.dispatch.dialog.opt.GroupInvitePasswordBottomSheetV2Opt) r0
            r1.onDismiss(r0)
        L18:
            java.lang.Object r0 = r12.l0
            com.ss.android.ugc.aweme.im.group.impl.business.dispatch.dialog.opt.GroupInvitePasswordBottomSheetV2Opt r0 = (com.ss.android.ugc.aweme.im.group.impl.business.dispatch.dialog.opt.GroupInvitePasswordBottomSheetV2Opt) r0
            com.ss.android.ugc.aweme.im.group.impl.business.dispatch.dialog.opt.GroupInvitePasswordV2Helper r4 = r0.getPwdHelper()
            java.lang.String r0 = r4.LJII
            if (r0 == 0) goto Lb4
            int r0 = r0.length()
            if (r0 == 0) goto Lb4
            r0 = 0
        L2b:
            r2 = 0
            java.lang.String r3 = "enter_method"
            if (r0 != 0) goto L4a
            X.0xqa r0 = r4.LIZIZ
            java.util.Map<java.lang.String, java.lang.String> r0 = r0.LJIILJJIL
            if (r0 == 0) goto Lb2
            java.lang.Object r1 = r0.get(r3)
        L3a:
            com.im.platform.PlatformAbility r0 = com.im.platform.PlatformAbility.LIZIZ
            com.im.platform.aweme.ug.IShareAbility r0 = r0.getShare()
            java.lang.String r0 = r0.getGroupSharePackage_ENTER_METHOD()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L5c
        L4a:
            X.0xqa r0 = r4.LIZIZ
            java.util.Map<java.lang.String, java.lang.String> r0 = r0.LJIILJJIL
            if (r0 == 0) goto Lb0
            java.lang.Object r1 = r0.get(r3)
        L54:
            java.lang.String r0 = "share_group_dialog"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L99
        L5c:
            X.14qf r1 = X.C1723450uqC.LIZ()
            X.0xqa r0 = r4.LIZIZ
            java.lang.String r0 = r0.LIZIZ
            com.bytedance.im.core.model.Conversation r0 = r1.LJII(r0)
            java.lang.String r11 = ""
            if (r0 == 0) goto Lae
            java.lang.String r8 = com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt.LJJJJ(r0)
        L70:
            X.0xmO r3 = X.C1836410xmO.LIZIZ
            X.0xqa r0 = r4.LIZIZ
            java.lang.String r6 = r0.LIZIZ
            java.util.Map<java.lang.String, java.lang.String> r1 = r0.LJIILJJIL
            if (r1 == 0) goto L84
            java.lang.String r0 = "enter_from"
            java.lang.Object r9 = r1.get(r0)
            java.lang.String r9 = (java.lang.String) r9
            if (r9 != 0) goto L85
        L84:
            r9 = r11
        L85:
            java.lang.String r10 = r4.LJI
            if (r10 != 0) goto L8a
            r10 = r11
        L8a:
            java.lang.String r0 = r4.LJII
            if (r0 == 0) goto L8f
            r11 = r0
        L8f:
            java.lang.Integer r5 = r4.LJIIIIZZ
            java.lang.Integer r7 = r4.LJIIIZ
            r3.getClass()
            X.C1836410xmO.LIZIZ(r5, r6, r7, r8, r9, r10, r11)
        L99:
            com.bytedance.dux.window.DuxWindowAdaptManager r1 = com.bytedance.dux.window.DuxWindowAdaptManager.INSTANCE
            java.lang.Object r0 = r12.l0
            com.ss.android.ugc.aweme.im.group.impl.business.dispatch.dialog.opt.GroupInvitePasswordBottomSheetV2Opt r0 = (com.ss.android.ugc.aweme.im.group.impl.business.dispatch.dialog.opt.GroupInvitePasswordBottomSheetV2Opt) r0
            com.ss.android.ugc.aweme.compat.nullable.Observer<X.1I11> r0 = r0.mConfigurationObserver
            r1.getClass()
            com.bytedance.dux.window.DuxWindowAdaptManager.LJIJJ(r0)
            java.lang.Object r0 = r12.l0
            com.ss.android.ugc.aweme.im.group.impl.business.dispatch.dialog.opt.GroupInvitePasswordBottomSheetV2Opt r0 = (com.ss.android.ugc.aweme.im.group.impl.business.dispatch.dialog.opt.GroupInvitePasswordBottomSheetV2Opt) r0
            r0.mConfigurationObserver = r2
            return
        Lae:
            r8 = r11
            goto L70
        Lb0:
            r1 = r2
            goto L54
        Lb2:
            r1 = r2
            goto L3a
        Lb4:
            r0 = 1
            goto L2b
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ADListenerS718S0100000_36.onDismiss$2(Y.ADListenerS718S0100000_36, android.content.DialogInterface):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:160:0x033e  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0348  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x038a  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0144  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void onDismiss$12(Y.ADListenerS718S0100000_36 r22, android.content.DialogInterface r23) {
        /*
            Method dump skipped, instructions count: 924
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ADListenerS718S0100000_36.onDismiss$12(Y.ADListenerS718S0100000_36, android.content.DialogInterface):void");
    }
}
