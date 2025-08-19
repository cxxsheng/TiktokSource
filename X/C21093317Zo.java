package X;

import android.content.Context;
import com.bytedance.platform.aio.context.AioCallContext;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.17Zo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21093317Zo {
    public static final C21093317Zo LIZ;
    public static final /* synthetic */ KProperty<Object>[] LIZIZ;
    public static final C21093517Zq LIZJ;
    public static final C21093517Zq LIZLLL;
    public static final C21093517Zq LJ;
    public static final C21093517Zq LJFF;

    public final AioCallContext.Key<Context> LIZ() {
        return (AioCallContext.Key) LIZLLL.getValue(this, LIZIZ[1]);
    }

    public final AioCallContext.Key<InterfaceC1530005s7> LIZIZ() {
        return (AioCallContext.Key) LJFF.getValue(this, LIZIZ[3]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C21093317Zo.class, "HYBRID_COMPONENT", "getHYBRID_COMPONENT()Lcom/bytedance/platform/aio/context/AioCallContext$Key;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C21093317Zo.class, "ANDROID_CONTEXT", "getANDROID_CONTEXT()Lcom/bytedance/platform/aio/context/AioCallContext$Key;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(C21093317Zo.class, "PREFERRED_CONTENT_TYPE", "getPREFERRED_CONTENT_TYPE()Lcom/bytedance/platform/aio/context/AioCallContext$Key;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(C21093317Zo.class, "CURRENT_SCOPE", "getCURRENT_SCOPE()Lcom/bytedance/platform/aio/context/AioCallContext$Key;", 0);
        Reflection.property1(propertyReference1Impl4);
        LIZIZ = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4};
        LIZ = new C21093317Zo();
        LIZJ = new C21093517Zq();
        LIZLLL = new C21093517Zq();
        LJ = new C21093517Zq();
        LJFF = new C21093517Zq();
    }
}
