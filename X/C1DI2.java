package X;

import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.msg.data.SdkResponse;
import com.ss.ugc.live.sdk.msg.unify.data.idl.UMGWEventData;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DI2, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1DI2 {
    public final UMGWEventData LIZ;
    public final List<IMessage> LIZIZ;
    public final C2257341DGv LIZJ;
    public final SdkResponse LIZLLL;

    /* JADX WARN: Multi-variable type inference failed */
    public C1DI2(UMGWEventData eventData, List<? extends IMessage> decodeMessage, C2257341DGv sdkStat, SdkResponse response) {
        Intrinsics.checkNotNullParameter(eventData, "eventData");
        Intrinsics.checkNotNullParameter(decodeMessage, "decodeMessage");
        Intrinsics.checkNotNullParameter(sdkStat, "sdkStat");
        Intrinsics.checkNotNullParameter(response, "response");
        this.LIZ = eventData;
        this.LIZIZ = decodeMessage;
        this.LIZJ = sdkStat;
        this.LIZLLL = response;
    }
}
