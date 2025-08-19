package X;

import android.content.Context;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryModel;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0G8B, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0G8B {
    public static final /* synthetic */ int LIZ = 0;

    public static List LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        ArrayList arrayList = new ArrayList();
        String[] stringArray = context.getResources().getStringArray(R.array.__res_0x7f030017);
        Intrinsics.checkNotNullExpressionValue(stringArray, "getStringArray(...)");
        String[] stringArray2 = context.getResources().getStringArray(R.array.__res_0x7f030016);
        Intrinsics.checkNotNullExpressionValue(stringArray2, "getStringArray(...)");
        int length = stringArray.length;
        for (int i = 0; i < length; i++) {
            EffectCategoryModel effectCategoryModel = new EffectCategoryModel("", "", "", null, null, new ArrayList(), new ArrayList(), null, false, null, 0, new ArrayList());
            String str = stringArray[i];
            Intrinsics.checkNotNullExpressionValue(str, "get(...)");
            effectCategoryModel.setName(str);
            if (i < stringArray2.length) {
                String str2 = stringArray2[i];
                Intrinsics.checkNotNullExpressionValue(str2, "get(...)");
                effectCategoryModel.setKey(str2);
            }
            arrayList.add(effectCategoryModel);
        }
        return arrayList;
    }
}
