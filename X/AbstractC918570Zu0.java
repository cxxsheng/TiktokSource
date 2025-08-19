package X;

import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* renamed from: X.0Zu0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public abstract class AbstractC918570Zu0 implements InterfaceC918870ZuU {
    public long LIZ;
    public long LIZIZ;
    public long LIZJ;
    public long LIZLLL;
    public int LJ;
    public final List<InterfaceC918830ZuQ> LJFF = new ArrayList();
    public final List<byte[]> LJI = new LinkedList();
    public final List<byte[]> LJII = new LinkedList();
    public final Object LJIIIIZZ = new Object();
    public boolean LJIIIZ = false;

    public abstract void LIZIZ(long j, ByteBuffer byteBuffer);

    public abstract void LIZLLL(long j, long j2);

    public static long LJI() {
        return C917970Zt2.LJIIIZ.getValue().LJ();
    }

    public final void LJFF() {
        this.LIZ = 0L;
        this.LIZIZ = 0L;
        this.LIZJ = 0L;
        this.LJ = 0;
        ((LinkedList) this.LJI).clear();
        ((LinkedList) this.LJII).clear();
        this.LJIIIZ = false;
        this.LIZLLL = 0L;
    }

    public final void LJ(int i) {
        Iterator it = ((ArrayList) this.LJFF).iterator();
        while (it.hasNext()) {
            ((InterfaceC918830ZuQ) it.next()).LJIIZILJ();
        }
    }

    public final void LIZJ(int i, long j, long j2, byte[] bArr) {
        Iterator it = ((ArrayList) this.LJFF).iterator();
        while (it.hasNext()) {
            ((InterfaceC918830ZuQ) it.next()).LJFF(i, j, j2, bArr);
        }
    }
}
