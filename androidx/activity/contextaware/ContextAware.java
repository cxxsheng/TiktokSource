package androidx.activity.contextaware;

import X.InterfaceC2280721E8t;
import android.content.Context;

/* loaded from: classes46.dex */
public interface ContextAware {
    void addOnContextAvailableListener(InterfaceC2280721E8t interfaceC2280721E8t);

    Context peekAvailableContext();

    void removeOnContextAvailableListener(InterfaceC2280721E8t interfaceC2280721E8t);
}
