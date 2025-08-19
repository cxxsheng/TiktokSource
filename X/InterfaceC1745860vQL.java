package X;

import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.im.core.proto.ImDynamicPatch;
import com.ss.android.ugc.aweme.im.bullet.api.IContainerView;
import com.ss.android.ugc.aweme.im.bullet.bean.ClientData;
import java.util.Map;

/* renamed from: X.0vQL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public interface InterfaceC1745860vQL extends IContainerView {
    @Override // com.ss.android.ugc.aweme.im.bullet.api.IContainerView
    void LIZIZ(C1745880vQN c1745880vQN, LifecycleOwner lifecycleOwner, Context context);

    Object LJ();

    boolean LJII(ImDynamicPatch imDynamicPatch, ClientData clientData, Map<String, ? extends Object> map);

    boolean LJIILIIL(ImDynamicPatch imDynamicPatch, ClientData clientData, Map<String, ? extends Object> map);

    @Override // com.ss.android.ugc.aweme.im.bullet.api.IContainerView
    String getBundle();

    String getChannel();

    ContextProviderFactory getContextFactory();

    int getMHeight();

    boolean getMSampleLoad();

    int getMWidth();

    void setAsyncInitDuration(long j);

    void setPreloading(boolean z);
}
