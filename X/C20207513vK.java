package X;

import android.graphics.Rect;
import android.net.Uri;
import android.util.SparseIntArray;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.ies.ugc.aweme.plugin.service.IPluginService;
import com.facebook.common.references.CloseableReference;
import com.facebook.datasource.DataSource;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.imagepipeline.common.ImageDecodeOptions;
import com.facebook.imagepipeline.common.ImageDecodeOptionsBuilder;
import com.facebook.imagepipeline.common.Priority;
import com.facebook.imagepipeline.image.CloseableImage;
import com.facebook.imagepipeline.request.ImageRequest;
import com.facebook.imagepipeline.request.ImageRequestBuilder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.plugin.OldPluginService;
import com.ss.android.ugc.aweme.video.experiment.ProgressThumbSRExp;
import com.ss.android.ugc.aweme.video.experiment.ThumbChangeFrescoLoadExp;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13vK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20207513vK {
    public static int LIZ;

    public static DataSource LIZIZ(String str, Rect rect) {
        int iIntValue;
        ImageRequestBuilder imageRequestBuilderNewBuilderWithSource = ImageRequestBuilder.newBuilderWithSource(Uri.parse(str));
        imageRequestBuilderNewBuilderWithSource.setRequestPriority(Priority.HIGH);
        if (rect != null) {
            ImageDecodeOptionsBuilder imageDecodeOptionsBuilderNewBuilder = ImageDecodeOptions.newBuilder();
            imageDecodeOptionsBuilderNewBuilder.setRegionToDecode(rect);
            imageRequestBuilderNewBuilderWithSource.setImageDecodeOptions(imageDecodeOptionsBuilderNewBuilder.build());
        }
        if (((Boolean) ProgressThumbSRExp.LIZIZ.getValue()).booleanValue() && (iIntValue = ((Number) ProgressThumbSRExp.LIZJ.getValue()).intValue()) > 0) {
            if (LIZ == 0) {
                IPluginService iPluginServiceCreateIPluginServicebyMonsterPlugin = OldPluginService.createIPluginServicebyMonsterPlugin(false);
                if (iPluginServiceCreateIPluginServicebyMonsterPlugin.checkPluginInstalledV2("com.ss.android.ugc.aweme.pgo")) {
                    LIZ = 1;
                } else {
                    LIZ = 2;
                    C2219431Bn0 c2219431Bn0 = new C2219431Bn0();
                    c2219431Bn0.LIZIZ = "com.ss.android.ugc.aweme.pgo";
                    c2219431Bn0.LIZJ = true;
                    c2219431Bn0.LJIIIIZZ = new InterfaceC789150Uqk() { // from class: X.13vN
                        @Override // X.InterfaceC789150Uqk
                        public final /* synthetic */ void onFailed(String str2, boolean z, int i) {
                        }

                        @Override // X.InterfaceC789150Uqk
                        public final /* synthetic */ void onFailedInMainThread(String str2, boolean z, int i) {
                            C789140Uqj.LIZ(this, str2, z, i);
                        }

                        @Override // X.InterfaceC789150Uqk
                        public final /* synthetic */ void onSuccessInMainThread(String str2, boolean z) {
                            C789140Uqj.LIZIZ(this, str2, z);
                        }

                        @Override // X.InterfaceC789150Uqk
                        public final void onFailed(String str2, boolean z) {
                            C20207513vK.LIZ = 2;
                        }

                        @Override // X.InterfaceC789150Uqk
                        public final void onSuccess(String str2, boolean z) {
                            C20207513vK.LIZ = 1;
                        }
                    };
                    iPluginServiceCreateIPluginServicebyMonsterPlugin.install(new C2219421Bmz(c2219431Bn0));
                }
            }
            imageRequestBuilderNewBuilderWithSource.setPostprocessor(C1887080z67.LIZ(iIntValue));
        }
        if (((Boolean) ThumbChangeFrescoLoadExp.LIZIZ.getValue()).booleanValue()) {
            imageRequestBuilderNewBuilderWithSource.setCacheChoice(ImageRequest.CacheChoice.CUSTOM);
            imageRequestBuilderNewBuilderWithSource.setCustomCacheName("progress_thumb_fresco_cache");
        } else {
            imageRequestBuilderNewBuilderWithSource.setCacheChoice(ImageRequest.CacheChoice.DEFAULT);
        }
        DataSource<CloseableReference<CloseableImage>> dataSourceFetchDecodedImage = Fresco.getImagePipeline().fetchDecodedImage(imageRequestBuilderNewBuilderWithSource.build(), "progress_thumb");
        Intrinsics.checkNotNull(dataSourceFetchDecodedImage);
        return dataSourceFetchDecodedImage;
    }

    public static DataSource LIZ(float f, C20081113aw thumbInfo, FragmentActivity fragmentActivity, String str, Aweme aweme) {
        String mImgUrl;
        ArrayList<String> arrayList;
        int i;
        Intrinsics.checkNotNullParameter(thumbInfo, "thumbInfo");
        String strLJIILLIIL = AnonymousClass1454.LIZIZ.LJIILLIIL(fragmentActivity, str, aweme, thumbInfo.LIZ, f);
        SparseIntArray sparseIntArray = null;
        int i2 = 0;
        if (strLJIILLIIL != null && strLJIILLIIL.length() > 0) {
            return LIZIZ(strLJIILLIIL, null);
        }
        ArrayList<String> arrayList2 = thumbInfo.LJII;
        if (arrayList2 != null && arrayList2.size() > 1) {
            sparseIntArray = new SparseIntArray();
            int i3 = thumbInfo.LJ * thumbInfo.LJFF;
            if (i3 == 0) {
                i3 = thumbInfo.LIZ;
            }
            int i4 = thumbInfo.LIZ;
            for (int i5 = 0; i5 < i4; i5++) {
                sparseIntArray.put(i5, ((i5 / i3) * 10000) + (i5 % i3));
            }
        }
        int i6 = thumbInfo.LIZ;
        int iRound = Math.round(AnonymousClass1454.LIZIZ.LJIJ(fragmentActivity, str, aweme, f) * 0.01f * i6);
        if (iRound >= i6) {
            iRound = i6 - 1;
        }
        if (sparseIntArray != null && (i = sparseIntArray.get(iRound)) != 0) {
            i2 = i / 10000;
            iRound = i % 10000;
        }
        Rect rect = new Rect();
        rect.left = (iRound % thumbInfo.LIZJ(5)) * thumbInfo.LIZJ(3);
        rect.top = (iRound / thumbInfo.LIZJ(5)) * thumbInfo.LIZJ(4);
        rect.right = rect.left + thumbInfo.LIZJ(3);
        rect.bottom = rect.top + thumbInfo.LIZJ(4);
        if (i2 != 0 && (arrayList = thumbInfo.LJII) != null && arrayList.size() > 1 && i2 < thumbInfo.LJII.size()) {
            String str2 = thumbInfo.LJII.get(i2);
            Intrinsics.checkNotNullExpressionValue(str2, "get(...)");
            mImgUrl = str2;
        } else {
            mImgUrl = thumbInfo.LIZIZ;
            Intrinsics.checkNotNullExpressionValue(mImgUrl, "mImgUrl");
        }
        return LIZIZ(mImgUrl, rect);
    }
}
