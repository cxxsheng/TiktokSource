package X;

import com.bytedance.ies.beat.api.BeatId;
import com.ss.android.ugc.aweme.closefriends.widget.guide.exitstrategy.CloseFriendsWidgetGuideBeat;
import com.ss.android.ugc.aweme.closefriends.widget.guide.experiment.CloseFriendsWidgetOptimizeConfig;
import com.ss.android.ugc.aweme.closefriends.widget.guide.experiment.CloseFriendsWidgetOptimizeSettings;

@BeatId("publish_close_widget_optimize")
/* renamed from: X.1D5s, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2254451D5s extends CloseFriendsWidgetGuideBeat {
    public static final C2254451D5s LJII = new C2254451D5s();

    @Override // com.ss.android.ugc.aweme.closefriends.widget.guide.exitstrategy.CloseFriendsWidgetGuideBeat
    public final String LJ() {
        return "publish_close_widget_forever_exit_rule";
    }

    @Override // com.ss.android.ugc.aweme.closefriends.widget.guide.exitstrategy.CloseFriendsWidgetGuideBeat
    public final String LJIIIIZZ() {
        return "publish_close_widget_temp_exit_rule";
    }

    @Override // com.ss.android.ugc.aweme.closefriends.widget.guide.exitstrategy.CloseFriendsWidgetGuideBeat
    public final int LJFF() {
        CloseFriendsWidgetOptimizeConfig closeFriendsWidgetOptimizeConfigLIZ = CloseFriendsWidgetOptimizeSettings.LIZ();
        if (closeFriendsWidgetOptimizeConfigLIZ != null) {
            return closeFriendsWidgetOptimizeConfigLIZ.getPublishTotalShowTimes();
        }
        return 5;
    }

    @Override // com.ss.android.ugc.aweme.closefriends.widget.guide.exitstrategy.CloseFriendsWidgetGuideBeat
    public final int LJI() {
        CloseFriendsWidgetOptimizeConfig closeFriendsWidgetOptimizeConfigLIZ = CloseFriendsWidgetOptimizeSettings.LIZ();
        if (closeFriendsWidgetOptimizeConfigLIZ != null) {
            return closeFriendsWidgetOptimizeConfigLIZ.getPublishCloseWidgetGuideTimes();
        }
        return 2;
    }

    @Override // com.ss.android.ugc.aweme.closefriends.widget.guide.exitstrategy.CloseFriendsWidgetGuideBeat
    public final long LJII() {
        CloseFriendsWidgetOptimizeConfig closeFriendsWidgetOptimizeConfigLIZ = CloseFriendsWidgetOptimizeSettings.LIZ();
        if (closeFriendsWidgetOptimizeConfigLIZ != null) {
            return closeFriendsWidgetOptimizeConfigLIZ.getPublishCloseWidgetExitDays();
        }
        return 5L;
    }
}
