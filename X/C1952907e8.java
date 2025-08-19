package X;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import com.bytedance.android.livesdkapi.depend.live.ILiveRecordService;
import com.bytedance.ies.sdk.widgets.DataCenter;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07e8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1952907e8 implements C07VH, InterfaceC1959607fD {
    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.InterfaceC1959607fD
    public final Intent LIZ() {
        return C1713006gX.LIZLLL().LJ().LIZ();
    }

    @Override // X.InterfaceC1959607fD
    public final boolean isRecording() {
        return C1713006gX.LIZLLL().LJ().isRecording();
    }

    @Override // X.InterfaceC1959607fD
    public final boolean LJIIIIZZ(DataCenter dataCenter) {
        return C1952607e5.LIZLLL(dataCenter);
    }

    @Override // X.InterfaceC1959607fD
    public final void LIZJ(boolean z) {
        C1713006gX.LIZLLL().LJ().LIZJ(z);
    }

    @Override // X.InterfaceC1959607fD
    public final void LIZLLL(Intent intent) {
        C1713006gX.LIZLLL().LJ().LIZLLL(intent);
    }

    @Override // X.InterfaceC1959607fD
    public final void LIZIZ(ILiveRecordService.RecordStatus recording) {
        Intrinsics.checkNotNullParameter(recording, "recording");
        C1713006gX.LIZLLL().LJ().LIZIZ(recording);
    }

    @Override // X.InterfaceC1959607fD
    public final String LJFF(Context context, String str) {
        return C1952607e5.LIZJ(context, str);
    }

    @Override // X.InterfaceC1959607fD
    public final C2220611Bou LJII(Activity context, String ownerDisplayName) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(ownerDisplayName, "ownerDisplayName");
        return new C2220611Bou(context, ownerDisplayName);
    }
}
