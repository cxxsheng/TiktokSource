package Y;

import X.C0VCP;
import X.C0VII;
import X.C148300ak;
import X.C783220UhB;
import X.C798510VDy;
import X.C801500VPl;
import android.content.Context;
import android.os.Bundle;
import androidx.lifecycle.LifecycleOwner;
import bolts.Continuation;
import bolts.Task;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment;
import com.ss.android.ugc.aweme.account.business.common.BaseLoginMethod;
import com.ss.android.ugc.aweme.account.business.common.LoginMethodManager;
import com.ss.android.ugc.aweme.account.business.common.LoginMethodName;
import com.ss.android.ugc.aweme.account.business.trusted.TrustedEnv2;
import com.ss.android.ugc.aweme.account.business.trusted.experiments.TrustedEnvStrategyExperiment;
import com.ss.android.ugc.aweme.account.log.AccountLog;
import com.ss.android.ugc.aweme.account.model.CommonUserInfo;
import com.ss.android.ugc.aweme.account.utils.AccountIntegratedMobUtils;
import com.ss.android.ugc.aweme.user.trusted.TrustUserResponseModel;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS492S0200000_19;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes13.dex */
public class AContinuationS71S0400000_19 implements Continuation {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;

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

    public static final Object then$0(AContinuationS71S0400000_19 aContinuationS71S0400000_19, Task task) {
        Bundle bundle = (Bundle) aContinuationS71S0400000_19.l0;
        if (bundle == null || !bundle.getBoolean("multi_account_push")) {
            ((Bundle) aContinuationS71S0400000_19.l1).putString("switch_account_toast", ((Context) aContinuationS71S0400000_19.l2).getString(R.string.__res_0x7f11870a, ((C801500VPl) aContinuationS71S0400000_19.l3).LJFF()));
        }
        return Unit.INSTANCE;
    }

    public static final Object then$1(AContinuationS71S0400000_19 aContinuationS71S0400000_19, Task task) {
        BaseLoginMethod baseLoginMethod;
        boolean z;
        int i;
        Object next;
        long jLongValue;
        Bundle bundle = new Bundle();
        ALambdaS492S0200000_19 aLambdaS492S0200000_19 = new ALambdaS492S0200000_19((Function1) aContinuationS71S0400000_19.l3, (Function1<? super Bundle, Unit>) bundle, (Bundle) 57);
        String str = "";
        if (TrustedEnv2.LIZ) {
            BaseLoginMethod baseLoginMethod2 = (BaseLoginMethod) CollectionsKt___CollectionsKt.firstOrNull(LoginMethodManager.LJ(true));
            if (baseLoginMethod2 == null) {
                baseLoginMethod2 = new BaseLoginMethod("", LoginMethodName.DEFAULT, new CommonUserInfo("", "", ""), new Date(System.currentTimeMillis() + 2592000000L));
            }
            bundle.putParcelable("bundle_last_login_method", baseLoginMethod2);
            LifecycleOwner lifecycleOwner = (LifecycleOwner) aContinuationS71S0400000_19.l0;
            List list = (List) aContinuationS71S0400000_19.l1;
            Function0 function0 = (Function0) aContinuationS71S0400000_19.l2;
            BaseLoginMethod baseLoginMethod3 = (BaseLoginMethod) bundle.getParcelable("bundle_last_login_method");
            if (baseLoginMethod3 == null) {
                baseLoginMethod3 = new BaseLoginMethod("", LoginMethodName.DEFAULT, new CommonUserInfo("", "", ""), new Date(System.currentTimeMillis() + 2592000000L));
            }
            BaseAccountFlowFragment baseAccountFlowFragmentLIZJ = TrustedEnv2.LIZJ(bundle, baseLoginMethod3);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("trustUserFilterList is ");
            sb.append(list);
            AccountLog.LIZJ("TrustedEnv2", StringBuilderCache.release(sb));
            List listLJ = LoginMethodManager.LJ(true);
            ArrayList arrayList = new ArrayList();
            for (Object obj : listLJ) {
                BaseLoginMethod baseLoginMethod4 = (BaseLoginMethod) obj;
                Lazy lazy = TrustedEnvStrategyExperiment.LIZ;
                if (!TrustedEnvStrategyExperiment.LIZIZ(baseLoginMethod4.getSecUid()) && !list.contains(baseLoginMethod4.getSecUid())) {
                    arrayList.add(obj);
                }
            }
            AccountIntegratedMobUtils.LJIILJJIL(new C0VCP("TrustEnvLoginMethod", "fetch", TrustedEnv2.LIZIZ, list.size(), Integer.valueOf(arrayList.size()), 0, false, 224));
            TrustedEnv2.LJ(arrayList);
            if (arrayList.isEmpty()) {
                AccountLog.LIZJ("TrustedEnv2", "lastLoginMethods is empty");
                aLambdaS492S0200000_19.invoke(baseAccountFlowFragmentLIZJ);
                AccountIntegratedMobUtils.LJIILJJIL(new C0VCP("TrustEnvLoginMethod", "end", TrustedEnv2.LIZIZ, list.size(), (Integer) 0, 0, false, 224));
            } else {
                C798510VDy c798510VDy = C798510VDy.LIZ;
                if (c798510VDy.LJI()) {
                    ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        arrayList2.add(((BaseLoginMethod) it.next()).getSecUid());
                    }
                    List<TrustUserResponseModel> listLJFF = c798510VDy.LJFF(arrayList2);
                    ArrayList arrayList3 = new ArrayList();
                    for (Object obj2 : listLJFF) {
                        TrustUserResponseModel trustUserResponseModel = (TrustUserResponseModel) obj2;
                        Lazy lazy2 = TrustedEnvStrategyExperiment.LIZ;
                        String strLIZLLL = trustUserResponseModel.LIZLLL();
                        if (strLIZLLL == null) {
                            strLIZLLL = "";
                        }
                        if (!TrustedEnvStrategyExperiment.LIZIZ(strLIZLLL) && !CollectionsKt___CollectionsKt.contains(list, trustUserResponseModel.LIZLLL())) {
                            arrayList3.add(obj2);
                        }
                    }
                    Iterator it2 = arrayList3.iterator();
                    while (it2.hasNext()) {
                        TrustUserResponseModel trustUserResponseModel2 = (TrustUserResponseModel) it2.next();
                        Iterator it3 = arrayList.iterator();
                        while (true) {
                            if (it3.hasNext()) {
                                next = it3.next();
                                if (Intrinsics.areEqual(trustUserResponseModel2.LIZLLL(), ((BaseLoginMethod) next).getSecUid())) {
                                    break;
                                }
                            } else {
                                next = null;
                                break;
                            }
                        }
                        BaseLoginMethod baseLoginMethod5 = (BaseLoginMethod) next;
                        if (baseLoginMethod5 != null) {
                            long loginTime = baseLoginMethod5.getLoginTime();
                            Long lLIZJ = trustUserResponseModel2.LIZJ();
                            if (lLIZJ != null) {
                                jLongValue = lLIZJ.longValue();
                            } else {
                                jLongValue = 0;
                            }
                            trustUserResponseModel2.LJI(Long.valueOf(Math.max(loginTime, jLongValue)));
                        }
                    }
                    AccountLog.LIZJ("TrustedEnv2", "trustedUsers is " + arrayList3);
                    if (!arrayList3.isEmpty()) {
                        aLambdaS492S0200000_19.invoke(TrustedEnv2.LIZ(bundle, arrayList3, arrayList));
                    } else {
                        int i2 = C148300ak.LIZ;
                        aLambdaS492S0200000_19.invoke(baseAccountFlowFragmentLIZJ);
                    }
                    AccountIntegratedMobUtils.LJIILJJIL(new C0VCP("TrustEnvLoginMethod", "end", TrustedEnv2.LIZIZ, list.size(), Integer.valueOf(arrayList.size()), arrayList3.size(), true, 128));
                    AccountIntegratedMobUtils.LJI(arrayList3.size(), true, false, false);
                } else {
                    int i3 = C148300ak.LIZ;
                    if (function0 != null) {
                        function0.invoke();
                    }
                    TrustedEnv2.LIZIZ(lifecycleOwner, arrayList, TrustedEnv2.LIZLLL(lifecycleOwner, bundle, baseAccountFlowFragmentLIZJ, arrayList, list, aLambdaS492S0200000_19));
                }
            }
        } else {
            List listLJ2 = LoginMethodManager.LJ(false);
            if (!(!listLJ2.isEmpty()) || (baseLoginMethod = (BaseLoginMethod) listLJ2.get(0)) == null) {
                baseLoginMethod = new BaseLoginMethod("", LoginMethodName.DEFAULT, new CommonUserInfo("", "", ""), new Date(System.currentTimeMillis() + 2592000000L));
            }
            bundle.putParcelable("bundle_last_login_method", baseLoginMethod);
            LifecycleOwner owner = (LifecycleOwner) aContinuationS71S0400000_19.l0;
            Function0 function02 = (Function0) aContinuationS71S0400000_19.l2;
            Intrinsics.checkNotNullParameter(owner, "owner");
            BaseLoginMethod baseLoginMethod6 = (BaseLoginMethod) bundle.getParcelable("bundle_last_login_method");
            if (baseLoginMethod6 == null) {
                baseLoginMethod6 = new BaseLoginMethod("", LoginMethodName.DEFAULT, new CommonUserInfo("", "", ""), new Date(System.currentTimeMillis() + 2592000000L));
            }
            TrustedEnv2.LJ(CollectionsKt__CollectionsJVMKt.listOf(baseLoginMethod6));
            BaseAccountFlowFragment baseAccountFlowFragmentLIZJ2 = TrustedEnv2.LIZJ(bundle, baseLoginMethod6);
            Lazy lazy3 = TrustedEnvStrategyExperiment.LIZ;
            if (TrustedEnvStrategyExperiment.LIZIZ(baseLoginMethod6.getSecUid())) {
                AccountLog.LIZJ("TrustedEnv2", "switch: inFrozenTime");
                aLambdaS492S0200000_19.invoke(baseAccountFlowFragmentLIZJ2);
            } else {
                LoginMethodManager.LIZ.getClass();
                String strLIZIZ = ((C0VII) C783220UhB.LIZ(AppContextManager.INSTANCE.getApplicationContext(), C0VII.class)).LIZIZ();
                if (strLIZIZ != null) {
                    str = strLIZIZ;
                }
                if (str.length() > 0 && !StringsKt__StringsJVMKt.equals(str, "[]", true)) {
                    z = true;
                } else {
                    z = false;
                }
                boolean z2 = !z;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("Has login records: ");
                sb2.append(!z2);
                AccountLog.LIZJ("TrustedEnv2", StringBuilderCache.release(sb2));
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("Finding cache for: ");
                sb3.append(baseLoginMethod6.getSecUid());
                AccountLog.LIZJ("TrustedEnv2", StringBuilderCache.release(sb3));
                if (!z2 && baseLoginMethod6.isEmpty()) {
                    aLambdaS492S0200000_19.invoke(baseAccountFlowFragmentLIZJ2);
                } else {
                    C798510VDy c798510VDy2 = C798510VDy.LIZ;
                    if (c798510VDy2.LJI()) {
                        TrustUserResponseModel trustUserResponseModelLJ = c798510VDy2.LJ(baseLoginMethod6.getSecUid());
                        if (trustUserResponseModelLJ != null) {
                            aLambdaS492S0200000_19.invoke(TrustedEnv2.LIZ(bundle, CollectionsKt__CollectionsJVMKt.listOf(trustUserResponseModelLJ), CollectionsKt__CollectionsJVMKt.listOf(baseLoginMethod6)));
                        } else {
                            AccountLog.LIZJ("TrustedEnv2", "no cache");
                            int i4 = C148300ak.LIZ;
                            aLambdaS492S0200000_19.invoke(baseAccountFlowFragmentLIZJ2);
                        }
                        if (trustUserResponseModelLJ == null) {
                            i = 0;
                        } else {
                            i = 1;
                        }
                        AccountIntegratedMobUtils.LJI(i, true, false, false);
                    } else {
                        int i5 = C148300ak.LIZ;
                        if (function02 != null) {
                            function02.invoke();
                        }
                        TrustedEnv2.LIZIZ(owner, CollectionsKt__CollectionsJVMKt.listOf(baseLoginMethod6), TrustedEnv2.LIZLLL(owner, bundle, baseAccountFlowFragmentLIZJ2, CollectionsKt__CollectionsJVMKt.listOf(baseLoginMethod6), CollectionsKt__CollectionsKt.emptyList(), aLambdaS492S0200000_19));
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }

    public AContinuationS71S0400000_19(Object obj, Object obj2, Object obj3, Object obj4, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
        this.l2 = obj3;
        this.l3 = obj4;
    }
}
