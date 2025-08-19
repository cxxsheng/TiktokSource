package X;

import android.content.Context;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.ss.android.ugc.aweme.ad.feed.detailfeed.AdDetailFeedParam;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.19Oe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21573319Oe {
    public final Context LIZ;
    public boolean LIZIZ;
    public final C21574219On LIZJ;
    public final C21574019Ol LIZLLL;
    public Function0<Unit> LJ;
    public Function1<? super JSONObject, Unit> LJFF;
    public Function0<Unit> LJI;
    public Function0<Unit> LJII;
    public Function0<Unit> LJIIIIZZ;
    public Function0<Unit> LJIIIZ;
    public String LJIIJ;
    public String LJIIJJI;
    public String LJIIL;
    public String LJIILIIL;
    public Aweme LJIILJJIL;
    public AdDetailFeedParam LJIILL;

    /* JADX WARN: Type inference failed for: r0v1, types: [X.19On] */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.19Ol] */
    public C21573319Oe(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
        this.LIZJ = new JsEventSubscriber() { // from class: X.19On
            @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
            public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
                Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
                Function0<Unit> function0 = this.a.LJ;
                if (function0 != null) {
                    function0.invoke();
                }
            }
        };
        this.LIZLLL = new JsEventSubscriber() { // from class: X.19Ol
            @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
            public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
                JSONObject jSONObject;
                Map<String, Object> map;
                Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
                Function1<? super JSONObject, Unit> function1 = this.a.LJFF;
                if (function1 != null) {
                    XReadableMap params = jsEvent.getParams();
                    if (params != null && (map = params.toMap()) != null) {
                        jSONObject = new JSONObject(map);
                    } else {
                        jSONObject = null;
                    }
                    function1.invoke(jSONObject);
                }
            }
        };
        this.LJIIJ = "";
        this.LJIIJJI = "";
        this.LJIIL = "";
        this.LJIILIIL = "";
    }
}
