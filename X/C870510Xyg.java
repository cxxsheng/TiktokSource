package X;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.awemeservice.api.IAwemeService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatistics;
import com.ss.android.ugc.aweme.music.ui.CheckableImageView;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.topic.vm.TopicDetailViewModel;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* renamed from: X.0Xyg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C870510Xyg {
    public final View LIZ;
    public final TopicDetailViewModel LIZIZ;
    public CheckableImageView LIZJ;
    public TextView LIZLLL;
    public Aweme LJ;
    public ItemMobParam LJFF;

    public C870510Xyg(View itemView) {
        FragmentActivity fragmentActivity;
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.LIZ = itemView;
        Context context = itemView.getContext();
        if (context instanceof FragmentActivity) {
            fragmentActivity = (FragmentActivity) context;
        } else {
            fragmentActivity = null;
        }
        this.LIZIZ = C900420ZDx.LIZ(fragmentActivity);
    }

    @Subscribe
    public final void onVideoEvent(C21629419e5 event) {
        String aid;
        long diggCount;
        int i;
        Intrinsics.checkNotNullParameter(event, "event");
        if (this.LIZ.getVisibility() == 0 && event.LIZ == 13) {
            Object obj = event.LIZIZ;
            Aweme aweme = this.LJ;
            String aid2 = null;
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            if (Intrinsics.areEqual(obj, aid)) {
                IAwemeService iAwemeServiceLJIJI = AwemeService.LJIJI();
                Aweme aweme2 = this.LJ;
                if (aweme2 != null) {
                    aid2 = aweme2.getAid();
                }
                Aweme awemeById = iAwemeServiceLJIJI.getAwemeById(aid2);
                if (awemeById == null) {
                    return;
                }
                CheckableImageView checkableImageView = this.LIZJ;
                if (checkableImageView != null) {
                    if (awemeById.getUserDigg() == 1) {
                        i = R.drawable.__res_0x7f083195;
                    } else {
                        i = R.drawable.__res_0x7f083196;
                    }
                    checkableImageView.setBackgroundResource(i);
                }
                TextView textView = this.LIZLLL;
                if (textView != null) {
                    AwemeStatistics statistics = awemeById.getStatistics();
                    if (statistics != null) {
                        diggCount = statistics.getDiggCount();
                    } else {
                        diggCount = 0;
                    }
                    textView.setText(C865630Xqo.LIZ(diggCount));
                }
                this.LJ = awemeById;
            }
        }
    }
}
