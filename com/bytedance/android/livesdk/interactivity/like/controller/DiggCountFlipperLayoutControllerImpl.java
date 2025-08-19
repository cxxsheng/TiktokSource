package com.bytedance.android.livesdk.interactivity.like.controller;

import X.AbstractC1609490rsO;
import X.C04YG;
import X.C1609500rsP;
import X.C1621630sBy;
import X.C1709406fx;
import X.C1709906g2;
import X.C2572509vs;
import X.C442650HHg;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162304Zu;
import X.InterfaceC1609480rsN;
import X.InterfaceC1609530rsS;
import X.InterfaceC1708806fr;
import Y.AConsumerS119S0100000_32;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.CountDisplayUtil;
import com.bytedance.android.live.room.IRoomService;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.interactivity.api.like.utils.UserInfoDiggBridge;
import com.bytedance.android.livesdk.interactivity.like.controller.DiggCountFlipperLayoutControllerImpl;
import com.bytedance.android.livesdk.interactivity.like.view.DiggCountFlipperLayout;
import com.bytedance.android.livesdkapi.depend.live.ILiveRoomService;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import io.reactivex.disposables.Disposable;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class DiggCountFlipperLayoutControllerImpl extends AbstractC1609490rsO {
    public View LIZIZ;
    public DiggCountFlipperLayout LIZJ;
    public View LIZLLL;
    public DiggCountFlipperLayout LJ;
    public View LJFF;
    public DiggCountFlipperLayout LJI;
    public boolean LJII;
    public final boolean LJIIIIZZ;
    public String LJIIIZ;
    public Disposable LJIIJ;
    public DataCenter LJIIJJI;

    public final List<Pair<String, String>> LJIIIIZZ() {
        String str;
        List<Pair<String, String>> listLJI = this.LIZ.LJI();
        if (listLJI != null && (str = this.LJIIIZ) != null) {
            listLJI.add(new Pair<>(C1621630sBy.LJJIIJ(R.string.__res_0x7f119535, ""), str));
        }
        return listLJI;
    }

    @Override // X.AbstractC1609790rss
    public final void LIZIZ() {
        InterfaceC1162204Zt<Room> room;
        Room value;
        C1709906g2.k.getClass();
        C1709906g2 c1709906g2LIZ = C1709406fx.LIZ();
        if (c1709906g2LIZ != null) {
            ((InterfaceC1162304Zu) c1709906g2LIZ.f.LIZ(c1709906g2LIZ, C1709906g2.l[4])).setValue(this);
            if (C1609500rsP.LIZ.getValue().booleanValue()) {
                RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, this.LJIIJJI, 0L, 2);
                if (roomContextLIZLLL != null && (room = roomContextLIZLLL.getRoom()) != null && (value = room.getValue()) != null) {
                    LJI(value.diggCount);
                }
            } else {
                InterfaceC1708806fr value2 = c1709906g2LIZ.al1().getValue();
                if (value2 != null) {
                    LJI(value2.getDiggCount());
                }
            }
            this.LJIIJ = c1709906g2LIZ.cl1().onValueChanged().subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 779), 352));
        }
        LJII();
    }

    @Override // X.AbstractC1609790rss
    public final void LIZJ() {
        C1709906g2.k.getClass();
        C1709906g2 c1709906g2LIZ = C1709406fx.LIZ();
        if (c1709906g2LIZ != null) {
            ((InterfaceC1162304Zu) c1709906g2LIZ.f.LIZ(c1709906g2LIZ, C1709906g2.l[4])).setValue(null);
        }
        this.LJII = false;
        LJIIIZ(this.LIZJ, this.LIZIZ);
        LJIIIZ(this.LJ, this.LIZLLL);
        LJIIIZ(this.LJI, this.LJFF);
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
        this.LJ = null;
        this.LJFF = null;
        this.LJI = null;
        Disposable disposable = this.LJIIJ;
        if (disposable != null) {
            disposable.dispose();
        }
        this.LJIIJ = null;
    }

    @Override // X.AbstractC1609490rsO
    public final View LIZLLL() {
        View view;
        Context contextLIZ;
        boolean z = this.LJII;
        if ((z && this.LJI == null && this.LIZJ == null) || (!z && this.LJFF == null && this.LIZIZ == null)) {
            try {
                LJII();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.int.lik.con2.dig23", "pro12vthi", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        if (this.LJII) {
            view = this.LJI;
            if (view == null) {
                view = this.LIZJ;
            }
        } else {
            view = this.LJFF;
            if (view == null) {
                view = this.LIZIZ;
            }
        }
        if (view == null) {
            View viewLIZLLL = this.LIZ.LIZLLL();
            if (viewLIZLLL == null || (contextLIZ = viewLIZLLL.getContext()) == null) {
                View viewLIZ = this.LIZ.LIZ();
                if (viewLIZ != null) {
                    contextLIZ = viewLIZ.getContext();
                } else {
                    contextLIZ = null;
                }
                if (contextLIZ == null) {
                    contextLIZ = C442650HHg.LIZ();
                }
            }
            view = new View(contextLIZ);
        }
        return view;
    }

    @Override // X.AbstractC1609490rsO
    public final void LJ() {
        int i;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtCl1;
        C1709906g2.k.getClass();
        C1709906g2 c1709906g2LIZ = C1709406fx.LIZ();
        if (c1709906g2LIZ != null && (interfaceC1162204ZtCl1 = c1709906g2LIZ.cl1()) != null && interfaceC1162204ZtCl1.getValue().booleanValue()) {
            i = UserInfoDiggBridge.e;
        } else {
            i = UserInfoDiggBridge.f;
        }
        InterfaceC1609480rsN interfaceC1609480rsN = this.LIZ;
        if (interfaceC1609480rsN == null || interfaceC1609480rsN.LJI() == null) {
            DiggCountFlipperLayout diggCountFlipperLayout = this.LIZJ;
            if (diggCountFlipperLayout != null) {
                diggCountFlipperLayout.LJIILIIL(i);
            }
            DiggCountFlipperLayout diggCountFlipperLayout2 = this.LJ;
            if (diggCountFlipperLayout2 != null) {
                diggCountFlipperLayout2.LJIILIIL(i);
            }
            DiggCountFlipperLayout diggCountFlipperLayout3 = this.LJI;
            if (diggCountFlipperLayout3 != null) {
                diggCountFlipperLayout3.LJIILIIL(i);
            }
        }
    }

    public final void LJII() {
        DiggCountFlipperLayout diggCountFlipperLayout;
        Integer numValueOf;
        Room currentRoom = ((ILiveRoomService) ServiceManager.LJIIJ(IRoomService.class)).getCurrentRoom();
        View view = null;
        if (currentRoom != null && (numValueOf = Integer.valueOf(currentRoom.anchorTabType)) != null && numValueOf.intValue() == 4 && !this.LJIIIIZZ) {
            DiggCountFlipperLayout diggCountFlipperLayout2 = this.LIZJ;
            if (diggCountFlipperLayout2 != null) {
                diggCountFlipperLayout2.setVisibility(8);
            }
            DiggCountFlipperLayout diggCountFlipperLayout3 = this.LJ;
            if (diggCountFlipperLayout3 != null) {
                diggCountFlipperLayout3.setVisibility(8);
            }
            DiggCountFlipperLayout diggCountFlipperLayout4 = this.LJI;
            if (diggCountFlipperLayout4 != null) {
                diggCountFlipperLayout4.setVisibility(8);
            }
        }
        if (!this.LJII) {
            if (this.LIZ.LIZ() != null && this.LIZ.LJ() != null) {
                View viewLIZ = this.LIZ.LIZ();
                if (viewLIZ != null) {
                    Context context = viewLIZ.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    DiggCountFlipperLayout diggCountFlipperLayout5 = new DiggCountFlipperLayout(context, null, viewLIZ, null, this.LIZ.LIZIZ(), null, null, 106);
                    this.LJ = diggCountFlipperLayout5;
                    LJIIIZ(viewLIZ, diggCountFlipperLayout5);
                } else {
                    viewLIZ = null;
                }
                this.LIZLLL = viewLIZ;
                View viewLJ = this.LIZ.LJ();
                if (viewLJ != null) {
                    Context context2 = viewLJ.getContext();
                    Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                    DiggCountFlipperLayout diggCountFlipperLayout6 = new DiggCountFlipperLayout(context2, null, null, viewLJ, this.LIZ.LIZIZ(), null, null, 102);
                    this.LJI = diggCountFlipperLayout6;
                    LJIIIZ(viewLJ, diggCountFlipperLayout6);
                    view = viewLJ;
                }
                this.LJFF = view;
                if (LJIIIIZZ() != null && (diggCountFlipperLayout = this.LJI) != null) {
                    diggCountFlipperLayout.setFlipCount(new InterfaceC1609530rsS() { // from class: X.0rsM
                        @Override // X.InterfaceC1609530rsS
                        public final void LIZ(int i) {
                            int size;
                            DiggCountFlipperLayoutControllerImpl diggCountFlipperLayoutControllerImpl = this.LIZ;
                            List<Pair<String, String>> listLJIIIIZZ = diggCountFlipperLayoutControllerImpl.LJIIIIZZ();
                            if (listLJIIIIZZ != null && (size = listLJIIIIZZ.size()) > 0) {
                                Pair<String, String> pair = listLJIIIIZZ.get(i % size);
                                String first = pair.getFirst();
                                String second = pair.getSecond();
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("  descText  :   ");
                                sb.append(first);
                                sb.append("  countStr :   ");
                                sb.append(second);
                                ALogger.d("Flip", StringBuilderCache.release(sb));
                                DiggCountFlipperLayout diggCountFlipperLayout7 = diggCountFlipperLayoutControllerImpl.LJ;
                                if (diggCountFlipperLayout7 != null) {
                                    diggCountFlipperLayout7.LJIILL(second, first);
                                }
                                DiggCountFlipperLayout diggCountFlipperLayout8 = diggCountFlipperLayoutControllerImpl.LJI;
                                if (diggCountFlipperLayout8 != null) {
                                    diggCountFlipperLayout8.LJIILL(second, first);
                                }
                            }
                        }
                    });
                }
            } else {
                View viewLIZLLL = this.LIZ.LIZLLL();
                if (viewLIZLLL != null) {
                    Context context3 = viewLIZLLL.getContext();
                    Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                    DiggCountFlipperLayout diggCountFlipperLayout7 = new DiggCountFlipperLayout(context3, viewLIZLLL, null, null, this.LIZ.LIZIZ(), this.LIZ.LJFF(), this.LIZ.LIZJ(), 12);
                    diggCountFlipperLayout7.setContentDescriptionAction(new DiggCountFlipperLayoutControllerImpl$ensureStarted$4$1$1(this.LIZ));
                    this.LIZJ = diggCountFlipperLayout7;
                    LJIIIZ(viewLIZLLL, diggCountFlipperLayout7);
                    view = viewLIZLLL;
                }
                this.LIZIZ = view;
            }
            this.LJII = true;
        }
    }

    @Override // X.AbstractC1609790rss
    public final void LIZ(DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.LJIIJJI = dataCenter;
    }

    @Override // X.AbstractC1609490rsO
    public final void LJFF(C2572509vs message) {
        Intrinsics.checkNotNullParameter(message, "message");
        DiggCountFlipperLayout diggCountFlipperLayout = this.LIZJ;
        if (diggCountFlipperLayout != null) {
            diggCountFlipperLayout.LJIIL(message);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiggCountFlipperLayoutControllerImpl(InterfaceC1609480rsN initializer) {
        String idStr;
        User owner;
        super(initializer);
        Intrinsics.checkNotNullParameter(initializer, "initializer");
        Room currentRoom = ((ILiveRoomService) ServiceManager.LJIIJ(IRoomService.class)).getCurrentRoom();
        if (currentRoom != null && (owner = currentRoom.getOwner()) != null) {
            idStr = owner.getIdStr();
        } else {
            idStr = null;
        }
        this.LJIIIIZZ = Intrinsics.areEqual(idStr, ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUserIdStr());
        this.LJIIIZ = "";
    }

    @Override // X.AbstractC1609490rsO
    public final void LJI(long j) {
        LJII();
        String chineseDisplayCountDownRounding = CountDisplayUtil.getChineseDisplayCountDownRounding(j);
        Intrinsics.checkNotNullExpressionValue(chineseDisplayCountDownRounding, "getChineseDisplayCountDownRounding(...)");
        this.LJIIIZ = chineseDisplayCountDownRounding;
        InterfaceC1609480rsN interfaceC1609480rsN = this.LIZ;
        if (interfaceC1609480rsN == null || interfaceC1609480rsN.LJI() == null) {
            DiggCountFlipperLayout diggCountFlipperLayout = this.LIZJ;
            if (diggCountFlipperLayout != null) {
                diggCountFlipperLayout.LJIILJJIL(this.LJIIIZ);
            }
            DiggCountFlipperLayout diggCountFlipperLayout2 = this.LJ;
            if (diggCountFlipperLayout2 != null) {
                diggCountFlipperLayout2.LJIILJJIL(this.LJIIIZ);
            }
        }
    }

    public static void LJIIIZ(View view, View view2) {
        ViewGroup viewGroup;
        if (view != null && view2 != null) {
            ViewParent parent = view.getParent();
            Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.ViewGroup");
            ViewGroup viewGroup2 = (ViewGroup) parent;
            int iIndexOfChild = viewGroup2.indexOfChild(view);
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup2, view);
            ViewParent parent2 = view2.getParent();
            if ((parent2 instanceof ViewGroup) && (viewGroup = (ViewGroup) parent2) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, view2);
            }
            viewGroup2.addView(view2, iIndexOfChild, layoutParams);
        }
    }
}
