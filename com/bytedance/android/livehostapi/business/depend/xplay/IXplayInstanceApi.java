package com.bytedance.android.livehostapi.business.depend.xplay;

import X.C1477980oSH;
import android.view.View;
import java.util.List;

/* loaded from: classes25.dex */
public interface IXplayInstanceApi extends IXplayMessageInterface {
    void LIZ(String str, boolean z);

    void LIZIZ(String str, float f, float f2, float f3, boolean z);

    void LJJLL(boolean z);

    View LLZZ(String str);

    List<C1477980oSH> LLZZLLIL();

    void LLZZZIL();

    View LLZZZZ();

    void a(float f, float f2, float f3, boolean z);

    void addCallback(IXplayInstanceCallback iXplayInstanceCallback);

    void b(String str);

    void c(String str);

    C1477980oSH d(String str);

    void e(String str);

    void f();

    void g();

    CloudGameState getCloudGameState();

    View getGameView();

    boolean h();

    void initGame(XplayStartParams xplayStartParams);

    boolean isInitialized();

    boolean isPlaying();

    void pauseGame();

    void playGame();

    void preloadScene();

    void resumeGame();

    void showKeyboard(boolean z);

    void stopGame();

    int switchRemoteSimulcastStreamType(int i);

    void updateEnableAudioFrame(boolean z);

    /* renamed from: com.bytedance.android.livehostapi.business.depend.xplay.IXplayInstanceApi$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        public static /* synthetic */ void setVideoExternalConfig$default(IXplayInstanceApi iXplayInstanceApi, float f, float f2, float f3, boolean z, int i, Object obj) {
            if (obj == null) {
                if ((i & 8) != 0) {
                    z = true;
                }
                iXplayInstanceApi.a(f, f2, f3, z);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setVideoExternalConfig");
        }
    }
}
