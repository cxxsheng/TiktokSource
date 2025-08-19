package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.InputStream;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.UInt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NyI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C615470NyI {
    public final /* synthetic */ C615490NyK LIZ;
    public final /* synthetic */ InputStream LIZIZ;

    public final void LIZ(C604490Nga observer) {
        Character chValueOf;
        Intrinsics.checkNotNullParameter(observer, "observer");
        Byte b = this.LIZ.LIZ;
        Character chValueOf2 = null;
        numValueOf = null;
        Integer numValueOf = null;
        if (b != null && (chValueOf = Character.valueOf((char) b.byteValue())) != null && chValueOf.charValue() == 0) {
            Byte b2 = this.LIZ.LIZIZ;
            if (b2 != null) {
                byte bByteValue = b2.byteValue();
                UInt.m1961constructorimpl(bByteValue);
                UInt uIntM1955boximpl = UInt.m1955boximpl(bByteValue);
                if (uIntM1955boximpl != null && (numValueOf = Integer.valueOf(uIntM1955boximpl.m2013unboximpl())) != null) {
                    int iIntValue = numValueOf.intValue();
                    for (int i = 0; i < iIntValue; i++) {
                        C615480NyJ c615480NyJ = new C615480NyJ();
                        InputStream inputStream = this.LIZIZ;
                        Intrinsics.checkNotNull(inputStream);
                        Intrinsics.checkNotNullParameter(inputStream, "inputStream");
                        try {
                            c615480NyJ.LIZLLL = System.currentTimeMillis();
                            c615480NyJ.LIZIZ(inputStream);
                            c615480NyJ.LIZ(inputStream);
                            c615480NyJ.LJ = System.currentTimeMillis();
                            Result.m1866constructorimpl(Unit.INSTANCE);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.a.sh.sto.tab1.ssr1.chu.ssr2", "rea", "java/lang/Throwable", ProfileManager.VERSION);
                            Result.m1866constructorimpl(ResultKt.createFailure(th));
                        }
                        observer.LIZJ(c615480NyJ);
                    }
                    observer.LIZ();
                    return;
                }
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ssr fetch fail, data size: ");
            sb.append(numValueOf);
            observer.LIZIZ(new Throwable(StringBuilderCache.release(sb)));
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("ssr fetch fail, status: ");
        Byte b3 = this.LIZ.LIZ;
        if (b3 != null) {
            chValueOf2 = Character.valueOf((char) b3.byteValue());
        }
        sb2.append(chValueOf2);
        observer.LIZIZ(new Throwable(StringBuilderCache.release(sb2)));
    }

    public C615470NyI(C615490NyK c615490NyK, InputStream inputStream) {
        this.LIZ = c615490NyK;
        this.LIZIZ = inputStream;
    }
}
