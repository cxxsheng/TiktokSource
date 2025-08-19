package X;

import android.net.Uri;
import android.view.View;
import com.bytedance.ies.bullet.core.kit.bridge.IEvent;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.dynamic.delegate.IPreloadDelegate;
import com.lynx.tasm.LynxView;
import com.lynx.tasm.TemplateData;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;

/* renamed from: X.0bu8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public interface InterfaceC995530bu8<T> {
    void LIZJ();

    void LIZLLL(ContextProviderFactory contextProviderFactory, InterfaceC995600buF<T> interfaceC995600buF, boolean z);

    void LJFF(String str, Uri uri, ContextProviderFactory contextProviderFactory, C995660buL c995660buL, TemplateData templateData);

    void LJIIJJI();

    void LJIILJJIL(TemplateData templateData);

    void LJIILL(IPreloadDelegate.State state);

    void LJIIZILJ(IEvent iEvent);

    Uri getLoadUri();

    LynxView getLynxView();

    View getRealContainerView();

    boolean isPreloadSuccess();

    void setLayoutListener(InterfaceC996720bw3 interfaceC996720bw3);

    void setNearbyPageType(NearbyPageType nearbyPageType);
}
