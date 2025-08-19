package X;

import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.paidlive.PaidLiveCallback;

/* renamed from: X.0Zey, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public interface InterfaceC909250Zey extends PaidLiveCallback {
    @Override // com.bytedance.android.livesdkapi.paidlive.PaidLiveCallback
    void LIZ(int i, Long l, String str, boolean z);

    void LIZIZ();

    void LIZJ();

    void LJ();

    void LJFF();

    void onBind();

    void onDestroy();

    void onError(String str);

    void onFinish();

    void onFirstFrame();

    void onIdle();

    void onInit();

    void onLoading();

    void onPause();

    void onPlaying();

    void onStop();

    @Override // com.bytedance.android.livesdkapi.paidlive.PaidLiveCallback
    void refreshStreamUrl(IRoom iRoom);
}
