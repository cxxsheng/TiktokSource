package androidx.emoji2.text;

import X.C1A2B;
import X.C821370W3w;
import X.C821380W3x;
import X.InterfaceC813740VpJ;
import android.content.Context;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ProcessLifecycleInitializer;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;

/* loaded from: classes13.dex */
public class EmojiCompatInitializer implements InterfaceC813740VpJ<Boolean> {
    @Override // X.InterfaceC813740VpJ
    public final List<Class<? extends InterfaceC813740VpJ<?>>> dependencies() {
        return Collections.singletonList(ProcessLifecycleInitializer.class);
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [X.1A2A] */
    @Override // X.InterfaceC813740VpJ
    /* renamed from: LIZ, reason: merged with bridge method [inline-methods] */
    public final Boolean create(Context context) {
        ?? r2 = new C1A2B(context) { // from class: X.1A2A
            {
                super(new C1A26(context));
                this.LIZIZ = 1;
            }
        };
        if (EmojiCompat.LJIIJ == null) {
            synchronized (EmojiCompat.LJIIIZ) {
                if (EmojiCompat.LJIIJ == null) {
                    EmojiCompat.LJIIJ = new EmojiCompat(r2);
                }
            }
        }
        LIZIZ(context);
        return Boolean.TRUE;
    }

    public final void LIZIZ(Context context) {
        Object objLIZIZ;
        C821370W3w c821370W3wLIZJ = C821370W3w.LIZJ(context);
        c821370W3wLIZJ.getClass();
        synchronized (C821370W3w.LJ) {
            objLIZIZ = ((HashMap) c821370W3wLIZJ.LIZ).get(ProcessLifecycleInitializer.class);
            if (objLIZIZ == null) {
                objLIZIZ = c821370W3wLIZJ.LIZIZ(ProcessLifecycleInitializer.class, new HashSet());
            }
        }
        Lifecycle lifecycle = ((LifecycleOwner) objLIZIZ).getLifecycle();
        lifecycle.addObserver(new C821380W3x(this, lifecycle));
    }
}
