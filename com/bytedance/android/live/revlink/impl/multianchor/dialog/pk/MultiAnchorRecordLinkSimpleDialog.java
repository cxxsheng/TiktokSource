package com.bytedance.android.live.revlink.impl.multianchor.dialog.pk;

import X.C1148580fsz;
import X.C1148680ft9;
import X.C1621630sBy;
import X.C1639270seQ;
import X.C20901916k2;
import X.C20903316kG;
import X.C20925616nr;
import X.C20936016pX;
import X.C20986716xi;
import X.InterfaceC1162204Zt;
import X.InterfaceC20867216eR;
import X.InterfaceC20872216fF;
import X.InterfaceC20893416if;
import X.InterfaceC20907116ks;
import X.InterfaceC20941316qO;
import Y.ACListenerS80S0100000_43;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.live.revlink.impl.multianchor.dialog.AnchorLinkTopViewConfirmationDialog;
import com.bytedance.android.live.revlink.impl.pk.ui.LinkCommonDialogFragment;
import com.bytedance.android.livesdk.link.model.IAnchorLinkUser;
import com.bytedance.android.livesdk.revenue.log.LogCommon;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class MultiAnchorRecordLinkSimpleDialog extends LinkCommonDialogFragment {
    public DataCenter dataCenter;
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    public String guestUserName = "";

    public final String getGuestUserName() {
        return this.guestUserName;
    }

    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    public final DataCenter getDataCenter() {
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            return dataCenter;
        }
        Intrinsics.throwUninitializedPropertyAccessException("dataCenter");
        return null;
    }

    private final void sendPanelShowLog() {
        String string;
        Map<String, String> mapEmptyMap;
        C20925616nr c20925616nrI9;
        String str;
        InterfaceC1162204Zt<Long> channelId;
        HashMap map = new HashMap();
        InterfaceC20893416if interfaceC20893416ifLJIJJ = C20901916k2.LJIJJ();
        String str2 = "";
        if (interfaceC20893416ifLJIJJ == null || (channelId = interfaceC20893416ifLJIJJ.getChannelId()) == null || (string = Long.valueOf(channelId.getValue().longValue()).toString()) == null) {
            string = "";
        }
        map.put("channel_id", string);
        InterfaceC20907116ks interfaceC20907116ksLJIJI = C20901916k2.LJIJI();
        if (interfaceC20907116ksLJIJI != null && (c20925616nrI9 = interfaceC20907116ksLJIJI.I9()) != null && (str = c20925616nrI9.LIZ) != null) {
            str2 = str;
        }
        map.put("connection_anchor_id", str2);
        C20903316kG c20903316kGLJJJJIZL = C20901916k2.LJJJJIZL();
        if (c20903316kGLJJJJIZL != null) {
            mapEmptyMap = c20903316kGLJJJJIZL.LJI();
        } else {
            mapEmptyMap = MapsKt__MapsKt.emptyMap();
        }
        map.putAll(mapEmptyMap);
        C1148580fsz c1148580fsz = new C1148580fsz();
        new C1148680ft9(c1148580fsz.LIZ).LIZIZ(map);
        C20936016pX c20936016pX = new C20936016pX();
        c20936016pX.LIZIZ(LogCommon.ROOM);
        ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_connection_game_tab_show", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }

    public final void setDataCenter(DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(dataCenter, "<set-?>");
        this.dataCenter = dataCenter;
    }

    public final void setGuestUserName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.guestUserName = str;
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        if (dialogOnCreateDialog != null) {
            dialogOnCreateDialog.setCanceledOnTouchOutside(true);
        }
        sendPanelShowLog();
        return dialogOnCreateDialog;
    }

    public View _$_findCachedViewById(int i) {
        if (this._$_findViewCache == null) {
            this._$_findViewCache = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this._$_findViewCache.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this._$_findViewCache.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    private final void sendPanelClickLog(boolean z) {
        String string;
        Map<String, String> mapEmptyMap;
        C20925616nr c20925616nrI9;
        String str;
        InterfaceC1162204Zt<Long> channelId;
        HashMap map = new HashMap();
        InterfaceC20893416if interfaceC20893416ifLJIJJ = C20901916k2.LJIJJ();
        String str2 = "";
        if (interfaceC20893416ifLJIJJ == null || (channelId = interfaceC20893416ifLJIJJ.getChannelId()) == null || (string = Long.valueOf(channelId.getValue().longValue()).toString()) == null) {
            string = "";
        }
        map.put("channel_id", string);
        InterfaceC20907116ks interfaceC20907116ksLJIJI = C20901916k2.LJIJI();
        if (interfaceC20907116ksLJIJI != null && (c20925616nrI9 = interfaceC20907116ksLJIJI.I9()) != null && (str = c20925616nrI9.LIZ) != null) {
            str2 = str;
        }
        map.put("connection_anchor_id", str2);
        C20903316kG c20903316kGLJJJJIZL = C20901916k2.LJJJJIZL();
        if (c20903316kGLJJJJIZL != null) {
            mapEmptyMap = c20903316kGLJJJJIZL.LJI();
        } else {
            mapEmptyMap = MapsKt__MapsKt.emptyMap();
        }
        map.putAll(mapEmptyMap);
        if (z) {
            map.put("button_type", "over");
        } else {
            map.put("button_type", "continue");
        }
        C1148580fsz c1148580fsz = new C1148580fsz();
        new C1148680ft9(c1148580fsz.LIZ).LIZIZ(map);
        C20936016pX c20936016pX = new C20936016pX();
        c20936016pX.LIZIZ(LogCommon.ROOM);
        ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_connection_game_tab_click", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }

    public static final void onViewCreated$lambda$3(MultiAnchorRecordLinkSimpleDialog multiAnchorRecordLinkSimpleDialog, View view) {
        multiAnchorRecordLinkSimpleDialog.sendPanelClickLog(false);
        multiAnchorRecordLinkSimpleDialog.dismiss();
    }

    public static final void onViewCreated$lambda$2(MultiAnchorRecordLinkSimpleDialog multiAnchorRecordLinkSimpleDialog, View view) {
        multiAnchorRecordLinkSimpleDialog.sendPanelClickLog(true);
        Context context = multiAnchorRecordLinkSimpleDialog.getContext();
        if (context != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new AnchorLinkTopViewConfirmationDialog(3, multiAnchorRecordLinkSimpleDialog.getDataCenter(), context, null));
        }
        multiAnchorRecordLinkSimpleDialog.dismiss();
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        InterfaceC20941316qO linkUserCenter;
        List<IAnchorLinkUser> onlineUserList;
        String strLIZ;
        String ownerUserIdString;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        InterfaceC20872216fF interfaceC20872216fFLJJII = C20901916k2.LJJII();
        if (interfaceC20872216fFLJJII != null && (linkUserCenter = interfaceC20872216fFLJJII.getLinkUserCenter()) != null && (onlineUserList = linkUserCenter.getOnlineUserList()) != null) {
            for (IAnchorLinkUser iAnchorLinkUser : onlineUserList) {
                IBaseUser user = iAnchorLinkUser.getUser();
                String nickName = null;
                if (user != null) {
                    strLIZ = C1639270seQ.LIZ(user);
                } else {
                    strLIZ = null;
                }
                IRoom iRoomLIZ = C20986716xi.LIZ();
                if (iRoomLIZ != null) {
                    ownerUserIdString = iRoomLIZ.getOwnerUserIdString();
                } else {
                    ownerUserIdString = null;
                }
                if (!Intrinsics.areEqual(strLIZ, ownerUserIdString)) {
                    TextView textView = (TextView) _$_findCachedViewById(R.id.title);
                    Object[] objArr = new Object[1];
                    IBaseUser user2 = iAnchorLinkUser.getUser();
                    if (user2 != null) {
                        nickName = user2.getNickName();
                    }
                    objArr[0] = nickName;
                    textView.setText(C1621630sBy.LJJIIJ(R.string.__res_0x7f11a710, objArr));
                }
            }
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.close), new ACListenerS80S0100000_43(this, 70));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.b5b), new ACListenerS80S0100000_43(this, 71));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.ssz), new ACListenerS80S0100000_43(this, 72));
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3fa5, viewGroup, false);
    }
}
