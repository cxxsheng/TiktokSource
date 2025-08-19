package X;

import com.lynx.react.bridge.mapbuffer.ReadableMapBuffer;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.Iterator;

/* renamed from: X.1Eh4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2292191Eh4 implements Iterator<C2295351EmA> {
    public int a;
    public final int b;
    public final /* synthetic */ AbstractC2295361EmB c;

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.a < this.b) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [X.1EmA] */
    @Override // java.util.Iterator
    public final C2295351EmA next() {
        final AbstractC2295361EmB abstractC2295361EmB = this.c;
        int i = this.a;
        this.a = i + 1;
        final int iLIZ = abstractC2295361EmB.LIZ(i);
        return new InterfaceC2292051Egq(iLIZ) { // from class: X.1EmA
            public final int LIZ;

            @Override // X.InterfaceC2292081Egt
            public final int LIZ() {
                AbstractC2295361EmB abstractC2295361EmB2 = this.LIZIZ;
                return abstractC2295361EmB2.a.getInt(this.LIZ + abstractC2295361EmB2.c);
            }

            @Override // X.InterfaceC2292081Egt
            public final long LIZIZ() {
                AbstractC2295361EmB abstractC2295361EmB2 = this.LIZIZ;
                return abstractC2295361EmB2.a.getLong(this.LIZ + abstractC2295361EmB2.c);
            }

            @Override // X.InterfaceC2292051Egq, X.InterfaceC2292081Egt
            public final double LIZJ() {
                AbstractC2295361EmB abstractC2295361EmB2 = this.LIZIZ;
                return abstractC2295361EmB2.a.getDouble(this.LIZ + abstractC2295361EmB2.c);
            }

            @Override // X.InterfaceC2292051Egq
            public final int getKey() {
                AbstractC2295361EmB abstractC2295361EmB2 = this.LIZIZ;
                return abstractC2295361EmB2.a.getShort(this.LIZ);
            }

            @Override // X.InterfaceC2292051Egq
            public final ReadableMapBuffer LIZLLL() {
                AbstractC2295361EmB abstractC2295361EmB2 = this.LIZIZ;
                return new ReadableMapBuffer(ByteBuffer.wrap(abstractC2295361EmB2.LIZLLL(this.LIZ + abstractC2295361EmB2.c)), -1);
            }

            @Override // X.InterfaceC2292081Egt
            public final String getString() {
                AbstractC2295361EmB abstractC2295361EmB2 = this.LIZIZ;
                return new String(abstractC2295361EmB2.LIZLLL(this.LIZ + abstractC2295361EmB2.c), Charset.defaultCharset());
            }

            {
                this.LIZ = iLIZ;
            }
        };
    }

    public C2292191Eh4(AbstractC2295361EmB abstractC2295361EmB) {
        this.c = abstractC2295361EmB;
        this.b = abstractC2295361EmB.b;
    }
}
