package X;

import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.Fragment;

/* renamed from: X.0npH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public interface InterfaceC1453800npH {
    public static final String LLILZIL = "AbsInteractionFragment";

    void notifyStreamReady();

    void onActivityResult(int i, int i2, Intent intent);

    void onSurfaceRenderReady();

    Fragment self();

    void setArguments(Bundle bundle);

    void setLiveBroadcastFragment(C061U c061u);

    void setLiveStream(InterfaceC639450Ovs interfaceC639450Ovs);

    void setLiveVideoClientFactory(InterfaceC316240CLb interfaceC316240CLb);

    void stopLive();
}
