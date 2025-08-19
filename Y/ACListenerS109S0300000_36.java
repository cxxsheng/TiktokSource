package Y;

import X.AbstractC1754990vf4;
import X.AbstractC1859050yMu;
import X.C1754740vef;
import X.C1754790vek;
import X.C1837890xom;
import X.C1837900xon;
import X.C1854550yFe;
import X.InterfaceC1754890veu;
import Y.AObjectS341S0200000_36;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import androidx.appcompat.widget.SwitchCompat;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.xr.xrsdk_api.base.permission.PermissionRequestCallback;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMError;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.business.block.ImProfileBlockPeopleFragment;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.group.view.PublicGroupMsgReminderSettingDialog;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Ref;

/* loaded from: classes31.dex */
public class ACListenerS109S0300000_36 implements DialogInterface.OnClickListener {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        switch (this.$t) {
            case 0:
                onClick$0(this, dialogInterface, i);
                break;
            case 1:
                onClick$1(this, dialogInterface, i);
                break;
            case 2:
                onClick$2(this, dialogInterface, i);
                break;
            case 3:
                onClick$3(this, dialogInterface, i);
                break;
        }
    }

    public static final void onClick$0(ACListenerS109S0300000_36 aCListenerS109S0300000_36, DialogInterface dialogInterface, int i) {
        Ref.BooleanRef booleanRef = (Ref.BooleanRef) aCListenerS109S0300000_36.l0;
        if (!booleanRef.element) {
            booleanRef.element = true;
            Continuation continuation = (Continuation) aCListenerS109S0300000_36.l1;
            Boolean bool = Boolean.TRUE;
            Result.m1866constructorimpl(bool);
            continuation.resumeWith(bool);
        }
        ((PermissionRequestCallback) aCListenerS109S0300000_36.l2).onJumpToSettings();
    }

    public static final void onClick$2(ACListenerS109S0300000_36 aCListenerS109S0300000_36, DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
        if (i != 0) {
            if (i == 1) {
                final C1754790vek c1754790vek = (C1754790vek) aCListenerS109S0300000_36.l2;
                final FragmentActivity fragmentActivity = (FragmentActivity) ((Context) aCListenerS109S0300000_36.l0);
                final AbstractC1859050yMu abstractC1859050yMu = (AbstractC1859050yMu) aCListenerS109S0300000_36.l1;
                c1754790vek.getClass();
                c1754790vek.LJJZ(new InterfaceC1754890veu() { // from class: X.0y91
                    @Override // X.InterfaceC1754890veu
                    public final void LIZ(IMUser iMUser) {
                        C1754790vek c1754790vek2 = c1754790vek;
                        FragmentActivity fragmentActivity2 = fragmentActivity;
                        AbstractC1859050yMu abstractC1859050yMu2 = abstractC1859050yMu;
                        c1754790vek2.getClass();
                        ImProfileBlockPeopleFragment imProfileBlockPeopleFragment = new ImProfileBlockPeopleFragment();
                        try {
                            Bundle bundle = new Bundle();
                            bundle.putString("block_tips", fragmentActivity2.getString(R.string.__res_0x7f113bc8));
                            PlatformAbility platformAbility = PlatformAbility.LIZIZ;
                            platformAbility.getProfile().LJJIFFI();
                            bundle.putBoolean("is_show_block_it_see_me_view", false);
                            bundle.putSerializable("user", iMUser);
                            bundle.putString("enter_from", "message");
                            bundle.putString("previous_page", "stranger_message");
                            imProfileBlockPeopleFragment.setArguments(bundle);
                            imProfileBlockPeopleFragment.setBlockCallback(new AObjectS341S0200000_36(c1754790vek2, abstractC1859050yMu2, 0));
                            imProfileBlockPeopleFragment.show(fragmentActivity2.getSupportFragmentManager(), "ImProfileBlockPeopleFragment");
                            platformAbility.getProfile().LJJIIJ();
                            InterfaceC559030LpS interfaceC559030LpSLIZLLL = C1866710yZG.LIZLLL();
                            platformAbility.getProfile().LJIIJJI();
                            C1849320y7D c1849320y7D = (C1849320y7D) interfaceC559030LpSLIZLLL;
                            c1849320y7D.LJJIFFI("enter_from", "message");
                            c1849320y7D.LJJIFFI("to_user_id", iMUser.getUid());
                            c1849320y7D.LJJIFFI("previous_page", "stranger_message");
                            c1849320y7D.LJJIFFI("enter_from", "message");
                            C1866710yZG.LJFF("click_block", c1849320y7D.builder());
                        } catch (IllegalStateException e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.mod.ses.ses.str40", "lambda$showBlockFragment$6", "java/lang/IllegalStateException", ProfileManager.VERSION);
                            IMLog.i(e.toString());
                        }
                    }
                });
                return;
            }
            return;
        }
        C1754740vef c1754740vef = C1754740vef.LIZ;
        Context context = (Context) aCListenerS109S0300000_36.l0;
        AObjectS341S0200000_36 aObjectS341S0200000_36 = new AObjectS341S0200000_36(aCListenerS109S0300000_36, (AbstractC1859050yMu) aCListenerS109S0300000_36.l1, 1);
        c1754740vef.getClass();
        C1754740vef.LIZLLL(context, null, null, 8, aObjectS341S0200000_36);
    }

    public static final void onClick$1(ACListenerS109S0300000_36 aCListenerS109S0300000_36, DialogInterface dialogInterface, int i) {
        String conversationId;
        String conversationId2;
        Conversation conversation;
        Conversation conversation2;
        C1837900xon c1837900xonLIZ = C1837890xom.LIZ();
        PublicGroupMsgReminderSettingDialog.PublicGroupMsgPartRemindController publicGroupMsgPartRemindController = ((PublicGroupMsgReminderSettingDialog) aCListenerS109S0300000_36.l0).controller;
        if (publicGroupMsgPartRemindController == null || (conversation2 = publicGroupMsgPartRemindController.LIZLLL) == null || (conversationId = conversation2.getConversationId()) == null) {
            conversationId = "";
        }
        final PublicGroupMsgReminderSettingDialog publicGroupMsgReminderSettingDialog = (PublicGroupMsgReminderSettingDialog) aCListenerS109S0300000_36.l0;
        final AbstractC1754990vf4 abstractC1754990vf4 = (AbstractC1754990vf4) aCListenerS109S0300000_36.l1;
        final SwitchCompat switchCompat = (SwitchCompat) aCListenerS109S0300000_36.l2;
        c1837900xonLIZ.LIZ(conversationId, new IRequestListener<Conversation>() { // from class: X.0xkW
            /* JADX WARN: Removed duplicated region for block: B:10:0x002d  */
            @Override // com.bytedance.im.core.client.callback.IRequestListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onFailure(com.bytedance.im.core.model.IMError r4) {
                /*
                    r3 = this;
                    androidx.appcompat.widget.SwitchCompat r2 = r1
                    com.ss.android.ugc.aweme.im.sdk.group.view.PublicGroupMsgReminderSettingDialog r0 = r3
                    com.ss.android.ugc.aweme.im.sdk.group.view.PublicGroupMsgReminderSettingDialog$PublicGroupMsgPartRemindController r0 = r0.controller
                    if (r0 == 0) goto L2d
                    com.bytedance.im.core.model.Conversation r0 = r0.LIZLLL
                    if (r0 == 0) goto L2d
                    boolean r1 = r0.isFolded()
                    r0 = 1
                    if (r1 != r0) goto L2d
                L13:
                    r2.setChecked(r0)
                    com.ss.android.ugc.aweme.im.service.utils.IMModuleTag r2 = com.ss.android.ugc.aweme.im.service.utils.IMModuleTag.GROUP_SETTING
                    java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                    java.lang.String r0 = "fold fail error:"
                    r1.append(r0)
                    r1.append(r4)
                    java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                    r0 = 0
                    com.ss.android.ugc.aweme.im.service.utils.IMLog2.LJIIJ(r2, r1, r0)
                    return
                L2d:
                    r0 = 0
                    goto L13
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1835250xkW.onFailure(com.bytedance.im.core.model.IMError):void");
            }

            @Override // com.bytedance.im.core.client.callback.IRequestListener
            public final void onSuccess(Conversation conversation3) {
                Conversation conversationLIZIZ;
                publicGroupMsgReminderSettingDialog.changeSelectedViewPos(conversation3);
                AbstractC1754990vf4 abstractC1754990vf42 = abstractC1754990vf4;
                if (abstractC1754990vf42 != null && (conversationLIZIZ = abstractC1754990vf42.LIZIZ()) != null) {
                    ConversationExtKt.LJFF(publicGroupMsgReminderSettingDialog.getClearPartRemindList(), conversationLIZIZ, new IRequestListener<Conversation>() { // from class: X.0Ji6
                        @Override // com.bytedance.im.core.client.callback.IRequestListener
                        public final /* bridge */ /* synthetic */ void onSuccess(Conversation conversation4) {
                        }

                        @Override // com.bytedance.im.core.client.callback.IRequestListener
                        public final void onFailure(IMError iMError) {
                            IMLog.LIZJ("the changePartMsgReminderSetting fail");
                        }
                    });
                }
                AbstractC1754990vf4 abstractC1754990vf43 = abstractC1754990vf4;
                if (abstractC1754990vf43 != null) {
                    abstractC1754990vf43.LJ(true, new IRequestListener<Conversation>() { // from class: X.0FGc
                        @Override // com.bytedance.im.core.client.callback.IRequestListener
                        public final /* bridge */ /* synthetic */ void onSuccess(Conversation conversation4) {
                        }

                        @Override // com.bytedance.im.core.client.callback.IRequestListener
                        public final void onFailure(IMError iMError) {
                            C398470Fd4.LIZJ(C1740710vI2.LIZJ(), iMError, true);
                        }
                    });
                }
            }
        });
        PublicGroupMsgReminderSettingDialog publicGroupMsgReminderSettingDialog2 = (PublicGroupMsgReminderSettingDialog) aCListenerS109S0300000_36.l0;
        String str = publicGroupMsgReminderSettingDialog2.enterFrom;
        PublicGroupMsgReminderSettingDialog.PublicGroupMsgPartRemindController publicGroupMsgPartRemindController2 = publicGroupMsgReminderSettingDialog2.controller;
        if (publicGroupMsgPartRemindController2 != null && (conversation = publicGroupMsgPartRemindController2.LIZLLL) != null) {
            conversationId2 = conversation.getConversationId();
        } else {
            conversationId2 = null;
        }
        C1854550yFe.LJJJJLL(str, conversationId2, "on");
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0053  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void onClick$3(Y.ACListenerS109S0300000_36 r5, android.content.DialogInterface r6, int r7) {
        /*
            java.lang.Object r4 = r5.l0
            X.0xwz r4 = (X.C1842980xwz) r4
            java.lang.Object r3 = r5.l1
            android.view.View r3 = (android.view.View) r3
            kotlin.jvm.internal.Intrinsics.checkNotNull(r3)
            java.lang.Object r5 = r5.l2
            com.ss.android.ugc.aweme.im.service.model.IMContact r5 = (com.ss.android.ugc.aweme.im.service.model.IMContact) r5
            kotlin.jvm.functions.Function3<? super java.lang.Integer, ? super java.lang.Integer, ? super android.view.View, kotlin.Unit> r2 = r4.a
            if (r2 == 0) goto L23
            r0 = 4
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            int r0 = r4.getAdapterPosition()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r2.invoke(r1, r0, r3)
        L23:
            android.widget.EditText r0 = r4.s
            if (r0 == 0) goto L53
            android.text.Editable r4 = r0.getText()
            r3 = 0
            if (r4 == 0) goto L53
            int r0 = r4.length()
            if (r0 == 0) goto L4d
            boolean r0 = r5 instanceof com.ss.android.ugc.aweme.im.service.model.IMUser
            if (r0 == 0) goto L63
            com.ss.android.ugc.aweme.im.service.IIMInternalService r0 = com.ss.android.ugc.aweme.im.IMInternalProxy.get()
            com.ss.android.ugc.aweme.im.service.service.IImMessageService r2 = r0.getMessageService()
            com.ss.android.ugc.aweme.im.service.model.IMUser r5 = (com.ss.android.ugc.aweme.im.service.model.IMUser) r5
            java.lang.String r1 = r5.getUid()
            java.lang.String r0 = r4.toString()
            r2.LJIIZILJ(r1, r0)
        L4d:
            int r0 = r4.length()
            if (r0 != 0) goto L54
        L53:
            r3 = 1
        L54:
            r0 = r3 ^ 1
            java.lang.String r1 = "confirm"
            java.lang.String r0 = java.lang.String.valueOf(r0)
            X.C1840280xsd.LIZIZ(r1, r0)
            r6.dismiss()
            return
        L63:
            boolean r0 = r5 instanceof com.ss.android.ugc.aweme.im.service.model.IMConversation
            if (r0 == 0) goto L7d
            com.ss.android.ugc.aweme.im.service.IIMInternalService r0 = com.ss.android.ugc.aweme.im.IMInternalProxy.get()
            com.ss.android.ugc.aweme.im.service.service.IImMessageService r2 = r0.getMessageService()
            com.ss.android.ugc.aweme.im.service.model.IMConversation r5 = (com.ss.android.ugc.aweme.im.service.model.IMConversation) r5
            java.lang.String r1 = r5.getConversationId()
            java.lang.String r0 = r4.toString()
            r2.LJIIJJI(r1, r0)
            goto L4d
        L7d:
            if (r4 == 0) goto L53
            goto L4d
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS109S0300000_36.onClick$3(Y.ACListenerS109S0300000_36, android.content.DialogInterface, int):void");
    }

    public ACListenerS109S0300000_36(Object obj, Object obj2, Object obj3, int i) {
        this.$t = i;
        this.l2 = obj2;
        this.l0 = obj;
        this.l1 = obj3;
    }
}
