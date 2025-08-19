package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.shortvideo.AVApiImpl;
import com.ss.android.ugc.aweme.shortvideo.network.factory.CreativeNetworkFactory;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishDeclareApi;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishDeclareData;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishDeclareModel;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishDeclareOption;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import io.reactivex.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TB4, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TB4 {
    public static PublishDeclareModel LIZ;
    public static boolean LIZIZ;

    public static boolean LIZ(String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        if (Intrinsics.areEqual(scene, "advanced")) {
            return C746650TAm.LIZ();
        }
        if (Intrinsics.areEqual(scene, "publish_page")) {
            return C019W.LIZ();
        }
        return false;
    }

    public static void LIZIZ(final Function1 function1) {
        String strLIZIZ = AVApiImpl.LIZ().LIZIZ();
        Intrinsics.checkNotNullExpressionValue(strLIZIZ, "getAPI_URL_PREFIX_SI(...)");
        ((PublishDeclareApi) CreativeNetworkFactory.LIZ(strLIZIZ, PublishDeclareApi.class, 1316, null)).getSetting("self_media_before_publish").subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Observer<PublishDeclareModel>() { // from class: X.0TB3
            @Override // io.reactivex.Observer
            public final void onComplete() {
            }

            @Override // io.reactivex.Observer
            public final void onSubscribe(Disposable d) {
                Intrinsics.checkNotNullParameter(d, "d");
            }

            @Override // io.reactivex.Observer
            public final void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
                Function1<PublishDeclareModel, Unit> function12 = function1;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("get setting failed ");
                sb.append(e);
                String msg = StringBuilderCache.release(sb);
                Intrinsics.checkNotNullParameter(msg, "msg");
                if (function12 != null) {
                    function12.invoke(null);
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // io.reactivex.Observer
            public final void onNext(PublishDeclareModel publishDeclareModel) {
                List<PublishDeclareOption> options;
                PublishDeclareData data;
                List<PublishDeclareOption> options2;
                PublishDeclareModel response = publishDeclareModel;
                Intrinsics.checkNotNullParameter(response, "response");
                Function1<PublishDeclareModel, Unit> function12 = function1;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("get setting success: ");
                sb.append(response);
                String msg = StringBuilderCache.release(sb);
                Intrinsics.checkNotNullParameter(msg, "msg");
                C0TB4.LIZ = response;
                Boolean declareClose = response.getDeclareClose();
                if (declareClose != null) {
                    C0TB4.LIZIZ = declareClose.booleanValue();
                }
                PublishDeclareModel publishDeclareModel2 = C0TB4.LIZ;
                T t2 = 0;
                if (publishDeclareModel2 != null) {
                    PublishDeclareData data2 = publishDeclareModel2.getData();
                    if (data2 != null) {
                        options = data2.getOptions();
                    } else {
                        options = null;
                    }
                    if ((options == null || options.isEmpty()) && (data = publishDeclareModel2.getData()) != null) {
                        data.setOptions(new ArrayList());
                    }
                    PublishDeclareOption publishDeclareOption = new PublishDeclareOption();
                    publishDeclareOption.setGroup("0");
                    publishDeclareOption.setSelected(true);
                    publishDeclareOption.setText("不添加自主声明");
                    PublishDeclareData data3 = publishDeclareModel2.getData();
                    if (data3 != null && (options2 = data3.getOptions()) != null) {
                        options2.add(0, publishDeclareOption);
                    }
                }
                if (C0TB4.LIZIZ) {
                    if (function12 != null) {
                        function12.invoke(null);
                        return;
                    }
                    return;
                }
                CallScope callScope = new CallScope();
                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                if (!callScope.getHasMatched()) {
                    CallResult callResult = callScope.getCallResult();
                    if (function12 != null) {
                        function12.invoke(C0TB4.LIZ);
                        t2 = Unit.INSTANCE;
                    }
                    callResult.value = t2;
                }
                callScope.getCallResult();
            }
        });
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [T, kotlin.Unit] */
    public static void LIZJ(String scene, Function1 function1) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        if (!LIZ(scene)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("scene: ");
            sb.append(scene);
            sb.append(" | ab is close,return");
            String msg = StringBuilderCache.release(sb);
            Intrinsics.checkNotNullParameter(msg, "msg");
            function1.invoke(null);
            return;
        }
        if (LIZ == null) {
            LIZIZ(function1);
            return;
        }
        if (LIZIZ) {
            function1.invoke(null);
            return;
        }
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            function1.invoke(LIZ);
            callResult.value = Unit.INSTANCE;
        }
        callScope.getCallResult();
    }
}
