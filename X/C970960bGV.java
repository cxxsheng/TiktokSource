package X;

import Y.AActionS72S1200000_23;
import androidx.lifecycle.ViewModelStore;
import com.bytedance.kmp.live.base.RoomBaseContext;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.CompletableSubject;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bGV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C970960bGV {
    public static final C970980bGX LIZ;

    static {
        new ViewModelStore();
        LIZ = new C970980bGX();
    }

    public static final void LIZ(RoomBaseContext roomBaseContext, String str) {
        Intrinsics.checkNotNullParameter(roomBaseContext, "<this>");
        C970980bGX c970980bGX = LIZ;
        synchronized (c970980bGX) {
            c970980bGX.LIZ(str);
            CompletableSubject completableSubject = new CompletableSubject();
            Disposable disposableSubscribe = completableSubject.subscribe(new AActionS72S1200000_23(c970980bGX, str, roomBaseContext, 1));
            Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "delayed.subscribe {\n    …Remove(key, dc)\n        }");
            c970980bGX.LIZ.put(str, new C970970bGW(roomBaseContext, disposableSubscribe));
            roomBaseContext.a.subscribe(completableSubject);
        }
    }
}
