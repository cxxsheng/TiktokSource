package X;

import com.ss.android.ugc.aweme.player.sdk.api.IPlayInfoCallback;
import com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener;
import com.ss.android.ugc.aweme.player.sdk.api.PlayerCommand;
import com.ss.android.ugc.playerkit.model.PrepareData;

/* renamed from: X.13aA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public interface InterfaceC20076313aA {
    void LIZ(IPlayInfoCallback iPlayInfoCallback);

    void LIZIZ(PrepareData prepareData, InterfaceC20099213dr interfaceC20099213dr);

    C20072813Zb LIZJ();

    void LIZLLL(C20110613fh c20110613fh);

    int LJ(String str);

    void LJFF();

    void LJII(PrepareData prepareData, InterfaceC20099213dr interfaceC20099213dr);

    void LJIIIIZZ(PrepareData prepareData, OnUIPlayListener onUIPlayListener, InterfaceC20099213dr interfaceC20099213dr);

    C20072813Zb LJIIIZ();

    void LJIIJ();

    void LJIIJJI();

    void LJIIL();

    <T> T execCommand(String str, PlayerCommand<T> playerCommand);

    void release();

    void setMute(boolean z);
}
