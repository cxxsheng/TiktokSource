package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.common.memory.MemoryTrimType;
import com.facebook.common.memory.MemoryTrimmable;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;

/* renamed from: X.0jGP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1278420jGP implements InterfaceC1889020z9F {
    public final CopyOnWriteArraySet<MemoryTrimmable> LIZ = new CopyOnWriteArraySet<>();

    @Override // X.InterfaceC1889020z9F
    public final void registerMemoryTrimmable(MemoryTrimmable memoryTrimmable) {
        if (memoryTrimmable != null) {
            this.LIZ.add(memoryTrimmable);
        }
    }

    public final void LIZ(MemoryTrimType memoryTrimType) {
        try {
            Iterator<MemoryTrimmable> it = this.LIZ.iterator();
            while (it.hasNext()) {
                it.next().trim(memoryTrimType);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.lig21.loa.FrescoMemoryTrimmableRegistry", "trimMemory", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }
}
