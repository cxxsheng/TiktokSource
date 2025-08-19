package X;

import com.squareup.wire.ProtoWriter;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17gq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21136917gq extends AbstractC1291790jby {
    public final AbstractC21137117gs LIZIZ;

    @Override // X.AbstractC1291790jby
    public final int LIZJ() {
        AbstractC21137117gs abstractC21137117gs = this.LIZIZ;
        return abstractC21137117gs.LIZLLL(abstractC21137117gs.LJFF());
    }

    public C21136917gq(AbstractC21137117gs operation) {
        Intrinsics.checkNotNullParameter(operation, "operation");
        this.LIZIZ = operation;
    }

    @Override // X.AbstractC1291790jby
    public final void LIZ(ProtoWriter protoWriter) {
        Intrinsics.checkNotNullParameter(protoWriter, "protoWriter");
        AbstractC21137117gs abstractC21137117gs = this.LIZIZ;
        abstractC21137117gs.LIZIZ(protoWriter, abstractC21137117gs.LJFF());
    }
}
