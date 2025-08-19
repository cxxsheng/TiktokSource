package X;

import android.text.TextUtils;
import cn.everphoto.onekey.dicomponent.OneKeyComponents;
import com.bytedance.als.LogicComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.album.model.AvAlbumModel;
import com.ss.android.ugc.aweme.framework.services.dyext.AsyncService;
import com.ss.android.ugc.aweme.services.IExternalService;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0QQp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C674400QQp extends LogicComponent<InterfaceC681120Qgt> implements InterfaceC681120Qgt, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] d;
    public final ObjectContainer a;
    public final C674400QQp b;
    public final C680150QfK c;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.b;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C674400QQp.class, "avAlbumModel", "getAvAlbumModel()Lcom/ss/android/ugc/aweme/album/model/AvAlbumModel;", 0);
        Reflection.property1(propertyReference1Impl);
        d = new KProperty[]{propertyReference1Impl};
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        super.onDestroy();
        if (C674370QQm.LIZIZ) {
            if (C674370QQm.LIZIZ) {
                OneKeyComponents.LIZ().scheduler().cancelAll();
            } else {
                throw new RuntimeException("OneKeyTemplateClient have not bean initialized");
            }
        }
        if (TextUtils.equals(((AvAlbumModel) this.c.getValue(this, d[0])).c, "direct_shoot_long_press")) {
            ((IExternalService) AsyncService.Companion.from(IExternalService.class).ensureReady()).publishService().startCacheTask();
        }
    }

    public C674400QQp(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = this;
        this.c = C680170QfM.LIZ(diContainer, AvAlbumModel.class);
    }
}
