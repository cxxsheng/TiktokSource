package X;

import Y.AObjectS155S0100000_17;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.GamoraAlsExtKt;
import com.bytedance.als.LogicComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0S1l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C718820S1l extends LogicComponent<InterfaceC718560S0l> implements InterfaceC718560S0l, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] f;
    public final ObjectContainer a;
    public final C718820S1l b;
    public final C680150QfK c;
    public final Lazy d;
    public C718830S1m e;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.b;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    public final VideoPublishEditModel s0() {
        return (VideoPublishEditModel) this.c.getValue(this, f[0]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C718820S1l.class, "mModel", "getMModel()Lcom/ss/android/ugc/aweme/shortvideo/edit/VideoPublishEditModel;", 0);
        Reflection.property1(propertyReference1Impl);
        f = new KProperty[]{propertyReference1Impl};
    }

    @Override // X.InterfaceC718560S0l
    public final void Fu() {
        boolean z = false;
        if (s0().isSingleVideo() && C720770S8y.LIZ()) {
            C718830S1m c718830S1m = new C718830S1m(this, s0(), false);
            this.e = c718830S1m;
            MutableLiveData<C713010RrE> autoEnhanceData = ((InterfaceC716520Rwt) this.d.getValue()).pN();
            Intrinsics.checkNotNullParameter(autoEnhanceData, "autoEnhanceData");
            c718830S1m.LIZLLL = autoEnhanceData;
            return;
        }
        if (s0().autoEnhanceType == 0) {
            String str = C1390140mAb.LIZ;
            if (C0SD0.LIZJ()) {
                z = true;
            }
        }
        C718830S1m c718830S1m2 = new C718830S1m(this, s0(), z);
        this.e = c718830S1m2;
        MutableLiveData<C713010RrE> autoEnhanceData2 = ((InterfaceC716520Rwt) this.d.getValue()).pN();
        Intrinsics.checkNotNullParameter(autoEnhanceData2, "autoEnhanceData");
        c718830S1m2.LIZLLL = autoEnhanceData2;
        C718830S1m c718830S1m3 = this.e;
        if (c718830S1m3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAutoEnhanceController");
            c718830S1m3 = null;
        }
        MutableLiveData lightDetectData = ((InterfaceC716520Rwt) this.d.getValue()).tg1();
        c718830S1m3.getClass();
        Intrinsics.checkNotNullParameter(lightDetectData, "lightDetectData");
        if (!c718830S1m3.LIZJ) {
            return;
        }
        lightDetectData.observe(c718830S1m3.LIZ, new AObjectS155S0100000_17(c718830S1m3, 228));
    }

    public C718820S1l(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = this;
        this.c = C680170QfM.LIZ(diContainer, VideoPublishEditModel.class);
        this.d = GamoraAlsExtKt.LIZ(this, InterfaceC716520Rwt.class);
    }

    @Override // X.InterfaceC718560S0l
    public final void Rd(boolean z) {
        int iLJJJJJL;
        if (!s0().isSupportHDR) {
            String str = C1390140mAb.LIZ;
            if (!C0SD0.LIZJ()) {
                return;
            }
        }
        if (this.e == null) {
            return;
        }
        if (s0().isSingleVideo() && C718840S1n.LIZ() && C720770S8y.LIZ()) {
            C0S1H c0s1h = (C0S1H) ((InterfaceC716520Rwt) this.d.getValue()).Ll().getValue();
            VideoPublishEditModel videoPublishEditModelS0 = s0();
            if (c0s1h != null) {
                iLJJJJJL = c0s1h.LJJJJJL();
            } else {
                iLJJJJJL = 0;
            }
            videoPublishEditModelS0.autoEnhanceType = iLJJJJJL;
        }
        C718830S1m c718830S1m = this.e;
        if (c718830S1m == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAutoEnhanceController");
            c718830S1m = null;
        }
        VideoPublishEditModel videoPublishEditModel = c718830S1m.LIZIZ;
        videoPublishEditModel.autoEnhanceOn = z;
        if (videoPublishEditModel.isSingleVideo() && C720770S8y.LIZ()) {
            C713000RrD c713000RrDLIZIZ = C720770S8y.LIZIZ(c718830S1m.LIZIZ.autoEnhanceType);
            MutableLiveData<C713010RrE> mutableLiveData = c718830S1m.LIZLLL;
            if (mutableLiveData != null) {
                VideoPublishEditModel videoPublishEditModel2 = c718830S1m.LIZIZ;
                mutableLiveData.postValue(new C713010RrE(videoPublishEditModel2.autoEnhanceOn, videoPublishEditModel2.autoEnhanceType, C720780S8z.LIZ(), C720780S8z.LIZIZ(), c713000RrDLIZIZ, 4));
            }
        } else {
            MutableLiveData<C713010RrE> mutableLiveData2 = c718830S1m.LIZLLL;
            if (mutableLiveData2 != null) {
                VideoPublishEditModel videoPublishEditModel3 = c718830S1m.LIZIZ;
                mutableLiveData2.postValue(new C713010RrE(videoPublishEditModel3.autoEnhanceOn, videoPublishEditModel3.autoEnhanceType, C720780S8z.LIZ(), C720780S8z.LIZIZ(), (C713000RrD) null, 36));
            }
        }
        C697720RIh.LIZ(1, "hdr_enabled", Boolean.valueOf(z));
    }
}
