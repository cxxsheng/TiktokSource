package X;

import com.bytedance.android.livesdkapi.depend.live.ILiveRecordService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0oTZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1478780oTZ extends C1449260nhx<ILiveRecordService> {
    public final boolean LJIIIZ() {
        return ((ILiveRecordService) this.LIZ).LJ();
    }

    public final boolean LJIIJ() {
        return ((ILiveRecordService) this.LIZ).isRecording();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1478780oTZ(ILiveRecordService proxy) {
        super(proxy);
        Intrinsics.checkNotNullParameter(proxy, "proxy");
    }
}
