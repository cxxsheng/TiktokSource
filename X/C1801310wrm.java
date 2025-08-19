package X;

import android.content.ClipData;
import android.content.ClipboardManager;
import com.bytedance.bdp.service.plug.bpea.service.BdpBpeaServiceImpl;
import com.bytedance.bdp.serviceapi.hostimpl.bpea.BdpBpeaClipboardService;
import com.bytedance.bdp.serviceapi.hostimpl.bpea.result.BpeaBaseOperateResult;
import com.bytedance.bdp.serviceapi.hostimpl.bpea.result.BpeaExtendDataResult;
import com.bytedance.bpea.basics.BPEAException;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.bpea.entry.api.clipboard.ClipboardEntry;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0wrm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1801310wrm extends BdpBpeaServiceImpl implements BdpBpeaClipboardService {
    @Override // com.bytedance.bdp.serviceapi.hostimpl.bpea.BdpBpeaClipboardService
    public final BpeaExtendDataResult<ClipData> getPrimaryClip(ClipboardManager clipboardManager, String str) {
        TokenCert tokenCertWith;
        Intrinsics.checkNotNullParameter(clipboardManager, "clipboardManager");
        if (str != null) {
            tokenCertWith = TokenCert.Companion.with(str);
        } else {
            tokenCertWith = null;
        }
        try {
            return BpeaExtendDataResult.Companion.createOK(ClipboardEntry.Companion.getPrimaryClip(clipboardManager, tokenCertWith));
        } catch (BPEAException e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.se.plu1.bp.se.BdpBpeaClipboardServiceImpl", "gpri5cli1", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
            C1804870wxW.LIZ.onEvent("BdpBpeaClipboardServiceImpl_getPrimaryClip", tokenCertWith, e);
            return BpeaExtendDataResult.Companion.createBpeaCertInvalidError(e);
        }
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.bpea.BdpBpeaClipboardService
    public final BpeaBaseOperateResult setPrimaryClip(ClipboardManager clipboardManager, ClipData clipData, String str) {
        TokenCert tokenCertWith;
        Intrinsics.checkNotNullParameter(clipboardManager, "clipboardManager");
        Intrinsics.checkNotNullParameter(clipData, "clipData");
        if (str != null) {
            tokenCertWith = TokenCert.Companion.with(str);
        } else {
            tokenCertWith = null;
        }
        try {
            ClipboardEntry.Companion.setPrimaryClip(clipboardManager, clipData, tokenCertWith);
            return BpeaBaseOperateResult.Companion.createOK();
        } catch (BPEAException e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.se.plu1.bp.se.BdpBpeaClipboardServiceImpl", "sepri5cli1", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
            C1804870wxW.LIZ.onEvent("BdpBpeaClipboardServiceImpl_setPrimaryClip", tokenCertWith, e);
            return BpeaBaseOperateResult.Companion.createBpeaCertInvalidError(e);
        }
    }
}
