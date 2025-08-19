package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ilasdk.jni.AssetAnalysisDelegate;
import com.bytedance.ilasdk.jni.AssetSourceType;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ybD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1867920ybD extends AssetAnalysisDelegate implements InterfaceC1867930ybE {
    public final InterfaceC1867930ybE LIZ = null;

    public final C471030ISk LIZ(String assetId) {
        C471030ISk c471030ISkLIZ;
        Intrinsics.checkNotNullParameter(assetId, "assetId");
        InterfaceC1867930ybE interfaceC1867930ybE = this.LIZ;
        if (interfaceC1867930ybE == null || (c471030ISkLIZ = ((C1867920ybD) interfaceC1867930ybE).LIZ(assetId)) == null) {
            return new C471030ISk();
        }
        return c471030ISkLIZ;
    }

    @Override // com.bytedance.ilasdk.jni.AssetAnalysisDelegate
    public final AssetSourceType ReadSourceType(String str) {
        Object obj;
        try {
            Intrinsics.checkNotNull(str);
            C471030ISk c471030ISkLIZ = LIZ(str);
            Intrinsics.checkNotNullParameter(c471030ISkLIZ, "<this>");
            AssetSourceType assetSourceType = new AssetSourceType();
            assetSourceType.setIs_favorite(c471030ISkLIZ.LIZ);
            assetSourceType.setFrom_app(c471030ISkLIZ.LIZIZ);
            Result.m1866constructorimpl(assetSourceType);
            obj = assetSourceType;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ila.in.ReadAssetSourceType", "ReadSourceType", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            obj = objCreateFailure;
        }
        AssetSourceType assetSourceType2 = new AssetSourceType();
        boolean zM1872isFailureimpl = Result.m1872isFailureimpl(obj);
        Object obj2 = obj;
        if (zM1872isFailureimpl) {
            obj2 = assetSourceType2;
        }
        return (AssetSourceType) obj2;
    }
}
