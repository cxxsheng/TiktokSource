package X;

import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Pair;

/* renamed from: X.0Bul, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public interface InterfaceC307520Bul {
    boolean beforeOpen();

    ArrayList<C307490Bui> getIncompatibleSourceList();

    ArrayList<Integer> getOverlayWhiteList();

    C307420Bub getPlayModeInfo();

    C307460Buf isCanOpen(HashMap<String, Object> map);

    boolean isOpen();

    Pair<Boolean, String> isSupportSceneChange(int i);

    Pair<Boolean, String> isSupportUiLayoutChang(int i);

    void tryStartPlayMode(HashMap<String, Object> map);

    void tryStopPlayMode(HashMap<String, Object> map);
}
