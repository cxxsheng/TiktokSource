package X;

import android.util.LruCache;
import com.lynx.tasm.TemplateBundle;
import com.lynx.tasm.base.TraceEvent;
import com.ss.android.ugc.aweme.search.utils.DynamicTool;
import java.nio.ByteBuffer;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Yxl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C895420Yxl {
    public static final int[] LIZ = new int[103];
    public static final C895410Yxk LIZIZ;

    /* JADX WARN: Type inference failed for: r0v11, types: [X.0Yxk] */
    static {
        int i = 48;
        do {
            LIZ[i] = i - 48;
            i++;
        } while (i <= 57);
        int i2 = 65;
        do {
            LIZ[i2] = (i2 - 65) + 10;
            i2++;
        } while (i2 <= 70);
        int i3 = 97;
        do {
            LIZ[i3] = (i3 - 97) + 10;
            i3++;
        } while (i3 <= 102);
        LIZIZ = new LruCache<Integer, TemplateBundle>() { // from class: X.0Yxk
            @Override // android.util.LruCache
            public final int sizeOf(Integer num, TemplateBundle templateBundle) {
                num.intValue();
                TemplateBundle value = templateBundle;
                Intrinsics.checkNotNullParameter(value, "value");
                return (value.getTemplateSize() * 3) / 2;
            }
        };
    }

    public static byte[] LIZ(String str) {
        boolean z;
        byte[] bArrArray;
        if (DynamicTool.LIZIZ()) {
            TraceEvent.beginSection(0L, "TemplateBundleManager:hexStringToBytes");
        }
        try {
            if (str.length() == 0) {
                z = true;
            } else {
                z = false;
            }
            if (!z && str.length() % 2 == 0) {
                ByteBuffer byteBufferAllocate = ByteBuffer.allocate(str.length() / 2);
                for (int i = 0; i < str.length(); i += 2) {
                    int[] iArr = LIZ;
                    byteBufferAllocate.put((byte) (iArr[str.charAt(i + 1)] | (iArr[str.charAt(i)] << 4)));
                }
                bArrArray = byteBufferAllocate.array();
            } else {
                bArrArray = null;
            }
            return bArrArray;
        } finally {
            if (DynamicTool.LIZIZ()) {
                TraceEvent.endSection(0L, "TemplateBundleManager:hexStringToBytes");
            }
        }
    }
}
