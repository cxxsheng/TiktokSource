package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.kmp.live.klivedataflow.KLiveDataFlow;
import com.bytedance.kmp.live.klivedataflow.KLiveDataFlow$observeForever$job$1;
import com.bytedance.kmp.live.klivedataflow.KLiveDataLifeCycleValue;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlinx.serialization.internal.EnumSerializer;
import kotlinx.serialization.json.Json;

/* renamed from: X.0bDR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C969060bDR {
    public final KLiveDataFlow<KLiveDataLifeCycleValue> LIZ;
    public final Map<String, InterfaceC969050bDQ> LIZIZ;

    public C969060bDR() {
        String strValueOf;
        KLiveDataLifeCycleValue kLiveDataLifeCycleValue = KLiveDataLifeCycleValue.Active;
        String simpleName = Reflection.getOrCreateKotlinClass(KLiveDataLifeCycleValue.class).getSimpleName();
        KLiveDataFlow<KLiveDataLifeCycleValue> kLiveDataFlow = new KLiveDataFlow<>(kLiveDataLifeCycleValue, simpleName == null ? "" : simpleName, new Function1<KLiveDataLifeCycleValue, String>() { // from class: X.0b3Q
            /* JADX WARN: Multi-variable type inference failed */
            @Override // kotlin.jvm.functions.Function1
            public final String invoke(KLiveDataLifeCycleValue kLiveDataLifeCycleValue2) {
                String str;
                String string = null;
                if (kLiveDataLifeCycleValue2 != null) {
                    try {
                        Json.Default r3 = Json.Default;
                        if (!(kLiveDataLifeCycleValue2 instanceof KLiveDataLifeCycleValue)) {
                            kLiveDataLifeCycleValue2 = null;
                        }
                        r3.getSerializersModule();
                        string = r3.encodeToJsonElement(BuiltinSerializersKt.getNullable(new EnumSerializer("com.bytedance.kmp.live.klivedataflow.KLiveDataLifeCycleValue", KLiveDataLifeCycleValue.values())), kLiveDataLifeCycleValue2).toString();
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.km.l.klivedataflow.KLiveDataLifeCycle$special$$inlined$kLiveDataFlow$default$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                        Object objCreateFailure = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure);
                        str = objCreateFailure;
                    }
                }
                Result.m1866constructorimpl(string);
                str = string;
                if (Result.m1869exceptionOrNullimpl(str) != null) {
                    return "";
                }
                return str;
            }
        }, new Function1<String, KLiveDataLifeCycleValue>() { // from class: X.0b3R
            /* JADX WARN: Multi-variable type inference failed */
            @Override // kotlin.jvm.functions.Function1
            public final KLiveDataLifeCycleValue invoke(String str) {
                KLiveDataLifeCycleValue kLiveDataLifeCycleValue2;
                Object objDecodeFromString;
                String str2 = str;
                if (str2 == null) {
                    objDecodeFromString = null;
                } else {
                    try {
                        Json.Default r3 = Json.Default;
                        r3.getSerializersModule();
                        objDecodeFromString = r3.decodeFromString(new EnumSerializer("com.bytedance.kmp.live.klivedataflow.KLiveDataLifeCycleValue", KLiveDataLifeCycleValue.values()), str2);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.km.l.klivedataflow.KLiveDataLifeCycle$special$$inlined$kLiveDataFlow$default$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                        Object objCreateFailure = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure);
                        kLiveDataLifeCycleValue2 = objCreateFailure;
                    }
                }
                Result.m1866constructorimpl(objDecodeFromString);
                kLiveDataLifeCycleValue2 = objDecodeFromString;
                if (Result.m1869exceptionOrNullimpl(kLiveDataLifeCycleValue2) != null) {
                    return null;
                }
                return kLiveDataLifeCycleValue2;
            }
        });
        this.LIZ = kLiveDataFlow;
        this.LIZIZ = new LinkedHashMap();
        InterfaceC374330EfE<KLiveDataLifeCycleValue> interfaceC374330EfE = new InterfaceC374330EfE<KLiveDataLifeCycleValue>() { // from class: X.0bDP
            @Override // X.InterfaceC374330EfE
            public final void onChanged(KLiveDataLifeCycleValue kLiveDataLifeCycleValue2) {
                KLiveDataLifeCycleValue value = kLiveDataLifeCycleValue2;
                Intrinsics.checkNotNullParameter(value, "value");
                int i = C965600b7r.LIZ[value.ordinal()];
                if (i != 1) {
                    if (i == 2) {
                        List list = CollectionsKt___CollectionsKt.toList(((LinkedHashMap) this.LIZ.LIZIZ).keySet());
                        int size = list.size() - 1;
                        if (size < 0) {
                            return;
                        }
                        while (true) {
                            int i2 = size - 1;
                            InterfaceC969050bDQ interfaceC969050bDQ = (InterfaceC969050bDQ) ((LinkedHashMap) this.LIZ.LIZIZ).get(list.get(size));
                            if (interfaceC969050bDQ != null) {
                                interfaceC969050bDQ.onDestroy();
                            }
                            if (i2 >= 0) {
                                size = i2;
                            } else {
                                return;
                            }
                        }
                    } else {
                        throw new NoWhenBranchMatchedException();
                    }
                } else {
                    List list2 = CollectionsKt___CollectionsKt.toList(((LinkedHashMap) this.LIZ.LIZIZ).keySet());
                    int size2 = list2.size() - 1;
                    if (size2 < 0) {
                        return;
                    }
                    while (true) {
                        int i3 = size2 - 1;
                        InterfaceC969050bDQ interfaceC969050bDQ2 = (InterfaceC969050bDQ) ((LinkedHashMap) this.LIZ.LIZIZ).get(list2.get(size2));
                        if (interfaceC969050bDQ2 != null) {
                            interfaceC969050bDQ2.LIZJ();
                        }
                        if (i3 >= 0) {
                            size2 = i3;
                        } else {
                            return;
                        }
                    }
                }
            }
        };
        Boolean bool = Boolean.TRUE;
        System.out.println((Object) "xjm_bugobserve observeForever ");
        kLiveDataFlow.LIZJ(interfaceC374330EfE);
        C969090bDU c969090bDU = new C969090bDU();
        Job jobLaunch$default = BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.MainScope(), Dispatchers.getMain().getImmediate(), null, new KLiveDataFlow$observeForever$job$1(kLiveDataFlow, bool, c969090bDU, interfaceC374330EfE, null), 2, null);
        List<C969090bDU<KLiveDataLifeCycleValue>> list = kLiveDataFlow.LIZIZ;
        c969090bDU.LIZLLL = jobLaunch$default;
        c969090bDU.LIZJ = interfaceC374330EfE;
        if (interfaceC374330EfE instanceof C969080bDT) {
            strValueOf = String.valueOf(((C969080bDT) interfaceC374330EfE).LIZ.hashCode());
        } else {
            strValueOf = String.valueOf(interfaceC374330EfE.hashCode());
        }
        c969090bDU.LIZ = strValueOf;
        ((ArrayList) list).add(c969090bDU);
    }
}
