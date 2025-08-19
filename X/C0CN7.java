package X;

import com.bytedance.android.live.livepkaudience.rtc.GuestRtcManager;
import com.bytedance.android.livesdkapi.depend.model.live.linker.LinkerBattleConnectContent;

/* renamed from: X.0CN7, reason: invalid class name */
/* loaded from: classes52.dex */
public interface C0CN7 {
    public static final C316580CMj LJJJJLI = C316580CMj.LIZ;

    void E0(LinkerBattleConnectContent linkerBattleConnectContent);

    GuestRtcManager LJLJLJ();

    C0CLP createRtcData();

    LinkerBattleConnectContent getLinkerContentMap();

    InterfaceC316240CLb getLiveVideoClientFactory();

    boolean isRtcEngineOn();

    void u5(C0CLP c0clp, InterfaceC316240CLb interfaceC316240CLb);
}
