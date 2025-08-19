package X;

import com.bytedance.contactsKit.service.param.ContactsInitParams;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.115g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C194857115g {
    public static final /* synthetic */ KProperty[] LIZ;
    public static final C194860115j LIZIZ;
    public static final C194857115g LIZJ;

    public final ContactsInitParams LIZ() {
        return LIZIZ.getValue(this, LIZ[0]);
    }

    public final String LIZIZ() {
        InterfaceC194853115c interfaceC194853115c;
        ContactsInitParams contactsInitParamsLIZ = LIZ();
        if (contactsInitParamsLIZ != null && (interfaceC194853115c = contactsInitParamsLIZ.LIZ) != null) {
            return interfaceC194853115c.LIZ();
        }
        return null;
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [X.115j] */
    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(C194857115g.class), "config", "getConfig()Lcom/bytedance/contactsKit/service/param/ContactsInitParams;");
        Reflection.mutableProperty1(mutablePropertyReference1Impl);
        LIZ = new KProperty[]{mutablePropertyReference1Impl};
        LIZJ = new C194857115g();
        LIZIZ = new AbstractC194861115k<ContactsInitParams>() { // from class: X.115j
        };
    }
}
