package X;

import com.bytedance.android.livesdk.room.api.IRoomEngine;
import com.bytedance.android.livesdk.room.api.IRoomEngineHookService;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZvX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C919520ZvX implements IRoomEngineHookService {
    public static final C919520ZvX a = new C919520ZvX();
    public static final Set<Function2<IRoomEngine, AbstractC904960ZVj, Unit>> b = new LinkedHashSet();

    @Override // com.bytedance.android.livesdk.room.api.IRoomEngineHookService
    public final void addReadOnlyHook(Function2<? super IRoomEngine, ? super AbstractC904960ZVj, Unit> hook) {
        Intrinsics.checkNotNullParameter(hook, "hook");
        b.add(hook);
    }
}
