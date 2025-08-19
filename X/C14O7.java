package X;

import android.content.Context;
import android.net.Uri;
import com.bytedance.android.annie.api.card.HybridCard;
import com.bytedance.android.annie.api.container.HybridDialog;
import com.bytedance.android.annie.api.container.HybridFragment;
import com.bytedance.android.annie.api.monitor.CommonLifecycle;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.browse.ILiveBrowserService;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.live.ILiveOuterService;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.live.settings.LiveSDKSettingResponse;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import kotlin.KotlinNothingValueException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14O7, reason: invalid class name */
/* loaded from: classes37.dex */
public final class C14O7 implements C14O8 {
    public final boolean LIZLLL() {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult();
            if (TTLiveService.getLiveService() != null) {
                return true;
            }
            return false;
        }
        callScope.getCallResult();
        throw new KotlinNothingValueException();
    }

    public final Uri LIZ(String url) {
        Uri uriCreateH5SchemeByUrl;
        Intrinsics.checkNotNullParameter(url, "url");
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult();
            ILiveBrowserService iLiveBrowserService = (ILiveBrowserService) C912940Zkv.LIZLLL(ILiveBrowserService.class);
            if (iLiveBrowserService == null || (uriCreateH5SchemeByUrl = iLiveBrowserService.createH5SchemeByUrl(url)) == null) {
                Uri EMPTY = Uri.EMPTY;
                Intrinsics.checkNotNullExpressionValue(EMPTY, "EMPTY");
                return EMPTY;
            }
            return uriCreateH5SchemeByUrl;
        }
        callScope.getCallResult();
        throw new KotlinNothingValueException();
    }

    public final boolean LJFF(Context context, JsonObject json) {
        C1295040jhD c1295040jhDLLJJJJ;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(json, "json");
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult();
            LiveSDKSettingResponse liveSDKSettingResponse = new LiveSDKSettingResponse();
            liveSDKSettingResponse.a = json;
            ILiveOuterService iLiveOuterServiceLLLLLLIL = LiveOuterService.LLLLLLIL();
            if (iLiveOuterServiceLLLLLLIL != null && (c1295040jhDLLJJJJ = iLiveOuterServiceLLLLLLIL.LLJJJJ()) != null && c1295040jhDLLJJJJ.LIZIZ(liveSDKSettingResponse)) {
                return true;
            }
            return false;
        }
        callScope.getCallResult();
        throw new KotlinNothingValueException();
    }

    public final HybridCard LIZIZ(Context context, Uri uri, CommonLifecycle commonLifecycle) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult();
            ILiveBrowserService iLiveBrowserService = (ILiveBrowserService) C912940Zkv.LIZLLL(ILiveBrowserService.class);
            if (iLiveBrowserService != null) {
                return iLiveBrowserService.getHybridCard(context, uri, commonLifecycle);
            }
            return null;
        }
        callScope.getCallResult();
        throw new KotlinNothingValueException();
    }

    public final HybridFragment LIZJ(Context context, Uri uri, CommonLifecycle commonLifecycle) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult();
            ILiveBrowserService iLiveBrowserService = (ILiveBrowserService) C912940Zkv.LIZLLL(ILiveBrowserService.class);
            if (iLiveBrowserService != null) {
                return iLiveBrowserService.getHybridFragment(context, uri, commonLifecycle);
            }
            return null;
        }
        callScope.getCallResult();
        throw new KotlinNothingValueException();
    }

    public final HybridDialog LJ(Context context, Uri uri, CommonLifecycle commonLifecycle) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult();
            ILiveBrowserService iLiveBrowserService = (ILiveBrowserService) C912940Zkv.LIZLLL(ILiveBrowserService.class);
            if (iLiveBrowserService != null) {
                return iLiveBrowserService.showHybridDialog(context, uri, commonLifecycle);
            }
            return null;
        }
        callScope.getCallResult();
        throw new KotlinNothingValueException();
    }
}
