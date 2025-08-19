package X;

import Y.AObjectS160S0100000_22;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.live.player.api.LivePlayer;
import com.bytedance.android.livesdkapi.roomplayer.AbsLivePlayerView;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerService;
import com.bytedance.android.livesdkapi.roomplayer.IPlayerLogger;
import com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZNB, reason: invalid class name */
/* loaded from: classes16.dex */
public final class C0ZNB implements InterfaceC902100ZKj {
    public final AbsLivePlayerView LIZ;
    public final MutableLiveData<Integer> LIZIZ;
    public View LIZJ;
    public final AObjectS160S0100000_22 LIZLLL;
    public final AObjectS160S0100000_22 LJ;
    public final AObjectS160S0100000_22 LJFF;
    public final AObjectS160S0100000_22 LJI;

    @Override // X.InterfaceC902100ZKj
    public final View LIZJ() {
        return this.LIZJ;
    }

    @Override // X.InterfaceC902100ZKj
    public final void LIZLLL() {
        IPlayerLogger iPlayerLoggerLogger;
        View view = this.LIZJ;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this.LIZ, view);
            this.LIZJ = null;
            ILivePlayerClient client = this.LIZ.getClient();
            if (client != null && (iPlayerLoggerLogger = client.logger()) != null) {
                iPlayerLoggerLogger.logPlayerView("stream state update to : normal", null, true);
            }
        }
    }

    @Override // X.InterfaceC902100ZKj
    public final void LJ(ViewGroup.LayoutParams layoutParams) {
        Intrinsics.checkNotNullParameter(layoutParams, "layoutParams");
        View view = this.LIZJ;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
        }
        View view2 = this.LIZJ;
        if (view2 != null) {
            view2.invalidate();
        }
    }

    @Override // X.InterfaceC902100ZKj
    public final void LIZ(ILivePlayerClient iLivePlayerClient) {
        if (iLivePlayerClient == null) {
            return;
        }
        iLivePlayerClient.getEventHub().getSeiUpdate().observeForever(this.LIZLLL);
        iLivePlayerClient.getEventHub().getFirstFrame().observeForever(this.LJFF);
        iLivePlayerClient.getEventHub().getReleased().observeForever(this.LJI);
    }

    public C0ZNB(AbsLivePlayerView playerView) {
        Intrinsics.checkNotNullParameter(playerView, "playerView");
        this.LIZ = playerView;
        MutableLiveData<Integer> mutableLiveData = new MutableLiveData<>();
        mutableLiveData.setValue(0);
        this.LIZIZ = mutableLiveData;
        playerView.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: X.0ZNA
            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewAttachedToWindow(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewDetachedFromWindow(View v) {
                IRoomEventHub eventHub;
                MutableLiveData<Boolean> released;
                IRoomEventHub eventHub2;
                MutableLiveData<Boolean> firstFrame;
                IRoomEventHub eventHub3;
                MutableLiveData<String> seiUpdate;
                Intrinsics.checkNotNullParameter(v, "v");
                ILivePlayerClient client = this.a.LIZ.getClient();
                if (client != null && (eventHub3 = client.getEventHub()) != null && (seiUpdate = eventHub3.getSeiUpdate()) != null) {
                    seiUpdate.removeObserver(this.a.LIZLLL);
                }
                ILivePlayerClient client2 = this.a.LIZ.getClient();
                if (client2 != null && (eventHub2 = client2.getEventHub()) != null && (firstFrame = eventHub2.getFirstFrame()) != null) {
                    firstFrame.removeObserver(this.a.LJFF);
                }
                ILivePlayerClient client3 = this.a.LIZ.getClient();
                if (client3 != null && (eventHub = client3.getEventHub()) != null && (released = eventHub.getReleased()) != null) {
                    released.removeObserver(this.a.LJI);
                }
                C0ZNB c0znb = this.a;
                c0znb.LIZIZ.removeObserver(c0znb.LJ);
            }
        });
        this.LIZLLL = new AObjectS160S0100000_22(this, 171);
        this.LJ = new AObjectS160S0100000_22(this, 172);
        this.LJFF = new AObjectS160S0100000_22(this, 169);
        this.LJI = new AObjectS160S0100000_22(this, 170);
    }

    @Override // X.InterfaceC902100ZKj
    public final void LIZIZ(String state) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        IPlayerLogger iPlayerLoggerLogger;
        C903530ZPw c903530ZPwContext;
        IPlayerLogger iPlayerLoggerLogger2;
        Intrinsics.checkNotNullParameter(state, "state");
        if (this.LIZJ != null) {
            return;
        }
        ILivePlayerClient client = this.LIZ.getClient();
        if (client != null && (iPlayerLoggerLogger2 = client.logger()) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("stream state -> ");
            sb.append(state);
            iPlayerLoggerLogger2.logPlayerView(StringBuilderCache.release(sb), null, true);
        }
        ILivePlayerService iLivePlayerServicePlayerService = LivePlayer.playerService();
        Context context = this.LIZ.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        ILivePlayerClient client2 = this.LIZ.getClient();
        C0ZP4 c0zp4 = null;
        if (client2 != null && (c903530ZPwContext = client2.context()) != null) {
            c0zp4 = c903530ZPwContext.LIZJ;
        }
        this.LIZJ = iLivePlayerServicePlayerService.getLiveStatusErrorView(context, c0zp4).getView();
        ViewGroup.LayoutParams layoutParams = this.LIZ.getRenderView().getLayoutParams();
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            ViewGroup.MarginLayoutParams marginLayoutParams2 = new ViewGroup.MarginLayoutParams(marginLayoutParams);
            if (this.LIZ.getRenderView().getWidth() > this.LIZ.getRenderView().getHeight()) {
                marginLayoutParams2.width = this.LIZ.getRenderView().getWidth();
                marginLayoutParams2.height = this.LIZ.getRenderView().getHeight();
            }
            this.LIZ.addView(this.LIZJ, marginLayoutParams2);
            ILivePlayerClient client3 = this.LIZ.getClient();
            if (client3 != null && (iPlayerLoggerLogger = client3.logger()) != null) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("stream state update to : ");
                sb2.append(state);
                sb2.append(", view : ");
                sb2.append(this.LIZJ);
                iPlayerLoggerLogger.logPlayerView(StringBuilderCache.release(sb2), null, true);
            }
        }
    }
}
