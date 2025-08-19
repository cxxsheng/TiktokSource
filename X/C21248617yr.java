package X;

import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.internal.FlexModelInternalProcessor;
import java.util.logging.Level;
import java.util.logging.Logger;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17yr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21248617yr {
    public static final C21248617yr LIZ = new C21248617yr();
    public static final boolean LIZIZ = true;
    public static InterfaceC21248817yt LIZJ = new InterfaceC21248817yt() { // from class: X.186n
        public final Logger LIZ = Logger.getLogger("ModelX");

        @Override // X.InterfaceC21248817yt
        public void error(String message) {
            Intrinsics.checkNotNullParameter(message, "message");
            this.LIZ.log(Level.SEVERE, message);
        }
    };
    public static final C1486020ofF LIZLLL = new C1486020ofF();

    @JvmStatic
    public static final <T> boolean LIZ(Class<T> type) {
        Intrinsics.checkNotNullParameter(type, "type");
        Object obj = FlexModelInternalProcessor.LIZ;
        if (C21247417yf.LIZ.LIZ(type) != null) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final <T extends InterfaceC21248317yo<?>> T LIZLLL(Class<T> type) {
        Intrinsics.checkNotNullParameter(type, "type");
        InterfaceC21248117ym interfaceC21248117ymLIZ = C21247417yf.LIZ.LIZ(type);
        if (interfaceC21248117ymLIZ != null) {
            return (T) interfaceC21248117ymLIZ.LIZJ();
        }
        return (T) C21248917yu.LIZLLL(type, "{}", false);
    }

    @JvmStatic
    public static final <T> T LIZIZ(ProtoReader reader, Class<T> type) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(type, "type");
        return (T) FlexModelInternalProcessor.LIZIZ(reader, type);
    }

    @JvmStatic
    public static final <T> T LIZJ(byte[] bytes, Class<T> type) {
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        Intrinsics.checkNotNullParameter(type, "type");
        ProtoReader protoReader = new ProtoReader();
        protoReader.setup(new C12XH(bytes));
        return (T) FlexModelInternalProcessor.LIZIZ(protoReader, type);
    }
}
