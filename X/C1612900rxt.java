package X;

import android.view.View;
import com.bytedance.android.live.room.navi.userinfo_p.flipper.business.executor.DiggNextTabExecutor;
import com.bytedance.android.live.room.navi.userinfo_p.flipper.business.holder.DiggHolder;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.ies.sdk.widgets.DataCenter;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rxt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1612900rxt extends DiggHolder {
    public static final /* synthetic */ int p = 0;

    @Override // com.bytedance.android.live.room.navi.userinfo_p.flipper.business.holder.CommonTabHolder, X.InterfaceC1613920rzX
    public final InterfaceC1613910rzW LJFF() {
        return new DiggNextTabExecutor();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1612900rxt(DataCenter dataCenter, View itemView, IRoom iRoom) {
        super(dataCenter, itemView, iRoom);
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
    }
}
