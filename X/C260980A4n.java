package X;

import com.bytedance.android.livesdkapi.depend.message.IMicrophoneItem;
import com.bytedance.android.livesdkapi.depend.message.MicrophoneType;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.0A4n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C260980A4n {
    public static final /* synthetic */ int LIZ = 0;

    public static IMicrophoneItem LIZ(List list) {
        boolean z;
        if (list != null && !list.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return null;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            IMicrophoneItem iMicrophoneItem = (IMicrophoneItem) it.next();
            if (iMicrophoneItem.getMicrophoneType() == MicrophoneType.Golden.ordinal()) {
                return iMicrophoneItem;
            }
        }
        return null;
    }
}
