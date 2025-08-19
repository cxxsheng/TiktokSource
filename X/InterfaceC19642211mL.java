package X;

import android.content.Context;
import com.bytedance.android.gamecp.host_api.model.user.FollowPair;
import com.bytedance.android.gamecp.host_api.model.user.FollowParams;
import com.bytedance.android.gamecp.host_api.model.user.IUser;
import io.reactivex.Observable;

/* renamed from: X.11mL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public interface InterfaceC19642211mL {
    Observable<FollowPair> LIZ(FollowParams followParams);

    Observable<IUser> LIZIZ(Context context, C19604111gC c19604111gC);

    IUser getCurrentUser();

    String getCurrentUserId();

    String getSecUserId(String str);

    boolean isLogin();
}
