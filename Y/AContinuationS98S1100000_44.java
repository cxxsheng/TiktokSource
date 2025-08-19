package Y;

import X.C15M0;
import X.C1831060xdl;
import X.C18JC;
import X.C20719515vi;
import X.C21569919Mw;
import android.app.Application;
import bolts.Continuation;
import bolts.Task;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.statisticlogger.DeviceidManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.qrcode.plugin.api.DecodeResult;
import com.ss.android.ugc.aweme.sandbox.data.DevelopApp;
import com.ss.android.ugc.aweme.sandbox.net.DevelopAppList;
import com.tt.miniapp.debug.DebugSettingHelper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;

/* loaded from: classes40.dex */
public class AContinuationS98S1100000_44 implements Continuation {
    public final int $t;
    public Object l1;
    public String s0;

    @Override // bolts.Continuation
    public final Object then(Task task) {
        switch (this.$t) {
            case 0:
                return then$0(this, task);
            case 1:
                return then$1(this, task);
            default:
                return null;
        }
    }

    public static final Object then$0(AContinuationS98S1100000_44 aContinuationS98S1100000_44, Task task) {
        DecodeResult decodeResult = (DecodeResult) task.getResult();
        if (decodeResult.getStatus() == 0) {
            Function1 function1 = (Function1) aContinuationS98S1100000_44.l1;
            String str = aContinuationS98S1100000_44.s0;
            String result = decodeResult.getResult();
            if (result == null) {
                result = "";
            }
            function1.invoke(new C20719515vi(0, 119, str, result));
        } else {
            ((Function1) aContinuationS98S1100000_44.l1).invoke(C18JC.LIZ(aContinuationS98S1100000_44.s0, decodeResult.getMessage()));
        }
        return Unit.INSTANCE;
    }

    public static final Object then$1(AContinuationS98S1100000_44 aContinuationS98S1100000_44, Task task) {
        if (task != null && task.getResult() != null) {
            DevelopAppList developAppList = (DevelopAppList) task.getResult();
            int code = developAppList.getCode();
            if (code == 0) {
                List<DevelopApp> data = developAppList.getData();
                if (data == null) {
                    data = new ArrayList<>();
                }
                boolean z = false;
                if (!data.isEmpty()) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("update develop app from ");
                    sb.append(aContinuationS98S1100000_44.s0);
                    sb.append(" success, size = ");
                    sb.append(data.size());
                    ALog.i("DevelopManager", StringBuilderCache.release(sb));
                    C1831060xdl c1831060xdl = ((C21569919Mw) aContinuationS98S1100000_44.l1).LIZLLL.get(C21569919Mw.LJI());
                    ArrayList arrayList = new ArrayList();
                    if (c1831060xdl != null) {
                        List<DevelopApp> list = c1831060xdl.LIZJ;
                        arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                        Iterator<T> it = list.iterator();
                        while (it.hasNext()) {
                            arrayList.add(((DevelopApp) it.next()).getAppId());
                        }
                    }
                    ((C21569919Mw) aContinuationS98S1100000_44.l1).getClass();
                    String strLJI = C21569919Mw.LJI();
                    ((C21569919Mw) aContinuationS98S1100000_44.l1).getClass();
                    C1831060xdl c1831060xdl2 = new C1831060xdl(strLJI, DeviceidManager.INSTANCE.tryGetDeviceId(), data);
                    boolean z2 = !((ArrayList) c1831060xdl2.LIZIZ()).isEmpty();
                    ((C21569919Mw) aContinuationS98S1100000_44.l1).LIZLLL.put(C21569919Mw.LJI(), c1831060xdl2);
                    C21569919Mw c21569919Mw = (C21569919Mw) aContinuationS98S1100000_44.l1;
                    Application application = ApplicationHolder.getApplication();
                    c21569919Mw.getClass();
                    C21569919Mw.LJIIJ(application);
                    ((C21569919Mw) aContinuationS98S1100000_44.l1).LJIIL(ApplicationHolder.getApplication(), false, false, false);
                    for (DevelopApp developApp : data) {
                        arrayList.remove(developApp.getAppId());
                        C21569919Mw c21569919Mw2 = (C21569919Mw) aContinuationS98S1100000_44.l1;
                        Application application2 = ApplicationHolder.getApplication();
                        String appId = developApp.getAppId();
                        c21569919Mw2.getClass();
                        C21569919Mw.LJIIJJI(application2, appId, true, false);
                    }
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        String str = (String) it2.next();
                        DebugSettingHelper.geDebugConsoleSp(ApplicationHolder.getApplication()).edit().remove(str).apply();
                        DebugSettingHelper.getSpecificVersionSp(ApplicationHolder.getApplication()).edit().remove(str).apply();
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("update bind info:");
                    sb2.append(c1831060xdl2);
                    ALog.d("DevelopManager", StringBuilderCache.release(sb2));
                    z = z2;
                } else {
                    ((C21569919Mw) aContinuationS98S1100000_44.l1).LIZ(ApplicationHolder.getApplication());
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("update develop app from ");
                    sb3.append(aContinuationS98S1100000_44.s0);
                    sb3.append(" success, size = 0");
                    ALog.i("DevelopManager", StringBuilderCache.release(sb3));
                }
                while (((C21569919Mw) aContinuationS98S1100000_44.l1).LJ.peek() != null) {
                    C15M0 c15m0Poll = ((C21569919Mw) aContinuationS98S1100000_44.l1).LJ.poll();
                    if (c15m0Poll != null) {
                        c15m0Poll.LIZ(data, z);
                    }
                }
                return null;
            }
            while (((C21569919Mw) aContinuationS98S1100000_44.l1).LJ.peek() != null) {
                C15M0 c15m0Poll2 = ((C21569919Mw) aContinuationS98S1100000_44.l1).LJ.poll();
                if (c15m0Poll2 != null) {
                    c15m0Poll2.onFail(code, developAppList.getMsg());
                }
            }
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("update develop app from ");
            sb4.append(aContinuationS98S1100000_44.s0);
            sb4.append(" fail, errCode = ");
            sb4.append(code);
            sb4.append(", errMsg = ");
            sb4.append(developAppList.getMsg());
            ALog.e("DevelopManager", StringBuilderCache.release(sb4));
            return null;
        }
        ALog.e("DevelopManager", "get develop list, task or result is null");
        while (((C21569919Mw) aContinuationS98S1100000_44.l1).LJ.peek() != null) {
            C15M0 c15m0Poll3 = ((C21569919Mw) aContinuationS98S1100000_44.l1).LJ.poll();
            if (c15m0Poll3 != null) {
                c15m0Poll3.onFail(-1, "get develop list result fail");
            }
        }
        return null;
    }

    public AContinuationS98S1100000_44(Object obj, String str, int i) {
        this.$t = i;
        this.l1 = obj;
        this.s0 = str;
    }
}
