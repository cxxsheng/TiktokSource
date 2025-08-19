package X;

import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;

/* renamed from: X.0gkN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public class C1181680gkN<RESPONSE> extends C1183850gns<RESPONSE> {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public final ReadWriteProperty correctType$delegate;

    public C1181680gkN() {
        this(null);
    }

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(C1181680gkN.class, "correctType", "getCorrectType()I", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl);
        $$delegatedProperties = new KProperty[]{mutablePropertyReference1Impl};
    }

    public final void LJJJ(int i) {
        this.correctType$delegate.setValue(this, $$delegatedProperties[0], Integer.valueOf(i));
    }

    public C1181680gkN(String str) {
        super(str);
        this.correctType$delegate = LIZJ(0, "query_correct_type");
    }
}
