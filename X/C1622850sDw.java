package X;

import android.content.Context;
import com.bytedance.android.live.base.model.message.IToolbarControllerMessage;
import com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.ugc.live.sdk.message.data.IMessage;

/* renamed from: X.0sDw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1622850sDw extends AbstractC1622840sDv {
    public final IMessage LJ;
    public IToolbarControllerMessage LJFF;
    public C1888507Lc LJI;
    public boolean LJII;

    @Override // X.AbstractC1622840sDv
    public final AbstractC1622840sDv LIZIZ() {
        C1622850sDw c1622850sDw = new C1622850sDw(this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ, this.LJFF);
        c1622850sDw.LJI = this.LJI;
        c1622850sDw.LJII = this.LJII;
        return c1622850sDw;
    }

    public C1622850sDw(Context context, MiddlewareRoomContext middlewareRoomContext, IRoom iRoom, DataCenter dataCenter, IMessage iMessage, IToolbarControllerMessage iToolbarControllerMessage) {
        super(context, middlewareRoomContext, iRoom, dataCenter);
        this.LJ = iMessage;
        this.LJFF = iToolbarControllerMessage;
    }
}
