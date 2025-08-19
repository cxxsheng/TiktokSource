package X;

import android.content.Context;
import android.view.Surface;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.bytedance.android.live.broadcastgame.api.model.InteractID;
import com.bytedance.android.live.broadcastgame.common.ui.GameExitConformDialog;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.sdk.widgets.DataCenter;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.json.JSONObject;

/* renamed from: X.0o76, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public interface InterfaceC1464850o76 {
    void LIZ();

    void LIZIZ();

    C1464750o6w getAnchorGameWidget(InterfaceC639450Ovs interfaceC639450Ovs, Room room, Fragment fragment, FragmentManager fragmentManager);

    C1463530o4y getCurrentPlayingGame();

    String getGameCategory();

    GameExitConformDialog getGameExitConformDialog(Context context, String str);

    C1860307Ag getLiveOpenFeatureSceneFilter(DataCenter dataCenter);

    boolean isPlayingGame();

    boolean isPlayingGame(InteractID interactID);

    void notifyStartLinkCastResult(boolean z, Surface surface, int i);

    void notifyStopLinkCastResult(boolean z);

    void sendGameCastStatusSEI(boolean z, JSONObject jSONObject);

    void sendGameSeiData(String str, String str2);

    void sendServerMergeCastStatusSEI(boolean z, JSONObject jSONObject);

    void stopGameCastToAudience();

    void stopRunningPlugin(String str);

    void tryGetSwitchGameConfirmDialog(C1463530o4y c1463530o4y, Context context, DataCenter dataCenter, Function0<Unit> function0, Function0<Unit> function02);
}
