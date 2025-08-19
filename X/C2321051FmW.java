package X;

import android.content.Context;
import android.os.Looper;
import android.view.View;
import com.alibaba.gaiax.api.IGXTemplateEngine;
import com.bytedance.locallife.live.dsl.GeckoBinarySource;
import com.bytedance.locallife.live.dsl.LiveLocalLifeDSLEngine;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FmW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2321051FmW {
    public C2321011FmS LIZ;

    public final void LIZIZ() {
        Looper looper;
        View templateView;
        C2321011FmS c2321011FmS = this.LIZ;
        if (c2321011FmS != null) {
            c2321011FmS.LIZ = null;
            c2321011FmS.LIZLLL = true;
            IGXTemplateEngine iGXTemplateEngine = LiveLocalLifeDSLEngine.LIZIZ;
            if (iGXTemplateEngine != null) {
                C2320911FmI c2320911FmI = c2321011FmS.LIZIZ;
                if (c2320911FmI != null) {
                    templateView = c2320911FmI.getTemplateView();
                } else {
                    templateView = null;
                }
                iGXTemplateEngine.destroyView(templateView);
            }
            c2321011FmS.LIZIZ = null;
            Lazy<GeckoBinarySource> lazy = GeckoBinarySource.LIZLLL;
            GeckoBinarySource geckoBinarySourceLIZ = C2320831FmA.LIZ();
            geckoBinarySourceLIZ.getClass();
            ((ArrayList) geckoBinarySourceLIZ.LIZIZ).remove(c2321011FmS);
            TransmitHandler transmitHandler = c2321011FmS.LIZJ;
            if (transmitHandler != null && (looper = transmitHandler.getLooper()) != null) {
                ThreadMethodProxy.quitSafely(looper);
            }
        }
    }

    public final void LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (C5830028z.LIZ()) {
            if (this.LIZ == null) {
                this.LIZ = new C2321011FmS();
            }
            C2321011FmS c2321011FmS = this.LIZ;
            if (c2321011FmS != null) {
                c2321011FmS.LIZ = context;
                c2321011FmS.LIZJ(false);
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("location", "live_card");
                C2322351Foc.LIZ("dsl_view_preload", linkedHashMap);
            }
        }
    }
}
