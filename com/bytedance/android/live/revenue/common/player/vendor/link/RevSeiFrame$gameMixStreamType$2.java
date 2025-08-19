package com.bytedance.android.live.revenue.common.player.vendor.link;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.json.JSONObject;

/* loaded from: classes12.dex */
public /* synthetic */ class RevSeiFrame$gameMixStreamType$2 extends FunctionReferenceImpl implements Function0<Integer> {
    public RevSeiFrame$gameMixStreamType$2(Object obj) {
        super(0, obj, RevSeiFrame.class, "parseGameMixStreamType", "parseGameMixStreamType()I", 0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    public final Integer invoke() {
        int iOptInt;
        JSONObject jSONObjectLIZJ = ((RevSeiFrame) this.receiver).LIZJ();
        if (jSONObjectLIZJ != null) {
            iOptInt = jSONObjectLIZJ.optInt("mix_stream_type");
        } else {
            iOptInt = 0;
        }
        return Integer.valueOf(iOptInt);
    }
}
