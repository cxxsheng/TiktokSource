package X;

import android.content.Context;
import com.bytedance.android.live.base.model.user.IBaseUser;
import io.reactivex.Single;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* renamed from: X.0ogW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public interface InterfaceC1486810ogW extends InterfaceC1610706Cg {
    IBaseUser getCurrentUser();

    String getCurrentUserId();

    Single<IBaseUser> i1(Context context, Function1<? super InterfaceC1487800oi7, Unit> function1);

    boolean isLogin();

    Single<IBaseUser> m0(Context context);
}
