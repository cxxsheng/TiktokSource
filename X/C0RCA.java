package X;

import Y.AObjectS286S0100000_16;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0RCA, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0RCA extends C0RCI {
    public static final /* synthetic */ KProperty<Object>[] q;
    public final C680150QfK o;
    public final C680710QgE p;

    @Override // X.C0RCI, com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        this.n.observe(this, new AObjectS286S0100000_16(this, 203));
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C0RCA.class, "shortVideoContext", "getShortVideoContext()Lcom/ss/android/ugc/aweme/shortvideo/ShortVideoContext;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C0RCA.class, "stickerRootApi", "getStickerRootApi()Lcom/ss/android/ugc/aweme/sticker/root/StickerRootApiComponent;", 0);
        Reflection.property1(propertyReference1Impl2);
        q = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0RCA(ObjectContainer diContainer, AbstractC2274651Dts parentScene) {
        super(diContainer, parentScene, false);
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.o = C680170QfM.LIZ(this.b, ShortVideoContext.class);
        this.p = new C680710QgE(this.b);
    }
}
