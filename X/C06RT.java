package X;

import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ExtendedToolbarButton;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.Panel;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06RT, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C06RT extends C078V {
    public final Map<ExtendedToolbarButton, C06RS> LJIILJJIL;

    public C06RT() {
        super(false);
        this.LJIILJJIL = new LinkedHashMap();
    }

    @Override // X.C078V
    public final C078W LJIIL(ExtendedToolbarButton config) {
        C078W c078wLIZ;
        Intrinsics.checkNotNullParameter(config, "config");
        C06RS c06rs = (C06RS) ((LinkedHashMap) this.LJIILJJIL).get(config);
        if (c06rs == null || (c078wLIZ = c06rs.LIZ()) == null) {
            return super.LJIIL(config);
        }
        return c078wLIZ;
    }

    public final List<C06RS> LJJIJIIJI(Panel panel) {
        Intrinsics.checkNotNullParameter(panel, "panel");
        Collection collectionValues = ((LinkedHashMap) this.LJIILJJIL).values();
        ArrayList arrayList = new ArrayList();
        for (Object obj : collectionValues) {
            if (((C06RS) obj).LIZIZ() == panel) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public final void LJJIJIIJIL(C06RS config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.LJIILJJIL.put(config.a.extended(), config);
        config.LIZJ();
        super.LIZIZ(config.a.extended(), config.LIZ());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C078V, X.InterfaceC1673906aE
    public final void LIZIZ(ExtendedToolbarButton button, C078W c078w) {
        Intrinsics.checkNotNullParameter(button, "button");
        if (c078w instanceof C06RS) {
            LJJIJIIJIL((C06RS) c078w);
        } else {
            super.LIZIZ(button, c078w);
        }
    }
}
