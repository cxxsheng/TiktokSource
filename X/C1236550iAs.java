package X;

import android.content.Context;
import com.bytedance.squirtle.security.jump.api.ReturnType;
import com.bytedance.squirtle.security.jump.arbiter.ReconfirmArbiter;
import com.bytedance.squirtle.security.jump.ui.UIMessage;
import com.ss.android.ugc.aweme.R;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.collections.MapsKt__MapsKt;

/* renamed from: X.0iAs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1236550iAs {
    public final CopyOnWriteArrayList<InterfaceC1236460iAj> LIZ;
    public Map<String, String> LIZIZ;
    public boolean LIZJ;
    public final Context LIZLLL;

    public C1236550iAs(Context context) {
        this.LIZLLL = context;
        CopyOnWriteArrayList<InterfaceC1236460iAj> copyOnWriteArrayList = new CopyOnWriteArrayList<>();
        copyOnWriteArrayList.add(new AbstractC1236570iAu() { // from class: X.0iAx
            @Override // X.InterfaceC1236460iAj
            public final String name() {
                return "safe";
            }
        });
        copyOnWriteArrayList.add(new AbstractC1236570iAu() { // from class: X.0iAt
            @Override // X.InterfaceC1236460iAj
            public final String name() {
                return "report";
            }
        });
        copyOnWriteArrayList.add(new AbstractC1236570iAu() { // from class: X.0iAw
            @Override // X.InterfaceC1236460iAj
            public final String name() {
                return "warning";
            }

            @Override // X.AbstractC1236570iAu, X.InterfaceC1236460iAj
            public final C1236830iBK LIZIZ(Context context2, C1236200iAJ c1236200iAJ, C1236380iAb c1236380iAb) {
                return new C1236830iBK("warning", ReturnType.PASS, this.LIZ.LIZIZ(), c1236200iAJ, 16);
            }
        });
        copyOnWriteArrayList.add(new ReconfirmArbiter());
        copyOnWriteArrayList.add(new C1236810iBI());
        copyOnWriteArrayList.add(new AbstractC1236570iAu() { // from class: X.0iBH
            @Override // X.InterfaceC1236460iAj
            public final String name() {
                return "block";
            }

            @Override // X.AbstractC1236570iAu, X.InterfaceC1236460iAj
            public final C1236830iBK LIZIZ(Context context2, C1236200iAJ c1236200iAJ, C1236380iAb c1236380iAb) {
                String str;
                if (this.LIZ.LIZJ()) {
                    UIMessage uIMessage = new UIMessage(context2, 1);
                    C1236790iBG c1236790iBG = c1236200iAJ.LIZIZ;
                    if (c1236790iBG != null) {
                        str = c1236790iBG.LIZ;
                    } else {
                        str = null;
                    }
                    uIMessage.LIZ = str;
                    uIMessage.LIZJ = context2.getString(R.string.__res_0x7f118515);
                    uIMessage.LJFF = c1236380iAb.LJ;
                    uIMessage.LIZIZ();
                }
                return new C1236830iBK("block", ReturnType.BLOCK, this.LIZ.LIZIZ(), c1236200iAJ, 16);
            }
        });
        this.LIZ = copyOnWriteArrayList;
        this.LIZIZ = MapsKt__MapsKt.emptyMap();
    }
}
