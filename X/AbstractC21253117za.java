package X;

import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty1;

/* renamed from: X.17za, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public abstract class AbstractC21253117za<Env> {
    public final DataCenter LIZ;

    public abstract String LIZ(KProperty1<Env, ? extends Object> kProperty1);

    public AbstractC21253117za(DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.LIZ = dataCenter;
    }

    public final void LIZIZ(KProperty1 property, Observer observer) {
        Intrinsics.checkNotNullParameter(property, "property");
        Intrinsics.checkNotNullParameter(observer, "observer");
        String strLIZ = LIZ(property);
        if (strLIZ.length() > 0) {
            this.LIZ.observeForever(strLIZ, observer);
        }
    }

    public final void LIZJ(KProperty1<Env, ? extends Object> property, Observer<KVData> observer) {
        Intrinsics.checkNotNullParameter(property, "property");
        Intrinsics.checkNotNullParameter(observer, "observer");
        String strLIZ = LIZ(property);
        if (strLIZ.length() > 0) {
            this.LIZ.removeObserver(strLIZ, observer);
        }
    }
}
