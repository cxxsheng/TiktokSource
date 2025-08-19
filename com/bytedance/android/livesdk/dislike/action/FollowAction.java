package com.bytedance.android.livesdk.dislike.action;

import X.C1766106p6;
import X.C1781506ra;
import com.bytedance.android.live.base.model.loginguide.LoginGuideScene;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.room.api.follow.FollowUtil;
import com.bytedance.android.livesdk.dislike.ActionsManager;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS476S0200000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class FollowAction extends OptionAction {
    public final ActionsManager LJ;

    @Override // com.bytedance.android.livesdk.dislike.action.OptionAction
    public final LoginGuideScene LJFF() {
        return C1766106p6.LIZJ;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FollowAction(ActionsManager actionsManager) {
        super(actionsManager);
        Intrinsics.checkNotNullParameter(actionsManager, "actionsManager");
        this.LJ = actionsManager;
    }

    @Override // com.bytedance.android.livesdk.dislike.action.OptionAction
    public final void LIZLLL(Function1<? super Map<String, ? extends Object>, Unit> function1) {
        User owner;
        if (!C1781506ra.LIZ.getValue().booleanValue()) {
            return;
        }
        Room room = this.LIZIZ;
        if (room != null) {
            owner = room.getOwner();
        } else {
            owner = null;
        }
        FollowUtil.LIZJ(owner, "FollowAction-onShow", this.LIZIZ, true, new ALambdaS476S0200000_3((Function1) function1, (Function1<? super Map<String, ? extends Object>, Unit>) this, (FollowAction) 103));
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x01d9  */
    @Override // com.bytedance.android.livesdk.dislike.action.OptionAction
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(android.view.View r18) {
        /*
            Method dump skipped, instructions count: 500
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.dislike.action.FollowAction.LIZ(android.view.View):void");
    }
}
