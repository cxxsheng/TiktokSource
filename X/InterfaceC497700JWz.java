package X;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.images.ImageEditBean;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.shortvideo.AVNationalTask;
import com.ss.android.ugc.aweme.shortvideo.TaskAnchorInfo;
import com.ss.ugc.aweme.commerce.CommerceModel;
import com.ss.ugc.aweme.live.LiveModel;
import java.util.HashMap;
import java.util.List;
import kotlin.Pair;

/* renamed from: X.0JWz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public interface InterfaceC497700JWz {
    CommerceModel appendNationalTaskInfoForCommerceModel(CommerceModel commerceModel, AVNationalTask aVNationalTask);

    CommerceModel buildCommerceModel(String str, LiveModel liveModel);

    boolean checkNoCommerceData(CommerceModel commerceModel);

    boolean checkNotSupportCommerceDataForImage(CommerceModel commerceModel);

    C0JXA createRecommendAnchorViewModel(FragmentActivity fragmentActivity, LifecycleOwner lifecycleOwner, String str, InterfaceC497740JXd interfaceC497740JXd);

    CommerceModel fillNationalTaskOrChallengeForCommerceModel(CommerceModel commerceModel, AVNationalTask aVNationalTask, String str, TaskAnchorInfo taskAnchorInfo);

    CommerceModel getCommerceModelFromSchema(String str);

    HashMap<String, String> getMissionParams(Intent intent);

    HashMap<String, String> getMissionParams(Bundle bundle);

    boolean getShouldExcludeCustomStickerEntrance(CommerceModel commerceModel);

    CommerceModel imageFilterConvert2CommerceData(CommerceModel commerceModel, List<ImageEditBean> list);

    CommerceModel imageTemplateConvert2CommerceData(CommerceModel commerceModel, String str);

    CommerceModel infiniFilterConvert2CommerceData(CommerceModel commerceModel, List<Pair<String, String>> list);

    boolean isCommerceUser();

    boolean isNotCommerceMusic(Music music);

    InterfaceC1346980l2z legacyCommerceService();

    CommerceModel microAppModelConvert2CommerceData(String str);

    boolean openAdOpenUrl(Context context, String str, boolean z);

    boolean openAdWebUrl(Context context, String str, String str2);

    void removeStarAtlasInfo();

    CommerceModel setCommerceDataSource(String str, int i);

    boolean shouldUseCommerceMusic();

    CommerceModel updateExcludeCustomStickerEntrance(CommerceModel commerceModel, boolean z, AVNationalTask aVNationalTask);

    CommerceModel updateMissionInfo(CommerceModel commerceModel, String str, String str2, String str3, String str4);

    CommerceModel updateNationalTaskIdFromChallenge(CommerceModel commerceModel, String str);

    CommerceModel updateStarAtlasOuter(CommerceModel commerceModel, String str, HashMap<String, String> map);
}
