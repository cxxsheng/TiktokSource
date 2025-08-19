package X;

import com.bytedance.android.ug.UGClipboardUtils;
import com.bytedance.bpea.basics.BPEAException;
import com.bytedance.bpea.basics.Cert;
import com.bytedance.bpea.basics.CertChecker;
import com.bytedance.bpea.basics.CertContext;
import com.bytedance.bpea.basics.CheckResult;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.ruler_adapter_impl.RulerServiceImpl;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0iNR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1244340iNR implements CertChecker {
    public static final String[] LIZ = {"clipboard_getText", "clipboard_getClip", "clipboard_getDescription", "clipboard_addListener"};

    @Override // com.bytedance.bpea.basics.CertChecker
    public final String name() {
        return "BIZ_CHECK";
    }

    @Override // com.bytedance.bpea.basics.CertChecker
    public final CheckResult check(CertContext context) throws BPEAException {
        boolean z;
        String[] entryDataTypes;
        String[] strArr;
        JsonElement jsonElement;
        Intrinsics.checkNotNullParameter(context, "context");
        JsonObject jsonObjectLIZIZ = RulerServiceImpl.LJII().LIZIZ();
        if (jsonObjectLIZIZ != null && (jsonElement = jsonObjectLIZIZ.get("enable_rule_engine")) != null && !jsonElement.getAsBoolean()) {
            z = true;
        } else {
            z = false;
        }
        String strCertToken = null;
        if (z && !UGClipboardUtils.INSTANCE.canReadClipboard() && (entryDataTypes = context.getEntryDataTypes()) != null && ArraysKt___ArraysKt.contains(entryDataTypes, "clipboard") && ArraysKt___ArraysKt.contains(LIZ, context.getEntryToken())) {
            try {
                Object value = SettingsManager.getInstance().getValue("mannual_read_pasteboard_tokens", String[].class);
                Intrinsics.checkNotNull(value);
                strArr = (String[]) value;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.bp.cli20", "gtokli", "java/lang/Throwable", ProfileManager.VERSION);
                strArr = C5783027e.LIZ;
            }
            Cert cert = context.getCert();
            if (cert != null) {
                strCertToken = cert.certToken();
            }
            if (!ArraysKt___ArraysKt.contains(strArr, strCertToken)) {
                throw new BPEAException(-3009, "enable_auto_read_clip_board is false");
            }
        }
        return new CheckResult(0, "");
    }
}
