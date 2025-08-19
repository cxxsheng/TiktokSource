package com.bytedance.android.live.revenue.common.player.vendor.link;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.json.JSONObject;

/* loaded from: classes12.dex */
public /* synthetic */ class RevSeiFrame$gameFull$2 extends FunctionReferenceImpl implements Function0<Integer> {
    public RevSeiFrame$gameFull$2(Object obj) {
        super(0, obj, RevSeiFrame.class, "parseGameFull", "parseGameFull()I", 0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    public final Integer invoke() {
        int iOptInt;
        JSONObject jSONObjectLIZJ = ((RevSeiFrame) this.receiver).LIZJ();
        if (jSONObjectLIZJ != null) {
            iOptInt = jSONObjectLIZJ.optInt("game_full_v2");
        } else {
            iOptInt = 0;
        }
        return Integer.valueOf(iOptInt);
    }
}
