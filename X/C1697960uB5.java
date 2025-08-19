package X;

import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.playlet.pocket.SeriesViewModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uB5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1697960uB5 implements JsEventSubscriber {
    public final /* synthetic */ C1698070uBG a;
    public final /* synthetic */ SeriesViewModel b;

    @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
    public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
        XReadableMap params;
        String string;
        InterfaceC1698100uBJ interfaceC1698100uBJ;
        InterfaceC1698100uBJ interfaceC1698100uBJ2;
        Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
        if (Intrinsics.areEqual(jsEvent.getEventName(), "openPlatform.openAwemeInnerFeed") && (params = jsEvent.getParams()) != null && (string = params.getString("seriesId")) != null) {
            String string2 = params.getString("awemeId");
            boolean z = params.getBoolean("isClosePanel");
            String string3 = params.getString("type");
            int i = params.getInt("subTagId");
            if (z && (interfaceC1698100uBJ2 = this.a.LIZ) != null) {
                interfaceC1698100uBJ2.dismissDialog();
            }
            if (Intrinsics.areEqual(string3, "relative")) {
                InterfaceC1698100uBJ interfaceC1698100uBJ3 = this.a.LIZ;
                if (interfaceC1698100uBJ3 != null) {
                    interfaceC1698100uBJ3.switchRelatedItem(string2, string, i);
                    return;
                }
                return;
            }
            Aweme awemeNl1 = this.b.Nl1(string2);
            if (awemeNl1 == null || (interfaceC1698100uBJ = this.a.LIZ) == null) {
                return;
            }
            interfaceC1698100uBJ.switchEpisode(awemeNl1);
        }
    }

    public C1697960uB5(C1698070uBG c1698070uBG, SeriesViewModel seriesViewModel) {
        this.a = c1698070uBG;
        this.b = seriesViewModel;
    }
}
