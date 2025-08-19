package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("open_activity_event_bus")
/* renamed from: X.0141, reason: invalid class name */
/* loaded from: classes.dex */
public final class AnonymousClass0141 {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: X.0140
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            boolean z = true;
            if (SettingsManager.getInstance().getIntValue("open_activity_event_bus", 1) != 1) {
                z = false;
            }
            return Boolean.valueOf(z);
        }
    });
}
