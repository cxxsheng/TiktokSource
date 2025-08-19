package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("activity_record")
/* renamed from: X.013z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3152013z {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: X.013y
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            boolean z = true;
            if (SettingsManager.getInstance().getIntValue("activity_record", 1) != 1) {
                z = false;
            }
            return Boolean.valueOf(z);
        }
    });
}
