package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.google.common.base.Function;
import com.google.common.base.Predicate;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.Lists;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.effect.EffectModel;
import com.ss.android.ugc.aweme.effect.EffectPointModel;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.tools.CukaieManifest;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* renamed from: X.1ANu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2182711ANu {
    public static ArrayList<EffectModel> LJ() {
        ArrayList<EffectModel> arrayList = new ArrayList<>();
        arrayList.add(LIZJ(R.drawable.__res_0x7f083211, CukaieManifest.LIZ().getString(R.string.__res_0x7f118b58), "0"));
        arrayList.add(LIZJ(R.drawable.__res_0x7f083331, CukaieManifest.LIZ().getString(R.string.__res_0x7f118b52), ProfileManager.VERSION));
        arrayList.add(LIZJ(R.drawable.__res_0x7f08332f, CukaieManifest.LIZ().getString(R.string.__res_0x7f118b53), "2"));
        arrayList.add(LIZJ(R.drawable.__res_0x7f083330, CukaieManifest.LIZ().getString(R.string.__res_0x7f118b54), "3"));
        return arrayList;
    }

    public static String LIZLLL(ArrayList<EffectPointModel> arrayList) {
        return TextUtils.join(Constants.ACCEPT_TIME_SEPARATOR_SP, ImmutableSet.copyOf((Collection) C212690185d.LIZ(Lists.LIZIZ(arrayList, new Function() { // from class: X.1ANs
            @Override // com.google.common.base.Function
            public final Object apply(Object obj) {
                return ((EffectPointModel) obj).getName();
            }
        }), new Predicate() { // from class: X.1ANv
            @Override // com.google.common.base.Predicate
            public final boolean apply(Object obj) {
                return obj != null;
            }
        })));
    }

    public static int LIZIZ(List<String> list) {
        if (list == null) {
            return 0;
        }
        for (String str : list) {
            if (str.contains("duration:")) {
                return Integer.parseInt(str.substring(9));
            }
        }
        return 0;
    }

    public static EffectModel LIZJ(int i, String str, String str2) {
        EffectModel effectModel = new EffectModel();
        effectModel.name = str;
        effectModel.type = 2;
        effectModel.key = str2;
        effectModel.imagePath = i;
        return effectModel;
    }

    public static EffectModel LIZ(String str, int i, Effect effect) {
        EffectModel effectModel = new EffectModel();
        effectModel.name = effect.getName();
        effectModel.hint = effect.getHint();
        effectModel.key = effect.getEffectId();
        effectModel.resourceId = effect.getResourceId();
        effectModel.type = 1;
        effectModel.iconUrl = effect.getIconUrl().getUrlList().get(0);
        int[] intArray = C2182671ANq.LIZIZ;
        if (intArray == null) {
            intArray = CukaieManifest.LIZ().getResources().getIntArray(R.array.__res_0x7f03001c);
            C2182671ANq.LIZIZ = intArray;
        }
        effectModel.color = intArray[i % intArray.length];
        effectModel.resDir = effect.getUnzipPath();
        effectModel.duration = LIZIZ(effect.getTags());
        effectModel.category = str;
        effectModel.extra = effect.getExtra();
        return effectModel;
    }
}
