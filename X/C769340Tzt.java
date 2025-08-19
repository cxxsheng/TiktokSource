package X;

import Y.AObjectS288S0100000_18;
import android.util.TypedValue;
import com.GlobalProxyLancet;
import com.bytedance.als.LogicComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.sticker.delegate.IEditPageEventsDelegate;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.aweme.tools.infini.gestures.InfiniGesturesApi;
import com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerAdaptApi;
import com.ss.android.ugc.tools.sticker.ab.StickerHelpBoxBtnOpt;
import com.ss.android.ugc.tools.sticker.manager.BaseSticker;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.reflect.KProperty;

/* renamed from: X.0Tzt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C769340Tzt extends LogicComponent<InterfaceC729060Sc1> implements InterfaceC729060Sc1, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] l;
    public final ObjectContainer a;
    public final Function1<InterfaceC741680SwN, C767190TwQ> b;
    public final C680150QfK c;
    public final C680150QfK d;
    public final C680160QfL e;
    public final C680160QfL f;
    public final C680160QfL g;
    public final C680160QfL h;
    public C2312821FYf i;
    public InterfaceC734450Ski j;
    public InterfaceC733950Sju k;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    public final CreationData getCreationData() {
        return (CreationData) this.c.getValue(this, l[0]);
    }

    public final InfiniWindowsPreviewApi ik() {
        return (InfiniWindowsPreviewApi) this.d.getValue(this, l[1]);
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        ik().az0().observe(this, new AObjectS288S0100000_18(this, 46));
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C769340Tzt.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C769340Tzt.class, "windowsPreviewApi", "getWindowsPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(C769340Tzt.class, "diffService", "getDiffService()Lcom/ss/android/ugc/aweme/port/in/edit/InfiniDataDiffService;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(C769340Tzt.class, "editStickerAdaptApi", "getEditStickerAdaptApi()Lcom/ss/android/ugc/gamora/editor/v2/sticker/core/EditStickerAdaptApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(C769340Tzt.class, "gestureApi", "getGestureApi()Lcom/ss/android/ugc/aweme/tools/infini/gestures/InfiniGesturesApi;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(C769340Tzt.class, "adapterApi", "getAdapterApi()Lcom/ss/android/ugc/aweme/tools/infini/cover/CoverAdapterApi;", 0);
        Reflection.property1(propertyReference1Impl6);
        l = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6};
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        InterfaceC733950Sju interfaceC733950Sju;
        EditStickerAdaptApi editStickerAdaptApi;
        IEditPageEventsDelegate iEditPageEventsDelegateJy;
        C0SPT gestureService;
        C2312821FYf c2312821FYf = this.i;
        if (c2312821FYf != null && (editStickerAdaptApi = (EditStickerAdaptApi) this.f.getValue(this, l[3])) != null && (iEditPageEventsDelegateJy = editStickerAdaptApi.jy()) != null && (gestureService = iEditPageEventsDelegateJy.getGestureService()) != null) {
            gestureService.LIZ(c2312821FYf);
        }
        InterfaceC734450Ski interfaceC734450Ski = this.j;
        if (interfaceC734450Ski != null && (interfaceC733950Sju = this.k) != null) {
            interfaceC733950Sju.LJJJJI(interfaceC734450Ski);
        }
        if (!StickerHelpBoxBtnOpt.LIZ()) {
            BaseSticker.I = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, BaseSticker.H, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        }
        super.onDestroy();
    }

    public C769340Tzt(Function1 createParams, ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(createParams, "createParams");
        this.a = diContainer;
        this.b = createParams;
        this.c = C680170QfM.LIZ(diContainer, CreationData.class);
        this.d = C680170QfM.LIZ(diContainer, InfiniWindowsPreviewApi.class);
        this.e = C680170QfM.LIZIZ(diContainer, C0SG4.class);
        this.f = C680170QfM.LIZIZ(diContainer, EditStickerAdaptApi.class);
        this.g = C680170QfM.LIZIZ(diContainer, InfiniGesturesApi.class);
        this.h = C680170QfM.LIZIZ(diContainer, InterfaceC769370Tzw.class);
    }
}
