package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelStoreOwner;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.material.ui.videocutv2.component.NewVideoCutDetailHeaderListModule;
import com.ss.android.ugc.aweme.material.ui.videocutv2.component.VideoCutDetailBottomActionModule;
import com.ss.android.ugc.aweme.material.ui.videocutv2.component.VideoCutDetailInfoModule;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kTu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1325230kTu {
    public final Map LIZ(FragmentActivity vmOwner) {
        Intrinsics.checkNotNullParameter(vmOwner, "vmOwner");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(VideoCutDetailInfoModule.class.getName());
        sb.append('_');
        sb.append(C1325190kTq.class.getName());
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(VideoCutDetailInfoModule.class.getName());
        sb2.append('_');
        sb2.append(C19815712Ye.class.getName());
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(VideoCutDetailBottomActionModule.class.getName());
        sb3.append('_');
        sb3.append(C1325280kTz.class.getName());
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append(VideoCutDetailBottomActionModule.class.getName());
        sb4.append('_');
        sb4.append(C1325190kTq.class.getName());
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append(NewVideoCutDetailHeaderListModule.class.getName());
        sb5.append('_');
        sb5.append(C1325190kTq.class.getName());
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append(NewVideoCutDetailHeaderListModule.class.getName());
        sb6.append('_');
        sb6.append(C19815712Ye.class.getName());
        return MapsKt__MapsKt.mutableMapOf(TuplesKt.to(StringBuilderCache.release(sb), new ALambdaS912S0100000_28((ViewModelStoreOwner) vmOwner, 213)), TuplesKt.to(StringBuilderCache.release(sb2), new ALambdaS912S0100000_28((ViewModelStoreOwner) vmOwner, 214)), TuplesKt.to(StringBuilderCache.release(sb3), new ALambdaS912S0100000_28((ViewModelStoreOwner) vmOwner, 215)), TuplesKt.to(StringBuilderCache.release(sb4), new ALambdaS912S0100000_28((ViewModelStoreOwner) vmOwner, 216)), TuplesKt.to(StringBuilderCache.release(sb5), new ALambdaS912S0100000_28((ViewModelStoreOwner) vmOwner, 217)), TuplesKt.to(StringBuilderCache.release(sb6), new ALambdaS912S0100000_28((ViewModelStoreOwner) vmOwner, 218)));
    }
}
