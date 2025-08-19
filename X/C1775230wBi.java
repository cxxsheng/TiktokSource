package X;

import android.graphics.Rect;
import android.os.Handler;
import android.os.Message;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;

/* renamed from: X.0wBi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1775230wBi {
    public static final String LJIIJ = C1775230wBi.class.getSimpleName();
    public final C1774960wBH LIZ;
    public PthreadHandlerThreadV2 LIZIZ;
    public TransmitHandler LIZJ;
    public C1775260wBl LIZLLL;
    public final Handler LJ;
    public Rect LJFF;
    public boolean LJI;
    public final Object LJII = new Object();
    public final C1775240wBj LJIIIIZZ = new Handler.Callback() { // from class: X.0wBj
        @Override // android.os.Handler.Callback
        public final boolean handleMessage(Message message) {
            try {
                StackCarrier.replay(message);
                LIZ(message);
                StackCarrier.restore();
                return true;
            } catch (Throwable th) {
                StackCarrier.restore();
                throw th;
            }
        }

        /* JADX WARN: Can't wrap try/catch for region: R(12:6|(1:(11:9|(4:11|(4:13|(1:15)|60|16)|59|27)|28|(1:30)(1:32)|31|57|33|(1:35)(1:36)|56|40|(2:42|(1:44))(2:52|(1:54)))(3:17|(1:19)|61))(3:20|(4:22|(1:24)|63|25)|62)|26|28|(0)(0)|31|57|33|(0)(0)|56|40|(0)(0)) */
        /* JADX WARN: Code restructure failed: missing block: B:37:0x00e2, code lost:
        
            r1 = move-exception;
         */
        /* JADX WARN: Code restructure failed: missing block: B:38:0x00e3, code lost:
        
            r6.LIZ.reset();
         */
        /* JADX WARN: Code restructure failed: missing block: B:39:0x00e8, code lost:
        
            throw r1;
         */
        /* JADX WARN: Removed duplicated region for block: B:30:0x0082  */
        /* JADX WARN: Removed duplicated region for block: B:32:0x00b4  */
        /* JADX WARN: Removed duplicated region for block: B:35:0x00d6 A[Catch: all -> 0x00e2, Exception -> 0x00e9, TryCatch #2 {Exception -> 0x00e9, all -> 0x00e2, blocks: (B:33:0x00d0, B:35:0x00d6, B:36:0x00dd), top: B:57:0x00d0 }] */
        /* JADX WARN: Removed duplicated region for block: B:36:0x00dd A[Catch: all -> 0x00e2, Exception -> 0x00e9, TRY_LEAVE, TryCatch #2 {Exception -> 0x00e9, all -> 0x00e2, blocks: (B:33:0x00d0, B:35:0x00d6, B:36:0x00dd), top: B:57:0x00d0 }] */
        /* JADX WARN: Removed duplicated region for block: B:42:0x00f0  */
        /* JADX WARN: Removed duplicated region for block: B:52:0x013d  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void LIZ(android.os.Message r20) {
            /*
                Method dump skipped, instructions count: 332
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: X.C1775240wBj.LIZ(android.os.Message):void");
        }
    };
    public final C1775100wBV LJIIIZ = new C1775100wBV(this);

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0wBj] */
    public C1775230wBi(C1774960wBH c1774960wBH, C1775260wBl c1775260wBl, TransmitHandler transmitHandler) {
        C783660Uht.LIZ();
        this.LIZ = c1774960wBH;
        this.LIZLLL = c1775260wBl;
        this.LJ = transmitHandler;
    }
}
