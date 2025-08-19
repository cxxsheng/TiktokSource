package com.bytedance.android.livesdk.ktvimpl.crossplatform.jsb;

import X.C0PAM;
import X.C0PBI;
import X.C0PBJ;
import X.C269790Ab0;
import X.C648360POl;
import X.C936650aNA;
import com.bytedance.android.live.liveinteract.api.trace.MultiTraceData$TraceBusiness;
import com.bytedance.android.live.liveinteract.api.trace.MultiTraceData$TraceEvent;
import com.bytedance.android.livesdk.message.model.InteractiveSongUserInfo;
import com.bytedance.android.livesdk.message.model.KtvMusic;
import com.bytedance.android.livesdk.message.model.MusicPanel;
import com.google.gson.JsonObject;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final /* synthetic */ class KtvJsbHandler$actionUpdateHandlers$2 extends FunctionReferenceImpl implements Function1<JsonObject, JsonObject> {
    public KtvJsbHandler$actionUpdateHandlers$2(Object obj) {
        super(1, obj, C0PBI.class, "pauseMusic", "pauseMusic(Lcom/google/gson/JsonObject;)Lcom/google/gson/JsonObject;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final JsonObject invoke(JsonObject p0) throws JSONException {
        MusicPanel musicPanelCl1;
        Object objValueOf;
        String strLJIJJ;
        InteractiveSongUserInfo topUser;
        String string;
        KtvMusic music;
        KtvMusic music2;
        Intrinsics.checkNotNullParameter(p0, "p0");
        C0PBI c0pbi = (C0PBI) this.receiver;
        c0pbi.getClass();
        C0PAM.LIZ("KtvJsbHandler", "pauseMusic");
        JsonObject jsonObject = new JsonObject();
        C0PBJ c0pbjLIZIZ = c0pbi.LIZIZ();
        if (c0pbjLIZIZ != null) {
            c0pbjLIZIZ.pause();
        }
        int i = C648360POl.g;
        C648360POl c648360POlLIZ = C269790Ab0.LIZ();
        if (c648360POlLIZ != null) {
            musicPanelCl1 = c648360POlLIZ.cl1();
        } else {
            musicPanelCl1 = null;
        }
        JSONObject jSONObject = new JSONObject();
        if (musicPanelCl1 != null && (music2 = musicPanelCl1.getMusic()) != null) {
            objValueOf = Long.valueOf(music2.LJIILIIL());
        } else {
            objValueOf = "0";
        }
        jSONObject.put("music_id", objValueOf);
        String str = "";
        if (musicPanelCl1 == null || (music = musicPanelCl1.getMusic()) == null || (strLJIJJ = music.LJIJJ()) == null) {
            strLJIJJ = "";
        }
        jSONObject.put("music_name", strLJIJJ);
        if (musicPanelCl1 != null && (topUser = musicPanelCl1.getTopUser()) != null && (string = Long.valueOf(topUser.getId()).toString()) != null) {
            str = string;
        }
        jSONObject.put("order_user_id", str);
        C936650aNA.LIZIZ(MultiTraceData$TraceBusiness.RTChorus, MultiTraceData$TraceEvent.JoinChorus, "MusicPause", 0, null, jSONObject, 88);
        return jsonObject;
    }
}
