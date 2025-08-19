package com.bytedance.android.livesdk.chatroom.roommanage.admin;

import X.C04YG;
import X.C07HW;
import X.C1621630sBy;
import X.C1627510sLS;
import X.C183P;
import X.InterfaceC1702306eo;
import X.InterfaceC1878707Hi;
import X.InterfaceC1879707Hs;
import android.content.Context;
import android.os.Bundle;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.roommanage.permission.ChatRoomAdminPermissionDialog;
import com.bytedance.android.livesdk.widget.CommonBottomDialog;
import com.bytedance.android.livesdkapi.arch.CommonRoomContext;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.AFLambdaS299S0000000_3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes34.dex */
public final class ChatRoomAdminManagerListDialog extends CommonBottomDialog implements InterfaceC1878707Hi {
    public FrameLayout liveRoomMangeView;
    public Room mRoom;

    @Override // X.InterfaceC1878707Hi
    public /* bridge */ /* synthetic */ void dismissDialog() {
    }

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog
    public int getLayoutId() {
        return R.layout.__res_0x7f0d3e08;
    }

    @Override // X.InterfaceC1878707Hi
    public void switchToManageView() {
    }

    @Override // X.InterfaceC1878707Hi
    public void backToAction() {
        dismiss();
    }

    private final void initData() {
        CommonRoomContext commonRoomContext = (CommonRoomContext) C183P.LJFF(RoomContext.class);
        Intrinsics.checkNotNull(commonRoomContext);
        this.mRoom = commonRoomContext.getRoom().getValue();
    }

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog, com.bytedance.android.livesdk.widget.LiveBottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
        ViewParent viewParent = this.liveRoomMangeView;
        if (viewParent == null) {
            Intrinsics.throwUninitializedPropertyAccessException("liveRoomMangeView");
            viewParent = null;
        }
        ((InterfaceC1879707Hs) viewParent).unbind();
    }

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog, android.app.Dialog, android.view.Window.Callback
    public void onAttachedToWindow() {
        InterfaceC1702306eo<Boolean> interfaceC1702306eoIsAnchor;
        super.onAttachedToWindow();
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null && (interfaceC1702306eoIsAnchor = roomContextLIZLLL.isAnchor()) != null && !interfaceC1702306eoIsAnchor.getValue().booleanValue()) {
            return;
        }
        C183P.LIZLLL(Reflection.getOrCreateKotlinClass(C07HW.class), (C1627510sLS) C183P.LIZ(AFLambdaS299S0000000_3.get$arr$(159)).getFirst());
    }

    @Override // X.InterfaceC1878707Hi
    public void switchToPermissionView() {
        if (!NetworkUtils.isNetworkAvailable(getContext())) {
            ToastUtil.centerToast(R.string.__res_0x7f11947c);
        } else if (C183P.LJFF(RoomContext.class) != null) {
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new ChatRoomAdminPermissionDialog(context));
        }
    }

    private final void initView() {
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        Room room = this.mRoom;
        Object obj = null;
        if (room == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRoom");
            room = null;
        }
        LiveRoomAdminManageListView liveRoomAdminManageListView = new LiveRoomAdminManageListView(context, room, this, "from_chat_room");
        this.liveRoomMangeView = liveRoomAdminManageListView;
        liveRoomAdminManageListView.setBackground(C1621630sBy.LJIIJJI(R.drawable.__res_0x7f0865ba));
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        ViewGroup viewGroup = (ViewGroup) findViewById(R.id.o_b_res_0x7f0a65cd);
        FrameLayout frameLayout = this.liveRoomMangeView;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("liveRoomMangeView");
            frameLayout = null;
        }
        viewGroup.addView(frameLayout, layoutParams);
        FrameLayout frameLayout2 = this.liveRoomMangeView;
        if (frameLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("liveRoomMangeView");
        } else {
            obj = frameLayout2;
        }
        ((InterfaceC1879707Hs) obj).bind();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChatRoomAdminManagerListDialog(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog, com.bytedance.android.livesdk.widget.LiveBottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setCanceledOnTouchOutside(true);
        initData();
        initView();
    }
}
