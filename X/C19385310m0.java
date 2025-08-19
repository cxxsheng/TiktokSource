package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.collection.WeakHandler;
import com.ss.android.ugc.aweme.feed.helper.ProfilePreloadHelper;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.presenter.UserResponse;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10m0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19385310m0 extends C2244551CmQ<C0G80<UserResponse>, C108Q> {
    public String a;
    public String b;

    public C19385310m0() {
        bindModel(new C0G80<UserResponse>() { // from class: X.10m1
            @Override // X.C0G80
            public final boolean checkParams(Object... objArr) {
                if (objArr == null || objArr.length != 1 || !(objArr[0] instanceof C19385510m2)) {
                    return false;
                }
                return true;
            }

            @Override // X.C0G80
            public final boolean sendRequest(Object... objArr) {
                C19385510m2 c19385510m2 = (C19385510m2) objArr[0];
                C19385310m0 c19385310m0 = this.a;
                c19385310m0.a = c19385510m2.LIZ;
                String str = c19385510m2.LIZIZ;
                c19385310m0.b = str;
                if (!TextUtils.isEmpty(str)) {
                    this.a.getClass();
                    if (C19385310m0.LJJJJL(c19385510m2)) {
                        WeakHandler weakHandler = this.mHandler;
                        C19385310m0 c19385310m02 = this.a;
                        C19385110ly.LJ(weakHandler, 2, c19385310m02.b, c19385310m02.a, 3, -1, c19385510m2.LIZJ, null);
                        return true;
                    }
                    WeakHandler handler = this.mHandler;
                    String str2 = this.a.b;
                    String str3 = c19385510m2.LIZJ;
                    int i = c19385510m2.LIZLLL;
                    Intrinsics.checkNotNullParameter(handler, "handler");
                    C19385110ly.LIZJ(handler, str2, 3, -1, str3, i, null, null);
                    return true;
                }
                this.a.getClass();
                if (C19385310m0.LJJJJL(c19385510m2)) {
                    WeakHandler weakHandler2 = this.mHandler;
                    C19385310m0 c19385310m03 = this.a;
                    C19385110ly.LJ(weakHandler2, 3, c19385310m03.b, c19385310m03.a, 3, -1, c19385510m2.LIZJ, null);
                    return true;
                }
                WeakHandler handler2 = this.mHandler;
                String str4 = this.a.a;
                String str5 = c19385510m2.LIZJ;
                int i2 = c19385510m2.LIZLLL;
                Intrinsics.checkNotNullParameter(handler2, "handler");
                C19385110ly.LIZIZ(handler2, str4, 3, -1, str5, i2, null, null);
                return true;
            }
        });
    }

    @Override // X.C2244551CmQ, X.InterfaceC410620Fwf
    public final void onSuccess() {
        User user;
        T t2 = this.mModel;
        if (t2 != 0 && t2.getData() != null && (user = ((UserResponse) this.mModel.getData()).getUser()) != null) {
            ((C108Q) this.mView).onUserInfoReviewResult(0, user, "", false, 0);
        }
    }

    @Override // X.C2244551CmQ, X.InterfaceC410620Fwf
    public final void onFailed(Exception exc) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(exc);
    }

    public static boolean LJJJJL(C19385510m2 c19385510m2) {
        if (C1975507hm.LIZ()) {
            if (ProfilePreloadHelper.LJII(c19385510m2.LIZIZ, c19385510m2.LIZ) && TextUtils.equals("UserProfileFragment_initUserData", c19385510m2.LIZJ)) {
                return true;
            }
            ProfilePreloadHelper.LJIIIIZZ();
            return false;
        }
        return false;
    }
}
