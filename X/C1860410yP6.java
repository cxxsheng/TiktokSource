package X;

import androidx.core.view.MotionEventCompat;
import bolts.Continuation;
import bolts.Task;
import com.bytedance.ies.im.core.core.GlobalCommandMsgObserver;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.emoji.service.EmojiServiceProxy;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.im.b2c.manager.EnterpriseModeManager;
import com.ss.android.ugc.aweme.im.business.desktopfriendpage.IMWidgetManager;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.video.VideoMsgSender;
import com.ss.android.ugc.aweme.im.monitor.ImExceptionMonitor;
import com.ss.android.ugc.aweme.im.sdk.chat.platform.MessageConfManager;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.communicationmisc.ImCommunicationMisc;
import com.ss.android.ugc.aweme.im.sdk.core.SessionCacheManager;
import com.ss.android.ugc.aweme.im.sdk.core.init.IMInitTaskManager$delayFetchIMConfig$1;
import com.ss.android.ugc.aweme.im.sdk.feed.familiar.greet.api.FamiliarListFetcher;
import com.ss.android.ugc.aweme.im.sdk.hello.RecResponseData;
import com.ss.android.ugc.aweme.im.sdk.iescore.depend.WsDependImpl;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.UserActiveStatusManager;
import com.ss.android.ugc.aweme.im.sdk.storage.base.DBHelper;
import com.ss.android.ugc.aweme.im.sdk.topk.TopKFriendsManager;
import com.ss.android.ugc.aweme.im.sdk.username.IMUserNameUseSettings;
import com.ss.android.ugc.aweme.im.sdk.username.ImMonitorUserNameModel;
import com.ss.android.ugc.aweme.im.service.sub.sharevideotask.ShareVideoTaskManager;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.setting.IMB2CPushRefreshEnable;
import com.ss.android.ugc.aweme.im.setting.IMB2CPushRefreshRegisterDelay;
import com.ss.android.ugc.aweme.im.thread.ImTask;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import com.ss.android.ugc.aweme.message2.onlinelist.OnlineListMonitor;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yP6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1860410yP6 implements InterfaceC1863740yUT {
    @Override // X.InterfaceC1863740yUT
    public final AbstractC20457614uZ LIZ(int i) {
        if (i != 34) {
            if (i != 1001) {
                switch (i) {
                    case 1:
                        return new AbstractC20457614uZ() { // from class: X.0vdD
                            @Override // X.InterfaceC1114010ezE
                            public final int LIZ() {
                                return 1;
                            }

                            @Override // X.InterfaceC1114010ezE
                            public final void doWork() {
                                float fLIZIZ;
                                IMUserNameUseSettings.LIZ.getClass();
                                ImMonitorUserNameModel imMonitorUserNameModel = (ImMonitorUserNameModel) IMUserNameUseSettings.LIZIZ.getValue();
                                if (imMonitorUserNameModel != null) {
                                    fLIZIZ = imMonitorUserNameModel.LIZIZ();
                                } else {
                                    fLIZIZ = 0.0f;
                                }
                                C1754080vdb.LIZ("im_name_check", fLIZIZ, "im_user_name_sample");
                                C1754080vdb.LIZ("im_view_holder_performance", 1.0f, "im_view_holder_performance_sample");
                            }
                        };
                    case 2:
                        return new AbstractC20457614uZ() { // from class: X.0yOc
                            @Override // X.InterfaceC1114010ezE
                            public final int LIZ() {
                                return 2;
                            }

                            @Override // X.AbstractC20457614uZ
                            public final int LIZJ() {
                                return 4;
                            }

                            @Override // X.InterfaceC1114010ezE
                            public final void doWork() {
                                TopKFriendsManager.LJFF();
                            }
                        };
                    case 3:
                        return new AbstractC20457614uZ() { // from class: X.0ve2
                            @Override // X.InterfaceC1114010ezE
                            public final int LIZ() {
                                return 3;
                            }

                            @Override // X.AbstractC20457614uZ
                            public final int LIZJ() {
                                return 4;
                            }

                            @Override // X.InterfaceC1114010ezE
                            public final void doWork() {
                                PlatformAbility.LIZIZ.getInnerPush().LJJI();
                            }
                        };
                    case 4:
                        return new AbstractC20457614uZ() { // from class: X.0yOZ
                            @Override // X.InterfaceC1114010ezE
                            public final int LIZ() {
                                return 4;
                            }

                            @Override // X.AbstractC20457614uZ
                            public final int LIZJ() {
                                return 1;
                            }

                            @Override // X.InterfaceC1114010ezE
                            public final void doWork() {
                                WsDependImpl wsDependImpl = WsDependImpl.a;
                                wsDependImpl.LJFF(C1856460yIj.a);
                                wsDependImpl.LJFF(C1856450yIi.a);
                                wsDependImpl.LJFF(C1860060yOX.a);
                            }
                        };
                    case 5:
                        return new AbstractC20457614uZ() { // from class: X.0yP9
                            @Override // X.InterfaceC1114010ezE
                            public final int LIZ() {
                                return 5;
                            }

                            @Override // X.InterfaceC1114010ezE
                            public final void doWork() {
                                C1730050v0q.LIZ().getClass();
                                C20434714qs.a.LIZ();
                            }
                        };
                    case 6:
                        return new AbstractC20457614uZ() { // from class: X.0yP5
                            @Override // X.InterfaceC1114010ezE
                            public final int LIZ() {
                                return 6;
                            }

                            @Override // X.AbstractC20457614uZ
                            public final int LIZJ() {
                                return 1;
                            }

                            @Override // X.InterfaceC1114010ezE
                            public final void doWork() {
                                C1863770yUW c1863770yUW = C1863770yUW.LIZ;
                                if (!C1863770yUW.LIZIZ) {
                                    IMLog2.LJIIJ(IMModuleTag.INIT, "start init IMVideoStoryCacheStorage", null);
                                    C1289480jYF.LJ(c1863770yUW);
                                    C1863770yUW.LIZIZ = true;
                                }
                            }
                        };
                    case 7:
                        return new AbstractC20457614uZ() { // from class: X.0yOa
                            @Override // X.InterfaceC1114010ezE
                            public final int LIZ() {
                                return 7;
                            }

                            @Override // X.AbstractC20457614uZ
                            public final int LIZJ() {
                                return 20;
                            }

                            @Override // X.InterfaceC1114010ezE
                            public final void doWork() {
                                UserActiveStatusManager userActiveStatusManager = UserActiveStatusManager.LIZ;
                                Task.call(CallableC1856860yJN.a, Task.UI_THREAD_EXECUTOR);
                                if (UserActiveStatusManager.LJI) {
                                    EventBusWrapper.register(UserActiveStatusManager.LIZ);
                                }
                            }
                        };
                    case 8:
                        return new AbstractC20457614uZ() { // from class: X.0yP8
                            @Override // X.InterfaceC1114010ezE
                            public final int LIZ() {
                                return 8;
                            }

                            @Override // X.InterfaceC1114010ezE
                            public final void doWork() {
                                IMLog2.LJIIJ(IMModuleTag.INIT, "start init GroupActivityManager", null);
                                C1726940uvp.LIZJ();
                            }
                        };
                    case 9:
                        return new AbstractC20457614uZ() { // from class: X.0yOd
                            @Override // X.InterfaceC1114010ezE
                            public final int LIZ() {
                                return 9;
                            }

                            @Override // X.AbstractC20457614uZ
                            public final int LIZJ() {
                                return 20;
                            }

                            @Override // X.InterfaceC1114010ezE
                            public final void doWork() {
                                OnlineListMonitor.LIZIZ();
                            }
                        };
                    default:
                        switch (i) {
                            case 11:
                                return new AbstractC20457614uZ() { // from class: X.0vMG
                                    @Override // X.InterfaceC1114010ezE
                                    public final int LIZ() {
                                        return 11;
                                    }

                                    @Override // X.AbstractC20457614uZ
                                    public final int LIZJ() {
                                        return 8;
                                    }

                                    @Override // X.InterfaceC1114010ezE
                                    public final void doWork() {
                                        EmojiServiceProxy.get().ee().getClass();
                                        new C1743280vMB().run();
                                    }
                                };
                            case 12:
                                return new AbstractC20457614uZ() { // from class: X.0yPF
                                    @Override // X.InterfaceC1114010ezE
                                    public final int LIZ() {
                                        return 12;
                                    }

                                    @Override // X.InterfaceC1114010ezE
                                    public final void doWork() {
                                        ImFrescoHelper.LIZ.getClass();
                                        ImFrescoHelper.LJIILJJIL();
                                    }
                                };
                            case 13:
                                return new AbstractC20457614uZ() { // from class: X.0vRT
                                    @Override // X.InterfaceC1114010ezE
                                    public final int LIZ() {
                                        return 13;
                                    }

                                    @Override // X.InterfaceC1114010ezE
                                    public final void doWork() {
                                        C1746440vRH.LJ().getClass();
                                        C1746440vRH.LIZIZ();
                                    }
                                };
                            case 14:
                                return new AbstractC20457614uZ() { // from class: X.0vPI
                                    @Override // X.InterfaceC1114010ezE
                                    public final int LIZ() {
                                        return 14;
                                    }

                                    @Override // X.InterfaceC1114010ezE
                                    public final void doWork() {
                                        VideoMsgSender.LJFF.getClass();
                                        VideoMsgSender.LJFF();
                                    }
                                };
                            case 15:
                                return new AbstractC20457614uZ() { // from class: X.0yOg
                                    @Override // X.InterfaceC1114010ezE
                                    public final int LIZ() {
                                        return 15;
                                    }

                                    @Override // X.InterfaceC1114010ezE
                                    public final void doWork() {
                                        SessionCacheManager.LIZ.getClass();
                                        SessionCacheManager.LIZLLL();
                                    }
                                };
                            case 16:
                                return new AbstractC20457614uZ() { // from class: X.0yP1
                                    @Override // X.InterfaceC1114010ezE
                                    public final int LIZ() {
                                        return 16;
                                    }

                                    @Override // X.InterfaceC1114010ezE
                                    public final void doWork() {
                                        MessageConfManager.LJIIIZ(true, "AwemeImManager", null, null);
                                    }
                                };
                            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                                return new AbstractC20457614uZ() { // from class: X.0yP0
                                    @Override // X.InterfaceC1114010ezE
                                    public final int LIZ() {
                                        return 17;
                                    }

                                    @Override // X.InterfaceC1114010ezE
                                    public final void doWork() {
                                        C1833720xi3.LJIIIZ(true, "coldLaunch", null, null);
                                    }
                                };
                            case 18:
                                return new AbstractC20457614uZ() { // from class: X.0LjX
                                    @Override // X.InterfaceC1114010ezE
                                    public final int LIZ() {
                                        return 18;
                                    }

                                    @Override // X.InterfaceC1114010ezE
                                    public final void doWork() {
                                        IMWidgetManager iMWidgetManager = IMWidgetManager.LIZ;
                                        IMLog2.LJIIJ(IMModuleTag.INIT, "start initWidget", null);
                                        IMWidgetManager.LIZLLL().hashCode();
                                        IMWidgetManager.LJI.getClass();
                                    }
                                };
                            case 19:
                                return new AbstractC20457614uZ() { // from class: X.0LjY
                                    @Override // X.InterfaceC1114010ezE
                                    public final int LIZ() {
                                        return 19;
                                    }

                                    @Override // X.AbstractC20457614uZ
                                    public final int LIZJ() {
                                        return 1;
                                    }

                                    @Override // X.InterfaceC1114010ezE
                                    public final void doWork() {
                                        C20553215Nv.LIZIZ.LJJIII().LIZJ();
                                    }
                                };
                            case 20:
                                return new AbstractC20457614uZ() { // from class: X.0yPA
                                    @Override // X.InterfaceC1114010ezE
                                    public final int LIZ() {
                                        return 20;
                                    }

                                    @Override // X.InterfaceC1114010ezE
                                    public final void doWork() {
                                        C1846380y2T.LIZIZ.LIZIZ().LJ("initForIMBusinessSub");
                                    }
                                };
                            case 21:
                                return new AbstractC20457614uZ() { // from class: X.0yPE
                                    @Override // X.InterfaceC1114010ezE
                                    public final int LIZ() {
                                        return 21;
                                    }

                                    @Override // X.AbstractC20457614uZ
                                    public final int LIZJ() {
                                        return 8;
                                    }

                                    @Override // X.InterfaceC1114010ezE
                                    public final void doWork() {
                                        EnterpriseModeManager.LJI("initForIMBusinessSub");
                                    }
                                };
                            case MotionEventCompat.AXIS_GAS /* 22 */:
                                return new AbstractC20457614uZ() { // from class: X.0yPD
                                    @Override // X.InterfaceC1114010ezE
                                    public final int LIZ() {
                                        return 22;
                                    }

                                    @Override // X.AbstractC20457614uZ
                                    public final int LIZJ() {
                                        return 8;
                                    }

                                    @Override // X.InterfaceC1114010ezE
                                    public final void doWork() {
                                        C1750140vXF c1750140vXF = C1750140vXF.LIZ;
                                        C1750140vXF.LJI(0, "initForIMBusinessSub", true);
                                    }
                                };
                            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                                return new AbstractC20457614uZ() { // from class: X.0yP7
                                    @Override // X.InterfaceC1114010ezE
                                    public final int LIZ() {
                                        return 23;
                                    }

                                    @Override // X.InterfaceC1114010ezE
                                    public final void doWork() {
                                        Task.delay(60000L).continueWith((Continuation<Void, TContinuationResult>) IMInitTaskManager$delayFetchIMConfig$1.a, ImThreadManager.LIZ());
                                    }
                                };
                            case 24:
                                return new AbstractC20457614uZ() { // from class: X.0vMH
                                    @Override // X.InterfaceC1114010ezE
                                    public final int LIZ() {
                                        return 24;
                                    }

                                    @Override // X.InterfaceC1114010ezE
                                    public final void doWork() {
                                        ConcurrentHashMap<String, C1737690vDA> concurrentHashMap = RecResponseData.LIZ;
                                        Task.call(CallableC1737700vDB.a, ThreadPoolHelper.getIOExecutor());
                                    }
                                };
                            case MotionEventCompat.AXIS_TILT /* 25 */:
                                return new AbstractC20457614uZ() { // from class: X.0yPH
                                    @Override // X.InterfaceC1114010ezE
                                    public final int LIZ() {
                                        return 25;
                                    }

                                    @Override // X.AbstractC20457614uZ
                                    public final int LIZJ() {
                                        return 1;
                                    }

                                    @Override // X.InterfaceC1114010ezE
                                    public final void doWork() {
                                        ImCommunicationMisc.a.LIZLLL();
                                    }
                                };
                            case 26:
                                return new AbstractC20457614uZ() { // from class: X.0yPI
                                    @Override // X.InterfaceC1114010ezE
                                    public final int LIZ() {
                                        return 26;
                                    }

                                    @Override // X.InterfaceC1114010ezE
                                    public final void doWork() {
                                        ImExceptionMonitor.LIZ.LJIJ();
                                    }
                                };
                            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                                return new AbstractC20457614uZ() { // from class: X.0yPB
                                    @Override // X.InterfaceC1114010ezE
                                    public final int LIZ() {
                                        return 27;
                                    }

                                    @Override // X.InterfaceC1114010ezE
                                    public final void doWork() {
                                        PlatformAbility.LIZIZ.getInnerPush().LJJIII();
                                    }
                                };
                            case 28:
                                return new AbstractC20457614uZ() { // from class: X.0vNL
                                    @Override // X.InterfaceC1114010ezE
                                    public final int LIZ() {
                                        return 28;
                                    }

                                    @Override // X.InterfaceC1114010ezE
                                    public final void doWork() {
                                        C1735020v8r.LIZIZ();
                                    }
                                };
                            case 29:
                                return new AbstractC20457614uZ() { // from class: X.0yOb
                                    @Override // X.InterfaceC1114010ezE
                                    public final int LIZ() {
                                        return 29;
                                    }

                                    @Override // X.InterfaceC1114010ezE
                                    public final void doWork() {
                                        ShareVideoTaskManager.LIZ.getClass();
                                        ShareVideoTaskManager.LIZLLL(true);
                                    }
                                };
                            default:
                                switch (i) {
                                    case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                                        return new AbstractC20457614uZ() { // from class: X.0yPJ
                                            @Override // X.InterfaceC1114010ezE
                                            public final int LIZ() {
                                                return 36;
                                            }

                                            @Override // X.AbstractC20457614uZ
                                            public final int LIZJ() {
                                                return 1;
                                            }

                                            @Override // X.InterfaceC1114010ezE
                                            public final void doWork() {
                                                DBHelper.LJIILJJIL();
                                            }
                                        };
                                    case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                                        return new AbstractC20457614uZ() { // from class: X.0yOz
                                            @Override // X.InterfaceC1114010ezE
                                            public final int LIZ() {
                                                return 37;
                                            }

                                            @Override // X.InterfaceC1114010ezE
                                            public final void doWork() {
                                                MessageConfManager.LJIIIIZZ("AwemeImManager", true);
                                            }
                                        };
                                    case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                                        return new AbstractC20457614uZ() { // from class: X.0yOf
                                            @Override // X.InterfaceC1114010ezE
                                            public final int LIZ() {
                                                return 38;
                                            }

                                            @Override // X.AbstractC20457614uZ
                                            public final int LIZJ() {
                                                return 4;
                                            }

                                            @Override // X.InterfaceC1114010ezE
                                            public final void doWork() {
                                                Task.delay(4000L).continueWith((Continuation<Void, TContinuationResult>) C1847990y54.a, ImThreadManager.LIZ());
                                            }
                                        };
                                    case MotionEventCompat.AXIS_GENERIC_8 /* 39 */:
                                        return new AbstractC20457614uZ() { // from class: X.0yYm
                                            @Override // X.InterfaceC1114010ezE
                                            public final int LIZ() {
                                                return 39;
                                            }

                                            @Override // X.InterfaceC1114010ezE
                                            public final void doWork() {
                                                if (IMB2CPushRefreshEnable.LIZ()) {
                                                    StringBuilder sb = StringBuilderCache.get();
                                                    sb.append("schedule PushRefreshInitTask with delay ");
                                                    Lazy lazy = IMB2CPushRefreshRegisterDelay.LIZ;
                                                    long j = IMB2CPushRefreshRegisterDelay.LIZIZ;
                                                    sb.append(j);
                                                    IMLog.i(StringBuilderCache.release(sb));
                                                    Task.delay(j).continueWith(new Continuation() { // from class: X.0yYp
                                                        @Override // bolts.Continuation
                                                        public final Object then(Task task) {
                                                            new RunnableC1866350yYg().run();
                                                            return Unit.INSTANCE;
                                                        }
                                                    });
                                                }
                                            }
                                        };
                                    case 40:
                                        return new AbstractC20457614uZ() { // from class: X.0yPC
                                            @Override // X.InterfaceC1114010ezE
                                            public final int LIZ() {
                                                return 40;
                                            }

                                            @Override // X.InterfaceC1114010ezE
                                            public final void doWork() {
                                                ImTask.callInBackground("IMBootFinishTask_run", new Callable() { // from class: X.0yTc
                                                    @Override // java.util.concurrent.Callable
                                                    public final Object call() {
                                                        if (PlatformAbility.LIZIZ.getFamiliarFeed().LJ()) {
                                                            FamiliarListFetcher.LIZIZ = null;
                                                            Task.call(CallableC1863230yTe.a, ImThreadManager.LJFF());
                                                        }
                                                        return Unit.INSTANCE;
                                                    }
                                                });
                                            }
                                        };
                                    case MotionEventCompat.AXIS_GENERIC_10 /* 41 */:
                                        return new C1860570yPM();
                                    case MotionEventCompat.AXIS_GENERIC_11 /* 42 */:
                                        return new C1860560yPL();
                                    case MotionEventCompat.AXIS_GENERIC_12 /* 43 */:
                                        return new AbstractC20457614uZ() { // from class: X.0yPG
                                            @Override // X.InterfaceC1114010ezE
                                            public final int LIZ() {
                                                return 43;
                                            }

                                            @Override // X.InterfaceC1114010ezE
                                            public final void doWork() {
                                                ImCommunicationMisc.a.LIZJ();
                                            }
                                        };
                                    case MotionEventCompat.AXIS_GENERIC_13 /* 44 */:
                                        return new AbstractC20457614uZ() { // from class: X.0yP4
                                            @Override // X.InterfaceC1114010ezE
                                            public final int LIZ() {
                                                return 44;
                                            }

                                            @Override // X.AbstractC20457614uZ
                                            public final int LIZJ() {
                                                return 1;
                                            }

                                            @Override // X.InterfaceC1114010ezE
                                            public final void doWork() {
                                                ((C20433714qi) C1730050v0q.LIZ()).LIZ(C1726780uvZ.a);
                                                C1730050v0q.LIZ().getClass();
                                                C1748640vUp observer = C1748640vUp.LIZ;
                                                Intrinsics.checkNotNullParameter(observer, "observer");
                                                ((CopyOnWriteArraySet) GlobalCommandMsgObserver.LIZIZ.getValue()).add(observer);
                                                ((C20433714qi) C1730050v0q.LIZ()).LIZ(C529990Kji.a);
                                            }
                                        };
                                    default:
                                        StringBuilder sb = StringBuilderCache.get();
                                        sb.append("Unknown task index: ");
                                        sb.append(i);
                                        throw new IllegalArgumentException(StringBuilderCache.release(sb));
                                }
                        }
                }
            }
            return new C1743400vMN();
        }
        return new AbstractC20457614uZ() { // from class: X.0vdI
            @Override // X.InterfaceC1114010ezE
            public final int LIZ() {
                return 34;
            }

            @Override // X.AbstractC20457614uZ
            public final int LIZJ() {
                return 1;
            }

            @Override // X.InterfaceC1114010ezE
            public final void doWork() {
                CopyOnWriteArrayList<InterfaceC1753990vdS> copyOnWriteArrayList = C1753980vdR.LIZ;
                C1726780uvZ listener = C1726780uvZ.a;
                Intrinsics.checkNotNullParameter(listener, "listener");
                C1753980vdR.LIZ.add(listener);
            }
        };
    }
}
