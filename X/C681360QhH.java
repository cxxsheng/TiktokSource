package X;

import Y.AObjectS286S0100000_16;
import android.content.res.Resources;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.als.LogicComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.sticker.presenter.IStickerModule;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0QhH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C681360QhH extends LogicComponent<InterfaceC688380Qsb> implements InterfaceC688380Qsb, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] i;
    public final AbstractC2274651Dts a;
    public final ObjectContainer b;
    public final C680150QfK c;
    public final C680620Qg5 d;
    public final C681360QhH e;
    public final C692300Qyv<Integer> f;
    public final C694510R5y<Unit> g;
    public final C681380QhJ h;

    @Override // X.InterfaceC688380Qsb
    public final void Cg1() {
    }

    @Override // X.InterfaceC688380Qsb
    public final void Kf0(boolean z) {
    }

    @Override // X.InterfaceC688380Qsb
    public final void q41() {
    }

    @Override // X.InterfaceC688380Qsb
    public final void sM(int i2) {
    }

    @Override // X.InterfaceC688380Qsb
    public final void td0(int i2) {
    }

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.e;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.b;
    }

    @Override // X.InterfaceC688380Qsb
    public final C705340Rer<Unit> Hf() {
        return this.h.g;
    }

    @Override // X.InterfaceC688380Qsb
    public final void be() {
        this.g.LJI(Unit.INSTANCE);
    }

    @Override // X.InterfaceC688380Qsb
    public final List<InterfaceC682130QiW> m00() {
        return CollectionsKt__CollectionsKt.emptyList();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C681360QhH.class, "recordUIApiComponent", "getRecordUIApiComponent()Lcom/ss/android/ugc/aweme/shortvideo/component/RecordUIApiComponent;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C681360QhH.class, "stickerRootApi", "getStickerRootApi()Lcom/ss/android/ugc/aweme/sticker/root/StickerRootApiComponent;", 0);
        Reflection.property1(propertyReference1Impl2);
        i = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() throws Resources.NotFoundException {
        InterfaceC700130RRo interfaceC700130RRoB;
        C0RVB c0rvbStickerChanges;
        MutableLiveData mutableLiveDataLJIJJ;
        super.onCreate();
        this.a.add(R.id.voj, this.h, "LiveDuetDockBarScene");
        C680150QfK c680150QfK = this.c;
        KProperty<?>[] kPropertyArr = i;
        ((InterfaceC684500QmL) c680150QfK.getValue(this, kPropertyArr[0])).RP().observe(this, new AObjectS286S0100000_16(this, 889));
        IStickerModule iStickerModule = (IStickerModule) this.d.getValue(this, kPropertyArr[1]);
        if (iStickerModule != null && (interfaceC700130RRoB = iStickerModule.B()) != null && (c0rvbStickerChanges = interfaceC700130RRoB.stickerChanges()) != null && (mutableLiveDataLJIJJ = c0rvbStickerChanges.LJIJJ()) != null) {
            mutableLiveDataLJIJJ.observe(this.h, new AObjectS286S0100000_16(this, 890));
        }
    }

    @Override // X.InterfaceC688380Qsb
    public final void Ds0(InterfaceC682130QiW interceptor) {
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
    }

    @Override // X.InterfaceC688380Qsb
    public final void Ty0(int i2) {
        this.f.LJFF(Integer.valueOf(i2));
    }

    public C681360QhH(AbstractC2274651Dts parentScene, ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = parentScene;
        this.b = diContainer;
        C680150QfK c680150QfKLIZ = C680170QfM.LIZ(diContainer, InterfaceC684500QmL.class);
        this.c = c680150QfKLIZ;
        this.d = new C680620Qg5(diContainer);
        this.e = this;
        C692300Qyv<Integer> c692300Qyv = new C692300Qyv<>(8);
        this.f = c692300Qyv;
        C694510R5y<Unit> c694510R5y = new C694510R5y<>();
        this.g = c694510R5y;
        this.h = new C681380QhJ(diContainer, c692300Qyv, c694510R5y, ((InterfaceC684500QmL) c680150QfKLIZ.getValue(this, i[0])).rw());
    }
}
