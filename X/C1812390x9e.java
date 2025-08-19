package X;

import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.xrsdk.api.host.storage.IXQKevaApiFactory;
import com.bytedance.android.xrtc.host.storage.XQKevaApiFactoryImpl;
import com.ss.android.ugc.MonsterSingleTon;

/* renamed from: X.0x9e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1812390x9e {
    public static final C1812390x9e LIZ = new C1812390x9e();
    public static final InterfaceC1815200xEB LIZIZ;
    public static final C21015085a<Integer> LIZJ;

    /* JADX WARN: Type inference failed for: r0v4, types: [X.085a, X.085a<java.lang.Integer>] */
    static {
        IXQKevaApiFactory iXQKevaApiFactoryLIZIZ;
        C1830510xcs c1830510xcsLIZ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IXQKevaApiFactory.class, false);
        if (serviceFromMap != null) {
            iXQKevaApiFactoryLIZIZ = (IXQKevaApiFactory) serviceFromMap;
        } else {
            iXQKevaApiFactoryLIZIZ = XQKevaApiFactoryImpl.LIZIZ();
        }
        if (iXQKevaApiFactoryLIZIZ != null) {
            c1830510xcsLIZ = iXQKevaApiFactoryLIZIZ.LIZ("xrtc");
        } else {
            c1830510xcsLIZ = null;
        }
        LIZIZ = c1830510xcsLIZ;
        LIZJ = new MutableLiveData<T>() { // from class: X.085a
        };
    }
}
