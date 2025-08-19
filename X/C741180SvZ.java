package X;

import android.view.MotionEvent;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.als.LogicComponent;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.property.EnableVideoTemplateProceedEditOfOneClickFilmFix3250;
import com.ss.android.ugc.aweme.setting.CoverFusionExperiment;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackDataReviewerExtKt;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniSurfaceCompanionView;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindow;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsDealerView;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.aweme.tools.infini.gestures.InfiniGesturesApi;
import com.ss.android.ugc.aweme.tools.infini.sticker.runtime.InfoStickerTouchLayer;
import com.ss.android.ugc.aweme.tools.infini.sticker.runtime.Type;
import com.ss.android.ugc.aweme.tools.infini.sticker.utils.StickerDragPerfHelper;
import com.ss.android.ugc.aweme.tools.infini.sticker.utils.StickerDragPerfSetting;
import com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerAdaptApi;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import com.ss.android.ugc.tools.sticker.manager.BaseSticker;
import com.ss.android.ugc.tools.sticker.text.v2.TextStickerV2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0SvZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C741180SvZ extends LogicComponent<InfiniGesturesApi> implements InfiniGesturesApi, InterfaceC680210QfQ, C0SKJ, InterfaceC1882870yzK {
    public static final /* synthetic */ KProperty<Object>[] q;
    public final ObjectContainer a;
    public final C680160QfL b;
    public final C680160QfL c;
    public final C680160QfL d;
    public final String e;
    public List<InfiniWindow> f;
    public InfiniWindowsDealerView g;
    public final C741190Sva h;
    public InterfaceC741240Svf i;
    public InterfaceC741270Svi j;
    public InterfaceC741250Svg k;
    public InterfaceC741230Sve l;

    /* renamed from: m, reason: collision with root package name */
    public InterfaceC741230Sve f2255m;
    public InterfaceC732640Shn n;
    public InterfaceC732640Shn o;
    public final CopyOnWriteArraySet<C741260Svh> p;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return this.e;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C741180SvZ.class, "editStickerAdaptApi", "getEditStickerAdaptApi()Lcom/ss/android/ugc/gamora/editor/v2/sticker/core/EditStickerAdaptApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C741180SvZ.class, "previewApi", "getPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(C741180SvZ.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl3);
        q = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.gestures.InfiniGesturesApi
    public final void Bn0(InterfaceC741230Sve interfaceC741230Sve) {
        this.f2255m = interfaceC741230Sve;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.gestures.InfiniGesturesApi
    public final void mk0(C736160SnT c736160SnT) {
        this.j = c736160SnT;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.gestures.InfiniGesturesApi
    public final void pK(C0GLS c0gls) {
        this.o = c0gls;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.gestures.InfiniGesturesApi
    public final void QE0(InterfaceC741230Sve listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.l = listener;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.gestures.InfiniGesturesApi
    public final void Z30(C762940TpZ listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.k = listener;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.gestures.InfiniGesturesApi
    public final void hK(InterfaceC732640Shn listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.n = listener;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.gestures.InfiniGesturesApi
    public final void ht0(C732420ShR listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.i = listener;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.gestures.InfiniGesturesApi
    public final void NG(C741260Svh gesture) {
        Intrinsics.checkNotNullParameter(gesture, "gesture");
        this.p.add(gesture);
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.gestures.InfiniGesturesApi
    public final void wd1(C741260Svh gesture) {
        Intrinsics.checkNotNullParameter(gesture, "gesture");
        this.p.remove(gesture);
    }

    /* JADX WARN: Type inference failed for: r0v8, types: [X.0Sva] */
    public C741180SvZ(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZIZ(diContainer, EditStickerAdaptApi.class);
        this.c = C680170QfM.LIZIZ(diContainer, InfiniWindowsPreviewApi.class);
        this.d = C680170QfM.LIZIZ(diContainer, CreationData.class);
        this.e = "InfiniGesturesComponent";
        this.h = new InterfaceC741200Svb() { // from class: X.0Sva
            @Override // X.InterfaceC741200Svb
            public final void LIZ(InterfaceC741680SwN pack) {
                Intrinsics.checkNotNullParameter(pack, "pack");
                InterfaceC741240Svf interfaceC741240Svf = this.LIZ.i;
                if (interfaceC741240Svf != null) {
                    interfaceC741240Svf.LIZ(pack);
                }
            }

            @Override // X.InterfaceC741200Svb
            public final boolean LIZLLL(InterfaceC741680SwN pack) {
                Intrinsics.checkNotNullParameter(pack, "pack");
                if (this.LIZ.f2255m != null) {
                    return true;
                }
                return false;
            }

            @Override // X.InterfaceC741200Svb
            public final void LJIIIZ(InterfaceC741680SwN pack) {
                Intrinsics.checkNotNullParameter(pack, "pack");
                this.LIZ.getClass();
            }

            @Override // X.InterfaceC741200Svb
            public final boolean LJI(C741210Svc event) {
                Intrinsics.checkNotNullParameter(event, "event");
                Iterator<C741260Svh> it = this.LIZ.p.iterator();
                while (it.hasNext()) {
                    if (it.next().LIZ(event)) {
                        return true;
                    }
                }
                return false;
            }

            @Override // X.InterfaceC741200Svb
            public final boolean LJ(InfoStickerTouchLayer layer, C741210Svc event) {
                Intrinsics.checkNotNullParameter(layer, "layer");
                Intrinsics.checkNotNullParameter(event, "event");
                boolean z = false;
                if (event.LIZIZ == 0) {
                    Iterator<C741260Svh> it = this.LIZ.p.iterator();
                    boolean z2 = false;
                    while (it.hasNext()) {
                        C741260Svh next = it.next();
                        next.LIZIZ = false;
                        Intrinsics.checkNotNull(next);
                        if (!next.LIZIZ(LJIIL(event, layer, next))) {
                            next.LIZIZ = true;
                        } else {
                            z2 = true;
                        }
                    }
                    return z2;
                }
                Iterator<C741260Svh> it2 = this.LIZ.p.iterator();
                while (it2.hasNext()) {
                    it2.next();
                }
                CopyOnWriteArraySet<C741260Svh> copyOnWriteArraySet = this.LIZ.p;
                ArrayList arrayList = new ArrayList();
                Iterator<C741260Svh> it3 = copyOnWriteArraySet.iterator();
                while (it3.hasNext()) {
                    C741260Svh next2 = it3.next();
                    if (!next2.LIZIZ) {
                        arrayList.add(next2);
                    }
                }
                Iterator it4 = arrayList.iterator();
                while (it4.hasNext()) {
                    C741260Svh c741260Svh = (C741260Svh) it4.next();
                    Intrinsics.checkNotNull(c741260Svh);
                    if (!c741260Svh.LIZIZ(LJIIL(event, layer, c741260Svh))) {
                        c741260Svh.LIZIZ = true;
                    } else {
                        z = true;
                    }
                }
                return z;
            }

            public static final C741210Svc LJIIL(C741210Svc c741210Svc, InfoStickerTouchLayer infoStickerTouchLayer, C741260Svh c741260Svh) {
                if (c741260Svh.LIZ != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(infoStickerTouchLayer, new int[2]);
                    View view = c741260Svh.LIZ;
                    Intrinsics.checkNotNull(view);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, new int[2]);
                    View view2 = c741260Svh.LIZ;
                    Intrinsics.checkNotNull(view2);
                    return C741210Svc.LIZ(c741210Svc, view2, c741210Svc.LIZJ - (r5[0] - r6[0]), c741210Svc.LIZLLL - (r5[1] - r6[1]), 50);
                }
                return C741210Svc.LIZ(c741210Svc, null, 0.0f, 0.0f, 63);
            }

            @Override // X.InterfaceC741200Svb
            public final void LJIIJ(InterfaceC741680SwN pack, C741170SvY target, MotionEvent ev) {
                InterfaceC741230Sve interfaceC741230Sve;
                InterfaceC741230Sve interfaceC741230Sve2;
                Intrinsics.checkNotNullParameter(pack, "pack");
                Intrinsics.checkNotNullParameter(target, "target");
                Intrinsics.checkNotNullParameter(ev, "ev");
                Type type = target.LIZ;
                if (type == Type.Sticker) {
                    Object obj = target.LIZIZ;
                    if (obj instanceof BaseSticker) {
                        InterfaceC741240Svf interfaceC741240Svf = this.LIZ.i;
                        if (interfaceC741240Svf != null) {
                            interfaceC741240Svf.LJI(pack, (BaseSticker) obj, ev.getRawX(), ev.getRawY());
                            return;
                        }
                        return;
                    }
                }
                if (type == Type.SHARE_TO_STORY) {
                    InterfaceC741250Svg interfaceC741250Svg = this.LIZ.k;
                    if (interfaceC741250Svg == null) {
                        return;
                    }
                    interfaceC741250Svg.LIZJ();
                    return;
                }
                if (type == Type.Canvas) {
                    if (InfiniPackDataReviewerExtKt.LJJLL(pack.getData()) || (interfaceC741230Sve2 = this.LIZ.l) == null) {
                        return;
                    }
                    interfaceC741230Sve2.N(pack, ev);
                    return;
                }
                if (type != Type.ADV_PREVIEW || (interfaceC741230Sve = this.LIZ.f2255m) == null) {
                    return;
                }
                interfaceC741230Sve.N(pack, ev);
            }

            @Override // X.InterfaceC741200Svb
            public final BaseSticker LIZIZ(InterfaceC741680SwN pack, int i, int i2, float f, float f2) {
                Intrinsics.checkNotNullParameter(pack, "pack");
                InterfaceC741240Svf interfaceC741240Svf = this.LIZ.i;
                if (interfaceC741240Svf != null) {
                    return interfaceC741240Svf.LIZIZ(pack, i, i2, f, f2);
                }
                return null;
            }

            @Override // X.InterfaceC741200Svb
            public final boolean LJIIJJI(InterfaceC741680SwN pack, int i, int i2, float f, float f2) {
                Intrinsics.checkNotNullParameter(pack, "pack");
                InterfaceC741270Svi interfaceC741270Svi = this.LIZ.j;
                if (interfaceC741270Svi != null) {
                    return interfaceC741270Svi.LIZIZ(pack, i, i2);
                }
                return false;
            }

            @Override // X.InterfaceC741200Svb
            public final void LJII(InterfaceC741680SwN pack, C741170SvY target, float f, float f2, MotionEvent ev) {
                InterfaceC741230Sve interfaceC741230Sve;
                InterfaceC741230Sve interfaceC741230Sve2;
                InterfaceC741230Sve interfaceC741230Sve3;
                InterfaceC741240Svf interfaceC741240Svf;
                Intrinsics.checkNotNullParameter(pack, "pack");
                Intrinsics.checkNotNullParameter(target, "target");
                Intrinsics.checkNotNullParameter(ev, "ev");
                Type type = target.LIZ;
                Type type2 = Type.Sticker;
                boolean z = false;
                if (type == type2) {
                    Object obj = target.LIZIZ;
                    if ((obj instanceof BaseSticker) && ((BaseSticker) obj).LJJLI() == 2) {
                        Object obj2 = target.LIZIZ;
                        if ((obj2 instanceof TextStickerV2) && ((TextStickerV2) obj2).LLIILII().LIZIZ.getMaxTBPadding() == -1000.0f) {
                            z = true;
                        }
                    }
                }
                if (C759160TjT.LIZLLL(Boolean.valueOf(z))) {
                    if (target.LIZ == type2) {
                        Object obj3 = target.LIZIZ;
                        if ((obj3 instanceof BaseSticker) && (interfaceC741240Svf = this.LIZ.i) != null) {
                            interfaceC741240Svf.LIZJ(pack, (BaseSticker) obj3, f, f2, ev.getRawX(), ev.getRawY());
                        }
                    }
                    if (!InfiniPackDataReviewerExtKt.LJJLL(pack.getData()) && (interfaceC741230Sve3 = this.LIZ.l) != null) {
                        interfaceC741230Sve3.LLIZ(pack, ev);
                        return;
                    }
                    return;
                }
                Type type3 = target.LIZ;
                if (type3 == type2) {
                    Object obj4 = target.LIZIZ;
                    if (obj4 instanceof BaseSticker) {
                        InterfaceC741240Svf interfaceC741240Svf2 = this.LIZ.i;
                        if (interfaceC741240Svf2 == null) {
                            return;
                        }
                        interfaceC741240Svf2.LIZJ(pack, (BaseSticker) obj4, f, f2, ev.getRawX(), ev.getRawY());
                        return;
                    }
                }
                if (type3 == Type.SHARE_TO_STORY) {
                    InterfaceC741250Svg interfaceC741250Svg = this.LIZ.k;
                    if (interfaceC741250Svg == null) {
                        return;
                    }
                    interfaceC741250Svg.LIZIZ();
                    return;
                }
                if (type3 == Type.Canvas) {
                    if (InfiniPackDataReviewerExtKt.LJJLL(pack.getData()) || (interfaceC741230Sve2 = this.LIZ.l) == null) {
                        return;
                    }
                    interfaceC741230Sve2.LLIZ(pack, ev);
                    return;
                }
                if (type3 != Type.ADV_PREVIEW || (interfaceC741230Sve = this.LIZ.f2255m) == null) {
                    return;
                }
                interfaceC741230Sve.LLIZ(pack, ev);
            }

            @Override // X.InterfaceC741200Svb
            public final boolean LJFF(InterfaceC741680SwN pack, int i, int i2, float f, float f2, int i3) {
                Boolean boolLIZLLL;
                Intrinsics.checkNotNullParameter(pack, "pack");
                InterfaceC741250Svg interfaceC741250Svg = this.LIZ.k;
                if (interfaceC741250Svg != null && (boolLIZLLL = interfaceC741250Svg.LIZLLL(pack, i2, f, f2, i3)) != null) {
                    return boolLIZLLL.booleanValue();
                }
                return false;
            }

            @Override // X.InterfaceC741200Svb
            public final void LJJIJIL(InterfaceC741680SwN pack, C741170SvY target, InfoStickerTouchLayer touchLayer, float f, float f2, float f3, float f4) {
                InterfaceC741270Svi interfaceC741270Svi;
                Intrinsics.checkNotNullParameter(pack, "pack");
                Intrinsics.checkNotNullParameter(target, "target");
                Intrinsics.checkNotNullParameter(touchLayer, "touchLayer");
                C741180SvZ c741180SvZ = this.LIZ;
                InterfaceC732640Shn interfaceC732640Shn = c741180SvZ.o;
                if (interfaceC732640Shn != null) {
                    interfaceC732640Shn.LIZ(touchLayer, f, f2, f3, f4);
                    return;
                }
                Type type = target.LIZ;
                if (type == Type.Sticker) {
                    Object obj = target.LIZIZ;
                    if (obj instanceof BaseSticker) {
                        InterfaceC741240Svf interfaceC741240Svf = c741180SvZ.i;
                        if (interfaceC741240Svf != null) {
                            interfaceC741240Svf.LIZLLL(pack, (BaseSticker) obj, touchLayer, f, f2, f3, f4);
                            return;
                        }
                        return;
                    }
                }
                if (type == Type.SHARE_TO_STORY) {
                    InterfaceC741250Svg interfaceC741250Svg = c741180SvZ.k;
                    if (interfaceC741250Svg != null && interfaceC741250Svg.LIZ(f3, f4)) {
                        InterfaceC741250Svg interfaceC741250Svg2 = this.LIZ.k;
                        if (interfaceC741250Svg2 == null) {
                            return;
                        }
                        interfaceC741250Svg2.LJFF(pack, f3, f4);
                        return;
                    }
                    InterfaceC732640Shn interfaceC732640Shn2 = this.LIZ.n;
                    if (interfaceC732640Shn2 == null) {
                        return;
                    }
                    interfaceC732640Shn2.LIZ(touchLayer, f, f2, f3, f4);
                    return;
                }
                if (type == Type.AI_TEXT_TO_IMAGE_REEDIT) {
                    return;
                }
                if (type == Type.ADV_PREVIEW) {
                    InterfaceC741230Sve interfaceC741230Sve = c741180SvZ.f2255m;
                    if (interfaceC741230Sve == null) {
                        return;
                    }
                    interfaceC741230Sve.LJJIJIL(pack, target, touchLayer, f, f2, f3, f4);
                    return;
                }
                if (type == Type.Other) {
                    InterfaceC732640Shn interfaceC732640Shn3 = c741180SvZ.n;
                    if (interfaceC732640Shn3 == null) {
                        return;
                    }
                    interfaceC732640Shn3.LIZ(touchLayer, f, f2, f3, f4);
                    return;
                }
                if (type != Type.NATIVE_TEXT_WITH_TEMPLATE_TEXT_AREA || (interfaceC741270Svi = c741180SvZ.j) == null) {
                    return;
                }
                interfaceC741270Svi.LIZ(pack);
            }

            @Override // X.InterfaceC741200Svb
            public final void LIZJ(InterfaceC741680SwN pack, C741170SvY target, InfoStickerTouchLayer touchLayer, float f, float f2, float f3, float f4, float f5, float f6, float f7, boolean z) {
                InterfaceC741230Sve interfaceC741230Sve;
                InterfaceC741230Sve interfaceC741230Sve2;
                InterfaceC741230Sve interfaceC741230Sve3;
                Intrinsics.checkNotNullParameter(pack, "pack");
                Intrinsics.checkNotNullParameter(target, "target");
                Intrinsics.checkNotNullParameter(touchLayer, "touchLayer");
                this.LIZ.getClass();
                Type type = target.LIZ;
                Type type2 = Type.Sticker;
                boolean z2 = false;
                if (type == type2) {
                    Object obj = target.LIZIZ;
                    if ((obj instanceof BaseSticker) && ((BaseSticker) obj).LJJLI() == 2) {
                        Object obj2 = target.LIZIZ;
                        if ((obj2 instanceof TextStickerV2) && ((TextStickerV2) obj2).LLIILII().LIZIZ.getMaxTBPadding() == -1000.0f) {
                            z2 = true;
                        }
                    }
                }
                if (C759160TjT.LIZLLL(Boolean.valueOf(z2)) && (!InfiniPackDataReviewerExtKt.LJJIJ(pack.getData()) || !EnableVideoTemplateProceedEditOfOneClickFilmFix3250.LIZ())) {
                    if (!InfiniPackDataReviewerExtKt.LJJLL(pack.getData()) && (interfaceC741230Sve3 = this.LIZ.l) != null) {
                        interfaceC741230Sve3.y(pack, touchLayer, f3, f4, f5, f6, f7, z);
                        return;
                    }
                    return;
                }
                Type type3 = target.LIZ;
                if (type3 == type2 && (target.LIZIZ instanceof BaseSticker)) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    InterfaceC741240Svf interfaceC741240Svf = this.LIZ.i;
                    if (interfaceC741240Svf != null) {
                        interfaceC741240Svf.LJFF(pack, (BaseSticker) target.LIZIZ, touchLayer, f, f2, f3, f4, f5, f6, f7, z);
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onTwoFingersAction ");
                    sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
                    StringBuilderCache.release(sb);
                    return;
                }
                if (type3 == Type.SHARE_TO_STORY) {
                    InterfaceC741250Svg interfaceC741250Svg = this.LIZ.k;
                    if (interfaceC741250Svg == null) {
                        return;
                    }
                    interfaceC741250Svg.LJI(pack, f3, f4, f5, f6);
                    return;
                }
                if (type3 == Type.Canvas) {
                    if (InfiniPackDataReviewerExtKt.LJJLL(pack.getData()) || (interfaceC741230Sve2 = this.LIZ.l) == null) {
                        return;
                    }
                    interfaceC741230Sve2.y(pack, touchLayer, f3, f4, f5, f6, f7, z);
                    return;
                }
                if (type3 != Type.ADV_PREVIEW || (interfaceC741230Sve = this.LIZ.f2255m) == null) {
                    return;
                }
                interfaceC741230Sve.y(pack, touchLayer, f3, f4, f5, f6, f7, z);
            }

            @Override // X.InterfaceC741200Svb
            public final void LJIIIIZZ(InterfaceC741680SwN pack, C741170SvY target, InfoStickerTouchLayer touchLayer, float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, boolean z) {
                InterfaceC741230Sve interfaceC741230Sve;
                InterfaceC741230Sve interfaceC741230Sve2;
                Intrinsics.checkNotNullParameter(pack, "pack");
                Intrinsics.checkNotNullParameter(target, "target");
                Intrinsics.checkNotNullParameter(touchLayer, "touchLayer");
                Type type = target.LIZ;
                if (type == Type.Sticker && (target.LIZIZ instanceof BaseSticker)) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    InterfaceC741240Svf interfaceC741240Svf = this.LIZ.i;
                    if (interfaceC741240Svf != null) {
                        interfaceC741240Svf.LJ(pack, (BaseSticker) target.LIZIZ, touchLayer, f, f2, f3, f4, f5, f6, f7, f8, f9, z);
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onSingleFingerAction ");
                    sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
                    StringBuilderCache.release(sb);
                    return;
                }
                if (type == Type.SHARE_TO_STORY) {
                    InterfaceC741250Svg interfaceC741250Svg = this.LIZ.k;
                    if (interfaceC741250Svg == null) {
                        return;
                    }
                    interfaceC741250Svg.LJ(pack, f5, f6);
                    return;
                }
                if (type == Type.Canvas) {
                    if (InfiniPackDataReviewerExtKt.LJJLL(pack.getData()) || (interfaceC741230Sve2 = this.LIZ.l) == null) {
                        return;
                    }
                    interfaceC741230Sve2.LLJJLIIIJLLLLLLLZ(pack, touchLayer, f, f2, f5, f6, z);
                    return;
                }
                if (type != Type.ADV_PREVIEW || (interfaceC741230Sve = this.LIZ.f2255m) == null) {
                    return;
                }
                interfaceC741230Sve.LLJJLIIIJLLLLLLLZ(pack, touchLayer, f, f2, f5, f6, z);
            }
        };
        this.p = new CopyOnWriteArraySet<>();
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.gestures.InfiniGesturesApi
    public final void Kv(InfiniGesturesApi.GesturesMode mode) {
        InfoStickerTouchLayer stickerTouchLayer;
        Intrinsics.checkNotNullParameter(mode, "mode");
        if (this.f == null) {
            return;
        }
        int i = C741220Svd.LIZ[mode.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        InfiniWindowsDealerView infiniWindowsDealerView = this.g;
                        if (infiniWindowsDealerView != null) {
                            infiniWindowsDealerView.setForbidDrag(true);
                        }
                    } else {
                        throw new NoWhenBranchMatchedException();
                    }
                } else {
                    InfiniWindowsDealerView infiniWindowsDealerView2 = this.g;
                    if (infiniWindowsDealerView2 != null) {
                        infiniWindowsDealerView2.setForbidDrag(false);
                    }
                }
            } else {
                InfiniWindowsDealerView infiniWindowsDealerView3 = this.g;
                if (infiniWindowsDealerView3 != null) {
                    infiniWindowsDealerView3.setForbidDrag(true);
                }
            }
        } else {
            InfiniWindowsDealerView infiniWindowsDealerView4 = this.g;
            if (infiniWindowsDealerView4 != null) {
                infiniWindowsDealerView4.setForbidDrag(false);
            }
        }
        List<InfiniWindow> list = this.f;
        Intrinsics.checkNotNull(list);
        Iterator<InfiniWindow> it = list.iterator();
        while (it.hasNext()) {
            InfiniSurfaceCompanionView infiniSurfaceCompanionView = it.next().f13228t;
            if (infiniSurfaceCompanionView != null && (stickerTouchLayer = infiniSurfaceCompanionView.getStickerTouchLayer()) != null) {
                stickerTouchLayer.setMode(mode);
            }
        }
    }

    @Override // X.C0SKJ
    public final void LJLJLLL(InfiniWindowsDealerView dealerView, List<InfiniWindow> windows) {
        InfiniSurfaceCompanionView infiniSurfaceCompanionView;
        InfoStickerTouchLayer stickerTouchLayer;
        InfoStickerTouchLayer stickerTouchLayer2;
        InfoStickerTouchLayer stickerTouchLayer3;
        Intrinsics.checkNotNullParameter(dealerView, "dealerView");
        Intrinsics.checkNotNullParameter(windows, "windows");
        this.f = windows;
        this.g = dealerView;
        Iterator it = ((ArrayList) windows).iterator();
        while (it.hasNext()) {
            InfiniWindow infiniWindow = (InfiniWindow) it.next();
            InfiniSurfaceCompanionView infiniSurfaceCompanionView2 = infiniWindow.f13228t;
            if (infiniSurfaceCompanionView2 != null && (stickerTouchLayer3 = infiniSurfaceCompanionView2.getStickerTouchLayer()) != null) {
                stickerTouchLayer3.setActionListener(this.h);
            }
            if (StickerDragPerfSetting.LIZ()) {
                C680160QfL c680160QfL = this.b;
                KProperty<?>[] kPropertyArr = q;
                if (c680160QfL.getValue(this, kPropertyArr[0]) != null && this.c.getValue(this, kPropertyArr[1]) != null && this.d.getValue(this, kPropertyArr[2]) != null) {
                    InfiniSurfaceCompanionView infiniSurfaceCompanionView3 = infiniWindow.f13228t;
                    if (infiniSurfaceCompanionView3 != null && (stickerTouchLayer2 = infiniSurfaceCompanionView3.getStickerTouchLayer()) != null) {
                        EditStickerAdaptApi editStickerAdaptApi = (EditStickerAdaptApi) this.b.getValue(this, kPropertyArr[0]);
                        Intrinsics.checkNotNull(editStickerAdaptApi);
                        InfiniWindowsPreviewApi infiniWindowsPreviewApi = (InfiniWindowsPreviewApi) this.c.getValue(this, kPropertyArr[1]);
                        Intrinsics.checkNotNull(infiniWindowsPreviewApi);
                        CreationData creationData = (CreationData) this.d.getValue(this, kPropertyArr[2]);
                        Intrinsics.checkNotNull(creationData);
                        stickerTouchLayer2.setDragPerfHelper(new StickerDragPerfHelper(editStickerAdaptApi, infiniWindowsPreviewApi, creationData));
                    }
                    if (CoverFusionExperiment.INSTANCE.coverEditEnable() && (infiniSurfaceCompanionView = infiniWindow.f13228t) != null && (stickerTouchLayer = infiniSurfaceCompanionView.getStickerTouchLayer()) != null) {
                        stickerTouchLayer.setCanvasGestureHelper(new C741280Svj((EditStickerAdaptApi) this.b.getValue(this, kPropertyArr[0])));
                    }
                }
            }
        }
    }
}
