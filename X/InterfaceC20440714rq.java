package X;

import android.content.Context;
import com.ss.android.ugc.aweme.im.sdk.iescore.depend.WsDependImpl;
import com.ss.android.ugc.aweme.notice.api.bean.MessageType;

/* renamed from: X.14rq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public interface InterfaceC20440714rq {
    long LIZ();

    void LIZIZ(InterfaceC1827610xYC interfaceC1827610xYC);

    void LIZJ(MessageType messageType, InterfaceC20440814rr interfaceC20440814rr);

    void LIZLLL(WsDependImpl wsDependImpl);

    void LJ(int i, InterfaceC1827610xYC interfaceC1827610xYC);

    void LJFF(Context context);

    void closeMessageWS();

    void connectWsOnMessageSend(boolean z, String str);

    String getLastConnectedUrl();

    boolean isConnected();

    void sendMsgAsync(C1DF5 c1df5);

    void timerReportWsState();
}
