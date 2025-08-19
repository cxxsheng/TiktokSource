package X;

import android.graphics.Bitmap;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.timon.permission.storage.constant.TimonMediaType;
import java.io.File;
import java.lang.reflect.Field;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Kx2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C538250Kx2 {
    public String LIZ;
    public String LIZIZ;
    public Bitmap LIZJ;
    public File LIZLLL;
    public String LJ;
    public String LJFF;
    public final TimonMediaType LJI;

    public final String toString() throws IllegalAccessException, IllegalArgumentException {
        StringBuffer stringBuffer = new StringBuffer();
        for (Field field : C538250Kx2.class.getDeclaredFields()) {
            Object obj = field.get(this);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(field.getName());
            sb.append(": ");
            sb.append(obj);
            sb.append(" \n");
            stringBuffer.append(StringBuilderCache.release(sb));
        }
        String string = stringBuffer.toString();
        Intrinsics.checkExpressionValueIsNotNull(string, "sb.toString()");
        return string;
    }

    public C538250Kx2(TimonMediaType timonMediaType) {
        this.LJI = timonMediaType;
    }
}
