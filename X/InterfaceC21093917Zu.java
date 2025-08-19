package X;

import android.content.Context;
import android.content.DialogInterface;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.android.annie.api.card.HybridCard;
import com.bytedance.android.annie.api.card.IHybridComponent;
import com.bytedance.android.annie.api.container.HybridDialog;
import com.bytedance.android.annie.api.monitor.CommonLifecycle;
import com.bytedance.android.anniex.model.AnnieXLynxModel;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import io.reactivex.Observable;
import java.util.List;

/* renamed from: X.17Zu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public interface InterfaceC21093917Zu extends InterfaceC926170a6G {
    C1486640ogF Sc1(Context context, Uri uri, C21244617yD c21244617yD, List list, Object obj, List list2);

    void addHybridDebugTool(Context context, ViewGroup viewGroup, String str, boolean z);

    String appendCommonParams(String str);

    String appendFeedCommonParams(String str, IRoom iRoom);

    C1482050oYq buildFullScreenWebPage(Context context, String str);

    void ck0(View view);

    HybridCard getHybridCard(Context context, Uri uri, CommonLifecycle commonLifecycle, Bundle bundle);

    AnnieXLynxModel kq0(Uri uri, List list, List list2);

    void na(Context context, String str);

    C1486580og9 qK();

    Observable<C17ZQ> registerJsEventSubscriber(String str);

    void sendEventToAllJsBridges(String str, Object obj);

    HybridDialog showHybridDialog(Context context, Uri uri, CommonLifecycle commonLifecycle, Bundle bundle, DialogInterface.OnDismissListener onDismissListener);

    IHybridComponent w71(Context context, Uri uri);
}
