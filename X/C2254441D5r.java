package X;

import com.bytedance.ies.beat.api.BeatId;
import com.ss.android.ugc.aweme.closefriends.widget.guide.exitstrategy.CloseFriendsWidgetGuideBeat;
import com.ss.android.ugc.aweme.closefriends.widget.guide.experiment.CloseFriendsWidgetOptimizeConfig;
import com.ss.android.ugc.aweme.closefriends.widget.guide.experiment.CloseFriendsWidgetOptimizeSettings;

@BeatId("consumer_close_widget_optimize")
/* renamed from: X.1D5r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2254441D5r extends CloseFriendsWidgetGuideBeat {
    public static final C2254441D5r LJII = new C2254441D5r();

    @Override // com.ss.android.ugc.aweme.closefriends.widget.guide.exitstrategy.CloseFriendsWidgetGuideBeat
    public final String LJ() {
        return "consumer_close_widget_forever_exit_rule";
    }

    @Override // com.ss.android.ugc.aweme.closefriends.widget.guide.exitstrategy.CloseFriendsWidgetGuideBeat
    public final String LJIIIIZZ() {
        return "consumer_close_widget_temp_exit_rule";
    }

    @Override // com.ss.android.ugc.aweme.closefriends.widget.guide.exitstrategy.CloseFriendsWidgetGuideBeat
    public final int LJFF() {
        CloseFriendsWidgetOptimizeConfig closeFriendsWidgetOptimizeConfigLIZ = CloseFriendsWidgetOptimizeSettings.LIZ();
        if (closeFriendsWidgetOptimizeConfigLIZ != null) {
            return closeFriendsWidgetOptimizeConfigLIZ.getConsumerTotalShowTimes();
        }
        return 5;
    }

    @Override // com.ss.android.ugc.aweme.closefriends.widget.guide.exitstrategy.CloseFriendsWidgetGuideBeat
    public final int LJI() {
        CloseFriendsWidgetOptimizeConfig closeFriendsWidgetOptimizeConfigLIZ = CloseFriendsWidgetOptimizeSettings.LIZ();
        if (closeFriendsWidgetOptimizeConfigLIZ != null) {
            return closeFriendsWidgetOptimizeConfigLIZ.getConsumerCloseWidgetGuideTimes();
        }
        return 2;
    }

    @Override // com.ss.android.ugc.aweme.closefriends.widget.guide.exitstrategy.CloseFriendsWidgetGuideBeat
    public final long LJII() {
        CloseFriendsWidgetOptimizeConfig closeFriendsWidgetOptimizeConfigLIZ = CloseFriendsWidgetOptimizeSettings.LIZ();
        if (closeFriendsWidgetOptimizeConfigLIZ != null) {
            return closeFriendsWidgetOptimizeConfigLIZ.getConsumerCloseWidgetExitDays();
        }
        return 5L;
    }
}
