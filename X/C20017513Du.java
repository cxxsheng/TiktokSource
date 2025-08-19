package X;

import com.ss.android.ugc.aweme.player.sdk.smart.IProfileSignal;
import com.ss.android.ugc.aweme.player.sdk.smart.IProfileSignalKt;
import com.ss.android.ugc.playerkit.injector.InjectedConfigManager;

/* renamed from: X.13Du, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20017513Du {
    public static final /* synthetic */ C20017513Du LIZ = new C20017513Du();

    public static IProfileSignal LIZ() {
        IProfileSignal iProfileSignal = (IProfileSignal) InjectedConfigManager.getConfig(IProfileSignal.class);
        if (iProfileSignal == null) {
            return (IProfileSignal) IProfileSignalKt.LIZ.getValue();
        }
        return iProfileSignal;
    }
}
