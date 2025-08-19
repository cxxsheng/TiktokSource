package X;

import com.bytedance.forest.model.Response;

/* renamed from: X.0ppZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public abstract class AbstractC1530860ppZ extends AbstractC1530570pp6 {
    public final InterfaceC1531120ppz bytesProvider;

    public abstract int getBytesAtRange$forest_release(int i, byte[] bArr, int i2, int i3, Response response);

    public abstract boolean initCache$forest_release(Integer num);

    public final InterfaceC1531120ppz getBytesProvider() {
        return this.bytesProvider;
    }

    public AbstractC1530860ppZ(InterfaceC1531120ppz interfaceC1531120ppz) {
        this.bytesProvider = interfaceC1531120ppz;
    }

    public static /* synthetic */ boolean initCache$forest_release$default(AbstractC1530860ppZ abstractC1530860ppZ, Integer num, int i, Object obj) {
        if (obj == null) {
            if ((i & 1) != 0) {
                num = null;
            }
            return abstractC1530860ppZ.initCache$forest_release(num);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: initCache");
    }
}
