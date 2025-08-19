package X;

import com.ss.android.ugc.aweme.search.op.standard.AbstractSearchRequest;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;

/* renamed from: X.0gns, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public class C1183850gns<MODEL> extends AbstractSearchRequest<MODEL> {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public final ReadWriteProperty cursor$delegate;

    public C1183850gns() {
        this(null);
    }

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(C1183850gns.class, "cursor", "getCursor()I", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl);
        $$delegatedProperties = new KProperty[]{mutablePropertyReference1Impl};
    }

    public final int LJJIL() {
        return ((Number) this.cursor$delegate.getValue(this, $$delegatedProperties[0])).intValue();
    }

    public final void LJJIZ(int i) {
        this.cursor$delegate.setValue(this, $$delegatedProperties[0], Integer.valueOf(i));
    }

    public C1183850gns(String str) {
        super(str);
        this.cursor$delegate = LIZJ(0, "cursor");
    }
}
