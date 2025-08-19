package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.legacy.bargain.BargainServiceImpl;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.web.jsbridge.IESJsBridge;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0pcV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1522760pcV extends BaseCommonJavaMethod {
    @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1522760pcV(IESJsBridge iesJsBridge) {
        super(iesJsBridge);
        Intrinsics.checkNotNullParameter(iesJsBridge, "iesJsBridge");
    }

    @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod
    public final void handle(JSONObject jSONObject, BaseCommonJavaMethod.IReturn iReturn) {
        if (jSONObject != null) {
            try {
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                C1506460pCD c1506460pCD = (C1506460pCD) new Gson().fromJson(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, C1506460pCD.class);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("jsb data: ");
                sb.append(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                ALog.e("bargain_count_down", StringBuilderCache.release(sb));
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("activity_name: ");
                sb2.append(c1506460pCD.LIZ());
                ALog.e("bargain_count_down", StringBuilderCache.release(sb2));
                List<C1522770pcW> listLIZIZ = c1506460pCD.LIZIZ();
                if (listLIZIZ != null) {
                    ArrayList arrayList = new ArrayList();
                    for (C1522770pcW c1522770pcW : listLIZIZ) {
                        long jLJIIIIZZ = c1522770pcW.LJIIIIZZ() * 1000;
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append(c1522770pcW.LJI());
                        sb3.append(AccountProxyService.get().userService().getCurUserId());
                        sb3.append(c1522770pcW.LIZIZ());
                        String taskName = StringBuilderCache.release(sb3);
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append(AccountProxyService.get().userService().getCurUserId());
                        sb4.append('_');
                        sb4.append(c1522770pcW.LJFF());
                        String taskKey = StringBuilderCache.release(sb4);
                        String title = c1522770pcW.LJIIIZ();
                        String sub_title = c1522770pcW.LJ();
                        String btn_title = c1522770pcW.LIZ();
                        int iLJII = c1522770pcW.LJII();
                        String token = c1522770pcW.LJIIJ();
                        long jLIZLLL = c1522770pcW.LIZLLL();
                        long jLIZIZ = c1522770pcW.LIZIZ();
                        Intrinsics.checkNotNullParameter(taskKey, "taskKey");
                        Intrinsics.checkNotNullParameter(title, "title");
                        Intrinsics.checkNotNullParameter(sub_title, "sub_title");
                        Intrinsics.checkNotNullParameter(btn_title, "btn_title");
                        Intrinsics.checkNotNullParameter(taskName, "taskName");
                        Intrinsics.checkNotNullParameter(token, "token");
                        arrayList.add(new C1522770pcW(taskKey, title, sub_title, btn_title, taskName, iLJII, token, jLIZLLL, jLIZIZ, jLJIIIIZZ));
                    }
                    BargainServiceImpl.LIZIZ.getValue().LIZ(CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList));
                    if (iReturn != null) {
                        iReturn.onSuccess("{\"data\": \"success\",\"code\":1 }", 1, "success");
                        if (Unit.INSTANCE != null) {
                            return;
                        }
                    } else {
                        return;
                    }
                }
                if (iReturn != null) {
                    iReturn.onFailed(0, "error");
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.ug.leg.bar1.fe.bar14", "h", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                if (iReturn != null) {
                    iReturn.onFailed(0, "error");
                }
            }
        }
    }
}
