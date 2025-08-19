package X;

import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.028g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5811028g extends C029E implements AnonymousClass0293 {
    public JSONObject LIZIZ;
    public final Map<String, C1EGM> LIZJ;

    @Override // X.AnonymousClass0293
    public final JSONObject getQueryItems() {
        return this.LIZIZ;
    }

    @Override // X.AnonymousClass0293
    public final String LJJIIJZLJL() {
        JSONObject jSONObject = this.LIZIZ;
        if (jSONObject != null) {
            return jSONObject.optString("room_id");
        }
        return null;
    }

    @Override // X.C029E, X.C0OLA
    public final void destory() {
        super.destory();
        ((LinkedHashMap) this.LIZJ).clear();
        this.LIZIZ = null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5811028g(Uri uri, WeakReference blenderContext) {
        super(blenderContext);
        Intrinsics.checkNotNullParameter(blenderContext, "blenderContext");
        this.LIZJ = new LinkedHashMap();
        JSONObject jSONObject = new JSONObject();
        if (uri != null) {
            try {
                Set<String> queryParameterNames = uri.getQueryParameterNames();
                Intrinsics.checkNotNullExpressionValue(queryParameterNames, "getQueryParameterNames(...)");
                for (String str : queryParameterNames) {
                    String queryParameter = uri.getQueryParameter(str);
                    if (queryParameter != null) {
                        jSONObject.put(str, queryParameter);
                    }
                }
                Result.m1866constructorimpl(uri);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.bl.ba.co.glo16.ecb10", "par13qite", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
        this.LIZIZ = jSONObject;
    }
}
