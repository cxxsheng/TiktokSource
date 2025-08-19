package com.bytedance.android.format.utils;

import X.C0MAO;
import X.C12M5;
import X.C1637570sbg;
import X.C2202641B2l;
import X.C2202751B2w;
import X.C2271251DoO;
import X.C2277211Dy0;
import X.C2277901Dz7;
import X.C2278111DzS;
import X.C2278181DzZ;
import X.C945080aal;
import X.InterfaceC2202731B2u;
import Y.AFunctionS446S0100000_13;
import android.content.Context;
import android.os.Bundle;
import com.bytedance.android.format.api.FormatApi;
import com.bytedance.android.format.model.AiPlayGenerateRequest;
import com.bytedance.android.format.model.FormatLivePlayInfo;
import com.bytedance.android.formatimpl.service.FormatOuterService;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.ALambdaS933S0100000_49;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONObject;

/* loaded from: classes46.dex */
public final class AiPlayUtils {
    public static final /* synthetic */ int LIZ = 0;

    public static Observable LIZIZ(C2278111DzS request) {
        Observable<C12M5<C0MAO>> observableError;
        FormatApi formatApi = C2277901Dz7.LIZ;
        Intrinsics.checkNotNullParameter(request, "request");
        FormatApi formatApi2 = C2277901Dz7.LIZ;
        if (formatApi2 == null || (observableError = formatApi2.getAiProductGenerationResult(request.LIZIZ(), request.LIZ())) == null) {
            observableError = Observable.error(new IllegalStateException("formatApi is null"));
            Intrinsics.checkNotNullExpressionValue(observableError, "error(...)");
        }
        Observable<R> observableFlatMap = observableError.flatMap(new AFunctionS446S0100000_13(new ALambdaS897S0100000_13(request, 21), 1));
        Intrinsics.checkNotNullExpressionValue(observableFlatMap, "flatMap(...)");
        return observableFlatMap;
    }

    public static Observable LIZJ(AiPlayGenerateRequest request) {
        Observable<C12M5<C2278181DzZ>> observableError;
        Intrinsics.checkNotNullParameter(request, "request");
        FormatApi formatApi = C2277901Dz7.LIZ;
        FormatApi formatApi2 = C2277901Dz7.LIZ;
        if (formatApi2 == null || (observableError = formatApi2.startAiProductGeneration(request)) == null) {
            observableError = Observable.error(new IllegalStateException("formatApi is null"));
            Intrinsics.checkNotNullExpressionValue(observableError, "error(...)");
        }
        Observable<R> observableFlatMap = observableError.flatMap(new AFunctionS446S0100000_13(new ALambdaS933S0100000_49(request, 80), 1));
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        Observable observableCompose = observableFlatMap.compose(new C945080aal());
        Intrinsics.checkNotNullExpressionValue(observableCompose, "compose(...)");
        return observableCompose;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11, types: [T, java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v9, types: [T, java.lang.Object, java.lang.String] */
    public static Observable LIZ(final Context ctx, final String playId, String str) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(playId, "playId");
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = "";
        final Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        objectRef2.element = "";
        try {
            JSONObject jSONObject = new JSONObject(str);
            ?? OptString = jSONObject.optString("enter_from");
            Intrinsics.checkNotNullExpressionValue(OptString, "optString(...)");
            objectRef.element = OptString;
            ?? OptString2 = jSONObject.optString("enter_method");
            Intrinsics.checkNotNullExpressionValue(OptString2, "optString(...)");
            objectRef2.element = OptString2;
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.for.ut.AiPlayUtils", "jumpEditPageByPlayId", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        FormatApi formatApi = C2277901Dz7.LIZ;
        Observable observableFlatMap = C2277901Dz7.LIZJ(new C2271251DoO(playId, (String) objectRef.element, (String) objectRef2.element, "", "")).flatMap(new AFunctionS446S0100000_13(new Function1<C12M5<FormatLivePlayInfo>, ObservableSource<? extends Pair<? extends Integer, ? extends String>>>() { // from class: com.bytedance.android.format.utils.AiPlayUtils$jumpEditPageByPlayId$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ ObservableSource<? extends Pair<? extends Integer, ? extends String>> invoke(C12M5<FormatLivePlayInfo> c12m5) {
                C12M5<FormatLivePlayInfo> it = c12m5;
                Intrinsics.checkNotNullParameter(it, "it");
                FormatLivePlayInfo playContent = it.LIZJ;
                Context ctx2 = ctx;
                String playId2 = playId;
                String enterFrom = objectRef.element;
                String enterMethod = objectRef2.element;
                Intrinsics.checkNotNullParameter(ctx2, "ctx");
                Intrinsics.checkNotNullParameter(playContent, "playContent");
                Intrinsics.checkNotNullParameter(playId2, "playId");
                Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
                Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
                C2277211Dy0.LIZIZ(playId2, playContent);
                C2202751B2w c2202751B2w = new C2202751B2w(ctx2, playId2, "", 1);
                Bundle bundle = new Bundle();
                bundle.putInt("task_type", playContent.getTaskType());
                bundle.putInt("play_type", 4);
                c2202751B2w.LJ = bundle;
                Bundle bundle2 = new Bundle();
                bundle2.putString("enter_from", enterFrom);
                bundle2.putString("enter_method", enterMethod);
                c2202751B2w.LJFF = bundle2;
                FormatOuterService.LJIIIIZZ().LJI();
                C2202641B2l.LIZ.LIZIZ(c2202751B2w, new InterfaceC2202731B2u() { // from class: X.1Dza
                    @Override // X.InterfaceC2202731B2u
                    public final void LIZ(String reason, boolean z) {
                        Intrinsics.checkNotNullParameter(reason, "reason");
                    }
                });
                return Observable.just(new Pair(0, "success"));
            }
        }, 1));
        Intrinsics.checkNotNullExpressionValue(observableFlatMap, "flatMap(...)");
        return observableFlatMap;
    }
}
