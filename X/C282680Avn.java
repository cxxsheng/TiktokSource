package X;

import Y.AConsumerS268S0200000_2;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.setting.LiveInfraSettingKeys;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.tetris.layout.ViewPools;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.api.IRoomModuleService;
import com.bytedance.android.livesdk.chatroom.LiveRoomAcceleratedHolder;
import com.bytedance.android.livesdk.chatroom.distribution.preload.PreloadModelState;
import com.bytedance.android.livesdk.chatroom.event.LiveEvent;
import com.bytedance.android.livesdk.chatroom.room.core.IPreEnterRoomManager;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.common.jato.views.JatoOptDrawableCache;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.disposables.Disposable;
import java.lang.ref.WeakReference;
import java.util.Collection;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Avn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C282680Avn implements InterfaceC927350a8A {
    public final C282550Ava LIZ;
    public C282700Avp LIZIZ;
    public C282700Avp LIZJ;
    public Disposable LIZLLL;
    public final C282720Avr LJ;

    @Override // X.InterfaceC927350a8A
    public final String LIZIZ() {
        String str;
        C282700Avp c282700Avp = this.LIZJ;
        if (c282700Avp == null || (str = c282700Avp.LIZIZ) == null) {
            return "";
        }
        return str;
    }

    @Override // X.InterfaceC927350a8A
    public final boolean LJJJJL() {
        C04JT c04jtLIZJ;
        C282830Aw2.LIZ("LiveSingleDistributionController invokeBackPress");
        C282700Avp c282700Avp = this.LIZJ;
        if (c282700Avp != null && (c04jtLIZJ = c282700Avp.LIZLLL.LIZJ()) != null) {
            return c04jtLIZJ.LJJJJL();
        }
        return false;
    }

    @Override // X.InterfaceC927350a8A
    public final void init() {
        C282830Aw2.LIZ("LiveSingleDistributionController init");
        LiveRoomAcceleratedHolder.LIZ();
        C2273031DrG globalLiveLifecycle = C2273021DrF.b.getGlobalLiveLifecycle(2);
        if (globalLiveLifecycle != null) {
            globalLiveLifecycle.onEnter();
        }
    }

    @Override // X.InterfaceC927350a8A
    public final void LJJJLIIL() {
        C282830Aw2.LIZ("LiveSingleDistributionController muteLive");
        C282700Avp c282700Avp = this.LIZJ;
        if (c282700Avp != null) {
            String str = c282700Avp.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("VirtualContainer---MuteLive, roomId = ");
            String str2 = c282700Avp.LIZIZ;
            String str3 = "";
            if (str2 == null) {
                str2 = "";
            }
            sb.append(str2);
            sb.append(", uniqueKey = ");
            String str4 = c282700Avp.LJI;
            if (str4 != null) {
                str3 = str4;
            }
            sb.append(str3);
            sb.append(",hashcode = ");
            sb.append(c282700Avp.hashCode());
            ALogger.i(str, StringBuilderCache.release(sb));
            RxBus.LIZJ().LIZ(new LiveEvent(47));
        }
    }

    @Override // X.InterfaceC927350a8A
    public final void release() {
        C282830Aw2.LIZ("LiveSingleDistributionController release");
        C2273031DrG globalLiveLifecycle = C2273021DrF.b.getGlobalLiveLifecycle(2);
        if (globalLiveLifecycle != null) {
            globalLiveLifecycle.onExit();
        }
        C282700Avp c282700Avp = this.LIZIZ;
        if (c282700Avp != null) {
            c282700Avp.LIZLLL();
        }
        C282700Avp c282700Avp2 = this.LIZJ;
        if (c282700Avp2 != null) {
            c282700Avp2.LIZLLL();
        }
        C282720Avr c282720Avr = this.LJ;
        c282720Avr.getClass();
        C282830Aw2.LIZ("PreloadTaskManager directRemoveAllPreloadContainer");
        Collection<C282710Avq> collectionValues = c282720Avr.LIZJ.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        Iterator<T> it = collectionValues.iterator();
        while (it.hasNext()) {
            ((C282710Avq) it.next()).LIZ();
        }
        c282720Avr.LIZJ.clear();
        this.LIZIZ = null;
        this.LIZJ = null;
        C277260An3.LIZ();
        if (LiveInfraSettingKeys.LIVE_XML_AND_DRAWABLE_CACHE_CONFIG.getValue().LIZ()) {
            JatoOptDrawableCache.clearDrawableCache();
        }
        C187O.LIZJ().LIZIZ();
        ViewPools.INSTANCE.forceRelease();
    }

    public C282680Avn(C282550Ava initParams) {
        Intrinsics.checkNotNullParameter(initParams, "initParams");
        this.LIZ = initParams;
        this.LJ = new C282720Avr(initParams);
    }

    @Override // X.InterfaceC927350a8A
    public final boolean LJJJJLI(String uniqueKey) {
        String str;
        C282700Avp c282700Avp;
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        C282700Avp c282700Avp2 = this.LIZJ;
        if (c282700Avp2 != null) {
            str = c282700Avp2.LJI;
        } else {
            str = null;
        }
        if (!TextUtils.equals(str, uniqueKey) || (c282700Avp = this.LIZJ) == null || !c282700Avp.LIZJ()) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC927350a8A
    public final void LJJJLL(C281670AuA enterParams) {
        C282700Avp c282700Avp;
        Intrinsics.checkNotNullParameter(enterParams, "enterParams");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveSingleDistributionController stopPrePullStream roomid:");
        sb.append(enterParams.LIZLLL);
        sb.append(", uniqueKey: ");
        sb.append(enterParams.LJ);
        C282830Aw2.LIZ(StringBuilderCache.release(sb));
        C282720Avr c282720Avr = this.LJ;
        String uniqueKey = enterParams.LJ;
        c282720Avr.getClass();
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        C282710Avq c282710Avq = c282720Avr.LIZJ.get(uniqueKey);
        if (c282710Avq != null && (c282700Avp = c282710Avq.LIZLLL) != null) {
            String str = c282700Avp.LIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("VirtualContainer---stopPrePullStream, roomId = ");
            String str2 = c282700Avp.LIZIZ;
            String str3 = "";
            if (str2 == null) {
                str2 = "";
            }
            sb2.append(str2);
            sb2.append(", uniqueKey = ");
            String str4 = c282700Avp.LJI;
            if (str4 != null) {
                str3 = str4;
            }
            sb2.append(str3);
            sb2.append(",hashcode = ");
            sb2.append(c282700Avp.hashCode());
            ALogger.i(str, StringBuilderCache.release(sb2));
            C04JT c04jtLIZJ = c282700Avp.LIZLLL.LIZJ();
            if (c04jtLIZJ != null) {
                c04jtLIZJ.Td();
            }
        }
    }

    @Override // X.InterfaceC927350a8A
    public final void LJJJJZ(boolean z) {
        String str;
        C282700Avp c282700Avp;
        C282700Avp c282700Avp2;
        C04JT c04jtLIZJ;
        InterfaceC282640Avj realAction;
        InterfaceC275220Ajl currentFragment;
        InterfaceC275220Ajl realAction2;
        Fragment fragment;
        String str2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveSingleDistributionController exitLive isAsync = ");
        sb.append(z);
        sb.append(", roomId: ");
        C282700Avp c282700Avp3 = this.LIZJ;
        String str3 = "";
        if (c282700Avp3 == null || (str = c282700Avp3.LIZIZ) == null) {
            str = "";
        }
        sb.append(str);
        sb.append(", uniqueKey:");
        C282700Avp c282700Avp4 = this.LIZJ;
        if (c282700Avp4 != null && (str2 = c282700Avp4.LJI) != null) {
            str3 = str2;
        }
        sb.append(str3);
        C282830Aw2.LIZ(StringBuilderCache.release(sb));
        Disposable disposable = this.LIZLLL;
        if (disposable != null) {
            disposable.dispose();
        }
        this.LIZLLL = null;
        C282700Avp c282700Avp5 = this.LIZIZ;
        if (c282700Avp5 != null) {
            c282700Avp5.LIZLLL();
            this.LIZIZ = null;
        }
        this.LJ.LIZJ();
        C282700Avp c282700Avp6 = this.LIZJ;
        if (c282700Avp6 != null) {
            c282700Avp6.LIZ(z);
        }
        if (new SSettingKey<Boolean>() { // from class: X.0Au9
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue().booleanValue() && (c282700Avp2 = this.LIZJ) != null && (c04jtLIZJ = c282700Avp2.LIZLLL.LIZJ()) != null && (realAction = c04jtLIZJ.getRealAction()) != null && (currentFragment = realAction.getCurrentFragment()) != null && (realAction2 = currentFragment.getRealAction()) != null && (fragment = realAction2.getFragment()) != null) {
            fragment.setUserVisibleHint(false);
        }
        if (new SettingKey<Boolean>() { // from class: X.0Aw0
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue().booleanValue() && (c282700Avp = this.LIZJ) != null) {
            c282700Avp.LIZLLL();
        }
        this.LIZIZ = this.LIZJ;
        this.LIZJ = null;
    }

    @Override // X.InterfaceC927350a8A
    public final void LJJJLZIJ(C281670AuA enterParams) {
        C282700Avp c282700Avp;
        Intrinsics.checkNotNullParameter(enterParams, "enterParams");
        this.LJ.LIZIZ(enterParams.LJ);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveSingleDistributionController prePullStream roomid:");
        sb.append(enterParams.LIZLLL);
        sb.append(", uniqueKey: ");
        sb.append(enterParams.LJ);
        C282830Aw2.LIZ(StringBuilderCache.release(sb));
        C282720Avr c282720Avr = this.LJ;
        String uniqueKey = enterParams.LJ;
        c282720Avr.getClass();
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        C282710Avq c282710Avq = c282720Avr.LIZJ.get(uniqueKey);
        if (c282710Avq != null && (c282700Avp = c282710Avq.LIZLLL) != null) {
            String str = c282700Avp.LIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("VirtualContainer---prePullStream, roomId = ");
            String str2 = c282700Avp.LIZIZ;
            String str3 = "";
            if (str2 == null) {
                str2 = "";
            }
            sb2.append(str2);
            sb2.append(", uniqueKey = ");
            String str4 = c282700Avp.LJI;
            if (str4 != null) {
                str3 = str4;
            }
            sb2.append(str3);
            sb2.append(",hashcode = ");
            sb2.append(c282700Avp.hashCode());
            ALogger.i(str, StringBuilderCache.release(sb2));
            C04JT c04jtLIZJ = c282700Avp.LIZLLL.LIZJ();
            if (c04jtLIZJ != null) {
                c04jtLIZJ.prePullStream(false, "detail_scroll");
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00e5  */
    @Override // X.InterfaceC927350a8A
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJJZ(X.C281670AuA r7) {
        /*
            Method dump skipped, instructions count: 246
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C282680Avn.LJJJZ(X.0AuA):void");
    }

    @Override // X.InterfaceC927350a8A
    public final void LJJJJLL(C281670AuA enterParams) {
        C282700Avp c282700Avp;
        IPreEnterRoomManager preEnterRoomManager;
        Intrinsics.checkNotNullParameter(enterParams, "enterParams");
        boolean z = C282650Avk.LIZ;
        if (!C282650Avk.LIZ(enterParams.LIZJ.getId(), enterParams.LIZ, true)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("LiveSingleDistributionController enterLive error, view is null, roomid:");
            sb.append(enterParams.LIZLLL);
            sb.append(", uniqueKey: ");
            sb.append(enterParams.LJ);
            C282830Aw2.LIZ(StringBuilderCache.release(sb));
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("LiveSingleDistributionController enterLive roomid:");
        sb2.append(enterParams.LIZLLL);
        sb2.append(", uniqueKey: ");
        sb2.append(enterParams.LJ);
        C282830Aw2.LIZ(StringBuilderCache.release(sb2));
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("LiveSingleDistributionController doBeforeEnter , enableSplit:");
        sb3.append(this.LIZ.LIZLLL);
        sb3.append(", roomid:");
        sb3.append(enterParams.LIZLLL);
        sb3.append(", uniqueKey: ");
        sb3.append(enterParams.LJ);
        C282830Aw2.LIZ(StringBuilderCache.release(sb3));
        enterParams.LJFF.putBoolean("enable_split", this.LIZ.LIZLLL);
        IRoomModuleService iRoomModuleService = (IRoomModuleService) ServiceManager.getService(IRoomModuleService.class);
        if (iRoomModuleService != null && (preEnterRoomManager = iRoomModuleService.getPreEnterRoomManager()) != null) {
            preEnterRoomManager.preEnterRoom(Long.parseLong(enterParams.LIZLLL), enterParams.LJFF);
        }
        C282720Avr c282720Avr = this.LJ;
        String uniqueKey = enterParams.LJ;
        c282720Avr.getClass();
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        C282710Avq c282710Avq = c282720Avr.LIZJ.get(uniqueKey);
        if (c282710Avq != null) {
            c282700Avp = c282710Avq.LIZLLL;
        } else {
            c282700Avp = null;
        }
        C282710Avq c282710Avq2 = c282720Avr.LIZJ.get(uniqueKey);
        if (c282710Avq2 != null) {
            c282710Avq2.LIZJ();
        }
        c282720Avr.LIZJ.remove(uniqueKey);
        if (c282700Avp != null) {
            this.LIZJ = c282700Avp;
        } else {
            C282700Avp c282700Avp2 = new C282700Avp(this.LIZ);
            c282700Avp2.LJI = enterParams.LJ;
            this.LIZJ = c282700Avp2;
        }
        C282700Avp c282700Avp3 = this.LIZIZ;
        if (c282700Avp3 != null) {
            c282700Avp3.LIZ(false);
        }
        AConsumerS268S0200000_2 aConsumerS268S0200000_2 = new AConsumerS268S0200000_2(new WeakReference(this), new WeakReference(enterParams.LIZ), 5);
        Disposable disposable = this.LIZLLL;
        if (disposable != null) {
            disposable.dispose();
        }
        this.LIZLLL = null;
        this.LIZLLL = RxBus.LIZJ().registerCurrently(C04S5.class).subscribe(aConsumerS268S0200000_2);
        C282700Avp c282700Avp4 = this.LIZJ;
        if (c282700Avp4 != null) {
            InterfaceC281650Au8 interfaceC281650Au8 = new InterfaceC281650Au8() { // from class: X.0Avw
                @Override // X.InterfaceC281650Au8
                public final void LIZ() {
                }

                @Override // X.InterfaceC281650Au8
                public final void LIZIZ(String str) {
                    String str2;
                    C282680Avn c282680Avn = this.LIZ;
                    C282700Avp c282700Avp5 = c282680Avn.LIZIZ;
                    if (c282700Avp5 != null && !TextUtils.equals(c282700Avp5.LJI, str)) {
                        String str3 = c282700Avp5.LJI;
                        C282700Avp c282700Avp6 = c282680Avn.LIZJ;
                        if (c282700Avp6 != null) {
                            str2 = c282700Avp6.LJI;
                        } else {
                            str2 = null;
                        }
                        if (!TextUtils.equals(str3, str2)) {
                            c282700Avp5.LIZLLL();
                            c282680Avn.LIZIZ = null;
                        }
                    }
                    this.LIZ.LJ.LIZ();
                    this.LIZ.LJ.LIZJ();
                }

                @Override // X.InterfaceC281650Au8
                public final void LJIIJ(String str, String str2) {
                    String str3;
                    String str4;
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("LiveSingleDistributionController onWidgetLoaded, stage: ");
                    sb4.append(str);
                    sb4.append(" uniqueKey: ");
                    C282700Avp c282700Avp5 = this.LIZ.LIZJ;
                    if (c282700Avp5 == null || (str3 = c282700Avp5.LJI) == null) {
                        str3 = "";
                    }
                    sb4.append(str3);
                    C282830Aw2.LIZ(StringBuilderCache.release(sb4));
                    if (this.LIZ.LIZ.LJI.equals(str)) {
                        this.LIZ.LJ.LIZ();
                    }
                    if ("all".equals(str)) {
                        C282680Avn c282680Avn = this.LIZ;
                        C282700Avp c282700Avp6 = c282680Avn.LIZIZ;
                        if (c282700Avp6 != null) {
                            String str5 = c282700Avp6.LJI;
                            C282700Avp c282700Avp7 = c282680Avn.LIZJ;
                            if (c282700Avp7 != null) {
                                str4 = c282700Avp7.LJI;
                            } else {
                                str4 = null;
                            }
                            if (!TextUtils.equals(str5, str4) && !TextUtils.equals(c282700Avp6.LJI, str2)) {
                                c282700Avp6.LIZLLL();
                                c282680Avn.LIZIZ = null;
                            }
                        }
                        this.LIZ.LJ.LIZJ();
                    }
                }
            };
            String str = c282700Avp4.LIZ;
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("VirtualContainer---EnterRoom, roomId = ");
            sb4.append(enterParams.LIZLLL);
            sb4.append(", uniqueKey = ");
            String str2 = c282700Avp4.LJI;
            if (str2 == null) {
                str2 = "";
            }
            sb4.append(str2);
            sb4.append(", hashcode = ");
            sb4.append(c282700Avp4.hashCode());
            ALogger.i(str, StringBuilderCache.release(sb4));
            c282700Avp4.LIZIZ = enterParams.LIZLLL;
            C281590Au2 c281590Au2 = c282700Avp4.LJ;
            if ((c281590Au2 instanceof C281590Au2) && c281590Au2 != null) {
                c281590Au2.LJIIJ = interfaceC281650Au8;
            }
            c282700Avp4.LJFF.LIZJ(new C282920AwB(enterParams));
        }
    }

    @Override // X.InterfaceC927350a8A
    public final void LJJJJZI(String uniqueKey, boolean z) {
        String str;
        C282700Avp c282700Avp;
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveSingleDistributionController clearRoomCache uniqueKey = ");
        sb.append(uniqueKey);
        sb.append(", clearWhenNotInLive = ");
        sb.append(z);
        C282830Aw2.LIZ(StringBuilderCache.release(sb));
        C282720Avr c282720Avr = this.LJ;
        c282720Avr.getClass();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("PreloadTaskManager submitRemovePreloadContainerTask, uniqueKey:");
        sb2.append(uniqueKey);
        C282830Aw2.LIZ(StringBuilderCache.release(sb2));
        C282710Avq c282710Avq = c282720Avr.LIZJ.get(uniqueKey);
        if (c282710Avq != null) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("VirtualContainerPreloadModel createRemovePreloadContainerTask , uniqueKey: ");
            sb3.append(c282710Avq.LIZ);
            C282830Aw2.LIZ(StringBuilderCache.release(sb3));
            if (c282710Avq.LIZJ == null) {
                c282710Avq.LIZJ = new RunnableC282800Avz(c282710Avq);
            }
            c282710Avq.LJFF = PreloadModelState.PENDING_REMOVE;
        }
        if (z && (c282700Avp = this.LIZJ) != null && !c282700Avp.LIZIZ()) {
            C282700Avp c282700Avp2 = this.LIZJ;
            if (c282700Avp2 != null) {
                C281590Au2 c281590Au2 = c282700Avp2.LJ;
                if (!(c281590Au2 instanceof C281590Au2) || c281590Au2 == null || !c281590Au2.LJIILIIL) {
                    return;
                }
            } else {
                return;
            }
        }
        C282700Avp c282700Avp3 = this.LIZIZ;
        if (c282700Avp3 != null) {
            str = c282700Avp3.LJI;
        } else {
            str = null;
        }
        if (TextUtils.equals(str, uniqueKey)) {
            C282700Avp c282700Avp4 = this.LIZIZ;
            if (c282700Avp4 != null) {
                c282700Avp4.LIZLLL();
            }
            this.LIZIZ = null;
        }
        this.LJ.LIZJ();
    }
}
