package X;

import com.bytedance.android.livesdkapi.depend.model.live.IAnchorData;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.IRoomSpecificSceneTypeInfo;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0PCd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C645160PCd {
    public static final C0P7E LIZ(InterfaceC20901816k1 interfaceC20901816k1) {
        C20880916ge c20880916geLLLLZLL;
        IRoom iRoomLIZ;
        IRoomSpecificSceneTypeInfo sceneTypeInfo;
        String frameScale;
        float fIntValue;
        float fIntValue2;
        float width;
        float height;
        float width2;
        if (interfaceC20901816k1 != null && (c20880916geLLLLZLL = interfaceC20901816k1.LLLLZLL()) != null && (iRoomLIZ = c20880916geLLLLZLL.LIZ()) != null && (sceneTypeInfo = iRoomLIZ.getSceneTypeInfo()) != null && sceneTypeInfo.isLandscapeVerticalRoom() == 1) {
            Intrinsics.checkNotNullParameter(iRoomLIZ, "<this>");
            IAnchorData anchorData = iRoomLIZ.getAnchorData();
            if (anchorData == null || (frameScale = anchorData.getFrameScale()) == null) {
                frameScale = "";
            }
            List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) frameScale, new String[]{Constants.COLON_SEPARATOR}, false, 0, 6, (Object) null);
            ArrayList arrayList = new ArrayList();
            Iterator it = listSplit$default.iterator();
            while (it.hasNext()) {
                Integer intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull((String) it.next());
                if (intOrNull != null) {
                    arrayList.add(intOrNull);
                }
            }
            if (arrayList.size() != 2) {
                C0P7E.LLLJL.getClass();
                return C643760P6t.LJ;
            }
            Integer num = (Integer) arrayList.get(0);
            if (num != null) {
                fIntValue = num.intValue();
            } else {
                fIntValue = 0.0f;
            }
            Integer num2 = (Integer) arrayList.get(1);
            if (num2 != null) {
                fIntValue2 = num2.intValue();
            } else {
                fIntValue2 = 0.0f;
            }
            if (fIntValue != 0.0f && fIntValue2 != 0.0f) {
                float f = fIntValue / fIntValue2;
                C0P7E.LLLJL.getClass();
                C0P7E c0p7e = C643760P6t.LJI;
                float height2 = 1.0f;
                if (c0p7e != null) {
                    width = c0p7e.getWidth();
                    height = c0p7e.getHeight();
                } else {
                    width = 1.0f;
                    height = 1.0f;
                }
                if (f != width / height) {
                    C0P7E c0p7e2 = C643760P6t.LJII;
                    if (c0p7e2 != null) {
                        width2 = c0p7e2.getWidth();
                        height2 = c0p7e2.getHeight();
                    } else {
                        width2 = 1.0f;
                    }
                    if (f != width2 / height2) {
                        return C643760P6t.LJ;
                    }
                    return c0p7e2;
                }
                return c0p7e;
            }
            C0P7E.LLLJL.getClass();
            return C643760P6t.LJ;
        }
        C0P7E.LLLJL.getClass();
        return C643760P6t.LJ;
    }
}
