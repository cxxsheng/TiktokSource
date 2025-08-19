package com.bytedance.android.anniex.lite.flow.base.model;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.Closeable;
import java.io.IOException;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;

/* loaded from: classes3.dex */
public abstract class AnnieXModel {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(4));

    public final void LIZ() throws IOException {
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.LIZ.getValue();
        if (concurrentHashMap != null) {
            Iterator it = concurrentHashMap.entrySet().iterator();
            while (it.hasNext()) {
                Object value = ((Map.Entry) it.next()).getValue();
                if (value != null && (value instanceof Closeable)) {
                    try {
                        ((Closeable) value).close();
                    } catch (IOException e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.ann1.lit.flo.ba.mo.ann87", "clowrunexc", "java/io/IOException", ProfileManager.VERSION);
                        throw new RuntimeException(e);
                    }
                }
            }
        }
        ConcurrentHashMap concurrentHashMap2 = (ConcurrentHashMap) this.LIZ.getValue();
        if (concurrentHashMap2 != null) {
            concurrentHashMap2.clear();
        }
    }
}
