package X;

import com.ss.android.ugc.aweme.privacy.view.NewPermissionSettingItem;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;

/* renamed from: X.1DBB, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1DBB {
    public Function0<Boolean> LIZ;
    public NewPermissionSettingItem LIZIZ;

    public C1DBB(String permissionItemKey) {
        Intrinsics.checkNotNullParameter(permissionItemKey, "permissionItemKey");
    }

    public final NewPermissionSettingItem LIZ(Object thisRef, KProperty<?> property) {
        Intrinsics.checkNotNullParameter(thisRef, "thisRef");
        Intrinsics.checkNotNullParameter(property, "property");
        Function0<Boolean> function0 = this.LIZ;
        if (function0 != null && function0.invoke().booleanValue()) {
            return null;
        }
        return this.LIZIZ;
    }

    public final void LIZIZ(Object thisRef, KProperty<?> property, NewPermissionSettingItem newPermissionSettingItem) {
        Intrinsics.checkNotNullParameter(thisRef, "thisRef");
        Intrinsics.checkNotNullParameter(property, "property");
        this.LIZIZ = newPermissionSettingItem;
    }
}
