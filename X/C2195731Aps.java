package X;

import com.ss.android.ugc.aweme.optimize.dsp.base.impl.ServiceCenter;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Aps, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public class C2195731Aps implements InterfaceC2199861AwX {
    public String namespace = "main";

    public String getNameSpace() {
        return this.namespace;
    }

    @Override // X.InterfaceC2199861AwX
    public void onUnRegister() {
    }

    @Override // X.InterfaceC2199861AwX
    public void onRegister(String namespace) {
        Intrinsics.checkNotNullParameter(namespace, "namespace");
        this.namespace = namespace;
    }

    public final <T extends InterfaceC2199861AwX> T getService(Class<T> clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        ServiceCenter serviceCenter = ServiceCenter.LIZ;
        String str = this.namespace;
        serviceCenter.getClass();
        return (T) ServiceCenter.LIZLLL(clazz, str);
    }
}
