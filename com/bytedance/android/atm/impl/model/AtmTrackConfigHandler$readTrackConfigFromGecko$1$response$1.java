package com.bytedance.android.atm.impl.model;

import X.C1540640q5L;
import X.C463360HzX;
import com.GlobalProxyLancet;
import com.bytedance.android.atm.api.model.trackconfig.AtpConfigResponse;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import java.io.BufferedReader;
import java.io.File;
import java.io.InputStreamReader;
import java.io.Reader;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.android.atm.impl.model.AtmTrackConfigHandler$readTrackConfigFromGecko$1$response$1", f = "AtmTrackConfigHandler.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes40.dex */
public final class AtmTrackConfigHandler$readTrackConfigFromGecko$1$response$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super AtpConfigResponse>, Object> {
    public int label;
    public final /* synthetic */ AtmTrackConfigHandler$readTrackConfigFromGecko$1 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AtmTrackConfigHandler$readTrackConfigFromGecko$1$response$1(AtmTrackConfigHandler$readTrackConfigFromGecko$1 atmTrackConfigHandler$readTrackConfigFromGecko$1, Continuation continuation) {
        super(2, continuation);
        this.this$0 = atmTrackConfigHandler$readTrackConfigFromGecko$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> completion) {
        Intrinsics.checkNotNullParameter(completion, "completion");
        return new AtmTrackConfigHandler$readTrackConfigFromGecko$1$response$1(this.this$0, completion);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super AtpConfigResponse> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [T, X.0q5L] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Reader inputStreamReader;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            StringBuilder sb = StringBuilderCache.get();
            File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(this.this$0.$context);
            Intrinsics.checkNotNullExpressionValue(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir, "context.filesDir");
            sb.append(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir.getCanonicalPath());
            sb.append("/offlineX/");
            String strRelease = StringBuilderCache.release(sb);
            AtmTrackConfigHandler$readTrackConfigFromGecko$1 atmTrackConfigHandler$readTrackConfigFromGecko$1 = this.this$0;
            atmTrackConfigHandler$readTrackConfigFromGecko$1.$loader.element = new C1540640q5L(atmTrackConfigHandler$readTrackConfigFromGecko$1.$context, new File(strRelease), atmTrackConfigHandler$readTrackConfigFromGecko$1.$accessKey);
            C1540640q5L c1540640q5L = (C1540640q5L) this.this$0.$loader.element;
            if (c1540640q5L != null) {
                inputStreamReader = new InputStreamReader(c1540640q5L.LIZ.LJ("spider_atp_track_rules/atpRules.json"), Charsets.UTF_8);
                if (!(inputStreamReader instanceof BufferedReader)) {
                    inputStreamReader = new BufferedReader(inputStreamReader, 8192);
                }
            } else {
                inputStreamReader = null;
            }
            Object objFromJson = GsonProtectorUtils.fromJson(C463360HzX.LIZ, inputStreamReader, (Class<Object>) AtpConfigResponse.class);
            C1540640q5L c1540640q5L2 = (C1540640q5L) this.this$0.$loader.element;
            if (c1540640q5L2 != null) {
                c1540640q5L2.LIZJ();
            }
            return objFromJson;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
