package X;

import androidx.lifecycle.LiveData;
import com.bytedance.als.LogicComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.api.FetchDataState;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0QtL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C688840QtL extends LogicComponent<InterfaceC688860QtN> implements InterfaceC688860QtN, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] i;
    public final ObjectContainer a;
    public final C688840QtL b;
    public final C680160QfL c;
    public final C680160QfL d;
    public C690880Qwd e;
    public C688850QtM f;
    public C690870Qwc g;
    public C686540Qpd h;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.b;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC688860QtN
    public final InterfaceC690900Qwf getFunction() {
        C690870Qwc c690870Qwc;
        if (this.g == null) {
            InterfaceC690840QwZ interfaceC690840QwZ = (InterfaceC690840QwZ) this.c.getValue(this, i[0]);
            if (interfaceC690840QwZ != null) {
                c690870Qwc = new C690870Qwc(interfaceC690840QwZ);
            } else {
                c690870Qwc = null;
            }
            this.g = c690870Qwc;
        }
        return this.g;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v6, types: [X.0Qpd] */
    @Override // X.InterfaceC688860QtN
    public final InterfaceC686480QpX getPanel() {
        C686540Qpd c686540Qpd;
        if (this.h == null) {
            final InterfaceC686500QpZ interfaceC686500QpZ = (InterfaceC686500QpZ) this.d.getValue(this, i[1]);
            if (interfaceC686500QpZ != null) {
                c686540Qpd = new InterfaceC686480QpX(interfaceC686500QpZ) { // from class: X.0Qpd
                    public final InterfaceC686530Qpc LIZ;

                    @Override // X.InterfaceC686480QpX
                    public final LiveData<Boolean> o0() {
                        return this.LIZ.LLLIL();
                    }

                    @Override // X.InterfaceC686480QpX
                    public final boolean pg() {
                        return this.LIZ.pg();
                    }

                    {
                        Intrinsics.checkNotNullParameter(interfaceC686500QpZ, "ckBeautyPanelApiComponent");
                        this.LIZ = interfaceC686500QpZ;
                    }

                    @Override // X.InterfaceC686480QpX
                    public final void E3(boolean z, boolean z2) {
                        this.LIZ.E3(z, z2);
                    }
                };
            } else {
                c686540Qpd = null;
            }
            this.h = c686540Qpd;
        }
        return this.h;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v6, types: [X.0Qwd] */
    @Override // X.InterfaceC688860QtN
    public final InterfaceC690910Qwg getSource() {
        C690880Qwd c690880Qwd;
        if (this.e == null) {
            final InterfaceC690840QwZ interfaceC690840QwZ = (InterfaceC690840QwZ) this.c.getValue(this, i[0]);
            if (interfaceC690840QwZ != null) {
                c690880Qwd = new InterfaceC690910Qwg(interfaceC690840QwZ) { // from class: X.0Qwd
                    public final InterfaceC690840QwZ LIZ;

                    @Override // X.InterfaceC690910Qwg
                    public final LiveData<Unit> q5() {
                        return this.LIZ.q5();
                    }

                    @Override // X.InterfaceC690910Qwg
                    public final FetchDataState Bg() {
                        return this.LIZ.Yr0().Bg();
                    }

                    @Override // X.InterfaceC690910Qwg
                    public final void LJJIIJZLJL() {
                        this.LIZ.Yr0().LJJIIJZLJL();
                    }

                    @Override // X.InterfaceC690910Qwg
                    public final LiveData<List<C1391680mD5>> r5() {
                        return this.LIZ.oW().LIZIZ();
                    }

                    {
                        Intrinsics.checkNotNullParameter(interfaceC690840QwZ, "ckRecordBeautyApiComponent");
                        this.LIZ = interfaceC690840QwZ;
                    }
                };
            } else {
                c690880Qwd = null;
            }
            this.e = c690880Qwd;
        }
        return this.e;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v8, types: [X.0QtM] */
    @Override // X.InterfaceC688860QtN
    public final InterfaceC688870QtO getConfig() {
        C688850QtM c688850QtM;
        final C1391850mDM c1391850mDMFh;
        if (this.f == null) {
            InterfaceC690860Qwb interfaceC690860Qwb = (InterfaceC690860Qwb) this.c.getValue(this, i[0]);
            if (interfaceC690860Qwb != null && (c1391850mDMFh = interfaceC690860Qwb.Fh()) != null) {
                c688850QtM = new InterfaceC688870QtO(c1391850mDMFh) { // from class: X.0QtM
                    public final C1391850mDM LIZ;

                    @Override // X.InterfaceC688870QtO
                    public final C1391850mDM Fh() {
                        return this.LIZ;
                    }

                    {
                        Intrinsics.checkNotNullParameter(c1391850mDMFh, "aBBeautyConfig");
                        this.LIZ = c1391850mDMFh;
                    }
                };
            } else {
                c688850QtM = null;
            }
            this.f = c688850QtM;
        }
        return this.f;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C688840QtL.class, "cKRecordBeautyApiComponent", "getCKRecordBeautyApiComponent()Lcom/ss/android/ugc/aweme/shortvideo/ckbeauty/CKRecordBeautyApiComponent;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C688840QtL.class, "cKRecordBeautyPanelApi", "getCKRecordBeautyPanelApi()Lcom/ss/android/ugc/aweme/shortvideo/ckbeauty/CKRecordBeautyPanelApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(C688840QtL.class, "beautyApiComponent", "getBeautyApiComponent()Lcom/bytedance/creativex/recorder/beauty/api/BeautyApiComponent;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(C688840QtL.class, "beautyPanelApiComponent", "getBeautyPanelApiComponent()Lcom/bytedance/creativex/recorder/beauty/api/BeautyPanelApiComponent;", 0);
        Reflection.property1(propertyReference1Impl4);
        i = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4};
    }

    public C688840QtL(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = this;
        this.c = C680170QfM.LIZIZ(diContainer, InterfaceC690840QwZ.class);
        this.d = C680170QfM.LIZIZ(diContainer, InterfaceC686500QpZ.class);
        C680170QfM.LIZIZ(diContainer, InterfaceC690940Qwj.class);
        C680170QfM.LIZIZ(diContainer, InterfaceC686490QpY.class);
    }
}
