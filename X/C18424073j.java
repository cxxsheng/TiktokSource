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
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.073j, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C18424073j implements InterfaceC18425073k, C07VH {
    public final InterfaceC18425073k a;

    @Override // X.InterfaceC18425073k
    public final DialogFragment LIZ(Context context, Uri uri) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        return this.a.LIZ(context, uri);
    }

    @Override // X.InterfaceC18425073k
    public final void LIZIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.a.LIZIZ(context);
    }

    @Override // X.InterfaceC18425073k
    public final Uri LIZJ(Uri uri, String value) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(value, "value");
        return this.a.LIZJ(uri, value);
    }

    @Override // X.InterfaceC18425073k
    public final void LIZLLL(C1705606fL c1705606fL) {
        this.a.LIZLLL(c1705606fL);
    }

    @Override // X.InterfaceC18425073k
    public final String appendCommonParams(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        return this.a.appendCommonParams(url);
    }

    @Override // X.InterfaceC18425073k
    public final void dismissAllWebDialogs(Activity activity) {
        this.a.dismissAllWebDialogs(activity);
    }

    @Override // X.InterfaceC18425073k
    public final HybridCard getHybridCard(Context context, Uri uri, CommonLifecycle commonLifecycle) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        return this.a.getHybridCard(context, uri, commonLifecycle);
    }

    @Override // X.InterfaceC18425073k
    public final HybridFragment getHybridFragment(Context context, Uri uri, CommonLifecycle commonLifecycle) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        return this.a.getHybridFragment(context, uri, commonLifecycle);
    }

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.InterfaceC18425073k
    public final Observable<Unit> registerExternalMethodFactory(AbstractC1419370mvk factory) {
        Intrinsics.checkNotNullParameter(factory, "factory");
        return this.a.registerExternalMethodFactory(factory);
    }

    @Override // X.InterfaceC18425073k
    public final Observable<Pair<String, Map<String, Object>>> registerJsEventSubscriber(String eventName) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        return this.a.registerJsEventSubscriber(eventName);
    }

    @Override // X.InterfaceC18425073k
    public final void sendJsEvent(String str, JSONObject param) {
        Intrinsics.checkNotNullParameter(param, "param");
        this.a.sendJsEvent("ticket_unpaid", param);
    }

    @Override // X.InterfaceC18425073k
    public final HybridDialog showHybridDialog(Context context, Uri uri, CommonLifecycle commonLifecycle, Bundle bundle, DialogInterface.OnDismissListener onDismissListener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        return this.a.showHybridDialog(context, uri, commonLifecycle, null, onDismissListener);
    }

    public C18424073j(InterfaceC18425073k hybridService) {
        Intrinsics.checkNotNullParameter(hybridService, "hybridService");
        this.a = hybridService;
    }
}
