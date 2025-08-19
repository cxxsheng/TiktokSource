package com.bytedance.android.gamecp.host_api.service.depend;

import android.content.Context;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import androidx.fragment.app.DialogFragment;
import java.util.HashMap;

/* loaded from: classes35.dex */
public interface ILiveFloatViewService {
    void LIZ();

    void LIZIZ();

    void LIZJ(Context context, long j, boolean z, boolean z2, boolean z3, RelativeLayout.LayoutParams layoutParams);

    void addFloatViewStatusObserver(ILiveFloatViewStatusObserver iLiveFloatViewStatusObserver);

    String getCurResolution();

    boolean isFloatViewShowing();

    void pauseLiveStream();

    void removeFloatViewStatusObserver(ILiveFloatViewStatusObserver iLiveFloatViewStatusObserver);

    void setResolution(String str);

    void showFloatViewNow(Context context, Long l, boolean z, boolean z2, HashMap<String, String> map, HashMap<String, String> map2);

    void showFloatViewNow(DialogFragment dialogFragment, FrameLayout frameLayout, Long l, boolean z, boolean z2, HashMap<String, String> map, HashMap<String, String> map2);

    void stopFloatView();

    void toggleLiveAudio(boolean z);
}
