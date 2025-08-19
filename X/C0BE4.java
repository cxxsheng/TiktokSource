package X;

import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import io.reactivex.subjects.BehaviorSubject;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0BE4, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0BE4 implements InterfaceC281350Ate {
    public static final C0BE4 LIZ = new C0BE4();
    public static final String LIZIZ = String.valueOf(AppContextManager.INSTANCE.getAppId());
    public static final HashMap<String, BehaviorSubject<JSONObject>> LIZJ = new HashMap<>();
    public static final List<InterfaceC300990BkE> LIZLLL = new ArrayList();
    public static final TransmitHandler LJ;
    public static final String LJFF;

    static {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "SmartClientManager_<clinit>_handlerForMainThread");
        LJ = transmitHandler;
        LJFF = "pitaya_live_business_frenercy";
    }

    public final void LIZ(String sceneName) {
        Intrinsics.checkNotNullParameter(sceneName, "sceneName");
        LIZJ.remove(sceneName);
    }

    public final BehaviorSubject<JSONObject> LIZIZ(String sceneName) {
        Intrinsics.checkNotNullParameter(sceneName, "sceneName");
        HashMap<String, BehaviorSubject<JSONObject>> map = LIZJ;
        BehaviorSubject<JSONObject> behaviorSubject = map.get(sceneName);
        if (behaviorSubject == null) {
            BehaviorSubject<JSONObject> behaviorSubjectCreate = BehaviorSubject.create();
            map.put(sceneName, behaviorSubjectCreate);
            return behaviorSubjectCreate;
        }
        return behaviorSubject;
    }
}
