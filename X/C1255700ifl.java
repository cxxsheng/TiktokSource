package X;

import android.content.ClipData;
import android.content.ClipboardManager;
import com.bytedance.android.ug.UGClipboardUtils;
import com.bytedance.android.ug.UGPermissionsCert;
import com.bytedance.bpea.cert.token.TokenCert;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ifl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1255700ifl extends AbstractC1255710ifm implements InterfaceC21728819u7 {
    public static final C1255700ifl LIZIZ = new C1255700ifl();

    /* JADX WARN: Illegal instructions before constructor call */
    public C1255700ifl() {
        UGPermissionsCert.LIZ.getClass();
        TokenCert tokenCert = UGPermissionsCert.LIZJ;
        TokenCert.Companion.with("bpea-zlink_deviceinfo");
        super(tokenCert);
    }

    @Override // X.InterfaceC21728819u7
    public final ClipData LIZ(ClipboardManager manager) {
        Intrinsics.checkNotNullParameter(manager, "manager");
        return UGClipboardUtils.INSTANCE.LIZLLL(manager, this.LIZ);
    }

    @Override // X.InterfaceC21728819u7
    public final void setPrimaryClip(ClipboardManager manager, ClipData clipData) {
        Intrinsics.checkNotNullParameter(manager, "manager");
        if (clipData == null) {
            return;
        }
        setPrimaryClip(manager, clipData);
    }
}
