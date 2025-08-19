package X;

import android.content.Context;
import android.os.Looper;
import android.view.View;
import com.ss.android.ugc.aweme.live.dsl.GeckoBinarySource;
import com.ss.android.ugc.aweme.live.dsl.LiveLocalLifeDSLEngine;
import com.ss.android.ugc.aweme.local_life_template_api.IGXEngineTemplateEngine;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FmV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2321041FmV {
    public C2321021FmT LIZ;

    public final void LIZIZ() {
        Looper looper;
        View templateView;
        C2321021FmT c2321021FmT = this.LIZ;
        if (c2321021FmT != null) {
            c2321021FmT.LIZ = null;
            c2321021FmT.LIZLLL = true;
            IGXEngineTemplateEngine iGXEngineTemplateEngine = LiveLocalLifeDSLEngine.LIZIZ;
            if (iGXEngineTemplateEngine != null) {
                C2320901FmH c2320901FmH = c2321021FmT.LIZIZ;
                if (c2320901FmH != null) {
                    templateView = c2320901FmH.getTemplateView();
                } else {
                    templateView = null;
                }
                iGXEngineTemplateEngine.destroyView(templateView);
            }
            c2321021FmT.LIZIZ = null;
            Lazy<GeckoBinarySource> lazy = GeckoBinarySource.LIZLLL;
            GeckoBinarySource geckoBinarySourceLIZ = C2320771Fm4.LIZ();
            geckoBinarySourceLIZ.getClass();
            ((ArrayList) geckoBinarySourceLIZ.LIZIZ).remove(c2321021FmT);
            TransmitHandler transmitHandler = c2321021FmT.LIZJ;
            if (transmitHandler != null && (looper = transmitHandler.getLooper()) != null) {
                ThreadMethodProxy.quitSafely(looper);
            }
        }
    }

    public final void LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (C01JS.LIZ()) {
            if (this.LIZ == null) {
                this.LIZ = new C2321021FmT();
            }
            C2321021FmT c2321021FmT = this.LIZ;
            if (c2321021FmT != null) {
                c2321021FmT.LIZ = context;
                c2321021FmT.LIZJ(false);
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("location", "live_card");
                C2322381Fof.LIZ("dsl_view_preload", linkedHashMap);
            }
        }
    }
}
