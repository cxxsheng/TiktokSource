package X;

import android.util.TypedValue;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.mate.add.MateButton;
import com.ss.android.ugc.aweme.socialrelation.relation.mate.operate.AddMateExtraParams;
import com.ss.android.ugc.aweme.userview.mate.AddMateStateType;
import com.ss.android.ugc.aweme.utils.RelationLog;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS31S0600000_38;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.10iz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19366610iz {
    public static final int LIZ = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 20, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));

    public static void LIZIZ(AddMateStateType stateType, String uid) {
        String str;
        Intrinsics.checkNotNullParameter(stateType, "stateType");
        Intrinsics.checkNotNullParameter(uid, "uid");
        RelationLog.i("Social_Relation_AddMateUtils", "mobAddFriendButtonShow called with stateType: " + stateType + ", uid: " + uid);
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        int i = C19366810j1.LIZ[stateType.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    str = "";
                } else {
                    str = "applied";
                }
            } else {
                str = "add_pass";
            }
        } else {
            str = "add_friend";
        }
        eventMapBuilderNewBuilder.appendParam("status", str);
        eventMapBuilderNewBuilder.appendParam("to_user_id", uid);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("face_add_friend_btn_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.userview.mate.AddMateUtils", "com.ss.android.ugc.aweme.userview.mate.AddMateUtils", "mobAddFriendButtonShow", "(Lcom/ss/android/ugc/aweme/userview/mate/AddMateStateType;Ljava/lang/String;)V", "0");
    }

    public static boolean LIZJ(MateButton mateButton, AddMateStateType addMateStateType, C19366110iu c19366110iu, Function0 function0) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("needReportState called with addMateButton: ");
        sb.append(mateButton);
        sb.append(", lastReportState: ");
        sb.append(addMateStateType);
        sb.append(", state: ");
        sb.append(c19366110iu);
        RelationLog.i("Social_Relation_AddMateUtils", StringBuilderCache.release(sb));
        boolean z = true;
        if (function0 == null || !((Boolean) function0.invoke()).booleanValue() || ((mateButton == null || mateButton.getVisibility() != 0 || c19366110iu.LIZIZ == c19366110iu.LIZJ) && (c19366110iu.LIZIZ != c19366110iu.LIZJ || mateButton == null || mateButton.getVisibility() != 0 || addMateStateType == c19366110iu.LIZIZ))) {
            z = false;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("needReportState result: ");
        sb2.append(z);
        RelationLog.i("Social_Relation_AddMateUtils", StringBuilderCache.release(sb2));
        return z;
    }

    public static InterfaceC19374710kI LIZ(C19368510jI c19368510jI, MateButton addMateButton, AddMateExtraParams extraParams, C1382220lxp c1382220lxp, Function1 onStateChangedListener, Function0 function0) {
        Intrinsics.checkNotNullParameter(addMateButton, "addMateButton");
        Intrinsics.checkNotNullParameter(extraParams, "extraParams");
        Intrinsics.checkNotNullParameter(onStateChangedListener, "onStateChangedListener");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("createAddMateComponent called with componentContext: ");
        sb.append(c19368510jI);
        sb.append(", addMateButton: ");
        sb.append(addMateButton);
        sb.append(", extraParams: ");
        sb.append(extraParams);
        RelationLog.i("Social_Relation_AddMateUtils", StringBuilderCache.release(sb));
        return C19369010jN.LIZ(c19368510jI, new ALambdaS31S0600000_38(extraParams, (AddMateExtraParams) null, (Function0<Unit>) c1382220lxp, (InterfaceC19312310aE) addMateButton, (MateButton) onStateChangedListener, (Function1<? super C19366110iu, Unit>) function0, (Function0<Boolean>) 2));
    }
}
