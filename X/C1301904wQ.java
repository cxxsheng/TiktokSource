package X;

import com.ss.android.ugc.aweme.friends.experiment.CloseFriendsGuideSettings;

/* renamed from: X.04wQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1301904wQ {
    public static final String LIZ;
    public static final String LIZIZ;
    public static final String LIZJ;
    public static final String LIZLLL;
    public static final String LJ;
    public static final String LJFF;
    public static final String LJI;

    static {
        String guideTitle;
        String functionTitle1;
        String functionTitle2;
        String functionTitle3;
        String functionDescription1;
        String functionDescription2;
        String functionDescription3;
        CloseFriendsGuideSettings.CloseFriendsGuideContent closeFriendsGuideContentLIZ = CloseFriendsGuideSettings.LIZ();
        if (closeFriendsGuideContentLIZ == null || (guideTitle = closeFriendsGuideContentLIZ.getGuideTitle()) == null) {
            guideTitle = "设置后，可发布密友可见作品。功能说明";
        }
        LIZ = guideTitle;
        CloseFriendsGuideSettings.CloseFriendsGuideContent closeFriendsGuideContentLIZ2 = CloseFriendsGuideSettings.LIZ();
        if (closeFriendsGuideContentLIZ2 == null || (functionTitle1 = closeFriendsGuideContentLIZ2.getFunctionTitle1()) == null) {
            functionTitle1 = "选择密友";
        }
        LIZIZ = functionTitle1;
        CloseFriendsGuideSettings.CloseFriendsGuideContent closeFriendsGuideContentLIZ3 = CloseFriendsGuideSettings.LIZ();
        if (closeFriendsGuideContentLIZ3 == null || (functionTitle2 = closeFriendsGuideContentLIZ3.getFunctionTitle2()) == null) {
            functionTitle2 = "私密名单";
        }
        LIZJ = functionTitle2;
        CloseFriendsGuideSettings.CloseFriendsGuideContent closeFriendsGuideContentLIZ4 = CloseFriendsGuideSettings.LIZ();
        if (closeFriendsGuideContentLIZ4 == null || (functionTitle3 = closeFriendsGuideContentLIZ4.getFunctionTitle3()) == null) {
            functionTitle3 = "灵活设置";
        }
        LIZLLL = functionTitle3;
        CloseFriendsGuideSettings.CloseFriendsGuideContent closeFriendsGuideContentLIZ5 = CloseFriendsGuideSettings.LIZ();
        if (closeFriendsGuideContentLIZ5 == null || (functionDescription1 = closeFriendsGuideContentLIZ5.getFunctionDescription1()) == null) {
            functionDescription1 = "设置朋友为密友后，对方可以看到你新的密友可见作品。";
        }
        LJ = functionDescription1;
        CloseFriendsGuideSettings.CloseFriendsGuideContent closeFriendsGuideContentLIZ6 = CloseFriendsGuideSettings.LIZ();
        if (closeFriendsGuideContentLIZ6 == null || (functionDescription2 = closeFriendsGuideContentLIZ6.getFunctionDescription2()) == null) {
            functionDescription2 = "对方会收到被你设为密友的通知，但看不到你的密友名单。";
        }
        LJFF = functionDescription2;
        CloseFriendsGuideSettings.CloseFriendsGuideContent closeFriendsGuideContentLIZ7 = CloseFriendsGuideSettings.LIZ();
        if (closeFriendsGuideContentLIZ7 == null || (functionDescription3 = closeFriendsGuideContentLIZ7.getFunctionDescription3()) == null) {
            functionDescription3 = "移除密友不会被 Ta 感知，且再次添加不会重复提醒对方。";
        }
        LJI = functionDescription3;
    }
}
