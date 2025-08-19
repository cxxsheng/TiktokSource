package X;

import androidx.lifecycle.ProcessLifecycleOwner;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* renamed from: X.0efs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1102010efs extends AbstractC1103060ehZ {
    public final List<String> LIZLLL;
    public final boolean LJ;
    public final boolean LJFF;
    public final C1102020eft LJI;
    public final String LJII;

    @Override // X.AbstractC1103060ehZ
    public final String LIZLLL() {
        return this.LJII;
    }

    @Override // X.C1101930efk
    public final void LIZ(InterfaceC1101920efj<Boolean> observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        super.LIZ(observer);
        CampaignLogger.INSTANCE.d(this.LJII, "videoTypeRule observer");
        ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0efr
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                try {
                    C1039703vE.LIZ.getClass();
                    ConcurrentHashMap<KClass<?>, Object> concurrentHashMap = C1039703vE.LIZIZ;
                    Object obj = concurrentHashMap.get(Reflection.getOrCreateKotlinClass(InterfaceC1107040enz.class));
                    if (obj == null) {
                        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("inject not found: ");
                        sb.append(Reflection.getOrCreateKotlinClass(InterfaceC1107040enz.class).getQualifiedName());
                        campaignLogger.e("CampaignServiceManager", StringBuilderCache.release(sb));
                    }
                    C1104270ejW value = null;
                    if (!(obj instanceof InterfaceC1107040enz)) {
                        obj = null;
                    }
                    InterfaceC1107040enz interfaceC1107040enz = (InterfaceC1107040enz) obj;
                    if (interfaceC1107040enz != null) {
                        interfaceC1107040enz.LJIIL(ProcessLifecycleOwner.Companion.get(), this.a.LJI);
                    }
                    C1102020eft c1102020eft = this.a.LJI;
                    Object obj2 = concurrentHashMap.get(Reflection.getOrCreateKotlinClass(InterfaceC1107040enz.class));
                    if (obj2 == null) {
                        CampaignLogger campaignLogger2 = CampaignLogger.INSTANCE;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("inject not found: ");
                        sb2.append(Reflection.getOrCreateKotlinClass(InterfaceC1107040enz.class).getQualifiedName());
                        campaignLogger2.e("CampaignServiceManager", StringBuilderCache.release(sb2));
                    }
                    if (!(obj2 instanceof InterfaceC1107040enz)) {
                        obj2 = null;
                    }
                    InterfaceC1107040enz interfaceC1107040enz2 = (InterfaceC1107040enz) obj2;
                    if (interfaceC1107040enz2 != null) {
                        value = interfaceC1107040enz2.getValue();
                    }
                    c1102020eft.onChanged(value);
                    CampaignLogger.INSTANCE.d(this.a.LJII, "videoTypeRule registerDataChangeListener");
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ta.com20.vid4.rul1.VideoTypeRule$observer$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                    String str = this.a.LJII;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("error when register video live data ");
                    sb3.append(e);
                    ALog.e(str, StringBuilderCache.release(sb3));
                }
            }
        });
    }

    @Override // X.C1101930efk
    public final void LIZJ(InterfaceC1101920efj<Boolean> observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        super.LIZJ(observer);
        ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0efq
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                try {
                    C1039703vE.LIZ.getClass();
                    Object obj = C1039703vE.LIZIZ.get(Reflection.getOrCreateKotlinClass(InterfaceC1107040enz.class));
                    if (obj == null) {
                        CampaignLogger.INSTANCE.e("CampaignServiceManager", "inject not found: " + Reflection.getOrCreateKotlinClass(InterfaceC1107040enz.class).getQualifiedName());
                    }
                    if (!(obj instanceof InterfaceC1107040enz)) {
                        obj = null;
                    }
                    InterfaceC1107040enz interfaceC1107040enz = (InterfaceC1107040enz) obj;
                    if (interfaceC1107040enz != null) {
                        interfaceC1107040enz.LIZLLL(this.a.LJI);
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ta.com20.vid4.rul1.VideoTypeRule$removeObserver$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                    ALog.e(this.a.LJII, "error when unregister video live data " + e);
                }
            }
        });
    }

    public C1102010efs(List<String> mVideoTypeRule, boolean z, boolean z2, boolean z3) {
        Intrinsics.checkNotNullParameter(mVideoTypeRule, "mVideoTypeRule");
        this.LIZLLL = mVideoTypeRule;
        this.LJ = z;
        this.LJFF = z2;
        this.LJI = new C1102020eft(this, z3);
        this.LJII = "VideoTypeRule";
    }
}
