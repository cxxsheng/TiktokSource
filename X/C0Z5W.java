package X;

import com.bytedance.ies.abmock.SettingsManager;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0Z5W, reason: invalid class name */
/* loaded from: classes15.dex */
public abstract class C0Z5W implements InterfaceC898110Z5a {
    public Map<String, Object> LIZ;
    public C0Z5Y LIZIZ;
    public WeakReference<AbstractC897200Z1n<?, ?>> LIZJ;

    @Override // X.InterfaceC898110Z5a
    public final WeakReference<AbstractC897200Z1n<?, ?>> LIZIZ() {
        return this.LIZJ;
    }

    @Override // X.InterfaceC898110Z5a
    public final Map<String, Object> LIZJ() {
        return this.LIZ;
    }

    public final void LJFF() {
        if (this.LIZ == null) {
            this.LIZ = new HashMap();
        }
    }

    public final void LJ(AbstractC897200Z1n model) {
        Intrinsics.checkNotNullParameter(model, "model");
        this.LIZJ = new WeakReference<>(model);
    }

    public final void LJI(C0Z5Z handler) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        this.LIZIZ = handler;
        handler.LIZ = this;
    }

    public final void LIZLLL(Throwable e) {
        Intrinsics.checkNotNullParameter(e, "e");
        String string = e.toString();
        String[] strArr = C0Z5X.LIZ;
        if (strArr == null) {
            strArr = (String[]) SettingsManager.getInstance().getValueSafely("search_fuzzy_test_fallback_exception_list", String[].class, C0Z5X.LIZ);
            if (strArr != null && strArr.length != 0) {
                C0Z5X.LIZ = strArr;
            } else {
                strArr = C0Z5X.LIZIZ;
            }
        }
        for (String str : strArr) {
            if (StringsKt__StringsKt.contains$default((CharSequence) string, (CharSequence) str, false, 2, (Object) null)) {
                C0Z5Y c0z5y = this.LIZIZ;
                if (c0z5y != null) {
                    c0z5y.LIZIZ(e);
                }
                C0Z5Y c0z5y2 = this.LIZIZ;
                if (c0z5y2 != null) {
                    c0z5y2.LIZ(e);
                }
                Map<String, Object> map = this.LIZ;
                if (map != null) {
                    ((HashMap) map).clear();
                }
                this.LIZ = null;
                return;
            }
        }
        C0Z5Y c0z5y3 = this.LIZIZ;
        if (c0z5y3 != null) {
            c0z5y3.LIZJ(e);
        }
    }
}
