package com.bytedance.android.live.livepkaudience.list;

import X.C04YG;
import X.InterfaceC1702306eo;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.live.livepkaudience.presenter.PkAudienceApplyListPresenter;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import java.util.LinkedList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS837S0100000_6;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class PkNormalApplyTitleViewHolder extends RecyclerView.ViewHolder {
    public final PkAudienceApplyListPresenter a;
    public final LinkedList<?> b;
    public final Lazy c;
    public final Lazy d;
    public final Lazy e;
    public final Lazy f;
    public final boolean g;

    public final TextView h2() {
        Object value = this.e.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (TextView) value;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PkNormalApplyTitleViewHolder(View itemView, PkAudienceApplyListPresenter pkAudienceApplyListPresenter, LinkedList<?> linkedList) {
        boolean zBooleanValue;
        InterfaceC1702306eo<Boolean> interfaceC1702306eoIsAnchor;
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.a = pkAudienceApplyListPresenter;
        this.b = linkedList;
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS837S0100000_6(itemView, 151));
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS837S0100000_6(itemView, 153));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS837S0100000_6(itemView, 154));
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS837S0100000_6(itemView, 152));
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null && (interfaceC1702306eoIsAnchor = roomContextLIZLLL.isAnchor()) != null) {
            zBooleanValue = interfaceC1702306eoIsAnchor.getValue().booleanValue();
        } else {
            zBooleanValue = false;
        }
        this.g = zBooleanValue;
        ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().isTalkRoomAdmin();
    }
}
