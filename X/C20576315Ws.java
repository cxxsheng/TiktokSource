package X;

import android.content.Context;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.poi.player.PoiVideoPlayer;
import com.ss.android.ugc.aweme.poi.player.api.PlayState;
import com.ss.android.ugc.aweme.poi.player.entity.PoiMediaStyle;
import com.ss.android.ugc.aweme.poi.player.entity.PoiPlayActionType;
import com.ss.android.ugc.aweme.poi.player.video.PoiVideoView;
import java.util.ArrayList;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS926S0100000_42;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15Ws, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20576315Ws extends C207593165c {
    public final C20576615Wv a;
    public final C20576415Wt b;
    public int c;

    @Override // X.C207593165c
    public final void j2() {
        ((PoiVideoPlayer) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.tye)).LJIIIZ(PoiPlayActionType.AUTO_PLAY);
    }

    @Override // X.C207593165c
    public final void k2() {
        PoiVideoView poiVideoView = ((PoiVideoPlayer) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.tye)).e;
        if (poiVideoView != null) {
            poiVideoView.LJ().pause();
        }
    }

    @Override // X.C207593165c
    public final void onDestroy() {
        ((ArrayList) ((PoiVideoPlayer) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.tye)).a).clear();
        PoiVideoView poiVideoView = ((PoiVideoPlayer) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.tye)).e;
        if (poiVideoView != null) {
            poiVideoView.LJ().pause();
            poiVideoView.LJ().release();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.15Wt] */
    public C20576315Ws(View itemView) {
        super(itemView, 1);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.b = new InterfaceC20575915Wo() { // from class: X.15Wt
            @Override // X.InterfaceC20575915Wo
            public final void onPlayCompleted() {
            }

            @Override // X.InterfaceC20575915Wo
            public final void onRenderStart() {
            }

            @Override // X.InterfaceC20575915Wo
            public final void onVideoSizeChanged(int i, int i2) {
            }

            @Override // X.InterfaceC20575915Wo
            public final void onError(Throwable throwable) {
                Intrinsics.checkNotNullParameter(throwable, "throwable");
            }

            @Override // X.InterfaceC20575915Wo
            public final void LIZJ(PlayState state) {
                C20576615Wv c20576615Wv;
                QArchLiveData<Boolean> qArchLiveData;
                QArchLiveData<Boolean> qArchLiveData2;
                Intrinsics.checkNotNullParameter(state, "state");
                if (state == PlayState.PLAY_STATE_PAUSED) {
                    C20576615Wv c20576615Wv2 = this.a.a;
                    if (c20576615Wv2 != null && (qArchLiveData2 = c20576615Wv2.d) != null) {
                        qArchLiveData2.setValue(Boolean.TRUE);
                        return;
                    }
                    return;
                }
                if (state != PlayState.PLAY_STATE_PLAYING || (c20576615Wv = this.a.a) == null || (qArchLiveData = c20576615Wv.d) == null) {
                    return;
                }
                qArchLiveData.setValue(Boolean.FALSE);
            }

            @Override // X.InterfaceC20575915Wo
            public final void onProgressUpdate(int i, int i2) {
                MutableLiveData<C20576515Wu> mutableLiveData;
                C20576315Ws c20576315Ws = this.a;
                c20576315Ws.c = i2;
                C20576615Wv c20576615Wv = c20576315Ws.a;
                if (c20576615Wv != null && (mutableLiveData = c20576615Wv.b) != null) {
                    mutableLiveData.setValue(new C20576515Wu(i2, i));
                }
            }
        };
        try {
            Context context = itemView.getContext();
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            this.a = (C20576615Wv) ViewModelProviders.of((FragmentActivity) context).get(C20576615Wv.class);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.pho1.vie.poi222", "<i", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public final void l2(int i, int i2, String url) {
        MutableLiveData<Integer> mutableLiveData;
        MutableLiveData<Boolean> mutableLiveData2;
        Intrinsics.checkNotNullParameter(url, "url");
        ((PoiVideoPlayer) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.tye)).LJ(new C20577015Wz(PoiMediaStyle.POI_MEDIA_STYLE_VIDEO.getStyle(), null, null, new C0D6A(null, CollectionsKt__CollectionsKt.mutableListOf(url), null, 0, 0, null, null), null, null, null));
        PoiVideoPlayer poiVideoPlayer = (PoiVideoPlayer) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.tye);
        C20576415Wt listener = this.b;
        poiVideoPlayer.getClass();
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (!((ArrayList) poiVideoPlayer.a).contains(listener)) {
            ((ArrayList) poiVideoPlayer.a).add(listener);
        }
        C20576615Wv c20576615Wv = this.a;
        if (c20576615Wv != null && (mutableLiveData2 = c20576615Wv.a) != null) {
            mutableLiveData2.observeForever(new C1174504bs(new ALambdaS926S0100000_42(this, 410)));
        }
        C20576615Wv c20576615Wv2 = this.a;
        if (c20576615Wv2 != null && (mutableLiveData = c20576615Wv2.c) != null) {
            mutableLiveData.observeForever(new C1174504bs(new ALambdaS926S0100000_42(this, 411)));
        }
        if (i == i2) {
            ((PoiVideoPlayer) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.tye)).LJIIIZ(PoiPlayActionType.AUTO_PLAY);
        }
    }
}
