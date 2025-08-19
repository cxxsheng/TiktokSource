package X;

import android.text.TextUtils;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RQg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C699790RQg implements InterfaceC700110RRm {
    public boolean a = true;
    public final Map<Class<? extends InterfaceC696770REq>, InterfaceC696770REq> b = new LinkedHashMap();

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC700110RRm
    public final void LLJ(InterfaceC696770REq matcher) {
        Intrinsics.checkNotNullParameter(matcher, "matcher");
        this.b.put(matcher.getClass(), matcher);
    }

    @Override // X.InterfaceC696770REq
    public final boolean LLJLIL(int i, int i2, Effect effect) {
        Intrinsics.checkNotNullParameter(effect, "effect");
        if (this.a && !C0RQX.LJJIJIIJI(effect) && !C699860RQn.LJIIJJI(effect) && TextUtils.isEmpty(C699860RQn.LJIIIIZZ(effect, "guide_video_path"))) {
            Map<Class<? extends InterfaceC696770REq>, InterfaceC696770REq> map = this.b;
            if (!map.isEmpty()) {
                Iterator it = ((LinkedHashMap) map).entrySet().iterator();
                while (it.hasNext()) {
                    if (((InterfaceC696770REq) ((Map.Entry) it.next()).getValue()).LLJLIL(i, i2, effect)) {
                        this.a = false;
                        return true;
                    }
                }
            }
        }
        return false;
    }
}
