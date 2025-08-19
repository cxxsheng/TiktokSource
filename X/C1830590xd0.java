package X;

import android.content.Intent;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.lab.IDouLabService;
import com.ss.android.ugc.aweme.lab.model.DouLabType;
import com.ss.android.ugc.aweme.lab.ui.DouLabActivity;
import com.ss.android.ugc.aweme.setting.services.p034default.DefaultDouLabService;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import java.lang.reflect.Type;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xd0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1830590xd0 implements IDouLabService {
    public static final C1830590xd0 LIZLLL = C1830610xd2.LIZ;
    public final C1830600xd1 LIZ = new C1830600xd1();
    public Boolean LIZIZ;
    public Boolean LIZJ;

    static {
        new DefaultDouLabService();
    }

    public final boolean LJFF() {
        boolean z;
        if (this.LIZJ == null) {
            AppContextManager appContextManager = AppContextManager.INSTANCE;
            if (!TextUtils.equals("lark_inhouse", appContextManager.getChannel()) && !TextUtils.equals("local_test", appContextManager.getChannel())) {
                z = false;
            } else {
                z = true;
            }
            this.LIZJ = Boolean.valueOf(z);
        }
        Boolean bool = this.LIZJ;
        Intrinsics.checkNotNull(bool);
        return bool.booleanValue();
    }

    public final boolean LJ() {
        C1830600xd1 c1830600xd1 = this.LIZ;
        Set setEmptySet = (Set) GsonProtectorUtils.fromJson(c1830600xd1.LIZIZ, c1830600xd1.LIZ.getString("_&last_pool", ""), (Type) Set.class);
        if (setEmptySet == null) {
            setEmptySet = SetsKt__SetsKt.emptySet();
        }
        Map<String, ? extends AbstractC1830530xcu> map = C1830670xd8.LIZ;
        for (AbstractC1830530xcu abstractC1830530xcu : C1830540xcv.LIZ().values()) {
            if (!setEmptySet.contains(abstractC1830530xcu.LIZ())) {
                if (abstractC1830530xcu.LIZJ() == DouLabType.OUTER) {
                    if (abstractC1830530xcu.LIZLLL() && LJI(abstractC1830530xcu.LIZ())) {
                        return true;
                    }
                } else if (abstractC1830530xcu.LIZLLL()) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.lab.IDouLabService
    public final void LIZIZ(FragmentActivity context) {
        Intrinsics.checkNotNullParameter(context, "context");
        LJFF();
    }

    @Override // com.ss.android.ugc.aweme.lab.IDouLabService
    public final void LIZJ(FragmentActivity fragmentActivity) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(fragmentActivity, new Intent(fragmentActivity, (Class<?>) DouLabActivity.class));
        fragmentActivity.overridePendingTransition(R.anim.slide_in_right_30, R.anim.slide_out_left_70);
    }

    public final boolean LIZLLL(String ideaId) {
        Intrinsics.checkNotNullParameter(ideaId, "ideaId");
        C1830600xd1 c1830600xd1 = this.LIZ;
        c1830600xd1.getClass();
        Keva keva = c1830600xd1.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(ideaId);
        sb.append("_&is_open");
        return keva.getBoolean(StringBuilderCache.release(sb), false);
    }

    public final boolean LJI(String ideaId) {
        Intrinsics.checkNotNullParameter(ideaId, "ideaId");
        C1830600xd1 c1830600xd1 = this.LIZ;
        c1830600xd1.getClass();
        Keva keva = c1830600xd1.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(ideaId);
        sb.append("_&outer_server_support");
        return keva.getBoolean(StringBuilderCache.release(sb), false);
    }

    /* JADX WARN: Type inference failed for: r0v13, types: [T, kotlin.Unit] */
    @Override // com.ss.android.ugc.aweme.lab.IDouLabService
    public final boolean LIZ(boolean z) {
        if (!LJFF() && !z) {
            return false;
        }
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Unit.INSTANCE;
        }
        callScope.getCallResult();
        if (!AccountProxyService.userService().isLogin() || !C01Z8.LIZIZ.LIZ.getShowDoulabEntrance().booleanValue()) {
            return false;
        }
        if (this.LIZIZ == null) {
            this.LIZIZ = Boolean.valueOf(LJ());
        }
        Boolean bool = this.LIZIZ;
        Intrinsics.checkNotNull(bool);
        return bool.booleanValue();
    }

    public final void LJII(String ideaId, boolean z) {
        C1830600xd1 c1830600xd1 = this.LIZ;
        c1830600xd1.getClass();
        Intrinsics.checkNotNullParameter(ideaId, "ideaId");
        Keva keva = c1830600xd1.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(ideaId);
        sb.append("_&outer_server_support");
        keva.storeBoolean(StringBuilderCache.release(sb), z);
    }
}
