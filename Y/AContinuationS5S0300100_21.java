package Y;

import X.C0YU2;
import X.C787460Uo1;
import X.C864030XoE;
import X.C879060YTt;
import X.InterfaceC787010UnI;
import android.animation.AnimatorSet;
import android.text.TextUtils;
import bolts.Continuation;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.live.LiveAdSupportService;
import com.ss.android.ugc.aweme.live.feedpage.LiveStateRequest;
import com.ss.android.ugc.aweme.live.feedpage.UserLiveStatus;
import com.ss.android.ugc.aweme.profile.model.User;
import io.reactivex.functions.Consumer;
import java.util.Collections;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public class AContinuationS5S0300100_21 implements Continuation {
    public final int $t;
    public long j3;
    public Object l0;
    public Object l1;
    public Object l2;

    @Override // bolts.Continuation
    public final Object then(Task task) {
        switch (this.$t) {
            case 0:
                return then$0(this, task);
            case 1:
                return then$1(this, task);
            default:
                return null;
        }
    }

    public static final Object then$0(AContinuationS5S0300100_21 aContinuationS5S0300100_21, Task task) {
        Intrinsics.checkNotNullParameter(task, "task");
        InterfaceC787010UnI interfaceC787010UnI = (InterfaceC787010UnI) task.getResult();
        final C879060YTt c879060YTt = (C879060YTt) aContinuationS5S0300100_21.l0;
        final C864030XoE c864030XoE = c879060YTt.LIZLLL;
        if (c864030XoE != null) {
            C864030XoE c864030XoE2 = (C864030XoE) aContinuationS5S0300100_21.l1;
            final Consumer consumer = (Consumer) aContinuationS5S0300100_21.l2;
            final long j = aContinuationS5S0300100_21.j3;
            if (interfaceC787010UnI != null && Intrinsics.areEqual(c864030XoE2.LIZ, c864030XoE.LIZ)) {
                LiveStateRequest.Builder builder = new LiveStateRequest.Builder();
                if (!TextUtils.isEmpty(null)) {
                    Intrinsics.checkNotNull(null);
                }
                long j2 = c864030XoE.LJII;
                builder.LIZLLL(CollectionsKt__CollectionsJVMKt.listOf(Long.valueOf(j)));
                builder.LIZJ(CollectionsKt__CollectionsJVMKt.listOf(Integer.valueOf(c864030XoE.LJIIJJI)));
                builder.LJIIJJI = CollectionsKt__CollectionsJVMKt.listOf(Long.valueOf(j2));
                builder.LJIIIZ = new Function1<Map<Integer, ? extends Map<Long, ? extends UserLiveStatus>>, Unit>() { // from class: com.ss.android.ugc.aweme.discover.mixfeed.components.header.avatar.view.SearchAvatarBorderViewController$refreshLiveStateInner$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(Map<Integer, ? extends Map<Long, ? extends UserLiveStatus>> map) {
                        Map<Integer, ? extends Map<Long, ? extends UserLiveStatus>> sceneMap = map;
                        Intrinsics.checkNotNullParameter(sceneMap, "sceneMap");
                        Map<Long, ? extends UserLiveStatus> map2 = sceneMap.get(Integer.valueOf(c864030XoE.LJIIJJI));
                        if (map2 != null) {
                            UserLiveStatus userLiveStatus = map2.get(Long.valueOf(j));
                            if (userLiveStatus == null) {
                                userLiveStatus = new UserLiveStatus();
                                userLiveStatus.setRoomId(0L);
                                userLiveStatus.setLiveStatus(0);
                            }
                            C864030XoE c864030XoELIZ = null;
                            if (userLiveStatus.getLiveStatus() == 0 && !c864030XoE.LJIIIIZZ) {
                                C879060YTt c879060YTt2 = c879060YTt;
                                C864030XoE c864030XoE3 = c879060YTt2.LIZLLL;
                                if (c864030XoE3 != null) {
                                    c864030XoELIZ = C864030XoE.LIZ(c864030XoE3, 0L);
                                }
                                c879060YTt2.LIZLLL = c864030XoELIZ;
                                C879060YTt c879060YTt3 = c879060YTt;
                                AnimatorSet animatorSet = c879060YTt3.LJIIIIZZ;
                                if (animatorSet != null) {
                                    animatorSet.cancel();
                                    c879060YTt3.LIZIZ = false;
                                }
                                c879060YTt3.LIZ(8);
                            } else {
                                C879060YTt c879060YTt4 = c879060YTt;
                                C864030XoE c864030XoE4 = c879060YTt4.LIZLLL;
                                if (c864030XoE4 != null) {
                                    c864030XoELIZ = C864030XoE.LIZ(c864030XoE4, userLiveStatus.LIZJ());
                                }
                                c879060YTt4.LIZLLL = c864030XoELIZ;
                            }
                            try {
                                consumer.accept(new C787460Uo1(j, userLiveStatus.LIZJ()));
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.mix.com7.he.ava.v.SearchAvatarBorderViewController$refreshLiveStateInner$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                            }
                        }
                        return Unit.INSTANCE;
                    }
                };
                if (interfaceC787010UnI.LIZ()) {
                    builder.LIZ(CollectionsKt__CollectionsJVMKt.listOf(Integer.valueOf(c864030XoE.LJIIIZ)));
                    builder.LIZIZ(CollectionsKt__CollectionsJVMKt.listOf(Integer.valueOf(c864030XoE.LJIIJ)));
                }
                interfaceC787010UnI.LIZLLL(new LiveStateRequest(builder));
            }
        }
        return null;
    }

    public static final Object then$1(AContinuationS5S0300100_21 aContinuationS5S0300100_21, Task task) throws NumberFormatException {
        final String str;
        long j;
        final C0YU2 c0yu2 = (C0YU2) aContinuationS5S0300100_21.l0;
        final User user = (User) aContinuationS5S0300100_21.l1;
        final Consumer consumer = (Consumer) aContinuationS5S0300100_21.l2;
        final long j2 = aContinuationS5S0300100_21.j3;
        c0yu2.getClass();
        final InterfaceC787010UnI interfaceC787010UnI = (InterfaceC787010UnI) task.getResult();
        if (interfaceC787010UnI != null && user == c0yu2.LIZLLL) {
            LiveStateRequest.Builder builder = new LiveStateRequest.Builder();
            if (TextUtils.isEmpty(c0yu2.LJIILJJIL)) {
                str = "";
            } else {
                str = c0yu2.LJIILJJIL;
            }
            try {
                if (!c0yu2.LJIIL.isLive()) {
                    j = Long.parseLong(c0yu2.LJIIL.getAid());
                } else {
                    j = 0;
                }
                builder.LIZLLL(Collections.singletonList(Long.valueOf(j2)));
                builder.LIZJ(Collections.singletonList(Integer.valueOf(interfaceC787010UnI.LJ(c0yu2.LJIIL, str))));
                builder.LJIIJJI = Collections.singletonList(Long.valueOf(j));
                builder.LJIIIZ = new Function1() { // from class: X.0UbO
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        C0YU2 c0yu22 = c0yu2;
                        InterfaceC787010UnI interfaceC787010UnI2 = interfaceC787010UnI;
                        String str2 = str;
                        long j3 = j2;
                        User user2 = user;
                        Consumer consumer2 = consumer;
                        Map map = (Map) obj;
                        if (map == null) {
                            c0yu22.getClass();
                            return Unit.INSTANCE;
                        }
                        Map map2 = (Map) map.get(Integer.valueOf(interfaceC787010UnI2.LJ(c0yu22.LJIIL, str2)));
                        if (map2 == null) {
                            return Unit.INSTANCE;
                        }
                        UserLiveStatus userLiveStatus = (UserLiveStatus) map2.get(Long.valueOf(j3));
                        if (userLiveStatus == null) {
                            userLiveStatus = new UserLiveStatus();
                            userLiveStatus.setRoomId(0L);
                            userLiveStatus.setLiveStatus(0);
                        }
                        if (userLiveStatus.getLiveStatus() == 0 && !CommonAdDataBaseUtils.LJJLL(c0yu22.LJIIL)) {
                            user2.roomId = 0L;
                            c0yu22.LJII();
                        } else {
                            user2.roomId = userLiveStatus.LIZJ();
                        }
                        if (consumer2 != null) {
                            try {
                                consumer2.accept(new C787460Uo1(j3, userLiveStatus.LIZJ()));
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ui.AvatarBorderViewController", "lambda$refreshLiveStateInner$7", "java/lang/Exception", ProfileManager.VERSION);
                            }
                        }
                        return Unit.INSTANCE;
                    }
                };
                if (interfaceC787010UnI.LIZ() || c0yu2.LJIILL) {
                    builder.LIZ(Collections.singletonList(Integer.valueOf(LiveAdSupportService.LJIJ().LJIIIIZZ(c0yu2.LJIIL))));
                    builder.LIZIZ(Collections.singletonList(Integer.valueOf(LiveAdSupportService.LJIJ().LJIIL(c0yu2.LJIIL))));
                }
                interfaceC787010UnI.LIZLLL(new LiveStateRequest(builder));
                return null;
            } catch (NumberFormatException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ui.AvatarBorderViewController", "refreshLiveStateInner", "java/lang/NumberFormatException", ProfileManager.VERSION);
                return null;
            }
        }
        return null;
    }

    public AContinuationS5S0300100_21(Object obj, Object obj2, Object obj3, long j, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
        this.l2 = obj3;
        this.j3 = j;
    }
}
