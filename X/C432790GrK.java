package X;

import Y.ACallableS396S0100000_9;
import android.app.Activity;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.effectplatform.MobEventFetchEffectProgressListener;
import com.ss.android.ugc.aweme.shortvideo.uikit.CreativeStyleProgressBuilder;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleProgressFactory;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.IEffectDownloadProgressListener;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.tools.utils.FileUtils;
import com.ss.android.vesdk.VEUtils;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GrK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C432790GrK {
    public static final /* synthetic */ int LIZLLL = 0;
    public final C432820GrN LIZ = new C432820GrN();
    public InterfaceC679930Qey LIZIZ;
    public Activity LIZJ;

    public final void LIZ() {
        InterfaceC679930Qey interfaceC679930Qey = this.LIZIZ;
        if (interfaceC679930Qey != null) {
            Intrinsics.checkNotNull(interfaceC679930Qey);
            if (interfaceC679930Qey.isShowing()) {
                try {
                    InterfaceC679930Qey interfaceC679930Qey2 = this.LIZIZ;
                    Intrinsics.checkNotNull(interfaceC679930Qey2);
                    interfaceC679930Qey2.dismiss();
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.mv.old5", "dispro2di", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        }
    }

    /* JADX WARN: Type inference failed for: r5v0, types: [X.0GrL] */
    public final void LIZIZ(C0GU1 c0gu1, Effect effect, Activity activity, final IEffectDownloadProgressListener iEffectDownloadProgressListener) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.LIZJ = activity;
        CreativeStyleProgressBuilder creativeStyleProgressBuilder = new CreativeStyleProgressBuilder();
        String string = activity.getString(R.string.__res_0x7f117454);
        C1883160yzn c1883160yzn = creativeStyleProgressBuilder.LIZ;
        c1883160yzn.LIZJ = string;
        c1883160yzn.LIZIZ = true;
        this.LIZIZ = CreativeStyleProgressFactory.LIZ(activity, 1512, creativeStyleProgressBuilder);
        final C432820GrN c432820GrN = this.LIZ;
        c432820GrN.LIZ = c0gu1;
        final ?? r5 = new InterfaceC432810GrM() { // from class: X.0GrL
            @Override // X.InterfaceC432810GrM
            public final void LJIIIZ(Effect effect2) {
                IEffectDownloadProgressListener iEffectDownloadProgressListener2 = iEffectDownloadProgressListener;
                if (iEffectDownloadProgressListener2 instanceof InterfaceC432810GrM) {
                    ((InterfaceC432810GrM) iEffectDownloadProgressListener2).LJIIIZ(effect2);
                } else if (iEffectDownloadProgressListener2 != null) {
                    iEffectDownloadProgressListener2.onSuccess(effect2);
                }
                this.LIZ.LIZ();
            }

            @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
            public final void onSuccess(Effect effect2) {
                Intrinsics.checkNotNullParameter(effect2, "effect");
                IEffectDownloadProgressListener iEffectDownloadProgressListener2 = iEffectDownloadProgressListener;
                if (iEffectDownloadProgressListener2 != null) {
                    iEffectDownloadProgressListener2.onSuccess(effect2);
                }
                this.LIZ.LIZ();
            }

            @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
            public final void onStart(Effect effect2) {
                Activity activity2;
                Intrinsics.checkNotNullParameter(effect2, "effect");
                IEffectDownloadProgressListener iEffectDownloadProgressListener2 = iEffectDownloadProgressListener;
                if (iEffectDownloadProgressListener2 != null) {
                    iEffectDownloadProgressListener2.onStart(effect2);
                }
                C432790GrK c432790GrK = this.LIZ;
                InterfaceC679930Qey interfaceC679930Qey = c432790GrK.LIZIZ;
                if (interfaceC679930Qey != null) {
                    Intrinsics.checkNotNull(interfaceC679930Qey);
                    if (!interfaceC679930Qey.isShowing() && (activity2 = c432790GrK.LIZJ) != null) {
                        Intrinsics.checkNotNull(activity2);
                        if (!activity2.isFinishing()) {
                            try {
                                InterfaceC679930Qey interfaceC679930Qey2 = c432790GrK.LIZIZ;
                                Intrinsics.checkNotNull(interfaceC679930Qey2);
                                interfaceC679930Qey2.show();
                                InterfaceC679930Qey interfaceC679930Qey3 = c432790GrK.LIZIZ;
                                Intrinsics.checkNotNull(interfaceC679930Qey3);
                                interfaceC679930Qey3.T1(0);
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.mv.old5", "spro2di", "java/lang/Exception", ProfileManager.VERSION);
                            }
                        }
                    }
                }
            }

            @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
            public final void onFail(Effect effect2, ExceptionResult e) {
                Intrinsics.checkNotNullParameter(e, "e");
                IEffectDownloadProgressListener iEffectDownloadProgressListener2 = iEffectDownloadProgressListener;
                if (iEffectDownloadProgressListener2 != null) {
                    iEffectDownloadProgressListener2.onFail(effect2, e);
                }
                this.LIZ.LIZ();
            }

            @Override // com.ss.android.ugc.effectmanager.effect.listener.IEffectDownloadProgressListener
            public final void onProgress(Effect effect2, int i, long j) {
                Intrinsics.checkNotNullParameter(effect2, "effect");
                C432790GrK c432790GrK = this.LIZ;
                InterfaceC679930Qey interfaceC679930Qey = c432790GrK.LIZIZ;
                if (interfaceC679930Qey != null) {
                    Intrinsics.checkNotNull(interfaceC679930Qey);
                    if (interfaceC679930Qey.isShowing()) {
                        InterfaceC679930Qey interfaceC679930Qey2 = c432790GrK.LIZIZ;
                        Intrinsics.checkNotNull(interfaceC679930Qey2);
                        interfaceC679930Qey2.T1(i);
                    }
                }
                IEffectDownloadProgressListener iEffectDownloadProgressListener2 = iEffectDownloadProgressListener;
                if (iEffectDownloadProgressListener2 != null) {
                    iEffectDownloadProgressListener2.onProgress(effect2, i, j);
                }
            }
        };
        if (c0gu1 != null && effect != null) {
            if (effect.getUnzipPath() != null) {
                String unzipPath = effect.getUnzipPath();
                if (FileUtils.LIZJ(unzipPath) && VEUtils.checkMVResourceIntegrity(unzipPath) == 0) {
                    r5.LJIIIZ(effect);
                    return;
                }
            }
            C0GU1 c0gu12 = c432820GrN.LIZ;
            Intrinsics.checkNotNull(c0gu12);
            c0gu12.fetchEffect(effect, new MobEventFetchEffectProgressListener(new IEffectDownloadProgressListener() { // from class: X.0Gla
                @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
                public final void onStart(Effect effect2) {
                    Intrinsics.checkNotNullParameter(effect2, "effect");
                    IEffectDownloadProgressListener iEffectDownloadProgressListener2 = r5;
                    if (iEffectDownloadProgressListener2 != null) {
                        iEffectDownloadProgressListener2.onStart(effect2);
                    }
                }

                @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
                public final void onSuccess(Effect effect2) {
                    Effect effect3 = effect2;
                    Intrinsics.checkNotNullParameter(effect3, "effect");
                    c432820GrN.getClass();
                    if (effect3.getUnzipPath() != null) {
                        String unzipPath2 = effect3.getUnzipPath();
                        if (FileUtils.LIZJ(unzipPath2) && VEUtils.checkMVResourceIntegrity(unzipPath2) == 0) {
                            IEffectDownloadProgressListener iEffectDownloadProgressListener2 = r5;
                            if (iEffectDownloadProgressListener2 != null) {
                                iEffectDownloadProgressListener2.onSuccess(effect3);
                                return;
                            }
                            return;
                        }
                    }
                    Task.callInBackground(new ACallableS396S0100000_9(effect3, 23));
                    IEffectDownloadProgressListener iEffectDownloadProgressListener3 = r5;
                    if (iEffectDownloadProgressListener3 == null) {
                        return;
                    }
                    iEffectDownloadProgressListener3.onFail(effect3, new ExceptionResult(-10002));
                }

                @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
                public final void onFail(Effect effect2, ExceptionResult e) {
                    Intrinsics.checkNotNullParameter(e, "e");
                    IEffectDownloadProgressListener iEffectDownloadProgressListener2 = r5;
                    if (iEffectDownloadProgressListener2 != null) {
                        iEffectDownloadProgressListener2.onFail(effect2, e);
                    }
                }

                @Override // com.ss.android.ugc.effectmanager.effect.listener.IEffectDownloadProgressListener
                public final void onProgress(Effect effect2, int i, long j) {
                    Intrinsics.checkNotNullParameter(effect2, "effect");
                    IEffectDownloadProgressListener iEffectDownloadProgressListener2 = r5;
                    if (iEffectDownloadProgressListener2 != null) {
                        iEffectDownloadProgressListener2.onProgress(effect2, i, j);
                    }
                }
            }, "mv", false));
            return;
        }
        r5.onFail(effect, new ExceptionResult(-10001));
    }
}
