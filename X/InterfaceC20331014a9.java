package X;

import com.bytedance.common.wschannel.model.WsChannelMsg;
import com.bytedance.sync.SyncBiz;
import com.bytedance.sync.interfaze.ISyncClient;
import java.util.Collection;

/* renamed from: X.14a9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public interface InterfaceC20331014a9 {
    void LIZ(C20329314Zs c20329314Zs, C11IC<Void> c11ic);

    void LIZIZ();

    Collection<C14ZI> LIZJ();

    void LIZLLL(C20329314Zs c20329314Zs, C11IC<Void> c11ic);

    ISyncClient LJ(SyncBiz syncBiz);

    void onReceiveWsChannelEvent(WsChannelMsg wsChannelMsg);

    void start(String str);
}
