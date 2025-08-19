package X;

import android.media.AudioManager;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.bdptask.BdpHandler;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.minigame.merge.miniapp.ad.model.AdType;
import com.minigame.merge.miniapp.ad.service.BdpAdDependService;
import com.minigame.merge.miniapp.component.nativeview.api.VideoModelWrap;
import com.minigame.merge.miniapp.component.nativeview.video.Events$OnVideoLogicEvent;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.ss.ttvideoengine.TTVideoEngine;
import com.tt.miniapphost.AppBrandLogger;
import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* renamed from: X.1CBG, reason: invalid class name */
/* loaded from: classes43.dex */
public abstract class C1CBG extends C1CBH {
    public static final Set<WeakReference<C1CBG>> V = Collections.synchronizedSet(new HashSet());

    /* renamed from: J, reason: collision with root package name */
    public boolean f4621J;
    public Boolean K;
    public final int L;
    public final C1CBB M;
    public boolean N;

    /* renamed from: O, reason: collision with root package name */
    public boolean f4622O;
    public boolean P;
    public final BdpHandler Q;
    public boolean R;
    public final C1CBP S;
    public final C1CBN T;
    public AudioManager U;

    public void LJIL() {
        C1CBP c1cbp;
        AudioManager audioManager = this.U;
        if (audioManager != null && (c1cbp = this.S) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_player_AudioFocusLancet_abandonAudioFocus(audioManager, c1cbp);
            this.U = null;
        }
        QmiHandler.removeCallbacks2(this.Q, this.T);
        LJJI();
        LJJ();
    }

    public final void LJJ() {
        if (((BdpAdDependService) BdpManager.getInst().getService(BdpAdDependService.class)).isSupportAd(this.D, AdType.APP_VIDEO_PATCH_AD_POST)) {
            this.M.getPatchAdManager();
        }
    }

    public final void LJJI() {
        if (((BdpAdDependService) BdpManager.getInst().getService(BdpAdDependService.class)).isSupportAd(this.D, AdType.APP_VIDEO_PATCH_AD_PRE)) {
            this.M.getPatchAdManager();
        }
    }

    @Override // X.C1CBH, X.AbstractC2230091CAa, X.C1CAS
    public final void LIZ(C1CAZ c1caz) {
        boolean z = c1caz instanceof C2230461CBl;
        super.LIZ(c1caz);
    }

    @Override // X.C1CBK
    public final void LJIJI(Events$OnVideoLogicEvent.Action action) {
        C1CBG c1cbg;
        if (!TextUtils.isEmpty(this.M.getPreRollAdUnitId())) {
            LJJI();
        }
        super.LJIJI(action);
        int i = this.L;
        Iterator<WeakReference<C1CBG>> it = V.iterator();
        while (it.hasNext()) {
            WeakReference<C1CBG> next = it.next();
            if (next != null && (c1cbg = next.get()) != null) {
                if (i != c1cbg.L) {
                    c1cbg.LJIL();
                }
            } else {
                it.remove();
            }
        }
    }

    @Override // X.C1CBH, X.C1CBK, com.ss.ttvideoengine.VideoEngineListener
    public void onCompletion(TTVideoEngine tTVideoEngine) {
        super.onCompletion(tTVideoEngine);
        if (!TextUtils.isEmpty(this.M.getPostRollAdUnitId())) {
            LJJ();
            if (!this.P) {
                this.P = true;
                LJJII(false, 1003, "feature is not supported in app");
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0051, code lost:
    
        if (r1.e != false) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0055, code lost:
    
        if (r5.N == false) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0057, code lost:
    
        super.onPrepared(r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x005a, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x005e, code lost:
    
        if (r1 < 600000) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0066, code lost:
    
        LJJI();
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x006b, code lost:
    
        if (r5.f4622O != false) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x006d, code lost:
    
        r5.f4622O = true;
        LJJII(true, 1003, "feature is not supported in app");
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0076, code lost:
    
        super.onPrepared(r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0079, code lost:
    
        return;
     */
    @Override // X.C1CBH, X.C1CBK, com.ss.ttvideoengine.VideoEngineListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onPrepared(com.ss.ttvideoengine.TTVideoEngine r6) {
        /*
            r5 = this;
            X.1CBB r0 = r5.M
            java.lang.String r0 = r0.getPreRollAdUnitId()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            r3 = 1
            r0 = r0 ^ 1
            if (r0 != 0) goto L13
            super.onPrepared(r6)
            return
        L13:
            int r1 = r6.getDuration()
            if (r1 != 0) goto L5b
            X.1CBB r0 = r5.M
            java.lang.String r4 = r0.getPreRollAdUnitId()
            boolean r0 = android.text.TextUtils.isEmpty(r4)
            if (r0 != 0) goto L60
            X.0Iso r1 = r5.D
            java.lang.Class<com.minigame.merge.miniapp.ad.context.AdContextService> r0 = com.minigame.merge.miniapp.ad.context.AdContextService.class
            com.bytedance.bdp.appbase.context.service.ContextService r0 = r1.getService(r0)
            com.minigame.merge.miniapp.ad.context.AdContextService r0 = (com.minigame.merge.miniapp.ad.context.AdContextService) r0
            java.util.List r0 = r0.getAdList()
            if (r0 == 0) goto L60
            java.util.Iterator r2 = r0.iterator()
        L39:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L60
            java.lang.Object r1 = r2.next()
            com.minigame.merge.miniapp.ad.model.AdModel r1 = (com.minigame.merge.miniapp.ad.model.AdModel) r1
            if (r1 == 0) goto L39
            java.lang.String r0 = r1.a
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L39
            boolean r0 = r1.e
            if (r0 == 0) goto L60
        L53:
            boolean r0 = r5.N
            if (r0 == 0) goto L66
            super.onPrepared(r6)
            return
        L5b:
            r0 = 600000(0x927c0, float:8.40779E-40)
            if (r1 >= r0) goto L53
        L60:
            r5.N = r3
            super.onPrepared(r6)
            return
        L66:
            r5.LJJI()
            boolean r0 = r5.f4622O
            if (r0 != 0) goto L76
            r5.f4622O = r3
            r1 = 1003(0x3eb, float:1.406E-42)
            java.lang.String r0 = "feature is not supported in app"
            r5.LJJII(r3, r1, r0)
        L76:
            super.onPrepared(r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1CBG.onPrepared(com.ss.ttvideoengine.TTVideoEngine):void");
    }

    @Override // X.C1CBK
    public final void LJIIL(String str, String str2) {
        LJIL();
        this.N = false;
        this.f4622O = false;
        this.P = false;
        this.R = false;
    }

    @Override // X.C1CBH, X.C1CBK
    public void LJIIJJI(int i, int i2) {
        super.LJIIJJI(i, i2);
        if (i <= i2 * 0.8d) {
            return;
        }
        LJJ();
    }

    public void LJJIFFI(boolean z, boolean z2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onStuffOverVideoVisibilityChange: ");
        sb.append(true);
        AppBrandLogger.d("PatchAdVideoController", StringBuilderCache.release(sb));
    }

    public void LJJII(boolean z, int i, String str) {
        AppBrandLogger.d("PatchAdVideoController", "onVideoAdError", "isPreRollAd", Boolean.valueOf(z), "code", 1003, "msg", "feature is not supported in app");
        LJJIFFI(z, true);
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.1CBP] */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.1CBN] */
    public C1CBG(C484670Iso c484670Iso, int i, C1CBB c1cbb) {
        super(c484670Iso);
        BdpHandler bdpHandler = new BdpHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(bdpHandler, "PatchAdVideoController_<init>_mHandler");
        this.Q = bdpHandler;
        this.R = false;
        this.S = new AudioManager.OnAudioFocusChangeListener() { // from class: X.1CBP
            public AsyncContext _async_context;

            @Override // android.media.AudioManager.OnAudioFocusChangeListener
            public final void onAudioFocusChange(int i2) {
                CallbackContextCarrier.restore(CallbackContextCarrier.replay(this._async_context));
            }
        };
        this.T = new Runnable() { // from class: X.1CBN
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C1CBG c1cbg = this.a;
                if (c1cbg.R) {
                    return;
                }
                c1cbg.R = true;
                VideoModelWrap videoModelWrap = c1cbg.z;
                if (videoModelWrap != null && videoModelWrap.autoplay) {
                    c1cbg.LJIJI(Events$OnVideoLogicEvent.Action.START_BY_AD_PRE);
                }
            }
        };
        this.L = i;
        this.M = c1cbb;
        Iterator<WeakReference<C1CBG>> it = V.iterator();
        while (it.hasNext()) {
            WeakReference<C1CBG> next = it.next();
            if (next == null || next.get() == null) {
                it.remove();
            }
        }
        V.add(new WeakReference<>(this));
    }
}
