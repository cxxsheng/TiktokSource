package Y;

import X.C1640580sgX;
import android.content.DialogInterface;
import com.bytedance.android.livesdk.chatroom.vs_base.util.DataCenterExtensionsKt;
import com.bytedance.android.livesdk.interactivity.comment.newinput.framework.LiveInputDialogV3;
import com.bytedance.android.livesdk.interactivity.interactive.LiveInteractiveAnnieXHelper;
import com.bytedance.android.livesdk.interactivity.interactive.LiveInteractiveHelper;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus;
import com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatusStyle;
import com.bytedance.ies.sdk.widgets.DataCenter;

/* loaded from: classes27.dex */
public class ADListenerS716S0100000_32 implements DialogInterface.OnDismissListener {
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
        }
    }

    public ADListenerS716S0100000_32(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onDismiss$0(ADListenerS716S0100000_32 aDListenerS716S0100000_32, DialogInterface dialogInterface) {
        C1640580sgX c1640580sgX = (C1640580sgX) aDListenerS716S0100000_32.l0;
        c1640580sgX.D = 1;
        c1640580sgX.LIZ();
    }

    public static final void onDismiss$1(ADListenerS716S0100000_32 aDListenerS716S0100000_32, DialogInterface dialogInterface) {
        ((LiveInputDialogV3) aDListenerS716S0100000_32.l0).setConfirmDialogShowing(false);
    }

    public static final void onDismiss$2(ADListenerS716S0100000_32 aDListenerS716S0100000_32, DialogInterface dialogInterface) {
        IRoom iRoomLJ;
        IRoomAuthStatus roomAuthStatus;
        IRoomAuthStatus.IRoomAuthSpecialStyle roomAuthSpecialStyle;
        IRoomAuthStatusStyle chatStyle;
        LiveInteractiveHelper liveInteractiveHelper = (LiveInteractiveHelper) aDListenerS716S0100000_32.l0;
        Integer num = liveInteractiveHelper.q;
        if (num != null) {
            int iIntValue = num.intValue();
            DataCenter dataCenter = liveInteractiveHelper.b;
            if (dataCenter != null && (iRoomLJ = DataCenterExtensionsKt.LJ(dataCenter)) != null && (roomAuthStatus = iRoomLJ.getRoomAuthStatus()) != null && (roomAuthSpecialStyle = roomAuthStatus.getRoomAuthSpecialStyle()) != null && (chatStyle = roomAuthSpecialStyle.getChatStyle()) != null) {
                chatStyle.setUnableStyle(iIntValue);
            }
        }
    }

    public static final void onDismiss$3(ADListenerS716S0100000_32 aDListenerS716S0100000_32, DialogInterface dialogInterface) {
        IRoom iRoomLJ;
        IRoomAuthStatus roomAuthStatus;
        IRoomAuthStatus.IRoomAuthSpecialStyle roomAuthSpecialStyle;
        IRoomAuthStatusStyle chatStyle;
        LiveInteractiveAnnieXHelper liveInteractiveAnnieXHelper = (LiveInteractiveAnnieXHelper) aDListenerS716S0100000_32.l0;
        Integer num = liveInteractiveAnnieXHelper.s;
        if (num != null) {
            int iIntValue = num.intValue();
            DataCenter dataCenter = liveInteractiveAnnieXHelper.b;
            if (dataCenter != null && (iRoomLJ = DataCenterExtensionsKt.LJ(dataCenter)) != null && (roomAuthStatus = iRoomLJ.getRoomAuthStatus()) != null && (roomAuthSpecialStyle = roomAuthStatus.getRoomAuthSpecialStyle()) != null && (chatStyle = roomAuthSpecialStyle.getChatStyle()) != null) {
                chatStyle.setUnableStyle(iIntValue);
            }
        }
    }
}
