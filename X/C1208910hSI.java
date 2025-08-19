package X;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hSI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1208910hSI extends AbstractC1209280hSt {
    public final String a;
    public final InterfaceC1209210hSm b;
    public final InterfaceC1209220hSn c;
    public final boolean d;
    public final String e;
    public final Map<String, Object> f;
    public final Map<String, Object> g;

    @Override // com.ss.android.ugc.aweme.kiwi.model.QModel
    public final int modelType() {
        return 0;
    }

    public C1208910hSI(String str, InterfaceC1209210hSm copilotDataProvider, InterfaceC1209220hSn eventReceiver, boolean z, String str2, Map<String, ? extends Object> map, Map<String, ? extends Object> map2) {
        Intrinsics.checkNotNullParameter(copilotDataProvider, "copilotDataProvider");
        Intrinsics.checkNotNullParameter(eventReceiver, "eventReceiver");
        this.a = str;
        this.b = copilotDataProvider;
        this.c = eventReceiver;
        this.d = z;
        this.e = str2;
        this.f = map;
        this.g = map2;
    }
}
