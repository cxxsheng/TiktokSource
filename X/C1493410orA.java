package X;

import android.content.Context;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.xbridge.model.context.XContextProviderFactory;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;

/* renamed from: X.0orA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1493410orA {
    public static final /* synthetic */ int LIZ = 0;

    public static Context LIZ(XContextProviderFactory xContextProviderFactory) {
        Context context;
        Context context2;
        if (xContextProviderFactory != null) {
            ContextProviderFactory contextProviderFactory = (ContextProviderFactory) xContextProviderFactory.provideInstance(ContextProviderFactory.class);
            if (contextProviderFactory == null || (context2 = (Context) contextProviderFactory.provideInstance(Context.class)) == null) {
                if (xContextProviderFactory != null && (context = (Context) xContextProviderFactory.provideInstance(Context.class)) != null) {
                    return context;
                }
            } else {
                return context2;
            }
        }
        return HostServiceUtilsKt.LJJII().getCurrentActivity();
    }
}
