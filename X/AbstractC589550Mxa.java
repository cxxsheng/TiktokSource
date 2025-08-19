package X;

import android.content.Context;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Mxa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC589550Mxa implements C0N2H, InterfaceC589560Mxb {
    public final /* synthetic */ InterfaceC589560Mxb LIZ;
    public final FrameLayout LIZIZ;

    @Override // X.InterfaceC589560Mxb
    public final String getName() {
        return this.LIZ.getName();
    }

    @Override // X.InterfaceC589560Mxb
    public final int getStrategy() {
        return this.LIZ.getStrategy();
    }

    @Override // X.C0N2H
    public final FrameLayout LIZIZ() {
        return this.LIZIZ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Group[name:");
        sb.append(getName());
        sb.append(" strategy:");
        sb.append(getStrategy());
        sb.append(']');
        return StringBuilderCache.release(sb);
    }

    public AbstractC589550Mxa(InterfaceC589560Mxb groupConfig, Context context) {
        Intrinsics.checkNotNullParameter(groupConfig, "groupConfig");
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = groupConfig;
        FrameLayout frameLayout = new FrameLayout(context);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, new FrameLayout.LayoutParams(-1, -1));
        this.LIZIZ = frameLayout;
    }
}
