package X;

import android.graphics.drawable.Drawable;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.dislike.api.DislikeApiImpl;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.ugc.aweme.DislikeEntityStructOpt;
import com.ss.ugc.aweme.DislikeStructOpt;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BCb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2205141BCb {
    public static final /* synthetic */ int LIZ = 0;

    public static List LIZ(Aweme aweme) {
        List<DislikeStructOpt> list;
        String str;
        ArrayList arrayList = new ArrayList();
        if (aweme != null && (list = aweme.dislikeDimensionListV2) != null) {
            int i = 0;
            for (DislikeStructOpt dislikeStructOpt : list) {
                ArrayList arrayList2 = new ArrayList();
                List<DislikeEntityStructOpt> list2 = dislikeStructOpt.entitys;
                String str2 = "";
                if (list2 != null) {
                    for (DislikeEntityStructOpt dislikeEntityStructOpt : list2) {
                        int i2 = i + 1;
                        String strValueOf = String.valueOf(i);
                        String str3 = dislikeEntityStructOpt.preText;
                        if (str3 == null) {
                            str3 = "";
                        }
                        arrayList2.add(new C2205121BBz(strValueOf, str3, dislikeEntityStructOpt.enName, null, null, 96));
                        i = i2;
                    }
                }
                String str4 = dislikeStructOpt.text;
                if (str4 == null) {
                    str = "";
                } else {
                    str = str4;
                }
                String str5 = dislikeStructOpt.icon;
                if (str4 != null) {
                    str2 = str4;
                }
                arrayList.add(new C2205121BBz(str, str2, null, str5, arrayList2, 28));
            }
        }
        return arrayList;
    }

    public static void LIZIZ(Aweme aweme, Aweme aweme2, FragmentActivity fragmentActivity, Map map) {
        String str;
        int i;
        if (aweme != null && fragmentActivity != null && aweme2 != null) {
            String aid = aweme.getAid();
            if (aid == null) {
                aid = "";
            }
            C1031950cqs c1031950cqs = new C1031950cqs(fragmentActivity, aweme2, aid, "long_press", true, null, 3968);
            c1031950cqs.LJIIJJI.putAll(map);
            Aweme aweme3 = c1031950cqs.LIZIZ;
            String str2 = c1031950cqs.LIZLLL;
            String str3 = c1031950cqs.LJ;
            if (Intrinsics.areEqual(str3, "click_share_button")) {
                str = "dislike_button";
            } else {
                str = "long_press";
            }
            if (Intrinsics.areEqual(c1031950cqs.LJ, "click_share_button")) {
                i = 5;
            } else {
                i = 2;
            }
            DislikeApiImpl.LIZ(aweme3, str2, str3, null, str, i, c1031950cqs.LIZIZ());
            DuxToast.showToast(fragmentActivity, R.string.__res_0x7f111a4e, (Drawable) null);
            return;
        }
        DuxToast.showText(AppContextManager.INSTANCE.getApplicationContext(), "反馈成功");
    }
}
