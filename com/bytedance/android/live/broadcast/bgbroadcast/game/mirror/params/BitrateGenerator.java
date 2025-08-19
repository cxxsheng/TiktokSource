package com.bytedance.android.live.broadcast.bgbroadcast.game.mirror.params;

import X.C301420Bkv;
import X.C301440Bkx;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.google.gson.reflect.TypeToken;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS302S0000000_6;

/* loaded from: classes52.dex */
public final class BitrateGenerator {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS302S0000000_6.get$arr$(5));

    public final C301420Bkv LIZ(C301420Bkv c301420Bkv) {
        if (c301420Bkv != null) {
            List<? extends C301440Bkx> value = new SSettingKey<List<? extends C301440Bkx>>() { // from class: X.0Bky
                {
                    new TypeToken<List<? extends C301440Bkx>>() { // from class: X.0Bkz
                    }.getType();
                }
            }.getValue();
            if (value == null) {
                value = (List) this.LIZ.getValue();
            }
            int i = c301420Bkv.LIZIZ * c301420Bkv.LIZJ;
            Iterator<? extends C301440Bkx> it = value.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                C301440Bkx next = it.next();
                if (c301420Bkv.LJ == next.LIZJ && i >= next.LIZ * next.LIZIZ) {
                    c301420Bkv.LJFF = next.LIZLLL;
                    c301420Bkv.LJI = next.LJ;
                    c301420Bkv.LJII = next.LJFF;
                    c301420Bkv.LJIIJ = next.LJI;
                    break;
                }
            }
            return c301420Bkv;
        }
        return null;
    }
}
