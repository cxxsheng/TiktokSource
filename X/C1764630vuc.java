package X;

import android.content.Context;
import com.bytedance.creativex.camerakit.camera.recorder.bizapi.BizApiRecorderSettingsHolder;
import com.ss.android.ugc.asve.recorder.camera.widecamera.BasicWideCameraOperation;
import com.ss.android.vesdk.IVERecorderBusiness;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vuc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1764630vuc {
    public final Context LIZ;
    public final InterfaceC1764460vuL LIZIZ;
    public final IVERecorderBusiness LIZJ;
    public final BizApiRecorderSettingsHolder LIZLLL;
    public final BasicWideCameraOperation LJ;
    public final InterfaceC1761530vpc LJFF;

    public C1764630vuc(Context context, BizApiRecorderSettingsHolder settingsHolder, InterfaceC1764460vuL recorderContext, BasicWideCameraOperation basicWideCameraOperation, InterfaceC1761530vpc interfaceC1761530vpc, IVERecorderBusiness recBizApi) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(recorderContext, "recorderContext");
        Intrinsics.checkNotNullParameter(recBizApi, "recBizApi");
        Intrinsics.checkNotNullParameter(settingsHolder, "settingsHolder");
        this.LIZ = context;
        this.LIZIZ = recorderContext;
        this.LIZJ = recBizApi;
        this.LIZLLL = settingsHolder;
        this.LJ = basicWideCameraOperation;
        this.LJFF = interfaceC1761530vpc;
    }
}
