package X;

import android.content.Context;
import com.bytedance.android.livesdk.chatroom.detail.BaseRoomFetcher;
import com.bytedance.android.livesdk.schema.OfficialChannelRoomActionHandler;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;

/* renamed from: X.1IDz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public class C2384001IDz implements BaseRoomFetcher.FetchListener {
    public final /* synthetic */ C1IE6 LIZ;
    public final /* synthetic */ Context LIZIZ;
    public final /* synthetic */ OfficialChannelRoomActionHandler LIZJ;

    @Override // com.bytedance.android.livesdk.chatroom.detail.BaseRoomFetcher.FetchListener
    public final void onFetchFailed(int i, String str, String str2) {
    }

    @Override // com.bytedance.android.livesdk.chatroom.detail.BaseRoomFetcher.FetchListener
    public final void LIZ(IRoom iRoom) {
        if (iRoom != null) {
            this.LIZ.LJJIIJZLJL = iRoom.getOrientation();
            this.LIZJ.handleEnterRoom(this.LIZIZ, this.LIZ);
        }
    }

    public C2384001IDz(OfficialChannelRoomActionHandler officialChannelRoomActionHandler, C1IE6 c1ie6, Context context) {
        this.LIZJ = officialChannelRoomActionHandler;
        this.LIZ = c1ie6;
        this.LIZIZ = context;
    }
}
