package X;

import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS625S0200000_50;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt___SequencesKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1EyA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2302791EyA {
    public final AbstractC2302801EyB LIZ;
    public final String LIZIZ;
    public final List<C2302791EyA> LIZJ;

    public final C1919380zwD LIZ(Function1 function1, JSONObject output) throws JSONException {
        Sequence sequenceAsSequence;
        Sequence sequenceMapIndexed;
        Intrinsics.checkNotNullParameter(output, "output");
        if (function1 != null) {
            function1.invoke(this);
        }
        Object obj = null;
        if (!this.LIZ.LIZ(output)) {
            return null;
        }
        String str = this.LIZIZ;
        if (str != null && this.LIZJ == null) {
            return new C1919380zwD(str);
        }
        JSONArray jSONArray = new JSONArray();
        output.put("state", jSONArray);
        List<C2302791EyA> list = this.LIZJ;
        if (list == null || (sequenceAsSequence = CollectionsKt___CollectionsKt.asSequence(list)) == null || (sequenceMapIndexed = SequencesKt___SequencesKt.mapIndexed(sequenceAsSequence, new ALambdaS625S0200000_50(function1, (Function1<? super C2302791EyA, Unit>) jSONArray, (JSONArray) 0))) == null) {
            return null;
        }
        Iterator it = sequenceMapIndexed.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (next != null) {
                obj = next;
                break;
            }
        }
        return (C1919380zwD) obj;
    }

    public C2302791EyA(AbstractC2302801EyB strategy, String str, List<C2302791EyA> list) {
        Intrinsics.checkNotNullParameter(strategy, "strategy");
        this.LIZ = strategy;
        this.LIZIZ = str;
        this.LIZJ = list;
    }
}
