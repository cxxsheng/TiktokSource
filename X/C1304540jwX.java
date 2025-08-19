package X;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0jwX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1304540jwX extends ViewModel {
    public static final /* synthetic */ int g = 0;
    public C1304530jwW a;
    public C1304530jwW b;
    public C1304530jwW c;
    public final MutableLiveData<C1305420jxx> d = new MutableLiveData<>();
    public String e = "TEEN_TAB_HOME_RECOMMEND";
    public long f = -1;

    public final void Zk1(String tab) {
        Intrinsics.checkNotNullParameter(tab, "tab");
        if (Intrinsics.areEqual(tab, "TEEN_TAB_HOME_RECOMMEND")) {
            this.a = null;
        } else {
            if (!Intrinsics.areEqual(tab, "TEEN_TAB_HOME_SUBSCRIBE")) {
                return;
            }
            this.c = null;
        }
    }

    public static String al1(String str) {
        int iHashCode = str.hashCode();
        if (iHashCode != -285180908) {
            if (iHashCode != 3277) {
                if (iHashCode == 954925063 && str.equals("message")) {
                    return "click_message";
                }
                return "";
            }
            if (str.equals("h5")) {
                return "click_h5";
            }
            return "";
        }
        if (str.equals("sys_push_message")) {
            return "click_push";
        }
        return "";
    }

    public final void Yk1(String tab, List awemeList) {
        C1304530jwW c1304530jwW;
        List listSplit$default;
        String str;
        Intrinsics.checkNotNullParameter(awemeList, "awemeList");
        Intrinsics.checkNotNullParameter(tab, "tab");
        if (Intrinsics.areEqual(tab, "TEEN_TAB_HOME_RECOMMEND")) {
            c1304530jwW = this.a;
        } else {
            c1304530jwW = this.c;
        }
        if (c1304530jwW != null && (str = c1304530jwW.LIZ) != null) {
            listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null);
        } else {
            listSplit$default = null;
        }
        Iterator it = awemeList.iterator();
        while (it.hasNext()) {
            Aweme aweme = (Aweme) it.next();
            if (listSplit$default != null && (!(listSplit$default instanceof Collection) || !listSplit$default.isEmpty())) {
                Iterator it2 = listSplit$default.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    if (Intrinsics.areEqual(it2.next(), aweme.getAid())) {
                        String strAl1 = al1(c1304530jwW.LIZIZ);
                        if (strAl1.length() > 0) {
                            aweme.appendMobParam("enter_method", strAl1);
                        }
                    }
                }
            }
        }
    }
}
