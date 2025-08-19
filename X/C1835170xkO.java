package X;

import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bd.im.model.group.tag.DisplayTagSetting;
import com.bd.im.model.group.tag.TagItem;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.im.core.model.Conversation;
import com.common.utils.UExKt;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.abtest.IMMsgSupportBubbleExp;
import com.ss.android.ugc.aweme.im.abtest.ImThreadSetting;
import com.ss.android.ugc.aweme.im.group.api.exp.IMPublicGroupAgreementEntryExp;
import com.ss.android.ugc.aweme.im.group.api.model.common.GroupOwnerABConstantsKt;
import com.ss.android.ugc.aweme.im.group.impl.business.album.util.SharedAlbumEntrancePreloader;
import com.ss.android.ugc.aweme.im.group.impl.business.dispatch.dialog.GroupQrCodeExpireTimeDialogController;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.item.GroupAgreementBlock;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.item.GroupAssistantAIBlock;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.item.GroupAutoSyncHotSellingBlock;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.item.GroupClearMsgBlock;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.item.GroupMemberVisitNumberBlock;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.item.GroupNumAndQrBlock;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.item.GroupNumberBlock;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.item.GroupQrBlock;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.item.GroupQrV2Block;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.item.GroupWhoCanShareBlock;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.item.SelectGroupCanSearchDialog;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.item.sharedalbum.GroupChatSharedAlbumBlock;
import com.ss.android.ugc.aweme.im.group.impl.common.ui.dialog.permission.GroupPermissionBottomSheetDialog;
import com.ss.android.ugc.aweme.im.group.impl.service.sub.CollectServiceImpl;
import com.ss.android.ugc.aweme.im.internal.IChatRoomService;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMClearMsgExp;
import com.ss.android.ugc.aweme.im.sdk.chatprofile.block.base.CommonSettingTextBlock;
import com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.core.DisplayTagSettingSource;
import com.ss.android.ugc.aweme.im.sdk.group.config.GroupConfigsManager;
import com.ss.android.ugc.aweme.im.sdk.group.tag.GroupMemberTagManager;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS426S0000000_13;
import kotlin.jvm.internal.AFLambdaS447S0000000_34;
import kotlin.jvm.internal.AFLambdaS449S0000000_36;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* renamed from: X.0xkO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1835170xkO {
    public static final Map<String, AbstractC1832370xfs> LIZ;

    static {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LIZ = linkedHashMap;
        linkedHashMap.put("72", new AbstractC1832370xfs() { // from class: X.0vWa
            @Override // X.InterfaceC1832360xfr
            public final Block<?> LIZ(C0FQ7 uiData, String conversationId) {
                Intrinsics.checkNotNullParameter(uiData, "uiData");
                Intrinsics.checkNotNullParameter(conversationId, "conversationId");
                return new C0FX3(uiData);
            }

            @Override // X.AbstractC1832370xfs
            public final boolean LIZIZ(int i, Conversation conversation, String conversationId) {
                Intrinsics.checkNotNullParameter(conversationId, "conversationId");
                if (ConversationExtKt.LLJLLIL(conversation) || conversation == null || !ConversationExtKt.LJLLLL(conversation)) {
                    return false;
                }
                if (!ConversationExtKt.LIZLLL(conversation) && !ConversationExtKt.LLILL(conversation)) {
                    return false;
                }
                return true;
            }
        });
        linkedHashMap.put("86", new AbstractC1832370xfs() { // from class: X.0vWZ
            @Override // X.InterfaceC1832360xfr
            public final Block<?> LIZ(C0FQ7 uiData, String conversationId) {
                Intrinsics.checkNotNullParameter(uiData, "uiData");
                Intrinsics.checkNotNullParameter(conversationId, "conversationId");
                return new CommonSettingTextBlock<C0FPZ>(uiData) { // from class: X.0vVo
                    public C400170Ffo A;
                    public boolean z;

                    @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.block.base.CommonSettingTextBlock, X.AbstractC1755130vfI, X.AbstractC1832320xfn, com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block, androidx.lifecycle.LifecycleEventObserver
                    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                        super.onStateChanged(lifecycleOwner, event);
                    }

                    @Override // X.AbstractC1832320xfn, com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block
                    public final void onDestroy() {
                        super.onDestroy();
                        EventBusWrapper.unregister(this);
                    }

                    @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.block.base.CommonSettingTextBlock, X.AbstractC1755130vfI
                    public final void LJJIIZI() {
                        super.LJJIIZI();
                        LJJJ();
                        EventBusWrapper.register(this);
                    }

                    @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.block.base.CommonSettingTextBlock
                    public final void LJJIZ() {
                        String choose;
                        C16ET c16etLIZ = C1726060uuP.LIZ("//im/group/open_schema", "group_chat_setting");
                        c16etLIZ.LIZJ.putExtra("target", "group_member_tag_page");
                        c16etLIZ.LIZJ.putExtra("biz_line", 0);
                        c16etLIZ.LIZJ.putExtra("biz_scene", "default_biz_scene");
                        c16etLIZ.LIZJ.putExtra("enter_from", "chat_setting");
                        c16etLIZ.LIZJ.putExtra("enter_method", "click");
                        c16etLIZ.LIZJ.putExtra("conversation_id", this.f3733t);
                        c16etLIZ.LJFF = "smart_router";
                        c16etLIZ.LIZIZ();
                        DisplayTagSetting displayTagSettingLJJIJIL = ConversationExtKt.LJJIJIL(C1723450uqC.LIZ().LJII(this.f3733t), SetsKt__SetsKt.hashSetOf(DisplayTagSettingSource.SETTING, DisplayTagSettingSource.DEFAULT, DisplayTagSettingSource.EXPIRE_DEFAULT));
                        Lazy lazy = GroupMemberTagManager.LIZ;
                        TagItem tagItemLIZJ = GroupMemberTagManager.LIZJ(this.f3733t, displayTagSettingLJJIJIL.getChoose());
                        String str = this.f3733t;
                        if (displayTagSettingLJJIJIL.isTagSwitchOpen()) {
                            choose = displayTagSettingLJJIJIL.getChoose();
                        } else {
                            choose = null;
                        }
                        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                        linkedHashMap2.put("enter_from", "chat_setting");
                        C1748790vV4.LIZJ(str, choose, "", tagItemLIZJ, linkedHashMap2);
                    }

                    /* JADX WARN: Removed duplicated region for block: B:30:0x00d6  */
                    /* JADX WARN: Removed duplicated region for block: B:34:0x00ef  */
                    /* JADX WARN: Removed duplicated region for block: B:75:0x01a4 A[SYNTHETIC] */
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final void LJJJ() {
                        /*
                            Method dump skipped, instructions count: 438
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C1749250vVo.LJJJ():void");
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(uiData);
                        Intrinsics.checkNotNullParameter(uiData, "data");
                        this.A = new C400170Ffo(0);
                    }

                    @Subscribe
                    public final void onTagItemListUpdate(C970160bFD event) {
                        Intrinsics.checkNotNullParameter(event, "event");
                        if (Intrinsics.areEqual(event.LIZ, this.f3733t)) {
                            LJJJ();
                        }
                    }

                    @Override // X.AbstractC1755130vfI, X.InterfaceC1755150vfK
                    public final void onUpdateConversation(Conversation conversation, int i) {
                        Intrinsics.checkNotNullParameter(conversation, "conversation");
                        if (!this.A.equals(new C400170Ffo(Long.valueOf(conversation.getCoreInfo().getOwner()), ConversationExtKt.LJJIJLIJ(conversation)))) {
                            LJJJ();
                        }
                    }
                };
            }

            @Override // X.AbstractC1832370xfs
            public final boolean LIZIZ(int i, Conversation conversation, String conversationId) {
                Intrinsics.checkNotNullParameter(conversationId, "conversationId");
                if (ConversationExtKt.LLJLLIL(conversation)) {
                    if (ConversationExtKt.LLILL(conversation) || ConversationExtKt.LJJIJIL(conversation, SetsKt__SetsKt.hashSetOf(DisplayTagSettingSource.SETTING, DisplayTagSettingSource.DEFAULT, DisplayTagSettingSource.EXPIRE_DEFAULT)).isTagSwitchOpen()) {
                        return true;
                    }
                    return false;
                }
                return false;
            }
        });
        linkedHashMap.put("70", new AbstractC1832370xfs() { // from class: X.0xkQ
            @Override // X.InterfaceC1832360xfr
            public final Block<?> LIZ(C0FQ7 uiData, String conversationId) {
                Intrinsics.checkNotNullParameter(uiData, "uiData");
                Intrinsics.checkNotNullParameter(conversationId, "conversationId");
                return new C395740FWv(uiData);
            }

            @Override // X.AbstractC1832370xfs
            public final boolean LIZIZ(int i, Conversation conversation, String conversationId) {
                Intrinsics.checkNotNullParameter(conversationId, "conversationId");
                if (!C18C9.LIZ()) {
                    IMLog2.LJIIJ(IMModuleTag.GROUP_AI, "canShowInviteAIDouble2Group: false, not hit IMAIDoubleInviteSetting exp", null);
                } else {
                    Conversation conversationLJII = C1723450uqC.LIZ().LJII(conversationId);
                    if (ConversationExtKt.LLILZ(conversationLJII) && !ConversationExtKt.LLILL(conversationLJII)) {
                        if (SettingsManager.getInstance().getIntValue("im_group_aidouble_invite_strategy_opt", 0) == 1) {
                            if (!ConversationExtKt.LJIIJJI(conversationLJII)) {
                                IMLog2.LJIIJ(IMModuleTag.GROUP_AI, "canPublicGroupMemberShowEntrance: false, botSize = 0", null);
                                return false;
                            }
                        } else {
                            IMLog2.LJIIJ(IMModuleTag.GROUP_AI, "canPublicGroupMemberShowEntrance: false, hit IMAidoubleManageStrategyOptSetting exp", null);
                            return false;
                        }
                    }
                    if (!C3179015a.LIZ() && !ConversationExtKt.LJIIJJI(conversationLJII)) {
                        IMLog2.LJIIJ(IMModuleTag.GROUP_AI, "canShowInviteAIDouble2Group: false, not hit IMGroupOwnerInviteAIDouble2GroupExp exp", null);
                        return false;
                    }
                    if (!C397460FbR.LIZ(conversationId)) {
                        return true;
                    }
                }
                return false;
            }
        });
        linkedHashMap.put("19", new AbstractC1832370xfs() { // from class: X.0xg2
            @Override // X.InterfaceC1832360xfr
            public final Block<?> LIZ(C0FQ7 uiData, String conversationId) {
                Intrinsics.checkNotNullParameter(uiData, "uiData");
                Intrinsics.checkNotNullParameter(conversationId, "conversationId");
                return new C394680FSt(uiData);
            }

            @Override // X.AbstractC1832370xfs
            public final boolean LIZIZ(int i, Conversation conversation, String conversationId) {
                Intrinsics.checkNotNullParameter(conversationId, "conversationId");
                boolean z = false;
                if (conversation != null && ConversationExtKt.LLILZ(conversation)) {
                    z = true;
                }
                return !z;
            }
        });
        linkedHashMap.put("85", new AbstractC1832370xfs() { // from class: X.0xg4
            @Override // X.InterfaceC1832360xfr
            public final Block<?> LIZ(C0FQ7 uiData, String conversationId) {
                Intrinsics.checkNotNullParameter(uiData, "uiData");
                Intrinsics.checkNotNullParameter(conversationId, "conversationId");
                return new GroupAssistantAIBlock(uiData);
            }

            @Override // X.AbstractC1832370xfs
            public final boolean LIZIZ(int i, Conversation conversation, String conversationId) {
                Intrinsics.checkNotNullParameter(conversationId, "conversationId");
                return C397460FbR.LIZ(conversationId);
            }
        });
        linkedHashMap.put("36", new AbstractC1832370xfs() { // from class: X.0xkK
            @Override // X.InterfaceC1832360xfr
            public final Block<?> LIZ(C0FQ7 uiData, String conversationId) {
                Intrinsics.checkNotNullParameter(uiData, "uiData");
                Intrinsics.checkNotNullParameter(conversationId, "conversationId");
                return new GroupAutoSyncHotSellingBlock(uiData);
            }

            @Override // X.AbstractC1832370xfs
            public final boolean LIZIZ(int i, Conversation conversation, String conversationId) {
                List<Long> roleIds;
                Intrinsics.checkNotNullParameter(conversationId, "conversationId");
                User userLIZIZ = C0FQE.LIZIZ();
                if (userLIZIZ == null || (roleIds = userLIZIZ.getRoleIds()) == null) {
                    return false;
                }
                return roleIds.contains(17L);
            }
        });
        linkedHashMap.put("81", new AbstractC1832370xfs() { // from class: X.0xkR
            @Override // X.InterfaceC1832360xfr
            public final Block<?> LIZ(C0FQ7 uiData, String conversationId) {
                Intrinsics.checkNotNullParameter(uiData, "uiData");
                Intrinsics.checkNotNullParameter(conversationId, "conversationId");
                return new GroupClearMsgBlock(uiData);
            }

            @Override // X.AbstractC1832370xfs
            public final boolean LIZIZ(int i, Conversation conversation, String conversationId) {
                Intrinsics.checkNotNullParameter(conversationId, "conversationId");
                return IMClearMsgExp.LIZ();
            }
        });
        linkedHashMap.put("60", new AbstractC1832370xfs() { // from class: X.0vfC
            @Override // X.InterfaceC1832360xfr
            public final Block<?> LIZ(C0FQ7 uiData, String conversationId) {
                Intrinsics.checkNotNullParameter(uiData, "uiData");
                Intrinsics.checkNotNullParameter(conversationId, "conversationId");
                Object objLJIIJJI = C1839270xr0.LIZIZ.LJIIJJI(uiData);
                if (objLJIIJJI instanceof Block) {
                    return (Block) objLJIIJJI;
                }
                return null;
            }

            @Override // X.AbstractC1832370xfs
            public final boolean LIZIZ(int i, Conversation conversation, String conversationId) {
                Intrinsics.checkNotNullParameter(conversationId, "conversationId");
                if (i == 24 && C1730240v19.LIZ(null)) {
                    return true;
                }
                return false;
            }
        });
        linkedHashMap.put("83", new AbstractC1832370xfs() { // from class: X.0Lpa
            @Override // X.InterfaceC1832360xfr
            public final Block<?> LIZ(C0FQ7 uiData, String conversationId) {
                Intrinsics.checkNotNullParameter(uiData, "uiData");
                Intrinsics.checkNotNullParameter(conversationId, "conversationId");
                return new GroupMemberVisitNumberBlock(uiData);
            }

            @Override // X.AbstractC1832370xfs
            public final boolean LIZIZ(int i, Conversation conversation, String conversationId) {
                String conversationId2;
                Intrinsics.checkNotNullParameter(conversationId, "conversationId");
                C531960Kmt c531960Kmt = C531960Kmt.LIZ;
                if (conversation != null) {
                    conversationId2 = conversation.getConversationId();
                } else {
                    conversationId2 = null;
                }
                if (((Number) c531960Kmt.LIZIZ(conversationId2, GroupOwnerABConstantsKt.LJIILJJIL)).intValue() > 0) {
                    return true;
                }
                return false;
            }
        });
        linkedHashMap.put("49", new AbstractC1832370xfs() { // from class: X.0xkG
            @Override // X.InterfaceC1832360xfr
            public final Block<?> LIZ(C0FQ7 uiData, String conversationId) {
                Intrinsics.checkNotNullParameter(uiData, "uiData");
                Intrinsics.checkNotNullParameter(conversationId, "conversationId");
                return new GroupNumAndQrBlock(uiData);
            }

            @Override // X.AbstractC1832370xfs
            public final boolean LIZIZ(int i, Conversation conversation, String conversationId) {
                Intrinsics.checkNotNullParameter(conversationId, "conversationId");
                return C1835080xkF.LIZ(conversation);
            }
        });
        linkedHashMap.put("63", new AbstractC1832370xfs() { // from class: X.0xkD
            @Override // X.InterfaceC1832360xfr
            public final Block<?> LIZ(C0FQ7 uiData, String conversationId) {
                Intrinsics.checkNotNullParameter(uiData, "uiData");
                Intrinsics.checkNotNullParameter(conversationId, "conversationId");
                return new GroupNumberBlock(uiData);
            }

            @Override // X.AbstractC1832370xfs
            public final boolean LIZIZ(int i, Conversation conversation, String conversationId) {
                Intrinsics.checkNotNullParameter(conversationId, "conversationId");
                if (conversation == null || !ConversationExtKt.LLILZ(conversation)) {
                    return false;
                }
                return C1835070xkE.LIZIZ(conversation);
            }
        });
        linkedHashMap.put("50", new AbstractC1832370xfs() { // from class: X.0xkH
            @Override // X.InterfaceC1832360xfr
            public final Block<?> LIZ(C0FQ7 uiData, String conversationId) {
                Intrinsics.checkNotNullParameter(uiData, "uiData");
                Intrinsics.checkNotNullParameter(conversationId, "conversationId");
                return new GroupQrBlock(uiData);
            }

            @Override // X.AbstractC1832370xfs
            public final boolean LIZIZ(int i, Conversation conversation, String conversationId) {
                Intrinsics.checkNotNullParameter(conversationId, "conversationId");
                return C1835080xkF.LIZ(conversation);
            }
        });
        linkedHashMap.put("79", new AbstractC1832370xfs() { // from class: X.0LpX
            @Override // X.InterfaceC1832360xfr
            public final Block<?> LIZ(C0FQ7 uiData, String conversationId) {
                Intrinsics.checkNotNullParameter(uiData, "uiData");
                Intrinsics.checkNotNullParameter(conversationId, "conversationId");
                return new CommonSettingTextBlock<C398830Fde>(uiData) { // from class: X.0Fde
                    @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.block.base.CommonSettingTextBlock, X.AbstractC1755130vfI, X.AbstractC1832320xfn, com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block, androidx.lifecycle.LifecycleEventObserver
                    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                        super.onStateChanged(lifecycleOwner, event);
                    }

                    @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.block.base.CommonSettingTextBlock, X.AbstractC1755130vfI
                    public final void LJJIIZI() {
                        super.LJJIIZI();
                        LJJJ();
                        DuxTextView duxTextViewLJJIL = LJJIL();
                        if (duxTextViewLJJIL != null) {
                            ViewExtensionsKt.LJIIIIZZ(duxTextViewLJJIL);
                        }
                    }

                    public final void LJJJ() {
                        Conversation conversationLJJIJIIJI = LJJIJIIJI();
                        if (conversationLJJIJIIJI == null) {
                            return;
                        }
                        int iLJJJLIIL = ConversationExtKt.LJJJLIIL(conversationLJJIJIIJI);
                        if (iLJJJLIIL < 0) {
                            DuxTextView duxTextViewLJJIL = LJJIL();
                            if (duxTextViewLJJIL != null) {
                                duxTextViewLJJIL.setText(R.string.__res_0x7f114617);
                                return;
                            }
                            return;
                        }
                        DuxTextView duxTextViewLJJIL2 = LJJIL();
                        if (duxTextViewLJJIL2 == null) {
                            return;
                        }
                        duxTextViewLJJIL2.setText(LJJI().getString(R.string.__res_0x7f113f01, C420230GTa.LIZ(iLJJJLIIL)));
                    }

                    @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.block.base.CommonSettingTextBlock
                    public final void LJJIZ() {
                        C23565095c c23565095c = GroupPermissionBottomSheetDialog.Companion;
                        Context contextLJJI = LJJI();
                        Intrinsics.checkNotNull(contextLJJI, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                        FragmentActivity fragmentActivity = (FragmentActivity) contextLJJI;
                        FragmentManager fragmentManagerLJIILL = LJIILL();
                        if (fragmentManagerLJIILL == null) {
                            return;
                        }
                        GroupQrCodeExpireTimeDialogController groupQrCodeExpireTimeDialogController = new GroupQrCodeExpireTimeDialogController(LJJI(), this.f3733t, "chat_setting", null);
                        c23565095c.getClass();
                        C23565095c.LIZ(fragmentActivity, fragmentManagerLJIILL, groupQrCodeExpireTimeDialogController);
                        String str = C1848800y6N.LIZ;
                        String str2 = this.f3733t;
                        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
                        c1849320y7D.LJJIFFI("conversation_id", str2);
                        c1849320y7D.LJJIFFI("enter_from", "chat_setting");
                        C1866710yZG.LJFF("click_group_qrcode_validation_period_entrance", c1849320y7D.builder());
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(uiData);
                        Intrinsics.checkNotNullParameter(uiData, "data");
                    }

                    @Override // X.AbstractC1755130vfI, X.InterfaceC1755150vfK
                    public final void LJII(Conversation conversation) {
                        Intrinsics.checkNotNullParameter(conversation, "conversation");
                        LJJJ();
                    }
                };
            }

            @Override // X.AbstractC1832370xfs
            public final boolean LIZIZ(int i, Conversation conversation, String conversationId) {
                Intrinsics.checkNotNullParameter(conversationId, "conversationId");
                if (conversation != null) {
                    return ((Boolean) GroupOwnerABConstantsKt.LIZJ(conversation, GroupOwnerABConstantsKt.LJIIJ)).booleanValue();
                }
                return false;
            }
        });
        linkedHashMap.put("64", new AbstractC1832370xfs() { // from class: X.0Lt6
            @Override // X.InterfaceC1832360xfr
            public final Block<?> LIZ(C0FQ7 uiData, String conversationId) {
                Intrinsics.checkNotNullParameter(uiData, "uiData");
                Intrinsics.checkNotNullParameter(conversationId, "conversationId");
                return new GroupQrV2Block(uiData);
            }

            @Override // X.AbstractC1832370xfs
            public final boolean LIZIZ(int i, Conversation conversation, String conversationId) {
                Intrinsics.checkNotNullParameter(conversationId, "conversationId");
                if (conversation == null || !ConversationExtKt.LLILZ(conversation)) {
                    return false;
                }
                return C1835070xkE.LIZ(conversation);
            }
        });
        linkedHashMap.put("62", new AbstractC1832370xfs() { // from class: X.0Lsc
            @Override // X.InterfaceC1832360xfr
            public final Block<?> LIZ(C0FQ7 uiData, String conversationId) {
                Intrinsics.checkNotNullParameter(uiData, "uiData");
                Intrinsics.checkNotNullParameter(conversationId, "conversationId");
                return new C398950Fdq(uiData);
            }

            @Override // X.AbstractC1832370xfs
            public final boolean LIZIZ(int i, Conversation conversation, String conversationId) {
                Intrinsics.checkNotNullParameter(conversationId, "conversationId");
                if (conversation == null || !ConversationExtKt.LLILZ(conversation)) {
                    return false;
                }
                return ConversationExtKt.LLILL(conversation);
            }
        });
        linkedHashMap.put("84", new AbstractC1832370xfs() { // from class: X.0Lsd
            @Override // X.InterfaceC1832360xfr
            public final Block<?> LIZ(C0FQ7 uiData, String conversationId) {
                Intrinsics.checkNotNullParameter(uiData, "uiData");
                Intrinsics.checkNotNullParameter(conversationId, "conversationId");
                return new CommonSettingTextBlock<C0FPZ>(uiData) { // from class: X.0FcY
                    @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.block.base.CommonSettingTextBlock, X.AbstractC1755130vfI, X.AbstractC1832320xfn, com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block, androidx.lifecycle.LifecycleEventObserver
                    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                        super.onStateChanged(lifecycleOwner, event);
                    }

                    @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.block.base.CommonSettingTextBlock
                    public final void LJJIZ() {
                        String str;
                        FragmentManager fragmentManagerLJIILL = LJIILL();
                        if (fragmentManagerLJIILL == null) {
                            IMLog2.LIZJ(IMModuleTag.GROUP_SETTING, "GroupSearchWholeBlock getFragmentManager returns null");
                            return;
                        }
                        Map<String, String> map = this.s.LJFF;
                        if (map != null) {
                            str = map.get("sub_switch_info");
                        } else {
                            str = null;
                        }
                        C398160FcZ[] c398160FcZArr = (C398160FcZ[]) GsonUtil.LJII(C398160FcZ[].class, str);
                        if (LJJIJIIJI() != null) {
                            SelectGroupCanSearchDialog selectGroupCanSearchDialog = new SelectGroupCanSearchDialog();
                            Bundle bundle = new Bundle();
                            bundle.putString("conversation_id", this.f3733t);
                            if (c398160FcZArr != null) {
                                for (C398160FcZ c398160FcZ : c398160FcZArr) {
                                    bundle.putString(c398160FcZ.LIZ(), c398160FcZ.LIZIZ());
                                }
                            }
                            selectGroupCanSearchDialog.setArguments(bundle);
                            selectGroupCanSearchDialog.show(fragmentManagerLJIILL, (String) null);
                            return;
                        }
                        IMLog2.LIZJ(IMModuleTag.GROUP_SETTING, "GroupSearchWholeBlock conversation is null");
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(uiData);
                        Intrinsics.checkNotNullParameter(uiData, "data");
                    }
                };
            }

            @Override // X.AbstractC1832370xfs
            public final boolean LIZIZ(int i, Conversation conversation, String conversationId) {
                Intrinsics.checkNotNullParameter(conversationId, "conversationId");
                if (conversation == null || !ConversationExtKt.LLILZ(conversation)) {
                    return false;
                }
                return ConversationExtKt.LLILL(conversation);
            }
        });
        linkedHashMap.put("8", new AbstractC1832370xfs() { // from class: X.0xkI
            @Override // X.InterfaceC1832360xfr
            public final Block<?> LIZ(C0FQ7 uiData, String conversationId) {
                Intrinsics.checkNotNullParameter(uiData, "uiData");
                Intrinsics.checkNotNullParameter(conversationId, "conversationId");
                return new C393830FPm(uiData);
            }

            @Override // X.AbstractC1832370xfs
            public final boolean LIZIZ(int i, Conversation conversation, String conversationId) {
                Intrinsics.checkNotNullParameter(conversationId, "conversationId");
                if (ConversationExtKt.LLILL(conversation)) {
                    return true;
                }
                int iLJJIIJZLJL = ConversationExtKt.LJJIIJZLJL(conversation);
                if (iLJJIIJZLJL != 1) {
                    if (iLJJIIJZLJL != 2) {
                        return true;
                    }
                    return ConversationExtKt.LLILL(conversation);
                }
                return ConversationExtKt.LLILLIZIL(conversation);
            }
        });
        linkedHashMap.put("73", new AbstractC1832370xfs() { // from class: X.0LpV
            @Override // X.InterfaceC1832360xfr
            public final Block<?> LIZ(C0FQ7 uiData, String conversationId) {
                Intrinsics.checkNotNullParameter(uiData, "uiData");
                Intrinsics.checkNotNullParameter(conversationId, "conversationId");
                return new GroupChatSharedAlbumBlock(uiData);
            }

            @Override // X.AbstractC1832370xfs
            public final boolean LIZIZ(int i, Conversation conversation, String conversationId) {
                Long lValueOf;
                Intrinsics.checkNotNullParameter(conversationId, "conversationId");
                if (C559050LpU.LIZ(conversationId)) {
                    CollectServiceImpl collectServiceImpl = CollectServiceImpl.LIZ;
                    if (conversation != null) {
                        lValueOf = Long.valueOf(conversation.getConversationShortId());
                    } else {
                        lValueOf = null;
                    }
                    if (!collectServiceImpl.LJIIIIZZ(lValueOf)) {
                        return true;
                    }
                    return false;
                }
                return false;
            }
        });
        linkedHashMap.put("89", new AbstractC1832370xfs() { // from class: X.0LpW
            @Override // X.InterfaceC1832360xfr
            public final Block<?> LIZ(C0FQ7 uiData, String conversationId) {
                Intrinsics.checkNotNullParameter(uiData, "uiData");
                Intrinsics.checkNotNullParameter(conversationId, "conversationId");
                return new GroupChatSharedAlbumBlock(uiData) { // from class: X.0Ljd
                    @Override // com.ss.android.ugc.aweme.im.group.impl.business.setting.item.sharedalbum.GroupChatSharedAlbumBlock, X.AbstractC1755130vfI, X.AbstractC1832320xfn, com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block, androidx.lifecycle.LifecycleEventObserver
                    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                        super.onStateChanged(lifecycleOwner, event);
                    }

                    @Override // com.ss.android.ugc.aweme.im.group.impl.business.setting.item.sharedalbum.GroupChatSharedAlbumBlock
                    public final void LJJIJL() {
                        String strLJFF;
                        Object value = this.v.getValue();
                        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                        TextView textView = (TextView) value;
                        if (!TextUtils.isEmpty(this.s.LIZ)) {
                            strLJFF = this.s.LIZ;
                        } else {
                            strLJFF = C817760Vvn.LJFF(R.string.__res_0x7f1140c4);
                        }
                        textView.setText(strLJFF);
                        SharedAlbumEntrancePreloader sharedAlbumEntrancePreloader = SharedAlbumEntrancePreloader.LIZ;
                        this.z = SharedAlbumEntrancePreloader.LIZ();
                        int screenWidth = (UIUtils.getScreenWidth(PlatformAbility.LIZIZ.getApplication().getApplicationContext()) - UExKt.LIZIZ(32)) - UExKt.LIZIZ(32);
                        int iLIZIZ = UExKt.LIZIZ(8);
                        int i = this.z;
                        int i2 = (screenWidth - (iLIZIZ * (i - 1))) / i;
                        Object value2 = this.x.getValue();
                        Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
                        RecyclerView recyclerView = (RecyclerView) value2;
                        ViewExtensionsKt.makeGone(recyclerView);
                        C555400Ljb c555400Ljb = new C555400Ljb();
                        c555400Ljb.LIZ = i2;
                        c555400Ljb.LIZIZ = i2;
                        this.y = new C555390Lja(c555400Ljb);
                        recyclerView.setLayoutManager(new GridLayoutManager(LJIILJJIL().getContext(), this.z));
                        recyclerView.setAdapter(this.y);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LJIILJJIL(), new ACListenerS40S0100000_2(this, 2570));
                        String conversationId2 = this.f3733t;
                        Intrinsics.checkNotNullParameter(conversationId2, "conversationId");
                        HashMap<String, String> mapLJJJJLI = ConversationExtKt.LJJJJLI(C1723450uqC.LIZ().LJII(conversationId2));
                        mapLJJJJLI.put("enter_from", "chat_setting");
                        C1866710yZG.LJFF("group_favorites_entrance_show", mapLJJJJLI);
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(uiData);
                        Intrinsics.checkNotNullParameter(uiData, "data");
                    }
                };
            }

            @Override // X.AbstractC1832370xfs
            public final boolean LIZIZ(int i, Conversation conversation, String conversationId) {
                Long lValueOf;
                Intrinsics.checkNotNullParameter(conversationId, "conversationId");
                CollectServiceImpl collectServiceImpl = CollectServiceImpl.LIZ;
                if (conversation != null) {
                    lValueOf = Long.valueOf(conversation.getConversationShortId());
                } else {
                    lValueOf = null;
                }
                return collectServiceImpl.LJIIIIZZ(lValueOf);
            }
        });
        linkedHashMap.put("80", new AbstractC1832370xfs() { // from class: X.0Lt5
            @Override // X.InterfaceC1832360xfr
            public final Block<?> LIZ(C0FQ7 uiData, String conversationId) {
                Intrinsics.checkNotNullParameter(uiData, "uiData");
                Intrinsics.checkNotNullParameter(conversationId, "conversationId");
                return new GroupQrV2Block(uiData);
            }

            @Override // X.AbstractC1832370xfs
            public final boolean LIZIZ(int i, Conversation conversation, String conversationId) {
                String conversationId2;
                Intrinsics.checkNotNullParameter(conversationId, "conversationId");
                C531960Kmt c531960Kmt = C531960Kmt.LIZ;
                if (conversation != null) {
                    conversationId2 = conversation.getConversationId();
                } else {
                    conversationId2 = null;
                }
                return ((Boolean) c531960Kmt.LIZIZ(conversationId2, GroupOwnerABConstantsKt.LJIIJJI)).booleanValue();
            }
        });
        linkedHashMap.put("61", new AbstractC1832370xfs() { // from class: X.0vWb
            @Override // X.InterfaceC1832360xfr
            public final Block<?> LIZ(C0FQ7 uiData, String conversationId) {
                Intrinsics.checkNotNullParameter(uiData, "uiData");
                Intrinsics.checkNotNullParameter(conversationId, "conversationId");
                return new CommonSettingTextBlock<C1749260vVp>(uiData) { // from class: X.0vVp
                    @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.block.base.CommonSettingTextBlock, X.AbstractC1755130vfI, X.AbstractC1832320xfn, com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block, androidx.lifecycle.LifecycleEventObserver
                    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                        super.onStateChanged(lifecycleOwner, event);
                    }

                    @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.block.base.CommonSettingTextBlock, X.AbstractC1755130vfI
                    public final void LJJIIZI() {
                        super.LJJIIZI();
                        LJJJ();
                        DuxTextView duxTextViewLJJIL = LJJIL();
                        if (duxTextViewLJJIL != null) {
                            ViewExtensionsKt.LJIIIIZZ(duxTextViewLJJIL);
                        }
                    }

                    @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.block.base.CommonSettingTextBlock
                    public final void LJJIZ() {
                        C1839270xr0.LIZIZ.LJJIIJ(LJIILJJIL().getContext(), this.f3733t);
                    }

                    /* JADX WARN: Removed duplicated region for block: B:18:0x0026  */
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final void LJJJ() {
                        /*
                            r5 = this;
                            com.bytedance.im.core.model.Conversation r4 = r5.LJJIJIIJI()
                            if (r4 != 0) goto L7
                            return
                        L7:
                            com.bytedance.dux.text.DuxTextView r3 = r5.LJJIL()
                            if (r3 == 0) goto L2c
                            com.bytedance.im.core.proto.SpeakPermissionMode r0 = com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt.LJLIIL(r4)
                            if (r0 != 0) goto L31
                            r2 = -1
                        L14:
                            r0 = 1
                            r1 = 2131837436(0x7f1141fc, float:1.9308067E38)
                            if (r2 == r0) goto L29
                            r0 = 2
                            if (r2 == r0) goto L26
                            r0 = 3
                            if (r2 == r0) goto L2d
                            boolean r0 = com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt.LLFFF(r4)
                            if (r0 == 0) goto L29
                        L26:
                            r1 = 2131837437(0x7f1141fd, float:1.930807E38)
                        L29:
                            r3.setText(r1)
                        L2c:
                            return
                        L2d:
                            r1 = 2131837438(0x7f1141fe, float:1.9308071E38)
                            goto L29
                        L31:
                            int[] r1 = X.C1711250uWW.LIZ
                            int r0 = r0.ordinal()
                            r2 = r1[r0]
                            goto L14
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C1749260vVp.LJJJ():void");
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(uiData);
                        Intrinsics.checkNotNullParameter(uiData, "data");
                    }

                    @Override // X.AbstractC1755130vfI, X.InterfaceC1755150vfK
                    public final void onUpdateConversation(Conversation conversation, int i) {
                        Intrinsics.checkNotNullParameter(conversation, "conversation");
                        if (i != 5 && i != 21) {
                            return;
                        }
                        LJJJ();
                    }
                };
            }

            @Override // X.AbstractC1832370xfs
            public final boolean LIZIZ(int i, Conversation conversation, String conversationId) {
                Intrinsics.checkNotNullParameter(conversationId, "conversationId");
                if (conversation == null || !ConversationExtKt.LLILZ(conversation)) {
                    return false;
                }
                return true;
            }
        });
        linkedHashMap.put("67", new AbstractC1832370xfs() { // from class: X.0MI3
            @Override // X.InterfaceC1832360xfr
            public final Block<?> LIZ(C0FQ7 uiData, String conversationId) {
                Intrinsics.checkNotNullParameter(uiData, "uiData");
                Intrinsics.checkNotNullParameter(conversationId, "conversationId");
                return new C0MI5(uiData);
            }

            @Override // X.AbstractC1832370xfs
            public final boolean LIZIZ(int i, Conversation conversation, String conversationId) {
                Intrinsics.checkNotNullParameter(conversationId, "conversationId");
                if (conversation == null || !conversation.isGroupChat() || !((Boolean) GroupOwnerABConstantsKt.LIZJ(conversation, GroupOwnerABConstantsKt.LJ)).booleanValue() || !ImThreadSetting.LIZ()) {
                    return false;
                }
                return true;
            }
        });
        linkedHashMap.put("55", new AbstractC1832370xfs() { // from class: X.0xkL
            @Override // X.InterfaceC1832360xfr
            public final Block<?> LIZ(C0FQ7 uiData, String conversationId) {
                Intrinsics.checkNotNullParameter(uiData, "uiData");
                Intrinsics.checkNotNullParameter(conversationId, "conversationId");
                return new C0FEU(uiData);
            }

            @Override // X.AbstractC1832370xfs
            public final boolean LIZIZ(int i, Conversation conversation, String conversationId) {
                Intrinsics.checkNotNullParameter(conversationId, "conversationId");
                GroupConfigsManager groupConfigsManager = GroupConfigsManager.LIZ;
                return GroupConfigsManager.LLIILZL(conversationId);
            }
        });
        linkedHashMap.put("66", new AbstractC1832370xfs() { // from class: X.0xg1
            @Override // X.InterfaceC1832360xfr
            public final Block<?> LIZ(C0FQ7 uiData, String conversationId) {
                Intrinsics.checkNotNullParameter(uiData, "uiData");
                Intrinsics.checkNotNullParameter(conversationId, "conversationId");
                return new GroupWhoCanShareBlock(uiData);
            }

            @Override // X.AbstractC1832370xfs
            public final boolean LIZIZ(int i, Conversation conversation, String conversationId) {
                Intrinsics.checkNotNullParameter(conversationId, "conversationId");
                if (conversation == null || !ConversationExtKt.LLILZ(conversation)) {
                    return false;
                }
                return ConversationExtKt.LLILL(conversation);
            }
        });
        final AFLambdaS449S0000000_36 aFLambdaS449S0000000_36 = AFLambdaS449S0000000_36.get$arr$(14);
        linkedHashMap.put("2", new AbstractC1832370xfs(aFLambdaS449S0000000_36) { // from class: X.0LpZ
            public final Function2<C0FQ7, String, Block<?>> LIZ;

            /* JADX WARN: Multi-variable type inference failed */
            {
                Intrinsics.checkNotNullParameter(aFLambdaS449S0000000_36, "initializer");
                this.LIZ = aFLambdaS449S0000000_36;
            }

            @Override // X.InterfaceC1832360xfr
            public final Block<?> LIZ(C0FQ7 uiData, String conversationId) {
                Intrinsics.checkNotNullParameter(uiData, "uiData");
                Intrinsics.checkNotNullParameter(conversationId, "conversationId");
                return this.LIZ.invoke(uiData, conversationId);
            }
        });
        final AFLambdaS449S0000000_36 aFLambdaS449S0000000_362 = AFLambdaS449S0000000_36.get$arr$(23);
        linkedHashMap.put("3", new AbstractC1832370xfs(aFLambdaS449S0000000_362) { // from class: X.0LpZ
            public final Function2<C0FQ7, String, Block<?>> LIZ;

            /* JADX WARN: Multi-variable type inference failed */
            {
                Intrinsics.checkNotNullParameter(aFLambdaS449S0000000_362, "initializer");
                this.LIZ = aFLambdaS449S0000000_362;
            }

            @Override // X.InterfaceC1832360xfr
            public final Block<?> LIZ(C0FQ7 uiData, String conversationId) {
                Intrinsics.checkNotNullParameter(uiData, "uiData");
                Intrinsics.checkNotNullParameter(conversationId, "conversationId");
                return this.LIZ.invoke(uiData, conversationId);
            }
        });
        final AFLambdaS447S0000000_34 aFLambdaS447S0000000_34 = AFLambdaS447S0000000_34.get$arr$(7);
        linkedHashMap.put("4", new AbstractC1832370xfs(aFLambdaS447S0000000_34) { // from class: X.0LpZ
            public final Function2<C0FQ7, String, Block<?>> LIZ;

            /* JADX WARN: Multi-variable type inference failed */
            {
                Intrinsics.checkNotNullParameter(aFLambdaS447S0000000_34, "initializer");
                this.LIZ = aFLambdaS447S0000000_34;
            }

            @Override // X.InterfaceC1832360xfr
            public final Block<?> LIZ(C0FQ7 uiData, String conversationId) {
                Intrinsics.checkNotNullParameter(uiData, "uiData");
                Intrinsics.checkNotNullParameter(conversationId, "conversationId");
                return this.LIZ.invoke(uiData, conversationId);
            }
        });
        final AFLambdaS447S0000000_34 aFLambdaS447S0000000_342 = AFLambdaS447S0000000_34.get$arr$(8);
        linkedHashMap.put("6", new AbstractC1832370xfs(aFLambdaS447S0000000_342) { // from class: X.0LpZ
            public final Function2<C0FQ7, String, Block<?>> LIZ;

            /* JADX WARN: Multi-variable type inference failed */
            {
                Intrinsics.checkNotNullParameter(aFLambdaS447S0000000_342, "initializer");
                this.LIZ = aFLambdaS447S0000000_342;
            }

            @Override // X.InterfaceC1832360xfr
            public final Block<?> LIZ(C0FQ7 uiData, String conversationId) {
                Intrinsics.checkNotNullParameter(uiData, "uiData");
                Intrinsics.checkNotNullParameter(conversationId, "conversationId");
                return this.LIZ.invoke(uiData, conversationId);
            }
        });
        final AFLambdaS447S0000000_34 aFLambdaS447S0000000_343 = AFLambdaS447S0000000_34.get$arr$(9);
        linkedHashMap.put("76", new AbstractC1832370xfs(aFLambdaS447S0000000_343) { // from class: X.0LpZ
            public final Function2<C0FQ7, String, Block<?>> LIZ;

            /* JADX WARN: Multi-variable type inference failed */
            {
                Intrinsics.checkNotNullParameter(aFLambdaS447S0000000_343, "initializer");
                this.LIZ = aFLambdaS447S0000000_343;
            }

            @Override // X.InterfaceC1832360xfr
            public final Block<?> LIZ(C0FQ7 uiData, String conversationId) {
                Intrinsics.checkNotNullParameter(uiData, "uiData");
                Intrinsics.checkNotNullParameter(conversationId, "conversationId");
                return this.LIZ.invoke(uiData, conversationId);
            }
        });
        final AFLambdaS449S0000000_36 aFLambdaS449S0000000_363 = AFLambdaS449S0000000_36.get$arr$(29);
        linkedHashMap.put("38", new AbstractC1832370xfs(aFLambdaS449S0000000_363) { // from class: X.0LpZ
            public final Function2<C0FQ7, String, Block<?>> LIZ;

            /* JADX WARN: Multi-variable type inference failed */
            {
                Intrinsics.checkNotNullParameter(aFLambdaS449S0000000_363, "initializer");
                this.LIZ = aFLambdaS449S0000000_363;
            }

            @Override // X.InterfaceC1832360xfr
            public final Block<?> LIZ(C0FQ7 uiData, String conversationId) {
                Intrinsics.checkNotNullParameter(uiData, "uiData");
                Intrinsics.checkNotNullParameter(conversationId, "conversationId");
                return this.LIZ.invoke(uiData, conversationId);
            }
        });
        final AFLambdaS449S0000000_36 aFLambdaS449S0000000_364 = AFLambdaS449S0000000_36.get$arr$(30);
        linkedHashMap.put("39", new AbstractC1832370xfs(aFLambdaS449S0000000_364) { // from class: X.0LpZ
            public final Function2<C0FQ7, String, Block<?>> LIZ;

            /* JADX WARN: Multi-variable type inference failed */
            {
                Intrinsics.checkNotNullParameter(aFLambdaS449S0000000_364, "initializer");
                this.LIZ = aFLambdaS449S0000000_364;
            }

            @Override // X.InterfaceC1832360xfr
            public final Block<?> LIZ(C0FQ7 uiData, String conversationId) {
                Intrinsics.checkNotNullParameter(uiData, "uiData");
                Intrinsics.checkNotNullParameter(conversationId, "conversationId");
                return this.LIZ.invoke(uiData, conversationId);
            }
        });
        final AFLambdaS449S0000000_36 aFLambdaS449S0000000_365 = AFLambdaS449S0000000_36.get$arr$(31);
        linkedHashMap.put("41", new AbstractC1832370xfs(aFLambdaS449S0000000_365) { // from class: X.0LpZ
            public final Function2<C0FQ7, String, Block<?>> LIZ;

            /* JADX WARN: Multi-variable type inference failed */
            {
                Intrinsics.checkNotNullParameter(aFLambdaS449S0000000_365, "initializer");
                this.LIZ = aFLambdaS449S0000000_365;
            }

            @Override // X.InterfaceC1832360xfr
            public final Block<?> LIZ(C0FQ7 uiData, String conversationId) {
                Intrinsics.checkNotNullParameter(uiData, "uiData");
                Intrinsics.checkNotNullParameter(conversationId, "conversationId");
                return this.LIZ.invoke(uiData, conversationId);
            }
        });
        final AFLambdaS449S0000000_36 aFLambdaS449S0000000_366 = AFLambdaS449S0000000_36.get$arr$(32);
        linkedHashMap.put("42", new AbstractC1832370xfs(aFLambdaS449S0000000_366) { // from class: X.0LpZ
            public final Function2<C0FQ7, String, Block<?>> LIZ;

            /* JADX WARN: Multi-variable type inference failed */
            {
                Intrinsics.checkNotNullParameter(aFLambdaS449S0000000_366, "initializer");
                this.LIZ = aFLambdaS449S0000000_366;
            }

            @Override // X.InterfaceC1832360xfr
            public final Block<?> LIZ(C0FQ7 uiData, String conversationId) {
                Intrinsics.checkNotNullParameter(uiData, "uiData");
                Intrinsics.checkNotNullParameter(conversationId, "conversationId");
                return this.LIZ.invoke(uiData, conversationId);
            }
        });
        final AFLambdaS449S0000000_36 aFLambdaS449S0000000_367 = AFLambdaS449S0000000_36.get$arr$(7);
        linkedHashMap.put("43", new AbstractC1832370xfs(aFLambdaS449S0000000_367) { // from class: X.0LpZ
            public final Function2<C0FQ7, String, Block<?>> LIZ;

            /* JADX WARN: Multi-variable type inference failed */
            {
                Intrinsics.checkNotNullParameter(aFLambdaS449S0000000_367, "initializer");
                this.LIZ = aFLambdaS449S0000000_367;
            }

            @Override // X.InterfaceC1832360xfr
            public final Block<?> LIZ(C0FQ7 uiData, String conversationId) {
                Intrinsics.checkNotNullParameter(uiData, "uiData");
                Intrinsics.checkNotNullParameter(conversationId, "conversationId");
                return this.LIZ.invoke(uiData, conversationId);
            }
        });
        final AFLambdaS449S0000000_36 aFLambdaS449S0000000_368 = AFLambdaS449S0000000_36.get$arr$(8);
        linkedHashMap.put("47", new AbstractC1832370xfs(aFLambdaS449S0000000_368) { // from class: X.0LpZ
            public final Function2<C0FQ7, String, Block<?>> LIZ;

            /* JADX WARN: Multi-variable type inference failed */
            {
                Intrinsics.checkNotNullParameter(aFLambdaS449S0000000_368, "initializer");
                this.LIZ = aFLambdaS449S0000000_368;
            }

            @Override // X.InterfaceC1832360xfr
            public final Block<?> LIZ(C0FQ7 uiData, String conversationId) {
                Intrinsics.checkNotNullParameter(uiData, "uiData");
                Intrinsics.checkNotNullParameter(conversationId, "conversationId");
                return this.LIZ.invoke(uiData, conversationId);
            }
        });
        final AFLambdaS449S0000000_36 aFLambdaS449S0000000_369 = AFLambdaS449S0000000_36.get$arr$(9);
        linkedHashMap.put("48", new AbstractC1832370xfs(aFLambdaS449S0000000_369) { // from class: X.0LpZ
            public final Function2<C0FQ7, String, Block<?>> LIZ;

            /* JADX WARN: Multi-variable type inference failed */
            {
                Intrinsics.checkNotNullParameter(aFLambdaS449S0000000_369, "initializer");
                this.LIZ = aFLambdaS449S0000000_369;
            }

            @Override // X.InterfaceC1832360xfr
            public final Block<?> LIZ(C0FQ7 uiData, String conversationId) {
                Intrinsics.checkNotNullParameter(uiData, "uiData");
                Intrinsics.checkNotNullParameter(conversationId, "conversationId");
                return this.LIZ.invoke(uiData, conversationId);
            }
        });
        final AFLambdaS426S0000000_13 aFLambdaS426S0000000_13 = AFLambdaS426S0000000_13.get$arr$(28);
        linkedHashMap.put("51", new AbstractC1832370xfs(aFLambdaS426S0000000_13) { // from class: X.0LpZ
            public final Function2<C0FQ7, String, Block<?>> LIZ;

            /* JADX WARN: Multi-variable type inference failed */
            {
                Intrinsics.checkNotNullParameter(aFLambdaS426S0000000_13, "initializer");
                this.LIZ = aFLambdaS426S0000000_13;
            }

            @Override // X.InterfaceC1832360xfr
            public final Block<?> LIZ(C0FQ7 uiData, String conversationId) {
                Intrinsics.checkNotNullParameter(uiData, "uiData");
                Intrinsics.checkNotNullParameter(conversationId, "conversationId");
                return this.LIZ.invoke(uiData, conversationId);
            }
        });
        final AFLambdaS449S0000000_36 aFLambdaS449S0000000_3610 = AFLambdaS449S0000000_36.get$arr$(10);
        linkedHashMap.put("52", new AbstractC1832370xfs(aFLambdaS449S0000000_3610) { // from class: X.0LpZ
            public final Function2<C0FQ7, String, Block<?>> LIZ;

            /* JADX WARN: Multi-variable type inference failed */
            {
                Intrinsics.checkNotNullParameter(aFLambdaS449S0000000_3610, "initializer");
                this.LIZ = aFLambdaS449S0000000_3610;
            }

            @Override // X.InterfaceC1832360xfr
            public final Block<?> LIZ(C0FQ7 uiData, String conversationId) {
                Intrinsics.checkNotNullParameter(uiData, "uiData");
                Intrinsics.checkNotNullParameter(conversationId, "conversationId");
                return this.LIZ.invoke(uiData, conversationId);
            }
        });
        final AFLambdaS449S0000000_36 aFLambdaS449S0000000_3611 = AFLambdaS449S0000000_36.get$arr$(11);
        linkedHashMap.put("53", new AbstractC1832370xfs(aFLambdaS449S0000000_3611) { // from class: X.0LpZ
            public final Function2<C0FQ7, String, Block<?>> LIZ;

            /* JADX WARN: Multi-variable type inference failed */
            {
                Intrinsics.checkNotNullParameter(aFLambdaS449S0000000_3611, "initializer");
                this.LIZ = aFLambdaS449S0000000_3611;
            }

            @Override // X.InterfaceC1832360xfr
            public final Block<?> LIZ(C0FQ7 uiData, String conversationId) {
                Intrinsics.checkNotNullParameter(uiData, "uiData");
                Intrinsics.checkNotNullParameter(conversationId, "conversationId");
                return this.LIZ.invoke(uiData, conversationId);
            }
        });
        final AFLambdaS426S0000000_13 aFLambdaS426S0000000_132 = AFLambdaS426S0000000_13.get$arr$(29);
        linkedHashMap.put("54", new AbstractC1832370xfs(aFLambdaS426S0000000_132) { // from class: X.0LpZ
            public final Function2<C0FQ7, String, Block<?>> LIZ;

            /* JADX WARN: Multi-variable type inference failed */
            {
                Intrinsics.checkNotNullParameter(aFLambdaS426S0000000_132, "initializer");
                this.LIZ = aFLambdaS426S0000000_132;
            }

            @Override // X.InterfaceC1832360xfr
            public final Block<?> LIZ(C0FQ7 uiData, String conversationId) {
                Intrinsics.checkNotNullParameter(uiData, "uiData");
                Intrinsics.checkNotNullParameter(conversationId, "conversationId");
                return this.LIZ.invoke(uiData, conversationId);
            }
        });
        final AFLambdaS449S0000000_36 aFLambdaS449S0000000_3612 = AFLambdaS449S0000000_36.get$arr$(12);
        linkedHashMap.put("56", new AbstractC1832370xfs(aFLambdaS449S0000000_3612) { // from class: X.0LpZ
            public final Function2<C0FQ7, String, Block<?>> LIZ;

            /* JADX WARN: Multi-variable type inference failed */
            {
                Intrinsics.checkNotNullParameter(aFLambdaS449S0000000_3612, "initializer");
                this.LIZ = aFLambdaS449S0000000_3612;
            }

            @Override // X.InterfaceC1832360xfr
            public final Block<?> LIZ(C0FQ7 uiData, String conversationId) {
                Intrinsics.checkNotNullParameter(uiData, "uiData");
                Intrinsics.checkNotNullParameter(conversationId, "conversationId");
                return this.LIZ.invoke(uiData, conversationId);
            }
        });
        linkedHashMap.put("73", new AbstractC1832370xfs() { // from class: X.0LpV
            @Override // X.InterfaceC1832360xfr
            public final Block<?> LIZ(C0FQ7 uiData, String conversationId) {
                Intrinsics.checkNotNullParameter(uiData, "uiData");
                Intrinsics.checkNotNullParameter(conversationId, "conversationId");
                return new GroupChatSharedAlbumBlock(uiData);
            }

            @Override // X.AbstractC1832370xfs
            public final boolean LIZIZ(int i, Conversation conversation, String conversationId) {
                Long lValueOf;
                Intrinsics.checkNotNullParameter(conversationId, "conversationId");
                if (C559050LpU.LIZ(conversationId)) {
                    CollectServiceImpl collectServiceImpl = CollectServiceImpl.LIZ;
                    if (conversation != null) {
                        lValueOf = Long.valueOf(conversation.getConversationShortId());
                    } else {
                        lValueOf = null;
                    }
                    if (!collectServiceImpl.LJIIIIZZ(lValueOf)) {
                        return true;
                    }
                    return false;
                }
                return false;
            }
        });
        final AFLambdaS449S0000000_36 aFLambdaS449S0000000_3613 = AFLambdaS449S0000000_36.get$arr$(13);
        linkedHashMap.put("57", new AbstractC1832370xfs(aFLambdaS449S0000000_3613) { // from class: X.0LpZ
            public final Function2<C0FQ7, String, Block<?>> LIZ;

            /* JADX WARN: Multi-variable type inference failed */
            {
                Intrinsics.checkNotNullParameter(aFLambdaS449S0000000_3613, "initializer");
                this.LIZ = aFLambdaS449S0000000_3613;
            }

            @Override // X.InterfaceC1832360xfr
            public final Block<?> LIZ(C0FQ7 uiData, String conversationId) {
                Intrinsics.checkNotNullParameter(uiData, "uiData");
                Intrinsics.checkNotNullParameter(conversationId, "conversationId");
                return this.LIZ.invoke(uiData, conversationId);
            }
        });
        final AFLambdaS447S0000000_34 aFLambdaS447S0000000_344 = AFLambdaS447S0000000_34.get$arr$(6);
        linkedHashMap.put(GeckoXAdapter.DEFAULT_BUCKET_ID, new AbstractC1832370xfs(aFLambdaS447S0000000_344) { // from class: X.0LpZ
            public final Function2<C0FQ7, String, Block<?>> LIZ;

            /* JADX WARN: Multi-variable type inference failed */
            {
                Intrinsics.checkNotNullParameter(aFLambdaS447S0000000_344, "initializer");
                this.LIZ = aFLambdaS447S0000000_344;
            }

            @Override // X.InterfaceC1832360xfr
            public final Block<?> LIZ(C0FQ7 uiData, String conversationId) {
                Intrinsics.checkNotNullParameter(uiData, "uiData");
                Intrinsics.checkNotNullParameter(conversationId, "conversationId");
                return this.LIZ.invoke(uiData, conversationId);
            }
        });
        final AFLambdaS449S0000000_36 aFLambdaS449S0000000_3614 = AFLambdaS449S0000000_36.get$arr$(15);
        linkedHashMap.put("10", new AbstractC1832370xfs(aFLambdaS449S0000000_3614) { // from class: X.0LpZ
            public final Function2<C0FQ7, String, Block<?>> LIZ;

            /* JADX WARN: Multi-variable type inference failed */
            {
                Intrinsics.checkNotNullParameter(aFLambdaS449S0000000_3614, "initializer");
                this.LIZ = aFLambdaS449S0000000_3614;
            }

            @Override // X.InterfaceC1832360xfr
            public final Block<?> LIZ(C0FQ7 uiData, String conversationId) {
                Intrinsics.checkNotNullParameter(uiData, "uiData");
                Intrinsics.checkNotNullParameter(conversationId, "conversationId");
                return this.LIZ.invoke(uiData, conversationId);
            }
        });
        final AFLambdaS449S0000000_36 aFLambdaS449S0000000_3615 = AFLambdaS449S0000000_36.get$arr$(16);
        linkedHashMap.put("11", new AbstractC1832370xfs(aFLambdaS449S0000000_3615) { // from class: X.0LpZ
            public final Function2<C0FQ7, String, Block<?>> LIZ;

            /* JADX WARN: Multi-variable type inference failed */
            {
                Intrinsics.checkNotNullParameter(aFLambdaS449S0000000_3615, "initializer");
                this.LIZ = aFLambdaS449S0000000_3615;
            }

            @Override // X.InterfaceC1832360xfr
            public final Block<?> LIZ(C0FQ7 uiData, String conversationId) {
                Intrinsics.checkNotNullParameter(uiData, "uiData");
                Intrinsics.checkNotNullParameter(conversationId, "conversationId");
                return this.LIZ.invoke(uiData, conversationId);
            }
        });
        linkedHashMap.put("13", new AbstractC1832370xfs() { // from class: X.0Lu9
            @Override // X.InterfaceC1832360xfr
            public final Block<?> LIZ(C0FQ7 uiData, String conversationId) {
                Intrinsics.checkNotNullParameter(uiData, "uiData");
                Intrinsics.checkNotNullParameter(conversationId, "conversationId");
                if (IMMsgSupportBubbleExp.LIZ()) {
                    return new CommonSettingTextBlock<C561910Lu6>(uiData) { // from class: X.0Lu6
                        @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.block.base.CommonSettingTextBlock, X.AbstractC1755130vfI, X.AbstractC1832320xfn, com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block, androidx.lifecycle.LifecycleEventObserver
                        public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                            super.onStateChanged(lifecycleOwner, event);
                        }

                        @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.block.base.CommonSettingTextBlock, X.AbstractC1755130vfI
                        public final void LJJIIZI() {
                            super.LJJIIZI();
                            DuxTextView duxTextViewLJJIJLIJ = LJJIJLIJ();
                            if (duxTextViewLJJIJLIJ != null) {
                                duxTextViewLJJIJLIJ.setText(C1740710vI2.LIZJ().getString(R.string.__res_0x7f113c61));
                            }
                            C1754270vdu.LIZIZ().LJJLIIIJ("chat_setting_item_show", "background_setting", LJJJ());
                        }

                        @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.block.base.CommonSettingTextBlock
                        public final void LJJIZ() {
                            C1754270vdu.LIZIZ().LJIL(LJJI(), this.f3733t, LJJJ());
                            C1754270vdu.LIZIZ().LJJLIIIJ("chat_setting_item_click", "background_setting", LJJJ());
                        }

                        public final HashMap<String, String> LJJJ() {
                            HashMap<String, String> map = new HashMap<>();
                            map.put("enter_from", "chat_setting");
                            map.put("chat_type", ConversationExtKt.LJJLIIIJJIZ(LJJIJIIJI()));
                            map.put("conversation_id", this.f3733t);
                            return map;
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(uiData);
                            Intrinsics.checkNotNullParameter(uiData, "data");
                        }
                    };
                }
                return new C0FSZ(uiData);
            }
        });
        final AFLambdaS449S0000000_36 aFLambdaS449S0000000_3616 = AFLambdaS449S0000000_36.get$arr$(17);
        linkedHashMap.put("82", new AbstractC1832370xfs(aFLambdaS449S0000000_3616) { // from class: X.0LpZ
            public final Function2<C0FQ7, String, Block<?>> LIZ;

            /* JADX WARN: Multi-variable type inference failed */
            {
                Intrinsics.checkNotNullParameter(aFLambdaS449S0000000_3616, "initializer");
                this.LIZ = aFLambdaS449S0000000_3616;
            }

            @Override // X.InterfaceC1832360xfr
            public final Block<?> LIZ(C0FQ7 uiData, String conversationId) {
                Intrinsics.checkNotNullParameter(uiData, "uiData");
                Intrinsics.checkNotNullParameter(conversationId, "conversationId");
                return this.LIZ.invoke(uiData, conversationId);
            }
        });
        final AFLambdaS449S0000000_36 aFLambdaS449S0000000_3617 = AFLambdaS449S0000000_36.get$arr$(18);
        linkedHashMap.put("74", new AbstractC1832370xfs(aFLambdaS449S0000000_3617) { // from class: X.0LpZ
            public final Function2<C0FQ7, String, Block<?>> LIZ;

            /* JADX WARN: Multi-variable type inference failed */
            {
                Intrinsics.checkNotNullParameter(aFLambdaS449S0000000_3617, "initializer");
                this.LIZ = aFLambdaS449S0000000_3617;
            }

            @Override // X.InterfaceC1832360xfr
            public final Block<?> LIZ(C0FQ7 uiData, String conversationId) {
                Intrinsics.checkNotNullParameter(uiData, "uiData");
                Intrinsics.checkNotNullParameter(conversationId, "conversationId");
                return this.LIZ.invoke(uiData, conversationId);
            }
        });
        final AFLambdaS449S0000000_36 aFLambdaS449S0000000_3618 = AFLambdaS449S0000000_36.get$arr$(19);
        linkedHashMap.put("35", new AbstractC1832370xfs(aFLambdaS449S0000000_3618) { // from class: X.0LpZ
            public final Function2<C0FQ7, String, Block<?>> LIZ;

            /* JADX WARN: Multi-variable type inference failed */
            {
                Intrinsics.checkNotNullParameter(aFLambdaS449S0000000_3618, "initializer");
                this.LIZ = aFLambdaS449S0000000_3618;
            }

            @Override // X.InterfaceC1832360xfr
            public final Block<?> LIZ(C0FQ7 uiData, String conversationId) {
                Intrinsics.checkNotNullParameter(uiData, "uiData");
                Intrinsics.checkNotNullParameter(conversationId, "conversationId");
                return this.LIZ.invoke(uiData, conversationId);
            }
        });
        final AFLambdaS449S0000000_36 aFLambdaS449S0000000_3619 = AFLambdaS449S0000000_36.get$arr$(20);
        linkedHashMap.put("32", new AbstractC1832370xfs(aFLambdaS449S0000000_3619) { // from class: X.0LpZ
            public final Function2<C0FQ7, String, Block<?>> LIZ;

            /* JADX WARN: Multi-variable type inference failed */
            {
                Intrinsics.checkNotNullParameter(aFLambdaS449S0000000_3619, "initializer");
                this.LIZ = aFLambdaS449S0000000_3619;
            }

            @Override // X.InterfaceC1832360xfr
            public final Block<?> LIZ(C0FQ7 uiData, String conversationId) {
                Intrinsics.checkNotNullParameter(uiData, "uiData");
                Intrinsics.checkNotNullParameter(conversationId, "conversationId");
                return this.LIZ.invoke(uiData, conversationId);
            }
        });
        final AFLambdaS449S0000000_36 aFLambdaS449S0000000_3620 = AFLambdaS449S0000000_36.get$arr$(21);
        linkedHashMap.put("29", new AbstractC1832370xfs(aFLambdaS449S0000000_3620) { // from class: X.0LpZ
            public final Function2<C0FQ7, String, Block<?>> LIZ;

            /* JADX WARN: Multi-variable type inference failed */
            {
                Intrinsics.checkNotNullParameter(aFLambdaS449S0000000_3620, "initializer");
                this.LIZ = aFLambdaS449S0000000_3620;
            }

            @Override // X.InterfaceC1832360xfr
            public final Block<?> LIZ(C0FQ7 uiData, String conversationId) {
                Intrinsics.checkNotNullParameter(uiData, "uiData");
                Intrinsics.checkNotNullParameter(conversationId, "conversationId");
                return this.LIZ.invoke(uiData, conversationId);
            }
        });
        final AFLambdaS426S0000000_13 aFLambdaS426S0000000_133 = AFLambdaS426S0000000_13.get$arr$(30);
        linkedHashMap.put("28", new AbstractC1832370xfs(aFLambdaS426S0000000_133) { // from class: X.0LpZ
            public final Function2<C0FQ7, String, Block<?>> LIZ;

            /* JADX WARN: Multi-variable type inference failed */
            {
                Intrinsics.checkNotNullParameter(aFLambdaS426S0000000_133, "initializer");
                this.LIZ = aFLambdaS426S0000000_133;
            }

            @Override // X.InterfaceC1832360xfr
            public final Block<?> LIZ(C0FQ7 uiData, String conversationId) {
                Intrinsics.checkNotNullParameter(uiData, "uiData");
                Intrinsics.checkNotNullParameter(conversationId, "conversationId");
                return this.LIZ.invoke(uiData, conversationId);
            }
        });
        final AFLambdaS426S0000000_13 aFLambdaS426S0000000_134 = AFLambdaS426S0000000_13.get$arr$(31);
        linkedHashMap.put("27", new AbstractC1832370xfs(aFLambdaS426S0000000_134) { // from class: X.0LpZ
            public final Function2<C0FQ7, String, Block<?>> LIZ;

            /* JADX WARN: Multi-variable type inference failed */
            {
                Intrinsics.checkNotNullParameter(aFLambdaS426S0000000_134, "initializer");
                this.LIZ = aFLambdaS426S0000000_134;
            }

            @Override // X.InterfaceC1832360xfr
            public final Block<?> LIZ(C0FQ7 uiData, String conversationId) {
                Intrinsics.checkNotNullParameter(uiData, "uiData");
                Intrinsics.checkNotNullParameter(conversationId, "conversationId");
                return this.LIZ.invoke(uiData, conversationId);
            }
        });
        final AFLambdaS449S0000000_36 aFLambdaS449S0000000_3621 = AFLambdaS449S0000000_36.get$arr$(22);
        linkedHashMap.put("23", new AbstractC1832370xfs(aFLambdaS449S0000000_3621) { // from class: X.0LpZ
            public final Function2<C0FQ7, String, Block<?>> LIZ;

            /* JADX WARN: Multi-variable type inference failed */
            {
                Intrinsics.checkNotNullParameter(aFLambdaS449S0000000_3621, "initializer");
                this.LIZ = aFLambdaS449S0000000_3621;
            }

            @Override // X.InterfaceC1832360xfr
            public final Block<?> LIZ(C0FQ7 uiData, String conversationId) {
                Intrinsics.checkNotNullParameter(uiData, "uiData");
                Intrinsics.checkNotNullParameter(conversationId, "conversationId");
                return this.LIZ.invoke(uiData, conversationId);
            }
        });
        final AFLambdaS449S0000000_36 aFLambdaS449S0000000_3622 = AFLambdaS449S0000000_36.get$arr$(24);
        linkedHashMap.put("22", new AbstractC1832370xfs(aFLambdaS449S0000000_3622) { // from class: X.0LpZ
            public final Function2<C0FQ7, String, Block<?>> LIZ;

            /* JADX WARN: Multi-variable type inference failed */
            {
                Intrinsics.checkNotNullParameter(aFLambdaS449S0000000_3622, "initializer");
                this.LIZ = aFLambdaS449S0000000_3622;
            }

            @Override // X.InterfaceC1832360xfr
            public final Block<?> LIZ(C0FQ7 uiData, String conversationId) {
                Intrinsics.checkNotNullParameter(uiData, "uiData");
                Intrinsics.checkNotNullParameter(conversationId, "conversationId");
                return this.LIZ.invoke(uiData, conversationId);
            }
        });
        final AFLambdaS449S0000000_36 aFLambdaS449S0000000_3623 = AFLambdaS449S0000000_36.get$arr$(25);
        linkedHashMap.put("21", new AbstractC1832370xfs(aFLambdaS449S0000000_3623) { // from class: X.0LpZ
            public final Function2<C0FQ7, String, Block<?>> LIZ;

            /* JADX WARN: Multi-variable type inference failed */
            {
                Intrinsics.checkNotNullParameter(aFLambdaS449S0000000_3623, "initializer");
                this.LIZ = aFLambdaS449S0000000_3623;
            }

            @Override // X.InterfaceC1832360xfr
            public final Block<?> LIZ(C0FQ7 uiData, String conversationId) {
                Intrinsics.checkNotNullParameter(uiData, "uiData");
                Intrinsics.checkNotNullParameter(conversationId, "conversationId");
                return this.LIZ.invoke(uiData, conversationId);
            }
        });
        final AFLambdaS426S0000000_13 aFLambdaS426S0000000_135 = AFLambdaS426S0000000_13.get$arr$(32);
        linkedHashMap.put("20", new AbstractC1832370xfs(aFLambdaS426S0000000_135) { // from class: X.0LpZ
            public final Function2<C0FQ7, String, Block<?>> LIZ;

            /* JADX WARN: Multi-variable type inference failed */
            {
                Intrinsics.checkNotNullParameter(aFLambdaS426S0000000_135, "initializer");
                this.LIZ = aFLambdaS426S0000000_135;
            }

            @Override // X.InterfaceC1832360xfr
            public final Block<?> LIZ(C0FQ7 uiData, String conversationId) {
                Intrinsics.checkNotNullParameter(uiData, "uiData");
                Intrinsics.checkNotNullParameter(conversationId, "conversationId");
                return this.LIZ.invoke(uiData, conversationId);
            }
        });
        final AFLambdaS449S0000000_36 aFLambdaS449S0000000_3624 = AFLambdaS449S0000000_36.get$arr$(26);
        linkedHashMap.put("18", new AbstractC1832370xfs(aFLambdaS449S0000000_3624) { // from class: X.0LpZ
            public final Function2<C0FQ7, String, Block<?>> LIZ;

            /* JADX WARN: Multi-variable type inference failed */
            {
                Intrinsics.checkNotNullParameter(aFLambdaS449S0000000_3624, "initializer");
                this.LIZ = aFLambdaS449S0000000_3624;
            }

            @Override // X.InterfaceC1832360xfr
            public final Block<?> LIZ(C0FQ7 uiData, String conversationId) {
                Intrinsics.checkNotNullParameter(uiData, "uiData");
                Intrinsics.checkNotNullParameter(conversationId, "conversationId");
                return this.LIZ.invoke(uiData, conversationId);
            }
        });
        final AFLambdaS449S0000000_36 aFLambdaS449S0000000_3625 = AFLambdaS449S0000000_36.get$arr$(27);
        linkedHashMap.put("17", new AbstractC1832370xfs(aFLambdaS449S0000000_3625) { // from class: X.0LpZ
            public final Function2<C0FQ7, String, Block<?>> LIZ;

            /* JADX WARN: Multi-variable type inference failed */
            {
                Intrinsics.checkNotNullParameter(aFLambdaS449S0000000_3625, "initializer");
                this.LIZ = aFLambdaS449S0000000_3625;
            }

            @Override // X.InterfaceC1832360xfr
            public final Block<?> LIZ(C0FQ7 uiData, String conversationId) {
                Intrinsics.checkNotNullParameter(uiData, "uiData");
                Intrinsics.checkNotNullParameter(conversationId, "conversationId");
                return this.LIZ.invoke(uiData, conversationId);
            }
        });
        final AFLambdaS426S0000000_13 aFLambdaS426S0000000_136 = AFLambdaS426S0000000_13.get$arr$(33);
        linkedHashMap.put("16", new AbstractC1832370xfs(aFLambdaS426S0000000_136) { // from class: X.0LpZ
            public final Function2<C0FQ7, String, Block<?>> LIZ;

            /* JADX WARN: Multi-variable type inference failed */
            {
                Intrinsics.checkNotNullParameter(aFLambdaS426S0000000_136, "initializer");
                this.LIZ = aFLambdaS426S0000000_136;
            }

            @Override // X.InterfaceC1832360xfr
            public final Block<?> LIZ(C0FQ7 uiData, String conversationId) {
                Intrinsics.checkNotNullParameter(uiData, "uiData");
                Intrinsics.checkNotNullParameter(conversationId, "conversationId");
                return this.LIZ.invoke(uiData, conversationId);
            }
        });
        final AFLambdaS449S0000000_36 aFLambdaS449S0000000_3626 = AFLambdaS449S0000000_36.get$arr$(28);
        linkedHashMap.put("15", new AbstractC1832370xfs(aFLambdaS449S0000000_3626) { // from class: X.0LpZ
            public final Function2<C0FQ7, String, Block<?>> LIZ;

            /* JADX WARN: Multi-variable type inference failed */
            {
                Intrinsics.checkNotNullParameter(aFLambdaS449S0000000_3626, "initializer");
                this.LIZ = aFLambdaS449S0000000_3626;
            }

            @Override // X.InterfaceC1832360xfr
            public final Block<?> LIZ(C0FQ7 uiData, String conversationId) {
                Intrinsics.checkNotNullParameter(uiData, "uiData");
                Intrinsics.checkNotNullParameter(conversationId, "conversationId");
                return this.LIZ.invoke(uiData, conversationId);
            }
        });
        linkedHashMap.put("87", new AbstractC1832370xfs() { // from class: X.0LsT
            @Override // X.InterfaceC1832360xfr
            public final Block<?> LIZ(final C0FQ7 uiData, String conversationId) {
                Intrinsics.checkNotNullParameter(uiData, "uiData");
                Intrinsics.checkNotNullParameter(conversationId, "conversationId");
                return new CommonSettingTextBlock<C561900Lu5>(uiData) { // from class: X.0Lu5
                    @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.block.base.CommonSettingTextBlock, X.AbstractC1755130vfI, X.AbstractC1832320xfn, com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block, androidx.lifecycle.LifecycleEventObserver
                    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                        super.onStateChanged(lifecycleOwner, event);
                    }

                    @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.block.base.CommonSettingTextBlock, X.AbstractC1755130vfI
                    public final void LJJIIZI() {
                        super.LJJIIZI();
                        DuxTextView duxTextViewLJJIJLIJ = LJJIJLIJ();
                        if (duxTextViewLJJIJLIJ != null) {
                            duxTextViewLJJIJLIJ.setText(C1740710vI2.LIZJ().getString(R.string.__res_0x7f113c63));
                        }
                        C1754270vdu.LIZIZ().LJJLIIIJ("chat_setting_item_show", "bubble_setting", LJJJ());
                    }

                    public final HashMap<String, String> LJJJ() {
                        HashMap<String, String> map = new HashMap<>();
                        map.put("enter_from", "chat_setting");
                        map.put("chat_type", ConversationExtKt.LJJLIIIJJIZ(LJJIJIIJI()));
                        map.put("conversation_id", this.f3733t);
                        return map;
                    }

                    @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.block.base.CommonSettingTextBlock
                    public final void LJJIZ() {
                        Long lValueOf;
                        IChatRoomService iChatRoomServiceLIZIZ = C1754270vdu.LIZIZ();
                        Context contextLJJI = LJJI();
                        Conversation conversationLJJIJIIJI = LJJIJIIJI();
                        String conversationId2 = null;
                        if (conversationLJJIJIIJI != null) {
                            lValueOf = Long.valueOf(conversationLJJIJIIJI.getConversationShortId());
                        } else {
                            lValueOf = null;
                        }
                        String strValueOf = String.valueOf(lValueOf);
                        HashMap<String, String> map = new HashMap<>();
                        map.put("enter_from", "chat_setting");
                        Conversation conversationLJJIJIIJI2 = LJJIJIIJI();
                        if (conversationLJJIJIIJI2 != null) {
                            conversationId2 = conversationLJJIJIIJI2.getConversationId();
                        }
                        map.put("conversation_id", String.valueOf(conversationId2));
                        map.put("is_group_con", ProfileManager.VERSION);
                        iChatRoomServiceLIZIZ.LJJIJL(contextLJJI, strValueOf, map);
                        C1754270vdu.LIZIZ().LJJLIIIJ("chat_setting_item_click", "bubble_setting", LJJJ());
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(uiData);
                        Intrinsics.checkNotNullParameter(uiData, "data");
                    }
                };
            }

            @Override // X.AbstractC1832370xfs
            public final boolean LIZIZ(int i, Conversation conversation, String conversationId) {
                Intrinsics.checkNotNullParameter(conversationId, "conversationId");
                if (IMMsgSupportBubbleExp.LIZ() && !IMMsgSupportBubbleExp.LIZJ()) {
                    return true;
                }
                return false;
            }
        });
        linkedHashMap.put("88", new AbstractC1832370xfs() { // from class: X.0vWc
            @Override // X.InterfaceC1832360xfr
            public final Block<?> LIZ(C0FQ7 uiData, String conversationId) {
                Intrinsics.checkNotNullParameter(uiData, "uiData");
                Intrinsics.checkNotNullParameter(conversationId, "conversationId");
                return new GroupAgreementBlock(uiData);
            }

            @Override // X.AbstractC1832370xfs
            public final boolean LIZIZ(int i, Conversation conversation, String conversationId) {
                Intrinsics.checkNotNullParameter(conversationId, "conversationId");
                if (IMPublicGroupAgreementEntryExp.LIZ() == 1 || IMPublicGroupAgreementEntryExp.LIZ() == 4) {
                    return true;
                }
                return false;
            }
        });
    }
}
