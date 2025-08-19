package X;

import Y.AFunctionS482S0100000_51;
import android.content.Context;
import com.bytedance.android.ec.adapter.api.model.ECIUser;
import com.bytedance.android.ec.adapter.api.model.ECLoginParams;
import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import java.lang.ref.WeakReference;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS411S0000000_51;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1GmO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2346451GmO {
    public static WeakReference<C0OWP> LIZ;

    @JvmStatic
    public static final void LIZ(Context context, ECLoginParams params, C0G8C observer) {
        C0OWP c0owp;
        ObservableSource map;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(observer, "observer");
        if (context == null) {
            new Throwable("no context");
            return;
        }
        WeakReference<C0OWP> weakReference = LIZ;
        if (weakReference != null && (c0owp = weakReference.get()) != null) {
            ECLoginParams.Builder builder = ECLoginParams.Companion.builder();
            builder.setSource(params.getSource());
            builder.setActionType(params.getActionType());
            builder.setEnterFrom(params.getEnterFrom());
            builder.setFromType(params.getFromType());
            builder.setImageUrl(params.getImageUrl());
            builder.setMsg(params.getMsg());
            Observable<ECIUser> observableLogin = c0owp.login(context, builder.build());
            if (observableLogin != null && (map = observableLogin.map(new AFunctionS482S0100000_51((Function1) AFLambdaS411S0000000_51.get$arr$(36), 5))) != null) {
                map.subscribe(observer);
            }
        }
    }
}
