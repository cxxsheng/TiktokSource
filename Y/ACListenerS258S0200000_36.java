package Y;

import X.C05NZ;
import X.C0BPA;
import X.C0FWD;
import X.C1726060uuP;
import X.C1745020vOz;
import X.C1748690vUu;
import X.C1831510xeU;
import X.C1831560xeZ;
import X.C1833240xhH;
import X.C1840280xsd;
import X.C1848000y55;
import X.C1848800y6N;
import X.C1866710yZG;
import X.C1996407l9;
import X.C23556094t;
import X.C368400EPr;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.Editable;
import android.view.View;
import androidx.appcompat.widget.SwitchCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.android.xr.xrsdk_api.base.permission.PermissionRequestCallback;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.ies.dmt.ui.dialog.DmtDialog;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.ezpermission.EzPermission;
import com.bytedance.ies.ezpermission.core.EzPermissionRequestBuilder;
import com.bytedance.ies.ezpermission.core.PermissionResultListener;
import com.bytedance.im.core.model.Conversation;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.im.group.impl.business.create.publc.PublicGroupCreateRouteAction;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.model.DialogMobEventModel;
import com.ss.android.ugc.aweme.im.sdk.group.view.PublicGroupMsgReminderSettingDialog;
import com.ss.android.ugc.aweme.im.sdk.privatemessagemanagement.api.KeyWordReplyListResponse;
import com.ss.android.ugc.aweme.im.sdk.privatemessagemanagement.api.PrivateChatManagementApi;
import com.ss.android.ugc.aweme.im.sdk.privatemessagemanagement.dialog.KeyWordReplyDeleteDialog;
import com.ss.android.ugc.aweme.im.sdk.privatemessagemanagement.model.KeyWordReplyInfo;
import com.ss.android.ugc.aweme.im.sdk.relations.CloseFriendsGuideTopWindowLongClickRoute;
import com.ss.android.ugc.aweme.im.sdk.relations.VirtualAvatarEntryTopWindowLongClickRoute;
import com.ss.android.ugc.aweme.im.sdk.relations.adapter.VirtualAvatarEntryViewHolder;
import com.ss.android.ugc.aweme.im.sdk.relations.newpanel.feedmore.cell.ShareButtonCellRender;
import com.ss.android.ugc.aweme.im.sdk.relations.viewholder.VirtualSelfViewHolder;
import com.ss.android.ugc.rxretrofit.ApiObserver;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public class ACListenerS258S0200000_36 implements DialogInterface.OnClickListener {
    public final int $t;
    public Object l0;
    public Object l1;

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
            case 4:
                onClick$4(this, dialogInterface, i);
                break;
            case 5:
                onClick$5(this, dialogInterface, i);
                break;
            case 6:
                onClick$6(this, dialogInterface, i);
                break;
            case 7:
                onClick$7(this, dialogInterface, i);
                break;
            case 8:
                onClick$8(this, dialogInterface, i);
                break;
            case 9:
                onClick$9(this, dialogInterface, i);
                break;
            case 10:
                onClick$10(this, dialogInterface, i);
                break;
        }
    }

    public ACListenerS258S0200000_36(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }

    public static final void onClick$3(ACListenerS258S0200000_36 aCListenerS258S0200000_36, DialogInterface dialogInterface, int i) {
        Conversation conversation;
        SwitchCompat switchCompat = (SwitchCompat) aCListenerS258S0200000_36.l0;
        PublicGroupMsgReminderSettingDialog.PublicGroupMsgPartRemindController publicGroupMsgPartRemindController = ((PublicGroupMsgReminderSettingDialog) aCListenerS258S0200000_36.l1).controller;
        boolean z = false;
        if (publicGroupMsgPartRemindController != null && (conversation = publicGroupMsgPartRemindController.LIZLLL) != null && conversation.isFolded()) {
            z = true;
        }
        switchCompat.setChecked(z);
        dialogInterface.dismiss();
    }

    public static final void onClick$0(ACListenerS258S0200000_36 aCListenerS258S0200000_36, DialogInterface dialogInterface, int i) {
        EzPermissionRequestBuilder ezPermissionRequestBuilderWith = EzPermission.with((Activity) aCListenerS258S0200000_36.l0, TokenCert.Companion.with("bpea-bpea_permission_av_call"));
        ezPermissionRequestBuilderWith.permissions("android.permission.BLUETOOTH_CONNECT");
        final PermissionRequestCallback permissionRequestCallback = (PermissionRequestCallback) aCListenerS258S0200000_36.l1;
        ezPermissionRequestBuilderWith.request(new PermissionResultListener() { // from class: X.0xSy
            @Override // com.bytedance.ies.ezpermission.core.PermissionResultListener
            public final void onResult(boolean z, List<String> grantedList, List<String> deniedList) {
                Intrinsics.checkNotNullParameter(grantedList, "grantedList");
                Intrinsics.checkNotNullParameter(deniedList, "deniedList");
                permissionRequestCallback.onGranted();
            }
        });
    }

    public static final void onClick$4(ACListenerS258S0200000_36 aCListenerS258S0200000_36, DialogInterface dialogInterface, int i) {
        DmtStatusView dmtStatusView = ((PublicGroupMsgReminderSettingDialog) aCListenerS258S0200000_36.l0).statusView;
        if (dmtStatusView != null) {
            dmtStatusView.setVisibility(0);
        }
        DmtStatusView dmtStatusView2 = ((PublicGroupMsgReminderSettingDialog) aCListenerS258S0200000_36.l0).statusView;
        if (dmtStatusView2 != null) {
            dmtStatusView2.showLoading();
        }
        PublicGroupMsgReminderSettingDialog publicGroupMsgReminderSettingDialog = (PublicGroupMsgReminderSettingDialog) aCListenerS258S0200000_36.l0;
        PublicGroupMsgReminderSettingDialog.PublicGroupMsgPartRemindController publicGroupMsgPartRemindController = publicGroupMsgReminderSettingDialog.controller;
        if (publicGroupMsgPartRemindController != null) {
            publicGroupMsgPartRemindController.LJI((View) aCListenerS258S0200000_36.l1, publicGroupMsgReminderSettingDialog.enterFrom);
        }
    }

    public static final void onClick$6(ACListenerS258S0200000_36 aCListenerS258S0200000_36, DialogInterface dialogInterface, int i) {
        int i2;
        C1848000y55.LIZ();
        Context context = (Context) aCListenerS258S0200000_36.l0;
        if (PlatformAbility.LIZIZ.getXrtcAwemeService().LJJJ()) {
            i2 = R.string.__res_0x7f113d23;
        } else {
            i2 = R.string.__res_0x7f113d22;
        }
        C1745020vOz.LJII(context, i2, 0, 12);
        DmtDialog dmtDialog = ((VirtualAvatarEntryTopWindowLongClickRoute) aCListenerS258S0200000_36.l1).dialog;
        if (dmtDialog != null) {
            dmtDialog.dismiss();
        }
        ((VirtualAvatarEntryTopWindowLongClickRoute) aCListenerS258S0200000_36.l1).dialog = null;
    }

    public static final void onClick$7(ACListenerS258S0200000_36 aCListenerS258S0200000_36, DialogInterface dialogInterface, int i) {
        int i2;
        C1848000y55.LIZ();
        Context context = (Context) aCListenerS258S0200000_36.l0;
        if (PlatformAbility.LIZIZ.getXrtcAwemeService().LJJJ()) {
            i2 = R.string.__res_0x7f113d23;
        } else {
            i2 = R.string.__res_0x7f113d22;
        }
        C1745020vOz.LJII(context, i2, 0, 12);
        DmtDialog dmtDialog = ((VirtualAvatarEntryViewHolder) aCListenerS258S0200000_36.l1).l;
        if (dmtDialog != null) {
            dmtDialog.dismiss();
        }
        ((VirtualAvatarEntryViewHolder) aCListenerS258S0200000_36.l1).l = null;
    }

    public static final void onClick$8(ACListenerS258S0200000_36 aCListenerS258S0200000_36, DialogInterface dialogInterface, int i) {
        int i2;
        ShareButtonCellRender shareButtonCellRender = (ShareButtonCellRender) aCListenerS258S0200000_36.l0;
        C05NZ c05nz = (C05NZ) aCListenerS258S0200000_36.l1;
        shareButtonCellRender.getClass();
        Editable text = c05nz.LIZ.getText();
        if (text != null && text.length() != 0) {
            i2 = 0;
        } else {
            i2 = 1;
        }
        C1840280xsd.LIZIZ("cancel", String.valueOf(i2 ^ 1));
        dialogInterface.dismiss();
    }

    public static final void onClick$9(ACListenerS258S0200000_36 aCListenerS258S0200000_36, DialogInterface dialogInterface, int i) {
        int i2;
        C1848000y55.LIZ();
        Context context = (Context) aCListenerS258S0200000_36.l0;
        if (PlatformAbility.LIZIZ.getXrtcAwemeService().LJJJ()) {
            i2 = R.string.__res_0x7f113d23;
        } else {
            i2 = R.string.__res_0x7f113d22;
        }
        C1745020vOz.LJII(context, i2, 0, 12);
        DmtDialog dmtDialog = ((VirtualSelfViewHolder) aCListenerS258S0200000_36.l1).f10843O;
        if (dmtDialog != null) {
            dmtDialog.dismiss();
        }
        ((VirtualSelfViewHolder) aCListenerS258S0200000_36.l1).f10843O = null;
    }

    public static final void onClick$1(ACListenerS258S0200000_36 aCListenerS258S0200000_36, DialogInterface dialogInterface, int i) {
        String strLIZIZ;
        String strLIZ;
        String strLIZ2;
        DialogMobEventModel dialogMobEventModelLIZ;
        DialogMobEventModel dialogMobEventModelLIZ2;
        DialogMobEventModel dialogMobEventModelLIZ3;
        String strLIZIZ2;
        if (dialogInterface != null) {
            dialogInterface.dismiss();
        }
        C0FWD c0fwd = (C0FWD) aCListenerS258S0200000_36.l0;
        Map<String, String> mapLIZIZ = null;
        if (c0fwd != null) {
            strLIZIZ = c0fwd.LIZIZ();
        } else {
            strLIZIZ = null;
        }
        if (C1748690vUu.LIZ(strLIZIZ)) {
            C1833240xhH c1833240xhH = PublicGroupCreateRouteAction.Companion;
            C0FWD c0fwd2 = (C0FWD) aCListenerS258S0200000_36.l0;
            if (c0fwd2 != null) {
                strLIZIZ2 = c0fwd2.LIZIZ();
            } else {
                strLIZIZ2 = null;
            }
            Bundle bundle = (Bundle) aCListenerS258S0200000_36.l1;
            c1833240xhH.getClass();
            C1726060uuP.LIZJ(C1833240xhH.LIZ(bundle, strLIZIZ2), null, "smart_router");
        }
        C0FWD c0fwd3 = (C0FWD) aCListenerS258S0200000_36.l0;
        if (c0fwd3 != null && (dialogMobEventModelLIZ3 = c0fwd3.LIZ()) != null) {
            strLIZ = dialogMobEventModelLIZ3.LIZ();
        } else {
            strLIZ = null;
        }
        if (C1748690vUu.LIZ(strLIZ)) {
            C0FWD c0fwd4 = (C0FWD) aCListenerS258S0200000_36.l0;
            if (c0fwd4 != null && (dialogMobEventModelLIZ2 = c0fwd4.LIZ()) != null) {
                strLIZ2 = dialogMobEventModelLIZ2.LIZ();
            } else {
                strLIZ2 = null;
            }
            C0FWD c0fwd5 = (C0FWD) aCListenerS258S0200000_36.l0;
            if (c0fwd5 != null && (dialogMobEventModelLIZ = c0fwd5.LIZ()) != null) {
                mapLIZIZ = dialogMobEventModelLIZ.LIZIZ();
            }
            C1866710yZG.LJFF(strLIZ2, mapLIZIZ);
        }
    }

    public static final void onClick$2(ACListenerS258S0200000_36 aCListenerS258S0200000_36, DialogInterface dialogInterface, int i) {
        String strLIZIZ;
        String strLIZ;
        String strLIZ2;
        DialogMobEventModel dialogMobEventModelLIZ;
        DialogMobEventModel dialogMobEventModelLIZ2;
        DialogMobEventModel dialogMobEventModelLIZ3;
        String strLIZIZ2;
        C0FWD c0fwd = (C0FWD) aCListenerS258S0200000_36.l0;
        Map<String, String> mapLIZIZ = null;
        if (c0fwd != null) {
            strLIZIZ = c0fwd.LIZIZ();
        } else {
            strLIZIZ = null;
        }
        if (C1748690vUu.LIZ(strLIZIZ)) {
            C1833240xhH c1833240xhH = PublicGroupCreateRouteAction.Companion;
            C0FWD c0fwd2 = (C0FWD) aCListenerS258S0200000_36.l0;
            if (c0fwd2 != null) {
                strLIZIZ2 = c0fwd2.LIZIZ();
            } else {
                strLIZIZ2 = null;
            }
            Bundle bundle = (Bundle) aCListenerS258S0200000_36.l1;
            c1833240xhH.getClass();
            C1726060uuP.LIZJ(C1833240xhH.LIZ(bundle, strLIZIZ2), null, "smart_router");
        }
        C0FWD c0fwd3 = (C0FWD) aCListenerS258S0200000_36.l0;
        if (c0fwd3 != null && (dialogMobEventModelLIZ3 = c0fwd3.LIZ()) != null) {
            strLIZ = dialogMobEventModelLIZ3.LIZ();
        } else {
            strLIZ = null;
        }
        if (C1748690vUu.LIZ(strLIZ)) {
            C0FWD c0fwd4 = (C0FWD) aCListenerS258S0200000_36.l0;
            if (c0fwd4 != null && (dialogMobEventModelLIZ2 = c0fwd4.LIZ()) != null) {
                strLIZ2 = dialogMobEventModelLIZ2.LIZ();
            } else {
                strLIZ2 = null;
            }
            C0FWD c0fwd5 = (C0FWD) aCListenerS258S0200000_36.l0;
            if (c0fwd5 != null && (dialogMobEventModelLIZ = c0fwd5.LIZ()) != null) {
                mapLIZIZ = dialogMobEventModelLIZ.LIZIZ();
            }
            C1866710yZG.LJFF(strLIZ2, mapLIZIZ);
        }
        dialogInterface.dismiss();
    }

    public static final void onClick$5(ACListenerS258S0200000_36 aCListenerS258S0200000_36, DialogInterface dialogInterface, int i) {
        int i2;
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        if (!platformAbility.getNetwork().LJIIJJI((Context) aCListenerS258S0200000_36.l0)) {
            C1745020vOz.LJII((Context) aCListenerS258S0200000_36.l0, R.string.__res_0x7f113d1f, 0, 12);
        } else {
            platformAbility.getFriends().LJIL(null, null);
            Context context = (Context) aCListenerS258S0200000_36.l0;
            if (platformAbility.getXrtcAwemeService().LJJJ()) {
                i2 = R.string.__res_0x7f113d23;
            } else {
                i2 = R.string.__res_0x7f113d22;
            }
            C1745020vOz.LJII(context, i2, 0, 12);
        }
        DmtDialog dmtDialog = ((CloseFriendsGuideTopWindowLongClickRoute) aCListenerS258S0200000_36.l1).dialog;
        if (dmtDialog != null) {
            dmtDialog.dismiss();
        }
        ((CloseFriendsGuideTopWindowLongClickRoute) aCListenerS258S0200000_36.l1).dialog = null;
    }

    public static final void onClick$10(ACListenerS258S0200000_36 aCListenerS258S0200000_36, DialogInterface dialogInterface, int i) {
        Integer numValueOf;
        FragmentActivity fragmentActivity;
        final C23556094t c23556094t;
        final KeyWordReplyInfo keyWordReplyInfo;
        if (i == -1) {
            KeyWordReplyInfo keyWordReplyInfo2 = ((C0BPA) aCListenerS258S0200000_36.l0).e;
            if (keyWordReplyInfo2 != null) {
                numValueOf = Integer.valueOf(keyWordReplyInfo2.getStatus());
            } else {
                numValueOf = null;
            }
            if (C1831560xeZ.LIZ(((C0BPA) aCListenerS258S0200000_36.l0).itemView.getContext(), numValueOf)) {
                C0BPA c0bpa = (C0BPA) aCListenerS258S0200000_36.l0;
                c0bpa.getClass();
                Context context = c0bpa.itemView.getContext();
                if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null && (c23556094t = (C23556094t) ViewModelProviders.of(fragmentActivity).get(C23556094t.class)) != null && (keyWordReplyInfo = ((C0BPA) aCListenerS258S0200000_36.l0).e) != null) {
                    c23556094t.b.setValue(Boolean.TRUE);
                    C368400EPr c368400EPr = new C368400EPr(keyWordReplyInfo.getReplyId());
                    PrivateChatManagementApi.LIZ.getClass();
                    C1831510xeU.LIZJ(PrivateChatManagementApi.Companion.LIZIZ.getValue().deleteKeyWordReplyInfo(c368400EPr), new ApiObserver<BaseResponse>() { // from class: X.0xeX
                        @Override // com.ss.android.ugc.rxretrofit.ApiObserver, io.reactivex.Observer
                        public final void onComplete() {
                            super.onComplete();
                        }

                        @Override // com.ss.android.ugc.rxretrofit.ApiObserver, io.reactivex.Observer
                        public final void onError(Throwable e) {
                            Intrinsics.checkNotNullParameter(e, "e");
                            super.onError(e);
                            c23556094t.b.setValue(Boolean.FALSE);
                            C1745020vOz.LJII(C1740710vI2.LIZJ(), R.string.__res_0x7f114529, 0, 12);
                        }

                        @Override // com.ss.android.ugc.rxretrofit.ApiObserver
                        public final void LIZJ(BaseResponse baseResponse) {
                            List<? extends KeyWordReplyInfo> arrayList;
                            List<KeyWordReplyInfo> listLJJLIIJ;
                            c23556094t.b.setValue(Boolean.FALSE);
                            KeyWordReplyListResponse value = c23556094t.a.getValue();
                            if (value == null || (listLJJLIIJ = value.LJJLIIJ()) == null || (arrayList = CollectionsKt___CollectionsKt.toMutableList((Collection) listLJJLIIJ)) == null) {
                                arrayList = new ArrayList<>();
                            }
                            arrayList.remove(keyWordReplyInfo);
                            if (value != null) {
                                value.LJJLJ(arrayList);
                            }
                            c23556094t.a.setValue(value);
                        }
                    }, null);
                    C1848800y6N.LJIJJLI("delete", C1996407l9.LIZ(keyWordReplyInfo.getKeyWordList()));
                }
            }
        }
        ((KeyWordReplyDeleteDialog) aCListenerS258S0200000_36.l1).dismiss();
    }
}
