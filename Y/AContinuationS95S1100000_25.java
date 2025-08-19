package Y;

import X.C1025390cgI;
import X.C1039703vE;
import X.C1103400ei7;
import X.C1107940epR;
import X.C1522770pcW;
import X.InterfaceC1102404Ct;
import X.InterfaceC1102640egt;
import X.InterfaceC1103330ei0;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import bolts.Continuation;
import bolts.Task;
import com.bytedance.android.ug.legacy.bargain.BargainNetworkHelper;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonObject;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.dylite_assistant.DyTriggerGuideType;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.ALambdaS986S0100000_50;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* loaded from: classes19.dex */
public class AContinuationS95S1100000_25 implements Continuation {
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
            case 2:
                return then$2(this, task);
            default:
                return null;
        }
    }

    public static final Object then$0(AContinuationS95S1100000_25 aContinuationS95S1100000_25, Task task) {
        BargainNetworkHelper.LJIIJ.put(aContinuationS95S1100000_25.s0, 1);
        String str = aContinuationS95S1100000_25.s0;
        Intrinsics.checkNotNull(str);
        C1522770pcW c1522770pcW = (C1522770pcW) aContinuationS95S1100000_25.l1;
        BargainNetworkHelper.LIZLLL(c1522770pcW, str, new ALambdaS986S0100000_50(c1522770pcW, 3));
        return Unit.INSTANCE;
    }

    public static final Object then$1(AContinuationS95S1100000_25 aContinuationS95S1100000_25, Task task) {
        BargainNetworkHelper.LJIIJ.put(aContinuationS95S1100000_25.s0, 2);
        String str = aContinuationS95S1100000_25.s0;
        Intrinsics.checkNotNull(str);
        C1522770pcW c1522770pcW = (C1522770pcW) aContinuationS95S1100000_25.l1;
        BargainNetworkHelper.LIZLLL(c1522770pcW, str, new ALambdaS986S0100000_50(c1522770pcW, 4));
        return Unit.INSTANCE;
    }

    public static final Object then$2(AContinuationS95S1100000_25 aContinuationS95S1100000_25, Task task) {
        String str;
        C1025390cgI c1025390cgI;
        C1039703vE.LIZ.getClass();
        ConcurrentHashMap<KClass<?>, Object> concurrentHashMap = C1039703vE.LIZIZ;
        Object obj = concurrentHashMap.get(Reflection.getOrCreateKotlinClass(InterfaceC1102640egt.class));
        if (obj == null) {
            CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("inject not found: ");
            sb.append(Reflection.getOrCreateKotlinClass(InterfaceC1102640egt.class).getQualifiedName());
            campaignLogger.e("CampaignServiceManager", StringBuilderCache.release(sb));
        }
        Object value = null;
        if (!(obj instanceof InterfaceC1102640egt)) {
            obj = null;
        }
        InterfaceC1103330ei0 interfaceC1103330ei0 = (InterfaceC1103330ei0) obj;
        if (interfaceC1103330ei0 != null && (c1025390cgI = (C1025390cgI) interfaceC1103330ei0.getValue()) != null) {
            str = c1025390cgI.LIZ;
        } else {
            str = null;
        }
        Object obj2 = concurrentHashMap.get(Reflection.getOrCreateKotlinClass(InterfaceC1102404Ct.class));
        if (obj2 == null) {
            CampaignLogger campaignLogger2 = CampaignLogger.INSTANCE;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("inject not found: ");
            sb2.append(Reflection.getOrCreateKotlinClass(InterfaceC1102404Ct.class).getQualifiedName());
            campaignLogger2.e("CampaignServiceManager", StringBuilderCache.release(sb2));
        }
        if (!(obj2 instanceof InterfaceC1102404Ct)) {
            obj2 = null;
        }
        InterfaceC1103330ei0 interfaceC1103330ei02 = (InterfaceC1103330ei0) obj2;
        if (interfaceC1103330ei02 != null) {
            value = interfaceC1103330ei02.getValue();
        }
        boolean zIsAtLeast = ((FragmentActivity) aContinuationS95S1100000_25.l1).getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.RESUMED);
        String str2 = aContinuationS95S1100000_25.s0;
        if (str2 != null && str2.length() != 0 && str != null && str.length() != 0 && Intrinsics.areEqual(aContinuationS95S1100000_25.s0, str) && Intrinsics.areEqual(value, Boolean.TRUE) && zIsAtLeast) {
            ALog.i("PendantGuideManager", "tryShowPendantGuide");
            C1107940epR c1107940epR = C1107940epR.LIZIZ;
            AFLambdaS383S0000000_25 aFLambdaS383S0000000_25 = AFLambdaS383S0000000_25.get$arr$(607);
            AFLambdaS356S0000000_4 aFLambdaS356S0000000_4 = AFLambdaS356S0000000_4.get$arr$(630);
            if (C1103400ei7.LIZJ.length() == 0) {
                JsonObject jsonObject = new JsonObject();
                jsonObject.addProperty("trigger_guide_type", DyTriggerGuideType.WATCH_VIDEO_STOP.getType());
                String string = jsonObject.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                C1103400ei7.LIZJ = string;
            }
            c1107940epR.doRequest(aFLambdaS383S0000000_25, aFLambdaS356S0000000_4, C1103400ei7.LIZJ);
        }
        return Unit.INSTANCE;
    }

    public AContinuationS95S1100000_25(Object obj, String str, int i) {
        this.$t = i;
        this.l1 = obj;
        this.s0 = str;
    }
}
