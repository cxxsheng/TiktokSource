package X;

import android.content.Context;
import com.bytedance.android.livehostapi.foundation.depend.PluginType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0sp9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1645920sp9 {
    public final PluginType LIZ;

    public final boolean LIZIZ() {
        return this.LIZ.isInstalled();
    }

    public C1645920sp9(PluginType origin) {
        Intrinsics.checkNotNullParameter(origin, "origin");
        this.LIZ = origin;
    }

    public final void LIZ(Context context, final C1646140spV c1646140spV) {
        this.LIZ.checkInstall(context, "", new InterfaceC2270621DnN() { // from class: X.0spF
            @Override // X.InterfaceC2270621DnN
            public final void onCancel(String str) {
                if (c1646140spV != null) {
                    C1645870sp4.LIZIZ(str, false);
                }
            }

            @Override // X.InterfaceC2270621DnN
            public final void onSuccess(String str) {
                if (c1646140spV != null) {
                    C1645870sp4.LIZIZ(str, true);
                }
            }
        }, false);
    }
}
