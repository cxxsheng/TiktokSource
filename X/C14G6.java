package X;

import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.socialnotice.bean.NoticeResponse;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14G6, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C14G6 implements InterfaceC2240921CgZ<NoticeResponse> {
    @Override // X.InterfaceC2240921CgZ
    public final void onError(int i) {
    }

    @Override // X.InterfaceC2240921CgZ
    public final Object LIZ(int i, Object obj, String str) {
        NoticeResponse response = (NoticeResponse) obj;
        Intrinsics.checkNotNullParameter(response, "response");
        List<BaseNotice> list = response.items;
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                C2241731Chs.LIZJ((BaseNotice) it.next());
            }
        }
        return response;
    }
}
