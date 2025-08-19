package X;

import Y.AObjectS286S0100000_16;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.als.LogicComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.gamora.recorder.aigc.RecordAIGCSyncEffectComponent;
import com.ss.android.ugc.gamora.recorder.aigc.UnifyRecordAIGCEffectComponent;
import com.ss.android.ugc.gamora.recorder.aigc.UnifyRecordAIGCSyncEffectComponent;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import org.json.JSONObject;

/* renamed from: X.0RBW, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0RBW extends LogicComponent<C0RBX> implements C0RBX, InterfaceC680210QfQ, ByteXGenericLifecycleObserver {
    public static final /* synthetic */ KProperty<Object>[] i;
    public final ObjectContainer a;
    public final C0RBW b;
    public final C680160QfL c;
    public final RecordAIGCSyncEffectComponent d;
    public final UnifyRecordAIGCSyncEffectComponent e;
    public final UnifyRecordAIGCEffectComponent f;
    public LogicComponent g;
    public final Lazy h;

    @Override // X.InterfaceC696020RBt
    public final void LJJL(boolean z, boolean z2, boolean z3) {
    }

    @Override // X.C0RBX
    public final void XT0(C700680RTr c700680RTr) {
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
    }

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.b;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.C0RBX
    public final boolean JG0() {
        C0RBX c0rbxYL = YL("");
        if (c0rbxYL != null) {
            return c0rbxYL.JG0();
        }
        return false;
    }

    @Override // X.C0RBX
    public final boolean Ns() {
        C0RBX c0rbxYL = YL("");
        if (c0rbxYL != null) {
            return c0rbxYL.Ns();
        }
        return false;
    }

    @Override // X.C0RBX
    public final boolean OW() {
        C0RBX c0rbxYL = YL("");
        if (c0rbxYL != null) {
            return c0rbxYL.OW();
        }
        return false;
    }

    @Override // X.C0RBX
    public final C1IH3 ZJ0() {
        return (C1IH3) this.h.getValue();
    }

    @Override // X.C0RBX
    public final boolean Zn0() {
        C0RBX c0rbxYL = YL("");
        if (c0rbxYL != null) {
            return c0rbxYL.Zn0();
        }
        return false;
    }

    @Override // X.C0RBX
    public final void oT0() {
        C0RBX c0rbxYL = YL("");
        if (c0rbxYL != null) {
            c0rbxYL.oT0();
        }
    }

    @Override // X.C0RBX
    public final void onRecordStart() {
        C0RBX c0rbxYL = YL("");
        if (c0rbxYL != null) {
            c0rbxYL.onRecordStart();
        }
    }

    public final InterfaceC688630Qt0 s0() {
        return (InterfaceC688630Qt0) this.c.getValue(this, i[0]);
    }

    @Override // X.C0RBX
    public final boolean sz() {
        C0RBX c0rbxYL = YL("");
        if (c0rbxYL != null) {
            return c0rbxYL.sz();
        }
        return false;
    }

    @Override // X.C0RBX
    public final boolean vL() {
        C0RBX c0rbxYL = YL("");
        if (c0rbxYL != null) {
            return c0rbxYL.vL();
        }
        return false;
    }

    @Override // X.C0RBX
    public final boolean vU0() {
        C0RBX c0rbxYL = YL("");
        if (c0rbxYL != null) {
            return c0rbxYL.vU0();
        }
        return false;
    }

    @Override // X.C0RBX
    public final void xS0() {
        C0RBX c0rbxYL = YL("");
        if (c0rbxYL != null) {
            c0rbxYL.xS0();
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C0RBW.class, "stickerApiComponent", "getStickerApiComponent()Lcom/ss/android/ugc/aweme/sticker/root/StickerRootApiComponent;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C0RBW.class, "shortVideoContext", "getShortVideoContext()Lcom/ss/android/ugc/aweme/shortvideo/ShortVideoContext;", 0);
        Reflection.property1(propertyReference1Impl2);
        i = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        Lifecycle lifecycle;
        C692300Qyv c692300QyvD11;
        C694510R5y c694510R5yR0;
        C694510R5y c694510R5yLU;
        Lifecycle lifecycle2;
        super.onCreate();
        RecordAIGCSyncEffectComponent recordAIGCSyncEffectComponent = this.d;
        if (!recordAIGCSyncEffectComponent.F) {
            recordAIGCSyncEffectComponent.F = true;
            LifecycleOwner lifecycleOwner = (LifecycleOwner) recordAIGCSyncEffectComponent.a.LJIILIIL(null, LifecycleOwner.class);
            if (lifecycleOwner != null && (lifecycle2 = lifecycleOwner.getLifecycle()) != null) {
                lifecycle2.addObserver(recordAIGCSyncEffectComponent);
            }
            if (!recordAIGCSyncEffectComponent.b.isAdded(recordAIGCSyncEffectComponent.u0())) {
                C1382280lxv.LIZ(recordAIGCSyncEffectComponent.b, recordAIGCSyncEffectComponent.c, recordAIGCSyncEffectComponent.u0(), "RecordAIGCSyncEffectScene");
            }
            recordAIGCSyncEffectComponent.w = recordAIGCSyncEffectComponent.getShortVideoContext().b.b;
            if (recordAIGCSyncEffectComponent.a.LIZLLL(InterfaceC692890Qzs.class)) {
                recordAIGCSyncEffectComponent.whenReadyOrThrowInternal(recordAIGCSyncEffectComponent.a, InterfaceC692890Qzs.class, new ALambdaS900S0100000_16(recordAIGCSyncEffectComponent, 1214));
            }
            InterfaceC684500QmL interfaceC684500QmL = (InterfaceC684500QmL) recordAIGCSyncEffectComponent.o.getValue(recordAIGCSyncEffectComponent, RecordAIGCSyncEffectComponent.G[9]);
            if (interfaceC684500QmL != null && (c694510R5yLU = interfaceC684500QmL.LU()) != null) {
                c694510R5yLU.observe(recordAIGCSyncEffectComponent.d, new AObjectS286S0100000_16(recordAIGCSyncEffectComponent, 615));
            }
            InterfaceC689590QuY interfaceC689590QuYX0 = recordAIGCSyncEffectComponent.x0();
            if (interfaceC689590QuYX0 != null && (c694510R5yR0 = interfaceC689590QuYX0.R0()) != null) {
                c694510R5yR0.observe(recordAIGCSyncEffectComponent.d, new AObjectS286S0100000_16(recordAIGCSyncEffectComponent, 616));
            }
            InterfaceC687510QrC interfaceC687510QrCB0 = recordAIGCSyncEffectComponent.B0();
            if (interfaceC687510QrCB0 != null && (c692300QyvD11 = interfaceC687510QrCB0.D11()) != null) {
                c692300QyvD11.observe(recordAIGCSyncEffectComponent.d, new AObjectS286S0100000_16(recordAIGCSyncEffectComponent, 617));
            }
            C694510R5y c694510R5y = recordAIGCSyncEffectComponent.C;
            if (c694510R5y != null) {
                c694510R5y.observe(recordAIGCSyncEffectComponent.d, new AObjectS286S0100000_16(recordAIGCSyncEffectComponent, 618));
            }
        }
        this.e.I0();
        LifecycleOwner lifecycleOwner2 = (LifecycleOwner) this.a.LJIILIIL(null, LifecycleOwner.class);
        if (lifecycleOwner2 != null && (lifecycle = lifecycleOwner2.getLifecycle()) != null) {
            lifecycle.addObserver(this);
        }
    }

    @Override // X.InterfaceC696020RBt
    public final void LLFZ(JSONObject jsonObject) {
        Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
    }

    @Override // X.InterfaceC696020RBt
    public final void LLLZLZ(JSONObject jsonObject) {
        Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
    }

    @Override // X.InterfaceC696020RBt
    public final void LLZ(JSONObject jsonObject) {
        Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
    }

    @Override // X.InterfaceC696020RBt
    public final void b0(JSONObject jsonObject) {
        Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
    }

    @Override // X.C0RBX
    public final void EN0(int i2) {
        C0RBX c0rbxYL = YL("");
        if (c0rbxYL != null) {
            c0rbxYL.EN0(i2);
        }
    }

    @Override // X.C0RBX
    public final boolean Pn(String str) {
        C0RBX c0rbxYL = YL("");
        if (c0rbxYL != null) {
            return c0rbxYL.Pn(str);
        }
        return false;
    }

    @Override // X.C0RBX
    public final void nH(boolean z) {
        C0RBX c0rbxYL = YL("");
        if (c0rbxYL != null) {
            c0rbxYL.nH(z);
        }
    }

    @Override // X.C0RBX
    public final boolean p10(String str) {
        C0RBX c0rbxYL = YL("");
        if (c0rbxYL != null) {
            return c0rbxYL.p10(str);
        }
        return false;
    }

    @Override // X.C0RBX
    public final void VG0(String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        C0RBX c0rbxYL = YL("");
        if (c0rbxYL != null) {
            c0rbxYL.VG0(scene);
        }
    }

    @Override // X.C0RBX
    public final boolean fC(String str) {
        C0RBX c0rbxYL = YL("");
        if (c0rbxYL != null) {
            return c0rbxYL.fC("photo album");
        }
        return false;
    }

    @Override // X.C0RBX
    public final void uZ(Function0 animateImageToPreview) {
        Intrinsics.checkNotNullParameter(animateImageToPreview, "animateImageToPreview");
        C0RBX c0rbxYL = YL("");
        if (c0rbxYL != null) {
            c0rbxYL.uZ(animateImageToPreview);
        }
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [X.0RBX, com.bytedance.als.LogicComponent] */
    @Override // X.C0RBX
    public final C0RBX YL(String type) {
        Effect currentEffect;
        Effect currentEffect2;
        LogicComponent logicComponent;
        Intrinsics.checkNotNullParameter(type, "type");
        int iHashCode = type.hashCode();
        if (iHashCode != -1247031692) {
            if (iHashCode != -507036071) {
                if (iHashCode == 1208588176 && type.equals("RecordAIGCSyncStickerComponent")) {
                    return this.d;
                }
            } else if (type.equals("UnifyRecordAIGCSyncEffectComponent")) {
                return this.e;
            }
        } else if (type.equals("UnifyRecordAIGCEffectComponent")) {
            return this.f;
        }
        if (this.g == null) {
            InterfaceC688630Qt0 interfaceC688630Qt0S0 = s0();
            Effect currentEffect3 = null;
            if (interfaceC688630Qt0S0 != null) {
                currentEffect = interfaceC688630Qt0S0.getCurrentEffect();
            } else {
                currentEffect = null;
            }
            if (C0RQX.LJJJ(currentEffect)) {
                this.e.I0();
            } else {
                InterfaceC688630Qt0 interfaceC688630Qt0S02 = s0();
                if (interfaceC688630Qt0S02 != null && (currentEffect2 = interfaceC688630Qt0S02.getCurrentEffect()) != null && C418540GMn.LJJJJIZL(currentEffect2)) {
                    this.f.F0();
                }
            }
            InterfaceC688630Qt0 interfaceC688630Qt0S03 = s0();
            if (interfaceC688630Qt0S03 != null) {
                currentEffect3 = interfaceC688630Qt0S03.getCurrentEffect();
            }
            if (C0RQX.LJJJ(currentEffect3)) {
                logicComponent = this.e;
            } else if (C0RQX.LJJIII(currentEffect3)) {
                logicComponent = this.f;
            } else {
                logicComponent = this.d;
            }
            this.g = logicComponent;
        }
        return this.g;
    }

    @Override // X.InterfaceC696020RBt
    public final void LJZ(Integer num, JSONObject jsonObject) {
        Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
    }

    public C0RBW(ObjectContainer diContainer, AbstractC2274651Dts parentScene) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        this.a = diContainer;
        this.b = this;
        this.c = C680170QfM.LIZIZ(diContainer, InterfaceC688630Qt0.class);
        this.d = new RecordAIGCSyncEffectComponent(diContainer, parentScene, this);
        this.e = new UnifyRecordAIGCSyncEffectComponent(diContainer, parentScene, this);
        this.f = new UnifyRecordAIGCEffectComponent(this, diContainer, parentScene);
        C680170QfM.LIZ(diContainer, ShortVideoContext.class);
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 1170));
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0047  */
    /* JADX WARN: Type inference failed for: r0v0, types: [X.0RBX, com.bytedance.als.LogicComponent] */
    @Override // X.C0RBX
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Fz0(boolean r4, X.C700330RSi r5) {
        /*
            r3 = this;
            if (r4 == 0) goto L3f
            X.0Qt0 r0 = r3.s0()
            r2 = 0
            if (r0 == 0) goto L6b
            com.ss.android.ugc.effectmanager.effect.model.Effect r1 = r0.getCurrentEffect()
        Ld:
            boolean r0 = X.C0RQX.LJJJ(r1)
            if (r0 == 0) goto L5f
            com.ss.android.ugc.gamora.recorder.aigc.UnifyRecordAIGCSyncEffectComponent r0 = r3.e
        L15:
            r3.g = r0
            X.0Qt0 r0 = r3.s0()
            r1 = 1
            if (r0 == 0) goto L47
            com.ss.android.ugc.effectmanager.effect.model.Effect r0 = r0.getCurrentEffect()
            if (r0 == 0) goto L47
            boolean r0 = X.C418540GMn.LJJJJIZL(r0)
            if (r0 != r1) goto L47
            X.0Qt0 r0 = r3.s0()
            if (r0 == 0) goto L34
            com.ss.android.ugc.effectmanager.effect.model.Effect r2 = r0.getCurrentEffect()
        L34:
            boolean r0 = X.C0RQX.LJJJ(r2)
            if (r0 == 0) goto L47
            com.ss.android.ugc.gamora.recorder.aigc.UnifyRecordAIGCSyncEffectComponent r0 = r3.e
            r0.I0()
        L3f:
            com.bytedance.als.LogicComponent r0 = r3.g
            if (r0 == 0) goto L46
            r0.Fz0(r4, r5)
        L46:
            return
        L47:
            X.0Qt0 r0 = r3.s0()
            if (r0 == 0) goto L3f
            com.ss.android.ugc.effectmanager.effect.model.Effect r0 = r0.getCurrentEffect()
            if (r0 == 0) goto L3f
            boolean r0 = X.C418540GMn.LJJJJIZL(r0)
            if (r0 != r1) goto L3f
            com.ss.android.ugc.gamora.recorder.aigc.UnifyRecordAIGCEffectComponent r0 = r3.f
            r0.F0()
            goto L3f
        L5f:
            boolean r0 = X.C0RQX.LJJIII(r1)
            if (r0 == 0) goto L68
            com.ss.android.ugc.gamora.recorder.aigc.UnifyRecordAIGCEffectComponent r0 = r3.f
            goto L15
        L68:
            com.ss.android.ugc.gamora.recorder.aigc.RecordAIGCSyncEffectComponent r0 = r3.d
            goto L15
        L6b:
            r1 = r2
            goto Ld
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0RBW.Fz0(boolean, X.0RSi):void");
    }

    @Override // X.C0RBX
    public final void vm(String str, List list, boolean z) {
        C0RBX c0rbxYL = YL("");
        if (c0rbxYL != null) {
            c0rbxYL.vm(str, list, z);
        }
    }

    @Override // X.C0RBX
    public final boolean HX0(String type, String scene, boolean z) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(scene, "scene");
        C0RBX c0rbxYL = YL("");
        if (c0rbxYL != null) {
            return c0rbxYL.HX0(type, scene, z);
        }
        return false;
    }

    @Override // X.C0RBX
    public final void oO(String scene, String str, boolean z) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        C0RBX c0rbxYL = YL("");
        if (c0rbxYL != null) {
            c0rbxYL.oO(scene, str, z);
        }
    }
}
