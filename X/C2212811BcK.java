package X;

import com.bytedance.ecg_engine.sdk.internal.AndroidFriendlyRandomHolder;
import java.util.Random;
import java.util.concurrent.ThreadLocalRandom;

/* renamed from: X.1BcK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2212811BcK {
    public static InterfaceC2212781BcH<Random> LIZ() {
        if ("Dalvik".equals(System.getProperty("java.vm.name"))) {
            return AndroidFriendlyRandomHolder.INSTANCE;
        }
        return new InterfaceC2212781BcH() { // from class: X.1Bb4
            @Override // X.InterfaceC2212781BcH
            public final Object get() {
                return ThreadLocalRandom.current();
            }
        };
    }
}
