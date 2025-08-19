package cn.ever.cloud.android.api.impl;

import androidx.core.view.MotionEventCompat;
import cn.ever.cloud.android.api.AssetApi;
import cn.ever.cloud.android.entity.Asset;
import cn.ever.cloud.android.entity.AssetQuery;
import cn.ever.cloud.android.entity.PageData;
import cn.ever.cloud.android.entity.VideoInfo;
import cn.ever.cloud.android.exception.BizExceptionKt;
import cn.ever.cloud.android.services.AssetService;
import cn.ever.cloud.utils.MeasureKt;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS367S0000000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class AssetApiImpl implements AssetApi {
    public final AssetService client;

    public AssetApiImpl(AssetService client) {
        Intrinsics.checkNotNullParameter(client, "client");
        this.client = client;
    }

    @DebugMetadata(c = "cn.ever.cloud.android.api.impl.AssetApiImpl$decrypt$2", f = "AssetApiImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: cn.ever.cloud.android.api.impl.AssetApiImpl$decrypt$2, reason: invalid class name */
    public static final class AnonymousClass2 extends SuspendLambda implements Function1<Continuation<? super byte[]>, Object> {
        public final /* synthetic */ String $assetId;
        public final /* synthetic */ byte[] $data;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(String str, byte[] bArr, Continuation continuation) {
            super(1, continuation);
            this.$assetId = str;
            this.$data = bArr;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> completion) {
            Intrinsics.checkNotNullParameter(completion, "completion");
            return AssetApiImpl.this.new AnonymousClass2(this.$assetId, this.$data, completion);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super byte[]> continuation) {
            return ((BaseContinuationImpl) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                return AssetApiImpl.this.client.decrypt(this.$assetId, this.$data);
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @DebugMetadata(c = "cn.ever.cloud.android.api.impl.AssetApiImpl$getAssetInfo$2", f = "AssetApiImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: cn.ever.cloud.android.api.impl.AssetApiImpl$getAssetInfo$2, reason: invalid class name and case insensitive filesystem */
    public static final class C2426802 extends SuspendLambda implements Function1<Continuation<? super List<? extends Asset>>, Object> {
        public final /* synthetic */ List $assetIds;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2426802(List list, Continuation continuation) {
            super(1, continuation);
            this.$assetIds = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> completion) {
            Intrinsics.checkNotNullParameter(completion, "completion");
            return AssetApiImpl.this.new C2426802(this.$assetIds, completion);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super List<? extends Asset>> continuation) {
            return ((BaseContinuationImpl) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                return AssetApiImpl.this.client.getAssetInfo(this.$assetIds);
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @DebugMetadata(c = "cn.ever.cloud.android.api.impl.AssetApiImpl$getAssets$2", f = "AssetApiImpl.kt", i = {}, l = {MotionEventCompat.AXIS_TILT}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: cn.ever.cloud.android.api.impl.AssetApiImpl$getAssets$2, reason: invalid class name and case insensitive filesystem */
    public static final class C2426812 extends SuspendLambda implements Function1<Continuation<? super PageData<Asset>>, Object> {
        public final /* synthetic */ AssetQuery $assetQuery;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2426812(AssetQuery assetQuery, Continuation continuation) {
            super(1, continuation);
            this.$assetQuery = assetQuery;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> completion) {
            Intrinsics.checkNotNullParameter(completion, "completion");
            return AssetApiImpl.this.new C2426812(this.$assetQuery, completion);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super PageData<Asset>> continuation) {
            return ((BaseContinuationImpl) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @DebugMetadata(c = "cn.ever.cloud.android.api.impl.AssetApiImpl$getAssets$2$1", f = "AssetApiImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: cn.ever.cloud.android.api.impl.AssetApiImpl$getAssets$2$1, reason: invalid class name */
        public static final class AnonymousClass1 extends SuspendLambda implements Function1<Continuation<? super PageData<Asset>>, Object> {
            public int label;

            public AnonymousClass1(Continuation continuation) {
                super(1, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Continuation<?> completion) {
                Intrinsics.checkNotNullParameter(completion, "completion");
                return C2426812.this.new AnonymousClass1(completion);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Continuation<? super PageData<Asset>> continuation) {
                return ((BaseContinuationImpl) create(continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    C2426812 c2426812 = C2426812.this;
                    return AssetApiImpl.this.client.fetchAssets(c2426812.$assetQuery.getAlbumId(), C2426812.this.$assetQuery.getPageParams().getCursor(), C2426812.this.$assetQuery.getPageParams().getCount());
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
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
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(null);
                AFLambdaS367S0000000_13 aFLambdaS367S0000000_13 = AFLambdaS367S0000000_13.get$arr$(2);
                this.label = 1;
                obj = MeasureKt.measureTimeForMonitor("fetchAssets", null, anonymousClass1, aFLambdaS367S0000000_13, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return obj;
        }
    }

    @DebugMetadata(c = "cn.ever.cloud.android.api.impl.AssetApiImpl$getVideoInfo$2", f = "AssetApiImpl.kt", i = {}, l = {40}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: cn.ever.cloud.android.api.impl.AssetApiImpl$getVideoInfo$2, reason: invalid class name and case insensitive filesystem */
    public static final class C2426822 extends SuspendLambda implements Function1<Continuation<? super List<? extends VideoInfo>>, Object> {
        public final /* synthetic */ List $assetIds;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2426822(List list, Continuation continuation) {
            super(1, continuation);
            this.$assetIds = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> completion) {
            Intrinsics.checkNotNullParameter(completion, "completion");
            return AssetApiImpl.this.new C2426822(this.$assetIds, completion);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super List<? extends VideoInfo>> continuation) {
            return ((BaseContinuationImpl) create(continuation)).invokeSuspend(Unit.INSTANCE);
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
                AssetService assetService = AssetApiImpl.this.client;
                List<String> list = this.$assetIds;
                this.label = 1;
                obj = assetService.getVideoInfo(list, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return obj;
        }
    }

    @Override // cn.ever.cloud.android.api.AssetApi
    public Object getAssetInfo(List<String> list, Continuation<? super List<? extends Asset>> continuation) {
        return BizExceptionKt.checkException(new C2426802(list, null), continuation);
    }

    @Override // cn.ever.cloud.android.api.AssetApi
    public Object getAssets(AssetQuery assetQuery, Continuation<? super PageData<Asset>> continuation) {
        return BizExceptionKt.checkException(new C2426812(assetQuery, null), continuation);
    }

    @Override // cn.ever.cloud.android.api.AssetApi
    public Object getVideoInfo(List<String> list, Continuation<? super List<VideoInfo>> continuation) {
        return BizExceptionKt.checkException(new C2426822(list, null), continuation);
    }

    @Override // cn.ever.cloud.android.api.AssetApi
    public Object decrypt(String str, byte[] bArr, Continuation<? super byte[]> continuation) {
        return BizExceptionKt.checkException(new AnonymousClass2(str, bArr, null), continuation);
    }
}
