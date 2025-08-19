package X;

import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import androidx.core.app.ComponentActivity;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.timemanager.TimeManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.model.AccountListenerParam;
import com.ss.android.ugc.aweme.account.service.IAccountService;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.familiar.service.FamiliarTabService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.main.IMainActivity;
import com.ss.android.ugc.aweme.profile.model.FollowStatus;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.specact.utils.SpecActUtilImpl;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.Set;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0fhq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1141670fhq implements InterfaceC19378810kx {
    public static final C1141670fhq LIZ = new C1141670fhq();
    public static final Set<String> LIZIZ = new LinkedHashSet();
    public static boolean LIZJ;

    @Override // X.InterfaceC19378810kx
    public final long LJ() {
        long serverTime = SpecActUtilImpl.LIZIZ().getServerTime();
        if (serverTime > 0) {
            return serverTime * 1000;
        }
        return System.currentTimeMillis();
    }

    @Override // X.InterfaceC19378810kx
    public final Set<String> LJFF() {
        Set<String> set = CollectionsKt___CollectionsKt.toSet(LIZIZ);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getUnFollowedSet: result=");
        sb.append(set);
        ALog.i("RelationUtils", StringBuilderCache.release(sb));
        return set;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC19378810kx
    public final String LJIIIZ() {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = "抖音号";
        }
        return (String) callScope.getCallResult().value;
    }

    @Override // X.InterfaceC19378810kx
    public final void init() {
        if (!LIZJ) {
            LIZJ = true;
            ALog.i("RelationUtils", "init");
            AccountProxyService.get().addLoginOrLogoutListener(new IAccountService.ILoginOrLogoutListener() { // from class: X.08IS
                @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
                public final /* synthetic */ AccountListenerParam getListenerParam() {
                    return IAccountService.ILoginOrLogoutListener.CC.$default$getListenerParam(this);
                }

                @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
                public final String getListenerTag() {
                    return "RelationUtils";
                }

                @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
                public final void onAccountResult(int i, boolean z, int i2, User user) {
                    if (i != 2 && i != 3) {
                        return;
                    }
                    C1141670fhq.LIZIZ.clear();
                }
            });
            C556160Lkp.LIZ.LJJIII(new Observer() { // from class: X.085Z
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    FollowStatus followStatus = (FollowStatus) obj;
                    if (followStatus != null && followStatus.isFollowSuccess() && followStatus.getFollowStatus() == 0) {
                        Set<String> set = C1141670fhq.LIZIZ;
                        String userId = followStatus.getUserId();
                        Intrinsics.checkNotNullExpressionValue(userId, "getUserId(...)");
                        set.add(userId);
                    }
                }
            });
        }
    }

    @Override // X.InterfaceC19378810kx
    public final String LJI(long j) {
        Date date = new Date();
        date.setTime(j);
        String str = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.CHINA).format(date);
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    @Override // X.InterfaceC19378810kx
    public final boolean LJIIIIZZ(String str) {
        if (str == null || str.length() == 0) {
            return false;
        }
        Set<String> set = LIZIZ;
        if ((set instanceof Collection) && set.isEmpty()) {
            return false;
        }
        Iterator<String> it = set.iterator();
        while (it.hasNext()) {
            if (Intrinsics.areEqual(str, it.next())) {
                return true;
            }
        }
        return false;
    }

    @Override // X.InterfaceC19378810kx
    public final boolean LJIIJ(String str) {
        FragmentActivity fragmentActivity;
        Activity topActivity = ActivityStack.getTopActivity();
        if (topActivity instanceof FragmentActivity) {
            fragmentActivity = (FragmentActivity) topActivity;
        } else {
            fragmentActivity = null;
        }
        if (fragmentActivity == null || !Intrinsics.areEqual(str, "homepage_hot")) {
            return false;
        }
        C2209371BSi c2209371BSi = C2209211BRs.LIZ(fragmentActivity).f;
        String str2 = (String) ((HashMap) C1147690frY.LIZIZ()).get(0);
        if (str2 == null) {
            str2 = "";
        }
        if (!c2209371BSi.LIZJ(str2)) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC19378810kx
    public final boolean LJIIJJI(String str) {
        Activity topActivity;
        if (!TextUtils.equals(str, "homepage_familiar") || (topActivity = ActivityStack.getTopActivity()) == null || !(topActivity instanceof IMainActivity) || !(topActivity instanceof LifecycleOwner)) {
            return false;
        }
        return C0G0D.LIZLLL(Boolean.valueOf(FamiliarTabService.INSTANCE.baseService().LLIIL(topActivity)));
    }

    public final long LIZ(int i, boolean z) {
        long j = 1000;
        long jCurrentTimeMillis = System.currentTimeMillis() / j;
        if (z) {
            TimeManager timeManager = TimeManager.INSTANCE;
            timeManager.LIZ(AppContextManager.INSTANCE.getApplicationContext());
            long currentTime = timeManager.getCurrentTime() / j;
            if (currentTime != 0) {
                jCurrentTimeMillis = currentTime;
            }
        }
        return (((i + 1) * 86400) + jCurrentTimeMillis) - ((jCurrentTimeMillis + Calendar.getInstance().getTimeZone().getRawOffset()) % 86400);
    }

    @Override // X.InterfaceC19378810kx
    public final boolean LJII(Aweme aweme, String str) {
        String aid;
        ComponentActivity componentActivity;
        Aweme recommendTabCurrentAweme;
        String aid2 = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        if (aid == null || StringsKt__StringsKt.isBlank(aid)) {
            return false;
        }
        Activity topActivity = ActivityStack.getTopActivity();
        if ((topActivity instanceof FragmentActivity) && (componentActivity = (ComponentActivity) topActivity) != null && LJIIJ(str)) {
            C788130Up6.LIZ.getClass();
            InterfaceC1005800cAh interfaceC1005800cAh = (InterfaceC1005800cAh) C788130Up6.LJFF(InterfaceC1005800cAh.class, componentActivity);
            if (interfaceC1005800cAh != null && (recommendTabCurrentAweme = interfaceC1005800cAh.getRecommendTabCurrentAweme()) != null) {
                aid2 = recommendTabCurrentAweme.getAid();
            }
            if (Intrinsics.areEqual(aid2, aweme.getAid())) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // X.InterfaceC19378810kx
    public final Drawable LIZIZ(int i, int i2, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Drawable drawable = ContextCompat.getDrawable(context, i);
        if (drawable == null) {
            return null;
        }
        DrawableCompat.wrap(drawable);
        Drawable drawableMutate = drawable.mutate();
        Intrinsics.checkNotNullExpressionValue(drawableMutate, "mutate(...)");
        DrawableCompat.setTint(drawableMutate, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, i2));
        return drawableMutate;
    }
}
