package X;

import android.os.Bundle;
import com.bytedance.android.logsdk.collect.data.ITrackData;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ai0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C274130Ai0 implements InterfaceC272670Afe, ITrackData {
    @Override // X.InterfaceC272670Afe
    public final void A0(AbstractC272200Aet mListProvider) {
        Intrinsics.checkNotNullParameter(mListProvider, "mListProvider");
    }

    @Override // X.InterfaceC272670Afe
    public final void LLZLI() {
    }

    @Override // X.InterfaceC272670Afe
    public final void Y0(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
    }

    @Override // X.InterfaceC272670Afe
    public final void d() {
    }

    @Override // com.bytedance.android.logsdk.collect.data.IEnvData
    public final Map<String, Object> getEnvData() {
        return null;
    }

    @Override // X.InterfaceC272670Afe
    public final String getLogTag() {
        return "";
    }

    @Override // com.bytedance.android.logsdk.collect.data.ITrackData
    public final Map<String, Object> getPropertyParams() {
        return null;
    }

    @Override // com.bytedance.android.logsdk.collect.data.ITrackData
    public final String getSpm() {
        return "a100.b9000.a4000";
    }

    @Override // com.bytedance.android.logsdk.collect.data.ITrackData
    public final boolean isIgnored() {
        return false;
    }

    @Override // X.InterfaceC272670Afe
    public final void onDestroy() {
    }

    @Override // X.InterfaceC272670Afe
    public final void w1(Bundle bundle, String tag) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        Intrinsics.checkNotNullParameter(tag, "tag");
    }
}
