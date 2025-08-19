package X;

import android.app.Activity;
import com.ss.android.cloudcontrol.library.utils.Worker;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.services.AsyncAVService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.SimpleServiceLoadCallback;
import com.ss.android.ugc.aweme.services.external.ui.ChangeBanMusicConfig;
import com.ss.android.ugc.aweme.services.external.ui.IRecordService;
import com.ss.android.ugc.aweme.tools.external.changeban.ChangeBanMusicHelper;
import com.ss.android.ugc.aweme.tools.external.changeban.FeedChangeBanMusicHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0G9o, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class RunnableC415170G9o implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ ChangeBanMusicHelper a;

    public RunnableC415170G9o(ChangeBanMusicHelper changeBanMusicHelper) {
        this.a = changeBanMusicHelper;
    }

    @Override // java.lang.Runnable
    public final void run() {
        final ChangeBanMusicHelper changeBanMusicHelper = this.a;
        changeBanMusicHelper.getClass();
        IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).asyncService("changeMusic", new SimpleServiceLoadCallback() { // from class: X.0Gc3
            @Override // com.ss.android.ugc.aweme.services.SimpleServiceLoadCallback, com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onFailed() {
                ChangeBanMusicHelper changeBanMusicHelper2 = changeBanMusicHelper;
                changeBanMusicHelper2.getClass();
                Worker.postMain(new RunnableC427360GiZ(changeBanMusicHelper2));
            }

            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onLoad(AsyncAVService service, long j) {
                Intrinsics.checkNotNullParameter(service, "service");
                Activity activity = null;
                String strCacheDir = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).configService().cacheConfig().cacheDir();
                ChangeBanMusicHelper changeBanMusicHelper2 = changeBanMusicHelper;
                ChangeBanMusicConfig changeBanMusicConfig = new ChangeBanMusicConfig(changeBanMusicHelper2.LJ, changeBanMusicHelper2.LJFF, changeBanMusicHelper2.LJI, changeBanMusicHelper2.LJII, changeBanMusicHelper2.LJIIIIZZ, changeBanMusicHelper2.LJIIIZ, FeedChangeBanMusicHelper.LJIILJJIL);
                changeBanMusicConfig.setOutputDir(strCacheDir);
                changeBanMusicConfig.setGoToMainAfterChange(changeBanMusicHelper.LJIILL);
                changeBanMusicConfig.setEnterMethod(changeBanMusicHelper.LJIILLIIL);
                IRecordService iRecordServiceRecordService = service.uiService().recordService();
                Aweme aweme = changeBanMusicHelper.LIZIZ;
                if (aweme == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("aweme");
                    aweme = null;
                }
                Activity activity2 = changeBanMusicHelper.LIZ;
                if (activity2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                } else {
                    activity = activity2;
                }
                iRecordServiceRecordService.startChangeBanMusic(aweme, activity, changeBanMusicConfig, changeBanMusicHelper.LJIJI);
            }
        });
    }
}
