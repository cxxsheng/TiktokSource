package X;

import android.content.Context;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0DnR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C353940DnR implements InterfaceC395301Yu {
    public final Context LIZ;

    public C353940DnR(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
    }

    @Override // X.InterfaceC395301Yu
    public void ttpay(JSONObject payParams, Function2<? super Integer, ? super String, Unit> callback) {
        Intrinsics.checkNotNullParameter(payParams, "payParams");
        Intrinsics.checkNotNullParameter(callback, "callback");
        C1146150fp4.LIZ(this.LIZ, payParams, callback);
    }
}
