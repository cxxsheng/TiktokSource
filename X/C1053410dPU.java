package X;

import android.graphics.Bitmap;
import android.net.Uri;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.facebook.imagepipeline.common.ImageDecodeOptionsBuilder;
import com.facebook.imagepipeline.request.ImageRequest;
import com.facebook.imagepipeline.request.ImageRequestBuilder;
import com.ss.android.ugc.aweme.base.api.exceptions.ApiException;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.comment.util.CommentPreloadApiException;
import com.ss.android.ugc.aweme.familiar.service.FamiliarStoryFlowService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.ugc.aweme.FeedCommentConfigStruct;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0dPU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1053410dPU {
    public static final int LIZIZ(Exception exc) {
        if (exc instanceof CommentPreloadApiException) {
            return ((CommentPreloadApiException) exc).getErrorCode();
        }
        if (exc instanceof ApiException) {
            return ((ApiException) exc).getErrorCode();
        }
        return C2178201A6l.LIZ(AppContextManager.INSTANCE.getApplicationContext(), exc);
    }

    public static final String LIZ(FragmentActivity fragmentActivity, Aweme aweme) {
        FeedCommentConfigStruct feedCommentConfigStruct;
        String str;
        FeedCommentConfigStruct feedCommentConfigStruct2;
        String str2;
        String storyFlowDetailCommentHint = FamiliarStoryFlowService.INSTANCE.getStoryFlowDetailCommentHint(fragmentActivity);
        if (storyFlowDetailCommentHint != null) {
            return storyFlowDetailCommentHint;
        }
        C1973707hU c1973707hU = new C1973707hU(aweme);
        C19452010wl c19452010wl = C19452010wl.LIZIZ;
        if (c19452010wl.LJ().LIZJ(c1973707hU)) {
            return c19452010wl.LJ().LJI();
        }
        if (LargeFontModeService.LIZ().isLargeFontMode()) {
            return "留下你的友善评论吧";
        }
        if (aweme != null && (feedCommentConfigStruct = aweme.feedCommentConfig) != null && (str = feedCommentConfigStruct.inputConfigText) != null && str.length() != 0) {
            if (aweme == null || (feedCommentConfigStruct2 = aweme.feedCommentConfig) == null || (str2 = feedCommentConfigStruct2.inputConfigText) == null) {
                return C241000ph.LIZ;
            }
            return str2;
        }
        return C241000ph.LIZ;
    }

    public static final ImageRequest[] LIZLLL(UrlModel urlModel, Function1<? super ImageRequestBuilder, Unit> function1) {
        Uri uriFromFile;
        Intrinsics.checkNotNullParameter(urlModel, "<this>");
        ArrayList arrayList = new ArrayList();
        List<String> urlList = urlModel.getUrlList();
        if (urlList != null) {
            for (String str : urlList) {
                if (str != null && str.length() != 0) {
                    if (StringsKt__StringsJVMKt.startsWith$default(str, "/", false, 2, null)) {
                        uriFromFile = Uri.fromFile(new File(str));
                    } else {
                        uriFromFile = Uri.parse(str);
                    }
                    ImageRequestBuilder imageRequestBuilderNewBuilderWithSource = ImageRequestBuilder.newBuilderWithSource(uriFromFile);
                    ImageDecodeOptionsBuilder imageDecodeOptionsBuilder = new ImageDecodeOptionsBuilder();
                    imageDecodeOptionsBuilder.setBitmapConfig(Bitmap.Config.ARGB_8888);
                    imageDecodeOptionsBuilder.setPreDecodeFrameCount(1);
                    imageDecodeOptionsBuilder.setDecodeAllFrames(false);
                    imageRequestBuilderNewBuilderWithSource.setImageDecodeOptions(imageDecodeOptionsBuilder.build());
                    imageRequestBuilderNewBuilderWithSource.setCacheChoice(ImageRequest.CacheChoice.DEFAULT);
                    if (function1 != null) {
                        Intrinsics.checkNotNull(imageRequestBuilderNewBuilderWithSource);
                        function1.invoke(imageRequestBuilderNewBuilderWithSource);
                    }
                    arrayList.add(imageRequestBuilderNewBuilderWithSource.build());
                }
            }
        }
        return (ImageRequest[]) arrayList.toArray(new ImageRequest[0]);
    }

    /* JADX WARN: Removed duplicated region for block: B:63:0x0110  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LIZJ(java.lang.String r20, com.ss.android.ugc.aweme.comment.param.CommentDeleteData r21, boolean r22, java.lang.String r23) {
        /*
            Method dump skipped, instructions count: 286
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1053410dPU.LIZJ(java.lang.String, com.ss.android.ugc.aweme.comment.param.CommentDeleteData, boolean, java.lang.String):void");
    }
}
