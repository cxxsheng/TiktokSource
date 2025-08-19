package com.bytedance.android.live.broadcast.preview;

import X.C638600OuV;
import com.bytedance.android.livesdkapi.depend.model.broadcast.ILiveCoreExtraCameraListener;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;

/* loaded from: classes25.dex */
public interface ILiveCamera {
    void G2(LiveMode liveMode, LiveMode liveMode2);

    int LJIIJ(String[] strArr);

    int LJJIIJ(String[] strArr, String[] strArr2);

    int LJJIJIL(String[] strArr);

    int LJJJJLL();

    int LJJJJZI();

    void LJJLIIJ(int i);

    void LJZI();

    void Ph(C638600OuV c638600OuV);

    void closeCamera();

    void openCamera();

    void qQ(ILiveCoreExtraCameraListener iLiveCoreExtraCameraListener);

    void setCustomEffect(String str, String str2);
}
