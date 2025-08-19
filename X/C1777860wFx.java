package X;

import android.app.Activity;
import android.app.Fragment;
import com.bytedance.bdp.service.plug.bpea.service.BdpBpeaServiceImpl;
import com.bytedance.bdp.serviceapi.hostimpl.bpea.BdpBpeaPermissionService;
import com.bytedance.bpea.basics.BPEAException;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.bpea.entry.api.permission.PermissionEntry;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.permission.storage.TimonMedia;
import com.bytedance.timon.permission.storage.callback.TimonMediaCallback;
import com.bytedance.timon.permission.storage.constant.ResultCode;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0wFx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1777860wFx extends BdpBpeaServiceImpl implements BdpBpeaPermissionService {
    @Override // com.bytedance.bdp.serviceapi.hostimpl.bpea.BdpBpeaPermissionService
    public final void requestPermissions(Fragment fragment, String[] permissions, int i, String str) {
        TokenCert tokenCertWith;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        if (str != null) {
            tokenCertWith = TokenCert.Companion.with(str);
        } else {
            tokenCertWith = null;
        }
        try {
            PermissionEntry.Companion.requestPermissions(fragment, permissions, i, tokenCertWith);
        } catch (BPEAException e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.se.plu1.bp.se.BdpBpeaPermissionServiceImpl", "reper4", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
            C1804870wxW c1804870wxW = C1804870wxW.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("BdpBpeaPermissionServiceImpl");
            sb.append("_requestPermissions");
            c1804870wxW.onEvent(StringBuilderCache.release(sb), tokenCertWith, e);
        }
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.bpea.BdpBpeaPermissionService
    public final void requestPermissionsByActivityCompat(Activity activity, String[] permissions, int i, String str) {
        TokenCert tokenCertWith;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        if (str != null) {
            tokenCertWith = TokenCert.Companion.with(str);
        } else {
            tokenCertWith = null;
        }
        try {
            PermissionEntry.Companion.requestPermissionsByActivityCompat(activity, permissions, i, tokenCertWith);
        } catch (BPEAException e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.se.plu1.bp.se.BdpBpeaPermissionServiceImpl", "requestPermissionsByActivityCompat", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
            C1804870wxW c1804870wxW = C1804870wxW.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("BdpBpeaPermissionServiceImpl");
            sb.append("_requestPermissionByActivityCompact");
            c1804870wxW.onEvent(StringBuilderCache.release(sb), tokenCertWith, e);
        }
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.bpea.BdpBpeaPermissionService
    public final void withWritePermission(Activity activity, String str, Function0<Unit> onAllow, final Function0<Unit> onDeny) {
        String str2 = str;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(onAllow, "onAllow");
        Intrinsics.checkNotNullParameter(onDeny, "onDeny");
        if (str2 == null) {
            str2 = "";
        }
        TimonMedia.withWritePermission(activity, new TimonMedia.ExtraInfo(str2, true, false, null, false), new TimonMediaCallback<Unit>() { // from class: X.0Kwb
            @Override // com.bytedance.timon.permission.storage.callback.TimonMediaCallback
            public final void LIZ(int i, Unit unit, String str3) {
                if (i != ResultCode.RESULT_OK.getValue()) {
                    onDeny.invoke();
                }
            }
        }, onAllow);
    }
}
