package X;

import android.content.Context;
import com.bytedance.android.gamecp.base.core.service.IGameCpLiveOuterService;
import com.bytedance.android.gamecp.host_api.model.introducecard.GameIntroduceCardItem;
import com.facebook.common.references.CloseableReference;
import com.facebook.imagepipeline.image.CloseableImage;
import com.google.gson.JsonObject;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.json.JSONObject;

/* renamed from: X.11gV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public interface InterfaceC19606011gV extends IGameCpLiveOuterService {
    boolean canAutoIntro(String str, String str2, String str3);

    void checkIntroduceStatus(String str, String str2, String str3);

    void excExitRoomActionBySetting(String str);

    int getAllChannelInstallEnable();

    Pair<Boolean, String> getCachedIconBitmap(String str, String str2, String str3, Function1<? super CloseableReference<CloseableImage>, Unit> function1);

    GameIntroduceCardItem getCardData();

    Map<String, Object> getInjectPreviewData(String str, String str2, String str3);

    JSONObject getJumpExtra(String str, String str2, String str3);

    String getJumpGameDetailId();

    Map<String, Object> getPreviewTrackParams(String str, String str2, String str3);

    C0AED getPromoteGame();

    ArrayList<C0AED> getSimpleGameInfoList(String str, String str2, String str3);

    JsonObject getToolbarData(String str, String str2, String str3);

    boolean hasInvokePreviewAction(String str, String str2, String str3);

    boolean hasToolbarShow();

    void hideIntroduceCard(JsonObject jsonObject, boolean z, boolean z2);

    void inDegradeScene(boolean z);

    boolean isCardFromEnter(String str, String str2, String str3);

    boolean isGameCPRoom(String str, String str2, String str3);

    boolean isPreviewMergeInteract();

    void onDetailPageCreate();

    void onDetailPageDestroy();

    void onDialogVisibilityChange(boolean z);

    void onRoomEnter(Context context, long j, String str, String str2, String str3);

    void onRoomExit(long j);

    void parseToolbarData(long j, String str, String str2, CompositeDisposable compositeDisposable);

    void reportAiTaskEvent(Map<String, String> map);

    void reportFullLinkEvent(Map<String, String> map);

    void reportJsbInvokeEvent(Map<String, String> map);

    void setAllChannelInstallEnable(int i);

    void setAutoIntroGameId(String str);

    void setAutoIntroGameIdForPreview(String str, String str2, String str3, String str4, String str5);

    void setAutoIntroGameName(String str);

    void setGameDetailDismissed(boolean z);

    void setImageLoadReason(Integer num, String str, String str2, String str3, String str4, String str5, String str6);

    void showInstallIntroCard(String str, String str2, boolean z);

    void showInteractionAndEnterRoom(String str);

    void showIntroduceCard(JsonObject jsonObject, boolean z, boolean z2);
}
