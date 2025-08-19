package X;

import android.view.ViewGroup;
import com.bytedance.ies.android.rifle.loader.IRifleContainerViewHandler;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.bytedance.sdk.openadsdk.playable.PlayablePlugin;
import com.ss.android.ugc.aweme.commercialize.service.ISendTrackService;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.19Io, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21558719Io {
    public final C19JY LIZ;
    public final C21558619In LIZIZ;
    public final ViewGroup LIZJ;
    public boolean LIZLLL;
    public String LJ;
    public IRifleContainerViewHandler LJFF;
    public boolean LJI;
    public final C19IL LJII;
    public final C21558319Ik LJIIIIZZ;
    public final C21558519Im LJIIIZ;

    public final boolean LIZ(Js2NativeEvent js2NativeEvent) {
        XReadableMap params = js2NativeEvent.getParams();
        if (params == null) {
            return false;
        }
        String string = params.getString("playable_event_id");
        if (string.length() == 0 || this.LJ.length() == 0) {
            return false;
        }
        return Intrinsics.areEqual(string, this.LJ);
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.19IL] */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.19Ik] */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.19Im] */
    public C21558719Io(C19JY c19jy, C21558619In c21558619In, ViewGroup popupContainer) {
        Intrinsics.checkNotNullParameter(popupContainer, "popupContainer");
        this.LIZ = c19jy;
        this.LIZIZ = c21558619In;
        this.LIZJ = popupContainer;
        this.LJ = "";
        this.LJII = new JsEventSubscriber() { // from class: X.19IL
            @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
            public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
                Function0<Unit> function0;
                Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
                if (!this.a.LIZ(jsEvent)) {
                    return;
                }
                C21558619In c21558619In2 = this.a.LIZIZ;
                if (c21558619In2 != null && (function0 = c21558619In2.f4500m) != null) {
                    function0.invoke();
                }
                C19I4.LJIIJ("draw_ad", "othershow", "share_page", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("ugc_event", "ugc_share")));
            }
        };
        this.LJIIIIZZ = new JsEventSubscriber() { // from class: X.19Ik
            @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
            public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
                XReadableMap params;
                Map<String, Object> mapEmptyMap;
                Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
                if (!this.a.LIZ(jsEvent) || (params = jsEvent.getParams()) == null) {
                    return;
                }
                XReadableMap map = params.getMap("ad_extra_data");
                if (map == null || (mapEmptyMap = map.toMap()) == null) {
                    mapEmptyMap = MapsKt__MapsKt.emptyMap();
                }
                C19I4.LJIIJ(params.getString("tag"), params.getString("label"), params.getString("refer"), mapEmptyMap);
            }
        };
        this.LJIIIZ = new JsEventSubscriber() { // from class: X.19Im
            @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
            public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
                int replayCount;
                PlayablePlugin playablePlugin;
                PlayablePlugin playablePlugin2;
                Function2<? super String, ? super JSONObject, Unit> function2;
                AwemeRawAd awemeRawAd;
                Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
                if (!this.a.LIZ(jsEvent)) {
                    return;
                }
                this.a.LIZJ.setVisibility(8);
                C21558719Io c21558719Io = this.a;
                C21558619In c21558619In2 = c21558719Io.LIZIZ;
                if (c21558619In2 != null && (awemeRawAd = c21558619In2.e) != null) {
                    ISendTrackService.LIZ.getClass();
                    C930390aD4.LIZ().LIZ("play", awemeRawAd.getPlayTrackUrlList(), awemeRawAd.getCreativeId(), awemeRawAd.getLogExtra());
                }
                C21558619In c21558619In3 = c21558719Io.LIZIZ;
                if (c21558619In3 != null && (function2 = c21558619In3.l) != null) {
                    function2.invoke("play", C19I4.LIZ(c21558619In3.d));
                }
                C19I4.LIZ.LIZJ("playable_play_again");
                C19JY c19jy2 = this.a.LIZ;
                if (c19jy2 != null && (playablePlugin2 = c19jy2.LIZJ) != null) {
                    playablePlugin2.playableSendReplay();
                    playablePlugin2.setEnterFrom(2);
                }
                boolean z = C19IA.LIZ;
                C19JY c19jy3 = this.a.LIZ;
                if (c19jy3 != null && (playablePlugin = c19jy3.LIZJ) != null) {
                    replayCount = playablePlugin.getReplayCount();
                } else {
                    replayCount = 0;
                }
                C19IA.LJIIJJI = replayCount;
                C19IA.LJIILLIIL = 2;
                C19IA.LJIJ = false;
            }
        };
    }
}
