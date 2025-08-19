package X;

import androidx.lifecycle.LiveData;
import com.bytedance.android.live.revlink.impl.multianchor.utils.MultiEnterRoomTracer;
import java.util.HashMap;
import java.util.Map;
import kotlin.Pair;
import org.json.JSONObject;

/* renamed from: X.171M, reason: invalid class name */
/* loaded from: classes39.dex */
public interface C171M {
    LiveData<Boolean> La();

    LiveData<C20971816vJ> cd();

    C20884716hG dd();

    C20924616nh ed();

    void fd(C17MI c17mi);

    String gd(String str);

    HashMap<String, LiveData<?>> hd();

    MultiEnterRoomTracer id();

    Map<String, LiveData<Pair<String, JSONObject>>> jd();
}
