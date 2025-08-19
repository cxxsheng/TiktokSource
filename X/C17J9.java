package X;

import com.bytedance.android.live.liveinteract.multianchor.model.AnchorLinkUser;
import java.util.List;

/* renamed from: X.17J9, reason: invalid class name */
/* loaded from: classes39.dex */
public interface C17J9 {
    List<AnchorLinkUser> LIZ();

    void LIZIZ();

    void LIZJ(int i, String str);

    void LIZLLL(C21051717Jo c21051717Jo);

    void LJ(C17JX c17jx);

    void detach();

    AnchorLinkUser getGuestInfo(String str, String str2);

    List<AnchorLinkUser> getOnlineUserList();

    void onEnterBackground();

    void onEnterForeground();
}
