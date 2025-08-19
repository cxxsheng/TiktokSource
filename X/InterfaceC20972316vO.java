package X;

import androidx.lifecycle.LiveData;
import com.bytedance.android.live.revlink.impl.multianchor.constants.PlayMode;
import com.bytedance.android.livesdk.link.model.IBattleUserInfo;
import java.util.Map;

/* renamed from: X.16vO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public interface InterfaceC20972316vO {
    LiveData<Long> LIZ();

    LiveData<PlayMode> LIZIZ();

    LiveData<String> Tf();

    LiveData<C20965616uJ> ei();

    String getAnchorId();

    InterfaceC20910516lQ getBattleSettings();

    Map<String, IBattleUserInfo> getBattleUserInfoMap();

    long getChannelID();

    LiveData<Integer> getPkResult();

    C20917316mW getSkinConfig();

    Map<String, Long> j0();
}
