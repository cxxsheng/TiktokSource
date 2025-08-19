package X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import com.android.ttcjpaysdk.base.ktextension.KtSafeMethodExtensionKt;
import com.bytedance.ttcjpaysdk.code.common.nfc.CJCodeNfcHostService;
import com.bytedance.ttcjpaysdk.code.common.nfc.INfcPreloadAbility;
import com.bytedance.ttcjpaysdk.code.common.nfc.NfcPreloadState;
import com.ss.android.ugc.aweme.cjpay.preload.nfc.NfcPreloadHelper;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharedFlow;

/* renamed from: X.11G1, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C11G1 implements CJCodeNfcHostService {
    @Override // com.bytedance.ttcjpaysdk.code.common.nfc.CJCodeNfcHostService
    public final INfcPreloadAbility getNfcPreloadAbility() {
        return new INfcPreloadAbility() { // from class: X.0LRK
            @Override // com.bytedance.ttcjpaysdk.code.common.nfc.INfcPreloadAbility
            public final SharedFlow<NfcPreloadState> getPreloadState(String id) {
                Intrinsics.checkNotNullParameter(id, "id");
                C0LR1 c0lr1 = NfcPreloadHelper.LIZ;
                C0LR1 c0lr12 = NfcPreloadHelper.LIZ;
                if (c0lr12 == null) {
                    return null;
                }
                return (SharedFlow) KtSafeMethodExtensionKt.tf(Intrinsics.areEqual(c0lr12.LIZ, id), FlowKt.asSharedFlow(c0lr12.LIZIZ), (Object) null);
            }
        };
    }

    @Override // com.bytedance.ttcjpaysdk.code.common.nfc.CJCodeNfcHostService
    public final Drawable getSplashDrawable(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return C19ED.LIZ(context);
    }
}
