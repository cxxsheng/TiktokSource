package X;

import com.bytedance.ies.nle.editor_jni.INLEMediaSession;
import com.bytedance.ies.nle.editor_jni.NLEEditor;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RqK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public abstract class AbstractC712450RqK {
    public InterfaceC712440RqJ LIZ;

    public void LIZ(INLEMediaSession nleSession) {
        Intrinsics.checkNotNullParameter(nleSession, "nleSession");
    }

    public void LIZIZ(INLEMediaSession nleSession) {
        Intrinsics.checkNotNullParameter(nleSession, "nleSession");
    }

    public abstract void LIZJ(NLEEditor nLEEditor);

    public final InterfaceC712440RqJ LIZLLL() {
        InterfaceC712440RqJ interfaceC712440RqJ = this.LIZ;
        if (interfaceC712440RqJ != null) {
            return interfaceC712440RqJ;
        }
        Intrinsics.throwUninitializedPropertyAccessException("managerProxy");
        return null;
    }

    public final void LJFF(String debug) {
        Intrinsics.checkNotNullParameter(debug, "debug");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(getClass().getSimpleName());
        sb.append(": ");
        sb.append(debug);
        String strRelease = StringBuilderCache.release(sb);
        if (this.LIZ != null) {
            LIZLLL().getLogger().logD(strRelease);
        } else {
            C712460RqL.LIZ.LIZ(strRelease, 0);
        }
    }

    public final void LJI(String error) {
        Intrinsics.checkNotNullParameter(error, "error");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(getClass().getSimpleName());
        sb.append(": ");
        sb.append(error);
        String strRelease = StringBuilderCache.release(sb);
        if (this.LIZ != null) {
            LIZLLL().getLogger().logE(strRelease);
        } else {
            C712460RqL.LIZ.LIZ(strRelease, 1);
        }
    }

    public final void LJ(InterfaceC712440RqJ managerProxy) {
        Intrinsics.checkNotNullParameter(managerProxy, "managerProxy");
        this.LIZ = managerProxy;
        synchronized (C712460RqL.LIZ) {
            Iterator it = ((ArrayList) C712460RqL.LIZIZ).iterator();
            int i = 0;
            while (it.hasNext()) {
                Object next = it.next();
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                String str = (String) next;
                if (((Number) ((ArrayList) C712460RqL.LIZJ).get(i)).intValue() == 1) {
                    managerProxy.getLogger().logE(str);
                } else {
                    managerProxy.getLogger().logD(str);
                }
                i = i2;
            }
            ((ArrayList) C712460RqL.LIZIZ).clear();
            ((ArrayList) C712460RqL.LIZJ).clear();
        }
    }
}
