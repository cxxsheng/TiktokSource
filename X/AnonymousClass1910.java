package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.Result;
import kotlin.ResultKt;
import org.json.JSONObject;

/* renamed from: X.1910, reason: invalid class name */
/* loaded from: classes40.dex */
public final class AnonymousClass1910 {
    public final Aweme LIZ;
    public final InterfaceC215114190j LIZIZ;
    public boolean LIZJ;

    public final void LIZ() {
        User author;
        if (this.LIZJ) {
            return;
        }
        InterfaceC215114190j interfaceC215114190j = this.LIZIZ;
        if (interfaceC215114190j != null) {
            JSONObject jSONObject = new JSONObject();
            try {
                Aweme aweme = this.LIZ;
                int i = 0;
                if (aweme != null && (author = aweme.getAuthor()) != null && author.isLive()) {
                    i = 1;
                }
                Result.m1866constructorimpl(jSONObject.put("is_live", i));
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com1.f.man1.liv720", "sene", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
            interfaceC215114190j.LJ("onLiveRoomStatus", jSONObject);
        }
        this.LIZJ = true;
    }

    public AnonymousClass1910(Aweme aweme, InterfaceC215114190j interfaceC215114190j) {
        this.LIZ = aweme;
        this.LIZIZ = interfaceC215114190j;
    }
}
