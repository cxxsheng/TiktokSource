package X;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import com.bytedance.bdp.service.plug.bpea.service.BdpBpeaServiceImpl;
import com.bytedance.bdp.serviceapi.hostimpl.bpea.BdpBpeaAppJumpService;
import com.bytedance.bpea.basics.BPEAException;
import com.bytedance.bpea.basics.Cert;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.bpea.entry.api.appjump.AppJumpEntry;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0wra, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1801190wra extends BdpBpeaServiceImpl implements BdpBpeaAppJumpService {
    @Override // com.bytedance.bdp.serviceapi.hostimpl.bpea.BdpBpeaAppJumpService
    public final void startActivity(Activity activity, Intent intent, String str) {
        TokenCert tokenCertWith;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(intent, "intent");
        if (str != null) {
            tokenCertWith = TokenCert.Companion.with(str);
        } else {
            tokenCertWith = null;
        }
        try {
            AppJumpEntry.startActivityUnsafe(activity, intent, (Cert) tokenCertWith);
        } catch (BPEAException e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.se.plu1.bp.se.BdpBpeaAppJumpServiceImpl", "stac", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
            C1804870wxW.LIZ.onEvent("BdpBpeaAppJumpServiceImpl_Activity.startActivity", tokenCertWith, e);
        }
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.bpea.BdpBpeaAppJumpService
    public final void startActivity(Context context, Intent intent, String str) {
        TokenCert tokenCertWith;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(intent, "intent");
        if (str != null) {
            tokenCertWith = TokenCert.Companion.with(str);
        } else {
            tokenCertWith = null;
        }
        try {
            AppJumpEntry.startActivityUnsafe(context, intent, tokenCertWith);
        } catch (BPEAException e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.se.plu1.bp.se.BdpBpeaAppJumpServiceImpl", "stac", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
            C1804870wxW.LIZ.onEvent("BdpBpeaAppJumpServiceImpl_Context.startActivity", tokenCertWith, e);
        }
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.bpea.BdpBpeaAppJumpService
    public final void startActivity(Context context, Intent intent, String str, Map<String, ? extends Object> customInfo) {
        TokenCert tokenCertWith;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(intent, "intent");
        Intrinsics.checkNotNullParameter(customInfo, "customInfo");
        if (str != null) {
            tokenCertWith = TokenCert.Companion.with(str);
            if (tokenCertWith != null) {
                tokenCertWith.attachCustomInfo(customInfo);
            }
        } else {
            tokenCertWith = null;
        }
        try {
            AppJumpEntry.startActivityUnsafe(context, intent, tokenCertWith);
        } catch (BPEAException e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.se.plu1.bp.se.BdpBpeaAppJumpServiceImpl", "stac", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
            C1804870wxW.LIZ.onEvent("BdpBpeaAppJumpServiceImpl_Context.startActivity", tokenCertWith, e);
        }
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.bpea.BdpBpeaAppJumpService
    public final void startActivity(Activity activity, Intent intent, String str, Map<String, ? extends Object> customInfo) {
        TokenCert tokenCertWith;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(intent, "intent");
        Intrinsics.checkNotNullParameter(customInfo, "customInfo");
        if (str != null) {
            tokenCertWith = TokenCert.Companion.with(str);
            if (tokenCertWith != null) {
                tokenCertWith.attachCustomInfo(customInfo);
            }
        } else {
            tokenCertWith = null;
        }
        try {
            AppJumpEntry.startActivityUnsafe(activity, intent, (Cert) tokenCertWith);
        } catch (BPEAException e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.se.plu1.bp.se.BdpBpeaAppJumpServiceImpl", "stac", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
            C1804870wxW.LIZ.onEvent("BdpBpeaAppJumpServiceImpl_Activity.startActivity", tokenCertWith, e);
        }
    }
}
