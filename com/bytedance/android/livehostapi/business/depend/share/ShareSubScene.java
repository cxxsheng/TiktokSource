package com.bytedance.android.livehostapi.business.depend.share;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes27.dex */
public final class ShareSubScene {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ShareSubScene[] $VALUES;
    public static final ShareSubScene LiveAfterMatch;
    public static final ShareSubScene LiveAnnouncement;
    public static final ShareSubScene LiveMatchChampionWho;
    public static final ShareSubScene LiveMatchMoment;
    public static final ShareSubScene LiveMatchPrediction;
    public static final ShareSubScene LiveMatchTicket;
    public static final ShareSubScene LivePaidPackage;
    public static final ShareSubScene LivePaidTicket;
    public static final ShareSubScene LiveQuickRecord;
    public static final ShareSubScene LiveQuickShot;
    public static final ShareSubScene LiveTabMatchMember;
    public static final ShareSubScene LiveTabMatchSituation;
    public static final ShareSubScene ReceivePaidTicket;
    public static final ShareSubScene Unknown;
    public final String scene;

    public static EnumEntries<ShareSubScene> getEntries() {
        return $ENTRIES;
    }

    public final String getScene() {
        return this.scene;
    }

    public static ShareSubScene[] values() {
        return (ShareSubScene[]) $VALUES.clone();
    }

    static {
        ShareSubScene shareSubScene = new ShareSubScene("Unknown", 0, "unknown");
        Unknown = shareSubScene;
        ShareSubScene shareSubScene2 = new ShareSubScene("LiveQuickShot", 1, "live_screen_shot");
        LiveQuickShot = shareSubScene2;
        ShareSubScene shareSubScene3 = new ShareSubScene("LiveQuickRecord", 2, "live_screen_record");
        LiveQuickRecord = shareSubScene3;
        ShareSubScene shareSubScene4 = new ShareSubScene("LiveMatchMoment", 3, "live_match_moment");
        LiveMatchMoment = shareSubScene4;
        ShareSubScene shareSubScene5 = new ShareSubScene("LiveMatchTicket", 4, "live_match_ticket");
        LiveMatchTicket = shareSubScene5;
        ShareSubScene shareSubScene6 = new ShareSubScene("ReceivePaidTicket", 5, "receive_paid_ticket");
        ReceivePaidTicket = shareSubScene6;
        ShareSubScene shareSubScene7 = new ShareSubScene("LivePaidTicket", 6, "live_paid_ticket");
        LivePaidTicket = shareSubScene7;
        ShareSubScene shareSubScene8 = new ShareSubScene("LiveTabMatchSituation", 7, "live_tab_match_situation");
        LiveTabMatchSituation = shareSubScene8;
        ShareSubScene shareSubScene9 = new ShareSubScene("LiveTabMatchMember", 8, "live_tab_match_member");
        LiveTabMatchMember = shareSubScene9;
        ShareSubScene shareSubScene10 = new ShareSubScene("LiveMatchPrediction", 9, "live_match_prediction");
        LiveMatchPrediction = shareSubScene10;
        ShareSubScene shareSubScene11 = new ShareSubScene("LiveMatchChampionWho", 10, "live_match_champion_who");
        LiveMatchChampionWho = shareSubScene11;
        ShareSubScene shareSubScene12 = new ShareSubScene("LiveAfterMatch", 11, "live_after_match");
        LiveAfterMatch = shareSubScene12;
        ShareSubScene shareSubScene13 = new ShareSubScene("LivePaidPackage", 12, "live_paid_package");
        LivePaidPackage = shareSubScene13;
        ShareSubScene shareSubScene14 = new ShareSubScene("LiveAnnouncement", 13, "live_announcement");
        LiveAnnouncement = shareSubScene14;
        ShareSubScene[] shareSubSceneArr = {shareSubScene, shareSubScene2, shareSubScene3, shareSubScene4, shareSubScene5, shareSubScene6, shareSubScene7, shareSubScene8, shareSubScene9, shareSubScene10, shareSubScene11, shareSubScene12, shareSubScene13, shareSubScene14};
        $VALUES = shareSubSceneArr;
        $ENTRIES = EnumEntriesKt.enumEntries(shareSubSceneArr);
    }

    public static ShareSubScene valueOf(String str) {
        return (ShareSubScene) Enum.valueOf(ShareSubScene.class, str);
    }

    public ShareSubScene(String str, int i, String str2) {
        this.scene = str2;
    }
}
