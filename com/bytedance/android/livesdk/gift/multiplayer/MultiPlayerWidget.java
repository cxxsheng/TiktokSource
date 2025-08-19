package com.bytedance.android.livesdk.gift.multiplayer;

import X.C1132004Od;
import X.C1486800ogV;
import X.C1580330r7M;
import X.C15979067i;
import X.C1634230sWI;
import X.C1638910sdq;
import X.C1638920sdr;
import X.C1638940sdt;
import X.C1639560set;
import X.C1639650sf2;
import X.C1639670sf4;
import X.C1640010sfc;
import X.C1640070sfi;
import X.C1640170sfs;
import X.C1640740sgn;
import X.C1640800sgt;
import X.C1641980sin;
import X.C1644670sn8;
import X.C21198317qk;
import X.C21223317um;
import X.C2354301Gz3;
import X.C658270Pl8;
import X.InterfaceC15980067j;
import X.InterfaceC1606650rno;
import X.InterfaceC1616790s4A;
import X.InterfaceC1638250scm;
import X.InterfaceC1638510sdC;
import X.InterfaceC1638630sdO;
import X.InterfaceC1639770sfE;
import X.InterfaceC1640440sgJ;
import X.InterfaceC1640900sh3;
import X.InterfaceC1642330sjM;
import X.InterfaceC2354451GzI;
import X.InterfaceC918970Zue;
import Y.AConsumerS119S0100000_32;
import android.content.Context;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.resources.IAssetsModel;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.livesdk.gift.effect.model.EffectMessage;
import com.bytedance.android.livesdk.gift.model.IGift;
import com.bytedance.android.livesdk.gift.multiplayer.MultiPlayerWidget;
import com.bytedance.android.livesdk.gift.platform.business.config.GiftConfigKey;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.GiftSwitchImageView;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.NewGiftSwitchImageView;
import com.bytedance.android.livesdk.gift.platform.business.effect.utils.VideoGiftLinkMonitor;
import com.bytedance.android.livesdk.gift.platform.business.effect.widget.VideoGiftWidgetV2;
import com.bytedance.android.livesdk.gift.platform.business.normal.model.NormalGiftMessage;
import com.bytedance.android.livesdk.gift.platform.business.tray2.manager.dispatcher.GiftMsgConsumeDispatcher;
import com.bytedance.android.livesdk.gift.platform.core.GiftContext;
import com.bytedance.android.livesdk.gift.platform.core.manager.GiftEffectManager;
import com.bytedance.android.livesdk.gift.platform.core.manager.GiftManagerKt;
import com.bytedance.android.livesdk.gift.platform.core.scope.service.AssetsService;
import com.bytedance.android.livesdk.gift.platform.core.utils.GiftUtilsKt;
import com.bytedance.android.livesdk.message.model.IAssetEffectUtilMessage;
import com.bytedance.android.livesdk.message.model.IAssetMessage;
import com.bytedance.android.livesdk.message.model.IGiftMessage;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.android.livesdk.user.LiveEmptyObserver;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.ies.sdk.widgets.Widget;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonSyntaxException;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.live.alphaplayer.model.DataSource;
import io.reactivex.Observable;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.PublishSubject;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.ALambdaS505S0200000_32;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;

/* loaded from: classes27.dex */
public final class MultiPlayerWidget extends LiveRecyclableWidget implements InterfaceC1638510sdC, Observer<KVData>, InterfaceC1639770sfE<NormalGiftMessage> {
    public FrameLayout a;
    public FrameLayout b;
    public NewGiftSwitchImageView c;
    public GiftSwitchImageView d;
    public IRoom e;
    public boolean f;
    public AssetsService g;
    public boolean h;
    public EffectMessage i;
    public long j;
    public C2354301Gz3 l;

    /* renamed from: m, reason: collision with root package name */
    public Disposable f6462m;
    public C1640010sfc n;
    public final ArrayList<EffectMessage> k = new ArrayList<>();
    public final C1639560set o = new InterfaceC1606650rno() { // from class: X.0set
        @Override // X.InterfaceC1606650rno
        public final void LIZ(int i, int i2) {
        }

        @Override // X.InterfaceC1606650rno
        public final /* synthetic */ void LIZIZ(Map map) {
        }

        @Override // X.InterfaceC1606650rno
        public final /* synthetic */ void onFirstFrame() {
        }

        @Override // X.InterfaceC1606650rno
        public final void onStop() {
            InterfaceC1162704Zy<C1640330sg8> interfaceC1162704ZyCl1;
            DataCenter dataCenter = this.LIZ.dataCenter;
            if (dataCenter != null) {
                dataCenter.lambda$put$1("cmd_video_gift_start", Boolean.FALSE);
            }
            this.LIZ.h = false;
            LIZLLL(false, true);
            GiftContext giftContextLIZIZ = C1644670sn8.LIZIZ();
            if (giftContextLIZIZ != null && (interfaceC1162704ZyCl1 = giftContextLIZIZ.cl1()) != null) {
                interfaceC1162704ZyCl1.setValue(null);
            }
            ((InterfaceC1640900sh3) C658270Pl8.LIZ(InterfaceC1640900sh3.class)).onModuleStop("gift_mp4");
            C1132004Od c1132004Od = C1132004Od.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ShowVideoGift-");
            sb.append(this.LIZ.Kg());
            StringBuilderCache.release(sb);
            c1132004Od.getClass();
        }

        @Override // X.InterfaceC1606650rno
        public final void onEnd() {
            String str;
            C2354301Gz3 c2354301Gz3;
            InterfaceC1162704Zy<C1640330sg8> interfaceC1162704ZyCl1;
            DataCenter dataCenter = this.LIZ.dataCenter;
            if (dataCenter != null) {
                dataCenter.lambda$put$1("cmd_video_gift_start", Boolean.FALSE);
            }
            this.LIZ.h = false;
            LIZLLL(false, true);
            GiftContext giftContextLIZIZ = C1644670sn8.LIZIZ();
            if (giftContextLIZIZ != null && (interfaceC1162704ZyCl1 = giftContextLIZIZ.cl1()) != null) {
                interfaceC1162704ZyCl1.setValue(null);
            }
            ((InterfaceC1640900sh3) C658270Pl8.LIZ(InterfaceC1640900sh3.class)).onModuleStop("gift_mp4");
            this.LIZ.vh(true);
            MultiPlayerWidget multiPlayerWidget = this.LIZ;
            FrameLayout frameLayout = multiPlayerWidget.a;
            FrameLayout frameLayout2 = multiPlayerWidget.b;
            if (frameLayout != null && frameLayout2 != null && (c2354301Gz3 = multiPlayerWidget.l) != null) {
                c2354301Gz3.LIZIZ(frameLayout, frameLayout2);
            }
            NewGiftSwitchImageView newGiftSwitchImageView = this.LIZ.c;
            if (newGiftSwitchImageView != null) {
                newGiftSwitchImageView.setVisibility(8);
            }
            this.LIZ.Jg();
            MultiPlayerWidget multiPlayerWidget2 = this.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ShowVideoGift-");
            this.LIZ.getClass();
            sb.append("unknown");
            StringBuilderCache.release(sb);
            EffectMessage effectMessage = this.LIZ.i;
            if (effectMessage == null || (str = effectMessage.n) == null) {
                str = "";
            }
            multiPlayerWidget2.uh(str);
        }

        @Override // X.InterfaceC1606650rno
        public final void onStart() {
            DataCenter dataCenter;
            Disposable disposable;
            int diamondCount;
            InterfaceC1162704Zy<C1640330sg8> interfaceC1162704ZyCl1;
            MultiPlayerWidget multiPlayerWidget = this.LIZ;
            if (multiPlayerWidget.a != null && multiPlayerWidget.b != null && (dataCenter = multiPlayerWidget.dataCenter) != null) {
                dataCenter.lambda$put$1("cmd_video_gift_start", Boolean.TRUE);
                HashMap map = new HashMap();
                EffectMessage effectMessage = this.LIZ.i;
                if (effectMessage != null) {
                    map.put("id", String.valueOf(effectMessage.l));
                    IGift iGiftLJIIIIZZ = GiftManagerKt.LJIIIIZZ(effectMessage.l, null);
                    if (iGiftLJIIIIZZ != null) {
                        diamondCount = iGiftLJIIIIZZ.getDiamondCount();
                    } else {
                        diamondCount = 0;
                    }
                    map.put("price", String.valueOf(diamondCount));
                    GiftContext giftContextLIZIZ = C1644670sn8.LIZIZ();
                    if (giftContextLIZIZ != null && (interfaceC1162704ZyCl1 = giftContextLIZIZ.cl1()) != null) {
                        interfaceC1162704ZyCl1.setValue(new C1640330sg8("gift_mp4", iGiftLJIIIIZZ));
                    }
                }
                MultiPlayerWidget multiPlayerWidget2 = this.LIZ;
                if (multiPlayerWidget2.n != null) {
                    C1640010sfc.LIZ(multiPlayerWidget2.i);
                }
                MultiPlayerWidget multiPlayerWidget3 = this.LIZ;
                multiPlayerWidget3.getClass();
                if (C1646440spz.LJIIIZ().LIZJ()) {
                    NewGiftSwitchImageView newGiftSwitchImageView = multiPlayerWidget3.c;
                    if (newGiftSwitchImageView != null) {
                        newGiftSwitchImageView.setVisibility(0);
                    }
                } else {
                    GiftSwitchImageView giftSwitchImageView = multiPlayerWidget3.d;
                    if (giftSwitchImageView != null && !giftSwitchImageView.k && (disposable = multiPlayerWidget3.f6462m) != null) {
                        disposable.dispose();
                    }
                    Observable<Long> observableTimer = Observable.timer(300L, TimeUnit.MILLISECONDS);
                    C1637570sbg c1637570sbg = RxUtil.LIZ;
                    multiPlayerWidget3.f6462m = observableTimer.compose(new C945080aal()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(multiPlayerWidget3, 289), 186), new AConsumerS119S0100000_32((Function1) AFLambdaS383S0000000_25.get$arr$(120), 186));
                }
                ((InterfaceC1640900sh3) C658270Pl8.LIZ(InterfaceC1640900sh3.class)).onModuleStart("gift_mp4", map);
                LIZLLL(true, false);
                ((InterfaceC1640900sh3) C658270Pl8.LIZ(InterfaceC1640900sh3.class)).monitorPerformance("show_video_gift");
                C1132004Od c1132004Od = C1132004Od.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("ShowVideoGift-");
                this.LIZ.getClass();
                sb.append("unknown");
                StringBuilderCache.release(sb);
                this.LIZ.getLifecycle();
                this.LIZ.getContext();
                c1132004Od.getClass();
                return;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("PlayerAction onStart err: foregroundVideoView ");
            sb2.append(this.LIZ.a);
            sb2.append(" backgroundVideoView : ");
            sb2.append(this.LIZ.b);
            sb2.append(" dataCenter : ");
            sb2.append(this.LIZ.dataCenter);
            C1638910sdq.LIZIZ("MultiPlayerWidget", StringBuilderCache.release(sb2));
        }

        public final void LIZLLL(boolean z, boolean z2) {
            String idString;
            IBaseUser iBaseUser;
            EffectMessage effectMessage = this.LIZ.i;
            if (effectMessage != null && (iBaseUser = effectMessage.i) != null) {
                idString = iBaseUser.getIdString();
            } else {
                idString = null;
            }
            if (Intrinsics.areEqual(idString, ((InterfaceC1486810ogW) C1486800ogV.LIZ(InterfaceC1486810ogW.class)).getCurrentUser().getIdString())) {
                ((InterfaceC1639870sfO) C658270Pl8.LIZ(InterfaceC1639870sfO.class)).AK0(z, z2, this.LIZ.i);
            }
        }

        @Override // X.InterfaceC1606650rno
        public final void LIZJ(float f, float f2, float f3, float f4) {
            String str;
            C1639620sez c1639620sez;
            int width;
            float fLJIIIIZZ;
            float fLJIIIIZZ2;
            float x;
            int width2;
            int width3;
            MultiPlayerWidget multiPlayerWidget = this.LIZ;
            EffectMessage effectMessage = multiPlayerWidget.i;
            if (effectMessage != null) {
                str = effectMessage.d;
            } else {
                str = null;
            }
            C2354491GzM c2354491GzMLIZ = C1640020sfd.LIZ(str);
            if (c2354491GzMLIZ != null && (c1639620sez = c2354491GzMLIZ.LJIILIIL) != null) {
                long j = 0;
                int height = 0;
                if (C1646440spz.LJIIIZ().LIZJ()) {
                    EffectMessage effectMessage2 = multiPlayerWidget.i;
                    if (effectMessage2 != null) {
                        j = effectMessage2.l;
                    }
                    String closeUrl = c1639620sez.LIZIZ;
                    Intrinsics.checkNotNullExpressionValue(closeUrl, "closeUrl");
                    if (closeUrl.length() > 0) {
                        String openUrl = c1639620sez.LIZ;
                        Intrinsics.checkNotNullExpressionValue(openUrl, "openUrl");
                        if (openUrl.length() > 0) {
                            int i = c1639620sez.LJ;
                            if (i != 0) {
                                fLJIIIIZZ = (i / 10000.0f) * f;
                            } else {
                                fLJIIIIZZ = C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070bc1);
                            }
                            int i2 = c1639620sez.LJFF;
                            if (i2 != 0) {
                                fLJIIIIZZ2 = (i2 / 10000.0f) * f2;
                            } else {
                                fLJIIIIZZ2 = C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070bc1);
                            }
                            if (c1639620sez.LIZJ == 0 && c1639620sez.LIZLLL == 0) {
                                if (!PadConfigUtils.LIZJ()) {
                                    NewGiftSwitchImageView newGiftSwitchImageView = multiPlayerWidget.c;
                                    if (newGiftSwitchImageView != null) {
                                        FrameLayout frameLayout = multiPlayerWidget.a;
                                        if (frameLayout != null) {
                                            width3 = frameLayout.getWidth();
                                        } else {
                                            width3 = 0;
                                        }
                                        newGiftSwitchImageView.setX((width3 - C1621630sBy.LIZJ(12.0f)) - fLJIIIIZZ);
                                    }
                                } else {
                                    NewGiftSwitchImageView newGiftSwitchImageView2 = multiPlayerWidget.c;
                                    if (newGiftSwitchImageView2 != null) {
                                        FrameLayout frameLayout2 = multiPlayerWidget.a;
                                        if (frameLayout2 != null) {
                                            width2 = frameLayout2.getWidth();
                                        } else {
                                            width2 = 0;
                                        }
                                        newGiftSwitchImageView2.setX((width2 - C1621630sBy.LIZJ(20.0f)) - fLJIIIIZZ);
                                    }
                                }
                                NewGiftSwitchImageView newGiftSwitchImageView3 = multiPlayerWidget.c;
                                if (newGiftSwitchImageView3 != null) {
                                    FrameLayout frameLayout3 = multiPlayerWidget.a;
                                    if (frameLayout3 != null) {
                                        height = frameLayout3.getHeight();
                                    }
                                    newGiftSwitchImageView3.setY((height - C1621630sBy.LIZJ(136.0f)) - fLJIIIIZZ2);
                                }
                            } else {
                                NewGiftSwitchImageView newGiftSwitchImageView4 = multiPlayerWidget.c;
                                float y = 0.0f;
                                if (newGiftSwitchImageView4 != null) {
                                    FrameLayout frameLayout4 = multiPlayerWidget.a;
                                    if (frameLayout4 != null) {
                                        x = frameLayout4.getX();
                                    } else {
                                        x = 0.0f;
                                    }
                                    newGiftSwitchImageView4.setX((x - multiPlayerWidget.containerView.getX()) + ((c1639620sez.LIZJ / 10000.0f) * f));
                                }
                                NewGiftSwitchImageView newGiftSwitchImageView5 = multiPlayerWidget.c;
                                if (newGiftSwitchImageView5 != null) {
                                    FrameLayout frameLayout5 = multiPlayerWidget.a;
                                    if (frameLayout5 != null) {
                                        y = frameLayout5.getY();
                                    }
                                    newGiftSwitchImageView5.setY((y - multiPlayerWidget.containerView.getY()) + ((c1639620sez.LIZLLL / 10000.0f) * f2));
                                }
                            }
                            NewGiftSwitchImageView newGiftSwitchImageView6 = multiPlayerWidget.c;
                            if (newGiftSwitchImageView6 != null) {
                                newGiftSwitchImageView6.H1((int) fLJIIIIZZ, j, false, (int) fLJIIIIZZ2, c1639620sez.LIZ, c1639620sez.LIZIZ);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    return;
                }
                FrameLayout frameLayout6 = multiPlayerWidget.a;
                if (frameLayout6 != null) {
                    width = frameLayout6.getWidth();
                } else {
                    width = 0;
                }
                FrameLayout frameLayout7 = multiPlayerWidget.a;
                if (frameLayout7 != null) {
                    height = frameLayout7.getHeight();
                }
                int iLIZIZ = C1640020sfd.LIZIZ(str);
                if (!TextUtils.isEmpty(c1639620sez.LIZIZ) && iLIZIZ != 0) {
                    if (c1639620sez.LIZJ == 0 && c1639620sez.LIZLLL == 0) {
                        if (!PadConfigUtils.LIZJ()) {
                            if (!C1639310seU.LIZ(iLIZIZ)) {
                                GiftSwitchImageView giftSwitchImageView = multiPlayerWidget.d;
                                if (giftSwitchImageView != null) {
                                    giftSwitchImageView.setX((width - C1621630sBy.LIZJ(12.0f)) - C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070bc2));
                                }
                            } else {
                                GiftSwitchImageView giftSwitchImageView2 = multiPlayerWidget.d;
                                if (giftSwitchImageView2 != null) {
                                    giftSwitchImageView2.setX((width - C1621630sBy.LIZJ(12.0f)) - C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070bc1));
                                }
                            }
                        } else if (!C1639310seU.LIZ(iLIZIZ)) {
                            GiftSwitchImageView giftSwitchImageView3 = multiPlayerWidget.d;
                            if (giftSwitchImageView3 != null) {
                                giftSwitchImageView3.setX((width - C1621630sBy.LIZJ(20.0f)) - C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070bc2));
                            }
                        } else {
                            GiftSwitchImageView giftSwitchImageView4 = multiPlayerWidget.d;
                            if (giftSwitchImageView4 != null) {
                                giftSwitchImageView4.setX((width - C1621630sBy.LIZJ(20.0f)) - C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070bc1));
                            }
                        }
                        GiftSwitchImageView giftSwitchImageView5 = multiPlayerWidget.d;
                        if (giftSwitchImageView5 != null) {
                            giftSwitchImageView5.setY((height - C1621630sBy.LIZJ(136.0f)) - C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070bc1));
                        }
                    } else {
                        if (!C1639310seU.LIZ(iLIZIZ)) {
                            GiftSwitchImageView giftSwitchImageView6 = multiPlayerWidget.d;
                            if (giftSwitchImageView6 != null) {
                                giftSwitchImageView6.setX(((((c1639620sez.LIZJ / 10000.0f) * f) + f3) - C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070bc2)) + C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070bc1));
                            }
                        } else {
                            GiftSwitchImageView giftSwitchImageView7 = multiPlayerWidget.d;
                            if (giftSwitchImageView7 != null) {
                                giftSwitchImageView7.setX(((c1639620sez.LIZJ / 10000.0f) * f) + f3);
                            }
                        }
                        GiftSwitchImageView giftSwitchImageView8 = multiPlayerWidget.d;
                        if (giftSwitchImageView8 != null) {
                            giftSwitchImageView8.setY(((c1639620sez.LIZLLL / 10000.0f) * f2) + f4);
                        }
                    }
                    GiftSwitchImageView giftSwitchImageView9 = multiPlayerWidget.d;
                    if (giftSwitchImageView9 == null) {
                        return;
                    }
                    String str2 = c1639620sez.LIZ;
                    String str3 = c1639620sez.LIZIZ;
                    EffectMessage effectMessage3 = multiPlayerWidget.i;
                    if (effectMessage3 != null) {
                        j = effectMessage3.l;
                    }
                    giftSwitchImageView9.Q1(iLIZIZ, j, str2, str3);
                    return;
                }
                GiftSwitchImageView giftSwitchImageView10 = multiPlayerWidget.d;
                if (giftSwitchImageView10 == null) {
                    return;
                }
                EffectMessage effectMessage4 = multiPlayerWidget.i;
                if (effectMessage4 != null) {
                    j = effectMessage4.l;
                }
                giftSwitchImageView10.Q1(0, j, "", "");
            }
        }
    };
    public final C1639670sf4 p = new InterfaceC1640440sgJ() { // from class: X.0sf4
        @Override // X.InterfaceC1640440sgJ
        public final void onProgress(long j) {
            int duration;
            C2354301Gz3 c2354301Gz3 = this.LIZ.l;
            if (c2354301Gz3 != null) {
                C2354321Gz5 c2354321Gz5 = c2354301Gz3.LIZIZ;
                if (c2354321Gz5 != null) {
                    duration = c2354321Gz5.getDuration();
                } else {
                    duration = 0;
                }
                Integer numValueOf = Integer.valueOf(duration);
                if (numValueOf != null && numValueOf.intValue() != 0 && j >= (numValueOf.intValue() / 2) - 25 && j <= (numValueOf.intValue() / 2) + 25) {
                    this.LIZ.vh(false);
                }
            }
        }
    };
    public final C1640070sfi q = new InterfaceC2354451GzI() { // from class: X.0sfi
        /* JADX WARN: Removed duplicated region for block: B:33:0x008d A[PHI: r5
          0x008d: PHI (r5v5 java.lang.String) = (r5v1 java.lang.String), (r5v6 java.lang.String) binds: [B:32:0x008b, B:30:0x0088] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Removed duplicated region for block: B:35:0x0091 A[PHI: r5
          0x0091: PHI (r5v4 java.lang.String) = (r5v1 java.lang.String), (r5v5 java.lang.String) binds: [B:32:0x008b, B:34:0x008f] A[DONT_GENERATE, DONT_INLINE]] */
        @Override // X.InterfaceC2354451GzI
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void LIZ(int r14, int r15, java.lang.String r16, java.lang.String r17, boolean r18) throws org.json.JSONException {
            /*
                Method dump skipped, instructions count: 359
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: X.C1640070sfi.LIZ(int, int, java.lang.String, java.lang.String, boolean):void");
        }
    };

    public final String Kg() {
        return "unknown";
    }

    @Override // X.InterfaceC1639770sfE
    public final void fd() {
        this.h = false;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.InterfaceC1639770sfE
    public final boolean isIdle() {
        return !this.h;
    }

    public final void Jg() {
        this.h = false;
        C1640170sfs c1640170sfs = VideoGiftWidgetV2.P;
        C1639650sf2.LIZ().LIZJ();
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        if (PadConfigUtils.LIZJ()) {
            return R.layout.__res_0x7f0d3faa;
        }
        return R.layout.__res_0x7f0d3fa9;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        C2354301Gz3 c2354301Gz3;
        Disposable disposable = this.f6462m;
        if (disposable != null) {
            disposable.dispose();
        }
        FrameLayout frameLayout = this.a;
        FrameLayout frameLayout2 = this.b;
        if (frameLayout != null && frameLayout2 != null && (c2354301Gz3 = this.l) != null) {
            c2354301Gz3.LIZIZ(frameLayout, frameLayout2);
        }
        C1640170sfs c1640170sfs = VideoGiftWidgetV2.P;
        C1639650sf2.LIZ().LIZLLL(this);
    }

    @Override // X.InterfaceC1639770sfE
    public final void F3(NormalGiftMessage msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
    }

    /* renamed from: com.bytedance.android.livesdk.gift.multiplayer.MultiPlayerWidget$onLoad$2, reason: invalid class name */
    /* loaded from: classes8.dex */
    public /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function1<Boolean, Unit> {
        public AnonymousClass2(Object obj) {
            super(1, obj, MultiPlayerWidget.class, "toggleVideoGift", "toggleVideoGift(Z)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            invoke(bool.booleanValue());
            return Unit.INSTANCE;
        }

        public final void invoke(boolean z) {
            int i;
            ViewGroup viewGroup = ((Widget) this.receiver).containerView;
            if (viewGroup != null) {
                if (z) {
                    i = 0;
                } else {
                    i = 8;
                }
                viewGroup.setVisibility(i);
            }
        }
    }

    @Override // X.InterfaceC1639770sfE
    public final boolean S3(NormalGiftMessage msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        return Ba(msg);
    }

    public final void wh(boolean z) {
        int i;
        C2354301Gz3 c2354301Gz3;
        ViewGroup viewGroup = this.containerView;
        if (viewGroup != null) {
            if (z) {
                i = 0;
            } else {
                FrameLayout frameLayout = this.a;
                FrameLayout frameLayout2 = this.b;
                if (frameLayout != null && frameLayout2 != null && (c2354301Gz3 = this.l) != null) {
                    c2354301Gz3.LIZIZ(frameLayout, frameLayout2);
                }
                i = 8;
            }
            viewGroup.setVisibility(i);
        }
    }

    public final boolean Lg(final EffectMessage effectMessage) {
        IAssetsModel iAssetsModelWa;
        Object objValueOf;
        if (effectMessage == null) {
            C1638910sdq.LIZJ("MultiPlayerWidget", "loadEffectResource: effectMessage is null");
            return false;
        }
        AssetsService assetsService = this.g;
        if (assetsService != null) {
            iAssetsModelWa = assetsService.Wa(effectMessage.b);
        } else {
            iAssetsModelWa = null;
        }
        AssetsService assetsService2 = this.g;
        if (assetsService2 != null && assetsService2.kG0(iAssetsModelWa)) {
            if (iAssetsModelWa == null || iAssetsModelWa.getResourceType() != 9) {
                return false;
            }
            AssetsService assetsService3 = this.g;
            if (assetsService3 != null) {
                assetsService3.Kg0(effectMessage.b, new C1580330r7M(this) { // from class: X.0sew
                    public final /* synthetic */ MultiPlayerWidget LIZIZ;

                    @Override // X.C1580330r7M
                    public final String LIZIZ() {
                        return "MultiPlayerWidget.getResourceResult";
                    }

                    @Override // X.C1580330r7M, X.InterfaceC21212917t6
                    public final void LIZ(long j) {
                        MultiPlayerWidget multiPlayerWidget = this.LIZIZ;
                        String strValueOf = String.valueOf(effectMessage.l);
                        String strValueOf2 = String.valueOf(effectMessage.a);
                        String strValueOf3 = String.valueOf(effectMessage.b);
                        String str = effectMessage.n;
                        Intrinsics.checkNotNullExpressionValue(str, "<get-logId>(...)");
                        multiPlayerWidget.getClass();
                        MultiPlayerWidget.th("特效资源下载任务被取消", strValueOf, strValueOf2, strValueOf3, str);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("loadResource cancel, try consume next resourceId ");
                        sb.append(j);
                        C1638910sdq.LIZJ("MultiPlayerWidget", StringBuilderCache.release(sb));
                    }

                    @Override // X.C1580330r7M, X.InterfaceC21212917t6
                    public final void onFailed(Throwable t2) throws Throwable {
                        Intrinsics.checkNotNullParameter(t2, "t");
                        MultiPlayerWidget multiPlayerWidget = this.LIZIZ;
                        String strValueOf = String.valueOf(effectMessage.l);
                        String strValueOf2 = String.valueOf(effectMessage.a);
                        String strValueOf3 = String.valueOf(effectMessage.b);
                        String str = effectMessage.n;
                        Intrinsics.checkNotNullExpressionValue(str, "<get-logId>(...)");
                        multiPlayerWidget.getClass();
                        MultiPlayerWidget.th("获取特效资源本地路径失败", strValueOf, strValueOf2, strValueOf3, str);
                        C1640170sfs c1640170sfs = VideoGiftWidgetV2.P;
                        C1639650sf2.LIZ().LIZJ();
                        EffectMessage effectMessage2 = effectMessage;
                        effectMessage2.d = "";
                        this.LIZIZ.Ig(effectMessage2);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("loadResource failed ");
                        sb.append(t2.getMessage());
                        sb.append(" add to specialmsg list again");
                        C1638910sdq.LIZJ("MultiPlayerWidget", StringBuilderCache.release(sb));
                    }

                    {
                        this.LIZIZ = this;
                    }

                    @Override // X.C1580330r7M, X.InterfaceC21212917t6
                    public final void LIZLLL(long j, String path) throws Throwable {
                        Intrinsics.checkNotNullParameter(path, "path");
                        super.LIZLLL(j, path);
                        EffectMessage effectMessage2 = effectMessage;
                        effectMessage2.d = path;
                        VideoGiftLinkMonitor.LIZ(VideoGiftLinkMonitor.Event.load_resource_success, effectMessage2.a, effectMessage2.l, effectMessage2.b);
                        this.LIZIZ.Ig(effectMessage);
                    }
                }, 4);
            }
            return true;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("loadEffectResource: assets is not valid ; assets = ");
        if (iAssetsModelWa != null) {
            objValueOf = Long.valueOf(iAssetsModelWa.getId());
        } else {
            objValueOf = "null";
        }
        sb.append(objValueOf);
        C1638910sdq.LIZJ("MultiPlayerWidget", StringBuilderCache.release(sb));
        return false;
    }

    public final void uh(String str) {
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter == null) {
            return;
        }
        Boolean bool = (Boolean) dataCenter.get("data_is_anchor", (String) Boolean.FALSE);
        HashMap map = new HashMap();
        map.put("isAnchor", bool.toString());
        map.put("log_id", str);
        if (TextUtils.equals("TTGiftPlayerImpl", "unknown") || TextUtils.equals("TTEnginePlayerImpl", "unknown")) {
            map.put("ttplayer_hardcore_open", String.valueOf(C1640800sgt.LJI()));
        }
        C1132004Od.LIZ.getClass();
    }

    public final void vh(boolean z) {
        long jCurrentTimeMillis;
        long roomId;
        long j;
        boolean zLJII = C1641980sin.LJII();
        InterfaceC1640900sh3 interfaceC1640900sh3 = (InterfaceC1640900sh3) C658270Pl8.LIZ(InterfaceC1640900sh3.class);
        InterfaceC15980067j.LJJLIL.getClass();
        InterfaceC1642330sjM interfaceC1642330sjM = (InterfaceC1642330sjM) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1642330sjM.class);
        if (interfaceC1642330sjM != null) {
            jCurrentTimeMillis = interfaceC1642330sjM.LJJIJ();
        } else {
            jCurrentTimeMillis = System.currentTimeMillis();
        }
        long jCurrentTimeMillis2 = (System.currentTimeMillis() - jCurrentTimeMillis) / 1000;
        IRoom iRoom = this.e;
        long j2 = 0;
        if (iRoom != null) {
            roomId = iRoom.getRoomId();
        } else {
            roomId = 0;
        }
        EffectMessage effectMessage = this.i;
        if (effectMessage != null) {
            j = effectMessage.l;
            j2 = effectMessage.b;
        } else {
            j = 0;
        }
        C1640740sgn.LJII(roomId, zLJII ? 1 : 0, j, j2, (int) jCurrentTimeMillis2, interfaceC1640900sh3.getTemperature(), interfaceC1640900sh3.getFps(), interfaceC1640900sh3.getGpuUsed(), interfaceC1640900sh3.getCpuRate(), z, -1, false);
    }

    @Override // X.InterfaceC1638510sdC
    public final boolean Ba(NormalGiftMessage normalGiftMessage) {
        IGift gift;
        IBaseUser owner = null;
        if (GiftEffectManager.LIZIZ(null, normalGiftMessage)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onConsumeMessage: not consume, because of interceptGiftMsg ");
            sb.append(normalGiftMessage);
            C1638910sdq.LIZJ("MultiPlayerWidget", StringBuilderCache.release(sb));
            return false;
        }
        if (normalGiftMessage instanceof NormalGiftMessage) {
            InterfaceC1638630sdO interfaceC1638630sdO = normalGiftMessage.f6520t;
            if (interfaceC1638630sdO instanceof IGiftMessage) {
                IGiftMessage iGiftMessageLJIILLIIL = normalGiftMessage.LJIILLIIL();
                if (iGiftMessageLJIILLIIL != null && (gift = iGiftMessageLJIILLIIL.getGift()) != null) {
                    VideoGiftLinkMonitor.LIZ(VideoGiftLinkMonitor.Event.consume_message, iGiftMessageLJIILLIIL.getMessageId(), iGiftMessageLJIILLIIL.getGiftId(), gift.getPrimaryEffectId());
                }
                IRoom iRoom = this.e;
                if (iRoom != null) {
                    owner = iRoom.getOwner();
                }
                return Lg(C1638920sdr.LIZIZ(owner, normalGiftMessage));
            }
            long jLongValue = 0;
            if (interfaceC1638630sdO instanceof IAssetMessage) {
                IAssetMessage iAssetMessageLJIILIIL = normalGiftMessage.LJIILIIL();
                VideoGiftLinkMonitor.Event event = VideoGiftLinkMonitor.Event.consume_message;
                Intrinsics.checkNotNull(iAssetMessageLJIILIIL);
                Long lLIZ = C1638940sdt.LIZ(iAssetMessageLJIILIIL);
                if (lLIZ != null) {
                    jLongValue = lLIZ.longValue();
                }
                VideoGiftLinkMonitor.LIZ(event, jLongValue, -1L, iAssetMessageLJIILIIL.getAssetId());
                return Lg(C1638920sdr.LIZLLL(iAssetMessageLJIILIIL));
            }
            if (normalGiftMessage.LJIIL() != null) {
                IAssetEffectUtilMessage iAssetEffectUtilMessageLJIIL = normalGiftMessage.LJIIL();
                VideoGiftLinkMonitor.Event event2 = VideoGiftLinkMonitor.Event.consume_message;
                Intrinsics.checkNotNull(iAssetEffectUtilMessageLJIIL);
                Long lLIZ2 = C1638940sdt.LIZ(iAssetEffectUtilMessageLJIIL);
                if (lLIZ2 != null) {
                    jLongValue = lLIZ2.longValue();
                }
                VideoGiftLinkMonitor.LIZ(event2, jLongValue, -1L, iAssetEffectUtilMessageLJIIL.getAssetId());
                return Lg(C1638920sdr.LIZJ(iAssetEffectUtilMessageLJIIL));
            }
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("[onConsumeMessage] ERROR!: message ignored.. ");
            sb2.append(normalGiftMessage);
            C1638910sdq.LIZIZ("MultiPlayerWidget", StringBuilderCache.release(sb2));
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("onConsumeMessage: not consume, unhandled msg = ");
        sb3.append(normalGiftMessage);
        C1638910sdq.LIZJ("MultiPlayerWidget", StringBuilderCache.release(sb3));
        return false;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        IRoom iRoom;
        IRoom iRoom2;
        IRoomAuthStatus roomAuthStatus;
        IRoomAuthStatus roomAuthStatus2;
        KVData kVData = (KVData) obj;
        if (kVData != null) {
            String key = kVData.getKey();
            int i = 0;
            z = false;
            z = false;
            boolean z = false;
            switch (key.hashCode()) {
                case -1907464197:
                    if (key.equals("cmd_gift_effect_is_open")) {
                        wh(Intrinsics.areEqual(kVData.getData(), Boolean.TRUE));
                        break;
                    }
                    break;
                case -1203988366:
                    if (key.equals("data_room_gift_status")) {
                        IRoom iRoom3 = this.e;
                        if (iRoom3 != null && (roomAuthStatus2 = iRoom3.getRoomAuthStatus()) != null && roomAuthStatus2.isEnableGift()) {
                            z = true;
                        }
                        wh(z);
                        break;
                    }
                    break;
                case -79017966:
                    if (key.equals("cmd_toggle_gift_video_view")) {
                        boolean z2 = !Intrinsics.areEqual(kVData.getData(Boolean.TRUE), Boolean.FALSE);
                        ViewGroup viewGroup = this.containerView;
                        if (viewGroup != null) {
                            if (!z2) {
                                i = 8;
                            }
                            viewGroup.setVisibility(i);
                            break;
                        }
                    }
                    break;
                case 309908432:
                    if (key.equals("data_media_introduction_showing") && (iRoom = this.e) != null && iRoom.isMediaRoom() && (iRoom2 = this.e) != null && (roomAuthStatus = iRoom2.getRoomAuthStatus()) != null && roomAuthStatus.isEnableGift()) {
                        wh(Intrinsics.areEqual(kVData.getData(), Boolean.TRUE));
                        break;
                    }
                    break;
            }
        }
    }

    public final void Ig(EffectMessage effectMessage) throws Throwable {
        boolean z;
        boolean z2;
        IAssetsModel iAssetsModelWa;
        String str;
        if (isViewValid() && effectMessage != null) {
            boolean z3 = false;
            if (effectMessage.g) {
                this.k.add(0, effectMessage);
            } else {
                this.k.add(effectMessage);
            }
            if (!this.k.isEmpty() && !this.h && this.a != null && this.b != null && this.e != null) {
                EffectMessage effectMessageRemove = this.k.remove(0);
                Intrinsics.checkNotNullExpressionValue(effectMessageRemove, "removeAt(...)");
                final EffectMessage effectMessage2 = effectMessageRemove;
                VideoGiftLinkMonitor.LIZ(VideoGiftLinkMonitor.Event.consume_effect_message, effectMessage2.a, effectMessage2.l, effectMessage2.b);
                this.i = effectMessage2;
                AssetsService assetsService = this.g;
                if (assetsService != null) {
                    iAssetsModelWa = assetsService.Wa(effectMessage2.b);
                } else {
                    iAssetsModelWa = null;
                }
                if (iAssetsModelWa == null) {
                    String strValueOf = String.valueOf(effectMessage2.l);
                    String strValueOf2 = String.valueOf(effectMessage2.a);
                    EffectMessage effectMessage3 = this.i;
                    if (effectMessage3 == null || (str = effectMessage3.n) == null) {
                        str = "";
                    }
                    th("特效列表找不到该Id", strValueOf, strValueOf2, "", str);
                    Jg();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("assets not found consume next one, effectId: ");
                    sb.append(effectMessage2.b);
                    C1638910sdq.LIZIZ("MultiPlayerWidget", StringBuilderCache.release(sb));
                    return;
                }
                if (iAssetsModelWa.getResourceType() == 9) {
                    if (!TextUtils.isEmpty(effectMessage2.d)) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("ConsumeEffectMessage(), giftId = ");
                        sb2.append(effectMessage2.l);
                        C1638910sdq.LIZ("MultiPlayerWidget", StringBuilderCache.release(sb2));
                        this.h = true;
                        if ((this.f || ((Boolean) C1644670sn8.LIZ().LIZJ(GiftConfigKey.KEY_VIDEO_GIFT_ENABLE_LANDSCAPE_EFFECT, Boolean.FALSE)).booleanValue()) && !effectMessage2.o) {
                            Single.create(new SingleOnSubscribe() { // from class: X.1Gz1
                                @Override // io.reactivex.SingleOnSubscribe
                                public final void subscribe(SingleEmitter<Object> it) {
                                    boolean z4;
                                    HashMap<String, C2354491GzM> map;
                                    C2354491GzM c2354491GzM;
                                    HashMap<String, C2354491GzM> map2;
                                    C2354491GzM c2354491GzM2;
                                    HashMap<String, C2354491GzM> map3;
                                    C2354491GzM c2354491GzM3;
                                    HashMap<String, C2354491GzM> map4;
                                    C2354491GzM c2354491GzM4;
                                    Intrinsics.checkNotNullParameter(it, "it");
                                    MultiPlayerWidget multiPlayerWidget = this.LIZ;
                                    FrameLayout frameLayout = multiPlayerWidget.a;
                                    FrameLayout frameLayout2 = multiPlayerWidget.b;
                                    EffectMessage effectMessage4 = effectMessage2;
                                    if (frameLayout != null && frameLayout2 != null) {
                                        C2354301Gz3 c2354301Gz3 = multiPlayerWidget.l;
                                        if (c2354301Gz3 != null) {
                                            Context context = multiPlayerWidget.context;
                                            Intrinsics.checkNotNullExpressionValue(context, "context");
                                            if (c2354301Gz3.LIZIZ == null) {
                                                C2339031GaQ c2339031GaQ = new C2339031GaQ();
                                                c2339031GaQ.LIZ = context;
                                                c2339031GaQ.LIZIZ = c2354301Gz3.LIZ;
                                                C2354321Gz5 c2354321Gz5 = new C2354321Gz5(c2339031GaQ, C2354301Gz3.LIZ(context), C2354301Gz3.LIZ(context));
                                                c2354301Gz3.LIZIZ = c2354321Gz5;
                                                c2354321Gz5.a.h = c2354301Gz3.LJI;
                                                c2354321Gz5.b.h = c2354301Gz3.LJII;
                                                c2354321Gz5.LIZIZ(c2354301Gz3.LJIIIIZZ);
                                                c2354321Gz5.LJIIL(c2354301Gz3.LJIIIZ);
                                                c2354321Gz5.LIZ(frameLayout);
                                                c2354321Gz5.LJIIJ(frameLayout2);
                                                c2354321Gz5.LJFF(c2354301Gz3.LJIIJ, 1L);
                                            }
                                        }
                                        C2354301Gz3 c2354301Gz32 = multiPlayerWidget.l;
                                        if (c2354301Gz32 != null) {
                                            String str2 = effectMessage4.d;
                                            if (str2 == null) {
                                                str2 = "";
                                            }
                                            long j = effectMessage4.a;
                                            if (c2354301Gz32.LIZIZ != null) {
                                                StringBuilder sb3 = StringBuilderCache.get();
                                                sb3.append("start() called with: multiPlayerController = [");
                                                sb3.append(c2354301Gz32.LIZIZ);
                                                sb3.append(']');
                                                C21223317um.LIZ("LiveMultiPlayerController", StringBuilderCache.release(sb3));
                                                String strLIZ = C443490HKm.LIZ(str2);
                                                String strLIZJ = C443490HKm.LIZJ(strLIZ);
                                                if (strLIZJ != null && strLIZJ.length() != 0) {
                                                    try {
                                                        C1640320sg7 c1640320sg7 = (C1640320sg7) GsonProtectorUtils.fromJson(C0E5W.LIZJ, strLIZJ, C1640320sg7.class);
                                                        if (c1640320sg7 != null) {
                                                            DataSource dataSource = new DataSource();
                                                            DataSource dataSource2 = new DataSource();
                                                            dataSource.setMessageId(j);
                                                            dataSource2.setMessageId(j);
                                                            C2354491GzM c2354491GzM5 = c1640320sg7.LIZ;
                                                            if (c2354491GzM5 != null && (map4 = c2354491GzM5.LJIILJJIL) != null && (c2354491GzM4 = map4.get("foreground_default")) != null) {
                                                                StringBuilder sb4 = StringBuilderCache.get();
                                                                sb4.append(str2);
                                                                sb4.append(File.separator);
                                                                sb4.append(c2354491GzM4.LIZ);
                                                                DataSource.DataInfo dataInfo = new DataSource.DataInfo(StringBuilderCache.release(sb4));
                                                                dataInfo.setScaleType(c2354491GzM4.LIZIZ);
                                                                dataInfo.setVersion(c2354491GzM4.LIZJ);
                                                                dataInfo.setTotalFrame(c2354491GzM4.LIZLLL);
                                                                dataInfo.setVideoWidth(c2354491GzM4.LJI);
                                                                dataInfo.setVideoHeight(c2354491GzM4.LJII);
                                                                dataInfo.setActualWidth(c2354491GzM4.LJ);
                                                                dataInfo.setActualHeight(c2354491GzM4.LJFF);
                                                                dataInfo.setAlphaArea(c2354491GzM4.LJIIIIZZ);
                                                                dataInfo.setRgbArea(c2354491GzM4.LJIIIZ);
                                                                dataInfo.setMasks(c2354491GzM4.LJIIJ);
                                                                dataSource.setPortraitDataInfo(dataInfo);
                                                                if (PadConfigUtils.LIZJ()) {
                                                                    dataSource.setLandscapeDataInfo(dataInfo);
                                                                }
                                                            }
                                                            C2354491GzM c2354491GzM6 = c1640320sg7.LIZ;
                                                            if (c2354491GzM6 != null && (map3 = c2354491GzM6.LJIILL) != null && (c2354491GzM3 = map3.get("background_default")) != null) {
                                                                StringBuilder sb5 = StringBuilderCache.get();
                                                                sb5.append(str2);
                                                                sb5.append(File.separator);
                                                                sb5.append(c2354491GzM3.LIZ);
                                                                DataSource.DataInfo dataInfo2 = new DataSource.DataInfo(StringBuilderCache.release(sb5));
                                                                dataInfo2.setScaleType(c2354491GzM3.LIZIZ);
                                                                dataInfo2.setVersion(c2354491GzM3.LIZJ);
                                                                dataInfo2.setTotalFrame(c2354491GzM3.LIZLLL);
                                                                dataInfo2.setVideoWidth(c2354491GzM3.LJI);
                                                                dataInfo2.setVideoHeight(c2354491GzM3.LJII);
                                                                dataInfo2.setActualWidth(c2354491GzM3.LJ);
                                                                dataInfo2.setActualHeight(c2354491GzM3.LJFF);
                                                                dataInfo2.setAlphaArea(c2354491GzM3.LJIIIIZZ);
                                                                dataInfo2.setRgbArea(c2354491GzM3.LJIIIZ);
                                                                dataInfo2.setMasks(c2354491GzM3.LJIIJ);
                                                                dataSource2.setPortraitDataInfo(dataInfo2);
                                                                if (PadConfigUtils.LIZJ()) {
                                                                    dataSource2.setLandscapeDataInfo(dataInfo2);
                                                                }
                                                            }
                                                            C2354491GzM c2354491GzM7 = c1640320sg7.LIZIZ;
                                                            if (c2354491GzM7 != null && (map2 = c2354491GzM7.LJIILJJIL) != null && (c2354491GzM2 = map2.get("foreground_default")) != null) {
                                                                StringBuilder sb6 = StringBuilderCache.get();
                                                                sb6.append(str2);
                                                                sb6.append(File.separator);
                                                                sb6.append(c2354491GzM2.LIZ);
                                                                DataSource.DataInfo dataInfo3 = new DataSource.DataInfo(StringBuilderCache.release(sb6));
                                                                dataInfo3.setScaleType(c2354491GzM2.LIZIZ);
                                                                dataInfo3.setVersion(c2354491GzM2.LIZJ);
                                                                dataInfo3.setTotalFrame(c2354491GzM2.LIZLLL);
                                                                dataInfo3.setVideoWidth(c2354491GzM2.LJI);
                                                                dataInfo3.setVideoHeight(c2354491GzM2.LJII);
                                                                dataInfo3.setActualWidth(c2354491GzM2.LJ);
                                                                dataInfo3.setActualHeight(c2354491GzM2.LJFF);
                                                                dataInfo3.setAlphaArea(c2354491GzM2.LJIIIIZZ);
                                                                dataInfo3.setRgbArea(c2354491GzM2.LJIIIZ);
                                                                dataInfo3.setMasks(c2354491GzM2.LJIIJ);
                                                                dataSource.setLandscapeDataInfo(dataInfo3);
                                                            }
                                                            C2354491GzM c2354491GzM8 = c1640320sg7.LIZIZ;
                                                            if (c2354491GzM8 != null && (map = c2354491GzM8.LJIILL) != null && (c2354491GzM = map.get("background_default")) != null) {
                                                                StringBuilder sb7 = StringBuilderCache.get();
                                                                sb7.append(str2);
                                                                sb7.append(File.separator);
                                                                sb7.append(c2354491GzM.LIZ);
                                                                DataSource.DataInfo dataInfo4 = new DataSource.DataInfo(StringBuilderCache.release(sb7));
                                                                dataInfo4.setScaleType(c2354491GzM.LIZIZ);
                                                                dataInfo4.setVersion(c2354491GzM.LIZJ);
                                                                dataInfo4.setTotalFrame(c2354491GzM.LIZLLL);
                                                                dataInfo4.setVideoWidth(c2354491GzM.LJI);
                                                                dataInfo4.setVideoHeight(c2354491GzM.LJII);
                                                                dataInfo4.setActualWidth(c2354491GzM.LJ);
                                                                dataInfo4.setActualHeight(c2354491GzM.LJFF);
                                                                dataInfo4.setAlphaArea(c2354491GzM.LJIIIIZZ);
                                                                dataInfo4.setRgbArea(c2354491GzM.LJIIIZ);
                                                                dataInfo4.setMasks(c2354491GzM.LJIIJ);
                                                                dataSource2.setLandscapeDataInfo(dataInfo4);
                                                            }
                                                            if (!dataSource.isValid() && dataSource2.isValid()) {
                                                                z4 = true;
                                                            } else {
                                                                z4 = false;
                                                            }
                                                            c2354301Gz32.LIZJ = z4;
                                                            C2354321Gz5 c2354321Gz52 = c2354301Gz32.LIZIZ;
                                                            if (c2354321Gz52 != null) {
                                                                c2354321Gz52.LJI(dataSource);
                                                                c2354321Gz52.b.LJII(dataSource2, false);
                                                                return;
                                                            }
                                                            return;
                                                        }
                                                    } catch (JsonSyntaxException e) {
                                                        CatcherTrace.reportThrowable(e, "c.b.a.li.gi.mul96.liv572", "st", "com/google/gson/JsonSyntaxException", ProfileManager.VERSION);
                                                        C21223317um.LIZJ(2, "LiveMultiPlayerController", null, e);
                                                    }
                                                    InterfaceC2354451GzI interfaceC2354451GzI = c2354301Gz32.LJFF;
                                                    if (interfaceC2354451GzI != null) {
                                                        interfaceC2354451GzI.LIZ(0, 0, "", "Gson convert failed: " + new Regex("\\s").replace(strLIZJ, ""), false);
                                                        return;
                                                    }
                                                    return;
                                                }
                                                boolean zExists = new File(strLIZ).exists();
                                                InterfaceC2354451GzI interfaceC2354451GzI2 = c2354301Gz32.LJFF;
                                                if (interfaceC2354451GzI2 != null) {
                                                    StringBuilder sb8 = StringBuilderCache.get();
                                                    sb8.append("configJson is null; exist: ");
                                                    sb8.append(zExists);
                                                    interfaceC2354451GzI2.LIZ(0, 0, "", StringBuilderCache.release(sb8), false);
                                                }
                                            }
                                        }
                                    }
                                }
                            }).subscribeOn(AndroidSchedulers.mainThread()).subscribe(new LiveEmptyObserver());
                            return;
                        } else {
                            ((InterfaceC918970Zue) Observable.timer(1500L, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).as(C1634230sWI.LJFF(this))).LIZ(new AConsumerS119S0100000_32((Function1) new ALambdaS505S0200000_32(this, effectMessage2, 96), 186));
                            return;
                        }
                    }
                    String strValueOf3 = String.valueOf(effectMessage2.l);
                    String strValueOf4 = String.valueOf(effectMessage2.a);
                    String str2 = effectMessage2.n;
                    Intrinsics.checkNotNullExpressionValue(str2, "<get-logId>(...)");
                    th("临时下载该特效失败", strValueOf3, strValueOf4, "", str2);
                    if (System.currentTimeMillis() - this.j > 30000) {
                        this.j = System.currentTimeMillis();
                        C21198317qk.LIZ(R.string.__res_0x7f11a540, 0);
                    }
                    Jg();
                    return;
                }
                Jg();
                return;
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("[tryConsumeEffectMessage] not consume, effectMessageList:");
            sb3.append(this.k.size());
            sb3.append(" isPlayingSpecialGift:");
            sb3.append(this.h);
            sb3.append(" foregroundVideoView(null?):");
            if (this.a == null) {
                z = true;
            } else {
                z = false;
            }
            sb3.append(z);
            sb3.append(" backgroundVideoView(null?):");
            if (this.b == null) {
                z2 = true;
            } else {
                z2 = false;
            }
            sb3.append(z2);
            sb3.append(" mRoom(null?):");
            if (this.e == null) {
                z3 = true;
            }
            sb3.append(z3);
            C1638910sdq.LIZIZ("MultiPlayerWidget", StringBuilderCache.release(sb3));
            return;
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("addSpecialMessage failed: message");
        sb4.append(effectMessage);
        C1638910sdq.LIZJ("MultiPlayerWidget", StringBuilderCache.release(sb4));
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        InterfaceC1616790s4A interfaceC1616790s4A;
        PublishSubject publishSubjectOnEvent;
        InterfaceC918970Zue interfaceC918970Zue;
        InterfaceC1616790s4A<Boolean> interfaceC1616790s4AHl1;
        PublishSubject publishSubjectOnEvent2;
        InterfaceC918970Zue interfaceC918970Zue2;
        if (((InterfaceC1638250scm) C658270Pl8.LIZ(InterfaceC1638250scm.class)).Ry0()) {
            return;
        }
        this.a = (FrameLayout) findViewById(R.id.jgo);
        this.b = (FrameLayout) findViewById(R.id.blz);
        this.d = (GiftSwitchImageView) findViewById(R.id.zny);
        this.c = (NewGiftSwitchImageView) findViewById(R.id.zn2);
        this.g = (AssetsService) C1486800ogV.LIZ(AssetsService.class);
        if (this.context instanceof LifecycleOwner) {
            Object obj = this.context;
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
            C2354301Gz3 c2354301Gz3 = new C2354301Gz3((LifecycleOwner) obj);
            this.l = c2354301Gz3;
            c2354301Gz3.LIZLLL = this.o;
            c2354301Gz3.LJ = this.p;
            c2354301Gz3.LJFF = this.q;
        }
        this.n = new C1640010sfc();
        this.e = GiftUtilsKt.LJIIIIZZ();
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            dataCenter.observe("data_room_gift_status", this);
            dataCenter.observe("cmd_gift_effect_is_open", this);
            dataCenter.observe("data_media_introduction_showing", this);
            dataCenter.observe("cmd_toggle_gift_video_view", this);
        }
        Object obj2 = this.dataCenter.get("data_is_portrait", (String) Boolean.TRUE);
        Intrinsics.checkNotNullExpressionValue(obj2, "get(...)");
        this.f = ((Boolean) obj2).booleanValue();
        C1640170sfs c1640170sfs = VideoGiftWidgetV2.P;
        GiftMsgConsumeDispatcher giftMsgConsumeDispatcherLIZ = C1639650sf2.LIZ();
        giftMsgConsumeDispatcherLIZ.getClass();
        giftMsgConsumeDispatcherLIZ.c.put(5, this);
        GiftContext giftContextLIZIZ = C1644670sn8.LIZIZ();
        if (giftContextLIZIZ != null && (interfaceC1616790s4AHl1 = giftContextLIZIZ.Hl1()) != null && (publishSubjectOnEvent2 = interfaceC1616790s4AHl1.onEvent()) != null && (interfaceC918970Zue2 = (InterfaceC918970Zue) publishSubjectOnEvent2.as(C1634230sWI.LJFF(this))) != null) {
            interfaceC918970Zue2.LIZJ(new AConsumerS119S0100000_32((Function1) new AnonymousClass2(this), 186), new AConsumerS119S0100000_32((Function1) AFLambdaS356S0000000_4.get$arr$(87), 186));
        }
        GiftContext giftContextLIZIZ2 = C1644670sn8.LIZIZ();
        if (giftContextLIZIZ2 != null && (interfaceC1616790s4A = (InterfaceC1616790s4A) giftContextLIZIZ2.j.LIZ(giftContextLIZIZ2, GiftContext.p2[8])) != null && (publishSubjectOnEvent = interfaceC1616790s4A.onEvent()) != null && (interfaceC918970Zue = (InterfaceC918970Zue) publishSubjectOnEvent.as(C1634230sWI.LJFF(this))) != null) {
            interfaceC918970Zue.LIZ(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 288), 186));
        }
    }

    public static void th(String str, String str2, String str3, String str4, String str5) {
        HashMap map = new HashMap();
        if (!TextUtils.isEmpty(str)) {
            map.put("desc", str);
        }
        if (!TextUtils.isEmpty(str2)) {
            map.put("gift_id", str2);
        }
        if (!TextUtils.isEmpty(str3)) {
            map.put("msg_id", str3);
        }
        if (!TextUtils.isEmpty(str4)) {
            map.put("asset_id", str4);
        }
        if (!TextUtils.isEmpty(str5)) {
            map.put("log_id", str5);
        }
        C21223317um.LIZJ(4, "ttlive_gift", map.toString(), null);
    }
}
