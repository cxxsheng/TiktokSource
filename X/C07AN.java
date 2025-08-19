package X;

import com.bytedance.android.live.base.model.user.IBaseUser;
import io.reactivex.Observable;

/* renamed from: X.07AN, reason: invalid class name */
/* loaded from: classes34.dex */
public interface C07AN {
    String getSecUserId(String str);

    Observable<? extends IBaseUser> observeCurrentUser();

    Observable<? extends IBaseUser> observeUser(String str);
}
