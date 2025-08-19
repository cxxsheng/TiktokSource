package X;

import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.recuser.core.item.bean.RecUserUser;
import com.ss.android.ugc.aweme.utils.GsonProvider;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zuw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C1918590zuw {
    public static RecUserUser LIZ(User user) {
        Gson gson;
        Intrinsics.checkNotNullParameter(user, "<this>");
        GsonProvider gsonProvider = GsonProvider.CC.get();
        if (gsonProvider == null || (gson = gsonProvider.getGson()) == null) {
            gson = new Gson();
        }
        Object objFromJson = GsonProtectorUtils.fromJson(gson, GsonProtectorUtils.toJson(gson, user), (Class<Object>) RecUserUser.class);
        RecUserUser recUserUser = (RecUserUser) objFromJson;
        recUserUser.setAwemeList(user.getAwemeList());
        recUserUser.setButtonType(user.getButtonType());
        recUserUser.setValueContainer(user.getValueContainer());
        Intrinsics.checkNotNullExpressionValue(objFromJson, "also(...)");
        return recUserUser;
    }
}
