package com.bytedance.android.gamecp.host_api.strategy;

import X.InterfaceC19710211xJ;
import X.InterfaceC19717711yW;
import X.InterfaceC20233313zU;
import X.InterfaceC20233513zW;
import java.util.List;

/* loaded from: classes35.dex */
public interface IFeedPlayerController {
    void LIZ();

    void LIZIZ(InterfaceC19717711yW interfaceC19717711yW);

    long LIZJ();

    String LIZLLL();

    void LJ(int i);

    void LJFF(InterfaceC20233313zU interfaceC20233313zU);

    void LJI(boolean z, InterfaceC20233313zU interfaceC20233313zU);

    void LJII(InterfaceC20233513zW interfaceC20233513zW);

    boolean isMute();

    void mute();

    void onDestroy();

    void pause();

    void resume();

    void setAwemeList(List<? extends InterfaceC19710211xJ> list);

    void setEnterFrom(String str);

    void setEnterMethod(String str);

    void unMute();
}
