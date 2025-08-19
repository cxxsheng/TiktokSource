package X;

import android.content.Context;
import com.bytedance.android.ec.adapter.api.state.ECRoomState;

/* renamed from: X.1Gme, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public interface InterfaceC2346611Gme {
    void LIZJ(C0ZNH c0znh);

    void LIZLLL(InterfaceC2344301Giv interfaceC2344301Giv);

    void LJ(C0OWP c0owp);

    void LJFF(C0ZNI c0zni);

    void LJI(InterfaceC2344371Gj2 interfaceC2344371Gj2);

    void onActivityCreated();

    void onContextAttached(Context context);

    void onCreate();

    void onDestroy();

    void onDestroyView();

    void onEnterRoomPrepared();

    void onExitRoom();

    void onFirstFrame();

    void onLiveFinished(Context context, ECRoomState eCRoomState);

    void onP0WidgetLoadFinished();

    void onPause();

    void onResume();

    void onRoomStatusChanged(ECRoomState eCRoomState);

    void onSpecificBehaviorLoad(String str, boolean z, boolean z2, String str2);

    void onSpecificBehaviorUnload(String str, boolean z, boolean z2);

    void onSpecificViewAttached(String str);

    void onSpecificWidgetLoadFinished(String str);

    void onStart();

    void onStop();

    void onWidgetLoadFinished();
}
