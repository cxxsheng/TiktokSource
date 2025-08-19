package X;

import com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt;
import com.ss.android.ugc.aweme.teen.api.IHomepageBackStrategy;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0jyL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1305660jyL {
    public static final /* synthetic */ C1305660jyL LIZ = new C1305660jyL();

    public static IHomepageBackStrategy LIZ() {
        return (IHomepageBackStrategy) ServiceManagerExt.getOrDowngrade(Reflection.getOrCreateKotlinClass(IHomepageBackStrategy.class));
    }
}
