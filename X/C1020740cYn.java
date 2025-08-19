package X;

import android.os.Bundle;
import android.os.Message;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cYn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1020740cYn {
    public static final <DATA> boolean LIZJ(C1020750cYo<DATA> c1020750cYo) {
        Intrinsics.checkNotNullParameter(c1020750cYo, "<this>");
        if (c1020750cYo.LIZ != null) {
            return true;
        }
        return false;
    }

    public static final <DATA> Message LIZ(C1020750cYo<DATA> c1020750cYo) {
        Intrinsics.checkNotNullParameter(c1020750cYo, "<this>");
        Message messageObtain = Message.obtain();
        Object obj = c1020750cYo.LIZ;
        if (obj == null) {
            obj = c1020750cYo.LIZIZ;
        }
        messageObtain.obj = obj;
        messageObtain.setData(c1020750cYo.LIZJ);
        return messageObtain;
    }

    public static final <DATA> C1020750cYo<DATA> LIZIZ(Message message) {
        Intrinsics.checkNotNullParameter(message, "<this>");
        Object obj = message.obj;
        if (obj instanceof Exception) {
            C1020420cYH c1020420cYH = C1020750cYo.LIZLLL;
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type java.lang.Exception");
            Exception error = (Exception) obj;
            Bundle data = message.getData();
            c1020420cYH.getClass();
            Intrinsics.checkNotNullParameter(error, "error");
            return new C1020750cYo<>(null, error, data);
        }
        C1020420cYH c1020420cYH2 = C1020750cYo.LIZLLL;
        Bundle data2 = message.getData();
        c1020420cYH2.getClass();
        return new C1020750cYo<>(obj, null, data2);
    }
}
