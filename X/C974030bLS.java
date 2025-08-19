package X;

import com.bytedance.android.ec.core.imagex.opt.ImageXModifyConfig;
import com.bytedance.android.ec.core.imagex.opt.ImageXModifyConfig$special$$inlined$lazyOptMultiHostSettingsOrNull$1$2;
import com.google.gson.internal.LinkedTreeMap;
import com.google.gson.reflect.TypeToken;
import java.lang.reflect.Type;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* renamed from: X.0bLS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C974030bLS implements ReadOnlyProperty<Object, C969310bDq<ImageXModifyConfig>> {
    public static final /* synthetic */ KProperty<Object>[] e;
    public final Type a = new TypeToken<C969320bDr<ImageXModifyConfig>>() { // from class: X.0bLT
    }.getType();
    public final C974070bLW b;
    public C969310bDq<ImageXModifyConfig> c;
    public boolean d;

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C974030bLS.class, "value", "getValue()Lcom/google/gson/internal/LinkedTreeMap;", 0);
        Reflection.property1(propertyReference1Impl);
        e = new KProperty[]{propertyReference1Impl};
    }

    public C974030bLS(Function0 isEnable) {
        LinkedTreeMap linkedTreeMap = new LinkedTreeMap();
        ImageXModifyConfig$special$$inlined$lazyOptMultiHostSettingsOrNull$1$2 imageXModifyConfig$special$$inlined$lazyOptMultiHostSettingsOrNull$1$2 = new ImageXModifyConfig$special$$inlined$lazyOptMultiHostSettingsOrNull$1$2(this);
        Intrinsics.checkNotNullParameter(isEnable, "isEnable");
        this.b = new C974070bLW("ec_image_tmpl_modify_config", linkedTreeMap, null, isEnable, imageXModifyConfig$special$$inlined$lazyOptMultiHostSettingsOrNull$1$2);
    }

    @Override // kotlin.properties.ReadOnlyProperty
    public final C969310bDq<ImageXModifyConfig> getValue(Object thisRef, KProperty property) {
        Intrinsics.checkNotNullParameter(thisRef, "thisRef");
        Intrinsics.checkNotNullParameter(property, "property");
        if (this.d) {
            return this.c;
        }
        this.b.getValue(this, e[0]);
        return this.c;
    }
}
