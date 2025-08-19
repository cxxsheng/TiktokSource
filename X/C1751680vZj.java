package X;

import android.content.Context;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.format.service.IFormatSDKService;
import com.ss.android.ugc.aweme.live.ILiveOuterService;
import java.nio.ByteBuffer;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vZj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1751680vZj {
    public final InterfaceC1751700vZl LIZ;

    public final void LIZLLL() {
        InterfaceC1751700vZl interfaceC1751700vZl = this.LIZ;
        if (interfaceC1751700vZl != null) {
            interfaceC1751700vZl.release();
        }
    }

    public final void LJ() {
        InterfaceC1751700vZl interfaceC1751700vZl = this.LIZ;
        if (interfaceC1751700vZl != null) {
            interfaceC1751700vZl.LIZ();
        }
    }

    public final MutableLiveData<Pair<String, Boolean>> LIZIZ() {
        InterfaceC1751700vZl interfaceC1751700vZl = this.LIZ;
        if (interfaceC1751700vZl != null) {
            return interfaceC1751700vZl.LIZIZ();
        }
        return null;
    }

    public final void LIZJ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        InterfaceC1751700vZl interfaceC1751700vZl = this.LIZ;
        if (interfaceC1751700vZl != null) {
            interfaceC1751700vZl.init(context);
        }
    }

    public C1751680vZj(ILiveOuterService iLiveOuterService) {
        InterfaceC1751700vZl interfaceC1751700vZlCreateFormatAudioManager;
        IFormatSDKService formatSDKService = iLiveOuterService.getLive().getFormatSDKService();
        if (formatSDKService != null) {
            interfaceC1751700vZlCreateFormatAudioManager = formatSDKService.createFormatAudioManager();
        } else {
            interfaceC1751700vZlCreateFormatAudioManager = null;
        }
        this.LIZ = interfaceC1751700vZlCreateFormatAudioManager;
    }

    public final void LIZ(String streamId, boolean z, ByteBuffer byteBuffer, int i, int i2) {
        Intrinsics.checkNotNullParameter(streamId, "streamId");
        InterfaceC1751700vZl interfaceC1751700vZl = this.LIZ;
        if (interfaceC1751700vZl != null) {
            interfaceC1751700vZl.LIZJ(streamId, z, byteBuffer, i, i2);
        }
    }
}
