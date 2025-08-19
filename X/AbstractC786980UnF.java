package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import org.json.JSONObject;

/* renamed from: X.0UnF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public abstract class AbstractC786980UnF implements Observer<Pair<? extends Integer, ? extends Long>> {
    public abstract boolean LIZ(Pair<Integer, Long> pair);

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        Pair<Integer, Long> pair = (Pair) obj;
        if (pair != null && LIZ(pair)) {
            JSONObject jSONObject = new JSONObject();
            try {
                Result.m1866constructorimpl(jSONObject.put("open_with_music_id", String.valueOf(pair.getSecond().longValue())));
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.d.h.lun.lun11", "ocha1", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
            int iIntValue = pair.getFirst().intValue();
            if (iIntValue != 0) {
                if (iIntValue != 2) {
                    if (iIntValue == 3) {
                        EventBusWrapper.post(new C786990UnG("playMusicStop", jSONObject));
                        return;
                    }
                    return;
                }
                EventBusWrapper.post(new C786990UnG("playMusicStart", jSONObject));
                return;
            }
            EventBusWrapper.post(new C786990UnG("playMusicEnd", jSONObject));
        }
    }
}
