package com.bytedance.android.gamecp.host_api.service.hybrid;

import X.AbstractC1418470muI;
import android.content.Context;
import android.net.Uri;
import android.view.View;
import com.bytedance.android.annie.api.card.HybridCard;
import com.bytedance.android.annie.api.container.HybridDialog;
import com.bytedance.android.annie.api.monitor.CommonLifecycle;
import com.bytedance.android.gamecp.host_api.service.IBaseHostService;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.ies.web.jsbridge2.BaseStatelessMethod;
import io.reactivex.Observable;
import java.util.List;
import kotlin.Unit;

/* loaded from: classes35.dex */
public interface IBrowserService extends IBaseHostService {

    public static final class DefaultImpls {
    }

    Object LJJII(BaseStatelessMethod baseStatelessMethod, ContextProviderFactory contextProviderFactory, String str);

    void LJJIJ(Context context, Uri uri);

    void LJJLIIIJ(HybridCard hybridCard);

    Object LJLIIL(View view);

    Observable<Unit> LJLJL(AbstractC1418470muI abstractC1418470muI);

    boolean LJLLL(HybridCard hybridCard);

    Object LLIIZ(String str, BaseStatefulMethod baseStatefulMethod, ContextProviderFactory contextProviderFactory);

    void activateGeckoResource(Context context);

    void closeWebDialog();

    List<Object> getBehaviorList();

    Long getGeckoLatestChannelVersion(String str);

    HybridCard getHybridCard(Context context, Uri uri, CommonLifecycle commonLifecycle);

    void initAnnie();

    Observable<GamecpSubscriberJsEvent> registerJsEventSubscriber(String str);

    <T> void sendEventToAllJsBridges(String str, T t2);

    HybridDialog showHybridDialog(Context context, Uri uri, CommonLifecycle commonLifecycle);
}
