package X;

import androidx.lifecycle.ViewModel;
import com.bytedance.ies.ugc.aweme.category.utils.LogLevel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1HJ4, reason: invalid class name */
/* loaded from: classes48.dex */
public abstract class C1HJ4<VM extends ViewModel> {
    public final VM LIZ;

    public C1HJ4(VM vm) {
        Intrinsics.checkNotNullParameter(vm, "vm");
        this.LIZ = vm;
        LogLevel logLevel = LogLevel.VERBOSE;
    }
}
