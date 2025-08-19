package X;

import android.view.View;
import android.view.ViewGroup;
import com.bytedance.ies.android.loki_api.model.LokiLayoutParams;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.192s, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C215175192s extends AbstractC921703cC {
    public final ViewGroup b;
    public final LokiLayoutParams c;

    @Override // X.InterfaceC1574920qyd
    public final void LIZIZ() {
    }

    @Override // X.InterfaceC1574920qyd
    public final List<String> LIZJ(String str) {
        return null;
    }

    @Override // X.InterfaceC1574920qyd
    public final C1574080qxH getComponentConfig() {
        return null;
    }

    @Override // X.InterfaceC1574920qyd
    public final LokiLayoutParams getLokiLayoutParams() {
        return this.c;
    }

    @Override // X.InterfaceC1574920qyd
    public final View realView() {
        return this.b;
    }

    public C215175192s(ViewGroup view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.b = view;
        this.c = new LokiLayoutParams("ad_penetrate_container", null, null, Boolean.TRUE, null, null, "desc_container", null, null, null, null, null, 12, null, null, -8, 0, 0, "", null, null);
    }
}
