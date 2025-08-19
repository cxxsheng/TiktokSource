package cn.ever.cloud.sdk.api;

import androidx.core.view.MotionEventCompat;
import cn.ever.cloud.android.component.SdkComponent;
import cn.ever.cloud.android.entity.Asset;
import cn.ever.cloud.android.entity.AssetQuery;
import cn.ever.cloud.android.entity.PageData;
import cn.ever.cloud.android.entity.VideoInfo;
import cn.ever.cloud.sdk.entity.EcAsset;
import cn.ever.cloud.sdk.entity.EcAssetQuery;
import cn.ever.cloud.sdk.entity.EcPageData;
import cn.ever.cloud.sdk.entity.EcVideoInfo;
import cn.ever.cloud.sdk.entity.Result;
import cn.ever.cloud.sdk.mapper.MapperKt;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS367S0000000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class AssetApi {
    public SdkComponent component;

    public final void setComponent$sdk_douyin_release(SdkComponent sdkComponent) {
        Intrinsics.checkNotNullParameter(sdkComponent, "sdkComponent");
        this.component = sdkComponent;
    }

    public AssetApi(SdkComponent component) {
        Intrinsics.checkNotNullParameter(component, "component");
        this.component = component;
    }

    @DebugMetadata(c = "cn.ever.cloud.sdk.api.AssetApi$decrypt$2", f = "AssetApi.kt", i = {}, l = {IMOptSubThreadExperiment.ALL_OPEN}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: cn.ever.cloud.sdk.api.AssetApi$decrypt$2, reason: invalid class name */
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
            return AssetApi.this.new AnonymousClass2(this.$assetId, this.$data, completion);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super byte[]> continuation) {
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
                cn.ever.cloud.android.api.AssetApi assetApi = AssetApi.this.component.assetApi();
                String str = this.$assetId;
                byte[] bArr = this.$data;
                this.label = 1;
                obj = assetApi.decrypt(str, bArr, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return obj;
        }
    }

    @DebugMetadata(c = "cn.ever.cloud.sdk.api.AssetApi$getAssets$2", f = "AssetApi.kt", i = {}, l = {24}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: cn.ever.cloud.sdk.api.AssetApi$getAssets$2, reason: invalid class name and case insensitive filesystem */
    public static final class C2427272 extends SuspendLambda implements Function1<Continuation<? super EcPageData<EcAsset>>, Object> {
        public final /* synthetic */ AssetQuery $assetQuery;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2427272(AssetQuery assetQuery, Continuation continuation) {
            super(1, continuation);
            this.$assetQuery = assetQuery;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> completion) {
            Intrinsics.checkNotNullParameter(completion, "completion");
            return AssetApi.this.new C2427272(this.$assetQuery, completion);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super EcPageData<EcAsset>> continuation) {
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
                cn.ever.cloud.android.api.AssetApi assetApi = AssetApi.this.component.assetApi();
                AssetQuery assetQuery = this.$assetQuery;
                this.label = 1;
                obj = assetApi.getAssets(assetQuery, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return MapperKt.toEcPageData((PageData) obj, AFLambdaS367S0000000_13.get$arr$(12));
        }
    }

    @DebugMetadata(c = "cn.ever.cloud.sdk.api.AssetApi$getAssetInfo$2", f = "AssetApi.kt", i = {}, l = {MotionEventCompat.AXIS_GENERIC_7}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: cn.ever.cloud.sdk.api.AssetApi$getAssetInfo$2, reason: invalid class name and case insensitive filesystem */
    public static final class C2427262 extends SuspendLambda implements Function1<Continuation<? super List<? extends EcAsset>>, Object> {
        public final /* synthetic */ List $assetIds;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2427262(List list, Continuation continuation) {
            super(1, continuation);
            this.$assetIds = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> completion) {
            Intrinsics.checkNotNullParameter(completion, "completion");
            return AssetApi.this.new C2427262(this.$assetIds, completion);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super List<? extends EcAsset>> continuation) {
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
                cn.ever.cloud.android.api.AssetApi assetApi = AssetApi.this.component.assetApi();
                List<String> list = this.$assetIds;
                this.label = 1;
                obj = assetApi.getAssetInfo(list, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            Iterable iterable = (Iterable) obj;
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(iterable, 10));
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                arrayList.add(MapperKt.toEcAsset((Asset) it.next()));
            }
            return arrayList;
        }
    }

    @DebugMetadata(c = "cn.ever.cloud.sdk.api.AssetApi$getVideoInfo$2", f = "AssetApi.kt", i = {}, l = {50}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: cn.ever.cloud.sdk.api.AssetApi$getVideoInfo$2, reason: invalid class name and case insensitive filesystem */
    public static final class C2427282 extends SuspendLambda implements Function1<Continuation<? super List<? extends EcVideoInfo>>, Object> {
        public final /* synthetic */ List $assetIds;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2427282(List list, Continuation continuation) {
            super(1, continuation);
            this.$assetIds = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> completion) {
            Intrinsics.checkNotNullParameter(completion, "completion");
            return AssetApi.this.new C2427282(this.$assetIds, completion);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super List<? extends EcVideoInfo>> continuation) {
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
                cn.ever.cloud.android.api.AssetApi assetApi = AssetApi.this.component.assetApi();
                List<String> list = this.$assetIds;
                this.label = 1;
                obj = assetApi.getVideoInfo(list, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            Iterable iterable = (Iterable) obj;
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(iterable, 10));
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                arrayList.add(MapperKt.toEcVideoInfo((VideoInfo) it.next()));
            }
            return arrayList;
        }
    }

    public final Object getAssetInfo(List<String> list, Continuation<? super Result<List<EcAsset>>> continuation) {
        return MapperKt.checkException(new C2427262(list, null), continuation);
    }

    public final Object getAssets(EcAssetQuery ecAssetQuery, Continuation<? super Result<EcPageData<EcAsset>>> continuation) {
        return MapperKt.checkException(new C2427272(MapperKt.toAssetQuery(ecAssetQuery), null), continuation);
    }

    public final Object getVideoInfo(List<String> list, Continuation<? super Result<List<EcVideoInfo>>> continuation) {
        return MapperKt.checkException(new C2427282(list, null), continuation);
    }

    public final Object decrypt(String str, byte[] bArr, Continuation<? super Result<byte[]>> continuation) {
        return MapperKt.checkException(new AnonymousClass2(str, bArr, null), continuation);
    }
}
