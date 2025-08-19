package X;

import com.bytedance.kmp.live.room.media.MediaTopAreaViewModel;
import com.bytedance.kmp.live.room.message.KmpMessageListenerDelegate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KType;

/* renamed from: X.0bGN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C970880bGN {
    public InterfaceC970870bGM LIZ;
    public final HashMap<String, KmpMessageListenerDelegate> LIZIZ = new HashMap<>();
    public final HashMap<C0GAZ, List<KmpMessageListenerDelegate>> LIZJ = new HashMap<>();

    public final void LIZ(String method, MediaTopAreaViewModel listener) {
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(listener, "listener");
        KType kType = C970890bGO.LIZ.get(method);
        if (kType == null) {
            return;
        }
        KmpMessageListenerDelegate kmpMessageListenerDelegate = this.LIZIZ.get(method);
        if (kmpMessageListenerDelegate == null) {
            kmpMessageListenerDelegate = new KmpMessageListenerDelegate(method, kType);
            this.LIZIZ.put(method, kmpMessageListenerDelegate);
            InterfaceC970870bGM interfaceC970870bGM = this.LIZ;
            if (interfaceC970870bGM != null) {
                interfaceC970870bGM.LIZIZ(method, kmpMessageListenerDelegate.LJ);
            }
        }
        kmpMessageListenerDelegate.LIZLLL.add(listener);
        List<KmpMessageListenerDelegate> arrayList = this.LIZJ.get(listener);
        if (arrayList == null) {
            arrayList = new ArrayList<>();
            this.LIZJ.put(listener, arrayList);
        }
        arrayList.add(kmpMessageListenerDelegate);
    }
}
