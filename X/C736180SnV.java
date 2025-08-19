package X;

import Y.AObjectS155S0100000_17;
import android.util.TypedValue;
import android.view.ViewGroup;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.adaptation.AVScreenAdaptPresenter;
import com.ss.android.ugc.aweme.sticker.delegate.IPreviewApiDelegate;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.model.PreviewRenderInfo;
import kotlin.Deprecated;
import kotlin.Pair;
import kotlin.ReplaceWith;
import kotlin.Triple;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.reflect.KProperty;

/* renamed from: X.0SnV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C736180SnV implements IPreviewApiDelegate, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] d;
    public final ObjectContainer a;
    public final C680160QfL b;
    public final C680150QfK c;

    @Override // com.ss.android.ugc.aweme.sticker.delegate.IPreviewApiDelegate
    public final boolean Ad(String str) {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.sticker.delegate.IPreviewApiDelegate
    public final InterfaceC736130SnQ Bd() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.sticker.delegate.IPreviewApiDelegate
    public final boolean Cd(String str) {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.sticker.delegate.IPreviewApiDelegate
    public final int Fd() {
        return 1;
    }

    @Override // com.ss.android.ugc.aweme.sticker.delegate.IPreviewApiDelegate
    public final void Gd(LifecycleOwner owner, AObjectS155S0100000_17 observer) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(observer, "observer");
    }

    @Override // com.ss.android.ugc.aweme.sticker.delegate.IPreviewApiDelegate
    public final void Hd(String uuid) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
    }

    @Override // com.ss.android.ugc.aweme.sticker.delegate.IPreviewApiDelegate
    public final void Id(LifecycleOwner owner, AObjectS155S0100000_17 observer) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(observer, "observer");
    }

    @Override // com.ss.android.ugc.aweme.sticker.delegate.IPreviewApiDelegate
    public final C736460Snx Jd(IPreviewApiDelegate.WindowSizeStrategy strategy) {
        Intrinsics.checkNotNullParameter(strategy, "strategy");
        return null;
    }

    @Override // com.ss.android.ugc.aweme.sticker.delegate.IPreviewApiDelegate
    public final void Kd(IPreviewApiDelegate.GestureStatus status) {
        Intrinsics.checkNotNullParameter(status, "status");
    }

    @Override // com.ss.android.ugc.aweme.sticker.delegate.IPreviewApiDelegate
    public final C736460Snx LIZ() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.sticker.delegate.IPreviewApiDelegate
    public final C736460Snx LJ() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.sticker.delegate.IPreviewApiDelegate
    public final void Ld(int i, int i2, int i3, int i4, int i5) {
    }

    @Override // com.ss.android.ugc.aweme.sticker.delegate.IPreviewApiDelegate
    public final Integer Md(String str) {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.sticker.delegate.IPreviewApiDelegate
    public final boolean Nd() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.sticker.delegate.IPreviewApiDelegate
    public final Long Od(String str) {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.sticker.delegate.IPreviewApiDelegate
    public final C736420Snt Pd() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.sticker.delegate.IPreviewApiDelegate
    public final boolean Qd(String str) {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.sticker.delegate.IPreviewApiDelegate
    public final PreviewRenderInfo Rd(String packUuid) {
        Intrinsics.checkNotNullParameter(packUuid, "packUuid");
        return null;
    }

    @Override // com.ss.android.ugc.aweme.sticker.delegate.IPreviewApiDelegate
    public final void Sd(boolean z, int i, boolean z2, boolean z3, boolean z4, int i2, int i3, int i4, int i5, int i6, boolean z5) {
    }

    @Override // com.ss.android.ugc.aweme.sticker.delegate.IPreviewApiDelegate
    public final LiveData Td(String str) {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.sticker.delegate.IPreviewApiDelegate
    public final void Vd(boolean z) {
    }

    @Override // com.ss.android.ugc.aweme.sticker.delegate.IPreviewApiDelegate
    public final boolean Wd() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.sticker.delegate.IPreviewApiDelegate
    public final Pair<Integer, Integer> Xd() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.sticker.delegate.IPreviewApiDelegate
    public final void Yd(LifecycleOwner owner, AObjectS155S0100000_17 observer) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(observer, "observer");
    }

    @Override // com.ss.android.ugc.aweme.sticker.delegate.IPreviewApiDelegate
    public final int getDuration() {
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.sticker.delegate.IPreviewApiDelegate
    @Deprecated(message = "请不要使用这个接口，在infini环境下一定返回空，只是为了兼容cx导致增加了这个接口", replaceWith = @ReplaceWith(expression = "IStickerASVEEditorDelegate", imports = {}))
    public final C0S1H getEditor() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.sticker.delegate.IPreviewApiDelegate
    public final int getPlayProgress() {
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.sticker.delegate.IPreviewApiDelegate
    public final boolean isPlaying() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.sticker.delegate.IPreviewApiDelegate
    public final void t3(boolean z) {
    }

    @Override // com.ss.android.ugc.aweme.sticker.delegate.IPreviewApiDelegate
    public final void xd(String str, boolean z, boolean z2) {
    }

    @Override // com.ss.android.ugc.aweme.sticker.delegate.IPreviewApiDelegate
    public final boolean yd(String str) {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.sticker.delegate.IPreviewApiDelegate
    public final void zd(int i, int i2, int i3, int i4, int i5, boolean z) {
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // com.ss.android.ugc.aweme.sticker.delegate.IPreviewApiDelegate
    public final Pair<Integer, Integer> Dd() {
        ViewGroup.MarginLayoutParams marginLayoutParamsLJIIJJI = AVScreenAdaptPresenter.LIZ.LJIIJJI(9, 16, null, null, true);
        return new Pair<>(Integer.valueOf(marginLayoutParamsLJIIJJI.width), Integer.valueOf(marginLayoutParamsLJIIJJI.height));
    }

    @Override // com.ss.android.ugc.aweme.sticker.delegate.IPreviewApiDelegate
    public final int Ud() {
        return MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 243, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C736180SnV.class, "recordControlProgressRootApi", "getRecordControlProgressRootApi()Lcom/ss/android/ugc/gamora/recorder/progress/root/RecordControlProgressRootApiComponent;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C736180SnV.class, "cameraApiComponent", "getCameraApiComponent()Lcom/bytedance/creativex/recorder/camera/api/CameraApiComponent;", 0);
        Reflection.property1(propertyReference1Impl2);
        d = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    @Override // com.ss.android.ugc.aweme.sticker.delegate.IPreviewApiDelegate
    public final Triple<Integer, Integer, int[]> getPreviewInfo() {
        AVScreenAdaptPresenter aVScreenAdaptPresenter = AVScreenAdaptPresenter.LIZ;
        ViewGroup.MarginLayoutParams marginLayoutParamsLJIIJJI = aVScreenAdaptPresenter.LJIIJJI(9, 16, null, null, true);
        return new Triple<>(Integer.valueOf(marginLayoutParamsLJIIJJI.width), Integer.valueOf(marginLayoutParamsLJIIJJI.height), new int[]{marginLayoutParamsLJIIJJI.leftMargin, aVScreenAdaptPresenter.LIZLLL()});
    }

    @Override // com.ss.android.ugc.aweme.sticker.delegate.IPreviewApiDelegate
    public final C736190SnW Ed() {
        AVScreenAdaptPresenter aVScreenAdaptPresenter = AVScreenAdaptPresenter.LIZ;
        int iLIZ = aVScreenAdaptPresenter.LIZ();
        int iLJIIIZ = C706770RhA.LJIIIZ(C2268221DjV.LIZIZ());
        Triple<Integer, Integer, int[]> previewInfo = getPreviewInfo();
        int iPx2dip = UIUtils.px2dip(C2268221DjV.LIZIZ(), (iLJIIIZ - previewInfo.getFirst().intValue()) / 2.0f);
        if (iPx2dip < 0) {
            iPx2dip = 0;
        }
        if (iLJIIIZ > previewInfo.getFirst().intValue() && aVScreenAdaptPresenter.LJIIIZ() != 0) {
            iLJIIIZ = previewInfo.getFirst().intValue();
        }
        return new C736190SnW(iLJIIIZ, iLIZ, iPx2dip, previewInfo.getThird());
    }

    public C736180SnV(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZIZ(diContainer, InterfaceC690730QwO.class);
        this.c = C680170QfM.LIZ(diContainer, InterfaceC687550QrG.class);
    }

    @Override // com.ss.android.ugc.aweme.sticker.delegate.IPreviewApiDelegate
    public final void tc(boolean z, boolean z2, boolean z3) {
        if (z) {
            C680150QfK c680150QfK = this.c;
            KProperty<?>[] kPropertyArr = d;
            ((C0R1H) c680150QfK.getValue(this, kPropertyArr[1])).gR(new C704130Rcu(true, false, false));
            InterfaceC690730QwO interfaceC690730QwO = (InterfaceC690730QwO) this.b.getValue(this, kPropertyArr[0]);
            if (interfaceC690730QwO != null) {
                interfaceC690730QwO.Qb(true);
                return;
            }
            return;
        }
        C680150QfK c680150QfK2 = this.c;
        KProperty<?>[] kPropertyArr2 = d;
        ((C0R1H) c680150QfK2.getValue(this, kPropertyArr2[1])).gR(new C704130Rcu(false, false, false));
        InterfaceC690730QwO interfaceC690730QwO2 = (InterfaceC690730QwO) this.b.getValue(this, kPropertyArr2[0]);
        if (interfaceC690730QwO2 == null) {
            return;
        }
        interfaceC690730QwO2.Qb(false);
    }
}
