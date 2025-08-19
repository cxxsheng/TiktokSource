package X;

import com.ss.android.ugc.aweme.sticker.data.SubscribeItem;
import java.util.HashMap;
import java.util.List;

/* renamed from: X.0ach, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public interface InterfaceC946280ach {
    List<String> getAvatar();

    long getCameraId();

    List<String> getExperimentBackground();

    HashMap<String, String> getLogParams();

    long getMatchId();

    long getOverrideLiveStartTime();

    String getPromotionAnchorId();

    String getPromotionDescribe();

    String getPromotionIsSubscribe();

    String getPromotionNotSubscribe();

    String getPromotionSubscribeSucceed();

    String getPromotionTitle();

    int getShowCountView();

    long getStageId();

    String getStickerOwnerUid();

    String getStickerTitle();

    List<SubscribeItem> getSubscribeList();

    Long getSubscribeTotal();

    String getTitle();

    boolean hasAppointmentTicket();

    boolean isAvatarStyle();

    int isPremiere();

    boolean isVS();
}
