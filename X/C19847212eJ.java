package X;

import O.O;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.bytedance.android.live.base.model.user.IUser;
import com.bytedance.android.live.broadcast.LiveTypeButton;
import com.bytedance.android.live.broadcast.preview.PreviewWidgetContext;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.utils.LiveImageUtils;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.model.LiveAudioBgConfig;
import com.bytedance.android.livesdkapi.depend.model.Sticker;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12eJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19847212eJ {
    public static volatile C19847212eJ LIZIZ;
    public final Map<Class<?>, C19847312eK<?>> LIZ;

    public C19847212eJ() {
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        this.LIZ = concurrentHashMap;
        concurrentHashMap.put(InterfaceC1442130nWS.class, new C19847312eK(new InterfaceC19847512eM<InterfaceC1442130nWS>() { // from class: X.12eO
            /* JADX WARN: Type inference failed for: r0v0, types: [R, X.0nbl] */
            @Override // X.InterfaceC19847512eM
            public final C19847112eI<InterfaceC1442130nWS> LIZ(C19847112eI<InterfaceC1442130nWS> c19847112eI) {
                c19847112eI.LIZ = new InterfaceC1442130nWS() { // from class: X.0nbl
                    @Override // X.InterfaceC1442130nWS
                    public final <T> T LIZ(Class<T> cls) {
                        if (C19847212eJ.LIZIZ == null) {
                            synchronized (C19847212eJ.class) {
                                if (C19847212eJ.LIZIZ == null) {
                                    C19847212eJ.LIZIZ = new C19847212eJ();
                                }
                            }
                        }
                        return (T) C19847212eJ.LIZIZ.LIZ(cls, false);
                    }
                };
                c19847112eI.LIZIZ = true;
                return c19847112eI;
            }
        }));
        concurrentHashMap.put(C1420870myA.class, new C19847312eK(new InterfaceC19847512eM<C1420870myA>() { // from class: X.12eL
            /* JADX WARN: Type inference failed for: r0v1, types: [R, X.0myA] */
            @Override // X.InterfaceC19847512eM
            public final C19847112eI<C1420870myA> LIZ(C19847112eI<C1420870myA> config) {
                Intrinsics.checkNotNullParameter(config, "config");
                config.LIZ = new C1420870myA();
                config.LIZIZ = true;
                return config;
            }
        }));
        LIZ(InterfaceC1442130nWS.class, true).getClass();
        concurrentHashMap.put(InterfaceC1444590naQ.class, new C19847312eK(new InterfaceC19847512eM<InterfaceC1444590naQ>() { // from class: X.12eN
            /* JADX WARN: Type inference failed for: r0v1, types: [R, X.0naP] */
            @Override // X.InterfaceC19847512eM
            public final C19847112eI<InterfaceC1444590naQ> LIZ(C19847112eI<InterfaceC1444590naQ> config) {
                Intrinsics.checkNotNullParameter(config, "config");
                config.LIZ = new InterfaceC1444590naQ() { // from class: X.0naP
                    @Override // X.InterfaceC1444590naQ
                    public final void LIZJ() {
                    }

                    /* JADX WARN: Type inference failed for: r0v0, types: [X.0naS] */
                    @Override // X.InterfaceC1444590naQ
                    public final C1444610naS LIZIZ() {
                        return new Object() { // from class: X.0naS
                        };
                    }

                    /* JADX WARN: Type inference failed for: r1v0, types: [X.1Ipz] */
                    @Override // X.InterfaceC1444590naQ
                    public final C2399641Ipz createStartLiveFragment() {
                        return new InterfaceC1453760npD(new C1444850naq()) { // from class: X.1Ipz
                            public final InterfaceC2399651Iq0 LIZ;

                            @Override // X.InterfaceC1453760npD
                            public final void M2() {
                            }

                            @Override // X.InterfaceC1453760npD
                            public final void C1() {
                                this.LIZ.C1();
                            }

                            @Override // X.InterfaceC1453760npD
                            public final void K2() {
                                this.LIZ.K2();
                            }

                            @Override // X.InterfaceC1453760npD
                            public final void LLJ() {
                                this.LIZ.LLJ();
                            }

                            @Override // X.InterfaceC1453760npD
                            public final void LLJI() {
                                this.LIZ.LLJI();
                            }

                            @Override // X.InterfaceC1453760npD
                            public final void LLJJIJI() {
                                this.LIZ.LLJJIJI();
                            }

                            @Override // X.InterfaceC1453760npD
                            public final void O1() {
                                this.LIZ.O1();
                            }

                            @Override // X.InterfaceC1453760npD
                            public final int getCameraType() {
                                return this.LIZ.getCameraType();
                            }

                            @Override // X.InterfaceC1453760npD
                            public final Fragment getFragment() {
                                return this.LIZ.getFragment();
                            }

                            @Override // X.InterfaceC1453760npD
                            public final void L2(C638280Otz c638280Otz) {
                                this.LIZ.X8(c638280Otz);
                            }

                            @Override // X.InterfaceC1453760npD
                            public final void LJJJLZIJ(Bundle bundle) {
                                this.LIZ.LJJJLZIJ(bundle);
                            }

                            @Override // X.InterfaceC1453760npD
                            public final void LJJLJ(HashMap<String, String> map) {
                                this.LIZ.LJJLJ(map);
                            }

                            @Override // X.InterfaceC1453760npD
                            public final void LLIIII(int i) {
                                this.LIZ.LLIIII(i);
                            }

                            @Override // X.InterfaceC1453760npD
                            public final void U1(InterfaceC639670OwE interfaceC639670OwE) {
                                this.LIZ.U1(interfaceC639670OwE);
                            }

                            @Override // X.InterfaceC1453760npD
                            public final void setBundle(Bundle bundle) {
                                this.LIZ.setBundle(bundle);
                            }

                            {
                                Intrinsics.checkNotNullParameter(startLiveFragment, "startLiveFragment");
                                this.LIZ = startLiveFragment;
                            }

                            @Override // X.InterfaceC1453760npD
                            public final void LLLLLZIL(InterfaceC1302800jtj listener) {
                                Intrinsics.checkNotNullParameter(listener, "listener");
                                this.LIZ.LLLLLZIL(listener);
                            }

                            @Override // X.InterfaceC1453760npD
                            public final void LLII(int i, Sticker sticker) {
                                this.LIZ.LLII(i, sticker);
                            }
                        };
                    }

                    @Override // X.InterfaceC1444590naQ
                    public final List<LiveTypeButton> LIZ(PreviewWidgetContext dataContext) {
                        Intrinsics.checkNotNullParameter(dataContext, "dataContext");
                        ArrayList arrayList = new ArrayList();
                        if (dataContext.gl1().getValue() == LiveMode.MEDIA) {
                            arrayList.add(LiveTypeButton.MEDIA);
                            return arrayList;
                        }
                        arrayList.add(LiveTypeButton.VIDEO);
                        if (new SSettingKey<Boolean>() { // from class: X.0naR
                            {
                                Boolean bool = Boolean.FALSE;
                                Boolean bool2 = Boolean.TRUE;
                            }
                        }.getValue().booleanValue()) {
                            arrayList.add(LiveTypeButton.AUDIO);
                        }
                        if (C1444620naT.LIZ.getValue().booleanValue()) {
                            arrayList.add(LiveTypeButton.SCREEN_SHOT);
                        }
                        arrayList.add(LiveTypeButton.THIRD_PARTY);
                        return arrayList;
                    }

                    @Override // X.InterfaceC1444590naQ
                    public final void LIZLLL(HSImageView backgroundView, LiveMode liveMode) {
                        Intrinsics.checkNotNullParameter(backgroundView, "backgroundView");
                        Intrinsics.checkNotNullParameter(liveMode, "liveMode");
                        if (backgroundView.getId() == R.id.vbn) {
                            C669140Q6j c669140Q6j = new SSettingKey<C669180Q6n>() { // from class: X.0Q6j
                                {
                                    new C669180Q6n(0, 0);
                                    new C669180Q6n(0, 0);
                                }
                            };
                            if (c669140Q6j.getValue().LIZ() || C442650HHg.LIZIZ()) {
                                if (liveMode == LiveMode.AUDIO) {
                                    backgroundView.setVisibility(0);
                                    if (C442650HHg.LIZIZ() && !c669140Q6j.getValue().LIZ()) {
                                        IUser currentUser = ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUser();
                                        Intrinsics.checkNotNullExpressionValue(currentUser, "getCurrentUser(...)");
                                        LiveImageUtils.LJIIZILJ(backgroundView, LiveAudioBgConfig.getBackgroundByUserId(C902770ZMy.LIZ.getValue(), currentUser.getIdString()), R.drawable.__res_0x7f0860af);
                                        return;
                                    }
                                    return;
                                }
                                backgroundView.setVisibility(8);
                            }
                        }
                    }
                };
                config.LIZIZ = true;
                return config;
            }
        }));
    }

    public final <T> T LIZ(final Class<T> cls, boolean z) {
        C19847312eK c19847312eK = (C19847312eK) ((ConcurrentHashMap) this.LIZ).get(cls);
        if (c19847312eK == null) {
            if (!z) {
                return null;
            }
            InterfaceC19847512eM interfaceC19847512eM = new InterfaceC19847512eM() { // from class: X.12eH
                /* JADX WARN: Type inference failed for: r0v6, types: [R, java.lang.Object] */
                @Override // X.InterfaceC19847512eM
                public final C19847112eI LIZ(C19847112eI c19847112eI) {
                    Class cls2 = cls;
                    try {
                        c19847112eI.LIZ = cls2.newInstance();
                        return c19847112eI;
                    } catch (IllegalAccessException e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.l.bro.se.liv318", "lam31pro23", "java/lang/IllegalAccessException", ProfileManager.VERSION);
                        throw new RuntimeException(O.C("Requested class isn't registered in LiveImplProvider and its nullary constructor isn't accessible: ", cls2.getName(), ".\n Forgot to register in LiveImplProvider or FlavorImplProvider?"));
                    } catch (InstantiationException e2) {
                        CatcherTrace.reportThrowable(e2, "c.b.a.l.bro.se.liv318", "lam31pro23", "java/lang/InstantiationException", ProfileManager.VERSION);
                        throw new RuntimeException(O.C("Requested class isn't registered in LiveImplProvider and doesn't have public non-param constructor: ", cls2.getName(), ".\n Forgot to register in LiveImplProvider or FlavorImplProvider?"));
                    }
                }
            };
            c19847312eK = new C19847312eK(interfaceC19847512eM);
            C19847112eI<T> c19847112eI = new C19847112eI<>();
            interfaceC19847512eM.LIZ(c19847112eI);
            c19847312eK.LIZIZ = c19847112eI;
            interfaceC19847512eM.LIZ(c19847112eI);
            c19847312eK.LIZJ = c19847112eI.LIZ;
            ((ConcurrentHashMap) this.LIZ).put(cls, c19847312eK);
        }
        C19847112eI<T> c19847112eI2 = c19847312eK.LIZIZ;
        if (c19847112eI2 == null || !c19847112eI2.LIZIZ) {
            InterfaceC19847512eM<T> interfaceC19847512eM2 = c19847312eK.LIZ;
            C19847112eI<T> c19847112eI3 = new C19847112eI<>();
            interfaceC19847512eM2.LIZ(c19847112eI3);
            c19847312eK.LIZIZ = c19847112eI3;
        }
        C19847112eI<T> c19847112eI4 = c19847312eK.LIZIZ;
        if (c19847112eI4.LIZIZ) {
            if (c19847312eK.LIZJ == null) {
                synchronized (C19847212eJ.class) {
                    if (c19847312eK.LIZJ == null) {
                        c19847312eK.LIZJ = c19847312eK.LIZIZ.LIZ;
                    }
                }
            }
            return (T) c19847312eK.LIZJ;
        }
        T t2 = c19847112eI4.LIZ;
        c19847312eK.LIZIZ = null;
        return t2;
    }
}
