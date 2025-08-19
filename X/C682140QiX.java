package X;

import Y.AObjectS286S0100000_16;
import android.content.res.Resources;
import android.view.View;
import com.bytedance.als.LogicComponent;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.widget.TouchSensitiveRelativeLayout;
import com.ss.android.ugc.aweme.sticker.entrance.RecordStickerEntrancePresenter;
import com.ss.android.ugc.gamora.recorder.dockbar.v2.RecordAlbumLogicUtils;
import com.ss.android.ugc.gamora.recorder.dockbar.v2.RecordAlbumView;
import com.ss.android.ugc.gamora.recorder.dockbar.v2.RecordDockBarSceneV2;
import com.ss.ugc.aweme.creation.camera.CameraComposer;
import com.ss.ugc.aweme.creation.camera.Effect;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0QiX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C682140QiX extends LogicComponent<InterfaceC688380Qsb> implements InterfaceC688380Qsb, InterfaceC680210QfQ, InterfaceC686280QpD {
    public static final /* synthetic */ KProperty<Object>[] q;
    public final AbstractC2274651Dts a;
    public final ObjectContainer b;
    public final int c;
    public final InterfaceC682210Qie d;
    public final C680150QfK e;
    public final C680150QfK f;
    public final C682140QiX g;
    public final C692300Qyv<Integer> h;
    public final C694510R5y<Unit> i;
    public final C694510R5y<Unit> j;
    public final C692300Qyv<Integer> k;
    public final C694510R5y<Unit> l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f2034m;
    public final Lazy n;
    public final List<InterfaceC682130QiW> o;
    public final Lazy p;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.g;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.b;
    }

    @Override // X.InterfaceC688380Qsb
    public final List<InterfaceC682130QiW> m00() {
        return this.o;
    }

    @Override // X.InterfaceC688380Qsb
    public final void Cg1() {
        this.j.LJI(Unit.INSTANCE);
    }

    @Override // X.InterfaceC688380Qsb
    public final C705340Rer<Unit> Hf() {
        return s0().i;
    }

    @Override // X.InterfaceC688380Qsb
    public final void be() {
        this.l.LJI(Unit.INSTANCE);
    }

    @Override // X.InterfaceC688380Qsb
    public final void q41() {
        this.i.LJI(Unit.INSTANCE);
    }

    public final RecordDockBarSceneV2 s0() {
        return (RecordDockBarSceneV2) this.n.getValue();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C682140QiX.class, "recordUIApiComponent", "getRecordUIApiComponent()Lcom/ss/android/ugc/aweme/shortvideo/component/RecordUIApiComponent;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C682140QiX.class, "shortVideoContext", "getShortVideoContext()Lcom/ss/android/ugc/aweme/shortvideo/ShortVideoContext;", 0);
        Reflection.property1(propertyReference1Impl2);
        q = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() throws Resources.NotFoundException {
        super.onCreate();
        this.a.add(this.c, s0(), "RecordDockBarSceneV2");
        ((RecordAlbumLogicUtils) this.f2034m.getValue()).LIZ();
        ((InterfaceC684500QmL) this.e.getValue(this, q[0])).RP().observe(this, new AObjectS286S0100000_16(this, 707));
    }

    @Override // X.InterfaceC688380Qsb
    public final void Ds0(InterfaceC682130QiW interceptor) {
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
        ((ArrayList) this.o).add(interceptor);
    }

    @Override // X.InterfaceC686280QpD
    public final void provideRotateViews(Function1<? super List<View>, Unit> provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        s0().provideRotateViews(provider);
    }

    @Override // X.InterfaceC688380Qsb
    public final void sM(int i) {
        DmtTextView dmtTextView;
        RecordStickerEntrancePresenter recordStickerEntrancePresenter = s0().f13990t;
        if (recordStickerEntrancePresenter != null && (dmtTextView = recordStickerEntrancePresenter.LJFF) != null) {
            dmtTextView.setVisibility(i);
        }
    }

    @Override // X.InterfaceC688380Qsb
    public final void Kf0(boolean z) {
        int i;
        TouchSensitiveRelativeLayout touchSensitiveRelativeLayout = s0().u;
        if (touchSensitiveRelativeLayout != null) {
            if (z) {
                i = 1;
            } else {
                i = 4;
            }
            touchSensitiveRelativeLayout.setImportantForAccessibility(i);
        }
    }

    @Override // X.InterfaceC688380Qsb
    public final void td0(int i) {
        RecordAlbumView recordAlbumView = s0().D;
        if (recordAlbumView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recordAlbumView");
            recordAlbumView = null;
        }
        recordAlbumView.setUploadTextViewVisibility(i);
    }

    @Override // X.InterfaceC688380Qsb
    public final void Ty0(int i) {
        CameraComposer camera;
        Effect effect;
        CameraComposer camera2;
        Effect effect2;
        InterfaceC688630Qt0 interfaceC688630Qt0;
        if (i == 0 && (interfaceC688630Qt0 = (InterfaceC688630Qt0) findReadyComponent(this, InterfaceC688630Qt0.class)) != null && interfaceC688630Qt0.m2()) {
            return;
        }
        C680150QfK c680150QfK = this.f;
        KProperty<?>[] kPropertyArr = q;
        Creation creation = ((ShortVideoContext) c680150QfK.getValue(this, kPropertyArr[1])).U6;
        if (creation != null && (camera2 = creation.getCamera()) != null && (effect2 = camera2.getEffect()) != null && Intrinsics.areEqual(effect2.getAlwaysShowPanel(), Boolean.TRUE)) {
            this.h.LJFF(8);
            return;
        }
        Creation creation2 = ((ShortVideoContext) this.f.getValue(this, kPropertyArr[1])).U6;
        if (creation2 != null && (camera = creation2.getCamera()) != null && (effect = camera.getEffect()) != null && Intrinsics.areEqual(effect.getUiVisible(), Boolean.FALSE)) {
            this.h.LJFF(4);
        } else {
            if (!((Boolean) this.p.getValue()).booleanValue()) {
                return;
            }
            this.h.LJFF(Integer.valueOf(i));
        }
    }

    public C682140QiX(AbstractC2274651Dts parentScene, ObjectContainer diContainer, InterfaceC682210Qie interfaceC682210Qie) {
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = parentScene;
        this.b = diContainer;
        this.c = R.id.voi;
        this.d = interfaceC682210Qie;
        this.e = C680170QfM.LIZ(diContainer, InterfaceC684500QmL.class);
        this.f = C680170QfM.LIZ(diContainer, ShortVideoContext.class);
        this.g = this;
        this.h = new C692300Qyv<>(4);
        this.i = new C694510R5y<>();
        this.j = new C694510R5y<>();
        this.k = new C692300Qyv<>(8);
        this.l = new C694510R5y<>();
        this.f2034m = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 1216));
        this.n = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 1217));
        this.o = new ArrayList();
        this.p = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 1215));
    }
}
