package X;

import android.os.SystemClock;
import com.bytedance.apm.ApmAgent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.photos.model.SlidesDetailParams;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.horizon.model.HorizonImageLoadParams;
import com.ss.android.ugc.playerkit.model.MediaError;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0tNZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public class C1667260tNZ implements InterfaceC1667280tNb {
    public int LIZ;
    public int LIZIZ;
    public final JSONObject LIZJ;
    public final JSONObject LIZLLL;
    public final JSONObject LJ;
    public boolean LJFF;

    public void LIZLLL() throws JSONException {
        if (!this.LJFF) {
            this.LJFF = true;
            int i = this.LIZIZ | this.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("card duration, status ");
            sb.append(i);
            sb.append(", ");
            sb.append(this.LIZJ);
            sb.append(", ");
            sb.append(this.LIZLLL);
            C105Y.LIZ(this, StringBuilderCache.release(sb));
            ApmAgent.monitorStatusAndEvent("minidetail_card_load", i, this.LIZJ, this.LIZLLL, this.LJ);
        }
    }

    @Override // X.InterfaceC1667280tNb
    public final void LIZ(HorizonImageLoadParams params) throws JSONException {
        Intrinsics.checkNotNullParameter(params, "params");
        this.LIZ = 0;
        SystemClock.elapsedRealtime();
        try {
            this.LIZJ.put("cover_status", 0);
            JSONObject jSONObject = this.LIZJ;
            params.getClass();
            jSONObject.put("is_outer_bitmap", 0);
            Result.m1866constructorimpl(this.LIZLLL.put("cover_duration", params.getDuration()));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.sli.min42.ut.nor4", "ocovlocom10", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        if (this.LIZ > -1) {
            LIZLLL();
        }
    }

    @Override // X.InterfaceC1667280tNb
    public final void LIZIZ(HorizonImageLoadParams params) throws JSONException {
        Intrinsics.checkNotNullParameter(params, "params");
        this.LIZ = 1;
        SystemClock.elapsedRealtime();
        try {
            this.LIZJ.put("cover_status", 1);
            this.LJ.put("cover_error_code", params.LIZLLL);
            this.LJ.put("cover_error_msg", params.getErrorMsg());
            Result.m1866constructorimpl(this.LJ.put("uri", params.LJIIJ));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.sli.min42.ut.nor4", "ocovlofa", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        if (this.LIZ > -1) {
            LIZLLL();
        }
    }

    @Override // X.InterfaceC1667280tNb
    public final void LIZJ(MediaError mediaError) throws JSONException {
        this.LIZIZ = 1;
        try {
            this.LIZJ.put("music_status", 1);
            if (mediaError != null) {
                this.LJ.put("music_error_code", mediaError.errorCode);
                this.LJ.put("music_error_msg", mediaError.sourceId);
                this.LJ.put("uri", mediaError.playUrl);
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.sli.min42.ut.nor4", "oplafa", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        if (this.LIZ > -1) {
            LIZLLL();
        }
    }

    public C1667260tNZ(int i, SlidesDetailParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.LIZ = -1;
        JSONObject jSONObject = new JSONObject();
        this.LIZJ = jSONObject;
        this.LIZLLL = new JSONObject();
        this.LJ = new JSONObject();
        try {
            jSONObject.put("card_index", i);
            String eventType = params.getEventType();
            Result.m1866constructorimpl(jSONObject.put("enter_from", eventType == null ? "" : eventType));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.sli.min42.ut.nor4", "<i", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }
}
