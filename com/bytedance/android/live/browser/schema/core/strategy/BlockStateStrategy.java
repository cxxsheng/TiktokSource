package com.bytedance.android.live.browser.schema.core.strategy;

import X.AbstractC2302801EyB;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS495S0200000_22;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt___SequencesKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes16.dex */
public final class BlockStateStrategy extends AbstractC2302801EyB {
    public final List<String> LIZIZ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BlockStateStrategy(List<String> keys) {
        super(3);
        Intrinsics.checkNotNullParameter(keys, "keys");
        this.LIZIZ = keys;
    }

    @Override // X.AbstractC2302801EyB
    public final boolean LIZ(JSONObject currentState) throws JSONException {
        Object next;
        Intrinsics.checkNotNullParameter(currentState, "currentState");
        if (!this.LIZIZ.isEmpty()) {
            JSONObject jSONObject = new JSONObject();
            currentState.put("block_key", jSONObject);
            Iterator it = SequencesKt___SequencesKt.map(CollectionsKt___CollectionsKt.asSequence(this.LIZIZ), new ALambdaS495S0200000_22(this, jSONObject, 18)).iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (((Boolean) next).booleanValue()) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            Boolean bool = (Boolean) next;
            if (bool != null) {
                return bool.booleanValue();
            }
            return false;
        }
        "block keys not exists or keys is empty, please check config".toString();
        throw new IllegalStateException("block keys not exists or keys is empty, please check config");
    }
}
