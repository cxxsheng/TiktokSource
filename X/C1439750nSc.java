package X;

import android.text.TextUtils;
import com.bytedance.android.live.core.utils.MainThreadPostUtils;
import com.bytedance.android.live.feature.api.IFeatureService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nSc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1439750nSc extends AbstractC1620380s9x<Object> implements InterfaceC912780Zkf, Observer<KVData> {
    public final C1439760nSd<Object> b;
    public final InterfaceC912590ZkM c;

    @Override // X.InterfaceC912780Zkf
    public final void LIZJ(Object obj, String name) {
        Intrinsics.checkNotNullParameter(name, "name");
    }

    @Override // X.AbstractC1620380s9x
    public final Object LIZ() {
        return this.b.LIZIZ;
    }

    @Override // X.AbstractC1620380s9x
    public final String LIZIZ() {
        return this.b.LIZ;
    }

    @Override // X.AbstractC1620380s9x
    public final void LJ() {
        InterfaceC912590ZkM interfaceC912590ZkM = this.c;
        if (interfaceC912590ZkM != null) {
            interfaceC912590ZkM.LJIIJ(this);
        }
    }

    @Override // X.AbstractC1620380s9x
    public final void LIZLLL() {
        InterfaceC912590ZkM interfaceC912590ZkM = this.c;
        if (interfaceC912590ZkM != null) {
            interfaceC912590ZkM.LJIILLIIL(this, CollectionsKt__CollectionsJVMKt.listOf(this.b.LIZ));
        }
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        Object objCreateFailure;
        final KVData kVData = (KVData) obj;
        if (kVData != null) {
            try {
                if (!TextUtils.isEmpty(kVData.getKey()) && TextUtils.equals(kVData.getKey(), this.b.LIZ)) {
                    MainThreadPostUtils.LJ(new Runnable() { // from class: X.0nSe
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            Object data;
                            KVData kVData2 = kVData;
                            if (kVData2 != null && (data = kVData2.getData()) != null) {
                                this.LJFF(data);
                            }
                        }
                    });
                }
                objCreateFailure = Unit.INSTANCE;
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.li.dyn1.im.dyn32", "ocha1", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Result.m1865boximpl(objCreateFailure);
        }
    }

    public C1439750nSc(C1439760nSd<Object> mixFeature, DataCenter dataCenter, String key) {
        InterfaceC912590ZkM featureManager;
        Intrinsics.checkNotNullParameter(mixFeature, "mixFeature");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(key, "key");
        this.b = mixFeature;
        IFeatureService iFeatureService = (IFeatureService) ServiceManager.getService(IFeatureService.class);
        if (iFeatureService != null) {
            featureManager = iFeatureService.getFeatureManager();
        } else {
            featureManager = null;
        }
        this.c = featureManager;
        if (!TextUtils.isEmpty(key)) {
            dataCenter.observe(key, this);
        }
    }
}
