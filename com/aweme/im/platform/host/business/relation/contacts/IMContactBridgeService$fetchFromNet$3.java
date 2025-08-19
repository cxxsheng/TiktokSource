package com.aweme.im.platform.host.business.relation.contacts;

import X.C378740EmL;
import X.C378770EmO;
import X.C380880Epn;
import X.C380890Epo;
import X.C381020Eq1;
import X.InterfaceC375520Eh9;
import X.InterfaceC378750EmM;
import android.os.SystemClock;
import com.ss.android.ugc.aweme.im.sdk.imcontacts.monitor.MobReadIMUserParam;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.service.RelationService;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS892S0100000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.aweme.im.platform.host.business.relation.contacts.IMContactBridgeService$fetchFromNet$3", f = "IMContactBridgeService.kt", i = {}, l = {95}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class IMContactBridgeService$fetchFromNet$3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super C380880Epn<List<? extends InterfaceC375520Eh9>>>, Object> {
    public final /* synthetic */ C378740EmL $param;
    public final /* synthetic */ long $startTime;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IMContactBridgeService$fetchFromNet$3(C378740EmL c378740EmL, long j, Continuation<? super IMContactBridgeService$fetchFromNet$3> continuation) {
        super(2, continuation);
        this.$param = c378740EmL;
        this.$startTime = j;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new IMContactBridgeService$fetchFromNet$3(this.$param, this.$startTime, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super C380880Epn<List<? extends InterfaceC375520Eh9>>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super C380880Epn<List<InterfaceC375520Eh9>>>) continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super C380880Epn<List<InterfaceC375520Eh9>>> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objLJ;
        Exception runtimeException;
        C380880Epn<List<InterfaceC375520Eh9>> c380880EpnLIZ;
        int size;
        List<IMUser> list;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
                objLJ = ((Result) obj).m1875unboximpl();
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            InterfaceC378750EmM interfaceC378750EmMImContactService = RelationService.INSTANCE.imContactService();
            C378740EmL c378740EmL = this.$param;
            this.label = 1;
            objLJ = interfaceC378750EmMImContactService.LJ(c378740EmL, this);
            if (objLJ == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        Object obj2 = null;
        if (Result.m1873isSuccessimpl(objLJ)) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            if (!Result.m1872isFailureimpl(objLJ)) {
                obj2 = objLJ;
            }
            C378770EmO c378770EmO = (C378770EmO) obj2;
            if (c378770EmO != null && (list = c378770EmO.LIZ) != null) {
                for (IMUser iMUser : list) {
                    String uid = iMUser.getUid();
                    if (uid == null) {
                        uid = "";
                    }
                    linkedHashMap.put(uid, iMUser);
                }
            }
            C378740EmL c378740EmL2 = this.$param;
            List<String> list2 = c378740EmL2.LIZ;
            boolean z = c378740EmL2.LIZIZ;
            ALambdaS892S0100000_8 aLambdaS892S0100000_8 = new ALambdaS892S0100000_8(linkedHashMap, (Map<String, InterfaceC375520Eh9>) 90);
            C380890Epo c380890Epo = new C380890Epo(list2, z, "net-finish");
            aLambdaS892S0100000_8.invoke(c380890Epo);
            c380880EpnLIZ = IMContactBridgeService.LIZ.LIZ(c380890Epo.LIZ());
        } else {
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objLJ);
            if (!(thM1869exceptionOrNullimpl instanceof Exception) || (runtimeException = (Exception) thM1869exceptionOrNullimpl) == null) {
                runtimeException = new RuntimeException("query net failed");
            }
            c380880EpnLIZ = C381020Eq1.LIZ(runtimeException);
        }
        int size2 = this.$param.LIZ.size();
        List<InterfaceC375520Eh9> list3 = c380880EpnLIZ.LIZ;
        if (list3 != null) {
            size = list3.size();
        } else {
            size = 0;
        }
        MobReadIMUserParam mobReadIMUserParam = new MobReadIMUserParam(size2, size, this.$param.LIZIZ, Result.m1873isSuccessimpl(objLJ), "net", "id", SystemClock.elapsedRealtime() - this.$startTime);
        String str = this.$param.LIZJ;
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        mobReadIMUserParam.LJII = str;
        mobReadIMUserParam.LIZ();
        return c380880EpnLIZ;
    }
}
