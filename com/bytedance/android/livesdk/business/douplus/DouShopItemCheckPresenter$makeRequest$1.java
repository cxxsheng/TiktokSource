package com.bytedance.android.livesdk.business.douplus;

import X.C0EYO;
import X.C0EYP;
import androidx.core.view.MotionEventCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.livesdk.business.douplus.ItemCheckApi;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.android.livesdk.business.douplus.DouShopItemCheckPresenter$makeRequest$1", f = "DouShopItemCheckPresenter.kt", i = {}, l = {MotionEventCompat.AXIS_GENERIC_11}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class DouShopItemCheckPresenter$makeRequest$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $secAnchorId;
    public int label;
    public final /* synthetic */ DouShopItemCheckPresenter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DouShopItemCheckPresenter$makeRequest$1(String str, DouShopItemCheckPresenter douShopItemCheckPresenter, Continuation<? super DouShopItemCheckPresenter$makeRequest$1> continuation) {
        super(2, continuation);
        this.$secAnchorId = str;
        this.this$0 = douShopItemCheckPresenter;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DouShopItemCheckPresenter$makeRequest$1(this.$secAnchorId, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            CoroutineDispatcher coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$secAnchorId, this.this$0, null);
            this.label = 1;
            if (BuildersKt.withContext(coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO, anonymousClass1, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }

    @DebugMetadata(c = "com.bytedance.android.livesdk.business.douplus.DouShopItemCheckPresenter$makeRequest$1$1", f = "DouShopItemCheckPresenter.kt", i = {}, l = {MotionEventCompat.AXIS_GENERIC_12}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.bytedance.android.livesdk.business.douplus.DouShopItemCheckPresenter$makeRequest$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ String $secAnchorId;
        public int label;
        public final /* synthetic */ DouShopItemCheckPresenter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(String str, DouShopItemCheckPresenter douShopItemCheckPresenter, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$secAnchorId = str;
            this.this$0 = douShopItemCheckPresenter;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$secAnchorId, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            ItemCheckApi itemCheckApi;
            String url;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                LiveClient liveClient = LiveClient.get();
                if (liveClient != null && (itemCheckApi = (ItemCheckApi) liveClient.getService(ItemCheckApi.class)) != null) {
                    String str = this.$secAnchorId;
                    this.label = 1;
                    obj = ItemCheckApi.CC.getDouShopEntryUrl$default(itemCheckApi, 0, 0, str, this, 3, null);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                this.this$0.LIZ.setValue(C0EYO.LIZ);
                return Unit.INSTANCE;
            }
            DouShopEntryResponse douShopEntryResponse = (DouShopEntryResponse) obj;
            if (douShopEntryResponse != null && douShopEntryResponse.getStatusCode() == 0 && (url = douShopEntryResponse.getUrl()) != null && url.length() > 0) {
                this.this$0.LIZ.setValue(new C0EYP(douShopEntryResponse.getUrl()));
            } else {
                this.this$0.LIZ.setValue(C0EYO.LIZ);
            }
            return Unit.INSTANCE;
        }
    }
}
