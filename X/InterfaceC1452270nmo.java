package X;

import com.bytedance.android.live.broadcast.api.scope.BroadcastInLiveInstanceScope;
import com.bytedance.android.live.broadcast.api.scope.BroadcastInstanceScope;
import com.bytedance.ies.sdk.widgets.DataCenter;

/* renamed from: X.0nmo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public interface InterfaceC1452270nmo {
    BroadcastInLiveInstanceScope LIZ();

    DataCenter LIZIZ();

    void LIZJ(InterfaceC1453780npF interfaceC1453780npF);

    <T> T LIZLLL(Class<T> cls);

    InterfaceC1453780npF getInLiveInstance();

    BroadcastInstanceScope getScope();

    void start(String str);

    void stop(String str);
}
