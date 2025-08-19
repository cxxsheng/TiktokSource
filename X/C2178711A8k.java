package X;

import com.ss.android.ugc.aweme.services.NitaOptAB;
import java.util.List;
import okio.Buffer;
import okio.ByteString;

/* renamed from: X.1A8k, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C2178711A8k {
    public final Buffer LIZ;

    public C2178711A8k(Buffer buffer) {
        this.LIZ = buffer;
    }

    public final void LIZ(List<C2178371A7c> list) {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            ByteString asciiLowercase = list.get(i).LIZ.toAsciiLowercase();
            Integer num = C1ILI.LIZIZ.get(asciiLowercase);
            if (num != null) {
                LIZIZ(num.intValue() + 1, 15);
                ByteString byteString = list.get(i).LIZIZ;
                LIZIZ(byteString.size(), NitaOptAB.OPEN_ALL);
                this.LIZ.write(byteString);
            } else {
                this.LIZ.writeByte(0);
                LIZIZ(asciiLowercase.size(), NitaOptAB.OPEN_ALL);
                this.LIZ.write(asciiLowercase);
                ByteString byteString2 = list.get(i).LIZIZ;
                LIZIZ(byteString2.size(), NitaOptAB.OPEN_ALL);
                this.LIZ.write(byteString2);
            }
        }
    }

    public final void LIZIZ(int i, int i2) {
        if (i < i2) {
            this.LIZ.writeByte(i);
            return;
        }
        this.LIZ.writeByte(0 | i2);
        int i3 = i - i2;
        while (i3 >= 128) {
            this.LIZ.writeByte(128 | (i3 & NitaOptAB.OPEN_ALL));
            i3 >>>= 7;
        }
        this.LIZ.writeByte(i3);
    }
}
