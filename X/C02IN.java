package X;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Ref;

/* renamed from: X.02IN, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02IN {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Multi-variable type inference failed */
    public static final void LIZ(Ref.IntRef intRef, List<Integer> list, Ref.ObjectRef<String> objectRef, String str) {
        int i = intRef.element;
        if (i > 0) {
            ((ArrayList) list).add(Integer.valueOf(i));
        }
        intRef.element = 1;
        objectRef.element = str;
    }
}
