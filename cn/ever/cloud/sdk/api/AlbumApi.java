package cn.ever.cloud.sdk.api;

import androidx.core.view.MotionEventCompat;
import cn.ever.cloud.android.component.SdkComponent;
import cn.ever.cloud.android.entity.Album;
import cn.ever.cloud.android.entity.AlbumChange;
import cn.ever.cloud.android.entity.PageData;
import cn.ever.cloud.android.entity.PageParams;
import cn.ever.cloud.sdk.entity.EcAlbum;
import cn.ever.cloud.sdk.entity.EcAlbumChange;
import cn.ever.cloud.sdk.entity.EcMedia;
import cn.ever.cloud.sdk.entity.EcPageData;
import cn.ever.cloud.sdk.entity.EcPageParams;
import cn.ever.cloud.sdk.entity.Result;
import cn.ever.cloud.sdk.mapper.MapperKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS367S0000000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* loaded from: classes6.dex */
public final class AlbumApi {
    public SdkComponent component;

    public final void setComponent$sdk_douyin_release(SdkComponent sdkComponent) {
        Intrinsics.checkNotNullParameter(sdkComponent, "sdkComponent");
        this.component = sdkComponent;
    }

    public AlbumApi(SdkComponent component) {
        Intrinsics.checkNotNullParameter(component, "component");
        this.component = component;
    }

    public final Flow<EcAlbumChange> albumChanges(Long l) {
        final Flow<AlbumChange> change = this.component.albumApi().getChange(l);
        return new Flow<EcAlbumChange>() { // from class: cn.ever.cloud.sdk.api.AlbumApi$albumChanges$$inlined$map$1

            /* renamed from: cn.ever.cloud.sdk.api.AlbumApi$albumChanges$$inlined$map$1$2, reason: invalid class name */
            public static final class AnonymousClass2 implements FlowCollector<AlbumChange> {
                public final /* synthetic */ FlowCollector $this_unsafeFlow$inlined;
                public final /* synthetic */ AlbumApi$albumChanges$$inlined$map$1 this$0;

                @DebugMetadata(c = "cn.ever.cloud.sdk.api.AlbumApi$albumChanges$$inlined$map$1$2", f = "AlbumApi.kt", i = {}, l = {135}, m = "emit", n = {}, s = {})
                /* renamed from: cn.ever.cloud.sdk.api.AlbumApi$albumChanges$$inlined$map$1$2$1, reason: invalid class name */
                public static final class AnonymousClass1 extends ContinuationImpl {
                    public Object L$0;
                    public Object L$1;
                    public Object L$2;
                    public Object L$3;
                    public Object L$4;
                    public Object L$5;
                    public Object L$6;
                    public Object L$7;
                    public int label;
                    public /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(FlowCollector flowCollector, AlbumApi$albumChanges$$inlined$map$1 albumApi$albumChanges$$inlined$map$1) {
                    this.$this_unsafeFlow$inlined = flowCollector;
                    this.this$0 = albumApi$albumChanges$$inlined$map$1;
                }

                /* JADX WARN: Removed duplicated region for block: B:16:0x0039  */
                @Override // kotlinx.coroutines.flow.FlowCollector
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public java.lang.Object emit(cn.ever.cloud.android.entity.AlbumChange r6, kotlin.coroutines.Continuation r7) {
                    /*
                        r5 = this;
                        boolean r0 = r7 instanceof cn.ever.cloud.sdk.api.AlbumApi$albumChanges$$inlined$map$1.AnonymousClass2.AnonymousClass1
                        if (r0 == 0) goto L39
                        r4 = r7
                        cn.ever.cloud.sdk.api.AlbumApi$albumChanges$$inlined$map$1$2$1 r4 = (cn.ever.cloud.sdk.api.AlbumApi$albumChanges$$inlined$map$1.AnonymousClass2.AnonymousClass1) r4
                        int r2 = r4.label
                        r1 = -2147483648(0xffffffff80000000, float:-0.0)
                        r0 = r2 & r1
                        if (r0 == 0) goto L39
                        int r2 = r2 - r1
                        r4.label = r2
                    L12:
                        java.lang.Object r1 = r4.result
                        java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                        int r0 = r4.label
                        r2 = 1
                        if (r0 == 0) goto L25
                        if (r0 != r2) goto L3f
                        kotlin.ResultKt.throwOnFailure(r1)
                    L22:
                        kotlin.Unit r0 = kotlin.Unit.INSTANCE
                        return r0
                    L25:
                        kotlin.ResultKt.throwOnFailure(r1)
                        kotlinx.coroutines.flow.FlowCollector r1 = r5.$this_unsafeFlow$inlined
                        cn.ever.cloud.android.entity.AlbumChange r6 = (cn.ever.cloud.android.entity.AlbumChange) r6
                        cn.ever.cloud.sdk.entity.EcAlbumChange r0 = cn.ever.cloud.sdk.mapper.MapperKt.toEcAlbumChange(r6)
                        r4.label = r2
                        java.lang.Object r0 = r1.emit(r0, r4)
                        if (r0 != r3) goto L22
                        return r3
                    L39:
                        cn.ever.cloud.sdk.api.AlbumApi$albumChanges$$inlined$map$1$2$1 r4 = new cn.ever.cloud.sdk.api.AlbumApi$albumChanges$$inlined$map$1$2$1
                        r4.<init>(r7)
                        goto L12
                    L3f:
                        java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                        java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                        r1.<init>(r0)
                        throw r1
                    */
                    throw new UnsupportedOperationException("Method not decompiled: cn.ever.cloud.sdk.api.AlbumApi$albumChanges$$inlined$map$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector<? super EcAlbumChange> flowCollector, Continuation continuation) {
                Object objCollect = change.collect(new AnonymousClass2(flowCollector, this), continuation);
                if (objCollect == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    return objCollect;
                }
                return Unit.INSTANCE;
            }
        };
    }

    @DebugMetadata(c = "cn.ever.cloud.sdk.api.AlbumApi$cancelAndRemove$2", f = "AlbumApi.kt", i = {}, l = {145}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: cn.ever.cloud.sdk.api.AlbumApi$cancelAndRemove$2, reason: invalid class name and case insensitive filesystem */
    public static final class C2427172 extends SuspendLambda implements Function1<Continuation<? super Boolean>, Object> {
        public final /* synthetic */ long $albumId;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2427172(long j, Continuation continuation) {
            super(1, continuation);
            this.$albumId = j;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> completion) {
            Intrinsics.checkNotNullParameter(completion, "completion");
            return AlbumApi.this.new C2427172(this.$albumId, completion);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Boolean> continuation) {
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
                cn.ever.cloud.android.api.AlbumApi albumApi = AlbumApi.this.component.albumApi();
                long j = this.$albumId;
                this.label = 1;
                obj = albumApi.cancelAndRemove(j, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return obj;
        }
    }

    @DebugMetadata(c = "cn.ever.cloud.sdk.api.AlbumApi$create$2", f = "AlbumApi.kt", i = {}, l = {54}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: cn.ever.cloud.sdk.api.AlbumApi$create$2, reason: invalid class name and case insensitive filesystem */
    public static final class C2427182 extends SuspendLambda implements Function1<Continuation<? super EcAlbum>, Object> {
        public final /* synthetic */ String $name;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2427182(String str, Continuation continuation) {
            super(1, continuation);
            this.$name = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> completion) {
            Intrinsics.checkNotNullParameter(completion, "completion");
            return AlbumApi.this.new C2427182(this.$name, completion);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super EcAlbum> continuation) {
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
                cn.ever.cloud.android.api.AlbumApi albumApi = AlbumApi.this.component.albumApi();
                String str = this.$name;
                this.label = 1;
                obj = albumApi.create(str, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return MapperKt.toEcAlbum((Album) obj);
        }
    }

    @DebugMetadata(c = "cn.ever.cloud.sdk.api.AlbumApi$createPredefineAlbum$2", f = "AlbumApi.kt", i = {}, l = {67}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: cn.ever.cloud.sdk.api.AlbumApi$createPredefineAlbum$2, reason: invalid class name and case insensitive filesystem */
    public static final class C2427192 extends SuspendLambda implements Function1<Continuation<? super EcAlbum>, Object> {
        public final /* synthetic */ long $albumId;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2427192(long j, Continuation continuation) {
            super(1, continuation);
            this.$albumId = j;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> completion) {
            Intrinsics.checkNotNullParameter(completion, "completion");
            return AlbumApi.this.new C2427192(this.$albumId, completion);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super EcAlbum> continuation) {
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
                cn.ever.cloud.android.api.AlbumApi albumApi = AlbumApi.this.component.albumApi();
                long j = this.$albumId;
                this.label = 1;
                obj = albumApi.createPredefineAlbum(j, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return MapperKt.toEcAlbum((Album) obj);
        }
    }

    @DebugMetadata(c = "cn.ever.cloud.sdk.api.AlbumApi$delete$2", f = "AlbumApi.kt", i = {}, l = {85}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: cn.ever.cloud.sdk.api.AlbumApi$delete$2, reason: invalid class name and case insensitive filesystem */
    public static final class C2427202 extends SuspendLambda implements Function1<Continuation<? super Boolean>, Object> {
        public final /* synthetic */ long $albumId;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2427202(long j, Continuation continuation) {
            super(1, continuation);
            this.$albumId = j;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> completion) {
            Intrinsics.checkNotNullParameter(completion, "completion");
            return AlbumApi.this.new C2427202(this.$albumId, completion);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Boolean> continuation) {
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
                cn.ever.cloud.android.api.AlbumApi albumApi = AlbumApi.this.component.albumApi();
                long j = this.$albumId;
                this.label = 1;
                obj = albumApi.delete(j, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return obj;
        }
    }

    @DebugMetadata(c = "cn.ever.cloud.sdk.api.AlbumApi$getAlbumInfo$2", f = "AlbumApi.kt", i = {}, l = {MotionEventCompat.AXIS_GENERIC_3}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: cn.ever.cloud.sdk.api.AlbumApi$getAlbumInfo$2, reason: invalid class name and case insensitive filesystem */
    public static final class C2427212 extends SuspendLambda implements Function1<Continuation<? super EcAlbum>, Object> {
        public final /* synthetic */ long $albumId;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2427212(long j, Continuation continuation) {
            super(1, continuation);
            this.$albumId = j;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> completion) {
            Intrinsics.checkNotNullParameter(completion, "completion");
            return AlbumApi.this.new C2427212(this.$albumId, completion);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super EcAlbum> continuation) {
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
                cn.ever.cloud.android.api.AlbumApi albumApi = AlbumApi.this.component.albumApi();
                long j = this.$albumId;
                this.label = 1;
                obj = albumApi.getAlbumInfo(j, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return MapperKt.toEcAlbum((Album) obj);
        }
    }

    @DebugMetadata(c = "cn.ever.cloud.sdk.api.AlbumApi$getAlbums$2", f = "AlbumApi.kt", i = {}, l = {MotionEventCompat.AXIS_GENERIC_12}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: cn.ever.cloud.sdk.api.AlbumApi$getAlbums$2, reason: invalid class name and case insensitive filesystem */
    public static final class C2427222 extends SuspendLambda implements Function1<Continuation<? super EcPageData<EcAlbum>>, Object> {
        public final /* synthetic */ EcPageParams $ecPageParams;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2427222(EcPageParams ecPageParams, Continuation continuation) {
            super(1, continuation);
            this.$ecPageParams = ecPageParams;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> completion) {
            Intrinsics.checkNotNullParameter(completion, "completion");
            return AlbumApi.this.new C2427222(this.$ecPageParams, completion);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super EcPageData<EcAlbum>> continuation) {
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
                cn.ever.cloud.android.api.AlbumApi albumApi = AlbumApi.this.component.albumApi();
                PageParams pageParams = MapperKt.toPageParams(this.$ecPageParams);
                this.label = 1;
                obj = albumApi.getAlbums(pageParams, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return MapperKt.toEcPageData((PageData) obj, AFLambdaS367S0000000_13.get$arr$(11));
        }
    }

    @DebugMetadata(c = "cn.ever.cloud.sdk.api.AlbumApi$modifyCover$2", f = "AlbumApi.kt", i = {}, l = {76}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: cn.ever.cloud.sdk.api.AlbumApi$modifyCover$2, reason: invalid class name and case insensitive filesystem */
    public static final class C2427232 extends SuspendLambda implements Function1<Continuation<? super Boolean>, Object> {
        public final /* synthetic */ long $albumId;
        public final /* synthetic */ String $assetId;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2427232(long j, String str, Continuation continuation) {
            super(1, continuation);
            this.$albumId = j;
            this.$assetId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> completion) {
            Intrinsics.checkNotNullParameter(completion, "completion");
            return AlbumApi.this.new C2427232(this.$albumId, this.$assetId, completion);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Boolean> continuation) {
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
                cn.ever.cloud.android.api.AlbumApi albumApi = AlbumApi.this.component.albumApi();
                long j = this.$albumId;
                String str = this.$assetId;
                this.label = 1;
                obj = albumApi.modifyCover(j, str, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return obj;
        }
    }

    @DebugMetadata(c = "cn.ever.cloud.sdk.api.AlbumApi$removeAssets$2", f = "AlbumApi.kt", i = {}, l = {133}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: cn.ever.cloud.sdk.api.AlbumApi$removeAssets$2, reason: invalid class name and case insensitive filesystem */
    public static final class C2427242 extends SuspendLambda implements Function1<Continuation<? super Boolean>, Object> {
        public final /* synthetic */ long $albumId;
        public final /* synthetic */ List $assetIds;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2427242(long j, List list, Continuation continuation) {
            super(1, continuation);
            this.$albumId = j;
            this.$assetIds = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> completion) {
            Intrinsics.checkNotNullParameter(completion, "completion");
            return AlbumApi.this.new C2427242(this.$albumId, this.$assetIds, completion);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Boolean> continuation) {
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
                cn.ever.cloud.android.api.AlbumApi albumApi = AlbumApi.this.component.albumApi();
                long j = this.$albumId;
                List<String> list = this.$assetIds;
                this.label = 1;
                obj = albumApi.removeAssets(j, list, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return obj;
        }
    }

    @DebugMetadata(c = "cn.ever.cloud.sdk.api.AlbumApi$rename$2", f = "AlbumApi.kt", i = {}, l = {94}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: cn.ever.cloud.sdk.api.AlbumApi$rename$2, reason: invalid class name and case insensitive filesystem */
    public static final class C2427252 extends SuspendLambda implements Function1<Continuation<? super Boolean>, Object> {
        public final /* synthetic */ long $albumId;
        public final /* synthetic */ String $name;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2427252(long j, String str, Continuation continuation) {
            super(1, continuation);
            this.$albumId = j;
            this.$name = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> completion) {
            Intrinsics.checkNotNullParameter(completion, "completion");
            return AlbumApi.this.new C2427252(this.$albumId, this.$name, completion);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Boolean> continuation) {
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
                cn.ever.cloud.android.api.AlbumApi albumApi = AlbumApi.this.component.albumApi();
                long j = this.$albumId;
                String str = this.$name;
                this.label = 1;
                obj = albumApi.rename(j, str, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return obj;
        }
    }

    @DebugMetadata(c = "cn.ever.cloud.sdk.api.AlbumApi$addAssets$2", f = "AlbumApi.kt", i = {}, l = {149}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: cn.ever.cloud.sdk.api.AlbumApi$addAssets$2, reason: invalid class name */
    public static final class AnonymousClass2 extends SuspendLambda implements Function1<Continuation<? super List<? extends String>>, Object> {
        public final /* synthetic */ long $albumId;
        public final /* synthetic */ List $medias;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(long j, List list, Continuation continuation) {
            super(1, continuation);
            this.$albumId = j;
            this.$medias = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> completion) {
            Intrinsics.checkNotNullParameter(completion, "completion");
            return AlbumApi.this.new AnonymousClass2(this.$albumId, this.$medias, completion);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super List<? extends String>> continuation) {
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
                cn.ever.cloud.android.api.AlbumApi albumApi = AlbumApi.this.component.albumApi();
                long j = this.$albumId;
                List list = this.$medias;
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(MapperKt.toMedia((EcMedia) it.next()));
                }
                this.label = 1;
                obj = albumApi.addAssets(j, arrayList, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return obj;
        }
    }

    @DebugMetadata(c = "cn.ever.cloud.sdk.api.AlbumApi$addAssetsPredefineAlbumId$2", f = "AlbumApi.kt", i = {}, l = {149}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: cn.ever.cloud.sdk.api.AlbumApi$addAssetsPredefineAlbumId$2, reason: invalid class name and case insensitive filesystem */
    public static final class C2427162 extends SuspendLambda implements Function1<Continuation<? super List<? extends String>>, Object> {
        public final /* synthetic */ long $albumId;
        public final /* synthetic */ List $medias;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2427162(long j, List list, Continuation continuation) {
            super(1, continuation);
            this.$albumId = j;
            this.$medias = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> completion) {
            Intrinsics.checkNotNullParameter(completion, "completion");
            return AlbumApi.this.new C2427162(this.$albumId, this.$medias, completion);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super List<? extends String>> continuation) {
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
                cn.ever.cloud.android.api.AlbumApi albumApi = AlbumApi.this.component.albumApi();
                long j = this.$albumId;
                List list = this.$medias;
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(MapperKt.toMedia((EcMedia) it.next()));
                }
                this.label = 1;
                obj = albumApi.addAssetsPredefineAlbumId(j, arrayList, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return obj;
        }
    }

    public final Object cancelAndRemove(long j, Continuation<? super Result<Boolean>> continuation) {
        return MapperKt.checkException(new C2427172(j, null), continuation);
    }

    public final Object create(String str, Continuation<? super Result<EcAlbum>> continuation) {
        return MapperKt.checkException(new C2427182(str, null), continuation);
    }

    public final Object createPredefineAlbum(long j, Continuation<? super Result<EcAlbum>> continuation) {
        return MapperKt.checkException(new C2427192(j, null), continuation);
    }

    public final Object delete(long j, Continuation<? super Result<Boolean>> continuation) {
        return MapperKt.checkException(new C2427202(j, null), continuation);
    }

    public final Object getAlbumInfo(long j, Continuation<? super Result<EcAlbum>> continuation) {
        return MapperKt.checkException(new C2427212(j, null), continuation);
    }

    public final Object getAlbums(EcPageParams ecPageParams, Continuation<? super Result<EcPageData<EcAlbum>>> continuation) {
        return MapperKt.checkException(new C2427222(ecPageParams, null), continuation);
    }

    public final Object addAssets(long j, List<EcMedia> list, Continuation<? super Result<List<String>>> continuation) {
        return MapperKt.checkException(new AnonymousClass2(j, list, null), continuation);
    }

    public final Object addAssetsPredefineAlbumId(long j, List<EcMedia> list, Continuation<? super Result<List<String>>> continuation) {
        return MapperKt.checkException(new C2427162(j, list, null), continuation);
    }

    public final Object modifyCover(long j, String str, Continuation<? super Result<Boolean>> continuation) {
        return MapperKt.checkException(new C2427232(j, str, null), continuation);
    }

    public final Object removeAssets(long j, List<String> list, Continuation<? super Result<Boolean>> continuation) {
        return MapperKt.checkException(new C2427242(j, list, null), continuation);
    }

    public final Object rename(long j, String str, Continuation<? super Result<Boolean>> continuation) {
        return MapperKt.checkException(new C2427252(j, str, null), continuation);
    }
}
