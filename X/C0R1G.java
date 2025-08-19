package X;

import androidx.fragment.app.FragmentActivity;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.sticker.AsyncAIEffectUtils;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0R1G, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0R1G implements InterfaceC2384731IGu, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] e;
    public final ObjectContainer a;
    public final C680150QfK b;
    public final C680150QfK c;
    public final C680160QfL d;

    @Override // X.InterfaceC2384731IGu
    public final void LIZ(int i) {
    }

    @Override // X.InterfaceC2384731IGu
    public final /* synthetic */ void LIZIZ() {
    }

    @Override // X.InterfaceC2384731IGu
    public final void LIZJ() {
    }

    @Override // X.InterfaceC2384731IGu
    public final void LIZLLL() {
    }

    @Override // X.InterfaceC2384731IGu
    public final void LJ() {
    }

    @Override // X.InterfaceC2384731IGu
    public final void LJFF(float f) {
    }

    @Override // X.InterfaceC2384731IGu
    public final void LJI(boolean z) {
    }

    @Override // X.InterfaceC2384731IGu
    public final void LJIIIIZZ(int i) {
    }

    @Override // X.InterfaceC2384731IGu
    public final void shotScreen() {
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    public final FragmentActivity LJIIIZ() {
        return (FragmentActivity) this.d.getValue(this, e[2]);
    }

    @Override // X.InterfaceC2384731IGu
    public final void onRecordStart() {
        Object objLJII = this.a.LJII(null, InterfaceC419010GOi.class);
        Intrinsics.checkNotNullExpressionValue(objLJII, "this.get(ALSInternalLazy…ApiComponent::class.java)");
        C0RBW c0rbw = (C0RBW) ((InterfaceC419010GOi) objLJII).B41(C0RBW.class);
        if (c0rbw != null) {
            c0rbw.onRecordStart();
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C0R1G.class, "cameraApi", "getCameraApi()Lcom/bytedance/creativex/recorder/camera/api/CameraApiComponent;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C0R1G.class, "shortVideoContext", "getShortVideoContext()Lcom/ss/android/ugc/aweme/shortvideo/ShortVideoContext;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(C0R1G.class, "activity", "getActivity()Landroidx/fragment/app/FragmentActivity;", 0);
        Reflection.property1(propertyReference1Impl3);
        e = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
    }

    public C0R1G(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZ(diContainer, InterfaceC687550QrG.class);
        this.c = C680170QfM.LIZ(diContainer, ShortVideoContext.class);
        this.d = C680170QfM.LIZIZ(diContainer, FragmentActivity.class);
    }

    @Override // X.InterfaceC2384731IGu
    public final boolean LJII(int i) {
        Effect currentEffect;
        if (LJIIIZ() != null) {
            Object objLJII = this.a.LJII(null, InterfaceC419010GOi.class);
            Intrinsics.checkNotNullExpressionValue(objLJII, "this.get(ALSInternalLazy…ApiComponent::class.java)");
            InterfaceC688630Qt0 interfaceC688630Qt0 = (InterfaceC688630Qt0) ((InterfaceC419010GOi) objLJII).B41(InterfaceC688630Qt0.class);
            AsyncAIEffectUtils asyncAIEffectUtils = AsyncAIEffectUtils.LIZ;
            if (interfaceC688630Qt0 != null) {
                currentEffect = interfaceC688630Qt0.getCurrentEffect();
            } else {
                currentEffect = null;
            }
            FragmentActivity fragmentActivityLJIIIZ = LJIIIZ();
            C680150QfK c680150QfK = this.c;
            KProperty<?>[] kPropertyArr = e;
            int iLIZ = AsyncAIEffectUtils.LIZ.LIZ(currentEffect, fragmentActivityLJIIIZ, (ShortVideoContext) c680150QfK.getValue(this, kPropertyArr[1]), (InterfaceC687550QrG) this.b.getValue(this, kPropertyArr[0]), false, true);
            if (iLIZ != -1) {
                if (iLIZ == 1 && i == 0) {
                    if (AsyncAIEffectUtils.LJFF((ShortVideoContext) this.c.getValue(this, kPropertyArr[1]))) {
                        AsyncAIEffectUtils.LJI(LJIIIZ(), "该特效不支持合拍");
                    } else {
                        if (AsyncAIEffectUtils.LJIIIIZZ == 0) {
                            FragmentActivity fragmentActivityLJIIIZ2 = LJIIIZ();
                            asyncAIEffectUtils.getClass();
                            AsyncAIEffectUtils.LJI(fragmentActivityLJIIIZ2, "已有效果生成中，生成后通知你");
                            return true;
                        }
                        AsyncAIEffectUtils.LJI(LJIIIZ(), "已有任务上传中，请稍后再试");
                        return true;
                    }
                }
                return true;
            }
        }
        Object objLJII2 = this.a.LJII(null, InterfaceC419010GOi.class);
        Intrinsics.checkNotNullExpressionValue(objLJII2, "this.get(ALSInternalLazy…ApiComponent::class.java)");
        C0RBW c0rbw = (C0RBW) ((InterfaceC419010GOi) objLJII2).B41(C0RBW.class);
        if (i != 0 || c0rbw == null || (!c0rbw.Pn(null) && !c0rbw.p10(null))) {
            return false;
        }
        return true;
    }
}
