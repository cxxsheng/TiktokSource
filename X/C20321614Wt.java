package X;

import android.view.View;
import com.bytedance.android.monitorV2.lynx.blank.LynxBlankDetect$OnLynxBlankCallback;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14Wt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20321614Wt implements LynxBlankDetect$OnLynxBlankCallback {
    public final /* synthetic */ CompletionBlock<InterfaceC20321314Wq> LIZ;

    @Override // com.bytedance.android.monitorV2.lynx.blank.LynxBlankDetect$OnLynxBlankCallback
    public final void onDetectCost(View view, String type, long j, long j2) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(type, "type");
    }

    public C20321614Wt(CompletionBlock<InterfaceC20321314Wq> completionBlock) {
        this.LIZ = completionBlock;
    }

    @Override // com.bytedance.android.monitorV2.lynx.blank.LynxBlankDetect$OnLynxBlankCallback
    public final void onDetectResult(View view, String type, float f) {
        boolean z;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(type, "type");
        CompletionBlock<InterfaceC20321314Wq> completionBlock = this.LIZ;
        XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((Class<XBaseModel>) InterfaceC20321314Wq.class);
        InterfaceC20321314Wq interfaceC20321314Wq = (InterfaceC20321314Wq) xBaseModelCreateXModel;
        interfaceC20321314Wq.setEffectivePercentage(Float.valueOf(f));
        if (type == ProfileManager.VERSION) {
            z = true;
        } else {
            z = false;
        }
        interfaceC20321314Wq.setChecked(Boolean.valueOf(z));
        completionBlock.onSuccess((XBaseResultModel) xBaseModelCreateXModel, "success");
    }
}
