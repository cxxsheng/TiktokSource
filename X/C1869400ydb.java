package X;

import com.bytedance.locallife.tempo2.TempoTemplateCard;
import com.bytedance.locallife.tempo2.engine.TempoEngine;

/* renamed from: X.0ydb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1869400ydb {
    public static final void LIZ(TempoTemplateCard tempoTemplateCard) {
        if (tempoTemplateCard == null) {
            return;
        }
        C1869320ydT c1869320ydT = tempoTemplateCard.LIZJ;
        if (c1869320ydT.LIZIZ != null) {
            TempoEngine tempoEngine = c1869320ydT.LIZ;
            tempoEngine.getClass();
            C1869840yeJ c1869840yeJ = tempoEngine.LIZIZ;
            c1869840yeJ.getClass();
            String str = tempoTemplateCard.LIZ;
            if (str != null && c1869840yeJ.LIZ.get(str) == null) {
                c1869840yeJ.LIZ.put(str, tempoTemplateCard);
            }
        }
    }
}
