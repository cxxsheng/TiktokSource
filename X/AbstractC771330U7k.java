package X;

import O.O;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.wave.core.WaveNet;
import com.bytedance.wave.core.WaveNode;
import com.ss.android.ugc.aweme.log.ToolsLogBusiness;
import com.ss.android.ugc.aweme.tools.infini.generictemplate.tarot.TarotFollowExecutor;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0U7k, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public abstract class AbstractC771330U7k {
    public final String LIZ;
    public final InterfaceC771310U7i LIZIZ;
    public C1G5C LIZJ;
    public final List<Object> LIZLLL;

    public abstract void LIZ(WaveNet waveNet);

    public abstract WaveNode LIZIZ();

    public abstract void LIZJ(C1I4T c1i4t);

    public final void LIZLLL(boolean z) {
        Object next;
        C771350U7m c771350U7m;
        String title;
        String template_id;
        C1I4U c1i4u;
        CKGenericTemplateModel cKGenericTemplateModel;
        CKGenericTemplateModel cKGenericTemplateModel2;
        C1I4T c1i4t = new C1I4T(this.LIZ, (WaveNode[]) Arrays.copyOf(new WaveNode[]{LIZIZ()}, 1));
        if (!((ArrayList) this.LIZLLL).isEmpty()) {
            ((ArrayList) c1i4t.LIZ).addAll(this.LIZLLL);
        }
        InterfaceC771310U7i interfaceC771310U7i = this.LIZIZ;
        if (interfaceC771310U7i != null) {
            ((ArrayList) c1i4t.LIZ).add(interfaceC771310U7i);
        }
        ((ArrayList) c1i4t.LIZ).add(new C771340U7l());
        LIZJ(c1i4t);
        C2330901G5t.LIZ();
        Iterator it = ((ArrayList) c1i4t.LIZ).iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (next instanceof C771350U7m) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        if (next instanceof C771350U7m) {
            c771350U7m = (C771350U7m) next;
        } else {
            c771350U7m = null;
        }
        int i = C1G59.LIZ;
        String str = this.LIZ;
        if (c771350U7m != null && (cKGenericTemplateModel2 = c771350U7m.LIZ) != null) {
            title = cKGenericTemplateModel2.getTitle();
        } else {
            title = null;
        }
        if (c771350U7m != null && (cKGenericTemplateModel = c771350U7m.LIZ) != null) {
            template_id = cKGenericTemplateModel.getTemplate_id();
        } else {
            template_id = null;
        }
        C1G5C c1g5cLIZ = C1G59.LIZ(null, "Template", O.C("TarotFlow ： ", str, " 模版应用", title, '_', template_id));
        if (c1g5cLIZ != null) {
            C1G59.LJIILLIIL(c1g5cLIZ, new HashMap());
            ((ArrayList) c1i4t.LIZ).add(c1g5cLIZ);
            this.LIZJ = c1g5cLIZ;
        }
        if (z) {
            c1i4u = (C1I4U) TarotFollowExecutor.LIZJ.getValue();
        } else {
            c1i4u = (C1I4U) TarotFollowExecutor.LIZ.getValue();
        }
        c1i4t.LIZLLL(c1i4u);
        WaveNet waveNetLIZ = c1i4t.LIZ();
        LIZ(waveNetLIZ);
        final C1G5C c1g5c = this.LIZJ;
        if (c1g5c != null) {
            final String str2 = this.LIZ;
            waveNetLIZ.LIZ(new C0T73(c1g5c, str2) { // from class: X.0Tst
                public final String LIZ;
                public final C1G5C LIZIZ;
                public final Map<String, C1G5C> LIZJ;

                @Override // X.C0T73
                public void onEvent(AbstractC745520T6d event) {
                    Intrinsics.checkNotNullParameter(event, "event");
                    if (Intrinsics.areEqual(event.LIZ, this.LIZ) && (event instanceof C0T6X)) {
                        return;
                    }
                    if (Intrinsics.areEqual(event.LIZ, this.LIZ) && (event instanceof C0T6V)) {
                        int i2 = C1G59.LIZ;
                        C1G59.LJIIJ(this.LIZIZ, null);
                        return;
                    }
                    if (Intrinsics.areEqual(event.LIZ, this.LIZ) && (event instanceof C0T6Z)) {
                        int i3 = C1G59.LIZ;
                        C1G5C c1g5c2 = this.LIZIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("error code : ");
                        C0T6Z c0t6z = (C0T6Z) event;
                        sb.append(c0t6z.LIZLLL.getCode());
                        sb.append(" , msg : ");
                        sb.append(c0t6z.LIZLLL.getMessage());
                        C1G59.LJIIJJI(c1g5c2, StringBuilderCache.release(sb), null);
                        return;
                    }
                    if (event instanceof C0T6X) {
                        int i4 = C1G59.LIZ;
                        C1G5C c1g5cLIZIZ = C1G59.LIZIZ("Template", event.LIZ.toString(), this.LIZIZ, event.LIZIZ.LIZIZ);
                        if (c1g5cLIZIZ != null) {
                            this.LIZJ.put(event.LIZ.toString(), c1g5cLIZIZ);
                        }
                        C765010Tsu c765010Tsu = new ToolsLogBusiness() { // from class: X.0Tsu
                        };
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("tarot flow BeforeStart: : ");
                        sb2.append(event.LIZ);
                        C1G59.LJIILIIL(c765010Tsu, StringBuilderCache.release(sb2));
                        return;
                    }
                    if (event instanceof C0T6V) {
                        C1G5C c1g5c3 = (C1G5C) ((LinkedHashMap) this.LIZJ).get(event.LIZ.toString());
                        if (c1g5c3 != null) {
                            int i5 = C1G59.LIZ;
                            C1G59.LJIIJ(c1g5c3, Long.valueOf(event.LIZIZ.LIZIZ));
                        }
                        C765010Tsu c765010Tsu2 = new ToolsLogBusiness() { // from class: X.0Tsu
                        };
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("tarot flow AfterSuccess: : ");
                        sb3.append(event.LIZ);
                        C1G59.LJIILIIL(c765010Tsu2, StringBuilderCache.release(sb3));
                        return;
                    }
                    if (!(event instanceof C0T6Z)) {
                        return;
                    }
                    C1G5C c1g5c4 = (C1G5C) ((LinkedHashMap) this.LIZJ).get(event.LIZ.toString());
                    if (c1g5c4 != null) {
                        int i6 = C1G59.LIZ;
                        C1G59.LJIIJ(c1g5c4, Long.valueOf(event.LIZIZ.LIZIZ));
                    }
                    C765010Tsu c765010Tsu3 = new ToolsLogBusiness() { // from class: X.0Tsu
                    };
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("tarot flow AfterFailed: : ");
                    sb4.append(event.LIZ);
                    C1G59.LJIILIIL(c765010Tsu3, StringBuilderCache.release(sb4));
                }

                {
                    Intrinsics.checkNotNullParameter(str2, "flowName");
                    Intrinsics.checkNotNullParameter(c1g5c, "span");
                    this.LIZ = str2;
                    this.LIZIZ = c1g5c;
                    this.LIZJ = new LinkedHashMap();
                }
            });
        }
        final InterfaceC771310U7i interfaceC771310U7i2 = this.LIZIZ;
        if (interfaceC771310U7i2 != null) {
            final String str3 = this.LIZ;
            waveNetLIZ.LIZ(new C0T73(str3, interfaceC771310U7i2) { // from class: X.0U7j
                public final String LIZ;
                public final InterfaceC771310U7i LIZIZ;

                @Override // X.C0T73
                public void onEvent(AbstractC745520T6d event) {
                    Intrinsics.checkNotNullParameter(event, "event");
                    if (Intrinsics.areEqual(event.LIZ, this.LIZ)) {
                        return;
                    }
                    if (event instanceof C0T6X) {
                        this.LIZIZ.LJI(event.LIZ.toString());
                        return;
                    }
                    if (event instanceof C0T6V) {
                        this.LIZIZ.LJI(event.LIZ.toString());
                    } else {
                        if (!(event instanceof C0T6Z)) {
                            return;
                        }
                        InterfaceC771310U7i interfaceC771310U7i3 = this.LIZIZ;
                        String string = event.LIZ.toString();
                        ((C0T6Z) event).LIZLLL.getMessage();
                        interfaceC771310U7i3.LJI(string);
                    }
                }

                {
                    Intrinsics.checkNotNullParameter(str3, "flowName");
                    Intrinsics.checkNotNullParameter(interfaceC771310U7i2, "listener");
                    this.LIZ = str3;
                    this.LIZIZ = interfaceC771310U7i2;
                }
            });
        }
        waveNetLIZ.LJII();
    }

    public AbstractC771330U7k(String flowName, C771460U7x c771460U7x) {
        Intrinsics.checkNotNullParameter(flowName, "flowName");
        this.LIZ = flowName;
        this.LIZIZ = c771460U7x;
        this.LIZLLL = new ArrayList();
    }
}
