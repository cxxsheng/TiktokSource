package X;

import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashMap;

/* renamed from: X.06r6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1778506r6 extends C1627510sLS {
    public boolean f;
    public long g;
    public boolean h;
    public final NextLiveData<IImageModel> b = new NextLiveData<>();
    public final NextLiveData<String> c = new NextLiveData<>();
    public final NextLiveData<IImageModel> d = new NextLiveData<>();
    public final NextLiveData<Boolean> e = new NextLiveData<>();
    public HashMap<String, String> i = new HashMap<>();

    public C1778506r6() {
        int iHashCode;
        StringBuilder sb = StringBuilderCache.get();
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null) {
            iHashCode = roomContextLIZLLL.hashCode();
        } else {
            iHashCode = 0;
        }
        sb.append(iHashCode);
        sb.append("AnchorInfoViewModel");
        C183Q.LIZ(StringBuilderCache.release(sb), this);
    }

    public C1778506r6(int i) {
        C183Q.LIZ("AnchorInfoViewModel", this);
    }
}
