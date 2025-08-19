package Y;

import androidx.core.view.MotionEventCompat;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.account.api.call.BaseApiResponse;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.account.business.multiaccounts.MultiAccountsDataManager;
import com.ss.android.ugc.aweme.account.business.multiaccounts.ebusiness.EBusinessMultiAccountsManagerActivity;
import com.ss.android.ugc.aweme.account.business.network.transformer.VerifyFaceLiveTransformer;
import com.ss.android.ugc.aweme.account.log.AccountLog;
import com.ss.android.ugc.aweme.account.network.NetworkProxyAccount;
import com.ss.android.ugc.aweme.account.service.VerifyFaceLiveResponse;
import com.ss.android.ugc.aweme.commerce.sdk.hostimpl.store.ECStoreHostService;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import io.reactivex.functions.Function;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;
import org.reactivestreams.Publisher;

/* loaded from: classes13.dex */
public class AFunctionS452S0100000_19 implements Function {
    public final int $t;
    public Object l0;

    public static final /* synthetic */ Object apply$0(AFunctionS452S0100000_19 aFunctionS452S0100000_19, Object obj) {
        return ((Function1) aFunctionS452S0100000_19.l0).invoke(obj);
    }

    public static final /* synthetic */ Object apply$10(AFunctionS452S0100000_19 aFunctionS452S0100000_19, Object obj) {
        return ((Function1) aFunctionS452S0100000_19.l0).invoke(obj);
    }

    public static final /* synthetic */ Object apply$11(AFunctionS452S0100000_19 aFunctionS452S0100000_19, Object obj) {
        return ((Function1) aFunctionS452S0100000_19.l0).invoke(obj);
    }

    public static final /* synthetic */ Object apply$12(AFunctionS452S0100000_19 aFunctionS452S0100000_19, Object obj) {
        return ((Function1) aFunctionS452S0100000_19.l0).invoke(obj);
    }

    public static final /* synthetic */ Object apply$13(AFunctionS452S0100000_19 aFunctionS452S0100000_19, Object obj) {
        return ((Function1) aFunctionS452S0100000_19.l0).invoke(obj);
    }

    public static final /* synthetic */ Object apply$14(AFunctionS452S0100000_19 aFunctionS452S0100000_19, Object obj) {
        return ((Function1) aFunctionS452S0100000_19.l0).invoke(obj);
    }

    public static final /* synthetic */ Object apply$15(AFunctionS452S0100000_19 aFunctionS452S0100000_19, Object obj) {
        return ((Function1) aFunctionS452S0100000_19.l0).invoke(obj);
    }

    public static final /* synthetic */ Object apply$16(AFunctionS452S0100000_19 aFunctionS452S0100000_19, Object obj) {
        return ((Function1) aFunctionS452S0100000_19.l0).invoke(obj);
    }

    public static final /* synthetic */ Object apply$17(AFunctionS452S0100000_19 aFunctionS452S0100000_19, Object obj) {
        return ((Function1) aFunctionS452S0100000_19.l0).invoke(obj);
    }

    public static final /* synthetic */ Object apply$18(AFunctionS452S0100000_19 aFunctionS452S0100000_19, Object obj) {
        return ((Function1) aFunctionS452S0100000_19.l0).invoke(obj);
    }

    public static final /* synthetic */ Object apply$19(AFunctionS452S0100000_19 aFunctionS452S0100000_19, Object obj) {
        return ((Function1) aFunctionS452S0100000_19.l0).invoke(obj);
    }

    public static final /* synthetic */ Object apply$20(AFunctionS452S0100000_19 aFunctionS452S0100000_19, Object obj) {
        return ((Function1) aFunctionS452S0100000_19.l0).invoke(obj);
    }

    public static final /* synthetic */ Object apply$21(AFunctionS452S0100000_19 aFunctionS452S0100000_19, Object obj) {
        return ((Function1) aFunctionS452S0100000_19.l0).invoke(obj);
    }

    public static final /* synthetic */ Object apply$22(AFunctionS452S0100000_19 aFunctionS452S0100000_19, Object obj) {
        return ((Function1) aFunctionS452S0100000_19.l0).invoke(obj);
    }

    public static final /* synthetic */ Object apply$23(AFunctionS452S0100000_19 aFunctionS452S0100000_19, Object obj) {
        return ((Function1) aFunctionS452S0100000_19.l0).invoke(obj);
    }

    public static final /* synthetic */ Object apply$24(AFunctionS452S0100000_19 aFunctionS452S0100000_19, Object obj) {
        return ((Function1) aFunctionS452S0100000_19.l0).invoke(obj);
    }

    public static final /* synthetic */ Object apply$25(AFunctionS452S0100000_19 aFunctionS452S0100000_19, Object obj) {
        return ((Function1) aFunctionS452S0100000_19.l0).invoke(obj);
    }

    public static final /* synthetic */ Object apply$26(AFunctionS452S0100000_19 aFunctionS452S0100000_19, Object obj) {
        return ((Function1) aFunctionS452S0100000_19.l0).invoke(obj);
    }

    public static final /* synthetic */ Object apply$27(AFunctionS452S0100000_19 aFunctionS452S0100000_19, Object obj) {
        return ((Function1) aFunctionS452S0100000_19.l0).invoke(obj);
    }

    public static final /* synthetic */ Object apply$28(AFunctionS452S0100000_19 aFunctionS452S0100000_19, Object obj) {
        return ((Function1) aFunctionS452S0100000_19.l0).invoke(obj);
    }

    public static final /* synthetic */ Object apply$29(AFunctionS452S0100000_19 aFunctionS452S0100000_19, Object obj) {
        return ((Function1) aFunctionS452S0100000_19.l0).invoke(obj);
    }

    public static final /* synthetic */ Object apply$3(AFunctionS452S0100000_19 aFunctionS452S0100000_19, Object obj) {
        return ((Function1) aFunctionS452S0100000_19.l0).invoke(obj);
    }

    public static final /* synthetic */ Object apply$30(AFunctionS452S0100000_19 aFunctionS452S0100000_19, Object obj) {
        return ((Function1) aFunctionS452S0100000_19.l0).invoke(obj);
    }

    public static final /* synthetic */ Object apply$31(AFunctionS452S0100000_19 aFunctionS452S0100000_19, Object obj) {
        return ((Function1) aFunctionS452S0100000_19.l0).invoke(obj);
    }

    public static final /* synthetic */ Object apply$4(AFunctionS452S0100000_19 aFunctionS452S0100000_19, Object obj) {
        return ((Function1) aFunctionS452S0100000_19.l0).invoke(obj);
    }

    public static final /* synthetic */ Object apply$6(AFunctionS452S0100000_19 aFunctionS452S0100000_19, Object obj) {
        return ((Function1) aFunctionS452S0100000_19.l0).invoke(obj);
    }

    public static final /* synthetic */ Object apply$7(AFunctionS452S0100000_19 aFunctionS452S0100000_19, Object obj) {
        return ((Function1) aFunctionS452S0100000_19.l0).invoke(obj);
    }

    public static final /* synthetic */ Object apply$8(AFunctionS452S0100000_19 aFunctionS452S0100000_19, Object obj) {
        return ((Function1) aFunctionS452S0100000_19.l0).invoke(obj);
    }

    @Override // io.reactivex.functions.Function
    public final /* synthetic */ Object apply(Object obj) {
        switch (this.$t) {
            case 0:
                return apply$0(this, obj);
            case 1:
                return apply$1(this, obj);
            case 2:
                return apply$2(this, obj);
            case 3:
                return apply$3(this, obj);
            case 4:
                return apply$4(this, obj);
            case 5:
                return apply$5(this, obj);
            case 6:
                return apply$6(this, obj);
            case 7:
                return apply$7(this, obj);
            case 8:
                return apply$8(this, obj);
            case 9:
                return apply$9(this, obj);
            case 10:
                return apply$10(this, obj);
            case 11:
                return apply$11(this, obj);
            case 12:
                return apply$12(this, obj);
            case 13:
                return apply$13(this, obj);
            case 14:
                return apply$14(this, obj);
            case 15:
                return apply$15(this, obj);
            case 16:
                return apply$16(this, obj);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return apply$17(this, obj);
            case 18:
                return apply$18(this, obj);
            case 19:
                return apply$19(this, obj);
            case 20:
                return apply$20(this, obj);
            case 21:
                return apply$21(this, obj);
            case MotionEventCompat.AXIS_GAS /* 22 */:
                return apply$22(this, obj);
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                return apply$23(this, obj);
            case 24:
                return apply$24(this, obj);
            case MotionEventCompat.AXIS_TILT /* 25 */:
                return apply$25(this, obj);
            case 26:
                return apply$26(this, obj);
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                return apply$27(this, obj);
            case 28:
                return apply$28(this, obj);
            case 29:
                return apply$29(this, obj);
            case 30:
                return apply$30(this, obj);
            case 31:
                return apply$31(this, obj);
            case 32:
                return apply$32(this, obj);
            default:
                return null;
        }
    }

    public AFunctionS452S0100000_19(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final Object apply$1(AFunctionS452S0100000_19 aFunctionS452S0100000_19, Object p0) {
        Function1 function1 = (Function1) aFunctionS452S0100000_19.l0;
        Intrinsics.checkNotNullParameter(p0, "p0");
        return function1.invoke(p0);
    }

    public static final Object apply$32(AFunctionS452S0100000_19 aFunctionS452S0100000_19, Object p0) {
        Function1 function1 = (Function1) aFunctionS452S0100000_19.l0;
        Intrinsics.checkNotNullParameter(p0, "p0");
        return function1.invoke(p0);
    }

    public AFunctionS452S0100000_19(ECStoreHostService.AnonymousClass1 function, int i) {
        this.$t = i;
        Intrinsics.checkNotNullParameter(function, "function");
        this.l0 = function;
    }

    public static final Object apply$2(AFunctionS452S0100000_19 aFunctionS452S0100000_19, Object obj) {
        final List localData = (List) obj;
        Intrinsics.checkNotNullParameter(localData, "localData");
        final EBusinessMultiAccountsManagerActivity eBusinessMultiAccountsManagerActivity = (EBusinessMultiAccountsManagerActivity) aFunctionS452S0100000_19.l0;
        return new Publisher() { // from class: X.0VQT
            @Override // org.reactivestreams.Publisher
            public final void subscribe(final InterfaceC1631510sRu<? super List<C801500VPl>> interfaceC1631510sRu) {
                interfaceC1631510sRu.onNext(localData);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("本地有");
                sb.append(localData.size());
                sb.append("个用户");
                AccountLog.LIZJ("EBusinessMultiAccountsManagerActivity", StringBuilderCache.release(sb));
                Iterator<C801500VPl> it = localData.iterator();
                while (it.hasNext()) {
                    it.next();
                }
                C0VLQ c0vlq = (C0VLQ) eBusinessMultiAccountsManagerActivity.i.getValue();
                final EBusinessMultiAccountsManagerActivity eBusinessMultiAccountsManagerActivity2 = eBusinessMultiAccountsManagerActivity;
                final List<C801500VPl> list = localData;
                c0vlq.LIZ(new AbstractC799030VFy() { // from class: X.0VQR
                    @Override // X.AbstractC795540V2n
                    public final void LJFF(BaseApiResponse baseApiResponse) {
                        Long lValueOf;
                        Long lValueOf2;
                        C810030VjK c810030VjK;
                        Long lValueOf3;
                        String strOptString;
                        String strOptString2;
                        C810030VjK c810030VjK2;
                        C810030VjK c810030VjK3;
                        C810030VjK c810030VjK4;
                        C799020VFx c799020VFx = (C799020VFx) baseApiResponse;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("VCD 当前用户: ");
                        C810030VjK u = null;
                        if (c799020VFx != null && (c810030VjK4 = c799020VFx.LIZ) != null) {
                            lValueOf = Long.valueOf(c810030VjK4.LIZ);
                        } else {
                            lValueOf = null;
                        }
                        sb2.append(lValueOf);
                        sb2.append(", 可切换: ");
                        if (c799020VFx != null && (c810030VjK3 = c799020VFx.LIZIZ) != null) {
                            lValueOf2 = Long.valueOf(c810030VjK3.LIZ);
                        } else {
                            lValueOf2 = null;
                        }
                        sb2.append(lValueOf2);
                        AccountLog.LIZJ("EBusinessMultiAccountsManagerActivity", StringBuilderCache.release(sb2));
                        if (c799020VFx != null) {
                            c810030VjK = c799020VFx.LIZIZ;
                        } else {
                            c810030VjK = null;
                        }
                        if (c810030VjK != null) {
                            eBusinessMultiAccountsManagerActivity2.getClass();
                            C801500VPl c801500VPl = eBusinessMultiAccountsManagerActivity2.d;
                            if (c801500VPl == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("currActiveUserInfo");
                                c801500VPl = null;
                            }
                            c801500VPl.LJIILL = true;
                        } else {
                            List<C801500VPl> list2 = list;
                            Intrinsics.checkNotNull(list2);
                            Iterator<T> it2 = list2.iterator();
                            while (true) {
                                if (!it2.hasNext()) {
                                    break;
                                }
                                Object next = it2.next();
                                if (((C801500VPl) next).LJIIJJI()) {
                                    if (next != null) {
                                        eBusinessMultiAccountsManagerActivity2.getClass();
                                    }
                                }
                            }
                        }
                        List<C801500VPl> list3 = list;
                        int iOptInt = 0;
                        if (list3 != null && !list3.isEmpty()) {
                            String strLJIIIZ = list.get(0).LJIIIZ();
                            if (c799020VFx != null && (c810030VjK2 = c799020VFx.LIZ) != null) {
                                lValueOf3 = Long.valueOf(c810030VjK2.LIZ);
                            } else {
                                lValueOf3 = null;
                            }
                            if (Intrinsics.areEqual(strLJIIIZ, String.valueOf(lValueOf3))) {
                                List<C801500VPl> list4 = list;
                                Intrinsics.checkNotNull(list4);
                                List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) list4);
                                if (c799020VFx != null) {
                                    u = c799020VFx.LIZIZ;
                                }
                                if (u instanceof C810030VjK) {
                                    Iterator it3 = mutableList.iterator();
                                    while (true) {
                                        if (!it3.hasNext()) {
                                            break;
                                        }
                                        C801500VPl c801500VPl2 = (C801500VPl) it3.next();
                                        if (Intrinsics.areEqual(c801500VPl2.LJIIIZ(), String.valueOf(u.LIZ))) {
                                            MultiAccountsDataManager.LIZJ(c801500VPl2.LJIIIZ());
                                            mutableList.remove(c801500VPl2);
                                            break;
                                        }
                                    }
                                    if (!mutableList.isEmpty()) {
                                        Intrinsics.checkNotNullParameter(u, "u");
                                        String strValueOf = String.valueOf(u.LIZ);
                                        String str = u.LJIJJ;
                                        String str2 = "";
                                        if (str == null) {
                                            str = "";
                                        }
                                        String str3 = u.LJIJI;
                                        if (str3 == null) {
                                            str3 = "";
                                        }
                                        String str4 = u.LJ;
                                        if (str4 == null) {
                                            str4 = "";
                                        }
                                        long j = u.LJJJJIZL;
                                        JSONObject jSONObject = u.LJIILJJIL;
                                        if (jSONObject != null) {
                                            iOptInt = jSONObject.optInt("passport_enterprise_user_type", 0);
                                        }
                                        JSONObject jSONObject2 = u.LJIILJJIL;
                                        if (jSONObject2 == null || (strOptString = jSONObject2.optString("business_identity_name")) == null) {
                                            strOptString = "";
                                        }
                                        JSONObject jSONObject3 = u.LJIILLIIL;
                                        if (jSONObject3 != null && (strOptString2 = jSONObject3.optString("relation_user_token")) != null) {
                                            str2 = strOptString2;
                                        }
                                        C801500VPl c801500VPl3 = new C801500VPl(strValueOf, "", "", str, str3, str4, j, null, true, str2, iOptInt, strOptString, null, null);
                                        c801500VPl3.LJIILJJIL = true;
                                        mutableList.add(1, c801500VPl3);
                                    }
                                }
                                HashSet hashSet = new HashSet();
                                ArrayList arrayList = new ArrayList();
                                for (Object obj2 : mutableList) {
                                    if (hashSet.add(((C801500VPl) obj2).LJIIIZ())) {
                                        arrayList.add(obj2);
                                    }
                                }
                                List mutableList2 = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList);
                                Iterator it4 = mutableList2.iterator();
                                while (it4.hasNext()) {
                                    it4.next();
                                }
                                if (!mutableList2.isEmpty()) {
                                    AccountLog.LIZJ("EBusinessMultiAccountsManagerActivity", "使用Merge data 刷新");
                                    interfaceC1631510sRu.onNext(mutableList2);
                                } else {
                                    AccountLog.LIZJ("EBusinessMultiAccountsManagerActivity", "使用local data 刷新");
                                    interfaceC1631510sRu.onNext(list);
                                }
                                interfaceC1631510sRu.onComplete();
                                return;
                            }
                        }
                        AccountLog.LIZJ("EBusinessMultiAccountsManagerActivity", "没合并，只有本地数据");
                        interfaceC1631510sRu.onNext(list);
                        interfaceC1631510sRu.onComplete();
                    }

                    @Override // X.AbstractC795540V2n
                    public final /* bridge */ /* synthetic */ void LIZLLL(BaseApiResponse baseApiResponse, int i) {
                    }
                });
            }
        };
    }

    public static final Object apply$5(AFunctionS452S0100000_19 aFunctionS452S0100000_19, Object obj) {
        final String response = (String) obj;
        Intrinsics.checkNotNullParameter(response, "response");
        final VerifyFaceLiveTransformer verifyFaceLiveTransformer = (VerifyFaceLiveTransformer) aFunctionS452S0100000_19.l0;
        return new Publisher() { // from class: X.0VMe
            @Override // org.reactivestreams.Publisher
            public final void subscribe(InterfaceC1631510sRu<? super VerifyFaceLiveResponse> interfaceC1631510sRu) {
                Object objFromJson = GsonProtectorUtils.fromJson(verifyFaceLiveTransformer.LIZIZ, response, (Class<Object>) VerifyFaceLiveResponse.class);
                Object obj2 = objFromJson;
                if (objFromJson == null) {
                    obj2 = null;
                }
                interfaceC1631510sRu.onNext(obj2);
            }
        };
    }

    public static final Object apply$9(AFunctionS452S0100000_19 aFunctionS452S0100000_19, Object obj) {
        final String url = (String) obj;
        Intrinsics.checkNotNullParameter(url, "url");
        final Map map = (Map) aFunctionS452S0100000_19.l0;
        return new Publisher() { // from class: X.0VOE
            @Override // org.reactivestreams.Publisher
            public final void subscribe(InterfaceC1631510sRu<? super String> interfaceC1631510sRu) {
                try {
                    NetworkProxyAccount networkProxyAccount = NetworkProxyAccount.LIZ;
                    String url2 = url;
                    Intrinsics.checkNotNull(url2);
                    Map<String, String> postParams = map;
                    networkProxyAccount.getClass();
                    Intrinsics.checkNotNullParameter(url2, "url");
                    Intrinsics.checkNotNullParameter(postParams, "postParams");
                    String str = networkProxyAccount.LJI(url2, 0, new ArrayList(), postParams).LIZJ;
                    Intrinsics.checkNotNullExpressionValue(str, "getBody(...)");
                    interfaceC1631510sRu.onNext(str);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ac.n.NetworkProxyAccount$executePost$1$1", "sub1", "java/lang/Throwable", ProfileManager.VERSION);
                    EnsureManager.ensureNotReachHere(th, "aweme-account-throwable");
                    interfaceC1631510sRu.onError(th);
                }
            }
        };
    }

    public AFunctionS452S0100000_19(Function1 function, int i) {
        this.$t = i;
        Intrinsics.checkNotNullParameter(function, "function");
        this.l0 = function;
    }
}
