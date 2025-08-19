package X;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.net.Uri;
import android.os.Bundle;
import androidx.fragment.app.DialogFragment;
import com.bytedance.android.annie.api.card.HybridCard;
import com.bytedance.android.annie.api.container.HybridDialog;
import com.bytedance.android.annie.api.container.HybridFragment;
import com.bytedance.android.annie.api.monitor.CommonLifecycle;
import io.reactivex.Observable;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import org.json.JSONObject;

/* renamed from: X.073k, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public interface InterfaceC18425073k {
    DialogFragment LIZ(Context context, Uri uri);

    void LIZIZ(Context context);

    Uri LIZJ(Uri uri, String str);

    void LIZLLL(C1705606fL c1705606fL);

    String appendCommonParams(String str);

    void dismissAllWebDialogs(Activity activity);

    HybridCard getHybridCard(Context context, Uri uri, CommonLifecycle commonLifecycle);

    HybridFragment getHybridFragment(Context context, Uri uri, CommonLifecycle commonLifecycle);

    Observable<Unit> registerExternalMethodFactory(AbstractC1419370mvk abstractC1419370mvk);

    Observable<Pair<String, Map<String, Object>>> registerJsEventSubscriber(String str);

    void sendJsEvent(String str, JSONObject jSONObject);

    HybridDialog showHybridDialog(Context context, Uri uri, CommonLifecycle commonLifecycle, Bundle bundle, DialogInterface.OnDismissListener onDismissListener);
}
