package X;

import android.content.Context;
import android.view.ViewGroup;
import com.bytedance.ies.bullet.core.IBulletLifeCycle;
import com.bytedance.ies.bullet.core.container.IBulletActivityDelegate;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;

/* renamed from: X.0q6m, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public interface InterfaceC1541530q6m extends IBulletLifeCycle {
    IBulletActivityDelegate provideActivityDelegate();

    ViewGroup provideBulletContainer();

    ContextProviderFactory provideContextProviderFactory(Context context);

    ViewGroup provideRootContainer(Context context);
}
