package X;

import Y.AConsumerS94S0100000_6;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.interactivity.medialink.network.LinkCrossRoomApi;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.model.SeiAppData;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.disposables.CompositeDisposable;
import java.util.HashMap;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0C6b, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C312340C6b implements C17L4 {
    public final Room LIZ;
    public final C312230C5q LIZIZ;
    public final C21043017Gf LIZJ;
    public final int LIZLLL;
    public final HashMap<Integer, Integer> LJ;
    public final CompositeDisposable LJFF;
    public long LJI;

    @Override // X.C17L4
    public final void LIZ() {
    }

    @Override // X.C17L4
    public final void onSeiUpdated(SeiAppData seiAppData) throws NumberFormatException {
        int iIntValue;
        Integer num = this.LJ.get(Integer.valueOf(seiAppData.LJIILIIL()));
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        if (iIntValue > this.LIZLLL) {
            return;
        }
        this.LJ.put(Integer.valueOf(seiAppData.LJIILIIL()), Integer.valueOf(iIntValue + 1));
        if (seiAppData.LJIILIIL() == 19 && new SSettingKey<Boolean>() { // from class: X.0C6c
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue().booleanValue() && seiAppData.LIZJ() != null) {
            C312230C5q c312230C5q = this.LIZIZ;
            String strLIZJ = seiAppData.LIZJ();
            Intrinsics.checkNotNullExpressionValue(strLIZJ, "getChannelId(...)");
            long j = Long.parseLong(strLIZJ);
            if (c312230C5q.getViewInterface() != 0) {
                long id = 0;
                if (j != 0) {
                    Room room = c312230C5q.c;
                    if (room != null) {
                        id = room.getId();
                    }
                    ((InterfaceC1419010mvA) ((LinkCrossRoomApi) LiveClient.get().getService(LinkCrossRoomApi.class)).getLinkAnchorList(j, 2L, 0L, -1L, 17, !c312230C5q.d, "multi_anchor_sei_back_up", id).as(c312230C5q.autoDisposeWithTransformer())).LIZJ(new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(c312230C5q, 578), 342), new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(c312230C5q, 579), 342));
                }
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("multiAnchorSeiBackup roomId:");
            sb.append(this.LIZ.getId());
            sb.append(" channelId:");
            sb.append(seiAppData.LIZJ());
            ALogger.e("ttlive_link", StringBuilderCache.release(sb));
            return;
        }
        HashMap map = new HashMap();
        map.put("error_code", Integer.valueOf(seiAppData.LJIILIIL()));
        C0CF8.LJJIFFI("link_check_load", map);
    }

    public C312340C6b(Room room, C312230C5q presenter) {
        Intrinsics.checkNotNullParameter(room, "room");
        Intrinsics.checkNotNullParameter(presenter, "presenter");
        this.LIZ = room;
        this.LIZIZ = presenter;
        this.LIZJ = new C21043017Gf(this);
        this.LIZLLL = 5;
        this.LJ = new HashMap<>();
        this.LJFF = new CompositeDisposable();
    }
}
