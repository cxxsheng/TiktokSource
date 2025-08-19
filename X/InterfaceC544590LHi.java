package X;

import android.content.Context;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* renamed from: X.0LHi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public interface InterfaceC544590LHi {
    C0LG1 LIZ();

    C544620LHl LIZIZ();

    boolean LIZJ();

    Object LIZLLL(String str, List list, InterfaceC544550LHe interfaceC544550LHe, ContinuationImpl continuationImpl);

    Object LJ(Continuation<? super Unit> continuation);

    boolean LJFF();

    Context getContext();

    C544600LHj getRequest();

    String getScope();

    Object requestCheckPermission(C0LG1 c0lg1, Continuation<? super Unit> continuation);
}
