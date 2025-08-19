package X;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.als.LogicComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.common.ShareContext;
import com.ss.android.ugc.aweme.shortvideo.AVNationalTask;
import com.ss.android.ugc.aweme.shortvideo.edit.infosticker.interact.MainBusinessContext;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.gamora.editor.helper.NationalTaskFetcher;
import com.ss.android.ugc.gamora.editor.v2.sticker.commerce.EditPageCommerceHelperKt;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0TcY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C754870TcY extends LogicComponent<C0S80> implements C0S80, InterfaceC680210QfQ, InterfaceC1882870yzK {
    public static final /* synthetic */ KProperty<Object>[] g;
    public final ObjectContainer a;
    public final FragmentActivity b;
    public final C680150QfK c;
    public final C754870TcY d;
    public final MutableLiveData<AVNationalTask> e;
    public final String f;

    @Override // X.C0S80
    public final MutableLiveData Yk0() {
        return this.e;
    }

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.d;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return this.f;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    @Override // X.C0S80
    public final void ii0() {
        EditPageCommerceHelperKt.LIZ(this.a, this.b);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C754870TcY.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl);
        g = new KProperty[]{propertyReference1Impl};
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        Bundle bundle;
        String dynamicRecordActivityInfo;
        ShareContext shareContext;
        Bundle shareRequestBundle;
        super.onCreate();
        MainBusinessContext mainBusinessContext = ((CreationData) this.c.getValue(this, g[0])).getMainBusinessContext();
        if (mainBusinessContext != null && (shareContext = mainBusinessContext.getShareContext()) != null && (shareRequestBundle = shareContext.getShareRequestBundle()) != null) {
            bundle = shareRequestBundle.getBundle("_bytedance_params_extra");
        } else {
            bundle = null;
        }
        MutableLiveData<AVNationalTask> mutableLiveData = this.e;
        FragmentActivity fragmentActivity = this.b;
        mutableLiveData.setValue(NationalTaskFetcher.LIZIZ(bundle, fragmentActivity, fragmentActivity, false));
        AVNationalTask value = this.e.getValue();
        if (value != null && (dynamicRecordActivityInfo = value.getDynamicRecordActivityInfo()) != null) {
            C2317371Fga.LJJI.fetchActivityInfo(dynamicRecordActivityInfo);
        }
        ii0();
    }

    public C754870TcY(ObjectContainer diContainer, AppCompatActivity activity) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.a = diContainer;
        this.b = activity;
        this.c = C680170QfM.LIZ(diContainer, CreationData.class);
        this.d = this;
        this.e = new MutableLiveData<>();
        this.f = "InfiniCommerceComponent";
    }
}
