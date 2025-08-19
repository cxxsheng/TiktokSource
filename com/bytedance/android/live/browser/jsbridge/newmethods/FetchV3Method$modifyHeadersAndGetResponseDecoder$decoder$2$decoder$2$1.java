package com.bytedance.android.live.browser.jsbridge.newmethods;

import com.bytedance.android.livesdkapi.model.HttpResponse;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes25.dex */
public /* synthetic */ class FetchV3Method$modifyHeadersAndGetResponseDecoder$decoder$2$decoder$2$1 extends FunctionReferenceImpl implements Function1<HttpResponse, JSONObject> {
    public final /* synthetic */ String $pageUrl;
    public final /* synthetic */ boolean $reportMetric;
    public final /* synthetic */ FetchV3Method this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FetchV3Method$modifyHeadersAndGetResponseDecoder$decoder$2$decoder$2$1(String str, boolean z, FetchV3Method fetchV3Method) {
        super(1, Intrinsics.Kotlin.class, "fromJsonResponse", "modifyHeadersAndGetResponseDecoder$fromJsonResponse(Ljava/lang/String;ZLcom/bytedance/android/live/browser/jsbridge/newmethods/FetchV3Method;Lcom/bytedance/android/livesdkapi/model/HttpResponse;)Lorg/json/JSONObject;", 0);
        this.$pageUrl = str;
        this.$reportMetric = z;
        this.this$0 = fetchV3Method;
    }

    @Override // kotlin.jvm.functions.Function1
    public final JSONObject invoke(HttpResponse p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        return FetchV3Method.modifyHeadersAndGetResponseDecoder$fromJsonResponse(this.$pageUrl, this.$reportMetric, this.this$0, p0);
    }
}
