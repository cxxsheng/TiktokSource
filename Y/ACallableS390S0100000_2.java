package Y;

import X.C1433305cW;
import X.C580650MjE;
import android.app.Activity;
import android.content.Intent;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.AntiAddictionTipActivity;
import com.ss.android.ugc.aweme.feed.cache.offlinemode.download_center.DownLoadUtils;
import com.ss.android.ugc.aweme.im.business.cleanstoragepage.model.AttachmentType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public class ACallableS390S0100000_2 implements Callable {
    public final int $t;
    public Object l0;

    public static final /* synthetic */ Object call$2(ACallableS390S0100000_2 aCallableS390S0100000_2) {
        return ((Function0) aCallableS390S0100000_2.l0).invoke();
    }

    public static final /* synthetic */ Object call$3(ACallableS390S0100000_2 aCallableS390S0100000_2) {
        return ((Function0) aCallableS390S0100000_2.l0).invoke();
    }

    public static final /* synthetic */ Object call$4(ACallableS390S0100000_2 aCallableS390S0100000_2) {
        return ((Function0) aCallableS390S0100000_2.l0).invoke();
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            case 2:
                return call$2(this);
            case 3:
                return call$3(this);
            case 4:
                return call$4(this);
            case 5:
                return call$5(this);
            case 6:
                return call$6(this);
            default:
                return null;
        }
    }

    public static final Object call$0(ACallableS390S0100000_2 aCallableS390S0100000_2) {
        DownLoadUtils downLoadUtils = DownLoadUtils.LIZ;
        List list = (List) aCallableS390S0100000_2.l0;
        downLoadUtils.getClass();
        DownLoadUtils.LJI(list);
        return Unit.INSTANCE;
    }

    public static final Object call$1(ACallableS390S0100000_2 aCallableS390S0100000_2) {
        DownLoadUtils downLoadUtils = DownLoadUtils.LIZ;
        List list = (List) aCallableS390S0100000_2.l0;
        downLoadUtils.getClass();
        DownLoadUtils.LJI(list);
        return Unit.INSTANCE;
    }

    public static final Object call$6(ACallableS390S0100000_2 aCallableS390S0100000_2) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf((Activity) aCallableS390S0100000_2.l0, new Intent((Activity) aCallableS390S0100000_2.l0, (Class<?>) AntiAddictionTipActivity.class));
        return Unit.INSTANCE;
    }

    public static final Object call$5(ACallableS390S0100000_2 aCallableS390S0100000_2) {
        Iterator it = ((ArrayList) ((C580650MjE) aCallableS390S0100000_2.l0).LIZ).iterator();
        long jLIZ = 0;
        while (it.hasNext()) {
            jLIZ += ((C1433305cW) it.next()).LIZ(AttachmentType.ALL, true);
        }
        ArrayList arrayList = (ArrayList) ((C580650MjE) aCallableS390S0100000_2.l0).LIZ;
        if (arrayList.size() > 1) {
            CollectionsKt__MutableCollectionsJVMKt.sortWith(arrayList, new AComparatorS56S0000000_2(8));
        }
        return Long.valueOf(jLIZ);
    }

    public ACallableS390S0100000_2(Function0 function, int i) {
        this.$t = i;
        Intrinsics.checkNotNullParameter(function, "function");
        this.l0 = function;
    }

    public ACallableS390S0100000_2(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }
}
