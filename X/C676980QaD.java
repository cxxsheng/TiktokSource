package X;

import android.content.ComponentCallbacks2;
import android.content.Intent;
import com.bytedance.als.LogicComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.composer.ICallbackService;
import com.ss.android.ugc.aweme.services.composer.camera.CameraCallback;
import com.ss.android.ugc.aweme.services.composer.common.BizDataCompat;
import com.ss.android.ugc.aweme.services.composer.common.Callback;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.ugc.aweme.creation.BizData;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0QaD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C676980QaD extends LogicComponent<InterfaceC688520Qsp> implements InterfaceC688520Qsp, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] e;
    public final ObjectContainer a;
    public final C676980QaD b;
    public final C680160QfL c;
    public final C680150QfK d;

    @Override // X.InterfaceC429660GmH
    public final void LLIIII() {
    }

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.b;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC429660GmH
    public final AbstractC694000R3z getPriority() {
        return C693990R3y.LIZIZ;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C676980QaD.class, "registerApi", "getRegisterApi()Lcom/ss/android/ugc/aweme/shortvideo/ui/ActivityCallbackRegisterApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C676980QaD.class, "shortVideoContext", "getShortVideoContext()Lcom/ss/android/ugc/aweme/shortvideo/ShortVideoContext;", 0);
        Reflection.property1(propertyReference1Impl2);
        e = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        C0GX3 c0gx3;
        super.onCreate();
        InterfaceC688480Qsl interfaceC688480Qsl = (InterfaceC688480Qsl) this.c.getValue(this, e[0]);
        if (interfaceC688480Qsl != null) {
            interfaceC688480Qsl.lI().LIZIZ(this);
            return;
        }
        ComponentCallbacks2 componentCallbacks2LJ = C2274291DtI.LJ(this);
        if (!(componentCallbacks2LJ instanceof C0GX3) || (c0gx3 = (C0GX3) componentCallbacks2LJ) == null) {
            return;
        }
        c0gx3.LLIIZ(this);
    }

    public C676980QaD(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = this;
        this.c = C680170QfM.LIZIZ(diContainer, InterfaceC688480Qsl.class);
        this.d = C680170QfM.LIZ(diContainer, ShortVideoContext.class);
    }

    @Override // X.InterfaceC429680GmJ
    public final boolean onActivityResult(int i, int i2, Intent intent) {
        CameraCallback cameraCallback;
        List<Pair<Integer, Integer>> listEditRequestResultCodeForCloseRecord;
        Integer num;
        BizDataCompat bizDataCompat;
        Creation creation = ((ShortVideoContext) this.d.getValue(this, e[1])).U6;
        if (creation != null) {
            String callbackBusinessId = null;
            ICallbackService iCallbackServiceCallbackService = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).composerService().callbackService();
            BizData bizData = creation.getBizData();
            if ((bizData instanceof BizDataCompat) && (bizDataCompat = (BizDataCompat) bizData) != null) {
                callbackBusinessId = bizDataCompat.getCallbackBusinessId();
            }
            Callback callback = iCallbackServiceCallbackService.getCallback(callbackBusinessId);
            if (callback != null) {
                cameraCallback = callback.getCameraCallback();
            } else if (creation.getCallback() != null) {
                Callback callback2 = creation.getCallback();
                Intrinsics.checkNotNull(callback2);
                cameraCallback = callback2.getCameraCallback();
            } else {
                return false;
            }
            if (cameraCallback != null && (listEditRequestResultCodeForCloseRecord = cameraCallback.editRequestResultCodeForCloseRecord()) != null) {
                Iterator<T> it = listEditRequestResultCodeForCloseRecord.iterator();
                while (it.hasNext()) {
                    Pair pair = (Pair) it.next();
                    if (cameraCallback.isCloseActivityAfterEdit() && cameraCallback.editRequestResultCodeForCloseRecord() != null && i == ((Number) pair.getFirst()).intValue() && (((num = (Integer) pair.getSecond()) != null && i2 == num.intValue()) || pair.getSecond() == null)) {
                        C2268221DjV.LIZ().LJJLJLI().finishVideoRecordNewActivityCompat(C2274291DtI.LJ(this));
                    }
                }
                return false;
            }
            return false;
        }
        return false;
    }
}
