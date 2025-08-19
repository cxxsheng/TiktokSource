package X;

import com.bytedance.ies.ezlist.adapter.EzListAdapter;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XGc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C850030XGc<Key, Value> {
    public final EzListAdapter<Key, Value> LIZ;
    public final C850040XGd LIZIZ;
    public volatile boolean LIZJ;
    public final C850140XGn LIZLLL;

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0XGn] */
    public C850030XGc(EzListAdapter<Key, Value> adapter, C850040XGd concatConfig) {
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        Intrinsics.checkNotNullParameter(concatConfig, "concatConfig");
        this.LIZ = adapter;
        this.LIZIZ = concatConfig;
        this.LIZLLL = new Object() { // from class: X.0XGn
        };
    }
}
