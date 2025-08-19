package X;

import com.ss.android.ugc.aweme.miniapp_api.model.game.GetSocialGameListCallback;
import com.ss.android.ugc.aweme.miniapp_api.model.game.SocialGameItem;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.0x6H, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public class C1810300x6H implements InterfaceC1801260wrh {
    public final /* synthetic */ GetSocialGameListCallback LIZ;

    public C1810300x6H(GetSocialGameListCallback getSocialGameListCallback) {
        this.LIZ = getSocialGameListCallback;
    }

    public final void LIZ(List<C1810310x6I> list, int i, String str) {
        ArrayList arrayList = new ArrayList();
        Iterator it = ((ArrayList) list).iterator();
        while (it.hasNext()) {
            C1810310x6I c1810310x6I = (C1810310x6I) it.next();
            arrayList.add(new SocialGameItem(c1810310x6I.LIZ, c1810310x6I.LIZIZ, c1810310x6I.LIZLLL, c1810310x6I.LIZJ, c1810310x6I.LJ, c1810310x6I.LJFF));
        }
        GetSocialGameListCallback getSocialGameListCallback = this.LIZ;
        if (getSocialGameListCallback != null) {
            getSocialGameListCallback.onResult(arrayList, i, str);
        }
    }
}
