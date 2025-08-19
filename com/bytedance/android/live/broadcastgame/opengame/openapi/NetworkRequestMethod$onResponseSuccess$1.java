package com.bytedance.android.live.broadcastgame.opengame.openapi;

import X.C1475110oNe;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes25.dex */
public final class NetworkRequestMethod$onResponseSuccess$1 extends Lambda implements Function0<Unit> {
    public final /* synthetic */ String $data;
    public final /* synthetic */ JSONObject $header;
    public final /* synthetic */ int $statusCode;
    public final /* synthetic */ C1475110oNe this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NetworkRequestMethod$onResponseSuccess$1(int i, JSONObject jSONObject, C1475110oNe c1475110oNe, String str) {
        super(0);
        this.$statusCode = i;
        this.$header = jSONObject;
        this.this$0 = c1475110oNe;
        this.$data = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("statusCode", this.$statusCode);
        jSONObject.put("header", this.$header);
        C1475110oNe c1475110oNe = this.this$0;
        jSONObject.put("data", this.$data);
        c1475110oNe.LJIIZILJ(jSONObject);
        return Unit.INSTANCE;
    }
}
