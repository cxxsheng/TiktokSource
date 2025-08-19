package X;

import android.os.Bundle;
import android.text.TextUtils;
import android.widget.FrameLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.livesdk.chatroom.vs_base.base.ReplayInteractionFragmentScope;
import com.bytedance.android.livesdk.chatroom.vs_base.base.service.inner.IReplayInnerProgressService;
import com.bytedance.android.livesdk.chatroom.vsplayer.model.PlayerViewControl;
import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;
import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeHighLight;
import com.bytedance.android.livesdkapi.livereplay.IECLiveReplayParams;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.android.ugc.aweme.R;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.06hr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1721206hr extends LiveRecyclableWidget implements IECLiveReplayParams, InterfaceC1716706h8 {
    public InterfaceC1721506hu a;
    public FrameLayout c;
    public C1718006hL e;
    public C06YQ f;
    public final List<Function2<Long, Boolean, Unit>> b = new ArrayList();
    public final CompositeDisposable d = new CompositeDisposable();
    public boolean g = true;

    @Override // X.InterfaceC1716706h8
    public final void LJIJ() {
    }

    @Override // X.InterfaceC1716706h8
    public final void LJJIJL() {
    }

    @Override // X.InterfaceC1716706h8
    public final void LLIILZL() {
    }

    @Override // X.InterfaceC1716706h8
    public final void N9(boolean z) {
    }

    @Override // X.InterfaceC1716706h8
    public final void S() {
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d40cf;
    }

    @Override // X.InterfaceC1716706h8
    public final void onPlayPause() {
    }

    @Override // X.InterfaceC1716706h8
    public final void onRenderStart() {
    }

    @Override // X.InterfaceC1716706h8
    public final void onSeekStart() {
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onResume() {
        super.onResume();
        InterfaceC1721506hu interfaceC1721506hu = this.a;
        if (interfaceC1721506hu == null) {
            return;
        }
        interfaceC1721506hu.onShow();
    }

    @Override // com.bytedance.android.livesdkapi.livereplay.IECLiveReplayParams
    public final JSONObject getEcomLiveParams() {
        Bundle arguments;
        ReplayInteractionFragmentScope replayInteractionFragmentScope = C1702906eu.LIZ;
        String string = null;
        if (replayInteractionFragmentScope != null) {
            ScopeManager.LIZ.getClass();
            C1728806j5 c1728806j5 = (C1728806j5) ScopeManager.LJFF(replayInteractionFragmentScope, C1728806j5.class);
            if (c1728806j5 != null && (arguments = c1728806j5.a.getArguments()) != null) {
                string = arguments.getString("ecom_live_params", "");
            }
        }
        if (TextUtils.isEmpty(string)) {
            return new JSONObject();
        }
        return new JSONObject(string);
    }

    @Override // com.bytedance.android.livesdkapi.livereplay.IECLiveReplayParams
    public final long getReplayProgress() {
        InterfaceC1162204Zt<Long> interfaceC1162204ZtPl1;
        IReplayInnerProgressService iReplayInnerProgressServiceProvideVSProgressService = C1704906fE.LJ().provideVSProgressService(this.dataCenter);
        if (iReplayInnerProgressServiceProvideVSProgressService != null) {
            DataCenter dataCenter = this.dataCenter;
            Intrinsics.checkNotNullExpressionValue(dataCenter, "dataCenter");
            C1718006hL c1718006hLProvideContext = iReplayInnerProgressServiceProvideVSProgressService.provideContext(dataCenter);
            if (c1718006hLProvideContext != null && (interfaceC1162204ZtPl1 = c1718006hLProvideContext.pl1()) != null) {
                return interfaceC1162204ZtPl1.getValue().longValue();
            }
            return 0L;
        }
        return 0L;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        InterfaceC1721506hu interfaceC1721506hu = this.a;
        if (interfaceC1721506hu == null) {
            return;
        }
        interfaceC1721506hu.onUnload();
        C06YM c06ymProvideVSPlayerViewControlService = C1704906fE.LJ().provideVSPlayerViewControlService(this.dataCenter);
        if (c06ymProvideVSPlayerViewControlService != null) {
            c06ymProvideVSPlayerViewControlService.LJ(PlayerViewControl.KEY.ECProduct);
        }
        IReplayInnerProgressService iReplayInnerProgressServiceProvideVSProgressService = C1704906fE.LJ().provideVSProgressService(this.dataCenter);
        if (iReplayInnerProgressServiceProvideVSProgressService != null) {
            iReplayInnerProgressServiceProvideVSProgressService.removeProgressChangeListener(this);
        }
        ((ArrayList) this.b).clear();
        this.d.clear();
    }

    @Override // com.bytedance.android.livesdkapi.livereplay.IECLiveReplayParams
    public final Map<String, String> reportParams() {
        Map<String, String> map;
        ILiveLogFilter iLiveLogFilterLIZJ = C1721806hx.LIZ(this.dataCenter).LIZJ(C18354070r.class);
        if (iLiveLogFilterLIZJ != null) {
            map = iLiveLogFilterLIZJ.getMap();
        } else {
            map = null;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (map != null) {
            String str = map.get("enter_from_merge");
            if (str != null) {
                linkedHashMap.put("enter_from_merge", str);
            }
            String str2 = map.get("enter_method");
            if (str2 != null) {
                linkedHashMap.put("enter_method", str2);
            }
        }
        linkedHashMap.put("action_type", "click");
        return linkedHashMap;
    }

    @Override // X.InterfaceC1716706h8
    public final void LLJJIJI(EpisodeHighLight episodeHighLight) {
        Intrinsics.checkNotNullParameter(episodeHighLight, "episodeHighLight");
    }

    @Override // com.bytedance.android.livesdkapi.livereplay.IECLiveReplayParams
    public final void addReplayProgressListener(Function2<? super Long, ? super Boolean, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ((ArrayList) this.b).add(listener);
    }

    @Override // com.bytedance.android.livesdkapi.livereplay.IECLiveReplayParams
    public final void removeReplayProgressListener(Function2<? super Long, ? super Boolean, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ((ArrayList) this.b).remove(listener);
    }

    public final void Ig(boolean z) {
        int iLIZJ;
        FrameLayout frameLayout = this.c;
        if (frameLayout != null) {
            int paddingLeft = frameLayout.getPaddingLeft();
            int paddingTop = frameLayout.getPaddingTop();
            int paddingRight = frameLayout.getPaddingRight();
            if (z) {
                iLIZJ = C1621630sBy.LIZJ(32.0f);
            } else {
                iLIZJ = 0;
            }
            frameLayout.setPadding(paddingLeft, paddingTop, paddingRight, iLIZJ);
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
        C1718006hL c1718006hLProvideContext;
        IReplayInnerProgressService iReplayInnerProgressServiceProvideVSProgressService = C1704906fE.LJ().provideVSProgressService(this.dataCenter);
        if (iReplayInnerProgressServiceProvideVSProgressService != null) {
            DataCenter dataCenter = this.dataCenter;
            Intrinsics.checkNotNullExpressionValue(dataCenter, "dataCenter");
            c1718006hLProvideContext = iReplayInnerProgressServiceProvideVSProgressService.provideContext(dataCenter);
        } else {
            c1718006hLProvideContext = null;
        }
        this.e = c1718006hLProvideContext;
        this.c = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.containerView, R.id.ham);
    }

    @Override // com.bytedance.android.livesdkapi.livereplay.IECLiveReplayParams
    public final void seekReplayProgress(long j) {
        long jLongValue;
        boolean zAreEqual;
        String str;
        String str2;
        InterfaceC1162204Zt<Long> interfaceC1162204ZtBl1;
        C1718006hL c1718006hL = this.e;
        if (c1718006hL != null && (interfaceC1162204ZtBl1 = c1718006hL.bl1()) != null) {
            jLongValue = interfaceC1162204ZtBl1.getValue().longValue();
        } else {
            jLongValue = 0;
        }
        C1721806hx c1721806hxLIZ = C1721806hx.LIZ(this.dataCenter);
        Pair[] pairArr = new Pair[7];
        C1718006hL c1718006hL2 = this.e;
        if (c1718006hL2 != null) {
            zAreEqual = Intrinsics.areEqual(c1718006hL2.b, Boolean.TRUE);
        } else {
            zAreEqual = false;
        }
        if (zAreEqual) {
            str = "0";
        } else {
            str = ProfileManager.VERSION;
        }
        pairArr[0] = TuplesKt.to("vs_is_pause", str);
        pairArr[1] = TuplesKt.to("vs_slide_duration", String.valueOf(Math.abs(j - jLongValue)));
        if (j > jLongValue) {
            str2 = "forward";
        } else {
            str2 = "back";
        }
        pairArr[2] = TuplesKt.to("vs_slide_direction", str2);
        pairArr[3] = TuplesKt.to("duration", "0");
        pairArr[4] = TuplesKt.to("vs_start_watch_record", String.valueOf(jLongValue));
        pairArr[5] = TuplesKt.to("vs_exit_watch_record", String.valueOf(j));
        pairArr[6] = TuplesKt.to("seek_type", "click_ec_card");
        c1721806hxLIZ.LIZLLL("progress_bar_slide", MapsKt__MapsKt.mapOf(pairArr), new Object[0]);
        IReplayInnerProgressService iReplayInnerProgressServiceProvideVSProgressService = C1704906fE.LJ().provideVSProgressService(this.dataCenter);
        if (iReplayInnerProgressServiceProvideVSProgressService != null) {
            iReplayInnerProgressServiceProvideVSProgressService.seekTo(j);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x002f A[PHI: r7
      0x002f: PHI (r7v10 java.lang.String) = (r7v1 java.lang.String), (r7v11 java.lang.String) binds: [B:12:0x002d, B:10:0x002a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x003b A[PHI: r7
      0x003b: PHI (r7v2 java.lang.String) = (r7v1 java.lang.String), (r7v10 java.lang.String), (r7v10 java.lang.String) binds: [B:12:0x002d, B:14:0x0033, B:16:0x0039] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x003e A[PHI: r7 r8
      0x003e: PHI (r7v9 java.lang.String) = (r7v2 java.lang.String), (r7v10 java.lang.String) binds: [B:18:0x003c, B:16:0x0039] A[DONT_GENERATE, DONT_INLINE]
      0x003e: PHI (r8v8 java.lang.String) = (r8v1 java.lang.String), (r8v9 java.lang.String) binds: [B:18:0x003c, B:16:0x0039] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x004a A[PHI: r7 r8
      0x004a: PHI (r7v3 java.lang.String) = (r7v2 java.lang.String), (r7v9 java.lang.String), (r7v9 java.lang.String) binds: [B:18:0x003c, B:20:0x0042, B:22:0x0048] A[DONT_GENERATE, DONT_INLINE]
      0x004a: PHI (r8v2 java.lang.String) = (r8v1 java.lang.String), (r8v8 java.lang.String), (r8v8 java.lang.String) binds: [B:18:0x003c, B:20:0x0042, B:22:0x0048] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x004d A[PHI: r7 r8 r9
      0x004d: PHI (r7v8 java.lang.String) = (r7v3 java.lang.String), (r7v9 java.lang.String) binds: [B:24:0x004b, B:22:0x0048] A[DONT_GENERATE, DONT_INLINE]
      0x004d: PHI (r8v7 java.lang.String) = (r8v2 java.lang.String), (r8v8 java.lang.String) binds: [B:24:0x004b, B:22:0x0048] A[DONT_GENERATE, DONT_INLINE]
      0x004d: PHI (r9v6 java.lang.String) = (r9v1 java.lang.String), (r9v7 java.lang.String) binds: [B:24:0x004b, B:22:0x0048] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x005b A[PHI: r7 r8 r9
      0x005b: PHI (r7v7 java.lang.String) = (r7v3 java.lang.String), (r7v8 java.lang.String) binds: [B:24:0x004b, B:26:0x0059] A[DONT_GENERATE, DONT_INLINE]
      0x005b: PHI (r8v6 java.lang.String) = (r8v2 java.lang.String), (r8v7 java.lang.String) binds: [B:24:0x004b, B:26:0x0059] A[DONT_GENERATE, DONT_INLINE]
      0x005b: PHI (r9v5 java.lang.String) = (r9v1 java.lang.String), (r9v6 java.lang.String) binds: [B:24:0x004b, B:26:0x0059] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x005e A[PHI: r7 r8 r9 r10
      0x005e: PHI (r7v4 java.lang.String) = (r7v7 java.lang.String), (r7v8 java.lang.String) binds: [B:28:0x005c, B:26:0x0059] A[DONT_GENERATE, DONT_INLINE]
      0x005e: PHI (r8v3 java.lang.String) = (r8v6 java.lang.String), (r8v7 java.lang.String) binds: [B:28:0x005c, B:26:0x0059] A[DONT_GENERATE, DONT_INLINE]
      0x005e: PHI (r9v2 java.lang.String) = (r9v5 java.lang.String), (r9v6 java.lang.String) binds: [B:28:0x005c, B:26:0x0059] A[DONT_GENERATE, DONT_INLINE]
      0x005e: PHI (r10v1 java.lang.String) = (r10v4 java.lang.String), (r10v5 java.lang.String) binds: [B:28:0x005c, B:26:0x0059] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x006f A[PHI: r7 r8 r9 r10
      0x006f: PHI (r7v6 java.lang.String) = (r7v4 java.lang.String), (r7v7 java.lang.String) binds: [B:30:0x0060, B:28:0x005c] A[DONT_GENERATE, DONT_INLINE]
      0x006f: PHI (r8v5 java.lang.String) = (r8v3 java.lang.String), (r8v6 java.lang.String) binds: [B:30:0x0060, B:28:0x005c] A[DONT_GENERATE, DONT_INLINE]
      0x006f: PHI (r9v4 java.lang.String) = (r9v2 java.lang.String), (r9v5 java.lang.String) binds: [B:30:0x0060, B:28:0x005c] A[DONT_GENERATE, DONT_INLINE]
      0x006f: PHI (r10v3 java.lang.String) = (r10v1 java.lang.String), (r10v4 java.lang.String) binds: [B:30:0x0060, B:28:0x005c] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onLoad(java.lang.Object[] r14) {
        /*
            Method dump skipped, instructions count: 340
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1721206hr.onLoad(java.lang.Object[]):void");
    }

    @Override // X.InterfaceC1716706h8
    public final void ye(float f, long j, boolean z) {
        Iterator it = ((ArrayList) this.b).iterator();
        while (it.hasNext()) {
            ((Function2) it.next()).invoke(Long.valueOf((long) (j * (f / 100.0f))), Boolean.valueOf(z));
        }
        this.g = !z;
    }
}
