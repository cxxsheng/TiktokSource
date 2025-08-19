package X;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.075m, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C18479075m implements InterfaceC18480075n, C07VH {
    public final InterfaceC18480075n a;

    @Override // X.InterfaceC18480075n
    public final void LIZ(Context context, String userId, Map params) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(params, "params");
        this.a.LIZ(context, userId, params);
    }

    @Override // X.InterfaceC18480075n
    public final void LIZIZ(Context context, Uri uri, Bundle bundle) {
        this.a.LIZIZ(context, uri, bundle);
    }

    @Override // X.InterfaceC18480075n
    public final void LIZJ(FragmentActivity fragmentActivity, Fragment fragment, boolean z) {
        this.a.LIZJ(fragmentActivity, fragment, z);
    }

    @Override // X.InterfaceC18480075n
    public final void LIZLLL(Context context, IRoom iRoom, Bundle bundle) {
        this.a.LIZLLL(context, iRoom, bundle);
    }

    @Override // X.InterfaceC18480075n
    public final void LJFF(Activity activity, Function1 bindPhoneListener) {
        Intrinsics.checkNotNullParameter(bindPhoneListener, "bindPhoneListener");
        this.a.LJFF(activity, bindPhoneListener);
    }

    @Override // X.InterfaceC18480075n
    public final boolean LJII() {
        return this.a.LJII();
    }

    @Override // X.InterfaceC18480075n
    public final boolean LJIIIIZZ() {
        return this.a.LJIIIIZZ();
    }

    @Override // X.InterfaceC18480075n
    public final void LLIIII(Context context, String uriString) {
        Intrinsics.checkNotNullParameter(uriString, "uriString");
        this.a.LLIIII(context, uriString);
    }

    @Override // X.InterfaceC18480075n
    public final C0ZNX getColorWeakModelEffectInfo() {
        return this.a.getColorWeakModelEffectInfo();
    }

    @Override // X.InterfaceC18480075n
    public final void handleSchema(Context context, Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        this.a.handleSchema(context, uri);
    }

    @Override // X.InterfaceC18480075n
    public final boolean isNeedProtectUnderage() {
        return this.a.isNeedProtectUnderage();
    }

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.InterfaceC18480075n
    public final void startLive(Context context, long j, Bundle bundle) {
        this.a.startLive(context, j, bundle);
    }

    public C18479075m(InterfaceC18480075n hostAction) {
        Intrinsics.checkNotNullParameter(hostAction, "hostAction");
        this.a = hostAction;
    }
}
