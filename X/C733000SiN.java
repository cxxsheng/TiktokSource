package X;

import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.tools.infini.subtitle.InfiniSubtitleApi;
import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* renamed from: X.0SiN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C733000SiN implements ReadOnlyProperty<Object, InfiniSubtitleApi> {
    public InfiniSubtitleApi a;
    public final /* synthetic */ ObjectContainer b;

    public C733000SiN(ObjectContainer objectContainer) {
        this.b = objectContainer;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v7, types: [com.ss.android.ugc.aweme.tools.infini.subtitle.InfiniSubtitleApi] */
    @Override // kotlin.properties.ReadOnlyProperty
    public final InfiniSubtitleApi getValue(Object thisRef, KProperty property) {
        Intrinsics.checkNotNullParameter(thisRef, "thisRef");
        Intrinsics.checkNotNullParameter(property, "property");
        InfiniSubtitleApi infiniSubtitleApi = this.a;
        if (infiniSubtitleApi == null) {
            Object objLJII = this.b.LJII(null, InterfaceC419010GOi.class);
            Intrinsics.checkNotNullExpressionValue(objLJII, "this.get(ALSInternalLazy…ApiComponent::class.java)");
            InterfaceC383470Ety interfaceC383470EtyB41 = ((InterfaceC419010GOi) objLJII).B41(InfiniSubtitleApi.class);
            ?? r0 = interfaceC383470EtyB41;
            if (interfaceC383470EtyB41 == null) {
                InterfaceC383470Ety interfaceC383470Ety = (InterfaceC383470Ety) this.b.LJIILIIL(null, InfiniSubtitleApi.class);
                r0 = interfaceC383470Ety;
                if (interfaceC383470Ety == null) {
                    return null;
                }
            }
            this.a = r0;
            return r0;
        }
        return infiniSubtitleApi;
    }
}
