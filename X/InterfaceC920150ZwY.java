package X;

import android.content.Context;
import com.bytedance.android.livesdkapi.depend.message.wrds.IPreviewSyncDataType;
import com.bytedance.android.livesdkapi.message.OnWRDSDataUpdateListener;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import com.ss.ugc.live.sdk.message.stream.IStreamMessageListener;
import java.util.Map;

/* renamed from: X.0ZwY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public interface InterfaceC920150ZwY {
    void LIZ();

    void LIZIZ(long j);

    void LIZJ(int i, IStreamMessageListener iStreamMessageListener);

    void LIZLLL(long j, Context context, Map map);

    void LJ(int i, IStreamMessageListener iStreamMessageListener);

    void LJFF();

    IMessageManager LJIIL();

    void addMessageListener(int i, OnMessageListener onMessageListener);

    void addMessageListener(String str, OnMessageListener onMessageListener);

    void addWRDSListener(IPreviewSyncDataType iPreviewSyncDataType, OnWRDSDataUpdateListener onWRDSDataUpdateListener, boolean z);

    void onBind();

    void release();

    void removeMessageListener(int i, OnMessageListener onMessageListener);

    void removeMessageListener(String str, OnMessageListener onMessageListener);

    void removeWRDSListener(IPreviewSyncDataType iPreviewSyncDataType, OnWRDSDataUpdateListener onWRDSDataUpdateListener);

    void startMessage();

    void stopMessage(boolean z);
}
