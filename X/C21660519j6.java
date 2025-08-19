package X;

import com.GlobalProxyLancet;
import com.bytedance.applog.filter.NativeFilterJNI;
import com.bytedance.applog.log.NativeLogWrapper;
import com.bytedance.applog.priority.PriorityWrapper;
import java.util.HashSet;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.19j6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21660519j6 extends AbstractC21666219k1 {
    public final String LIZLLL;
    public boolean LJ;

    @Override // X.AbstractC21666219k1
    public final boolean LIZLLL(String str) {
        return false;
    }

    @Override // X.AbstractC21666219k1
    public final boolean LJ(HashSet<String> hashSet, String str) {
        return false;
    }

    @Override // X.InterfaceC21673419lB
    public final boolean LIZ() {
        return !this.LJ;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C21660519j6(final C21664919jo appLogInstance, final JSONObject jSONObject) {
        super(null, null);
        Intrinsics.checkNotNullParameter(appLogInstance, "appLogInstance");
        String str = appLogInstance.LJIIIIZZ;
        this.LIZLLL = str == null ? "" : str;
        new C0H2N<Boolean>() { // from class: X.19j5
            @Override // X.C0H2N
            public final Boolean LIZ(Object[] params) {
                Intrinsics.checkNotNullParameter(params, "params");
                PriorityWrapper.LJIILIIL.LIZIZ(new Object[0]);
                if (appLogInstance.LLJJ()) {
                    NativeLogWrapper.LIZ();
                }
                if (NativeFilterJNI.nativeInitServerFilter(this.LIZLLL, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(appLogInstance.LJIIIZ).getAbsolutePath()) == 0) {
                    JSONObject jSONObject2 = jSONObject;
                    if (jSONObject2 != null) {
                        NativeFilterJNI.nativeSetServerFilterConfig(this.LIZLLL, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2));
                    }
                    this.LJ = !NativeFilterJNI.nativeIsServerFilterEmpty(r1.LIZLLL);
                }
                return Boolean.TRUE;
            }
        }.LIZIZ(new Object[0]);
    }

    @Override // X.AbstractC21666219k1
    public final boolean LIZJ(String str, String str2) {
        if (!this.LJ) {
            return true;
        }
        String str3 = this.LIZLLL;
        if (str == null) {
            str = "";
        }
        return NativeFilterJNI.nativeIsEventAllowed(str3, str);
    }
}
