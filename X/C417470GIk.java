package X;

import android.app.Activity;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.aigc.error.UploadTaskException;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelListResponse;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiProfileTaskResponse;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.LoraUgcPrompt;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.IAIGCLoraService;
import com.ss.android.ugc.aweme.services.video.IActivityNameService;
import com.ss.android.ugc.aweme.servicimpl.aicreation.queue.AICreationPortraitModelPresenter$handleLoraCreateModel$1;
import com.ss.android.ugc.aweme.servicimpl.aicreation.queue.AICreationQueueInfoActivity;
import com.ss.android.ugc.aweme.tools.infini.effect.ai.AICreationQueueStateHandlerKt;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;

/* renamed from: X.0GIk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C417470GIk {
    public final Function3<AiProfileTaskResponse, Effect, AiPortraitModelListResponse, Unit> LIZ;
    public final Function2<AiProfileTaskResponse, Throwable, Unit> LIZIZ;
    public C532640Knz LIZJ;
    public long LIZLLL;
    public final C0GGT LJ = new CoroutineExceptionHandler() { // from class: X.0GGT
        @Override // kotlin.coroutines.CoroutineContext.Element
        public final CoroutineContext.Key<?> getKey() {
            return CoroutineExceptionHandler.Key;
        }

        @Override // kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
        public final <E extends CoroutineContext.Element> E get(CoroutineContext.Key<E> key) {
            return (E) CoroutineExceptionHandler.DefaultImpls.get(this, key);
        }

        @Override // kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
        public final CoroutineContext minusKey(CoroutineContext.Key<?> key) {
            return CoroutineExceptionHandler.DefaultImpls.minusKey(this, key);
        }

        @Override // kotlin.coroutines.CoroutineContext
        public final CoroutineContext plus(CoroutineContext coroutineContext) {
            return CoroutineExceptionHandler.DefaultImpls.plus(this, coroutineContext);
        }

        @Override // kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
        public final <R> R fold(R r, Function2<? super R, ? super CoroutineContext.Element, ? extends R> function2) {
            return (R) CoroutineExceptionHandler.DefaultImpls.fold(this, r, function2);
        }

        @Override // kotlinx.coroutines.CoroutineExceptionHandler
        public final void handleException(CoroutineContext context, Throwable exception) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(exception, "exception");
            if (exception instanceof UploadTaskException) {
                Function2<AiProfileTaskResponse, Throwable, Unit> function2 = this.a.LIZIZ;
                if (function2 != null) {
                    function2.invoke(null, exception);
                }
                C1776250wDM c1776250wDM = C1776250wDM.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("lora queue failed, errorCode=");
                UploadTaskException uploadTaskException = (UploadTaskException) exception;
                sb.append(uploadTaskException.getErrorCode());
                C1G59.LJII(c1776250wDM, "ai_creation_async", StringBuilderCache.release(sb));
                long j = this.a.LIZLLL;
                String effectId = uploadTaskException.getEffectId();
                int errorCode = uploadTaskException.getErrorCode();
                AICreationQueueStateHandlerKt.LJFF(false, Long.valueOf(j), null, effectId, 3, Integer.valueOf(errorCode), uploadTaskException.getErrorMsg(), Boolean.TRUE);
                return;
            }
            C1776250wDM c1776250wDM2 = C1776250wDM.LIZIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("lora queue failed, errorCode=");
            sb2.append(exception.getMessage());
            C1G59.LJII(c1776250wDM2, "ai_creation_async", StringBuilderCache.release(sb2));
        }
    };

    public static void LIZ(AICreationQueueInfoActivity activity) {
        Class<? extends Activity> mvChoosePhotoActivityClass;
        Class<? extends Activity> aICreationCreateLoraActivity;
        Class<? extends Activity> aICreationLoraUploadResultActivity;
        Class<? extends Activity> aICreationCreateActivity;
        IActivityNameService iActivityNameServiceClassnameService;
        IActivityNameService iActivityNameServiceClassnameService2;
        IActivityNameService iActivityNameServiceClassnameService3;
        IActivityNameService iActivityNameServiceClassnameService4;
        IActivityNameService iActivityNameServiceClassnameService5;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Activity previousActivity = ActivityStack.getPreviousActivity(activity);
        if (previousActivity == null) {
            return;
        }
        IExternalService.Companion companion = IExternalService.Companion;
        IExternalService orNull = companion.getOrNull();
        Class<? extends Activity> aICreationMultiLoraChooseActivity = null;
        if (orNull != null && (iActivityNameServiceClassnameService5 = orNull.classnameService()) != null) {
            mvChoosePhotoActivityClass = iActivityNameServiceClassnameService5.getMvChoosePhotoActivityClass();
        } else {
            mvChoosePhotoActivityClass = null;
        }
        IExternalService orNull2 = companion.getOrNull();
        if (orNull2 != null && (iActivityNameServiceClassnameService4 = orNull2.classnameService()) != null) {
            aICreationCreateLoraActivity = iActivityNameServiceClassnameService4.getAICreationCreateLoraActivity();
        } else {
            aICreationCreateLoraActivity = null;
        }
        IExternalService orNull3 = companion.getOrNull();
        if (orNull3 != null && (iActivityNameServiceClassnameService3 = orNull3.classnameService()) != null) {
            aICreationLoraUploadResultActivity = iActivityNameServiceClassnameService3.getAICreationLoraUploadResultActivity();
        } else {
            aICreationLoraUploadResultActivity = null;
        }
        IExternalService orNull4 = companion.getOrNull();
        if (orNull4 != null && (iActivityNameServiceClassnameService2 = orNull4.classnameService()) != null) {
            aICreationCreateActivity = iActivityNameServiceClassnameService2.getAICreationCreateActivity();
        } else {
            aICreationCreateActivity = null;
        }
        IExternalService orNull5 = companion.getOrNull();
        if (orNull5 != null && (iActivityNameServiceClassnameService = orNull5.classnameService()) != null) {
            aICreationMultiLoraChooseActivity = iActivityNameServiceClassnameService.getAICreationMultiLoraChooseActivity();
        }
        Class<?> cls = previousActivity.getClass();
        if (Intrinsics.areEqual(cls, mvChoosePhotoActivityClass)) {
            previousActivity.finish();
            Iterator it = ArrayIteratorKt.iterator(ActivityStack.getActivityStack());
            while (it.hasNext()) {
                Activity activity2 = (Activity) it.next();
                if (Intrinsics.areEqual(activity2.getClass(), aICreationCreateLoraActivity)) {
                    activity2.finish();
                    return;
                }
            }
            return;
        }
        if (Intrinsics.areEqual(cls, aICreationCreateLoraActivity)) {
            previousActivity.finish();
            return;
        }
        if (Intrinsics.areEqual(cls, aICreationLoraUploadResultActivity)) {
            previousActivity.finish();
            Iterator it2 = ArrayIteratorKt.iterator(ActivityStack.getActivityStack());
            while (it2.hasNext()) {
                Activity activity3 = (Activity) it2.next();
                if (Intrinsics.areEqual(activity3.getClass(), aICreationLoraUploadResultActivity) || Intrinsics.areEqual(activity3.getClass(), mvChoosePhotoActivityClass) || Intrinsics.areEqual(activity3.getClass(), aICreationCreateLoraActivity)) {
                    activity3.finish();
                    return;
                }
            }
            return;
        }
        if (Intrinsics.areEqual(cls, aICreationCreateActivity)) {
            previousActivity.finish();
        } else {
            if (!Intrinsics.areEqual(cls, aICreationMultiLoraChooseActivity)) {
                return;
            }
            previousActivity.finish();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [X.0GGT] */
    public C417470GIk(Function3<? super AiProfileTaskResponse, ? super Effect, ? super AiPortraitModelListResponse, Unit> function3, Function2<? super AiProfileTaskResponse, ? super Throwable, Unit> function2) {
        this.LIZ = function3;
        this.LIZIZ = function2;
    }

    public static Job LIZIZ(C417470GIk c417470GIk, String str, Effect effect, ArrayList arrayList, List cameraPhotoUris, Float f, boolean z, boolean z2, Boolean bool, LoraUgcPrompt loraUgcPrompt, Boolean bool2, IAIGCLoraService.Business business, String str2, boolean z3, int i) {
        boolean z4 = z3;
        IAIGCLoraService.Business business2 = business;
        LoraUgcPrompt loraUgcPrompt2 = loraUgcPrompt;
        Boolean bool3 = bool;
        boolean z5 = z2;
        Boolean bool4 = bool2;
        boolean z6 = z;
        if ((i & 32) != 0) {
            z6 = false;
        }
        if ((i & 64) != 0) {
            z5 = false;
        }
        if ((i & 128) != 0) {
            bool3 = Boolean.FALSE;
        }
        String str3 = null;
        if ((i & 256) != 0) {
            loraUgcPrompt2 = null;
        }
        if ((i & 512) != 0) {
            bool4 = Boolean.FALSE;
        }
        if ((i & 1024) != 0) {
            business2 = null;
        }
        if ((i & 2048) == 0) {
            str3 = str2;
        }
        if ((i & 4096) != 0) {
            z4 = false;
        }
        Intrinsics.checkNotNullParameter(cameraPhotoUris, "cameraPhotoUris");
        if (!z6) {
            AICreationQueueStateHandlerKt.LJII(3, Boolean.TRUE, str);
        }
        c417470GIk.LIZLLL = System.currentTimeMillis();
        return BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO().plus(c417470GIk.LJ)), null, null, new AICreationPortraitModelPresenter$handleLoraCreateModel$1(z6, str, effect, c417470GIk, arrayList, cameraPhotoUris, f, bool3, loraUgcPrompt2, bool4, z4, z5, business2, str3, null), 3, null);
    }
}
