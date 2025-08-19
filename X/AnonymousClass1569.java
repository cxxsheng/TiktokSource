package X;

import android.text.TextUtils;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.notice.api.NoticeManager;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import java.util.Iterator;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1569, reason: invalid class name */
/* loaded from: classes37.dex */
public final class AnonymousClass1569 {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final Pair<Integer, Boolean> LIZ() {
        return new Pair<>(Integer.valueOf(NoticeManager.LJII(PlatformAbility.LIZIZ.getSocialNotice().LJJIIJZLJL())), Boolean.FALSE);
    }

    public static String LIZIZ(C205137158q generalNoticeStruct) {
        Intrinsics.checkNotNullParameter(generalNoticeStruct, "generalNoticeStruct");
        String strLJII = generalNoticeStruct.LJII();
        if (TextUtils.isEmpty(strLJII)) {
            strLJII = generalNoticeStruct.LJIJI();
        }
        if (strLJII == null) {
            strLJII = "";
        }
        if (strLJII.length() == 0) {
            return "查看详情";
        }
        return strLJII;
    }

    public static boolean LIZJ(BaseNotice notice, int i, Integer num, String str) {
        Intrinsics.checkNotNullParameter(notice, "notice");
        Iterator it = C205078156j.LIZ().entrySet().iterator();
        while (true) {
            str = str;
            num = num;
            if (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                if (!Intrinsics.areEqual(entry.getKey(), "general") && ((InterfaceC205077156i) entry.getValue()).LLLI(i, null)) {
                    return ((InterfaceC205077156i) entry.getValue()).LLLIILIL(notice, i, null, num, str);
                }
            } else {
                InterfaceC205077156i interfaceC205077156i = (InterfaceC205077156i) C205078156j.LIZ().get("general");
                if (interfaceC205077156i != null) {
                    return interfaceC205077156i.LLLIILIL(notice, i, null, num, str);
                }
                return false;
            }
        }
    }
}
