package com.bytedance.alligator.tools.now.camera.publish;

import X.C1772090w6e;
import android.content.Context;
import com.bytedance.alligator.tools.now.camera.utils.CloseSaveLocalUtils;
import com.ss.android.ugc.aweme.filter.FilterBean;
import com.ss.android.ugc.tools.utils.FileUtils;
import java.text.SimpleDateFormat;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;

@DebugMetadata(c = "com.bytedance.alligator.tools.now.camera.publish.NowPublishViewModel$savePhotoToLocal$1", f = "NowPublishViewModel.kt", i = {}, l = {407}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes30.dex */
public final class NowPublishViewModel$savePhotoToLocal$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Context $context;
    public final /* synthetic */ NowPublishFileSaveHandler $fileHandler;
    public final /* synthetic */ boolean $isAutoSave;
    public final /* synthetic */ Function2<Boolean, String, Unit> $onSave;
    public final /* synthetic */ C1772090w6e $shootResult;
    public final /* synthetic */ boolean $usePolaroidStyle;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public NowPublishViewModel$savePhotoToLocal$1(NowPublishFileSaveHandler nowPublishFileSaveHandler, Function2<? super Boolean, ? super String, Unit> function2, Context context, boolean z, C1772090w6e c1772090w6e, boolean z2, Continuation<? super NowPublishViewModel$savePhotoToLocal$1> continuation) {
        super(2, continuation);
        this.$fileHandler = nowPublishFileSaveHandler;
        this.$onSave = function2;
        this.$context = context;
        this.$isAutoSave = z;
        this.$shootResult = c1772090w6e;
        this.$usePolaroidStyle = z2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new NowPublishViewModel$savePhotoToLocal$1(this.$fileHandler, this.$onSave, this.$context, this.$isAutoSave, this.$shootResult, this.$usePolaroidStyle, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objBoxInt;
        Object objFirstOrNull = obj;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(objFirstOrNull);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(objFirstOrNull);
            NowPublishFileSaveHandler$observeFileSaveFinish$$inlined$map$1 nowPublishFileSaveHandler$observeFileSaveFinish$$inlined$map$1 = new NowPublishFileSaveHandler$observeFileSaveFinish$$inlined$map$1(new NowPublishFileSaveHandler$observeFileSaveFinish$$inlined$filterIsInstance$1(this.$fileHandler.LIZIZ));
            this.label = 1;
            objFirstOrNull = FlowKt.firstOrNull(nowPublishFileSaveHandler$observeFileSaveFinish$$inlined$map$1, this);
            if (objFirstOrNull == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        String str = (String) objFirstOrNull;
        if (str != null && FileUtils.LIZJ(str)) {
            SimpleDateFormat simpleDateFormat = CloseSaveLocalUtils.LIZ;
            Context context = this.$context;
            boolean z = this.$isAutoSave;
            FilterBean filterBean = this.$shootResult.LJIILL;
            if (filterBean != null) {
                objBoxInt = Boxing.boxInt(filterBean.getId());
            } else {
                objBoxInt = "";
            }
            String strValueOf = String.valueOf(objBoxInt);
            boolean z2 = this.$usePolaroidStyle;
            final Function2<Boolean, String, Unit> function2 = this.$onSave;
            CloseSaveLocalUtils.LJI(context, str, z, strValueOf, z2, null, new Function2<Boolean, String, Unit>() { // from class: com.bytedance.alligator.tools.now.camera.publish.NowPublishViewModel$savePhotoToLocal$1.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Boolean bool, String str2) {
                    boolean zBooleanValue = bool.booleanValue();
                    String str3 = str2;
                    Function2<Boolean, String, Unit> function22 = function2;
                    if (function22 != null) {
                        function22.invoke(Boolean.valueOf(zBooleanValue), str3);
                    }
                    return Unit.INSTANCE;
                }
            }, 64);
            return Unit.INSTANCE;
        }
        Function2<Boolean, String, Unit> function22 = this.$onSave;
        if (function22 != null) {
            function22.invoke(Boxing.boxBoolean(false), "file not exist");
        }
        return Unit.INSTANCE;
    }
}
