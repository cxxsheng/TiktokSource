package X;

import androidx.fragment.app.FragmentActivity;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.shortvideo.cocreate.creatoredit.ICoCreatorEditActivityLauncher$PageParam;
import com.ss.android.ugc.aweme.utils.CreativeLoginDSLKt;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.ALambdaS103S0201000_9;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Gnj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C430560Gnj {
    public final /* synthetic */ C430570Gnk LIZ = new Object() { // from class: X.0Gnk
    };

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZ(FragmentActivity activity, ICoCreatorEditActivityLauncher$PageParam pageParam, int i) {
        boolean zIsLogin;
        T t2;
        InterfaceC497690JWy accountService;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(pageParam, "pageParam");
        getClass();
        ALambdaS103S0201000_9 aLambdaS103S0201000_9 = new ALambdaS103S0201000_9(activity, pageParam, i, 1);
        InterfaceC765020Tsv interfaceC765020TsvLIZ = C2268221DjV.LIZ();
        if (interfaceC765020TsvLIZ != null && (accountService = interfaceC765020TsvLIZ.getAccountService()) != null) {
            zIsLogin = accountService.isLogin();
        } else {
            zIsLogin = false;
        }
        C420420GTt c420420GTt = new C420420GTt(zIsLogin);
        T t3 = 0;
        if (!zIsLogin) {
            ALog.i("CoCreatorEditActivityLauncher", "user not login");
            CreativeLoginDSLKt.LIZIZ(CreativeLoginDSLKt.LIZJ(CreativeLoginDSLKt.LJ(c420420GTt, new C430240GnD(activity, (String) null, (String) null, 14)), aLambdaS103S0201000_9), AFLambdaS305S0000000_9.get$arr$(565));
            t2 = Unit.INSTANCE;
        } else {
            t2 = 0;
        }
        c420420GTt.LIZJ = t2;
        if (zIsLogin) {
            aLambdaS103S0201000_9.invoke();
            t3 = Unit.INSTANCE;
        }
        c420420GTt.LIZIZ = t3;
    }
}
