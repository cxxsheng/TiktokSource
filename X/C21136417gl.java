package X;

import com.bytedance.platform.aio.channel.js.model.MessageAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.squareup.wire.ProtoWriter;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

@JsonAdapter(MessageAdapter.class)
/* renamed from: X.17gl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21136417gl extends AbstractC1291790jby {

    @SerializedName("operations")
    public List<? extends AbstractC21137117gs> LIZIZ = CollectionsKt__CollectionsKt.emptyList();

    public final List<AbstractC21137117gs> LJ() {
        return this.LIZIZ;
    }

    @Override // X.AbstractC1291790jby
    public final int LIZJ() {
        Iterator<T> it = this.LIZIZ.iterator();
        int iLIZLLL = 0;
        while (it.hasNext()) {
            iLIZLLL += new C21136917gq((AbstractC21137117gs) it.next()).LIZLLL(1);
        }
        return iLIZLLL;
    }

    public final void LJFF(List<? extends AbstractC21137117gs> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.LIZIZ = list;
    }

    @Override // X.AbstractC1291790jby
    public final void LIZ(ProtoWriter protoWriter) {
        Intrinsics.checkNotNullParameter(protoWriter, "protoWriter");
        Iterator<T> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            new C21136917gq((AbstractC21137117gs) it.next()).LIZIZ(protoWriter, 1);
        }
    }
}
