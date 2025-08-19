package com.bytedance.android.ec.core.kmp;

import com.bytedance.kmp.shopping.host.event.IECEventService;

/* loaded from: classes12.dex */
public final class EventImpl implements IECEventService {
    public static volatile EventImpl LIZ;

    public static EventImpl LJJLIIJ() {
        if (LIZ == null) {
            synchronized (EventImpl.class) {
                if (LIZ == null) {
                    LIZ = new EventImpl();
                }
            }
        }
        return LIZ;
    }
}
