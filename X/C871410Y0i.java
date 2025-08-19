package X;

import com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix.SearchCommonCard;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix.card.popular.api.PopularRecommendEvent;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Y0i, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C871410Y0i implements InterfaceC872170Y3g {
    public final SearchCommonCard<?> LIZ;

    @Override // X.InterfaceC872170Y3g
    public final void LIZIZ(String str) {
    }

    @Override // X.InterfaceC872170Y3g
    public final void onPlaying() {
    }

    public final boolean LIZLLL() {
        InterfaceC871420Y0j interfaceC871420Y0jLJJZ = this.LIZ.LJJZ();
        if (interfaceC871420Y0jLJJZ == null || !interfaceC871420Y0jLJJZ.LIZ()) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC872170Y3g
    public final void onPlayPause() {
        InterfaceC871420Y0j interfaceC871420Y0jLJJZ;
        if (LIZLLL() && (interfaceC871420Y0jLJJZ = this.LIZ.LJJZ()) != null) {
            interfaceC871420Y0jLJJZ.onEvent(PopularRecommendEvent.PAUSE_PLAY, null);
        }
    }

    public C871410Y0i(SearchCommonCard<?> card) {
        Intrinsics.checkNotNullParameter(card, "card");
        this.LIZ = card;
    }

    @Override // X.InterfaceC872170Y3g
    public final void LIZ(String str) throws JSONException {
        JSONObject jSONObject;
        if (LIZLLL()) {
            if (str != null && !StringsKt__StringsKt.isBlank(str)) {
                jSONObject = new JSONObject();
                jSONObject.put("fromGroupId", str);
            } else {
                jSONObject = null;
            }
            InterfaceC871420Y0j interfaceC871420Y0jLJJZ = this.LIZ.LJJZ();
            if (interfaceC871420Y0jLJJZ != null) {
                interfaceC871420Y0jLJJZ.onEvent(PopularRecommendEvent.RESUME_PLAY, jSONObject);
            }
        }
    }

    @Override // X.InterfaceC872170Y3g
    public final void LIZJ(String str) throws JSONException {
        JSONObject jSONObject;
        if (LIZLLL()) {
            if (str != null && !StringsKt__StringsKt.isBlank(str)) {
                jSONObject = new JSONObject();
                jSONObject.put("fromGroupId", str);
            } else {
                jSONObject = null;
            }
            InterfaceC871420Y0j interfaceC871420Y0jLJJZ = this.LIZ.LJJZ();
            if (interfaceC871420Y0jLJJZ != null) {
                interfaceC871420Y0jLJJZ.onEvent(PopularRecommendEvent.PLAY_COMPLETED, jSONObject);
            }
        }
    }

    @Override // X.InterfaceC872170Y3g
    public final void onRenderFirstFrame(String str) throws JSONException {
        JSONObject jSONObject;
        if (LIZLLL()) {
            if (str != null && !StringsKt__StringsKt.isBlank(str)) {
                jSONObject = new JSONObject();
                jSONObject.put("fromGroupId", str);
            } else {
                jSONObject = null;
            }
            InterfaceC871420Y0j interfaceC871420Y0jLJJZ = this.LIZ.LJJZ();
            if (interfaceC871420Y0jLJJZ != null) {
                interfaceC871420Y0jLJJZ.onEvent(PopularRecommendEvent.RENDER_FIRST_FRAME, jSONObject);
            }
        }
    }
}
