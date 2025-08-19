package X;

import X.C1HOU;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.gamestickerv2.GameStickerSetting;
import com.bytedance.android.livesdk.chatroom.gamestickerv2.componentv2.ComponentState;
import com.bytedance.android.livesdk.chatroom.gamestickerv2.componentv2.GameStickerLynxComponentV2;
import com.bytedance.android.livesdk.chatroom.gamestickerv2.componentv2.GameStickerTemplate01ComponentV2;
import com.bytedance.android.livesdk.chatroom.gamestickerv2.componentv2.GameStickerWebComponentV2;
import com.bytedance.android.livesdk.chatroom.model.GameBattleInfoStickerInfo;
import com.bytedance.android.livesdk.chatroom.model.RoleInfo;
import com.bytedance.android.livesdk.chatroom.model.StickerData;
import com.bytedance.android.livesdkapi.depend.model.live.GameCPData;
import com.bytedance.android.livesdkapi.depend.model.live.IToolbarComponentData;
import com.bytedance.android.livesdkapi.depend.model.live.LiveToolbarData;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.gamesticker.GameStickerInfo;
import com.bytedance.android.livesdkapi.depend.model.live.gamesticker.GameStickerOrientation;
import com.bytedance.android.livesdkapi.depend.model.live.gamesticker.GameStickerScene;
import com.bytedance.android.livesdkapi.gamestickerv2.config.ComponentMode;
import com.bytedance.android.livesdkapi.gamestickerv2.config.LogEvent;
import com.bytedance.android.livesdkapi.model.com.bytedance.android.livesdk.config.GameSticker;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.reflect.TypeToken;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AFLambdaS405S0000000_46;
import kotlin.jvm.internal.AFLambdaS411S0000000_51;
import kotlin.jvm.internal.ALambdaS616S0200000_40;
import kotlin.jvm.internal.ALambdaS882S0100000_51;
import kotlin.jvm.internal.ALambdaS977S0100000_40;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1HOU, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1HOU implements C1HOS, InterfaceC2179801ACp {
    public final Context LIZ;
    public final String LIZIZ;
    public final GameStickerScene LIZJ;
    public InterfaceC2182201ALv LIZLLL;
    public ViewGroup LJ;
    public C1HOW LJFF;
    public View LJI;
    public C1HOZ LJII;
    public final C1HOX LJIIIIZZ;
    public Room LJIIIZ;
    public GameStickerOrientation LJIIJ;
    public long LJIIJJI;
    public String LJIIL;
    public boolean LJIILIIL;
    public boolean LJIILJJIL;
    public Set<Integer> LJIILL;
    public Set<String> LJIILLIIL;

    @Override // X.C1HOS
    public final boolean LJIJJLI() {
        if (this.LIZLLL != null) {
            return true;
        }
        return false;
    }

    @Override // X.C1HOS
    public final void LJIIIZ() {
        this.LJIIIIZZ.LJII = true;
        LJIILJJIL("onLayoutFinished");
        LJIILIIL();
    }

    @Override // X.C1HOS
    public final void detachView() {
        LJIILJJIL("detachView");
        ViewGroup viewGroup = this.LJ;
        if (viewGroup != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup);
        }
        this.LJ = null;
        C1HOW c1how = this.LJFF;
        if (c1how != null) {
            c1how.unload();
        }
        this.LJFF = null;
        this.LJI = null;
    }

    @Override // X.C1HOS
    public final void LJI() {
        int iHashCode;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("unbindTask ");
        InterfaceC2182201ALv interfaceC2182201ALv = this.LIZLLL;
        if (interfaceC2182201ALv != null) {
            iHashCode = interfaceC2182201ALv.hashCode();
        } else {
            iHashCode = 0;
        }
        sb.append(iHashCode);
        LJIILJJIL(StringBuilderCache.release(sb));
        InterfaceC2182201ALv interfaceC2182201ALv2 = this.LIZLLL;
        if (interfaceC2182201ALv2 != null) {
            interfaceC2182201ALv2.LIZIZ(this);
        }
        this.LIZLLL = null;
    }

    public final void LJIIJJI() {
        View view;
        ViewGroup viewGroup = this.LJ;
        if (viewGroup != null && (view = this.LJI) != null && viewGroup.indexOfChild(view) == -1) {
            ViewGroup viewGroup2 = this.LJ;
            if (viewGroup2 != null) {
                viewGroup2.addView(this.LJI);
            }
            this.LJIIIIZZ.LJFF = true;
            LJIILJJIL("addStickerView");
            LJIILIIL();
        }
    }

    public final void LJIILIIL() {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        boolean z;
        int visibility;
        int visibility2;
        ViewGroup viewGroup = this.LJ;
        ViewGroup.LayoutParams layoutParams = null;
        if (viewGroup != null) {
            layoutParams = viewGroup.getLayoutParams();
        }
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            C1HOX c1hox = this.LJIIIIZZ;
            if (c1hox.LJ && c1hox.LJFF && c1hox.LJII && c1hox.LIZJ > 0 && c1hox.LIZ > 0 && c1hox.LJI) {
                z = true;
            } else {
                z = false;
            }
            int visibility3 = 8;
            if (z) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("executeShow VISIBLE ");
                sb.append(this.LJIIIIZZ);
                LJIILJJIL(StringBuilderCache.release(sb));
                C1HOX c1hox2 = this.LJIIIIZZ;
                marginLayoutParams.topMargin = c1hox2.LIZ;
                marginLayoutParams.leftMargin = c1hox2.LIZIZ;
                int i = c1hox2.LIZLLL;
                if (i <= 0) {
                    i = -1;
                }
                marginLayoutParams.width = i;
                marginLayoutParams.height = c1hox2.LIZJ;
                ViewGroup viewGroup2 = this.LJ;
                if (viewGroup2 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup2, marginLayoutParams);
                }
                ViewGroup viewGroup3 = this.LJ;
                if (viewGroup3 != null) {
                    visibility3 = viewGroup3.getVisibility();
                }
                LJIIZILJ(visibility3, 0);
                ViewGroup viewGroup4 = this.LJ;
                if (viewGroup4 != null) {
                    viewGroup4.setVisibility(0);
                }
                C183O c183oLJFF = C1HOV.LIZ.LJFF(this.LIZJ);
                if (c183oLJFF != null) {
                    c183oLJFF.th0(true);
                    return;
                }
                return;
            }
            if (!c1hox.LJII) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("executeShow GONE layouted ");
                sb2.append(this.LJIIIIZZ);
                LJIILJJIL(StringBuilderCache.release(sb2));
                ViewGroup viewGroup5 = this.LJ;
                if (viewGroup5 != null) {
                    visibility2 = viewGroup5.getVisibility();
                } else {
                    visibility2 = 8;
                }
                LJIIZILJ(visibility2, 8);
                ViewGroup viewGroup6 = this.LJ;
                if (viewGroup6 != null) {
                    viewGroup6.setVisibility(8);
                }
                C183O c183oLJFF2 = C1HOV.LIZ.LJFF(this.LIZJ);
                if (c183oLJFF2 == null) {
                    return;
                }
                c183oLJFF2.th0(false);
                return;
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("executeShow GONE ");
            sb3.append(this.LJIIIIZZ);
            LJIILJJIL(StringBuilderCache.release(sb3));
            ViewGroup viewGroup7 = this.LJ;
            if (viewGroup7 != null) {
                visibility = viewGroup7.getVisibility();
            } else {
                visibility = 8;
            }
            LJIIZILJ(visibility, 8);
            ViewGroup viewGroup8 = this.LJ;
            if (viewGroup8 != null) {
                viewGroup8.setVisibility(8);
            }
            C183O c183oLJFF3 = C1HOV.LIZ.LJFF(this.LIZJ);
            if (c183oLJFF3 == null) {
                return;
            }
            c183oLJFF3.th0(false);
        }
    }

    @Override // X.C1HOS
    public final void LJIIIIZZ(boolean z) {
        this.LJIILIIL = z;
    }

    public final void LJIIL(ViewGroup containerView) {
        Intrinsics.checkNotNullParameter(containerView, "containerView");
        this.LJ = containerView;
        LJIILJJIL("attachView");
        LJIIJJI();
    }

    @Override // X.C1HOS
    public final void LJFF(boolean z) {
        this.LJIIIIZZ.LJ = z;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setFirstFrameState :");
        sb.append(z);
        LJIILJJIL(StringBuilderCache.release(sb));
        LJIILIIL();
    }

    @Override // X.C1HOS
    public final void LIZ(InterfaceC2182201ALv task) {
        Intrinsics.checkNotNullParameter(task, "task");
        if (this.LIZLLL != null) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("bindTask ");
        sb.append(task.hashCode());
        LJIILJJIL(StringBuilderCache.release(sb));
        this.LIZLLL = task;
        task.LIZLLL(this);
    }

    public final void LJIILJJIL(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZIZ);
        sb.append(' ');
        sb.append(this.LIZJ);
        sb.append(' ');
        sb.append(str);
        ALogger.d("GameStickerViewProxy", StringBuilderCache.release(sb));
    }

    @Override // X.C1HOS
    public final void LJ(C1HOZ layoutStrategy) {
        GameStickerInfo gameStickerInfoLIZLLL;
        C1HOW c1how;
        Intrinsics.checkNotNullParameter(layoutStrategy, "layoutStrategy");
        this.LJII = layoutStrategy;
        boolean z = false;
        this.LJIIIIZZ.LJII = false;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setLayoutStrategy ");
        sb.append(layoutStrategy);
        sb.append(" cur info != null ");
        C1HOW c1how2 = this.LJFF;
        if (c1how2 != null && c1how2.LIZLLL() != null) {
            z = true;
        }
        sb.append(z);
        LJIILJJIL(StringBuilderCache.release(sb));
        C1HOW c1how3 = this.LJFF;
        if (c1how3 != null && (gameStickerInfoLIZLLL = c1how3.LIZLLL()) != null && (c1how = this.LJFF) != null) {
            LJIILL(gameStickerInfoLIZLLL, c1how.LIZJ());
        }
    }

    @Override // X.InterfaceC2179801ACp
    public final void LIZLLL(final GameStickerInfo info) {
        C1HOW c1how;
        GameStickerInfo gameStickerInfoLIZLLL;
        C1HOW c1how2;
        GameStickerInfo gameStickerInfoLIZLLL2;
        Intrinsics.checkNotNullParameter(info, "info");
        GameStickerSetting gameStickerSetting = GameStickerSetting.LIZ;
        if (!GameStickerSetting.LIZIZ(info.getStickerType())) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onStickerUpdate not enable type ");
            sb.append(info.getStickerType());
            LJIILJJIL(StringBuilderCache.release(sb));
            return;
        }
        int i = C2179851ACu.LIZ[info.LIZJ.ordinal()];
        String str = null;
        C1HOW gameStickerWebComponentV2 = null;
        str = null;
        int i2 = 1;
        if (i != 1 && i != 2) {
            if (i == 3) {
                LJIILJJIL("onUpdate destroy operator");
                LJIILJJIL("destroyComponent");
                ViewGroup viewGroup = this.LJ;
                if (viewGroup != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup);
                }
                C1HOW c1how3 = this.LJFF;
                if (c1how3 != null) {
                    c1how3.unload();
                }
                this.LJFF = null;
                this.LJI = null;
                this.LJIIIIZZ.LJFF = false;
                C183O c183oLIZ = C915590ZpC.LIZ(this.LIZJ);
                if (c183oLIZ != null) {
                    c183oLIZ.th0(false);
                }
                LJIILL(info, 0);
                return;
            }
            return;
        }
        C1HOW c1how4 = this.LJFF;
        if (c1how4 == null) {
            if (info.LJ.length() == 0 || info.LJFF.length() == 0) {
                return;
            }
            LJIILJJIL("createComponent");
            final long jCurrentTimeMillis = System.currentTimeMillis();
            final Context context = this.LIZ;
            final String roomId = this.LIZIZ;
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(roomId, "roomId");
            int i3 = C2361141HOb.LIZ[GameStickerSetting.LIZLLL(info).ordinal()];
            if (i3 != 1) {
                if (i3 != 2) {
                    if (i3 != 3) {
                        if (i3 == 4) {
                            gameStickerWebComponentV2 = new GameStickerTemplate01ComponentV2(context, roomId);
                        }
                    } else {
                        gameStickerWebComponentV2 = new GameStickerLynxComponentV2(context, roomId);
                    }
                } else {
                    gameStickerWebComponentV2 = new C1HOW(context, roomId) { // from class: X.1HPg
                        public final Context LIZ;
                        public ComponentState LIZIZ;
                        public C2361471HPi LIZJ;
                        public GameStickerInfo LIZLLL;
                        public C2361571HPs LJ;
                        public int LJFF;

                        @Override // X.C1HOW
                        public final void LIZIZ(Function0<Unit> onVisible, Function0<Unit> onGone) {
                            Intrinsics.checkNotNullParameter(onVisible, "onVisible");
                            Intrinsics.checkNotNullParameter(onGone, "onGone");
                        }

                        @Override // X.C1HOW
                        public final int LIZJ() {
                            return this.LJFF;
                        }

                        @Override // X.C1HOW
                        public final GameStickerInfo LIZLLL() {
                            return this.LIZLLL;
                        }

                        @Override // X.C1HOW
                        public final ComponentMode mode() {
                            return ComponentMode.BATTLE;
                        }

                        @Override // X.C1HOW
                        public final ComponentState state() {
                            return this.LIZIZ;
                        }

                        @Override // X.C1HOW
                        public final void unload() {
                            this.LIZIZ = ComponentState.NONE;
                            C2361571HPs c2361571HPs = this.LJ;
                            if (c2361571HPs != null) {
                                Disposable disposable = c2361571HPs.LIZIZ;
                                if (disposable != null) {
                                    disposable.dispose();
                                }
                                c2361571HPs.LIZIZ = null;
                                Disposable disposable2 = c2361571HPs.LIZLLL;
                                if (disposable2 != null) {
                                    disposable2.dispose();
                                }
                                c2361571HPs.LIZLLL = null;
                                Disposable disposable3 = c2361571HPs.LIZJ;
                                if (disposable3 != null) {
                                    disposable3.dispose();
                                }
                                c2361571HPs.LIZJ = null;
                                C2361471HPi c2361471HPi = c2361571HPs.LIZ.LIZ;
                                C2361481HPj c2361481HPj = c2361471HPi.h;
                                Iterator<AbstractC2361501HPl> it = c2361481HPj.LIZJ.iterator();
                                Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                                while (it.hasNext()) {
                                    AbstractC2361501HPl next = it.next();
                                    Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                                    AbstractC2361501HPl abstractC2361501HPl = next;
                                    abstractC2361501HPl.LIZIZ = null;
                                    abstractC2361501HPl.LIZJ = null;
                                    abstractC2361501HPl.LIZ();
                                }
                                c2361481HPj.LIZJ.clear();
                                c2361471HPi.getRoleView().setRoleInfo(null);
                                c2361471HPi.getSecondRoleView().setRoleInfo(null);
                                c2361471HPi.getWinView().setLiveInfo(null);
                                c2361471HPi.getMoneyView().setMoneyCount(null);
                                c2361471HPi.getEquipView().setEquipState(null);
                            }
                            this.LIZJ = null;
                            this.LIZLLL = null;
                        }

                        @Override // X.C1HOW
                        public final void LIZ(int i4) {
                            C2361471HPi c2361471HPi = this.LIZJ;
                            if (c2361471HPi != null) {
                                c2361471HPi.LIZJ(i4);
                            }
                        }

                        public static GameBattleInfoStickerInfo LJI(GameStickerInfo gameStickerInfo) {
                            try {
                                StickerData stickerData = (StickerData) GsonHelper.get().fromJson(gameStickerInfo.LJ, StickerData.class);
                                if (stickerData != null) {
                                    GameBattleInfoStickerInfo sticker = stickerData.getSticker();
                                    if (sticker != null) {
                                        return sticker;
                                    }
                                    return null;
                                }
                                return null;
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.b.a.li.ch.gamestickerv2.componentv2.GameStickerBattleComponentV2", "pagastii", "java/lang/Exception", ProfileManager.VERSION);
                                return null;
                            }
                        }

                        {
                            Intrinsics.checkNotNullParameter(context, "context");
                            Intrinsics.checkNotNullParameter(roomId, "roomId");
                            this.LIZ = context;
                            this.LIZIZ = ComponentState.NONE;
                            this.LJFF = -1;
                        }

                        @Override // X.C1HOW
                        public final void LJ(GameStickerInfo info2, Function2<? super Integer, ? super String, Unit> onSuccess, Function2<? super Integer, ? super String, Unit> onFailure) {
                            Intrinsics.checkNotNullParameter(info2, "info");
                            Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
                            Intrinsics.checkNotNullParameter(onFailure, "onFailure");
                            GameBattleInfoStickerInfo gameBattleInfoStickerInfoLJI = LJI(info2);
                            if (gameBattleInfoStickerInfoLJI == null) {
                                return;
                            }
                            this.LIZLLL = info2;
                            RoleInfo roleInfo = gameBattleInfoStickerInfoLJI.getRoleInfo();
                            if (roleInfo != null && Intrinsics.areEqual(roleInfo.isLogin(), Boolean.TRUE)) {
                                this.LJFF = 0;
                                onSuccess.invoke(0, "");
                                C2361571HPs c2361571HPs = this.LJ;
                                if (c2361571HPs != null) {
                                    c2361571HPs.LIZJ(gameBattleInfoStickerInfoLJI);
                                    return;
                                }
                                return;
                            }
                            this.LJFF = 10001;
                            onSuccess.invoke(10001, "role is not login");
                        }

                        @Override // X.C1HOW
                        public final void LJFF(GameStickerInfo info2, Function3<? super View, ? super Integer, ? super String, Unit> onSuccess, Function2<? super Integer, ? super String, Unit> onFailure) {
                            Intrinsics.checkNotNullParameter(info2, "info");
                            Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
                            Intrinsics.checkNotNullParameter(onFailure, "onFailure");
                            GameBattleInfoStickerInfo gameBattleInfoStickerInfoLJI = LJI(info2);
                            if (gameBattleInfoStickerInfoLJI == null) {
                                this.LIZIZ = ComponentState.FAIL;
                                onFailure.invoke(-1000, "parse info is null");
                                return;
                            }
                            this.LIZLLL = info2;
                            C2361471HPi c2361471HPi = new C2361471HPi(this.LIZ);
                            this.LIZJ = c2361471HPi;
                            this.LJ = new C2361571HPs(c2361471HPi);
                            RoleInfo roleInfo = gameBattleInfoStickerInfoLJI.getRoleInfo();
                            if (roleInfo != null && Intrinsics.areEqual(roleInfo.isLogin(), Boolean.TRUE)) {
                                this.LIZIZ = ComponentState.SUCCESS;
                                this.LJFF = 0;
                                onSuccess.invoke(c2361471HPi, 0, "");
                                C2361571HPs c2361571HPs = this.LJ;
                                if (c2361571HPs != null) {
                                    c2361571HPs.LIZJ(gameBattleInfoStickerInfoLJI);
                                    return;
                                }
                                return;
                            }
                            this.LIZIZ = ComponentState.SUCCESS;
                            this.LJFF = 10001;
                            onSuccess.invoke(c2361471HPi, 10001, "role is not login");
                        }
                    };
                }
            } else {
                gameStickerWebComponentV2 = new GameStickerWebComponentV2(context, roomId);
            }
            this.LJFF = gameStickerWebComponentV2;
            if (gameStickerWebComponentV2 != null) {
                gameStickerWebComponentV2.LIZIZ(new ALambdaS882S0100000_51(this, 41), new ALambdaS882S0100000_51(this, 42));
            }
            C1HOW c1how5 = this.LJFF;
            if (c1how5 != null) {
                c1how5.LJFF(info, new Function3<View, Integer, String, Unit>() { // from class: com.bytedance.android.livesdk.chatroom.gamestickerv2.GameStickerContainerViewProxy$createComponent$3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(3);
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(View view, Integer num, String str2) {
                        View v = view;
                        int iIntValue = num.intValue();
                        String msg = str2;
                        Intrinsics.checkNotNullParameter(v, "v");
                        Intrinsics.checkNotNullParameter(msg, "msg");
                        C1HOU c1hou = this.this$0;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("createComponent load success code:");
                        sb2.append(iIntValue);
                        sb2.append(" msg:");
                        sb2.append(msg);
                        c1hou.LJIILJJIL(StringBuilderCache.release(sb2));
                        this.this$0.LJIILLIIL(info, iIntValue, msg, System.currentTimeMillis() - jCurrentTimeMillis);
                        C1HOU c1hou2 = this.this$0;
                        c1hou2.LJI = v;
                        c1hou2.LJIIJJI();
                        this.this$0.LJIILL(info, iIntValue);
                        return Unit.INSTANCE;
                    }
                }, new Function2<Integer, String, Unit>() { // from class: com.bytedance.android.livesdk.chatroom.gamestickerv2.GameStickerContainerViewProxy$createComponent$4
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Integer num, String str2) {
                        int iIntValue = num.intValue();
                        String msg = str2;
                        Intrinsics.checkNotNullParameter(msg, "msg");
                        this.this$0.LJIILLIIL(info, iIntValue, msg, System.currentTimeMillis() - jCurrentTimeMillis);
                        C1HOU c1hou = this.this$0;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("createComponent load fail code:");
                        sb2.append(iIntValue);
                        sb2.append(" msg:");
                        sb2.append(msg);
                        c1hou.LJIILJJIL(StringBuilderCache.release(sb2));
                        return Unit.INSTANCE;
                    }
                });
            }
            C1HOW c1how6 = this.LJFF;
            if (c1how6 == null) {
                return;
            }
            if (this.LJIIJ != GameStickerOrientation.LANDSCAPE) {
                i2 = 0;
            }
            c1how6.LIZ(i2);
            return;
        }
        if (c1how4.state() != ComponentState.SUCCESS || (c1how = this.LJFF) == null || (gameStickerInfoLIZLLL = c1how.LIZLLL()) == null || info.getStickerType() != gameStickerInfoLIZLLL.getStickerType() || info.LJ.length() == 0 || info.LJFF.length() == 0) {
            return;
        }
        String str2 = info.LJFF;
        C1HOW c1how7 = this.LJFF;
        if (c1how7 != null && (gameStickerInfoLIZLLL2 = c1how7.LIZLLL()) != null) {
            str = gameStickerInfoLIZLLL2.LJFF;
        }
        if ((Intrinsics.areEqual(str2, str) && info.LJFF.length() > 0) || (c1how2 = this.LJFF) == null) {
            return;
        }
        c1how2.LJ(info, new ALambdaS616S0200000_40(this, info, 0), new ALambdaS977S0100000_40(this, 0));
    }

    @Override // X.C1HOS
    public final void LIZIZ(int i, int i2) {
        C1HOX c1hox = this.LJIIIIZZ;
        c1hox.LIZ = i;
        c1hox.LIZIZ = i2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setMargin top:");
        sb.append(i);
        sb.append(" left:");
        sb.append(i2);
        LJIILJJIL(StringBuilderCache.release(sb));
        LJIILIIL();
    }

    @Override // X.InterfaceC2179801ACp
    public final void LIZJ(Set<Integer> ver, Set<String> displayIds) {
        GameStickerInfo gameStickerInfoLIZLLL;
        C1HOW c1how;
        Intrinsics.checkNotNullParameter(ver, "ver");
        Intrinsics.checkNotNullParameter(displayIds, "displayIds");
        this.LJIILL = ver;
        this.LJIILLIIL = displayIds;
        C1HOW c1how2 = this.LJFF;
        if (c1how2 != null && (gameStickerInfoLIZLLL = c1how2.LIZLLL()) != null && (c1how = this.LJFF) != null) {
            LJIILL(gameStickerInfoLIZLLL, c1how.LIZJ());
        }
    }

    @Override // X.C1HOS
    public final void setSize(int i, int i2) {
        C1HOX c1hox = this.LJIIIIZZ;
        c1hox.LIZLLL = i;
        c1hox.LIZJ = i2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setSize width:");
        sb.append(i);
        sb.append(" height:");
        sb.append(i2);
        LJIILJJIL(StringBuilderCache.release(sb));
        LJIILIIL();
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:53:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIILL(com.bytedance.android.livesdkapi.depend.model.live.gamesticker.GameStickerInfo r8, int r9) {
        /*
            r7 = this;
            java.util.Set<java.lang.String> r1 = r7.LJIILLIIL
            java.lang.String r0 = "live_2101"
            boolean r0 = r1.contains(r0)
            r6 = 0
            if (r0 != 0) goto L74
            java.util.Set<java.lang.String> r1 = r7.LJIILLIIL
            java.lang.String r0 = "live_2201"
            boolean r0 = r1.contains(r0)
            if (r0 != 0) goto L74
            r5 = 0
        L16:
            java.util.Set<java.lang.Integer> r0 = r7.LJIILL
            java.util.Iterator r3 = r0.iterator()
        L1c:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L36
            java.lang.Object r2 = r3.next()
            r0 = r2
            java.lang.Number r0 = (java.lang.Number) r0
            int r1 = r0.intValue()
            r0 = 2
            if (r1 == r0) goto L33
            r0 = 6
            if (r1 != r0) goto L1c
        L33:
            if (r2 == 0) goto L36
            r6 = 1
        L36:
            com.bytedance.android.livesdk.chatroom.gamestickerv2.GameStickerSetting r0 = com.bytedance.android.livesdk.chatroom.gamestickerv2.GameStickerSetting.LIZ
            java.lang.String r1 = "pad_link_screen_landscape"
            kotlin.Lazy r2 = com.bytedance.android.livesdk.chatroom.gamestickerv2.GameStickerSetting.LJFF
            java.lang.Object r0 = r2.getValue()
            java.util.List r0 = (java.util.List) r0
            boolean r4 = r0.contains(r1)
            java.lang.String r1 = "fold_link_screen_full_type"
            java.lang.Object r0 = r2.getValue()
            java.util.List r0 = (java.util.List) r0
            boolean r3 = r0.contains(r1)
            int r2 = r8.getStickerType()
            r0 = 3
            r1 = 90001(0x15f91, float:1.26118E-40)
            if (r2 != r0) goto L76
            kotlin.Lazy r0 = com.bytedance.android.livesdk.chatroom.gamestickerv2.GameStickerSetting.LIZJ
            java.lang.Object r0 = r0.getValue()
            com.bytedance.android.livesdkapi.model.com.bytedance.android.livesdk.config.GameStickerSetting r0 = (com.bytedance.android.livesdkapi.model.com.bytedance.android.livesdk.config.GameStickerSetting) r0
            boolean r0 = r0.getEnablePk()
            if (r0 != 0) goto L76
            if (r6 == 0) goto L76
            X.1HOZ r0 = r7.LJII
            if (r0 == 0) goto L73
            r0.LIZ(r8, r1)
        L73:
            return
        L74:
            r5 = 1
            goto L16
        L76:
            boolean r0 = com.bytedance.android.live.core.utils.screen.FoldScreenUtils.LJFF()
            if (r0 == 0) goto L88
            if (r5 == 0) goto L88
            if (r3 != 0) goto L88
            X.1HOZ r0 = r7.LJII
            if (r0 == 0) goto L87
            r0.LIZ(r8, r1)
        L87:
            return
        L88:
            boolean r0 = com.bytedance.android.livesdk.padutils.PadConfigUtils.LIZ()
            if (r0 == 0) goto L9a
            if (r5 == 0) goto L9a
            if (r4 != 0) goto L9a
            X.1HOZ r0 = r7.LJII
            if (r0 == 0) goto L99
            r0.LIZ(r8, r1)
        L99:
            return
        L9a:
            X.1HOZ r0 = r7.LJII
            if (r0 == 0) goto La1
            r0.LIZ(r8, r9)
        La1:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1HOU.LJIILL(com.bytedance.android.livesdkapi.depend.model.live.gamesticker.GameStickerInfo, int):void");
    }

    public final void LJIIZILJ(int i, int i2) {
        C1HOW c1how;
        GameStickerInfo gameStickerInfoLIZLLL;
        Long lValueOf;
        boolean z;
        boolean z2;
        ComponentMode componentModeMode;
        C1HOW c1how2;
        String gameId;
        String gameName;
        String currentUserIdStr;
        InterfaceC1485280oe3 interfaceC1485280oe3User;
        List<IToolbarComponentData> toolbarDataList;
        Object next;
        JsonObject asJsonObject;
        JsonElement jsonElement;
        String currentUserIdStr2;
        Object next2;
        String gameName2;
        InterfaceC1485280oe3 interfaceC1485280oe3User2;
        if (i != 0 && i2 == 0 && (c1how = this.LJFF) != null && (gameStickerInfoLIZLLL = c1how.LIZLLL()) != null) {
            Room room = this.LJIIIZ;
            GameStickerScene scene = this.LIZJ;
            GameStickerOrientation gameStickerOrientation = this.LJIIJ;
            Intrinsics.checkNotNullParameter(scene, "scene");
            if (room != null && gameStickerOrientation != null) {
                GameStickerSetting gameStickerSetting = GameStickerSetting.LIZ;
                int i3 = C2179281AAp.LIZ[((LogEvent) GameStickerSetting.LJ(gameStickerInfoLIZLLL, AFLambdaS411S0000000_51.get$arr$(14), AFLambdaS405S0000000_46.get$arr$(3), LogEvent.UNKNOWN)).ordinal()];
                String str = "window_play";
                if (i3 != 1) {
                    if (i3 == 2) {
                        if (scene != GameStickerScene.PREVIEW) {
                            if (gameStickerOrientation == GameStickerOrientation.VERTICAL) {
                                str = "vertical_live_play";
                            } else {
                                str = "landscape_live_play";
                            }
                        }
                        HashMap map = new HashMap();
                        map.put("room_id", room.getIdStr());
                        map.put("anchor_id", room.getAnchorId());
                        IUserService iUserService = (IUserService) ServiceManager.getService(IUserService.class);
                        if (iUserService == null || (interfaceC1485280oe3User2 = iUserService.user()) == null || (currentUserIdStr2 = interfaceC1485280oe3User2.getCurrentUserIdStr()) == null) {
                            currentUserIdStr2 = "";
                        }
                        map.put("user_id", currentUserIdStr2);
                        String gameId2 = gameStickerInfoLIZLLL.getStickerGameId();
                        Intrinsics.checkNotNullParameter(gameId2, "gameId");
                        List list = (List) GameStickerSetting.LIZLLL.getValue();
                        if (list != null) {
                            Iterator it = list.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    next2 = it.next();
                                    if (Intrinsics.areEqual(((GameSticker) next2).getGameId(), gameId2)) {
                                        break;
                                    }
                                } else {
                                    next2 = null;
                                    break;
                                }
                            }
                            GameSticker gameSticker = (GameSticker) next2;
                            if (gameSticker != null && (gameName2 = gameSticker.getGameName()) != null) {
                                gameId2 = gameName2;
                            }
                        }
                        map.put("game_type", gameId2);
                        map.put("watch_status", str);
                        map.put("is_game_live", String.valueOf(room.isGameRoom()));
                        map.put("game_tag_id", room.getGameTagId().toString());
                        map.put("sticker_game_id", gameStickerInfoLIZLLL.getStickerGameId());
                        C2359291HGy.LIZLLL().sendLog("livesdk_game_record_show", map, Room.class);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(room.getIdStr());
                        sb.append(" livesdk_game_record_show:");
                        sb.append(map);
                        ALogger.d("GameStickerTeaLoggerV2", StringBuilderCache.release(sb));
                    }
                } else {
                    GameCPData gameCPData = room.gameCPData;
                    if (gameCPData == null || (gameId = gameCPData.getGameId()) == null) {
                        gameId = "";
                    }
                    GameCPData gameCPData2 = room.gameCPData;
                    if (gameCPData2 == null || (gameName = gameCPData2.getGameName()) == null) {
                        gameName = "";
                    }
                    LiveToolbarData liveToolbarData = room.toolbarData;
                    if (liveToolbarData != null && (toolbarDataList = liveToolbarData.getToolbarDataList()) != null) {
                        Iterator<T> it2 = toolbarDataList.iterator();
                        while (true) {
                            if (it2.hasNext()) {
                                next = it2.next();
                                if (((IToolbarComponentData) next).getId() == 5) {
                                    break;
                                }
                            } else {
                                next = null;
                                break;
                            }
                        }
                        IToolbarComponentData iToolbarComponentData = (IToolbarComponentData) next;
                        if (iToolbarComponentData != null) {
                            try {
                                JsonElement jsonElement2 = C0E5W.LIZLLL.parse(iToolbarComponentData.getExtraData());
                                if (jsonElement2 != null) {
                                    asJsonObject = jsonElement2.getAsJsonObject();
                                } else {
                                    asJsonObject = null;
                                }
                                Gson gson = GsonHelper.get();
                                if (asJsonObject != null) {
                                    jsonElement = asJsonObject.get("game_info");
                                } else {
                                    jsonElement = null;
                                }
                                ArrayList arrayList = (ArrayList) GsonHelper.get().fromJson(gson.toJson(jsonElement), new TypeToken<ArrayList<C2441809an>>() { // from class: X.0aCF
                                }.getType());
                                if (arrayList != null && arrayList.size() > 0) {
                                    gameId = ((C2441809an) arrayList.get(0)).a;
                                    if (gameId == null) {
                                        gameId = "";
                                    }
                                    gameName = ((C2441809an) arrayList.get(0)).h;
                                    if (gameName == null) {
                                        gameName = "";
                                    }
                                }
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.b.a.li.ch.gamestickerv2.GameStickerTeaLoggerV2", "gsimpro6lifex", "java/lang/Throwable", ProfileManager.VERSION);
                            }
                        }
                    }
                    HashMap map2 = new HashMap();
                    if (scene != GameStickerScene.PREVIEW) {
                        if (gameStickerOrientation == GameStickerOrientation.VERTICAL) {
                            str = "vertical_live_play";
                        } else {
                            str = "landscape_live_play";
                        }
                    }
                    map2.put("watch_status", str);
                    map2.put("room_id", room.getIdStr());
                    map2.put("anchor_id", room.getAnchorId());
                    map2.put("promote_game_id", gameId);
                    map2.put("promote_game_name", gameName);
                    map2.put("os_name", "android");
                    IUserService iUserService2 = (IUserService) ServiceManager.getService(IUserService.class);
                    if (iUserService2 == null || (interfaceC1485280oe3User = iUserService2.user()) == null || (currentUserIdStr = interfaceC1485280oe3User.getCurrentUserIdStr()) == null) {
                        currentUserIdStr = "";
                    }
                    map2.put("user_id", currentUserIdStr);
                    map2.put("sticker_game_id", gameStickerInfoLIZLLL.getStickerGameId());
                    C2359291HGy.LIZLLL().sendLog("livesdk_cg_interaction_show", map2, Room.class);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(room.getIdStr());
                    sb2.append(" livesdk_cg_interaction_show:");
                    sb2.append(map2);
                    ALogger.d("GameStickerTeaLoggerV2", StringBuilderCache.release(sb2));
                }
            } else {
                StringBuilder sb3 = StringBuilderCache.get();
                if (room != null) {
                    lValueOf = Long.valueOf(room.getId());
                } else {
                    lValueOf = null;
                }
                sb3.append(lValueOf);
                sb3.append(" logShow room:");
                if (room == null) {
                    z = true;
                } else {
                    z = false;
                }
                sb3.append(z);
                sb3.append(" info:");
                sb3.append(false);
                sb3.append(" orientation:");
                if (gameStickerOrientation == null) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                sb3.append(z2);
                ALogger.d("GameStickerTeaLoggerV2", StringBuilderCache.release(sb3));
            }
            C1HOW c1how3 = this.LJFF;
            if (c1how3 != null && (componentModeMode = c1how3.mode()) != null && !this.LJIILJJIL && this.LJIIJJI != -1 && (c1how2 = this.LJFF) != null && c1how2.LIZLLL() != null) {
                this.LJIILJJIL = true;
                long jCurrentTimeMillis = System.currentTimeMillis() - this.LJIIJJI;
                GameStickerScene scene2 = this.LIZJ;
                String source = this.LJIIL;
                boolean z3 = this.LJIILIIL;
                String roomId = this.LIZIZ;
                Intrinsics.checkNotNullParameter(scene2, "scene");
                Intrinsics.checkNotNullParameter(source, "source");
                Intrinsics.checkNotNullParameter(roomId, "roomId");
                HashMap map3 = new HashMap();
                map3.put("sticker_game_id", gameStickerInfoLIZLLL.getStickerGameId());
                map3.put("sticker_game_type", String.valueOf(gameStickerInfoLIZLLL.getStickerType()));
                GameStickerSetting gameStickerSetting2 = GameStickerSetting.LIZ;
                map3.put("align_mode", GameStickerSetting.LIZJ(gameStickerInfoLIZLLL).toString());
                map3.put("room_id", roomId);
                map3.put("source", source);
                map3.put("component_type", componentModeMode.getValue());
                map3.put(Scene.SCENE_SERVICE, scene2.toString());
                map3.put("duration", String.valueOf(jCurrentTimeMillis));
                map3.put("event", "game_sticker_show_duration");
                map3.put("room_has_type", String.valueOf(z3));
                C2359291HGy.LIZLLL().sendLog("livesdk_game_sticker_monitor", map3, Room.class);
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append(roomId);
                sb4.append(" game_sticker_show_duration:");
                sb4.append(map3);
                ALogger.d("GameStickerTeaLoggerV2", StringBuilderCache.release(sb4));
            }
        }
    }

    public C1HOU(Context context, String roomId, GameStickerScene scene) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.LIZ = context;
        this.LIZIZ = roomId;
        this.LIZJ = scene;
        this.LJIIIIZZ = new C1HOX();
        this.LJIIJJI = -1L;
        this.LJIIL = "";
        this.LJIILL = SetsKt__SetsKt.emptySet();
        this.LJIILLIIL = SetsKt__SetsKt.emptySet();
    }

    @Override // X.C1HOS
    public final void LJII(String source, Room room, GameStickerOrientation orientation, long j) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(orientation, "orientation");
        this.LJIIL = source;
        this.LJIIIZ = room;
        this.LJIIJ = orientation;
        this.LJIIJJI = j;
    }

    @Override // X.C1HOS
    public final void LJIIJ(float f, float f2, float f3, float f4) {
        ViewGroup viewGroup = this.LJ;
        if (viewGroup != null) {
            viewGroup.setTranslationX(f);
        }
        ViewGroup viewGroup2 = this.LJ;
        if (viewGroup2 != null) {
            viewGroup2.setTranslationY(f2);
        }
        ViewGroup viewGroup3 = this.LJ;
        if (viewGroup3 != null) {
            viewGroup3.setScaleX(f3);
        }
        ViewGroup viewGroup4 = this.LJ;
        if (viewGroup4 != null) {
            viewGroup4.setScaleY(f4);
        }
    }

    public final void LJIILLIIL(GameStickerInfo gameStickerInfo, int i, String msg, long j) {
        ComponentMode componentModeMode;
        GameStickerScene scene = this.LIZJ;
        C1HOW c1how = this.LJFF;
        if (c1how != null) {
            componentModeMode = c1how.mode();
        } else {
            componentModeMode = null;
        }
        String roomId = this.LIZIZ;
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (gameStickerInfo != null && componentModeMode != null) {
            HashMap map = new HashMap();
            map.put("sticker_game_id", gameStickerInfo.getStickerGameId());
            map.put("sticker_game_type", String.valueOf(gameStickerInfo.getStickerType()));
            map.put("room_id", roomId);
            map.put("component_type", componentModeMode.getValue());
            map.put(Scene.SCENE_SERVICE, scene.toString());
            map.put("code", String.valueOf(i));
            map.put("msg", msg);
            map.put("duration", String.valueOf(j));
            map.put("event", "game_sticker_container_load");
            C2359291HGy.LIZLLL().sendLog("livesdk_game_sticker_monitor", map, Room.class);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(roomId);
            sb.append(" game_sticker_container_load:");
            sb.append(map);
            ALogger.d("GameStickerTeaLoggerV2", StringBuilderCache.release(sb));
        }
    }
}
