package X;

import android.content.Context;
import android.text.TextUtils;
import com.google.common.collect.HashBiMap;
import com.ss.android.ugc.aweme.api.IHomepageService;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.emoji.service.EmojiServiceImpl;
import com.ss.android.ugc.aweme.emoji.service.EmojiServiceProxy;
import com.ss.android.ugc.aweme.emoji.service.IEmojiService;
import com.ss.android.ugc.aweme.service.HomepageCommonService;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.0dcC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1061290dcC implements InterfaceC1060950dbe {
    public static final C1061290dcC LIZ = new C1061290dcC();

    @Override // X.InterfaceC1060950dbe
    public final void LIZIZ(Context context, Comment comment) {
    }

    @Override // X.InterfaceC1060950dbe
    public final void LIZJ() {
    }

    @Override // X.InterfaceC1060950dbe
    public final C1061310dcE LIZ(String str) {
        List<String> listLJFF = EmojiServiceProxy.get().getSmallService().LJFF();
        IHomepageService iHomepageServiceLJII = HomepageCommonService.LJII();
        IEmojiService iEmojiServiceLJJJJI = EmojiServiceImpl.LJJJJI();
        String[] strArrV = iHomepageServiceLJII.V();
        HashBiMap<String, String> hashBiMapLJJJIL = iEmojiServiceLJJJJI.LJJJIL();
        iEmojiServiceLJJJJI.LJJII();
        boolean z = false;
        if (strArrV.length >= 8) {
            ArrayList arrayList = new ArrayList();
            int i = 0;
            for (int i2 = 0; i2 < strArrV.length && i < 8; i2++) {
                String str2 = hashBiMapLJJJIL.get(strArrV[i2]);
                if (str2 != null && !TextUtils.isEmpty(str2)) {
                    arrayList.add(str2);
                    i++;
                }
            }
            if (i == 8) {
                z = true;
                listLJFF = arrayList;
            }
        }
        return new C1061310dcE(listLJFF, z);
    }
}
