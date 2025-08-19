package com.bytedance.android.livesdk.ktvimpl.crossplatform.jsb;

import X.C0PAM;
import X.C0PBI;
import X.C936650aNA;
import com.bytedance.android.live.liveinteract.api.trace.MultiTraceData$TraceBusiness;
import com.bytedance.android.live.liveinteract.api.trace.MultiTraceData$TraceEvent;
import com.google.gson.JsonObject;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final /* synthetic */ class KtvJsbHandler$actionUpdateHandlers$4 extends FunctionReferenceImpl implements Function1<JsonObject, JsonObject> {
    public KtvJsbHandler$actionUpdateHandlers$4(Object obj) {
        super(1, obj, C0PBI.class, "destroyMusicPlayer", "destroyMusicPlayer(Lcom/google/gson/JsonObject;)Lcom/google/gson/JsonObject;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final JsonObject invoke(JsonObject p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        C0PBI c0pbi = (C0PBI) this.receiver;
        c0pbi.getClass();
        C0PAM.LIZ("KtvJsbHandler", "destroyMusicPlayer");
        JsonObject jsonObject = new JsonObject();
        c0pbi.LIZ.LJFF();
        c0pbi.LIZLLL.clear();
        C936650aNA.LIZIZ(MultiTraceData$TraceBusiness.RTChorus, MultiTraceData$TraceEvent.JoinChorus, "DestroyMusicPlayer", 0, null, new JSONObject(), 88);
        return jsonObject;
    }
}
