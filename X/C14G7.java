package X;

import X.C14G8;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14G7, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C14G7<T extends C14G8> implements InterfaceC2240921CgZ<T> {
    public static final /* synthetic */ int LIZIZ = 0;
    public final int LIZ;

    @Override // X.InterfaceC2240921CgZ
    public final void onError(int i) {
    }

    public C14G7(int i) {
        this.LIZ = i;
    }

    @Override // X.InterfaceC2240921CgZ
    public final Object LIZ(int i, Object obj, String str) {
        C14G8 response = (C14G8) obj;
        Intrinsics.checkNotNullParameter(response, "response");
        List<BaseNotice> noticeItems = response.getNoticeItems();
        if (noticeItems != null) {
            int size = noticeItems.size();
            List<BaseNotice> listLIZ = C2240831CgQ.LIZ(this.LIZ, noticeItems);
            response.setNoticeItems(listLIZ);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("filter ==> queryType:");
            sb.append(i);
            sb.append(" beforeSize: ");
            sb.append(size);
            sb.append(" afterSize: ");
            sb.append(((ArrayList) listLIZ).size());
            C20277214Fr.LIZJ(StringBuilderCache.release(sb));
        }
        return response;
    }
}
