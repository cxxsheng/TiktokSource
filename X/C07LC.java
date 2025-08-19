package X;

import Y.AActionS571S0100000_3;
import Y.AConsumerS91S0100000_3;
import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.live.core.arch.mvvm.PropertyOwner;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.config.LiveSettingUnloginSceneGuide;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.keva.Keva;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import java.util.Calendar;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07LC, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C07LC extends C1627510sLS implements C07LB {
    public final PropertyOwner<Boolean> b;
    public final PropertyOwner c;
    public final String d;
    public final CompositeDisposable e;
    public final int f;
    public final List<String> g;
    public final Keva h;
    public final String i;

    @Override // X.C07LB
    public final void lO0() {
        this.b.onNext(Boolean.TRUE);
    }

    public final FragmentActivity Zk1(Context context) {
        if (context == null || (context instanceof Application)) {
            return null;
        }
        if (context instanceof FragmentActivity) {
            return (FragmentActivity) context;
        }
        if (!(context instanceof ContextWrapper)) {
            return null;
        }
        return Zk1(((ContextWrapper) context).getBaseContext());
    }

    public static boolean al1(long j) {
        Calendar calendar = Calendar.getInstance();
        Intrinsics.checkNotNullExpressionValue(calendar, "getInstance(...)");
        Calendar calendar2 = Calendar.getInstance();
        Intrinsics.checkNotNullExpressionValue(calendar2, "getInstance(...)");
        calendar2.setTimeInMillis(j);
        if (calendar.get(1) == calendar2.get(1) && calendar.get(2) == calendar2.get(2) && calendar.get(5) == calendar2.get(5)) {
            return true;
        }
        return false;
    }

    public C07LC(DataCenter dataCenter) {
        InterfaceC1485280oe3 interfaceC1485280oe3User;
        PropertyOwner<Boolean> propertyOwner = new PropertyOwner<>(Boolean.FALSE);
        this.b = propertyOwner;
        this.c = propertyOwner;
        this.d = "AutoLoginGuideLauncher";
        CompositeDisposable compositeDisposable = new CompositeDisposable();
        this.e = compositeDisposable;
        int iAutoGuideLoginPlayTime = LiveSettingUnloginSceneGuide.autoGuideLoginPlayTime();
        this.f = LiveSettingUnloginSceneGuide.autoGuideLoginCount();
        this.g = LiveSettingUnloginSceneGuide.autoGuideLoginPlayTitle();
        this.h = Keva.getRepo("AutoLoginGuideSetting");
        this.i = "AutoLoginGuideKey";
        RxUtilKt.LIZIZ(Yk1().subscribe(new AActionS571S0100000_3(this, 3)), compositeDisposable);
        if (!LiveSettingUnloginSceneGuide.autoGuideLoginEnable()) {
            ALogger.i("AutoLoginGuideLauncher", "can't startLoginGuideTask because setting is false");
            return;
        }
        IUserService iUserService = (IUserService) ServiceManager.getService(IUserService.class);
        if (iUserService != null && (interfaceC1485280oe3User = iUserService.user()) != null && !interfaceC1485280oe3User.isLogin()) {
            if (dataCenter != null && !DataCenterExtensionsKt.isAnchor(dataCenter, false)) {
                Observable<Long> observableTimer = Observable.timer(iAutoGuideLoginPlayTime, TimeUnit.SECONDS);
                Intrinsics.checkNotNullExpressionValue(observableTimer, "timer(...)");
                RxUtilKt.LIZIZ(RxUtilKt.LJ(observableTimer).subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 93), 43)), compositeDisposable);
                return;
            }
            ALogger.i("AutoLoginGuideLauncher", "can't startLoginGuideTask by anchor");
            return;
        }
        ALogger.i("AutoLoginGuideLauncher", "can't startLoginGuideTask because cur user has logined");
    }
}
