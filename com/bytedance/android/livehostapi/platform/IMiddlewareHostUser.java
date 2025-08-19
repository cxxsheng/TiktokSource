package com.bytedance.android.livehostapi.platform;

import X.C1485540oeT;
import X.InterfaceC20609815e1;
import android.widget.ImageView;
import androidx.fragment.app.Fragment;
import com.bytedance.android.live.base.model.user.IBaseUser;
import io.reactivex.disposables.Disposable;
import java.util.List;

/* loaded from: classes25.dex */
public interface IMiddlewareHostUser {
    Disposable fetchMentionActiveStatusListBySecUids(Fragment fragment, List<String> list);

    IBaseUser getCurUser();

    String getCurUserId();

    long hostUserId();

    void observeAndUpdateActiveStatusBySecUid(Fragment fragment, ImageView imageView, String str, InterfaceC20609815e1 interfaceC20609815e1);

    /* renamed from: com.bytedance.android.livehostapi.platform.IMiddlewareHostUser$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        public static long $default$hostUserId(IMiddlewareHostUser iMiddlewareHostUser) {
            return 0L;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [X.0oeT] */
        public static C1485540oeT $default$hostUserDetail(IMiddlewareHostUser iMiddlewareHostUser) {
            return new Object() { // from class: X.0oeT
            };
        }
    }
}
