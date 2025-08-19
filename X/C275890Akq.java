package X;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcelable;
import com.bytedance.android.livesdkapi.enterparam.CommonEnterParamsData;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0Akq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C275890Akq {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final CommonEnterParamsData LIZ(Bundle bundle) {
        BinderC280170Ark binderC280170Ark;
        boolean z = C276370Alc.LIZ;
        Parcelable parcelable = null;
        if (bundle != null) {
            IBinder iBinderLIZ = C445490HSe.LIZ(bundle, "live.intent.extra.live_common_enter_param");
            if ((iBinderLIZ instanceof BinderC280170Ark) && (binderC280170Ark = (BinderC280170Ark) iBinderLIZ) != null && (binderC280170Ark.a instanceof Parcelable)) {
                Object obj = binderC280170Ark.a;
                if (obj instanceof Parcelable) {
                    parcelable = (Parcelable) obj;
                }
            }
        }
        return (CommonEnterParamsData) parcelable;
    }
}
