package X;

import com.bytedance.android.live.platformplayer.panel.StreamAutoAdapterService;
import com.bytedance.android.livesdkapi.message.CommonMessageData;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1HHC, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1HHC {
    public final StreamAutoAdapterService LIZ;
    public final HashMap<Integer, OnMessageListener> LIZIZ;
    public C2571509vi LIZJ;

    public C1HHC() {
        StreamAutoAdapterService streamAdapterService = StreamAutoAdapterService.a;
        Intrinsics.checkNotNullParameter(streamAdapterService, "streamAdapterService");
        this.LIZ = streamAdapterService;
        this.LIZIZ = new HashMap<>();
    }

    public final void LIZ(C2571509vi c2571509vi) {
        Float fValueOf;
        C2571509vi c2571509vi2 = this.LIZJ;
        boolean z = false;
        if (c2571509vi2 != null && c2571509vi.a == c2571509vi2.a) {
            z = true;
        }
        Long lValueOf = null;
        if (z) {
            float f = c2571509vi.b;
            if (c2571509vi2 != null) {
                fValueOf = Float.valueOf(c2571509vi2.b);
            } else {
                fValueOf = null;
            }
            if (Intrinsics.areEqual(f, fValueOf)) {
                return;
            }
        }
        StreamAutoAdapterService streamAutoAdapterService = this.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("room@");
        CommonMessageData commonMessageData = c2571509vi.baseMessage;
        if (commonMessageData != null) {
            lValueOf = Long.valueOf(commonMessageData.roomId);
        }
        sb.append(lValueOf);
        sb.append(" cache message, adaptationType: ");
        sb.append(c2571509vi.a);
        sb.append(", adaptationHeightRatio: ");
        sb.append(c2571509vi.b);
        sb.append(", adaptationBodyCenterRatio: ");
        sb.append(c2571509vi.c);
        streamAutoAdapterService.LJ(StringBuilderCache.release(sb));
        this.LIZJ = c2571509vi;
    }
}
