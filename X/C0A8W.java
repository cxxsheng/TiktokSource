package X;

import com.bytedance.android.livesdk.link.model.IAnchorLinkUser;
import com.bytedance.android.livesdk.link.model.ILinkerEnterContent;
import com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0A8W, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0A8W {
    public static final List<IAnchorLinkUser> LIZ(ILinkerEnterContent iLinkerEnterContent) {
        Intrinsics.checkNotNullParameter(iLinkerEnterContent, "<this>");
        List<IAnchorLinkUserBridge> linkUsers = iLinkerEnterContent.getLinkUsers();
        if (linkUsers != null) {
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(linkUsers, 10));
            Iterator<T> it = linkUsers.iterator();
            while (it.hasNext()) {
                arrayList.add(((IAnchorLinkUserBridge) it.next()).castTo(IAnchorLinkUser.class));
            }
            return arrayList;
        }
        return null;
    }
}
