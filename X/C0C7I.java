package X;

import com.bytedance.android.livesdk.link.model.bridge.IMultiLiveCoreInfoBridge;
import com.bytedance.android.livesdkapi.depend.message.ClientUIInfo;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0C7I, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0C7I extends C312290C5w {
    public final String LJI;
    public final String LJII;
    public final IMultiLiveCoreInfoBridge LJIIIIZZ;
    public ClientUIInfo LJIIIZ;

    @Override // X.C312290C5w
    public final ClientUIInfo LIZ() {
        return this.LJIIIZ;
    }

    @Override // X.C312290C5w
    public final void LIZIZ(ClientUIInfo clientUIInfo) {
        this.LJIIIZ = clientUIInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0C7I(int i, int i2, List<Integer> list, boolean z, String rtcExtInfo, String liveCoreExtInfo, IMultiLiveCoreInfoBridge iMultiLiveCoreInfoBridge, ClientUIInfo clientUIInfo) {
        super(i, i2, list, z, false, clientUIInfo, 16);
        Intrinsics.checkNotNullParameter(rtcExtInfo, "rtcExtInfo");
        Intrinsics.checkNotNullParameter(liveCoreExtInfo, "liveCoreExtInfo");
        this.LJI = rtcExtInfo;
        this.LJII = liveCoreExtInfo;
        this.LJIIIIZZ = iMultiLiveCoreInfoBridge;
        this.LJIIIZ = clientUIInfo;
    }
}
