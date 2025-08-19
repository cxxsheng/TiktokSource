package X;

import android.view.MotionEvent;
import android.view.View;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.quick.presenter.FeedStickerPresenter;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.pad_api.experiment.PadLongPressSpeedExperiment;
import com.ss.android.ugc.aweme.plugin.OldPluginService;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0aWe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C942530aWe implements InterfaceC1666960tN5 {
    public final /* synthetic */ FeedStickerPresenter LIZ;

    @Override // X.InterfaceC1666960tN5
    public final void LIZJ() {
        FeedItemFragmentVM feedItemFragmentVM;
        QLiveData<String> qLiveData;
        C942540aWf c942540aWf = PadLongPressSpeedExperiment.LIZ;
        if ((!PadLongPressSpeedExperiment.LIZ().LIZLLL() || !StringsKt__StringsKt.contains$default((CharSequence) PadLongPressSpeedExperiment.LIZ().LJFF(), (CharSequence) "FeedStickerPresenter#handleLongPress", false, 2, (Object) null)) && (feedItemFragmentVM = this.LIZ.g) != null && (qLiveData = feedItemFragmentVM.j5) != null) {
            qLiveData.postValue("trigger");
        }
    }

    public C942530aWe(FeedStickerPresenter feedStickerPresenter) {
        this.LIZ = feedStickerPresenter;
    }

    @Override // X.InterfaceC1666960tN5
    public final void handleDoubleClick(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        InterfaceC928600aAB interfaceC928600aAB = this.LIZ.d.LIZIZ;
        if (interfaceC928600aAB != null) {
            interfaceC928600aAB.handleDoubleClick(event);
        }
    }

    @Override // X.InterfaceC1666960tN5
    public final void LIZIZ(View stickerView, InteractStickerStruct interactStickerStruct, boolean z) {
        Intrinsics.checkNotNullParameter(stickerView, "stickerView");
        Intrinsics.checkNotNullParameter(interactStickerStruct, "interactStickerStruct");
        Aweme aweme = this.LIZ.f;
        if (aweme != null && aweme.isMeteor()) {
            return;
        }
        if (z && !C13E4.LJ()) {
            return;
        }
        FeedStickerPresenter feedStickerPresenter = this.LIZ;
        InterfaceC928600aAB interfaceC928600aAB = feedStickerPresenter.d.LIZIZ;
        if (interfaceC928600aAB != null) {
            interfaceC928600aAB.handlePlay(feedStickerPresenter.f, false, false);
        }
    }

    @Override // X.InterfaceC1666960tN5
    public final void LIZ(final long j, final long j2, final long j3) {
        boolean zIsLiveAvailable = LiveOuterService.LLLLLLIL().isLiveAvailable();
        if (AppContextManager.INSTANCE.isDouyinLite() && !zIsLiveAvailable) {
            final C1281390jLC c1281390jLC = new C1281390jLC(this.LIZ.videoItemParams.getEventType(), "video_sticker", "");
            OldPluginService.createIPluginServicebyMonsterPlugin(false).reportPluginsTrigger(new String[]{"m.l.live.plugin"}, c1281390jLC);
            LiveOuterService.LLLLLLIL().LLIILZL();
            C2329561G0p.LIZ.LJ(new InterfaceC2270331Dmu() { // from class: X.0aWd
                @Override // X.InterfaceC2270331Dmu
                public final void onSuccess() {
                    this.LIZ.LIZLLL(j, j2, j3, c1281390jLC);
                }

                @Override // X.InterfaceC2270331Dmu
                public final void onFail(int i) {
                    LiveOuterService.LLLLLLIL().LLIILZL();
                    C2329561G0p.LIZ.LIZLLL(c1281390jLC);
                    CrashlyticsWrapper.log(6, "FeedStickerPresenter", "install live plugin fail");
                }
            }, c1281390jLC);
            return;
        }
        LIZLLL(j, j2, j3, new C1281390jLC(this.LIZ.videoItemParams.getEventType(), "video_sticker", ""));
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x006c A[PHI: r1 r8
      0x006c: PHI (r1v2 java.lang.String) = (r1v1 java.lang.String), (r1v19 java.lang.String), (r1v19 java.lang.String) binds: [B:18:0x0058, B:22:0x0066, B:23:0x0068] A[DONT_GENERATE, DONT_INLINE]
      0x006c: PHI (r8v1 int) = (r8v0 int), (r8v0 int), (r8v3 int) binds: [B:18:0x0058, B:22:0x0066, B:23:0x0068] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x012e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL(long r12, long r14, long r16, X.C1281390jLC r18) {
        /*
            Method dump skipped, instructions count: 317
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C942530aWe.LIZLLL(long, long, long, X.0jLC):void");
    }
}
