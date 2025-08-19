package com.bytedance.android.livesdk.gift.platform.business.effect.widget;

import X.AbstractC1639740sfB;
import X.C0ZNY;
import X.C1132004Od;
import X.C1295704vQ;
import X.C1486800ogV;
import X.C15979067i;
import X.C1626870sKQ;
import X.C1634230sWI;
import X.C1635910sZ0;
import X.C1637570sbg;
import X.C1637970scK;
import X.C1638910sdq;
import X.C1639090se8;
import X.C1639540ser;
import X.C1639550ses;
import X.C1639570seu;
import X.C1639580sev;
import X.C1639700sf7;
import X.C1639720sf9;
import X.C1639810sfI;
import X.C1639860sfN;
import X.C1639890sfQ;
import X.C1640010sfc;
import X.C1640060sfh;
import X.C1640330sg8;
import X.C1640370sgC;
import X.C1640580sgX;
import X.C1640680sgh;
import X.C1640740sgn;
import X.C1640800sgt;
import X.C1640820sgv;
import X.C1641720siN;
import X.C1641980sin;
import X.C1642800sk7;
import X.C1644670sn8;
import X.C1645650soi;
import X.C1645910sp8;
import X.C1649430suo;
import X.C1650630swk;
import X.C21198317qk;
import X.C21223317um;
import X.C21248617yr;
import X.C261820A7t;
import X.C658270Pl8;
import X.C945080aal;
import X.InterfaceC1162704Zy;
import X.InterfaceC1486810ogW;
import X.InterfaceC1530005s7;
import X.InterfaceC15980067j;
import X.InterfaceC1606650rno;
import X.InterfaceC1616790s4A;
import X.InterfaceC1638250scm;
import X.InterfaceC1638510sdC;
import X.InterfaceC1639820sfJ;
import X.InterfaceC1639940sfV;
import X.InterfaceC1639980sfZ;
import X.InterfaceC1640390sgE;
import X.InterfaceC1640440sgJ;
import X.InterfaceC1640900sh3;
import X.InterfaceC1642330sjM;
import X.InterfaceC1645930spA;
import X.InterfaceC2354451GzI;
import X.InterfaceC918970Zue;
import Y.AConsumerS119S0100000_32;
import Y.AObjectS169S0100000_32;
import android.app.Activity;
import android.content.Context;
import android.graphics.PointF;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bef.effectsdk.EffectSDKUtils;
import com.bytedance.android.live.base.model.message.ICommonMessageData;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.resources.IAssetsModel;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.live.revenue.model.extension.main.IMainGiftRoom;
import com.bytedance.android.live.revenue.model.extension.main.IMainRoomOthersData;
import com.bytedance.android.livesdk.gift.effect.model.EffectMessage;
import com.bytedance.android.livesdk.gift.model.IGift;
import com.bytedance.android.livesdk.gift.model.SeriesPlayGiftData;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.GiftSwitchImageView;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.NewGiftSwitchImageView;
import com.bytedance.android.livesdk.gift.platform.business.effect.giftview.FlyMicDialog;
import com.bytedance.android.livesdk.gift.platform.business.effect.giftview.LynxVideoView;
import com.bytedance.android.livesdk.gift.platform.business.effect.giftview.VideoGiftView;
import com.bytedance.android.livesdk.gift.platform.business.effect.widget.BaseVideoGiftWidget;
import com.bytedance.android.livesdk.gift.platform.core.GiftContext;
import com.bytedance.android.livesdk.gift.platform.core.manager.GiftEffectManager;
import com.bytedance.android.livesdk.gift.platform.core.scope.GiftScope;
import com.bytedance.android.livesdk.gift.platform.core.scope.service.AssetsService;
import com.bytedance.android.livesdk.gift.platform.core.utils.GiftUtilsKt;
import com.bytedance.android.livesdk.message.model.IAssetEffectUtilMessage;
import com.bytedance.android.livesdk.message.model.IAssetMessage;
import com.bytedance.android.livesdk.message.model.IGiftMessage;
import com.bytedance.android.livesdk.message.model.ILightGiftMessage;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.android.livesdk.revenue.log.LogCommon;
import com.bytedance.android.livesdk.revenue.monitor.EventModule;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.PublishSubject;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import org.json.JSONException;

/* loaded from: classes27.dex */
public abstract class BaseVideoGiftWidget extends AbstractC1639740sfB implements InterfaceC1638510sdC, Observer<KVData> {
    public IRoom d;
    public VideoGiftView e;
    public FrameLayout f;
    public LynxVideoView g;
    public C1640010sfc i;
    public boolean l;
    public FrameLayout n;
    public EffectMessage o;
    public long p;
    public C1639810sfI s;

    /* renamed from: t, reason: collision with root package name */
    public C1626870sKQ f6512t;
    public C1639700sf7 u;
    public Disposable v;
    public int w;
    public boolean x;
    public FlyMicDialog y;
    public String b = "BaseVideoGiftWidget";
    public final Map<Integer, InterfaceC1639820sfJ> h = new LinkedHashMap();
    public boolean j = true;
    public String k = "default";
    public boolean q = true;
    public PointF z = new PointF(-1.0f, -1.0f);
    public final AObjectS169S0100000_32 A = new AObjectS169S0100000_32(this, 28);
    public final AssetsService c = (AssetsService) C1486800ogV.LIZ(AssetsService.class);

    /* renamed from: m, reason: collision with root package name */
    public final C1639860sfN f6511m = new C1639860sfN();
    public final InterfaceC1639980sfZ r = th();
    public final C1639550ses B = new InterfaceC1606650rno() { // from class: X.0ses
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
        }

        @Override // X.InterfaceC1606650rno
        public final void onEnd() {
            NewGiftSwitchImageView newGiftSwitchImageView;
            C1638910sdq.LIZIZ(this.LIZ.b, "play end");
            Disposable disposable = this.LIZ.v;
            if (disposable != null) {
                disposable.dispose();
            }
            BaseVideoGiftWidget baseVideoGiftWidget = this.LIZ;
            baseVideoGiftWidget.v = null;
            baseVideoGiftWidget.u = null;
            C1626870sKQ c1626870sKQ = baseVideoGiftWidget.f6512t;
            if (c1626870sKQ != null) {
                c1626870sKQ.LIZ();
            }
            LynxVideoView lynxVideoView = this.LIZ.g;
            if (lynxVideoView != null && (newGiftSwitchImageView = lynxVideoView.c) != null) {
                newGiftSwitchImageView.setVisibility(8);
            }
            ((C17AI) C1486800ogV.LIZ(C17AI.class)).sendEventToAllJsBridges("H5_webcastNotification", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("eventName", "alpha_video_play_finished")));
        }

        @Override // X.InterfaceC1606650rno
        public final void onStart() {
            LynxVideoView lynxVideoView;
            InterfaceC1605650rmC interfaceC1605650rmC;
            C2354571GzU c2354571GzU;
            C1638910sdq.LIZ(this.LIZ.b, "play end");
            final BaseVideoGiftWidget baseVideoGiftWidget = this.LIZ;
            C1639700sf7 c1639700sf7 = baseVideoGiftWidget.u;
            if (c1639700sf7 != null) {
                if (c1639700sf7.LIZJ) {
                    C1638910sdq.LIZIZ(baseVideoGiftWidget.b, "start vibrate");
                    if (baseVideoGiftWidget.i != null) {
                        C1640010sfc.LIZIZ(c1639700sf7.LIZ, new InterfaceC1640040sff() { // from class: X.0sf1
                            @Override // X.InterfaceC1640040sff
                            public final void LIZ() {
                                C1638910sdq.LIZ(baseVideoGiftWidget.b, "lynx alpha video vibrate show");
                            }

                            @Override // X.InterfaceC1640040sff
                            public final void LIZIZ(Throwable throwable) {
                                Intrinsics.checkNotNullParameter(throwable, "throwable");
                                String message = throwable.getMessage();
                                if (message == null) {
                                    message = "failed to get error message";
                                }
                                String str = baseVideoGiftWidget.b;
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("lynx alpha video vibrate show, error is ");
                                sb.append(message);
                                C1638910sdq.LIZIZ(str, StringBuilderCache.release(sb));
                            }
                        });
                    }
                }
                if ((c1639700sf7.LIZJ || c1639700sf7.LIZIZ) && (lynxVideoView = baseVideoGiftWidget.g) != null) {
                    C1626870sKQ c1626870sKQ = baseVideoGiftWidget.f6512t;
                    int duration = 0;
                    if (c1626870sKQ != null && (interfaceC1605650rmC = c1626870sKQ.LIZIZ) != null && (c2354571GzU = ((C2354331Gz6) interfaceC1605650rmC).LIZLLL) != null) {
                        duration = c2354571GzU.getDuration();
                    }
                    lynxVideoView.LIZ(duration);
                }
            }
        }

        @Override // X.InterfaceC1606650rno
        public final void LIZJ(float f, float f2, float f3, float f4) {
            JsonObject jsonObject;
            long asLong;
            FrameLayout videoContainer;
            C1639620sez c1639620sez;
            String str;
            float fLJIIIIZZ;
            float fLJIIIIZZ2;
            float x;
            C1639700sf7 c1639700sf7 = this.LIZ.u;
            String str2 = null;
            if (c1639700sf7 != null) {
                jsonObject = c1639700sf7.LJFF;
            } else {
                jsonObject = null;
            }
            if (jsonObject != null && jsonObject.has("giftId")) {
                try {
                    asLong = jsonObject.get("giftId").getAsLong();
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.li.gi.pla.bu.ef.w.BaseVideoGiftWidget$lynxVideoListener$1", "updateTextEffectPosition", "java/lang/Exception", ProfileManager.VERSION);
                    String str3 = this.LIZ.b;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("get giftId failed, error message is ");
                    sb.append(e.getMessage());
                    C21223317um.LIZJ(4, str3, StringBuilderCache.release(sb), null);
                }
            } else {
                asLong = 0;
            }
            BaseVideoGiftWidget baseVideoGiftWidget = this.LIZ;
            C1639700sf7 c1639700sf72 = baseVideoGiftWidget.u;
            if (c1639700sf72 != null && c1639700sf72.LJ) {
                LynxVideoView lynxVideoView = baseVideoGiftWidget.g;
                if (lynxVideoView != null) {
                    videoContainer = lynxVideoView.getVideoContainer();
                } else {
                    videoContainer = null;
                }
            } else {
                videoContainer = baseVideoGiftWidget.f;
            }
            BaseVideoGiftWidget baseVideoGiftWidget2 = this.LIZ;
            LynxVideoView lynxVideoView2 = baseVideoGiftWidget2.g;
            if (lynxVideoView2 != null) {
                C1639700sf7 c1639700sf73 = baseVideoGiftWidget2.u;
                if (c1639700sf73 != null) {
                    str2 = c1639700sf73.LIZ;
                }
                C2354491GzM c2354491GzMLIZ = C1640020sfd.LIZ(str2);
                if (c2354491GzMLIZ != null && (c1639620sez = c2354491GzMLIZ.LJIILIIL) != null) {
                    if (C1646440spz.LJIIIZ().LIZJ()) {
                        String str4 = c1639620sez.LIZIZ;
                        if (str4 != null && str4.length() > 0 && (str = c1639620sez.LIZ) != null && str.length() > 0) {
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
                            int i3 = c1639620sez.LIZJ;
                            if (i3 == 0 && c1639620sez.LIZLLL == 0) {
                                if (!PadConfigUtils.LIZJ()) {
                                    NewGiftSwitchImageView newGiftSwitchImageView = lynxVideoView2.c;
                                    if (newGiftSwitchImageView != null) {
                                        newGiftSwitchImageView.setX((lynxVideoView2.getWidth() - C1621630sBy.LIZJ(12.0f)) - fLJIIIIZZ);
                                    }
                                } else {
                                    NewGiftSwitchImageView newGiftSwitchImageView2 = lynxVideoView2.c;
                                    if (newGiftSwitchImageView2 != null) {
                                        newGiftSwitchImageView2.setX((lynxVideoView2.getWidth() - C1621630sBy.LIZJ(20.0f)) - fLJIIIIZZ);
                                    }
                                }
                                NewGiftSwitchImageView newGiftSwitchImageView3 = lynxVideoView2.c;
                                if (newGiftSwitchImageView3 != null) {
                                    newGiftSwitchImageView3.setY((lynxVideoView2.getHeight() - C1621630sBy.LIZJ(136.0f)) - fLJIIIIZZ2);
                                }
                            } else {
                                NewGiftSwitchImageView newGiftSwitchImageView4 = lynxVideoView2.c;
                                float y = 0.0f;
                                if (newGiftSwitchImageView4 != null) {
                                    float f5 = (i3 / 10000.0f) * f;
                                    if (videoContainer != null) {
                                        x = videoContainer.getX();
                                    } else {
                                        x = 0.0f;
                                    }
                                    newGiftSwitchImageView4.setX((f5 + x) - lynxVideoView2.getX());
                                }
                                NewGiftSwitchImageView newGiftSwitchImageView5 = lynxVideoView2.c;
                                if (newGiftSwitchImageView5 != null) {
                                    float f6 = (c1639620sez.LIZLLL / 10000.0f) * f2;
                                    if (videoContainer != null) {
                                        y = videoContainer.getY();
                                    }
                                    newGiftSwitchImageView5.setY((f6 + y) - lynxVideoView2.getY());
                                }
                            }
                            NewGiftSwitchImageView newGiftSwitchImageView6 = lynxVideoView2.c;
                            if (newGiftSwitchImageView6 != null) {
                                newGiftSwitchImageView6.H1((int) fLJIIIIZZ, asLong, !lynxVideoView2.d, (int) fLJIIIIZZ2, c1639620sez.LIZ, c1639620sez.LIZIZ);
                            }
                            lynxVideoView2.d = true;
                            return;
                        }
                        NewGiftSwitchImageView newGiftSwitchImageView7 = lynxVideoView2.c;
                        if (newGiftSwitchImageView7 != null) {
                            newGiftSwitchImageView7.H1(0, 0L, false, 0, "", "");
                        }
                        lynxVideoView2.d = false;
                        return;
                    }
                    int iLIZIZ = C1640020sfd.LIZIZ(str2);
                    if (!TextUtils.isEmpty(c1639620sez.LIZIZ) && iLIZIZ != 0) {
                        if (c1639620sez.LIZJ == 0 && c1639620sez.LIZLLL == 0) {
                            if (!PadConfigUtils.LIZJ()) {
                                if (!C1639310seU.LIZ(iLIZIZ)) {
                                    GiftSwitchImageView giftSwitchImageView = lynxVideoView2.b;
                                    if (giftSwitchImageView != null) {
                                        giftSwitchImageView.setX((lynxVideoView2.getWidth() - C1621630sBy.LIZJ(12.0f)) - C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070bc2));
                                    }
                                } else {
                                    GiftSwitchImageView giftSwitchImageView2 = lynxVideoView2.b;
                                    if (giftSwitchImageView2 != null) {
                                        giftSwitchImageView2.setX((lynxVideoView2.getWidth() - C1621630sBy.LIZJ(12.0f)) - C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070bc1));
                                    }
                                }
                            } else if (!C1639310seU.LIZ(iLIZIZ)) {
                                GiftSwitchImageView giftSwitchImageView3 = lynxVideoView2.b;
                                if (giftSwitchImageView3 != null) {
                                    giftSwitchImageView3.setX((lynxVideoView2.getWidth() - C1621630sBy.LIZJ(20.0f)) - C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070bc2));
                                }
                            } else {
                                GiftSwitchImageView giftSwitchImageView4 = lynxVideoView2.b;
                                if (giftSwitchImageView4 != null) {
                                    giftSwitchImageView4.setX((lynxVideoView2.getWidth() - C1621630sBy.LIZJ(20.0f)) - C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070bc1));
                                }
                            }
                            GiftSwitchImageView giftSwitchImageView5 = lynxVideoView2.b;
                            if (giftSwitchImageView5 != null) {
                                giftSwitchImageView5.setY((lynxVideoView2.getHeight() - C1621630sBy.LIZJ(136.0f)) - C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070bc1));
                            }
                        } else {
                            if (!C1639310seU.LIZ(iLIZIZ)) {
                                GiftSwitchImageView giftSwitchImageView6 = lynxVideoView2.b;
                                if (giftSwitchImageView6 != null) {
                                    giftSwitchImageView6.setX(((((c1639620sez.LIZJ / 10000.0f) * f) + f3) - C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070bc2)) + C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070bc1));
                                }
                            } else {
                                GiftSwitchImageView giftSwitchImageView7 = lynxVideoView2.b;
                                if (giftSwitchImageView7 != null) {
                                    giftSwitchImageView7.setX(((c1639620sez.LIZJ / 10000.0f) * f) + f3);
                                }
                            }
                            GiftSwitchImageView giftSwitchImageView8 = lynxVideoView2.b;
                            if (giftSwitchImageView8 != null) {
                                giftSwitchImageView8.setY(((c1639620sez.LIZLLL / 10000.0f) * f2) + f4);
                            }
                        }
                        GiftSwitchImageView giftSwitchImageView9 = lynxVideoView2.b;
                        if (giftSwitchImageView9 != null) {
                            giftSwitchImageView9.Q1(iLIZIZ, asLong, c1639620sez.LIZ, c1639620sez.LIZIZ);
                        }
                        lynxVideoView2.d = true;
                        return;
                    }
                    GiftSwitchImageView giftSwitchImageView10 = lynxVideoView2.b;
                    if (giftSwitchImageView10 != null) {
                        giftSwitchImageView10.Q1(0, asLong, "", "");
                    }
                    lynxVideoView2.d = false;
                }
            }
        }
    };
    public final C1639570seu C = new InterfaceC1606650rno() { // from class: X.0seu
        @Override // X.InterfaceC1606650rno
        public final void LIZ(int i, int i2) {
        }

        @Override // X.InterfaceC1606650rno
        public final /* synthetic */ void LIZIZ(Map map) {
        }

        @Override // X.InterfaceC1606650rno
        public final void LIZJ(float f, float f2, float f3, float f4) {
        }

        @Override // X.InterfaceC1606650rno
        public final /* synthetic */ void onFirstFrame() {
        }

        @Override // X.InterfaceC1606650rno
        public final void onStop() {
            Long lValueOf;
            InterfaceC1639840sfL interfaceC1639840sfLLJ = C1635900sYz.LJ();
            if (interfaceC1639840sfLLJ != null) {
                EffectMessage effectMessage = this.LIZ.o;
                if (effectMessage != null) {
                    lValueOf = Long.valueOf(effectMessage.l);
                } else {
                    lValueOf = null;
                }
                interfaceC1639840sfLLJ.t61(lValueOf, false);
            }
        }

        @Override // X.InterfaceC1606650rno
        public final void onStart() throws JSONException {
            InterfaceC1162704Zy<C1640330sg8> interfaceC1162704ZyCl1;
            String strValueOf;
            Long lValueOf;
            BaseVideoGiftWidget baseVideoGiftWidget = this.LIZ;
            if (baseVideoGiftWidget.dataCenter == null) {
                return;
            }
            baseVideoGiftWidget.l = true;
            baseVideoGiftWidget.Fh();
            this.LIZ.dataCenter.lambda$put$1("cmd_video_gift_start", Boolean.TRUE);
            InterfaceC1639840sfL interfaceC1639840sfLLJ = C1635900sYz.LJ();
            if (interfaceC1639840sfLLJ != null) {
                EffectMessage effectMessage = this.LIZ.o;
                if (effectMessage != null) {
                    lValueOf = Long.valueOf(effectMessage.l);
                } else {
                    lValueOf = null;
                }
                interfaceC1639840sfLLJ.t61(lValueOf, true);
            }
            HashMap map = new HashMap();
            IGift iGiftLJFF = GiftUtilsKt.LJFF(this.LIZ.o);
            EffectMessage effectMessage2 = this.LIZ.o;
            if (effectMessage2 != null) {
                Intrinsics.checkNotNull(effectMessage2);
                map.put("id", String.valueOf(effectMessage2.l));
                if (iGiftLJFF != null) {
                    strValueOf = String.valueOf(iGiftLJFF.getDiamondCount());
                } else {
                    strValueOf = "0";
                }
                map.put("price", strValueOf);
            }
            EffectMessage effectMessage3 = this.LIZ.o;
            if (effectMessage3 != null) {
                C1639090se8.LJ.LIZJ.LJFF(Long.valueOf(effectMessage3.a), "onPlayAction start");
                C1642800sk7.LJJI(effectMessage3.a, "onPlayAction onStart", false);
            }
            GiftContext giftContextLIZIZ = C1644670sn8.LIZIZ();
            if (giftContextLIZIZ != null && (interfaceC1162704ZyCl1 = giftContextLIZIZ.cl1()) != null) {
                interfaceC1162704ZyCl1.setValue(new C1640330sg8("gift_lynx", iGiftLJFF));
            }
            ((InterfaceC1640900sh3) C658270Pl8.LIZ(InterfaceC1640900sh3.class)).onModuleStart("gift_lynx", map);
            C1132004Od c1132004Od = C1132004Od.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ShowVideoGift-");
            sb.append(this.LIZ.xh());
            StringBuilderCache.release(sb);
            this.LIZ.getLifecycle();
            this.LIZ.getContext();
            c1132004Od.getClass();
        }

        @Override // X.InterfaceC1606650rno
        public final void onEnd() throws JSONException {
            String str;
            InterfaceC1162704Zy<C1640330sg8> interfaceC1162704ZyCl1;
            InterfaceC1162204Zt<Boolean> interfaceC1162204ZtJl1;
            InterfaceC1162204Zt<Integer> interfaceC1162204ZtAl1;
            InterfaceC1162704Zy<C1639730sfA> interfaceC1162704ZyEl1;
            Long lValueOf;
            DataCenter dataCenter = this.LIZ.dataCenter;
            if (dataCenter != null) {
                dataCenter.lambda$put$1("cmd_video_gift_start", Boolean.FALSE);
            }
            InterfaceC1639840sfL interfaceC1639840sfLLJ = C1635900sYz.LJ();
            if (interfaceC1639840sfLLJ != null) {
                EffectMessage effectMessage = this.LIZ.o;
                if (effectMessage != null) {
                    lValueOf = Long.valueOf(effectMessage.l);
                } else {
                    lValueOf = null;
                }
                interfaceC1639840sfLLJ.t61(lValueOf, false);
            }
            EffectMessage effectMessage2 = this.LIZ.o;
            if (effectMessage2 != null) {
                InterfaceC1639040se3 interfaceC1639040se3 = C1639090se8.LJ.LIZJ;
                Long lValueOf2 = Long.valueOf(effectMessage2.a);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onPlayAction onEnd giftId:");
                sb.append(effectMessage2.l);
                sb.append(" effectId:");
                sb.append(effectMessage2.b);
                interfaceC1639040se3.LJI(lValueOf2, StringBuilderCache.release(sb));
                C1642800sk7.LJJI(effectMessage2.a, "effect_play_end", true);
                C1640740sgn.LIZ.onAssetMessagePlayEndEvent(effectMessage2, ((InterfaceC1486810ogW) C1486800ogV.LIZ(InterfaceC1486810ogW.class)).getCurrentUser().getIdString());
            }
            ((InterfaceC1640900sh3) C658270Pl8.LIZ(InterfaceC1640900sh3.class)).onModuleStop("gift_lynx");
            this.LIZ.l = false;
            GiftContext giftContextLIZIZ = C1644670sn8.LIZIZ();
            if (giftContextLIZIZ != null && (interfaceC1162704ZyEl1 = giftContextLIZIZ.el1()) != null) {
                interfaceC1162704ZyEl1.setValue(new C1639730sfA(0));
            }
            GiftContext giftContextLIZIZ2 = C1644670sn8.LIZIZ();
            if (giftContextLIZIZ2 != null && (interfaceC1162204ZtAl1 = giftContextLIZIZ2.Al1()) != null) {
                interfaceC1162204ZtAl1.setValue(0);
            }
            GiftContext giftContextLIZIZ3 = C1644670sn8.LIZIZ();
            if (giftContextLIZIZ3 != null && (interfaceC1162204ZtJl1 = giftContextLIZIZ3.Jl1()) != null) {
                interfaceC1162204ZtJl1.setValue(Boolean.FALSE);
            }
            GiftContext giftContextLIZIZ4 = C1644670sn8.LIZIZ();
            if (giftContextLIZIZ4 != null && (interfaceC1162704ZyCl1 = giftContextLIZIZ4.cl1()) != null) {
                interfaceC1162704ZyCl1.setValue(null);
            }
            BaseVideoGiftWidget baseVideoGiftWidget = this.LIZ;
            baseVideoGiftWidget.Oh(baseVideoGiftWidget.o);
            this.LIZ.Lg();
            BaseVideoGiftWidget baseVideoGiftWidget2 = this.LIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("ShowVideoGift-");
            sb2.append(this.LIZ.xh());
            StringBuilderCache.release(sb2);
            EffectMessage effectMessage3 = this.LIZ.o;
            if (effectMessage3 != null) {
                Intrinsics.checkNotNull(effectMessage3);
                str = effectMessage3.n;
            } else {
                str = "";
            }
            baseVideoGiftWidget2.Bh(str);
            this.LIZ.Ch(true);
        }
    };
    public final C1639720sf9 D = new InterfaceC1640440sgJ() { // from class: X.0sf9
        @Override // X.InterfaceC1640440sgJ
        public final void onProgress(long j) {
            Integer numValueOf;
            VideoGiftView videoGiftView = this.LIZ.e;
            if (videoGiftView != null && (numValueOf = Integer.valueOf(videoGiftView.getDuration())) != null && numValueOf.intValue() != 0 && j >= (numValueOf.intValue() / 2) - 25 && j <= (numValueOf.intValue() / 2) + 25) {
                this.LIZ.Ch(false);
            }
        }
    };
    public final C1639540ser E = new InterfaceC1606650rno() { // from class: X.0ser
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
        public final void onEnd() {
            String str;
            InterfaceC1162704Zy<C1640330sg8> interfaceC1162704ZyCl1;
            Long lValueOf;
            VideoGiftView videoGiftView = this.LIZ.e;
            if (videoGiftView != null) {
                videoGiftView.d.setVisibility(8);
                videoGiftView.l = false;
            }
            DataCenter dataCenter = this.LIZ.dataCenter;
            if (dataCenter != null) {
                dataCenter.lambda$put$1("cmd_video_gift_start", Boolean.FALSE);
            }
            InterfaceC1639840sfL interfaceC1639840sfLLJ = C1635900sYz.LJ();
            if (interfaceC1639840sfLLJ != null) {
                EffectMessage effectMessage = this.LIZ.o;
                if (effectMessage != null) {
                    lValueOf = Long.valueOf(effectMessage.l);
                } else {
                    lValueOf = null;
                }
                interfaceC1639840sfLLJ.t61(lValueOf, false);
            }
            EffectMessage effectMessage2 = this.LIZ.o;
            if (effectMessage2 != null) {
                InterfaceC1639040se3 interfaceC1639040se3 = C1639090se8.LJ.LIZJ;
                Long lValueOf2 = Long.valueOf(effectMessage2.a);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onPlayAction onEnd giftId:");
                sb.append(effectMessage2.l);
                sb.append(" effectId:");
                sb.append(effectMessage2.b);
                interfaceC1639040se3.LJI(lValueOf2, StringBuilderCache.release(sb));
            }
            ((InterfaceC1640900sh3) C658270Pl8.LIZ(InterfaceC1640900sh3.class)).onModuleStop("gift_mp4");
            BaseVideoGiftWidget baseVideoGiftWidget = this.LIZ;
            baseVideoGiftWidget.l = false;
            baseVideoGiftWidget.x = false;
            baseVideoGiftWidget.z = new PointF(-1.0f, -1.0f);
            GiftContext giftContextLIZIZ = C1644670sn8.LIZIZ();
            if (giftContextLIZIZ != null && (interfaceC1162704ZyCl1 = giftContextLIZIZ.cl1()) != null) {
                interfaceC1162704ZyCl1.setValue(null);
            }
            LIZLLL(false, true);
            BaseVideoGiftWidget baseVideoGiftWidget2 = this.LIZ;
            baseVideoGiftWidget2.Oh(baseVideoGiftWidget2.o);
            this.LIZ.Lg();
            BaseVideoGiftWidget baseVideoGiftWidget3 = this.LIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("ShowVideoGift-");
            sb2.append(this.LIZ.xh());
            StringBuilderCache.release(sb2);
            EffectMessage effectMessage3 = this.LIZ.o;
            if (effectMessage3 != null) {
                Intrinsics.checkNotNull(effectMessage3);
                str = effectMessage3.n;
            } else {
                str = "";
            }
            baseVideoGiftWidget3.Bh(str);
            this.LIZ.Ch(true);
        }

        @Override // X.InterfaceC1606650rno
        public final void onStop() {
            InterfaceC1162704Zy<C1640330sg8> interfaceC1162704ZyCl1;
            Long lValueOf;
            DataCenter dataCenter = this.LIZ.dataCenter;
            if (dataCenter != null) {
                dataCenter.lambda$put$1("cmd_video_gift_start", Boolean.FALSE);
            }
            InterfaceC1639840sfL interfaceC1639840sfLLJ = C1635900sYz.LJ();
            if (interfaceC1639840sfLLJ != null) {
                EffectMessage effectMessage = this.LIZ.o;
                if (effectMessage != null) {
                    lValueOf = Long.valueOf(effectMessage.l);
                } else {
                    lValueOf = null;
                }
                interfaceC1639840sfLLJ.t61(lValueOf, false);
            }
            EffectMessage effectMessage2 = this.LIZ.o;
            if (effectMessage2 != null) {
                InterfaceC1639040se3 interfaceC1639040se3 = C1639090se8.LJ.LIZJ;
                Long lValueOf2 = Long.valueOf(effectMessage2.a);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onPlayAction onStop giftId:");
                sb.append(effectMessage2.l);
                sb.append(" effectId:");
                sb.append(effectMessage2.b);
                interfaceC1639040se3.LJI(lValueOf2, StringBuilderCache.release(sb));
            }
            BaseVideoGiftWidget baseVideoGiftWidget = this.LIZ;
            baseVideoGiftWidget.l = false;
            baseVideoGiftWidget.x = false;
            baseVideoGiftWidget.z = new PointF(-1.0f, -1.0f);
            GiftContext giftContextLIZIZ = C1644670sn8.LIZIZ();
            if (giftContextLIZIZ != null && (interfaceC1162704ZyCl1 = giftContextLIZIZ.cl1()) != null) {
                interfaceC1162704ZyCl1.setValue(null);
            }
            LIZLLL(false, true);
            ((InterfaceC1640900sh3) C658270Pl8.LIZ(InterfaceC1640900sh3.class)).onModuleStop("gift_mp4");
            C1132004Od c1132004Od = C1132004Od.LIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("ShowVideoGift-");
            sb2.append(this.LIZ.xh());
            StringBuilderCache.release(sb2);
            c1132004Od.getClass();
            this.LIZ.getClass();
            VideoGiftView videoGiftView = this.LIZ.e;
            if (videoGiftView != null) {
                videoGiftView.d.setVisibility(8);
                videoGiftView.l = false;
            }
        }

        @Override // X.InterfaceC1606650rno
        public final void onStart() {
            EffectMessage effectMessage;
            InterfaceC1162704Zy<C1640330sg8> interfaceC1162704ZyCl1;
            String strValueOf;
            Long lValueOf;
            BaseVideoGiftWidget baseVideoGiftWidget = this.LIZ;
            if (baseVideoGiftWidget.e != null && baseVideoGiftWidget.dataCenter != null) {
                baseVideoGiftWidget.Fh();
                this.LIZ.dataCenter.lambda$put$1("cmd_video_gift_start", Boolean.TRUE);
                InterfaceC1639840sfL interfaceC1639840sfLLJ = C1635900sYz.LJ();
                if (interfaceC1639840sfLLJ != null) {
                    EffectMessage effectMessage2 = this.LIZ.o;
                    if (effectMessage2 != null) {
                        lValueOf = Long.valueOf(effectMessage2.l);
                    } else {
                        lValueOf = null;
                    }
                    interfaceC1639840sfLLJ.t61(lValueOf, true);
                }
                HashMap map = new HashMap();
                IGift iGiftLJFF = GiftUtilsKt.LJFF(this.LIZ.o);
                EffectMessage effectMessage3 = this.LIZ.o;
                if (effectMessage3 != null) {
                    Intrinsics.checkNotNull(effectMessage3);
                    map.put("id", String.valueOf(effectMessage3.l));
                    if (iGiftLJFF != null) {
                        strValueOf = String.valueOf(iGiftLJFF.getDiamondCount());
                    } else {
                        strValueOf = "0";
                    }
                    map.put("price", strValueOf);
                }
                EffectMessage effectMessage4 = this.LIZ.o;
                if (effectMessage4 != null) {
                    C1639090se8.LJ.LIZJ.LJFF(Long.valueOf(effectMessage4.a), "onPlayAction start");
                }
                GiftContext giftContextLIZIZ = C1644670sn8.LIZIZ();
                if (giftContextLIZIZ != null && (interfaceC1162704ZyCl1 = giftContextLIZIZ.cl1()) != null) {
                    interfaceC1162704ZyCl1.setValue(new C1640330sg8("gift_mp4", iGiftLJFF));
                }
                ((InterfaceC1640900sh3) C658270Pl8.LIZ(InterfaceC1640900sh3.class)).onModuleStart("gift_mp4", map);
                BaseVideoGiftWidget baseVideoGiftWidget2 = this.LIZ;
                if (baseVideoGiftWidget2.i != null && (effectMessage = baseVideoGiftWidget2.o) != null) {
                    C1640010sfc.LIZ(effectMessage);
                }
                VideoGiftView videoGiftView = this.LIZ.e;
                if (videoGiftView != null) {
                    videoGiftView.setVisibility(0);
                }
                VideoGiftView videoGiftView2 = this.LIZ.e;
                if (videoGiftView2 != null) {
                    if (C1646440spz.LJIIIZ().LIZJ()) {
                        if (videoGiftView2.l) {
                            videoGiftView2.d.setVisibility(0);
                        } else {
                            videoGiftView2.d.setVisibility(8);
                        }
                    } else if (!videoGiftView2.c.k) {
                        Disposable disposable = videoGiftView2.k;
                        if (disposable != null) {
                            disposable.dispose();
                        }
                        Observable<Long> observableTimer = Observable.timer(300L, TimeUnit.MILLISECONDS);
                        C1637570sbg c1637570sbg = RxUtil.LIZ;
                        videoGiftView2.k = observableTimer.compose(new C945080aal()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS119S0100000_32(videoGiftView2, 204));
                    }
                }
                VideoGiftView videoGiftView3 = this.LIZ.e;
                if (videoGiftView3 != null) {
                    videoGiftView3.LIZLLL();
                }
                LIZLLL(true, false);
                ((InterfaceC1640900sh3) C658270Pl8.LIZ(InterfaceC1640900sh3.class)).monitorPerformance("show_video_gift");
                C1132004Od c1132004Od = C1132004Od.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("ShowVideoGift-");
                sb.append(this.LIZ.xh());
                StringBuilderCache.release(sb);
                this.LIZ.getLifecycle();
                this.LIZ.getContext();
                c1132004Od.getClass();
                this.LIZ.Rh(null, null, null);
                return;
            }
            String str = baseVideoGiftWidget.b;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("PlayerAction onStart err: mVideoGiftView ");
            sb2.append(this.LIZ.e);
            sb2.append("  dataCenter : ");
            sb2.append(this.LIZ.dataCenter);
            C1638910sdq.LIZIZ(str, StringBuilderCache.release(sb2));
        }

        public final void LIZLLL(boolean z, boolean z2) {
            String idString;
            EffectMessage effectMessage = this.LIZ.o;
            if (effectMessage != null) {
                Intrinsics.checkNotNull(effectMessage);
                if (effectMessage.i != null) {
                    EffectMessage effectMessage2 = this.LIZ.o;
                    Intrinsics.checkNotNull(effectMessage2);
                    IBaseUser iBaseUser = effectMessage2.i;
                    if (iBaseUser != null) {
                        idString = iBaseUser.getIdString();
                    } else {
                        idString = null;
                    }
                    if (Intrinsics.areEqual(idString, ((InterfaceC1486810ogW) C1486800ogV.LIZ(InterfaceC1486810ogW.class)).getCurrentUser().getIdString())) {
                        ((InterfaceC1639870sfO) C658270Pl8.LIZ(InterfaceC1639870sfO.class)).AK0(z, z2, this.LIZ.o);
                    }
                }
            }
        }

        @Override // X.InterfaceC1606650rno
        public final void LIZJ(float f, float f2, float f3, float f4) {
            C1639620sez c1639620sez;
            VideoGiftView videoGiftView = this.LIZ.e;
            if (videoGiftView != null) {
                Intrinsics.checkNotNull(videoGiftView);
                C2354491GzM c2354491GzMLIZ = C1640020sfd.LIZ(videoGiftView.g);
                if (c2354491GzMLIZ != null && (c1639620sez = c2354491GzMLIZ.LJIILIIL) != null) {
                    int iLIZIZ = C1640020sfd.LIZIZ(videoGiftView.g);
                    if (C1646440spz.LJIIIZ().LIZJ()) {
                        if (iLIZIZ != 0) {
                            if (!TextUtils.isEmpty(c1639620sez.LIZIZ) && !TextUtils.isEmpty(c1639620sez.LIZ)) {
                                float fLJIIIIZZ = (c1639620sez.LJ / 10000.0f) * f;
                                if (fLJIIIIZZ == 0.0f) {
                                    fLJIIIIZZ = C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070bc1);
                                }
                                float fLJIIIIZZ2 = (c1639620sez.LJFF / 10000.0f) * f2;
                                if (fLJIIIIZZ2 == 0.0f) {
                                    fLJIIIIZZ2 = C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070bc1);
                                }
                                int i = c1639620sez.LIZJ;
                                if (i == 0 && c1639620sez.LIZLLL == 0) {
                                    if (!PadConfigUtils.LIZJ()) {
                                        videoGiftView.d.setX((videoGiftView.getWidth() - C1621630sBy.LIZJ(12.0f)) - fLJIIIIZZ);
                                    } else {
                                        videoGiftView.d.setX((videoGiftView.getWidth() - C1621630sBy.LIZJ(20.0f)) - fLJIIIIZZ);
                                    }
                                    videoGiftView.d.setY((videoGiftView.getHeight() - C1621630sBy.LIZJ(136.0f)) - fLJIIIIZZ2);
                                } else {
                                    videoGiftView.d.setX((((i / 10000.0f) * f) + videoGiftView.getVideoContainer().getX()) - videoGiftView.getX());
                                    videoGiftView.d.setY((((c1639620sez.LIZLLL / 10000.0f) * f2) + videoGiftView.getVideoContainer().getY()) - videoGiftView.getY());
                                }
                                videoGiftView.d.H1((int) fLJIIIIZZ, videoGiftView.n, !videoGiftView.l, (int) fLJIIIIZZ2, c1639620sez.LIZ, c1639620sez.LIZIZ);
                                videoGiftView.l = true;
                            } else {
                                videoGiftView.d.H1(0, videoGiftView.n, false, 0, "", "");
                                videoGiftView.l = false;
                            }
                        }
                    } else if (!TextUtils.isEmpty(c2354491GzMLIZ.LJIILIIL.LIZIZ) && iLIZIZ != 0) {
                        if (c1639620sez.LIZJ == 0 && c1639620sez.LIZLLL == 0) {
                            if (!PadConfigUtils.LIZJ()) {
                                if (!C1639310seU.LIZ(iLIZIZ)) {
                                    videoGiftView.c.setX((videoGiftView.getWidth() - C1621630sBy.LIZJ(12.0f)) - C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070bc2));
                                } else {
                                    videoGiftView.c.setX((videoGiftView.getWidth() - C1621630sBy.LIZJ(12.0f)) - C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070bc1));
                                }
                            } else if (!C1639310seU.LIZ(iLIZIZ)) {
                                videoGiftView.c.setX((videoGiftView.getWidth() - C1621630sBy.LIZJ(20.0f)) - C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070bc2));
                            } else {
                                videoGiftView.c.setX((videoGiftView.getWidth() - C1621630sBy.LIZJ(20.0f)) - C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070bc1));
                            }
                            videoGiftView.c.setY((videoGiftView.getHeight() - C1621630sBy.LIZJ(136.0f)) - C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070bc1));
                        } else {
                            if (!C1639310seU.LIZ(iLIZIZ)) {
                                videoGiftView.c.setX(((((c1639620sez.LIZJ / 10000.0f) * f) + f3) - C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070bc2)) + C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070bc1));
                            } else {
                                videoGiftView.c.setX(((c1639620sez.LIZJ / 10000.0f) * f) + f3);
                            }
                            videoGiftView.c.setY(((c1639620sez.LIZLLL / 10000.0f) * f2) + f4);
                        }
                        videoGiftView.c.Q1(iLIZIZ, videoGiftView.n, c1639620sez.LIZ, c1639620sez.LIZIZ);
                        videoGiftView.l = true;
                    } else {
                        videoGiftView.c.Q1(0, videoGiftView.n, "", "");
                        videoGiftView.l = false;
                    }
                }
                this.LIZ.z = new PointF(f, f2);
            }
        }
    };
    public final C1640060sfh F = new InterfaceC2354451GzI() { // from class: X.0sfh
        /* JADX WARN: Removed duplicated region for block: B:42:0x013d  */
        /* JADX WARN: Removed duplicated region for block: B:47:0x015f  */
        /* JADX WARN: Removed duplicated region for block: B:56:0x01a2  */
        /* JADX WARN: Removed duplicated region for block: B:60:0x01aa A[PHI: r29
          0x01aa: PHI (r29v1 boolean) = (r29v0 boolean), (r29v3 boolean) binds: [B:58:0x01a7, B:38:0x012b] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Removed duplicated region for block: B:81:0x01f4  */
        /* JADX WARN: Removed duplicated region for block: B:87:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
        @Override // X.InterfaceC2354451GzI
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void LIZ(int r33, int r34, java.lang.String r35, java.lang.String r36, boolean r37) throws org.json.JSONException {
            /*
                Method dump skipped, instructions count: 526
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: X.C1640060sfh.LIZ(int, int, java.lang.String, java.lang.String, boolean):void");
        }
    };
    public final C1639580sev G = new InterfaceC2354451GzI() { // from class: X.0sev
        @Override // X.InterfaceC2354451GzI
        public final void LIZ(int i, int i2, String str, String str2, boolean z) throws JSONException {
            C1639700sf7 c1639700sf7 = this.LIZ.u;
            if (c1639700sf7 != null) {
                boolean z2 = C1641790siU.LIZ;
                boolean z3 = c1639700sf7.LIZIZ;
                boolean z4 = c1639700sf7.LIZJ;
                String url = c1639700sf7.LIZ;
                JsonObject jsonObject = c1639700sf7.LJFF;
                Intrinsics.checkNotNullParameter(url, "url");
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("enable_audio", Integer.valueOf(z3 ? 1 : 0));
                linkedHashMap.put("enable_vibrate", Integer.valueOf(z4 ? 1 : 0));
                linkedHashMap.put("url", url);
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                String str3 = "";
                if (jsonObject != null) {
                    try {
                        Set<String> setKeySet = jsonObject.keySet();
                        if (setKeySet != null) {
                            for (String str4 : setKeySet) {
                                Intrinsics.checkNotNull(str4);
                                JsonElement jsonElement = jsonObject.get(str4);
                                if (jsonElement == null) {
                                    jsonElement = "";
                                }
                                linkedHashMap2.put(str4, jsonElement);
                            }
                        }
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.li.gi.pla.co.liv270", "llyalpviplsta", "org/json/JSONException", ProfileManager.VERSION);
                        String message = e.getMessage();
                        if (message == null) {
                            message = "";
                        }
                        linkedHashMap2.put("json_error_msg", message);
                    }
                }
                if (!z) {
                    linkedHashMap.put("error_code", Integer.valueOf(i));
                    if (str2 != null) {
                        str3 = str2;
                    }
                    linkedHashMap2.put("error_msg", str3);
                    String strLIZIZ = C1640780sgr.LIZIZ("ttlive_alpha_video_player_show_status");
                    C1640980shB c1640980shB = new C1640980shB();
                    c1640980shB.LIZLLL.LIZ(EventModule.LIVE_GIFT);
                    new C406200FpX(c1640980shB.LIZ).LIZIZ(linkedHashMap);
                    new C406200FpX(c1640980shB.LIZJ).LIZIZ(linkedHashMap2);
                    InterfaceC1639920sfT interfaceC1639920sfT = (InterfaceC1639920sfT) C658270Pl8.LIZ(InterfaceC1639920sfT.class);
                    C1641780siT c1641780siT = c1640980shB.LIZLLL;
                    interfaceC1639920sfT.vi(strLIZIZ, c1641780siT.LIZLLL, c1640980shB.LIZ, c1640980shB.LIZIZ, c1640980shB.LIZJ, c1641780siT.LIZJ);
                }
                String strLIZ = C1640780sgr.LIZ("ttlive_alpha_video_player_show_status");
                C1640980shB c1640980shB2 = new C1640980shB();
                c1640980shB2.LIZLLL.LIZ(EventModule.LIVE_GIFT);
                new C406200FpX(c1640980shB2.LIZ).LIZIZ(linkedHashMap);
                new C406200FpX(c1640980shB2.LIZJ).LIZIZ(linkedHashMap2);
                InterfaceC1639920sfT interfaceC1639920sfT2 = (InterfaceC1639920sfT) C658270Pl8.LIZ(InterfaceC1639920sfT.class);
                C1641780siT c1641780siT2 = c1640980shB2.LIZLLL;
                interfaceC1639920sfT2.vi(strLIZ, c1641780siT2.LIZLLL, c1640980shB2.LIZ, c1640980shB2.LIZIZ, c1640980shB2.LIZJ, c1641780siT2.LIZJ);
            }
        }
    };

    public abstract void Ah();

    public void Dh() {
    }

    public void Eh(Throwable e) {
        Intrinsics.checkNotNullParameter(e, "e");
    }

    public void Fh() {
    }

    public abstract void Ih(IAssetMessage iAssetMessage);

    public abstract void Jh(IAssetEffectUtilMessage iAssetEffectUtilMessage);

    public abstract void Kg();

    public abstract void Kh(ILightGiftMessage iLightGiftMessage);

    public abstract void Lg();

    public abstract void Lh(InterfaceC1639940sfV interfaceC1639940sfV);

    public abstract void Mh(IGiftMessage iGiftMessage);

    public abstract void Nh();

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d42e1;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.android.logsdk.collect.data.ITrackData
    public final String getSpm() {
        return "a100.a100.a227";
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
    }

    @Override // X.AbstractC1639740sfB, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public abstract InterfaceC1639980sfZ th();

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onPause() {
        super.onPause();
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onResume() {
        super.onResume();
    }

    public final String xh() {
        VideoGiftView videoGiftView = this.e;
        if (videoGiftView != null) {
            Intrinsics.checkNotNull(videoGiftView);
            String playerType = videoGiftView.getPlayerType();
            Intrinsics.checkNotNullExpressionValue(playerType, "getPlayerType(...)");
            return playerType;
        }
        return "unknown";
    }

    public final boolean vh() {
        InterfaceC1530005s7 interfaceC1530005s7;
        MutableLiveData<Boolean> mutableLiveData;
        Boolean value;
        if (C1640800sgt.LJII().LIZ() && (interfaceC1530005s7 = this.a) != null) {
            ScopeManager.LIZ.getClass();
            C1640820sgv c1640820sgv = (C1640820sgv) ScopeManager.LJFF(interfaceC1530005s7, C1640820sgv.class);
            if (c1640820sgv != null && (mutableLiveData = c1640820sgv.d) != null && (value = mutableLiveData.getValue()) != null) {
                return value.booleanValue();
            }
            return false;
        }
        return false;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public void onUnload() {
        InterfaceC1162704Zy<C1640330sg8> interfaceC1162704ZyCl1;
        InterfaceC1645930spA interfaceC1645930spALIZ;
        Nh();
        ((InterfaceC1640900sh3) C658270Pl8.LIZ(InterfaceC1640900sh3.class)).onModuleStop("gift_mp4");
        if (this.c.F && (interfaceC1645930spALIZ = C1645910sp8.LIZ()) != null) {
            interfaceC1645930spALIZ.clear();
        }
        this.l = false;
        this.p = 0L;
        GiftContext giftContextLIZIZ = C1644670sn8.LIZIZ();
        if (giftContextLIZIZ != null && (interfaceC1162704ZyCl1 = giftContextLIZIZ.cl1()) != null) {
            interfaceC1162704ZyCl1.setValue(null);
        }
        Iterator it = ((LinkedHashMap) this.h).entrySet().iterator();
        while (it.hasNext()) {
            ((InterfaceC1639820sfJ) ((Map.Entry) it.next()).getValue()).onDestroy();
        }
        ((LinkedHashMap) this.h).clear();
        FlyMicDialog flyMicDialog = this.y;
        if (flyMicDialog != null) {
            flyMicDialog.dismiss();
        }
        C1638910sdq.LIZIZ(this.b, "baseVideoGiftWidget unload, flyDialog dismiss");
        C1626870sKQ c1626870sKQ = this.f6512t;
        if (c1626870sKQ != null) {
            c1626870sKQ.LIZ();
        }
        Disposable disposable = this.v;
        if (disposable != null) {
            disposable.dispose();
        }
        InterfaceC1530005s7 interfaceC1530005s7 = this.a;
        if (interfaceC1530005s7 != null) {
            ScopeManager.LIZ.getClass();
            C0ZNY c0zny = (C0ZNY) ScopeManager.LJFF(interfaceC1530005s7, C0ZNY.class);
            if (c0zny != null) {
                AObjectS169S0100000_32 observer = this.A;
                Intrinsics.checkNotNullParameter(observer, "observer");
                c0zny.a.removeObserver(observer);
            }
        }
    }

    public final void zh() {
        if (C1640800sgt.LJ()) {
            return;
        }
        FlyMicDialog flyMicDialog = this.y;
        if (flyMicDialog != null) {
            flyMicDialog.dismiss();
        }
        Boolean boolValueOf = null;
        this.y = null;
        if (!GiftUtilsKt.LJIILLIIL()) {
            IRoom iRoom = this.d;
            boolean z = true;
            if (iRoom == null || !iRoom.isMediaRoom()) {
                ReadOnlyProperty readOnlyProperty = C1640800sgt.LJIIZILJ;
                KProperty<?>[] kPropertyArr = C1640800sgt.LIZ;
                if (((Boolean) readOnlyProperty.getValue(null, kPropertyArr[16])).booleanValue() && C1641980sin.LJIIJ()) {
                    Activity activityLIZ = C1295704vQ.LIZ(this.context);
                    if (activityLIZ != null) {
                        FlyMicDialog flyMicDialog2 = new FlyMicDialog(activityLIZ);
                        this.y = flyMicDialog2;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(flyMicDialog2);
                        C1638910sdq.LIZIZ(this.b, "dialog启动");
                    }
                    String str = this.b;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("context is ");
                    if (getContext() != null) {
                        z = false;
                    }
                    sb.append(z);
                    C1638910sdq.LIZIZ(str, StringBuilderCache.release(sb));
                    return;
                }
                String str2 = this.b;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("setting is ");
                sb2.append(((Boolean) readOnlyProperty.getValue(null, kPropertyArr[16])).booleanValue());
                sb2.append(", isPortrait is ");
                sb2.append(C1641980sin.LJIIJ());
                C1638910sdq.LIZIZ(str2, StringBuilderCache.release(sb2));
                return;
            }
        }
        String str3 = this.b;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("isVs is ");
        sb3.append(GiftUtilsKt.LJIILLIIL());
        sb3.append(", isMediaRoom is ");
        IRoom iRoom2 = this.d;
        if (iRoom2 != null) {
            boolValueOf = Boolean.valueOf(iRoom2.isMediaRoom());
        }
        sb3.append(boolValueOf);
        C1638910sdq.LIZIZ(str3, StringBuilderCache.release(sb3));
    }

    public final void Th(EffectMessage msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        C1645650soi.LJIJJLI("临时下载该特效失败", String.valueOf(msg.l), String.valueOf(msg.a), "", msg.n);
        if (System.currentTimeMillis() - this.p > 30 * 1000) {
            this.p = System.currentTimeMillis();
            C21198317qk.LIZ(R.string.__res_0x7f11a540, 0);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.0sfC] */
    public final boolean uh(final EffectMessage msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        C1639090se8.LJ.LIZJ.LJFF(Long.valueOf(msg.a), "displayAndHidEffect");
        VideoGiftView videoGiftView = this.e;
        Intrinsics.checkNotNull(videoGiftView);
        boolean zLJ = videoGiftView.LJ(msg, new Runnable() { // from class: X.0sfC
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                BaseVideoGiftWidget baseVideoGiftWidget = this.a;
                baseVideoGiftWidget.l = false;
                baseVideoGiftWidget.Lg();
                this.a.Bh(msg.n);
            }
        });
        if (!zLJ) {
            this.l = false;
        }
        return zLJ;
    }

    public final boolean wh(int i) {
        if (C1640800sgt.LJFF() == 4) {
            if (i == 2) {
                return true;
            }
            if (C1640800sgt.LJII().LIZIZ() && i != -1) {
                return !vh();
            }
            return false;
        }
        return false;
    }

    public final void Bh(String str) {
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter == null) {
            return;
        }
        String playerType = xh();
        Intrinsics.checkNotNullParameter(playerType, "playerType");
        Boolean bool = (Boolean) dataCenter.get("data_is_anchor", (String) Boolean.FALSE);
        HashMap map = new HashMap();
        map.put("isAnchor", bool.toString());
        if (str == null) {
            str = "";
        }
        map.put("log_id", str);
        if (TextUtils.equals("TTGiftPlayerImpl", playerType) || TextUtils.equals("TTEnginePlayerImpl", playerType)) {
            map.put("ttplayer_hardcore_open", String.valueOf(C1640800sgt.LJI()));
        }
        C1132004Od.LIZ.getClass();
    }

    public final void Ch(boolean z) {
        long jCurrentTimeMillis;
        long roomId;
        long j;
        int i;
        boolean z2;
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
        IRoom iRoom = this.d;
        long j2 = 0;
        if (iRoom != null) {
            roomId = iRoom.getRoomId();
        } else {
            roomId = 0;
        }
        EffectMessage effectMessage = this.o;
        if (effectMessage != null) {
            j = effectMessage.l;
            j2 = effectMessage.b;
        } else {
            j = 0;
        }
        int i2 = (int) jCurrentTimeMillis2;
        float temperature = interfaceC1640900sh3.getTemperature();
        double fps = interfaceC1640900sh3.getFps();
        double gpuUsed = interfaceC1640900sh3.getGpuUsed();
        double cpuRate = interfaceC1640900sh3.getCpuRate();
        C1639810sfI c1639810sfI = this.s;
        if (c1639810sfI != null) {
            i = c1639810sfI.LJ;
        } else {
            i = -1;
        }
        if (c1639810sfI != null) {
            z2 = c1639810sfI.LIZJ;
        } else {
            z2 = false;
        }
        C1640740sgn.LJII(roomId, zLJII ? 1 : 0, j, j2, i2, temperature, fps, gpuUsed, cpuRate, z, i, z2);
    }

    public final void Oh(EffectMessage effectMessage) {
        Object objLJFF;
        Integer num;
        if (effectMessage == null) {
            return;
        }
        Map<Long, C1637970scK> map = effectMessage.e;
        GiftScope giftScopeLIZIZ = C1650630swk.LIZIZ();
        if (giftScopeLIZIZ != null) {
            ScopeManager.LIZ.getClass();
            objLJFF = ScopeManager.LJFF(giftScopeLIZIZ, C1641720siN.class);
        } else {
            objLJFF = null;
        }
        C1641720siN c1641720siN = (C1641720siN) objLJFF;
        if (map != null) {
            Iterator<Map.Entry<Long, C1637970scK>> it = map.entrySet().iterator();
            while (it.hasNext()) {
                Long key = it.next().getKey();
                AssetsService assetsService = this.c;
                Intrinsics.checkNotNull(key);
                String strUi = assetsService.Ui(key.longValue());
                if (strUi != null && c1641720siN != null && (num = c1641720siN.d.get(strUi)) != null) {
                    int iIntValue = num.intValue() - 1;
                    if (iIntValue <= 0) {
                        c1641720siN.d.remove(strUi);
                    } else {
                        c1641720siN.d.put(strUi, Integer.valueOf(iIntValue));
                    }
                }
            }
        }
    }

    public final void Hh(C1639700sf7 c1639700sf7) {
        FrameLayout videoContainer;
        if (c1639700sf7 == null) {
            return;
        }
        String str = this.b;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("receive event: ");
        sb.append(c1639700sf7);
        C1638910sdq.LIZ(str, StringBuilderCache.release(sb));
        if (!this.j) {
            C1638910sdq.LIZIZ(this.b, "effect switch close");
            return;
        }
        C1639580sev c1639580sev = this.G;
        this.u = c1639700sf7;
        if (this.f6512t == null) {
            this.f6512t = new C1626870sKQ();
        }
        if (c1639700sf7.LJ) {
            C1626870sKQ c1626870sKQ = this.f6512t;
            if (c1626870sKQ != null) {
                Context context = this.context;
                Intrinsics.checkNotNullExpressionValue(context, "context");
                LynxVideoView lynxVideoView = this.g;
                if (lynxVideoView != null) {
                    videoContainer = lynxVideoView.getVideoContainer();
                } else {
                    videoContainer = null;
                }
                c1626870sKQ.LIZIZ(context, videoContainer, c1639700sf7.LIZ, c1639700sf7.LIZIZ, this.B, c1639580sev);
            }
        } else {
            C1626870sKQ c1626870sKQ2 = this.f6512t;
            if (c1626870sKQ2 != null) {
                Context context2 = this.context;
                Intrinsics.checkNotNullExpressionValue(context2, "context");
                c1626870sKQ2.LIZIZ(context2, this.f, c1639700sf7.LIZ, c1639700sf7.LIZIZ, this.B, c1639580sev);
            }
        }
        Disposable disposable = this.v;
        if (disposable != null) {
            disposable.dispose();
        }
        C1639890sfQ c1639890sfQ = (C1639890sfQ) C1640800sgt.LJJII.getValue(null, C1640800sgt.LIZ[25]);
        if (c1639890sfQ.LIZIZ()) {
            Observable<Long> observableTimer = Observable.timer(c1639890sfQ.LIZ(), TimeUnit.MILLISECONDS);
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            this.v = observableTimer.compose(new C945080aal()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 380), 205));
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        IRoom iRoom;
        IRoom iRoom2;
        KVData kVData = (KVData) obj;
        if (kVData != null && !TextUtils.isEmpty(kVData.getKey()) && kVData.getData() != null) {
            String key = kVData.getKey();
            int i = 8;
            switch (key.hashCode()) {
                case -1907464197:
                    if (key.equals("cmd_gift_effect_is_open")) {
                        Object data = kVData.getData(Boolean.TRUE);
                        Intrinsics.checkNotNull(data);
                        boolean zBooleanValue = ((Boolean) data).booleanValue();
                        if (this.e != null) {
                            Sh("CMD_GIFT_EFFECT_IS_OPEN", zBooleanValue);
                            break;
                        }
                    }
                    break;
                case -1768545333:
                    if (key.equals("data_consume_next")) {
                        this.l = false;
                        this.x = false;
                        Lg();
                        break;
                    }
                    break;
                case -1203988366:
                    if (key.equals("data_room_gift_status") && (iRoom2 = this.d) != null) {
                        Intrinsics.checkNotNull(iRoom2);
                        if (iRoom2.getRoomAuthStatus() != null) {
                            ViewGroup viewGroup = this.containerView;
                            IRoom iRoom3 = this.d;
                            Intrinsics.checkNotNull(iRoom3);
                            if (iRoom3.getRoomAuthStatus().isEnableGift()) {
                                i = 0;
                            }
                            UIUtils.setViewVisibility(viewGroup, i);
                            if (this.e != null) {
                                IRoom iRoom4 = this.d;
                                Intrinsics.checkNotNull(iRoom4);
                                Sh("DATA_ROOM_GIFT_STATUS", iRoom4.getRoomAuthStatus().isEnableGift());
                                break;
                            }
                        }
                    }
                    break;
                case -138407311:
                    if (key.equals("cmd_init_gift_effect_dialog") && Intrinsics.areEqual(kVData.getData(), Boolean.TRUE)) {
                        zh();
                        break;
                    }
                    break;
                case -79017966:
                    if (key.equals("cmd_toggle_gift_video_view")) {
                        Uh("CMD_TOGGLE_GIFT_VIDEO_VIEW", !Intrinsics.areEqual(kVData.getData(Boolean.TRUE), Boolean.FALSE));
                        break;
                    }
                    break;
                case 294674590:
                    if (key.equals("data_keyboard_status_douyin")) {
                        Object data2 = kVData.getData();
                        Intrinsics.checkNotNull(data2);
                        boolean zBooleanValue2 = ((Boolean) data2).booleanValue();
                        VideoGiftView videoGiftView = this.e;
                        if (videoGiftView != null) {
                            Intrinsics.checkNotNull(videoGiftView);
                            if (!zBooleanValue2) {
                                i = 0;
                            }
                            UIUtils.setViewVisibility(null, i);
                            break;
                        }
                    }
                    break;
                case 309908432:
                    if (key.equals("data_media_introduction_showing") && (iRoom = this.d) != null) {
                        Intrinsics.checkNotNull(iRoom);
                        if (iRoom.isMediaRoom()) {
                            IRoom iRoom5 = this.d;
                            Intrinsics.checkNotNull(iRoom5);
                            if (iRoom5.getRoomAuthStatus() != null) {
                                IRoom iRoom6 = this.d;
                                Intrinsics.checkNotNull(iRoom6);
                                if (iRoom6.getRoomAuthStatus().isEnableGift()) {
                                    Object data3 = kVData.getData();
                                    Intrinsics.checkNotNull(data3);
                                    boolean zBooleanValue3 = ((Boolean) data3).booleanValue();
                                    ViewGroup viewGroup2 = this.containerView;
                                    if (!zBooleanValue3) {
                                        i = 0;
                                    }
                                    UIUtils.setViewVisibility(viewGroup2, i);
                                    if (this.e != null) {
                                        Sh("DATA_MEDIA_INTRODUCTION_SHOWING", !zBooleanValue3);
                                        break;
                                    }
                                }
                            }
                        }
                    }
                    break;
            }
        }
    }

    /* JADX WARN: Type inference failed for: r8v2, types: [X.0sXE] */
    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public void onLoad(Object[] objArr) {
        IMainGiftRoom iMainGiftRoom;
        IMainRoomOthersData others;
        C261820A7t enterGiftAnimation;
        InterfaceC1616790s4A interfaceC1616790s4A;
        PublishSubject publishSubjectOnEvent;
        InterfaceC918970Zue interfaceC918970Zue;
        InterfaceC1616790s4A interfaceC1616790s4A2;
        PublishSubject publishSubjectOnEvent2;
        InterfaceC918970Zue interfaceC918970Zue2;
        InterfaceC1616790s4A<Boolean> interfaceC1616790s4AHl1;
        PublishSubject publishSubjectOnEvent3;
        InterfaceC918970Zue interfaceC918970Zue3;
        FrameLayout frameLayout;
        if (((InterfaceC1638250scm) C658270Pl8.LIZ(InterfaceC1638250scm.class)).Ry0()) {
            return;
        }
        this.j = true;
        this.d = GiftUtilsKt.LJIIIIZZ();
        DataCenter dataCenter = this.dataCenter;
        dataCenter.observeForever("data_keyboard_status_douyin", this);
        dataCenter.observe("data_room_gift_status", this);
        dataCenter.observe("cmd_gift_effect_is_open", this);
        dataCenter.observe("data_media_introduction_showing", this);
        dataCenter.observe("cmd_toggle_gift_video_view", this);
        dataCenter.observe("cmd_init_gift_effect_dialog", this);
        dataCenter.observe("data_consume_next", this);
        this.n = (FrameLayout) findViewById(R.id._4e__res_0x7f0ac57d);
        this.e = (VideoGiftView) findViewById(R.id._4e__res_0x7f0ac57c);
        final Boolean bool = (Boolean) this.dataCenter.get("data_is_portrait", (String) Boolean.TRUE);
        VideoGiftView videoGiftView = this.e;
        if (videoGiftView != null) {
            Intrinsics.checkNotNull(bool);
            videoGiftView.setPortrait(bool.booleanValue());
        }
        final VideoGiftView videoGiftView2 = this.e;
        if (videoGiftView2 != null) {
            Context context = this.context;
            final C1639540ser c1639540ser = this.E;
            C1639720sf9 c1639720sf9 = this.D;
            InterfaceC1639980sfZ interfaceC1639980sfZ = this.r;
            C1640060sfh c1640060sfh = this.F;
            ?? r8 = new InterfaceC1606650rno() { // from class: X.0sXE
                @Override // X.InterfaceC1606650rno
                public final /* synthetic */ void LIZIZ(Map map) {
                }

                @Override // X.InterfaceC1606650rno
                public final /* synthetic */ void onFirstFrame() {
                }

                @Override // X.InterfaceC1606650rno
                public final void onStop() {
                    InterfaceC1606650rno interfaceC1606650rno = c1639540ser;
                    if (interfaceC1606650rno != null) {
                        interfaceC1606650rno.onStop();
                    }
                }

                @Override // X.InterfaceC1606650rno
                public final void onEnd() {
                    videoGiftView2.q = false;
                    InterfaceC1606650rno interfaceC1606650rno = c1639540ser;
                    if (interfaceC1606650rno != null) {
                        interfaceC1606650rno.onEnd();
                    }
                    LIZLLL(false);
                }

                @Override // X.InterfaceC1606650rno
                public final void onStart() {
                    VideoGiftView videoGiftView3 = videoGiftView2;
                    if (!videoGiftView3.q) {
                        if (((ArrayList) videoGiftView3.r).contains(Long.valueOf(videoGiftView3.s))) {
                            long j = videoGiftView2.s;
                            C1148580fsz c1148580fsz = new C1148580fsz();
                            new C1148680ft9(c1148580fsz.LIZ).LIZ("asset_id", String.valueOf(j));
                            C20936016pX c20936016pX = new C20936016pX();
                            c20936016pX.LIZIZ(LogCommon.PAGE_SOURCE_LOG);
                            c20936016pX.LIZIZ(LogCommon.ROOM);
                            ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
                            RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
                            ScopeManager.LIZ.getClass();
                            Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
                            if (objLJFF != null) {
                                ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_match_atmosphere_effect_show", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
                            } else {
                                throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
                            }
                        }
                    }
                    videoGiftView2.q = true;
                    InterfaceC1606650rno interfaceC1606650rno = c1639540ser;
                    if (interfaceC1606650rno != null) {
                        interfaceC1606650rno.onStart();
                    }
                    LIZLLL(true);
                }

                public final void LIZLLL(boolean z) {
                    C1634870sXK c1634870sXK;
                    C1634820sXF c1634820sXF;
                    EffectMessage effectMessage = videoGiftView2.f6509m;
                    if (effectMessage != null && (c1634870sXK = effectMessage.q) != null && (c1634820sXF = c1634870sXK.LIZJ) != null) {
                        IBaseUser iBaseUser = c1634820sXF.LIZLLL;
                        String str = c1634820sXF.LJ;
                        InterfaceC1604640rkZ interfaceC1604640rkZLJII = C1635900sYz.LJII();
                        if (interfaceC1604640rkZLJII != null) {
                            if (z) {
                                interfaceC1604640rkZLJII.uk().LIZJ(iBaseUser, str);
                            } else {
                                interfaceC1604640rkZLJII.uk().LIZIZ(iBaseUser, str);
                            }
                        }
                    }
                }

                @Override // X.InterfaceC1606650rno
                public final void LIZ(int i, int i2) {
                    InterfaceC1606650rno interfaceC1606650rno = c1639540ser;
                    if (interfaceC1606650rno != null) {
                        interfaceC1606650rno.LIZ(i, i2);
                    }
                }

                @Override // X.InterfaceC1606650rno
                public final void LIZJ(float f, float f2, float f3, float f4) {
                    InterfaceC1606650rno interfaceC1606650rno = c1639540ser;
                    if (interfaceC1606650rno != null) {
                        interfaceC1606650rno.LIZJ(f, f2, f3, f4);
                    }
                }
            };
            videoGiftView2.o = r8;
            videoGiftView2.h = new C1640370sgC(context, videoGiftView2.a, r8, c1639720sf9, interfaceC1639980sfZ, c1640060sfh);
        }
        if (((Boolean) C1640800sgt.LJIILL.getValue(null, C1640800sgt.LIZ[14])).booleanValue() && (frameLayout = this.n) != null) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(frameLayout, new View.OnTouchListener() { // from class: X.0sXc
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view, MotionEvent motionEvent) {
                    EffectMessage effectMessage;
                    int height;
                    if (motionEvent.getAction() == 0) {
                        BaseVideoGiftWidget baseVideoGiftWidget = this.a;
                        if (baseVideoGiftWidget.w <= 0) {
                            FrameLayout frameLayout2 = baseVideoGiftWidget.n;
                            if (frameLayout2 != null) {
                                height = frameLayout2.getHeight();
                            } else {
                                height = 0;
                            }
                            baseVideoGiftWidget.w = height;
                        }
                        if (bool.booleanValue() && this.a.l) {
                            float y = motionEvent.getY();
                            BaseVideoGiftWidget baseVideoGiftWidget2 = this.a;
                            int i = baseVideoGiftWidget2.w;
                            if (y > i / 2 && i > 0 && (effectMessage = baseVideoGiftWidget2.o) != null) {
                                long j = effectMessage.l;
                                HashMap map = new HashMap();
                                map.put("gift_id", String.valueOf(j));
                                C1148580fsz c1148580fsz = new C1148580fsz();
                                new C1148680ft9(c1148580fsz.LIZ).LIZIZ(map);
                                C20936016pX c20936016pX = new C20936016pX();
                                c20936016pX.LIZIZ(LogCommon.LIVE_SHARE_LOG);
                                c20936016pX.LIZIZ(LogCommon.ROOM);
                                C1611370rvQ c1611370rvQYP0 = ((InterfaceC1645700son) C658270Pl8.LIZ(InterfaceC1645700son.class)).yP0();
                                new C20924216nd(c1611370rvQYP0);
                                ((ArrayList) c20936016pX.LIZ).add(c1611370rvQYP0.LIZ);
                                ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
                                RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
                                ScopeManager.LIZ.getClass();
                                Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
                                if (objLJFF != null) {
                                    ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_gift_effect_show_touch", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
                                } else {
                                    throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
                                }
                            }
                        }
                    }
                    return false;
                }
            });
        }
        zh();
        try {
            EffectSDKUtils.getSdkVersion();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.gi.pla.bu.ef.w.bas198", "inefgiv", "java/lang/Throwable", ProfileManager.VERSION);
            C21223317um.LIZJ(4, this.b, "init bef gift view fail!! effect not ready", null);
        }
        FrameLayout frameLayout2 = this.n;
        if (frameLayout2 != null) {
            if (!(this.context instanceof Activity)) {
                C1638910sdq.LIZIZ(this.b, "ERROR:context is not Activity ,cannot create lynx component");
                C1642800sk7.LJIJJLI("initEffectPlayer context is not Activity");
            } else {
                Map<Integer, InterfaceC1639820sfJ> map = this.h;
                DataCenter dataCenter2 = this.dataCenter;
                Intrinsics.checkNotNullExpressionValue(dataCenter2, "dataCenter");
                Context context2 = this.context;
                Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type android.app.Activity");
                C1640680sgh c1640680sgh = new C1640680sgh(dataCenter2, frameLayout2, (Activity) context2);
                C1639570seu listener = this.C;
                Intrinsics.checkNotNullParameter(listener, "listener");
                c1640680sgh.LJI = listener;
                map.put(11, c1640680sgh);
            }
        }
        this.f = (FrameLayout) findViewById(R.id.bkl);
        Context context3 = this.context;
        Intrinsics.checkNotNullExpressionValue(context3, "context");
        LynxVideoView lynxVideoView = new LynxVideoView(context3);
        this.g = lynxVideoView;
        FrameLayout frameLayout3 = this.n;
        if (frameLayout3 != null) {
            frameLayout3.addView(lynxVideoView, -1, -1);
        }
        this.i = new C1640010sfc();
        Ah();
        Object obj = this.dataCenter.get("data_is_portrait", (String) Boolean.TRUE);
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        this.q = ((Boolean) obj).booleanValue();
        GiftContext giftContextLIZIZ = C1644670sn8.LIZIZ();
        if (giftContextLIZIZ != null && (interfaceC1616790s4AHl1 = giftContextLIZIZ.Hl1()) != null && (publishSubjectOnEvent3 = interfaceC1616790s4AHl1.onEvent()) != null && (interfaceC918970Zue3 = (InterfaceC918970Zue) publishSubjectOnEvent3.as(C1634230sWI.LJFF(this))) != null) {
            interfaceC918970Zue3.LIZ(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 378), 205));
        }
        GiftContext giftContextLIZIZ2 = C1644670sn8.LIZIZ();
        if (giftContextLIZIZ2 != null && (interfaceC1616790s4A2 = (InterfaceC1616790s4A) giftContextLIZIZ2.j.LIZ(giftContextLIZIZ2, GiftContext.p2[8])) != null && (publishSubjectOnEvent2 = interfaceC1616790s4A2.onEvent()) != null && (interfaceC918970Zue2 = (InterfaceC918970Zue) publishSubjectOnEvent2.as(C1634230sWI.LJFF(this))) != null) {
            interfaceC918970Zue2.LIZ(new AConsumerS119S0100000_32((Function1) new Function1<Boolean, Unit>() { // from class: com.bytedance.android.livesdk.gift.platform.business.effect.widget.BaseVideoGiftWidget.onLoad.2
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Boolean bool2) {
                    C1640370sgC c1640370sgC;
                    InterfaceC1640390sgE interfaceC1640390sgE;
                    boolean zBooleanValue = bool2.booleanValue();
                    BaseVideoGiftWidget baseVideoGiftWidget = BaseVideoGiftWidget.this;
                    if (baseVideoGiftWidget.l && zBooleanValue) {
                        VideoGiftView videoGiftView3 = baseVideoGiftWidget.e;
                        if (videoGiftView3 != null && (c1640370sgC = videoGiftView3.h) != null && (interfaceC1640390sgE = c1640370sgC.LJFF) != null) {
                            interfaceC1640390sgE.cancel();
                        }
                        baseVideoGiftWidget.l = false;
                        for (Map.Entry entry : ((LinkedHashMap) baseVideoGiftWidget.h).entrySet()) {
                            ((Number) entry.getKey()).intValue();
                            ((InterfaceC1639820sfJ) entry.getValue()).onCancel();
                        }
                    }
                    return Unit.INSTANCE;
                }
            }, 205));
        }
        GiftContext giftContextLIZIZ3 = C1644670sn8.LIZIZ();
        if (giftContextLIZIZ3 != null && (interfaceC1616790s4A = (InterfaceC1616790s4A) giftContextLIZIZ3.f6539X.LIZ(giftContextLIZIZ3, GiftContext.p2[57])) != null && (publishSubjectOnEvent = interfaceC1616790s4A.onEvent()) != null && (interfaceC918970Zue = (InterfaceC918970Zue) publishSubjectOnEvent.as(C1634230sWI.LJFF(this))) != null) {
            interfaceC918970Zue.LIZ(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 379), 205));
        }
        InterfaceC1530005s7 interfaceC1530005s7 = this.a;
        if (interfaceC1530005s7 != null) {
            ScopeManager.LIZ.getClass();
            C1640580sgX c1640580sgX = (C1640580sgX) ScopeManager.LJFF(interfaceC1530005s7, C1640580sgX.class);
            if (c1640580sgX != null && ((Boolean) C1640800sgt.LJJIJ.getValue(null, C1640800sgt.LIZ[31])).booleanValue() && (iMainGiftRoom = (IMainGiftRoom) c1640580sgX.i.getRoom().castToOrNull(IMainGiftRoom.class)) != null && (others = iMainGiftRoom.getOthers()) != null && (enterGiftAnimation = others.getEnterGiftAnimation()) != null) {
                int i = enterGiftAnimation.c;
                int i2 = enterGiftAnimation.d;
                Set mutableSet = CollectionsKt___CollectionsKt.toMutableSet((Set) C1649430suo.LIZIZ.getValue(null, C1649430suo.LIZ[0]));
                long jCurrentTimeMillis = System.currentTimeMillis() - (i * 86400000);
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : mutableSet) {
                    if (Long.parseLong((String) obj2) > jCurrentTimeMillis) {
                        arrayList.add(obj2);
                    }
                }
                if (arrayList.size() < i2) {
                    mutableSet.clear();
                    mutableSet.addAll(arrayList);
                    C1649430suo.LIZIZ.setValue(null, C1649430suo.LIZ[0], mutableSet);
                    IAssetMessage iAssetMessage = (IAssetMessage) ((FlexModel) C21248617yr.LIZLLL(IAssetMessage.class));
                    iAssetMessage.setAssetId(enterGiftAnimation.b);
                    ICommonMessageData iCommonMessageData = (ICommonMessageData) ((FlexModel) C21248617yr.LIZLLL(ICommonMessageData.class));
                    iCommonMessageData.setMessageId(114514L);
                    iAssetMessage.setCommonData(iCommonMessageData);
                    iAssetMessage.setFromUser(c1640580sgX.i.getUser());
                    iAssetMessage.setToUser(c1640580sgX.i.getUser());
                    c1640580sgX.j.LIZLLL(iAssetMessage);
                    boolean z = GiftEffectManager.LIZ;
                    if (!GiftEffectManager.LIZIZ(c1640580sgX.w, iAssetMessage) && !c1640580sgX.F) {
                        c1640580sgX.q.setValue(iAssetMessage);
                    }
                }
            }
        }
        InterfaceC1530005s7 interfaceC1530005s72 = this.a;
        if (interfaceC1530005s72 != null) {
            ScopeManager.LIZ.getClass();
            C0ZNY c0zny = (C0ZNY) ScopeManager.LJFF(interfaceC1530005s72, C0ZNY.class);
            if (c0zny != null) {
                AObjectS169S0100000_32 observer = this.A;
                Intrinsics.checkNotNullParameter(observer, "observer");
                c0zny.a.observe(this, observer);
            }
        }
    }

    public static void Qh(EffectMessage msg, IAssetsModel assets) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(assets, "assets");
        HashMap map = new HashMap();
        map.put("desc", "特效资源类型有误");
        map.put("asset_type", Integer.valueOf(assets.getResourceType()));
        map.put("asset_id", Long.valueOf(msg.b));
        map.put("gift_id", Long.valueOf(msg.l));
        map.put("msg_id", Long.valueOf(msg.a));
        map.put("log_id", msg.n);
        C21223317um.LIZJ(4, "ttlive_gift", map.toString(), null);
    }

    public final void Sh(String reason, boolean z) {
        FrameLayout layoutView;
        FrameLayout layoutView2;
        Intrinsics.checkNotNullParameter(reason, "reason");
        if (!z) {
            FlyMicDialog flyMicDialog = this.y;
            if (flyMicDialog != null && (layoutView2 = flyMicDialog.getLayoutView()) != null) {
                layoutView2.setVisibility(4);
            }
        } else {
            FlyMicDialog flyMicDialog2 = this.y;
            if (flyMicDialog2 != null && (layoutView = flyMicDialog2.getLayoutView()) != null) {
                layoutView.setVisibility(0);
            }
        }
        String str = this.b;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("showGiftView ");
        sb.append(z);
        sb.append(" reason:");
        sb.append(reason);
        C1638910sdq.LIZ(str, StringBuilderCache.release(sb));
        VideoGiftView videoGiftView = this.e;
        Intrinsics.checkNotNull(videoGiftView);
        videoGiftView.LIZJ(z);
    }

    public final void Uh(String reason, boolean z) {
        int i;
        Intrinsics.checkNotNullParameter(reason, "reason");
        this.j = z;
        if (!z) {
            String str = this.b;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("set canshowVideoGiftView false reason: ");
            sb.append(reason);
            C1638910sdq.LIZJ(str, StringBuilderCache.release(sb));
        } else {
            String str2 = this.b;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("set canshowVideoGiftView ");
            sb2.append(z);
            sb2.append(" consumeNextMessage reason: ");
            sb2.append(reason);
            C1638910sdq.LIZJ(str2, StringBuilderCache.release(sb2));
            Lg();
        }
        this.k = reason;
        ViewGroup viewGroup = this.containerView;
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        UIUtils.setViewVisibility(viewGroup, i);
        if (this.e != null) {
            Sh(reason, z);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x0107 A[PHI: r6
      0x0107: PHI (r6v17 java.util.Map<java.lang.String, java.lang.String>) = (r6v16 java.util.Map<java.lang.String, java.lang.String>), (r6v18 java.util.Map<java.lang.String, java.lang.String>) binds: [B:48:0x0105, B:44:0x00fd] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0134  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Jg(com.bytedance.android.livesdk.gift.effect.model.EffectMessage r12, int r13) {
        /*
            Method dump skipped, instructions count: 716
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.gift.platform.business.effect.widget.BaseVideoGiftWidget.Jg(com.bytedance.android.livesdk.gift.effect.model.EffectMessage, int):void");
    }

    public final void Ig(EffectMessage effectMessage, int i, boolean z) {
        long jLongValue;
        long jLongValue2;
        boolean z2;
        boolean zBooleanValue;
        String idString;
        boolean zContains;
        Boolean bool;
        Long l = (Long) ((HashMap) effectMessage.B).get(6);
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = 0;
        }
        Long l2 = (Long) ((HashMap) effectMessage.B).get(7);
        if (l2 != null) {
            jLongValue2 = l2.longValue();
        } else {
            jLongValue2 = 0;
        }
        long j = jLongValue2 - jLongValue;
        boolean z3 = false;
        if (effectMessage.l > 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null && (bool = (Boolean) dataCenter.get("data_is_anchor", (String) Boolean.FALSE)) != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = false;
        }
        IBaseUser iBaseUser = effectMessage.i;
        if (iBaseUser != null) {
            idString = iBaseUser.getIdString();
        } else {
            idString = null;
        }
        IBaseUser currentUser = ((InterfaceC1486810ogW) C1486800ogV.LIZ(InterfaceC1486810ogW.class)).getCurrentUser();
        List<String> list = effectMessage.A;
        if (list != null && !list.isEmpty()) {
            zContains = effectMessage.A.contains(currentUser.getIdString());
        } else {
            zContains = zBooleanValue;
        }
        boolean zAreEqual = Intrinsics.areEqual(currentUser.getIdString(), idString);
        if (!z) {
            long j2 = effectMessage.b;
            int i2 = effectMessage.f;
            long j3 = effectMessage.a;
            int i3 = effectMessage.I;
            List<SeriesPlayGiftData> list2 = effectMessage.P;
            if (list2 == null || list2.isEmpty()) {
                z3 = true;
            }
            C1635910sZ0.LIZ(j2, i2, i, j, z2, j3, i3, zContains, zAreEqual, !z3, effectMessage.l, effectMessage.u);
        }
        C1640740sgn.LIZJ(z, effectMessage.b, "", i, "", -1, null, null, null, null, zBooleanValue, zContains, zAreEqual);
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x009c  */
    /* JADX WARN: Type inference failed for: r1v1, types: [X.0sex] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Rh(final com.bytedance.android.livesdk.revenue.interact.animation.ScriptInfo r31, final com.bytedance.android.live.core.resources.IAssetsModel r32, final kotlin.jvm.functions.Function0<kotlin.Unit> r33) {
        /*
            Method dump skipped, instructions count: 251
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.gift.platform.business.effect.widget.BaseVideoGiftWidget.Rh(com.bytedance.android.livesdk.revenue.interact.animation.ScriptInfo, com.bytedance.android.live.core.resources.IAssetsModel, kotlin.jvm.functions.Function0):void");
    }
}
