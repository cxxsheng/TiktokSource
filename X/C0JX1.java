package X;

import com.ss.android.ugc.aweme.port.in.recommend.RecommendCoverBean;
import com.ss.android.ugc.aweme.shortvideo.UploadSettingConfig;
import kotlin.coroutines.Continuation;

/* renamed from: X.0JX1, reason: invalid class name */
/* loaded from: classes5.dex */
public interface C0JX1 {
    void clearUploadFrameResult();

    boolean enableUploadFrame();

    String getCloudFeatureResult();

    String getContentUnderstandingKey();

    C731250SfY getUploadFrameResult(C0SHE c0she);

    UploadSettingConfig getUploadSettingConfig();

    void init();

    void prepareUpdateKey();

    RecommendCoverBean queryRecommendResult2(String str);

    boolean queryRecommendTaskState(String str);

    void registerRecommendFrameUploadListener(C097A c097a);

    void resetUploadFrameResultFromDraft(C731250SfY c731250SfY);

    void reuseCacheInfo(C731250SfY c731250SfY);

    void startUploadFrame(C0SHE c0she, C097A c097a);

    void unRegisterRecommendFrameUploadListener();

    Object updateKey(Continuation<? super String> continuation);

    Object uploadZipFileTos(String str, String str2, Continuation<? super String> continuation);
}
