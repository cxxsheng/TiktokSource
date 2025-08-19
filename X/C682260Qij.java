package X;

import com.bytedance.als.LogicComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0Qij, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C682260Qij extends LogicComponent<InterfaceC682880Qjj> implements InterfaceC682880Qjj, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] a;

    @Override // com.bytedance.als.LogicComponent
    public final /* bridge */ /* synthetic */ InterfaceC383470Ety getApiComponent() {
        return null;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return null;
    }

    @Override // X.InterfaceC682880Qjj
    public final void jM0() {
    }

    @Override // X.InterfaceC682880Qjj
    public final boolean Vj() {
        KProperty<Object>[] kPropertyArr = a;
        throw null;
    }

    @Override // X.InterfaceC682880Qjj
    public final void Wv0() {
        throw null;
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        throw null;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C682260Qij.class, "recordUIApiComponent", "getRecordUIApiComponent()Lcom/ss/android/ugc/aweme/shortvideo/component/RecordUIApiComponent;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C682260Qij.class, "gestureApiComponent", "getGestureApiComponent()Lcom/bytedance/creativex/recorder/gesture/api/GestureApiComponent;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(C682260Qij.class, "stickerRootApi", "getStickerRootApi()Lcom/ss/android/ugc/aweme/sticker/root/StickerRootApiComponent;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(C682260Qij.class, "bottomTabRootApi", "getBottomTabRootApi()Lcom/ss/android/ugc/gamora/recorder/bottom/root/RecordBottomRootApiComponent;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(C682260Qij.class, "shootModeManageApi", "getShootModeManageApi()Lcom/ss/android/ugc/aweme/shortvideo/shootmode/ShootModeManageApi;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(C682260Qij.class, "recordControlApi", "getRecordControlApi()Lcom/bytedance/creativex/recorder/camera/api/RecordControlApi;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(C682260Qij.class, "shortVideoContext", "getShortVideoContext()Lcom/ss/android/ugc/aweme/shortvideo/ShortVideoContext;", 0);
        Reflection.property1(propertyReference1Impl7);
        a = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7};
    }
}
