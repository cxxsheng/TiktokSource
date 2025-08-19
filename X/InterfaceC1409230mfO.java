package X;

import android.content.Context;
import androidx.fragment.app.Fragment;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import io.reactivex.Observable;
import org.json.JSONObject;

/* renamed from: X.0mfO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public interface InterfaceC1409230mfO extends C0C79 {
    C1451910nmE LIZ(Fragment fragment, Room room);

    InterfaceC18593079w getBroadcastBubbleManager();

    String getLiveCoreVersion();

    boolean hasPoiPermission();

    @Override // X.C0C79
    void init();

    void openPosterGenerateDialog(Context context, C1410530mhU c1410530mhU);

    void savePerfKeva(JSONObject jSONObject);

    Observable<Integer> updateBroadcastRoomHashTag(C1445430nbm c1445430nbm);
}
