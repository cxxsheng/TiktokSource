package com.bytedance.android.live.room.navi.userinfo_p.widget;

import X.AbstractC1612110rwc;
import X.C0ZSQ;
import X.C0ZSR;
import X.C1611990rwQ;
import X.C1612020rwT;
import X.C1612090rwa;
import X.C1612250rwq;
import X.C1612260rwr;
import X.C1612310rww;
import X.C1612470rxC;
import X.C1627510sLS;
import X.C183P;
import X.C183Q;
import X.InterfaceC1612340rwz;
import X.InterfaceC1612480rxD;
import X.InterfaceC1612590rxO;
import X.InterfaceC1612810rxk;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.room.navi.userinfo_p.element.UserInfoFlipTabElement;
import com.bytedance.android.live.room.navi.userinfo_p.element.UserInfoMiddleElement;
import com.bytedance.android.live.room.navi.userinfo_p.mvi.UserInfoDataSource;
import com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomRecyclableWidget;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.message.model.BaseLiveMessage;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.AFLambdaS330S0000000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class UserInfoElementManager {
    public final MiddlewareRoomRecyclableWidget LIZ;
    public final List<AbstractC1612110rwc> LIZIZ;
    public C1612020rwT LIZJ;
    public UserInfoDataSource LIZLLL;
    public Disposable LJ;
    public InterfaceC1612480rxD LJFF;
    public final C1612470rxC LJI;

    public final void LIZ() {
        ALogger.d("UserInfoElementManager", "clearElements");
        Iterator<AbstractC1612110rwc> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            it.next().LJ();
        }
        ((ArrayList) this.LIZIZ).clear();
    }

    public final void LJIIIIZZ() {
        InterfaceC1612340rwz interfaceC1612340rwzLIZ;
        ALogger.d("UserInfoElementManager", "onWidgetPrepareViewOnLoad");
        Iterator<AbstractC1612110rwc> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            it.next().LJIIIZ();
        }
        DataCenter dataCenter = this.LIZ.dataCenter;
        if (dataCenter != null && (interfaceC1612340rwzLIZ = C1612310rww.LIZ(dataCenter)) != null) {
            interfaceC1612340rwzLIZ.Gq0();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final synchronized InterfaceC1612480rxD LIZLLL() {
        InterfaceC1612480rxD interfaceC1612480rxD;
        C1627510sLS c1627510sLS;
        interfaceC1612480rxD = this.LJFF;
        if (interfaceC1612480rxD == null) {
            Pair pairLIZ = C183P.LIZ(AFLambdaS330S0000000_32.get$arr$(49));
            InterfaceC1612480rxD interfaceC1612480rxD2 = (InterfaceC1612480rxD) pairLIZ.getFirst();
            this.LJFF = interfaceC1612480rxD2;
            if (interfaceC1612480rxD2 != 0 && (interfaceC1612480rxD2 instanceof C1627510sLS) && (c1627510sLS = (C1627510sLS) interfaceC1612480rxD2) != null) {
                C183Q.LIZ("UserInfoVM-Shared", c1627510sLS);
            }
            this.LJ = (Disposable) pairLIZ.getSecond();
            StringBuilder sb = StringBuilderCache.get();
            sb.append('[');
            sb.append(this);
            sb.append("] create new userInfoViewMode:[");
            sb.append(this.LJFF);
            sb.append(']');
            ALogger.d("UserInfoElementManager", StringBuilderCache.release(sb));
            Object first = pairLIZ.getFirst();
            Intrinsics.checkNotNull(first, "null cannot be cast to non-null type com.bytedance.android.live.room.navi.userinfo_p.viewmodel.base.IUserInfoVM");
            interfaceC1612480rxD = (InterfaceC1612480rxD) first;
        }
        return interfaceC1612480rxD;
    }

    public final void LJ() {
        Pair<Class<? extends InterfaceC1612810rxk>, InterfaceC1612810rxk> pairLIZ;
        C1612020rwT c1612020rwT = this.LIZJ;
        if (c1612020rwT != null) {
            C0ZSR c0zsrNh1 = c1612020rwT.e.nh1();
            C1612470rxC service = this.LJI;
            c0zsrNh1.getClass();
            Intrinsics.checkNotNullParameter(service, "service");
            ((ConcurrentHashMap) c0zsrNh1.b).put(InterfaceC1612590rxO.class, service);
            Iterator it = ((ArrayList) this.LIZIZ).iterator();
            while (it.hasNext()) {
                LifecycleOwner lifecycleOwner = (AbstractC1612110rwc) it.next();
                if ((lifecycleOwner instanceof C0ZSQ) && (pairLIZ = ((C0ZSQ) lifecycleOwner).LIZ()) != null) {
                    C0ZSR c0zsrNh12 = c1612020rwT.e.nh1();
                    Class<? extends InterfaceC1612810rxk> clazz = pairLIZ.getFirst();
                    InterfaceC1612810rxk service2 = pairLIZ.getSecond();
                    c0zsrNh12.getClass();
                    Intrinsics.checkNotNullParameter(clazz, "clazz");
                    Intrinsics.checkNotNullParameter(service2, "service");
                    ((ConcurrentHashMap) c0zsrNh12.b).put(clazz, service2);
                }
            }
        }
    }

    public final void LJFF() {
        ALogger.d("UserInfoElementManager", "onWidgetInit");
        MiddlewareRoomRecyclableWidget middlewareRoomRecyclableWidget = this.LIZ;
        Fragment parentFragment = middlewareRoomRecyclableWidget.widgetCallback.getWidgetManager().parentFragment;
        Intrinsics.checkNotNullExpressionValue(parentFragment, "parentFragment");
        DataCenter dataCenter = this.LIZ.dataCenter;
        Intrinsics.checkNotNullExpressionValue(dataCenter, "dataCenter");
        C1612020rwT c1612020rwT = new C1612020rwT(middlewareRoomRecyclableWidget, parentFragment, dataCenter, this.LIZ.getRoomContext(), LIZLLL(), this.LIZ.isViewValid);
        ((ArrayList) this.LIZIZ).addAll(LIZIZ(c1612020rwT));
        this.LIZJ = c1612020rwT;
        LJ();
        C1612020rwT c1612020rwT2 = this.LIZJ;
        Intrinsics.checkNotNull(c1612020rwT2);
        this.LIZLLL = new UserInfoDataSource(c1612020rwT2);
        Iterator it = ((ArrayList) this.LIZIZ).iterator();
        while (it.hasNext()) {
            ((AbstractC1612110rwc) it.next()).LJI();
        }
    }

    public final void LJII() {
        InterfaceC1612340rwz interfaceC1612340rwzLIZ;
        ALogger.d("UserInfoElementManager", "onWidgetUnload");
        Iterator it = ((ArrayList) this.LIZIZ).iterator();
        while (it.hasNext()) {
            ((AbstractC1612110rwc) it.next()).LJIIIIZZ();
        }
        DataCenter dataCenter = this.LIZ.dataCenter;
        if (dataCenter != null && (interfaceC1612340rwzLIZ = C1612310rww.LIZ(dataCenter)) != null) {
            interfaceC1612340rwzLIZ.E50();
        }
        UserInfoDataSource userInfoDataSource = this.LIZLLL;
        if (userInfoDataSource != null) {
            userInfoDataSource.c.clear();
            userInfoDataSource.e = false;
            userInfoDataSource.g = false;
            userInfoDataSource.a.getDataCenter().removeObserver(userInfoDataSource);
        }
        this.LJFF = null;
        Disposable disposable = this.LJ;
        if (disposable != null) {
            disposable.dispose();
        }
        this.LJ = null;
    }

    public final void LJI() {
        InterfaceC1612340rwz interfaceC1612340rwzLIZ;
        ALogger.d("UserInfoElementManager", "onWidgetLoad");
        if (this.LIZJ == null) {
            MiddlewareRoomRecyclableWidget middlewareRoomRecyclableWidget = this.LIZ;
            Fragment parentFragment = middlewareRoomRecyclableWidget.widgetCallback.getWidgetManager().parentFragment;
            Intrinsics.checkNotNullExpressionValue(parentFragment, "parentFragment");
            DataCenter dataCenter = this.LIZ.dataCenter;
            Intrinsics.checkNotNullExpressionValue(dataCenter, "dataCenter");
            C1612020rwT c1612020rwT = new C1612020rwT(middlewareRoomRecyclableWidget, parentFragment, dataCenter, this.LIZ.getRoomContext(), LIZLLL(), this.LIZ.isViewValid);
            ((ArrayList) this.LIZIZ).addAll(LIZIZ(c1612020rwT));
            this.LIZJ = c1612020rwT;
        }
        C1612020rwT c1612020rwT2 = this.LIZJ;
        Intrinsics.checkNotNull(c1612020rwT2);
        if (Intrinsics.areEqual(c1612020rwT2.c, this.LIZ.dataCenter)) {
            ALogger.d("UserInfoElementManager", "widgetAbility!!.dataCenter == widget.dataCenter");
        } else {
            ALogger.d("UserInfoElementManager", "not equal");
        }
        C1612020rwT c1612020rwT3 = this.LIZJ;
        if (c1612020rwT3 != null) {
            MiddlewareRoomRecyclableWidget middlewareRoomRecyclableWidget2 = this.LIZ;
            Intrinsics.checkNotNullParameter(middlewareRoomRecyclableWidget2, "<set-?>");
            c1612020rwT3.a = middlewareRoomRecyclableWidget2;
            Fragment parentFragment2 = this.LIZ.widgetCallback.getWidgetManager().parentFragment;
            Intrinsics.checkNotNullExpressionValue(parentFragment2, "parentFragment");
            c1612020rwT3.b = parentFragment2;
            DataCenter dataCenter2 = this.LIZ.dataCenter;
            Intrinsics.checkNotNullExpressionValue(dataCenter2, "dataCenter");
            c1612020rwT3.c = dataCenter2;
            c1612020rwT3.d = this.LIZ.getRoomContext();
            InterfaceC1612480rxD interfaceC1612480rxDLIZLLL = LIZLLL();
            Intrinsics.checkNotNullParameter(interfaceC1612480rxDLIZLLL, "<set-?>");
            c1612020rwT3.e = interfaceC1612480rxDLIZLLL;
        }
        LJ();
        UserInfoDataSource userInfoDataSource = this.LIZLLL;
        if (userInfoDataSource != null) {
            userInfoDataSource.LIZIZ();
        }
        Iterator it = ((ArrayList) this.LIZIZ).iterator();
        while (it.hasNext()) {
            ((AbstractC1612110rwc) it.next()).LJII();
        }
        DataCenter dataCenter3 = this.LIZ.dataCenter;
        if (dataCenter3 != null && (interfaceC1612340rwzLIZ = C1612310rww.LIZ(dataCenter3)) != null) {
            interfaceC1612340rwzLIZ.BS();
        }
    }

    public final <T extends View> T LIZJ(int i) {
        T t2 = (T) this.LIZ.findViewById(i);
        Intrinsics.checkNotNullExpressionValue(t2, "findViewById(...)");
        return t2;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0rxC] */
    public UserInfoElementManager(MiddlewareRoomRecyclableWidget widget) {
        Intrinsics.checkNotNullParameter(widget, "widget");
        this.LIZ = widget;
        this.LIZIZ = new ArrayList();
        this.LJI = new InterfaceC1612590rxO() { // from class: X.0rxC
            @Override // X.InterfaceC1612590rxO
            public final View getContentView() {
                return this.a.LIZ.contentView;
            }
        };
    }

    public final void LJIIIZ(IRoom iRoom) {
        InterfaceC1612340rwz interfaceC1612340rwzLIZ;
        ALogger.d("UserInfoElementManager", "onWidgetRoomEntered");
        Iterator<AbstractC1612110rwc> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            it.next().LJIIJ(iRoom);
        }
        DataCenter dataCenter = this.LIZ.dataCenter;
        if (dataCenter != null && (interfaceC1612340rwzLIZ = C1612310rww.LIZ(dataCenter)) != null) {
            interfaceC1612340rwzLIZ.CG0(iRoom);
        }
    }

    public final Collection LIZIZ(final C1612020rwT c1612020rwT) {
        RelativeLayout.LayoutParams layoutParams;
        ArrayList arrayList = new ArrayList();
        arrayList.add(new C1612090rwa(c1612020rwT, (ViewGroup) LIZJ(R.id.amf)));
        if (new SSettingKey<Boolean>() { // from class: X.0OlG
            {
                Boolean bool = Boolean.FALSE;
            }
        }.getValue().booleanValue()) {
            View viewLIZJ = LIZJ(R.id.pl7);
            View viewLIZJ2 = LIZJ(R.id.f_5_res_0x7f0a2cdc);
            if (viewLIZJ != null && viewLIZJ2 != null && c1612020rwT.isAnchor()) {
                ViewGroup.LayoutParams layoutParams2 = viewLIZJ2.getLayoutParams();
                if ((layoutParams2 instanceof RelativeLayout.LayoutParams) && (layoutParams = (RelativeLayout.LayoutParams) layoutParams2) != null) {
                    layoutParams.addRule(1, viewLIZJ.getId());
                    layoutParams.addRule(17, viewLIZJ.getId());
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewLIZJ2, layoutParams);
                }
            }
            arrayList.add(new UserInfoFlipTabElement(c1612020rwT, (ViewGroup) LIZJ(R.id.pl7), (ViewGroup) LIZJ(R.id._6r_res_0x7f0a0572)));
        } else {
            arrayList.add(new UserInfoMiddleElement(c1612020rwT, (ViewGroup) LIZJ(R.id.name_layout), (ViewGroup) LIZJ(R.id._6r_res_0x7f0a0572), (TextView) LIZJ(R.id.z_j)));
        }
        arrayList.add(new C1612260rwr(c1612020rwT, (ViewGroup) LIZJ(R.id.f_5_res_0x7f0a2cdc)));
        final FrameLayout frameLayout = (FrameLayout) LIZJ(R.id._30z_res_0x7f0ac29c);
        final View viewLIZJ3 = LIZJ(R.id.amf);
        arrayList.add(new AbstractC1612110rwc(c1612020rwT, frameLayout, viewLIZJ3) { // from class: X.0rws
            public final FrameLayout d;
            public final View e;
            public C1681506bS f;
            public C1612280rwt g;

            @Override // X.AbstractC1612110rwc
            public final void LJIIIZ() {
            }

            @Override // X.AbstractC1612110rwc
            public final void LJIIJ(IRoom iRoom) {
            }

            @Override // X.AbstractC1612110rwc
            public final void LJIIIIZZ() {
                C1612280rwt c1612280rwt = this.g;
                if (c1612280rwt != null) {
                    c1612280rwt.LJ();
                }
            }

            @Override // X.AbstractC1612110rwc
            public final void LJI() {
                this.f = new C1681506bS(this.d, this.e);
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r2v0, types: [X.0rwR, X.0rwt, com.ss.ugc.live.sdk.message.interfaces.OnMessageListener] */
            @Override // X.AbstractC1612110rwc
            public final void LJII() {
                final InterfaceC1612240rwp interfaceC1612240rwp = this.a;
                final C1681506bS c1681506bS = this.f;
                ?? r2 = new AbstractC1612000rwR(interfaceC1612240rwp, c1681506bS) { // from class: X.0rwt
                    public final C1681506bS f;

                    @Override // X.AbstractC1612000rwR
                    public final void LJ() {
                        super.LJ();
                    }

                    @Override // X.AbstractC1612000rwR, com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
                    public final void onMessage(IMessage iMessage) {
                        BaseLiveMessage baseLiveMessage;
                        C1681506bS c1681506bS2;
                        if ((iMessage instanceof BaseLiveMessage) && (baseLiveMessage = (BaseLiveMessage) iMessage) != null && baseLiveMessage.getMessageType() == MessageType.EXHIBITION_TOP_LEFT) {
                            Intrinsics.checkNotNull(iMessage, "null cannot be cast to non-null type com.bytedance.android.livesdk.message.model.ExhibitionTopLeftMessage");
                            C2493709jA c2493709jA = (C2493709jA) iMessage;
                            if (!TextUtils.isEmpty(c2493709jA.b) && (c1681506bS2 = this.f) != null) {
                                c1681506bS2.LIZ(c2493709jA);
                            }
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(interfaceC1612240rwp);
                        Intrinsics.checkNotNullParameter(interfaceC1612240rwp, "userInfoWidgetAbility");
                        this.f = c1681506bS;
                    }
                };
                IMessageManager iMessageManager = r2.c;
                if (iMessageManager != 0) {
                    iMessageManager.addMessageListener(MessageType.EXHIBITION_TOP_LEFT.getIntType(), (OnMessageListener) r2);
                }
                this.g = r2;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(c1612020rwT);
                Intrinsics.checkNotNullParameter(c1612020rwT, "userInfoAbility");
                Intrinsics.checkNotNullParameter(frameLayout, "giftExhibitionContainer");
                Intrinsics.checkNotNullParameter(viewLIZJ3, "anchorInfoContainer");
                this.d = frameLayout;
                this.e = viewLIZJ3;
            }
        });
        arrayList.add(new C1612250rwq(c1612020rwT, (HSImageView) LIZJ(R.id.kjk), (HSImageView) LIZJ(R.id.mpd), (HSImageView) LIZJ(R.id.r5f)));
        final View viewLIZJ4 = LIZJ(R.id.kjk);
        arrayList.add(new AbstractC1612110rwc(c1612020rwT, viewLIZJ4) { // from class: X.0rwM
            public final View d;
            public C1611930rwK e;

            @Override // X.AbstractC1612110rwc
            public final void LJI() {
            }

            @Override // X.AbstractC1612110rwc
            public final void LJIIIZ() {
            }

            @Override // X.AbstractC1612110rwc
            public final void LJIIJ(IRoom iRoom) {
            }

            @Override // X.AbstractC1612110rwc
            public final void LJIIIIZZ() {
                C1611930rwK c1611930rwK = this.e;
                if (c1611930rwK != null) {
                    c1611930rwK.LJ();
                }
            }

            @Override // X.AbstractC1612110rwc
            public final void LJII() {
                C1611930rwK c1611930rwK = new C1611930rwK(this.a, this.d);
                IMessageManager iMessageManager = c1611930rwK.c;
                if (iMessageManager != null) {
                    iMessageManager.addMessageListener(MessageType.GRADE_BUFF_ANCHOR_SHARE_MESSAGE.getIntType(), c1611930rwK);
                    iMessageManager.addMessageListener(MessageType.TOP_LEFT_BUBBLE_MESSAGE.getIntType(), c1611930rwK);
                    iMessageManager.addMessageListener(MessageType.PROFILE_VIEW_MESSAGE.getIntType(), c1611930rwK);
                    iMessageManager.addMessageListener(MessageType.DAILY_RANK_AWARD.getIntType(), c1611930rwK);
                }
                this.e = c1611930rwK;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(c1612020rwT);
                Intrinsics.checkNotNullParameter(c1612020rwT, "userInfoAbility");
                Intrinsics.checkNotNullParameter(viewLIZJ4, "mUserHead");
                this.d = viewLIZJ4;
            }
        });
        arrayList.add(new C1611990rwQ(c1612020rwT, LIZJ(R.id.name_layout)));
        return arrayList;
    }
}
