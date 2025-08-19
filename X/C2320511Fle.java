package X;

import com.bytedance.ies.ugc.aweme.plugin.v2.PluginLoadTask;
import com.bytedance.ies.ugc.aweme.plugin.v2.abs.PluginLoadFailCallback;
import com.bytedance.ies.ugc.aweme.plugin.v2.abs.PluginLoadSuccessCallback;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Fle, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2320511Fle implements C0Q7O {
    public final /* synthetic */ PluginLoadTask LIZ;

    @Override // X.C0Q7O
    public final C0Q7O LIZ() {
        this.LIZ.LIZ();
        return this;
    }

    @Override // X.C0Q7O
    public final C0Q7O LIZIZ() {
        this.LIZ.LIZIZ(true);
        return this;
    }

    @Override // X.C0Q7O
    public final void LIZJ() {
        this.LIZ.LIZJ();
    }

    public C2320511Fle(PluginLoadTask pluginLoadTask) {
        this.LIZ = pluginLoadTask;
    }

    @Override // X.C0Q7O
    public final C0Q7O LIZLLL(final InterfaceC2320491Flc iPluginLoadFailCallback) {
        Intrinsics.checkNotNullParameter(iPluginLoadFailCallback, "iPluginLoadFailCallback");
        this.LIZ.addOnFail(new PluginLoadFailCallback() { // from class: X.1Fld
            @Override // com.bytedance.ies.ugc.aweme.plugin.v2.abs.PluginLoadFailCallback
            public final /* synthetic */ void onInternalFail(String str, Integer num, Throwable th) {
                PluginLoadFailCallback.CC.$default$onInternalFail(this, str, num, th);
            }

            @Override // com.bytedance.ies.ugc.aweme.plugin.v2.abs.PluginLoadFailCallback
            public final void onFail(String str, int i) {
                InterfaceC2320491Flc interfaceC2320491Flc = iPluginLoadFailCallback;
                Intrinsics.checkNotNull(str);
                interfaceC2320491Flc.onFail(str);
            }
        });
        return this;
    }

    public final C0Q7O LJ(final InterfaceC2320531Flg iPluginLoadSuccessCallback) {
        Intrinsics.checkNotNullParameter(iPluginLoadSuccessCallback, "iPluginLoadSuccessCallback");
        this.LIZ.addOnSuccess(new PluginLoadSuccessCallback() { // from class: X.1Flf
            @Override // com.bytedance.ies.ugc.aweme.plugin.v2.abs.PluginLoadSuccessCallback
            public final void onSuccess(String str) {
                InterfaceC2320531Flg interfaceC2320531Flg = iPluginLoadSuccessCallback;
                Intrinsics.checkNotNull(str);
                interfaceC2320531Flg.onSuccess(str);
            }
        });
        return this;
    }

    @Override // X.C0Q7O
    public final void requireByUser(String track) {
        Intrinsics.checkNotNullParameter(track, "track");
        this.LIZ.requireByUser(track);
    }
}
