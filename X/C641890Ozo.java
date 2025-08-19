package X;

import com.bytedance.android.livelinksdk.Client;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0Ozo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public class C641890Ozo {
    public final String LIZ;
    public final String LIZIZ;
    public final Client.RTCStreamIndex LIZJ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RTCRemoteStreamInfo: {roomId: ");
        sb.append(this.LIZ);
        sb.append(", userId: ");
        sb.append(this.LIZIZ);
        sb.append(", streamIndex: ");
        sb.append(this.LIZJ.toString());
        sb.append("}");
        return StringBuilderCache.release(sb);
    }

    public C641890Ozo(String str, String str2, Client.RTCStreamIndex rTCStreamIndex) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = rTCStreamIndex;
    }
}
