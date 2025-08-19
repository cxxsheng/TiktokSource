package X;

import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.base.model.user.UserExtra;
import io.reactivex.Single;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.07AK, reason: invalid class name */
/* loaded from: classes34.dex */
public interface C07AK {
    Single<C1430760nE7<IBaseUser, UserExtra>> LIZ(HashMap<String, ? extends String> map, Map<String, String> map2);

    Single<C1430760nE7<IBaseUser, UserExtra>> LLILZ(String str);

    Single<C1430760nE7<IBaseUser, UserExtra>> LLILZIL(String str, String str2);

    Single<C1430760nE7<IBaseUser, UserExtra>> queryUserWithIdExt(String str);

    Single<C1430760nE7<IBaseUser, UserExtra>> queryUserWithParamsMap(HashMap<String, ? extends String> map);

    Single<C1430760nE7<IBaseUser, UserExtra>> queryUserWithParamsMapExt(HashMap<String, ? extends String> map);
}
