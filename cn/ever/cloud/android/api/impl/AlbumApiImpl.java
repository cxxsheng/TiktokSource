package cn.ever.cloud.android.api.impl;

import androidx.core.view.MotionEventCompat;
import cn.ever.cloud.android.api.AlbumApi;
import cn.ever.cloud.android.entity.Album;
import cn.ever.cloud.android.entity.AlbumChange;
import cn.ever.cloud.android.entity.Media;
import cn.ever.cloud.android.entity.PageData;
import cn.ever.cloud.android.entity.PageParams;
import cn.ever.cloud.android.exception.BizExceptionKt;
import cn.ever.cloud.android.services.AlbumService;
import cn.ever.cloud.android.services.AssetService;
import cn.ever.cloud.android.services.task.TaskService;
import cn.ever.cloud.utils.MeasureKt;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS367S0000000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;

/* loaded from: classes6.dex */
public final class AlbumApiImpl implements AlbumApi {
    public final AlbumService albumService;
    public final AssetService assetService;
    public final TaskService taskService;

    @Override // cn.ever.cloud.android.api.AlbumApi
    public Flow<AlbumChange> getChange(Long l) {
        return this.albumService.getAlbumChanges();
    }

    @DebugMetadata(c = "cn.ever.cloud.android.api.impl.AlbumApiImpl$getAlbums$2", f = "AlbumApiImpl.kt", i = {}, l = {MotionEventCompat.AXIS_GENERIC_10}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: cn.ever.cloud.android.api.impl.AlbumApiImpl$getAlbums$2, reason: invalid class name and case insensitive filesystem */
    public static final class C2426762 extends SuspendLambda implements Function1<Continuation<? super PageData<Album>>, Object> {
        public final /* synthetic */ PageParams $pageParams;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2426762(PageParams pageParams, Continuation continuation) {
            super(1, continuation);
            this.$pageParams = pageParams;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> completion) {
            Intrinsics.checkNotNullParameter(completion, "completion");
            return AlbumApiImpl.this.new C2426762(this.$pageParams, completion);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super PageData<Album>> continuation) {
            return ((BaseContinuationImpl) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @DebugMetadata(c = "cn.ever.cloud.android.api.impl.AlbumApiImpl$getAlbums$2$1", f = "AlbumApiImpl.kt", i = {}, l = {40}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: cn.ever.cloud.android.api.impl.AlbumApiImpl$getAlbums$2$1, reason: invalid class name */
        public static final class AnonymousClass1 extends SuspendLambda implements Function1<Continuation<? super PageData<Album>>, Object> {
            public int label;

            public AnonymousClass1(Continuation continuation) {
                super(1, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Continuation<?> completion) {
                Intrinsics.checkNotNullParameter(completion, "completion");
                return C2426762.this.new AnonymousClass1(completion);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Continuation<? super PageData<Album>> continuation) {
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
                    C2426762 c2426762 = C2426762.this;
                    AlbumService albumService = AlbumApiImpl.this.albumService;
                    String cursor = c2426762.$pageParams.getCursor();
                    int count = C2426762.this.$pageParams.getCount();
                    this.label = 1;
                    obj = albumService.fetchAlbums(cursor, count, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                return obj;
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
                AFLambdaS367S0000000_13 aFLambdaS367S0000000_13 = AFLambdaS367S0000000_13.get$arr$(1);
                this.label = 1;
                obj = MeasureKt.measureTimeForMonitor("getAlbums", null, anonymousClass1, aFLambdaS367S0000000_13, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return obj;
        }
    }

    @DebugMetadata(c = "cn.ever.cloud.android.api.impl.AlbumApiImpl$addAssets$2", f = "AlbumApiImpl.kt", i = {}, l = {81}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: cn.ever.cloud.android.api.impl.AlbumApiImpl$addAssets$2, reason: invalid class name */
    public static final class AnonymousClass2 extends SuspendLambda implements Function1<Continuation<? super List<? extends String>>, Object> {
        public final /* synthetic */ long $albumId;
        public final /* synthetic */ List $medias;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(List list, long j, Continuation continuation) {
            super(1, continuation);
            this.$medias = list;
            this.$albumId = j;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> completion) {
            Intrinsics.checkNotNullParameter(completion, "completion");
            return AlbumApiImpl.this.new AnonymousClass2(this.$medias, this.$albumId, completion);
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
                List<String> listImportUpsertChangeMedias = AlbumApiImpl.this.assetService.importUpsertChangeMedias(this.$medias);
                AlbumService albumService = AlbumApiImpl.this.albumService;
                long j = this.$albumId;
                this.label = 1;
                obj = albumService.addAssets(j, listImportUpsertChangeMedias, false, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return obj;
        }
    }

    @DebugMetadata(c = "cn.ever.cloud.android.api.impl.AlbumApiImpl$addAssetsPredefineAlbumId$2", f = "AlbumApiImpl.kt", i = {}, l = {91}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: cn.ever.cloud.android.api.impl.AlbumApiImpl$addAssetsPredefineAlbumId$2, reason: invalid class name and case insensitive filesystem */
    public static final class C2426702 extends SuspendLambda implements Function1<Continuation<? super List<? extends String>>, Object> {
        public final /* synthetic */ long $albumId;
        public final /* synthetic */ List $medias;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2426702(List list, long j, Continuation continuation) {
            super(1, continuation);
            this.$medias = list;
            this.$albumId = j;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> completion) {
            Intrinsics.checkNotNullParameter(completion, "completion");
            return AlbumApiImpl.this.new C2426702(this.$medias, this.$albumId, completion);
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
                List<String> listImportUpsertChangeMedias = AlbumApiImpl.this.assetService.importUpsertChangeMedias(this.$medias);
                AlbumService albumService = AlbumApiImpl.this.albumService;
                long j = this.$albumId;
                this.label = 1;
                obj = albumService.addAssets(j, listImportUpsertChangeMedias, true, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return obj;
        }
    }

    @DebugMetadata(c = "cn.ever.cloud.android.api.impl.AlbumApiImpl$create$2", f = "AlbumApiImpl.kt", i = {}, l = {50}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: cn.ever.cloud.android.api.impl.AlbumApiImpl$create$2, reason: invalid class name and case insensitive filesystem */
    public static final class C2426722 extends SuspendLambda implements Function1<Continuation<? super Album>, Object> {
        public final /* synthetic */ String $name;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2426722(String str, Continuation continuation) {
            super(1, continuation);
            this.$name = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> completion) {
            Intrinsics.checkNotNullParameter(completion, "completion");
            return AlbumApiImpl.this.new C2426722(this.$name, completion);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Album> continuation) {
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
                AlbumService albumService = AlbumApiImpl.this.albumService;
                String str = this.$name;
                this.label = 1;
                obj = albumService.createAlbum(str, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return obj;
        }
    }

    @DebugMetadata(c = "cn.ever.cloud.android.api.impl.AlbumApiImpl$createPredefineAlbum$2", f = "AlbumApiImpl.kt", i = {}, l = {56}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: cn.ever.cloud.android.api.impl.AlbumApiImpl$createPredefineAlbum$2, reason: invalid class name and case insensitive filesystem */
    public static final class C2426732 extends SuspendLambda implements Function1<Continuation<? super Album>, Object> {
        public final /* synthetic */ long $albumId;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2426732(long j, Continuation continuation) {
            super(1, continuation);
            this.$albumId = j;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> completion) {
            Intrinsics.checkNotNullParameter(completion, "completion");
            return AlbumApiImpl.this.new C2426732(this.$albumId, completion);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Album> continuation) {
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
                AlbumService albumService = AlbumApiImpl.this.albumService;
                long j = this.$albumId;
                this.label = 1;
                obj = albumService.createPredefineAlbum(j, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return obj;
        }
    }

    @DebugMetadata(c = "cn.ever.cloud.android.api.impl.AlbumApiImpl$delete$2", f = "AlbumApiImpl.kt", i = {}, l = {68}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: cn.ever.cloud.android.api.impl.AlbumApiImpl$delete$2, reason: invalid class name and case insensitive filesystem */
    public static final class C2426742 extends SuspendLambda implements Function1<Continuation<? super Boolean>, Object> {
        public final /* synthetic */ long $albumId;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2426742(long j, Continuation continuation) {
            super(1, continuation);
            this.$albumId = j;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> completion) {
            Intrinsics.checkNotNullParameter(completion, "completion");
            return AlbumApiImpl.this.new C2426742(this.$albumId, completion);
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
                AlbumService albumService = AlbumApiImpl.this.albumService;
                long j = this.$albumId;
                this.label = 1;
                obj = albumService.deleteAlbum(j, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return obj;
        }
    }

    @DebugMetadata(c = "cn.ever.cloud.android.api.impl.AlbumApiImpl$getAlbumInfo$2", f = "AlbumApiImpl.kt", i = {}, l = {32}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: cn.ever.cloud.android.api.impl.AlbumApiImpl$getAlbumInfo$2, reason: invalid class name and case insensitive filesystem */
    public static final class C2426752 extends SuspendLambda implements Function1<Continuation<? super Album>, Object> {
        public final /* synthetic */ long $albumId;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2426752(long j, Continuation continuation) {
            super(1, continuation);
            this.$albumId = j;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> completion) {
            Intrinsics.checkNotNullParameter(completion, "completion");
            return AlbumApiImpl.this.new C2426752(this.$albumId, completion);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Album> continuation) {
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
                AlbumService albumService = AlbumApiImpl.this.albumService;
                long j = this.$albumId;
                this.label = 1;
                obj = albumService.getAlbum(j, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return obj;
        }
    }

    @DebugMetadata(c = "cn.ever.cloud.android.api.impl.AlbumApiImpl$modifyCover$2", f = "AlbumApiImpl.kt", i = {}, l = {BaseNotice.CREATOR}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: cn.ever.cloud.android.api.impl.AlbumApiImpl$modifyCover$2, reason: invalid class name and case insensitive filesystem */
    public static final class C2426772 extends SuspendLambda implements Function1<Continuation<? super Boolean>, Object> {
        public final /* synthetic */ long $albumId;
        public final /* synthetic */ String $assetId;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2426772(long j, String str, Continuation continuation) {
            super(1, continuation);
            this.$albumId = j;
            this.$assetId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> completion) {
            Intrinsics.checkNotNullParameter(completion, "completion");
            return AlbumApiImpl.this.new C2426772(this.$albumId, this.$assetId, completion);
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
                AlbumService albumService = AlbumApiImpl.this.albumService;
                long j = this.$albumId;
                String str = this.$assetId;
                this.label = 1;
                obj = albumService.modifyAlbumCover(j, str, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return obj;
        }
    }

    @DebugMetadata(c = "cn.ever.cloud.android.api.impl.AlbumApiImpl$rename$2", f = "AlbumApiImpl.kt", i = {}, l = {74}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: cn.ever.cloud.android.api.impl.AlbumApiImpl$rename$2, reason: invalid class name and case insensitive filesystem */
    public static final class C2426792 extends SuspendLambda implements Function1<Continuation<? super Boolean>, Object> {
        public final /* synthetic */ long $albumId;
        public final /* synthetic */ String $name;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2426792(long j, String str, Continuation continuation) {
            super(1, continuation);
            this.$albumId = j;
            this.$name = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> completion) {
            Intrinsics.checkNotNullParameter(completion, "completion");
            return AlbumApiImpl.this.new C2426792(this.$albumId, this.$name, completion);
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
                AlbumService albumService = AlbumApiImpl.this.albumService;
                long j = this.$albumId;
                String str = this.$name;
                this.label = 1;
                obj = albumService.renameAlbum(j, str, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return obj;
        }
    }

    @DebugMetadata(c = "cn.ever.cloud.android.api.impl.AlbumApiImpl$cancelAndRemove$2", f = "AlbumApiImpl.kt", i = {}, l = {110, 117}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: cn.ever.cloud.android.api.impl.AlbumApiImpl$cancelAndRemove$2, reason: invalid class name and case insensitive filesystem */
    public static final class C2426712 extends SuspendLambda implements Function1<Continuation<? super Boolean>, Object> {
        public final /* synthetic */ long $albumId;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2426712(long j, Continuation continuation) {
            super(1, continuation);
            this.$albumId = j;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> completion) {
            Intrinsics.checkNotNullParameter(completion, "completion");
            return AlbumApiImpl.this.new C2426712(this.$albumId, completion);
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
                if (i != 1) {
                    if (i == 2) {
                        ResultKt.throwOnFailure(obj);
                        return Boxing.boxBoolean(true);
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            } else {
                ResultKt.throwOnFailure(obj);
                TaskService taskService = AlbumApiImpl.this.taskService;
                String strValueOf = String.valueOf(this.$albumId);
                this.label = 1;
                if (taskService.cancelByGroupKey(1, strValueOf, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            AlbumService albumService = AlbumApiImpl.this.albumService;
            long j = this.$albumId;
            this.label = 2;
            if (albumService.removeLocalAssets(j, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return Boxing.boxBoolean(true);
        }
    }

    @DebugMetadata(c = "cn.ever.cloud.android.api.impl.AlbumApiImpl$removeAssets$2", f = "AlbumApiImpl.kt", i = {}, l = {99, 101}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: cn.ever.cloud.android.api.impl.AlbumApiImpl$removeAssets$2, reason: invalid class name and case insensitive filesystem */
    public static final class C2426782 extends SuspendLambda implements Function1<Continuation<? super Boolean>, Object> {
        public final /* synthetic */ long $albumId;
        public final /* synthetic */ List $assetIds;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2426782(long j, List list, Continuation continuation) {
            super(1, continuation);
            this.$albumId = j;
            this.$assetIds = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> completion) {
            Intrinsics.checkNotNullParameter(completion, "completion");
            return AlbumApiImpl.this.new C2426782(this.$albumId, this.$assetIds, completion);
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
                if (i != 1) {
                    if (i == 2) {
                        ResultKt.throwOnFailure(obj);
                        return Boxing.boxBoolean(true);
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            } else {
                ResultKt.throwOnFailure(obj);
                TaskService taskService = AlbumApiImpl.this.taskService;
                String strValueOf = String.valueOf(this.$albumId);
                List<String> list = this.$assetIds;
                this.label = 1;
                if (taskService.cancelItems(1, strValueOf, list, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            AlbumService albumService = AlbumApiImpl.this.albumService;
            long j = this.$albumId;
            List<String> list2 = this.$assetIds;
            this.label = 2;
            if (albumService.removeAssets(j, list2, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return Boxing.boxBoolean(true);
        }
    }

    @Override // cn.ever.cloud.android.api.AlbumApi
    public Object cancelAndRemove(long j, Continuation<? super Boolean> continuation) {
        return BizExceptionKt.checkException(new C2426712(j, null), continuation);
    }

    @Override // cn.ever.cloud.android.api.AlbumApi
    public Object create(String str, Continuation<? super Album> continuation) {
        return BizExceptionKt.checkException(new C2426722(str, null), continuation);
    }

    @Override // cn.ever.cloud.android.api.AlbumApi
    public Object createPredefineAlbum(long j, Continuation<? super Album> continuation) {
        return BizExceptionKt.checkException(new C2426732(j, null), continuation);
    }

    @Override // cn.ever.cloud.android.api.AlbumApi
    public Object delete(long j, Continuation<? super Boolean> continuation) {
        return BizExceptionKt.checkException(new C2426742(j, null), continuation);
    }

    @Override // cn.ever.cloud.android.api.AlbumApi
    public Object getAlbumInfo(long j, Continuation<? super Album> continuation) {
        return BizExceptionKt.checkException(new C2426752(j, null), continuation);
    }

    @Override // cn.ever.cloud.android.api.AlbumApi
    public Object getAlbums(PageParams pageParams, Continuation<? super PageData<Album>> continuation) {
        return BizExceptionKt.checkException(new C2426762(pageParams, null), continuation);
    }

    @Override // cn.ever.cloud.android.api.AlbumApi
    public Object addAssets(long j, List<Media> list, Continuation<? super List<String>> continuation) {
        return BizExceptionKt.checkException(new AnonymousClass2(list, j, null), continuation);
    }

    @Override // cn.ever.cloud.android.api.AlbumApi
    public Object addAssetsPredefineAlbumId(long j, List<Media> list, Continuation<? super List<String>> continuation) {
        return BizExceptionKt.checkException(new C2426702(list, j, null), continuation);
    }

    @Override // cn.ever.cloud.android.api.AlbumApi
    public Object modifyCover(long j, String str, Continuation<? super Boolean> continuation) {
        return BizExceptionKt.checkException(new C2426772(j, str, null), continuation);
    }

    @Override // cn.ever.cloud.android.api.AlbumApi
    public Object removeAssets(long j, List<String> list, Continuation<? super Boolean> continuation) {
        return BizExceptionKt.checkException(new C2426782(j, list, null), continuation);
    }

    @Override // cn.ever.cloud.android.api.AlbumApi
    public Object rename(long j, String str, Continuation<? super Boolean> continuation) {
        return BizExceptionKt.checkException(new C2426792(j, str, null), continuation);
    }

    public AlbumApiImpl(AlbumService albumService, TaskService taskService, AssetService assetService) {
        Intrinsics.checkNotNullParameter(albumService, "albumService");
        Intrinsics.checkNotNullParameter(taskService, "taskService");
        Intrinsics.checkNotNullParameter(assetService, "assetService");
        this.albumService = albumService;
        this.taskService = taskService;
        this.assetService = assetService;
    }
}
