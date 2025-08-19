package X;

import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMSpecificAweTypeSupportStatusSetting;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MdN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C577020MdN {
    public static final boolean LIZ(Message message) {
        ArrayList<String> arrayListLIZ;
        ArrayList<String> arrayListLIZ2;
        Intrinsics.checkNotNullParameter(message, "<this>");
        Lazy lazy = IMSpecificAweTypeSupportStatusSetting.LIZ;
        if (IMSpecificAweTypeSupportStatusSetting.LIZ() == null) {
            return false;
        }
        C577030MdO c577030MdOLIZ = IMSpecificAweTypeSupportStatusSetting.LIZ();
        Integer numValueOf = null;
        if (c577030MdOLIZ == null || (arrayListLIZ = c577030MdOLIZ.LIZ()) == null || arrayListLIZ.isEmpty()) {
            return false;
        }
        BaseContent baseContent = (BaseContent) GsonUtil.LJII(BaseContent.class, message.getContent());
        if (baseContent != null) {
            numValueOf = Integer.valueOf(baseContent.getType());
        }
        C577030MdO c577030MdOLIZ2 = IMSpecificAweTypeSupportStatusSetting.LIZ();
        if (c577030MdOLIZ2 == null || (arrayListLIZ2 = c577030MdOLIZ2.LIZ()) == null) {
            return false;
        }
        Iterator<String> it = arrayListLIZ2.iterator();
        while (it.hasNext()) {
            if (Intrinsics.areEqual(it.next(), String.valueOf(numValueOf))) {
                return true;
            }
        }
        return false;
    }

    public static final boolean LIZIZ(Message message) {
        ArrayList<String> arrayListLIZIZ;
        ArrayList<String> arrayListLIZIZ2;
        Intrinsics.checkNotNullParameter(message, "<this>");
        Lazy lazy = IMSpecificAweTypeSupportStatusSetting.LIZ;
        if (IMSpecificAweTypeSupportStatusSetting.LIZ() == null) {
            return false;
        }
        C577030MdO c577030MdOLIZ = IMSpecificAweTypeSupportStatusSetting.LIZ();
        Integer numValueOf = null;
        if (c577030MdOLIZ == null || (arrayListLIZIZ = c577030MdOLIZ.LIZIZ()) == null || arrayListLIZIZ.isEmpty()) {
            return false;
        }
        BaseContent baseContent = (BaseContent) GsonUtil.LJII(BaseContent.class, message.getContent());
        if (baseContent != null) {
            numValueOf = Integer.valueOf(baseContent.getType());
        }
        C577030MdO c577030MdOLIZ2 = IMSpecificAweTypeSupportStatusSetting.LIZ();
        if (c577030MdOLIZ2 == null || (arrayListLIZIZ2 = c577030MdOLIZ2.LIZIZ()) == null) {
            return false;
        }
        Iterator<String> it = arrayListLIZIZ2.iterator();
        while (it.hasNext()) {
            if (Intrinsics.areEqual(it.next(), String.valueOf(numValueOf))) {
                return true;
            }
        }
        return false;
    }
}
