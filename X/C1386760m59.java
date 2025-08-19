package X;

import android.content.Context;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.album.settings.ILAReverseExp;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.widget.CoverImageView;
import com.ss.android.ugc.aweme.memories.player.model.MemoriesFeedParams;
import com.ss.android.ugc.aweme.memories.utils.MemoriesPlayerMob;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.MemoryType;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.LaunchConfig;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.PlaceholderAweme;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS118S1300000_29;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0m59, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1386760m59 {
    public final MemoriesFeedParams LIZ;
    public PlaceholderAweme LIZIZ;
    public final C20279914Gs LIZJ;
    public final CoverImageView LIZLLL;
    public final long LJ;
    public boolean LJFF;
    public boolean LJI;

    public final void LIZIZ(boolean z) {
        String scene;
        if (!this.LJFF) {
            this.LJFF = true;
            LaunchConfig launchConfig = this.LIZ.getLaunchConfig();
            if (launchConfig == null || (scene = launchConfig.getScene()) == null) {
                scene = "flashback";
            }
            MemoriesPlayerMob.LJIILLIIL(System.currentTimeMillis() - this.LJ, scene, z);
        }
    }

    public C1386760m59(Context context, MemoriesFeedParams memoriesFeedParams) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(memoriesFeedParams, "memoriesFeedParams");
        this.LIZ = memoriesFeedParams;
        this.LIZJ = new C20279914Gs();
        CoverImageView coverImageView = new CoverImageView(context);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(coverImageView, new ViewGroup.MarginLayoutParams(-1, -1));
        this.LIZLLL = coverImageView;
        this.LJ = System.currentTimeMillis();
    }

    public final void LIZ(FragmentActivity activity, IFeedViewHolder iFeedViewHolder, String enterFrom, Function0 doPause, Function1 doPlay) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(doPause, "doPause");
        Intrinsics.checkNotNullParameter(doPlay, "doPlay");
        if (ILAReverseExp.LIZ()) {
            return;
        }
        IExternalService.Companion companion = IExternalService.Companion;
        if (!IExternalService.Companion.getOrDefault$default(companion, null, 1, null).memoriesService().dataService().isMemoryTypeAdded(MemoryType.LOCAL)) {
            doPause.invoke();
            IExternalService.Companion.getOrDefault$default(companion, null, 1, null).memoriesService().localMemoryHelper().ensureLocalMemoryCanShow(activity, enterFrom, this.LIZ.getLaunchConfig(), new ALambdaS118S1300000_29(doPlay, (Function1<? super Boolean, Unit>) iFeedViewHolder, (IFeedViewHolder) this, (C1386760m59) enterFrom, (String) 0));
        }
    }
}
