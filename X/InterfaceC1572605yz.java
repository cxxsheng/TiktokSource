package X;

import com.bytedance.android.live.platformplayer.widget.SeiCallback;
import java.nio.ByteBuffer;

/* renamed from: X.05yz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public interface InterfaceC1572605yz extends InterfaceC1445020nb7, SeiCallback {
    void notifySeiForMonitor(String str);

    @Override // com.bytedance.android.live.platformplayer.widget.SeiCallback
    void onBinarySei(ByteBuffer byteBuffer);

    @Override // com.bytedance.android.live.platformplayer.widget.SeiCallback
    void onSei(String str);
}
