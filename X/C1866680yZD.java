package X;

import android.content.Context;
import android.view.View;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.RipsScene;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.specact.PullExtendContentApi;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.specact.PullExtendLayoutApi;
import com.ss.android.ugc.aweme.rips.RipsDslKt;
import com.ss.android.ugc.aweme.specact.mesentra.PullExtendLayout;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* renamed from: X.0yZD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public class C1866680yZD implements InterfaceC1866130yYK, PullExtendLayoutApi {
    public PullExtendLayout a;
    public final List<View.OnScrollChangeListener> b = new ArrayList();

    @Override // X.InterfaceC1866130yYK
    public final void unbind() {
        EventBusWrapper.unregister(this);
    }

    @Subscribe
    public final void onMenuSliding(C0X1J event) {
        Intrinsics.checkNotNullParameter(event, "event");
        PullExtendLayout pullExtendLayout = this.a;
        if (pullExtendLayout != null) {
            pullExtendLayout.setEnableIntercept(event.LIZ);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.specact.PullExtendLayoutApi
    public final void removeOnScrollChangeListener(View.OnScrollChangeListener l) {
        Intrinsics.checkNotNullParameter(l, "l");
        ((ArrayList) this.b).remove(l);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.specact.PullExtendLayoutApi
    public final void setOnScrollChangeListener(View.OnScrollChangeListener l) {
        Intrinsics.checkNotNullParameter(l, "l");
        ((ArrayList) this.b).add(l);
    }

    @Override // X.InterfaceC1866130yYK
    public boolean LIZJ(View fragmentRootView, LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(fragmentRootView, "fragmentRootView");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Context context = fragmentRootView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        InterfaceC2348901GqL interfaceC2348901GqL = (InterfaceC2348901GqL) RipsDslKt.getRipsService(context, PullExtendContentApi.class, RipsScene.SessionList);
        if (interfaceC2348901GqL == null) {
            return false;
        }
        PullExtendLayout pullExtendLayout = (PullExtendLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(fragmentRootView, R.id.u7w);
        this.a = pullExtendLayout;
        if (pullExtendLayout != null) {
            pullExtendLayout.setContent(interfaceC2348901GqL);
        }
        PullExtendLayout pullExtendLayout2 = this.a;
        if (pullExtendLayout2 != null) {
            pullExtendLayout2.setInMessage(true);
        }
        PullExtendLayout pullExtendLayout3 = this.a;
        if (pullExtendLayout3 != null) {
            pullExtendLayout3.setOnScrollChangeListener(new View.OnScrollChangeListener() { // from class: X.0yZE
                @Override // android.view.View.OnScrollChangeListener
                public final void onScrollChange(View view, int i, int i2, int i3, int i4) {
                    Iterator<View.OnScrollChangeListener> it = this.LIZ.b.iterator();
                    while (it.hasNext()) {
                        it.next().onScrollChange(view, i, i2, i3, i4);
                    }
                }
            });
        }
        EventBusWrapper.register(this);
        return true;
    }
}
