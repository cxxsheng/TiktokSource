package X;

import androidx.lifecycle.MutableLiveData;
import com.bytedance.locallife.aweme.groupon.bizmodule.toptools.model.EntranceConfig;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bgX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C987100bgX {
    public static EntranceConfig LIZ(List list, InterfaceC987450bh6 interfaceC987450bh6) {
        String value;
        Object next;
        MutableLiveData<String> mutableLiveDataLJII;
        if (interfaceC987450bh6 != null && (mutableLiveDataLJII = interfaceC987450bh6.LJII()) != null) {
            value = mutableLiveDataLJII.getValue();
        } else {
            value = null;
        }
        if (value == null) {
            value = "black";
        }
        if (list == null) {
            return null;
        }
        Iterator it = list.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(((EntranceConfig) next).getImageMode(), value)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        EntranceConfig entranceConfig = (EntranceConfig) next;
        if (entranceConfig == null) {
            return (EntranceConfig) CollectionsKt___CollectionsKt.getOrNull(list, 0);
        }
        return entranceConfig;
    }
}
