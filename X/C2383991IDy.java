package X;

import android.content.Context;
import com.bytedance.android.livesdk.chatroom.detail.BaseRoomFetcher;
import com.bytedance.android.livesdk.schema.RoomActionHandler;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;

/* renamed from: X.1IDy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public class C2383991IDy implements BaseRoomFetcher.FetchListener {
    public final /* synthetic */ C1IE6 LIZ;
    public final /* synthetic */ Context LIZIZ;
    public final /* synthetic */ RoomActionHandler LIZJ;

    @Override // com.bytedance.android.livesdk.chatroom.detail.BaseRoomFetcher.FetchListener
    public final void onFetchFailed(int i, String str, String str2) {
    }

    @Override // com.bytedance.android.livesdk.chatroom.detail.BaseRoomFetcher.FetchListener
    public final void LIZ(IRoom iRoom) throws NumberFormatException {
        if (iRoom != null) {
            this.LIZ.LJJIIJZLJL = iRoom.getOrientation();
            this.LIZJ.handleEnterRoom(this.LIZIZ, this.LIZ);
        }
    }

    public C2383991IDy(RoomActionHandler roomActionHandler, C1IE6 c1ie6, Context context) {
        this.LIZJ = roomActionHandler;
        this.LIZ = c1ie6;
        this.LIZIZ = context;
    }
}
