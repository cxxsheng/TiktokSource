package X;

import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import java.io.IOException;

/* renamed from: X.0nQW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1438450nQW {
    public static boolean LIZ(ProtoReader protoReader) throws IOException {
        int varint32 = protoReader.readVarint32();
        if (varint32 == 0) {
            return false;
        }
        if (varint32 == 1) {
            return true;
        }
        throw new IOException(String.format("Invalid boolean value 0x%02x", Integer.valueOf(varint32)));
    }

    public static void LIZIZ(ProtoReader protoReader) {
        int iPeekFieldEncoding = protoReader.peekFieldEncoding();
        if (iPeekFieldEncoding != 0) {
            if (iPeekFieldEncoding != 1) {
                if (iPeekFieldEncoding != 2) {
                    if (iPeekFieldEncoding == 5) {
                        protoReader.skipFixed32();
                        return;
                    }
                    throw new IllegalStateException("Unexpected field encoding found!");
                }
                protoReader.skipByteArray();
                return;
            }
            protoReader.skipFixed64();
            return;
        }
        protoReader.readVarint64();
    }
}
