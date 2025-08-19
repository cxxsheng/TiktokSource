package X;

import com.ss.ugc.live.sdk.platform.MessagePlatform;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aQi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C938850aQi implements InterfaceC938860aQj {
    public static final Map<String, Class<?>> LIZ = new ConcurrentHashMap();

    @Override // X.InterfaceC938860aQj
    public final Object LIZ(String method, byte[] payload) {
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(payload, "payload");
        MessagePlatform.LJIIJ.getClass();
        List<InterfaceC938860aQj> list = MessagePlatform.LJ;
        Object objLIZ = null;
        int i = 0;
        while (true) {
            CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) list;
            if (i >= copyOnWriteArrayList.size() || (objLIZ = ((InterfaceC938860aQj) copyOnWriteArrayList.get(i)).LIZ(method, payload)) != null) {
                break;
            }
            i++;
        }
        return objLIZ;
    }
}
