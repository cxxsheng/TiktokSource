package com.bytedance.android.livesdk.ktvimpl.crossplatform.jsb;

import X.C0PAM;
import X.C0PBI;
import X.C269790Ab0;
import X.C648360POl;
import X.C936650aNA;
import com.bytedance.android.live.liveinteract.api.trace.MultiTraceData$TraceBusiness;
import com.bytedance.android.live.liveinteract.api.trace.MultiTraceData$TraceEvent;
import com.bytedance.android.livesdk.message.model.InteractiveSongUserInfo;
import com.bytedance.android.livesdk.message.model.MusicPanel;
import com.google.gson.JsonObject;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final /* synthetic */ class KtvJsbHandler$actionUpdateHandlers$9 extends FunctionReferenceImpl implements Function1<JsonObject, JsonObject> {
    public KtvJsbHandler$actionUpdateHandlers$9(Object obj) {
        super(1, obj, C0PBI.class, "downloadMusic", "downloadMusic(Lcom/google/gson/JsonObject;)Lcom/google/gson/JsonObject;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final JsonObject invoke(JsonObject p0) throws JSONException {
        MusicPanel musicPanelCl1;
        Intrinsics.checkNotNullParameter(p0, "p0");
        C0PBI c0pbi = (C0PBI) this.receiver;
        c0pbi.getClass();
        C0PAM.LIZ("KtvJsbHandler", "downloadMusic");
        c0pbi.LIZ.LJIILIIL(p0);
        JsonObject jsonObject = new JsonObject();
        int i = C648360POl.g;
        C648360POl c648360POlLIZ = C269790Ab0.LIZ();
        Long lValueOf = null;
        if (c648360POlLIZ != null && (musicPanelCl1 = c648360POlLIZ.cl1()) != null) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("music_id", musicPanelCl1.getMusic().LJIILIIL());
            jSONObject.put("music_name", musicPanelCl1.getMusic().getTitle());
            InteractiveSongUserInfo topUser = musicPanelCl1.getTopUser();
            if (topUser != null) {
                lValueOf = Long.valueOf(topUser.getId());
            }
            jSONObject.put("order_user_id", String.valueOf(lValueOf));
            C936650aNA.LIZIZ(MultiTraceData$TraceBusiness.RTChorus, MultiTraceData$TraceEvent.JoinChorus, "StartDownloadMusic", 0, null, jSONObject, 88);
        }
        return jsonObject;
    }
}
