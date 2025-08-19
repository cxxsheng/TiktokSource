package X;

import Y.AObjectS163S0100000_25;
import androidx.lifecycle.ProcessLifecycleOwner;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import java.util.HashSet;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0efi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1101910efi extends AbstractC1103060ehZ {
    public final C1101940efl LIZLLL;
    public final boolean LJ;
    public final HashSet<String> LJFF;
    public final AObjectS163S0100000_25 LJI;
    public final String LJII;

    @Override // X.AbstractC1103060ehZ
    public final String LIZLLL() {
        return this.LJII;
    }

    @Override // X.C1101930efk
    public final void LIZ(InterfaceC1101920efj<Boolean> observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        super.LIZ(observer);
        ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0eff
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                try {
                    C1039703vE.LIZ.getClass();
                    Object obj = C1039703vE.LIZIZ.get(Reflection.getOrCreateKotlinClass(C0UN5.class));
                    if (obj == null) {
                        CampaignLogger.INSTANCE.e("CampaignServiceManager", "inject not found: " + Reflection.getOrCreateKotlinClass(C0UN5.class).getQualifiedName());
                    }
                    if (!(obj instanceof C0UN5)) {
                        obj = null;
                    }
                    C0UN5 c0un5 = (C0UN5) obj;
                    if (c0un5 != null) {
                        c0un5.LJIIL(ProcessLifecycleOwner.Companion.get(), this.a.LJI);
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ta.com20.vid4.rul1.VideoProgressRule$observer$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                    ALog.e(this.a.LJII, "error when register player status live data " + e);
                }
            }
        });
    }

    @Override // X.C1101930efk
    public final void LIZJ(InterfaceC1101920efj<Boolean> observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        super.LIZJ(observer);
        ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0efe
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                try {
                    C1039703vE.LIZ.getClass();
                    Object obj = C1039703vE.LIZIZ.get(Reflection.getOrCreateKotlinClass(C0UN5.class));
                    if (obj == null) {
                        CampaignLogger.INSTANCE.e("CampaignServiceManager", "inject not found: " + Reflection.getOrCreateKotlinClass(C0UN5.class).getQualifiedName());
                    }
                    if (!(obj instanceof C0UN5)) {
                        obj = null;
                    }
                    C0UN5 c0un5 = (C0UN5) obj;
                    if (c0un5 != null) {
                        c0un5.LIZLLL(this.a.LJI);
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ta.com20.vid4.rul1.VideoProgressRule$removeObserver$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                    ALog.e(this.a.LJII, "error when register player status live data " + e);
                }
            }
        });
    }

    public C1101910efi(C1101940efl mVideoProgressRule, boolean z) {
        Intrinsics.checkNotNullParameter(mVideoProgressRule, "mVideoProgressRule");
        this.LIZLLL = mVideoProgressRule;
        this.LJ = z;
        this.LJFF = new HashSet<>();
        this.LJI = new AObjectS163S0100000_25(this, 24);
        this.LJII = "VideoProgressRule";
    }
}
