package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.api.exceptions.local.JSONParseException;
import com.ss.android.ugc.aweme.base.api.exceptions.local.ResponseWrongFormatException;
import com.ss.android.ugc.aweme.utils.JsonParseUtils;
import java.util.List;
import org.json.JSONArray;

/* renamed from: X.0hln, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public class C1221000hln<T> implements InterfaceC535700Ksv<List<T>> {
    @Override // X.InterfaceC535700Ksv
    public final Object LIZ(Object obj) {
        if (obj instanceof JSONArray) {
            try {
                return JsonParseUtils.LIZIZ(obj.toString(), null);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ap.api.api23", "pa", "java/lang/Throwable", ProfileManager.VERSION);
                throw new JSONParseException(th);
            }
        }
        throw new ResponseWrongFormatException();
    }
}
