package com.bytedance.android.live.openplatform.impl.base.utils;

import Y.ACListenerS17S0200100_2;
import Y.AConsumerS117S0100000_30;
import android.graphics.PointF;
import android.net.Uri;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.drawable.ScalingUtils;
import com.facebook.drawee.generic.GenericDraweeHierarchyBuilder;
import com.facebook.drawee.generic.RoundingParams;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS371S0000000_16;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes25.dex */
public final class KtExtensionKt {
    public static final JSONObject LJI(Map<String, String> map) throws JSONException {
        Intrinsics.checkNotNullParameter(map, "<this>");
        JSONObject jSONObject = new JSONObject();
        for (Map.Entry<String, String> entry : map.entrySet()) {
            jSONObject.put(entry.getKey(), entry.getValue());
        }
        return jSONObject;
    }

    public static final Map<String, String> LJII(JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        HashMap map = new HashMap();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            map.put(next, jSONObject.get(next).toString());
        }
        return map;
    }

    public static void LIZJ(View view, Function0 function0) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS17S0200100_2(500L, new Ref.LongRef(), function0, 3));
    }

    public static final void LJ(View view, Boolean bool) {
        int i;
        Intrinsics.checkNotNullParameter(view, "<this>");
        if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
            i = 0;
        } else {
            i = 8;
        }
        view.setVisibility(i);
    }

    public static final boolean LIZ(String str, String str2) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(str, "<this>");
        try {
            objCreateFailure = Boolean.valueOf(Uri.parse(str).equals(Uri.parse(str2)));
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.o.im.ba.ut.kte", "equri", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        Boolean bool = (Boolean) objCreateFailure;
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public static final <T> Disposable LJFF(Observable<T> observable, Function1<? super T, Unit> function1) {
        Intrinsics.checkNotNullParameter(observable, "<this>");
        Disposable disposableSubscribe = observable.subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS893S0100000_9((Function1) function1, 12), 380), new AConsumerS117S0100000_30((Function1) AFLambdaS371S0000000_16.get$arr$(0), 380));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        return disposableSubscribe;
    }

    public static final void LIZLLL(String key, Object value, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        if (!jSONObject.has(key)) {
            try {
                Result.m1866constructorimpl(jSONObject.put(key, value));
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.l.o.im.ba.ut.kte", "puifabs2", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
    }

    public static void LIZIZ(SimpleDraweeView simpleDraweeView, String str, ScalingUtils.ScaleType scaleType, PointF focusPoint, int i) {
        if ((i & 2) != 0) {
            scaleType = ScalingUtils.ScaleType.FOCUS_CROP;
        }
        if ((i & 4) != 0) {
            focusPoint = new PointF(0.5f, 0.5f);
        }
        Intrinsics.checkNotNullParameter(simpleDraweeView, "<this>");
        Intrinsics.checkNotNullParameter(scaleType, "scaleType");
        Intrinsics.checkNotNullParameter(focusPoint, "focusPoint");
        if (str != null && str.length() != 0) {
            GenericDraweeHierarchyBuilder genericDraweeHierarchyBuilder = new GenericDraweeHierarchyBuilder(simpleDraweeView.getResources());
            genericDraweeHierarchyBuilder.setActualImageScaleType(scaleType);
            genericDraweeHierarchyBuilder.setActualImageFocusPoint(focusPoint);
            genericDraweeHierarchyBuilder.setRoundingParams(RoundingParams.fromCornersRadii(0.0f, 0.0f, 0.0f, 0.0f));
            simpleDraweeView.setHierarchy(genericDraweeHierarchyBuilder.build());
            simpleDraweeView.setImageURI(str);
            return;
        }
        simpleDraweeView.setImageResource(R.color.white);
    }
}
