package X;

import android.text.TextUtils;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.android.ugc.playerkit.simapicommon.model.SimBitRate;
import com.ss.android.ugc.playerkit.simapicommon.model.SimVideoUrlModel;
import com.ss.android.ugc.playerkit.videoview.urlselector.Input;
import com.ss.android.ugc.playerkit.videoview.urlselector.Output;
import com.ss.android.ugc.playerkit.videoview.urlselector.VideoUrlHook;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.13NZ, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13NZ implements VideoUrlHook {
    public static final C13NZ a = new C13NZ();

    @Override // com.ss.android.ugc.playerkit.videoview.urlselector.VideoUrlHook
    public final /* synthetic */ boolean LIZIZ() {
        return VideoUrlHook.CC.$default$isEnableOnRetry(this);
    }

    @Override // com.ss.android.ugc.playerkit.videoview.urlselector.VideoUrlHook
    public final String getName() {
        return "UrlProtocolHook";
    }

    @Override // com.ss.android.ugc.playerkit.videoview.urlselector.VideoUrlHook
    public final /* synthetic */ boolean hookBeforeSelect() {
        return VideoUrlHook.CC.$default$hookBeforeSelect(this);
    }

    @Override // com.ss.android.ugc.playerkit.videoview.urlselector.VideoUrlHook
    public final boolean isValid() {
        Boolean urlProtocolHook = PlayerSettingCenter.getUrlProtocolHook();
        Intrinsics.checkNotNullExpressionValue(urlProtocolHook, "<get-urlProtocolHook>(...)");
        return urlProtocolHook.booleanValue();
    }

    @Override // com.ss.android.ugc.playerkit.videoview.urlselector.VideoUrlHook
    public final Output process(VideoUrlHook.Chain chain) {
        SimVideoUrlModel urlModel;
        List<SimBitRate> bitRate;
        List<String> urlList;
        if (chain == null) {
            return null;
        }
        Input input = chain.input();
        if (input != null && (urlModel = input.getUrlModel()) != null && (((bitRate = urlModel.getBitRate()) == null || bitRate.isEmpty()) && (urlList = urlModel.getUrlList()) != null && !urlList.isEmpty() && !TextUtils.isEmpty(urlModel.getUrlList().get(0)))) {
            String str = urlModel.getUrlList().get(0);
            Intrinsics.checkNotNullExpressionValue(str, "get(...)");
            String lowerCase = str.toLowerCase();
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            if (!StringsKt__StringsJVMKt.startsWith$default(lowerCase, "http", false, 2, null) && !StringsKt__StringsJVMKt.startsWith$default(lowerCase, "mdl:", false, 2, null)) {
                return new Output(urlModel.getUrlList().get(0), a, input);
            }
        }
        if (chain == null) {
            return null;
        }
        return chain.proceed(input);
    }
}
