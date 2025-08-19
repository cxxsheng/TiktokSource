package com.bytedance.android.livesdk.dislike.action;

import X.C1407910mdG;
import X.C1408020mdR;
import X.InterfaceC1787506sY;
import android.content.Context;
import android.view.View;
import com.bytedance.android.livesdk.dislike.ActionsManager;
import com.bytedance.android.livesdk.dislike.NotificationSettingBottomDialog;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import kotlin.jvm.internal.ALambdaS503S0200000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class NotifyAction extends OptionAction {
    public final ActionsManager LJ;
    public long LJFF;
    public final boolean LJI;

    public final void LJI(NotificationSettingBottomDialog notificationSettingBottomDialog) {
        Context context;
        C1408020mdR.LIZIZ(notificationSettingBottomDialog.getStatus(), notificationSettingBottomDialog.getAuchorId(), notificationSettingBottomDialog.getEnterFrom());
        InterfaceC1787506sY interfaceC1787506sY = this.LJ.LIZ;
        if (interfaceC1787506sY != null) {
            context = interfaceC1787506sY.getContext();
        } else {
            context = null;
        }
        C1408020mdR.LJ(context, notificationSettingBottomDialog);
    }

    @Override // com.bytedance.android.livesdk.dislike.action.OptionAction
    public final void LIZ(View v) {
        String ownerUserIdString;
        Intrinsics.checkNotNullParameter(v, "v");
        C1407910mdG c1407910mdG = new C1407910mdG();
        c1407910mdG.LIZ = "long_press";
        Room room = this.LIZIZ;
        if (room != null) {
            ownerUserIdString = room.getOwnerUserIdString();
        } else {
            ownerUserIdString = null;
        }
        c1407910mdG.LIZIZ = ownerUserIdString;
        c1407910mdG.LIZJ = Long.valueOf(this.LJFF);
        if (this.LJI) {
            this.LJ.LJJI(new ALambdaS503S0200000_30(this, c1407910mdG, 140));
        } else {
            LJI(c1407910mdG.LIZ());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NotifyAction(ActionsManager actionsManager, long j) {
        super(actionsManager);
        Intrinsics.checkNotNullParameter(actionsManager, "actionsManager");
        this.LJ = actionsManager;
        this.LJFF = j;
        this.LJI = true;
    }
}
