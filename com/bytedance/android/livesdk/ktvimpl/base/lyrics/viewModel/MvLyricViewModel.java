package com.bytedance.android.livesdk.ktvimpl.base.lyrics.viewModel;

import X.AbstractC650230PVq;
import X.C0PV8;
import X.C0PVZ;
import X.C0PW9;
import X.C0PWC;
import X.C0PWE;
import X.C0PX7;
import X.C0PY2;
import X.C0PYA;
import X.C0PYK;
import X.C0PYP;
import X.C0PYV;
import X.C0Q6W;
import X.C1621630sBy;
import X.C293180BUj;
import X.C311420C2n;
import X.C648770PQa;
import X.C650160PVj;
import X.C650240PVr;
import X.C668970Q5s;
import X.InterfaceC1162704Zy;
import X.InterfaceC1702406ep;
import X.InterfaceC648780PQb;
import X.InterfaceC649360PSh;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.ktv.common.util.KtvSettingHelper;
import com.bytedance.android.live.ktv.common.util.KtvUtilsKt;
import com.bytedance.android.live.multilink.ktv.SongUniqueInfo;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.ktvimpl.base.KtvContext;
import com.bytedance.android.livesdk.ktvimpl.base.frame.AbsKWidgetViewModel;
import com.bytedance.android.livesdk.ktvimpl.base.lyrics.KtvMvLyricPresenter;
import com.bytedance.android.livesdk.ktvimpl.base.lyricv2.KtvListenerLyricTimer;
import com.bytedance.android.livesdk.message.model.InteractiveSongUserInfo;
import com.bytedance.android.livesdk.message.model.KtvMusic;
import com.bytedance.android.livesdk.message.model.MusicPanel;
import com.bytedance.android.livesdk.message.model.OrderInfo;
import com.bytedance.android.livesdk.user.IMiddlewareUserCenter;
import com.bytedance.android.livesdkapi.depend.message.KtvStreamSingSyncData;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes8.dex */
public final class MvLyricViewModel extends AbsKWidgetViewModel implements C0PX7 {
    public final C0PYP d;
    public boolean e;
    public KtvMvLyricPresenter f;
    public final C0PY2 g;
    public Disposable h;
    public final MutableLiveData<String[]> i;
    public final boolean j;
    public final boolean k;
    public final boolean l;

    /* renamed from: m, reason: collision with root package name */
    public C0PVZ f6701m;
    public final boolean n;
    public final Function1<C0PYA, Unit> o;

    @Override // com.bytedance.android.livesdk.ktvimpl.base.frame.AbsKWidgetViewModel
    public final void Yk1() {
    }

    public final KtvMusic cl1() {
        MusicPanel musicPanelLJ = this.d.LJ();
        if (musicPanelLJ != null) {
            return musicPanelLJ.getMusic();
        }
        return null;
    }

    public final String getCurrentUserId() {
        IMiddlewareUserCenter iMiddlewareUserCenterUser;
        String currentUserIdStr;
        IMiddlewareUserService iMiddlewareUserService = (IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class);
        if (iMiddlewareUserService != null && (iMiddlewareUserCenterUser = iMiddlewareUserService.user()) != null && (currentUserIdStr = iMiddlewareUserCenterUser.getCurrentUserIdStr()) != null) {
            return currentUserIdStr;
        }
        return "";
    }

    public final void gl1() {
        KtvMvLyricPresenter ktvMvLyricPresenter = this.f;
        if (ktvMvLyricPresenter != null) {
            ktvMvLyricPresenter.LJ();
        }
        C0PY2 c0py2 = this.g;
        if (c0py2 != null) {
            c0py2.LJII = -1L;
            C0PY2.LIZ(c0py2);
        }
        C0PY2 c0py22 = this.g;
        if (c0py22 != null) {
            c0py22.LJIIZILJ = null;
        }
    }

    @Override // com.bytedance.android.livesdk.ktvimpl.base.frame.AbsKWidgetViewModel, androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        gl1();
        KtvMvLyricPresenter ktvMvLyricPresenter = this.f;
        if (ktvMvLyricPresenter != null) {
            ktvMvLyricPresenter.LJ();
            if (((Boolean) KtvSettingHelper.LLIIII.getValue()).booleanValue()) {
                KtvListenerLyricTimer ktvListenerLyricTimer = ktvMvLyricPresenter.n;
                if (ktvListenerLyricTimer != null) {
                    ktvListenerLyricTimer.LIZIZ = null;
                }
                ktvMvLyricPresenter.n = null;
            }
            ktvMvLyricPresenter.k.dispose();
        }
        C0PY2 c0py2 = this.g;
        if (c0py2 != null) {
            c0py2.LJIIZILJ = null;
        }
    }

    @Override // X.C0PX7
    public final void mJ(KtvStreamSingSyncData syncData) {
        Intrinsics.checkNotNullParameter(syncData, "syncData");
    }

    @Override // X.C0PX7
    public final void mT0(Function0<Unit> clearListener) {
        Intrinsics.checkNotNullParameter(clearListener, "clearListener");
    }

    @Override // X.C0PX7
    public final void Ir(List<MusicPanel> list) {
        C0PW9 c0pw9;
        C0PY2 c0py2 = this.g;
        if (c0py2 != null) {
            c0py2.LJFF(list);
        }
        C0PVZ c0pvz = this.f6701m;
        if ((c0pvz instanceof C0PWE) && (c0pw9 = (C0PW9) c0pvz) != null) {
            bl1(c0pw9.LIZIZ.getMusic());
        }
    }

    @Override // X.C0PX7
    public final void ad(C650240PVr result) {
        C0PV8 c0pv8;
        Intrinsics.checkNotNullParameter(result, "result");
        AbstractC650230PVq abstractC650230PVq = result.LIZIZ;
        if ((abstractC650230PVq instanceof C0PV8) && (c0pv8 = (C0PV8) abstractC650230PVq) != null) {
            dl1(c0pv8);
        }
    }

    public final boolean fl1(KtvMusic music) {
        String idString;
        InteractiveSongUserInfo interactiveSongUserInfo;
        Intrinsics.checkNotNullParameter(music, "music");
        String currentUserId = getCurrentUserId();
        OrderInfo orderInfoLJJ = music.LJJ();
        if (orderInfoLJJ == null || (interactiveSongUserInfo = orderInfoLJJ.topUser) == null || (idString = interactiveSongUserInfo.getIdString()) == null) {
            idString = "";
        }
        return Intrinsics.areEqual(currentUserId, idString);
    }

    public MvLyricViewModel(C0PYP lyricContext) {
        C0PY2 c0py2;
        Intrinsics.checkNotNullParameter(lyricContext, "lyricContext");
        this.d = lyricContext;
        if (KtvSettingHelper.LJIJ()) {
            KtvContext ktvContextLIZ = lyricContext.LIZ();
            if (ktvContextLIZ != null) {
                c0py2 = ktvContextLIZ.f;
            } else {
                c0py2 = null;
            }
        } else {
            c0py2 = new C0PY2(lyricContext.LIZ());
        }
        this.g = c0py2;
        this.i = new MutableLiveData<>();
        this.j = C0Q6W.LJJLI();
        ReadOnlyProperty readOnlyProperty = C668970Q5s.S;
        KProperty<?>[] kPropertyArr = C668970Q5s.LIZ;
        this.k = ((Boolean) readOnlyProperty.getValue(null, kPropertyArr[277])).booleanValue();
        this.l = ((Boolean) C0Q6W.Y0.getValue(null, C0Q6W.LIZ[334])).booleanValue();
        this.n = ((Boolean) C668970Q5s.R.getValue(null, kPropertyArr[276])).booleanValue();
        ALambdaS899S0100000_15 aLambdaS899S0100000_15 = new ALambdaS899S0100000_15(this, 478);
        this.o = aLambdaS899S0100000_15;
        lyricContext.LJI(this);
        if (c0py2 != null) {
            c0py2.LJIIZILJ = aLambdaS899S0100000_15;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:76:0x00d0, code lost:
    
        r6 = false;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void al1(X.C0PWA r10) {
        /*
            r9 = this;
            com.bytedance.android.livesdk.message.model.MusicPanel r0 = r10.LIZIZ()
            r2 = 0
            if (r0 == 0) goto L78
            com.bytedance.android.livesdk.message.model.KtvMusic r8 = r0.getMusic()
        Lb:
            com.bytedance.android.livesdk.message.model.KtvMusic r0 = r9.cl1()
            if (r0 != 0) goto L1b
            com.bytedance.android.livesdk.message.model.MusicPanel r0 = r10.LIZIZ()
            if (r0 == 0) goto L76
            com.bytedance.android.livesdk.message.model.KtvMusic r0 = r0.getMusic()
        L1b:
            r7 = 0
            r3 = 1
            if (r0 == 0) goto L63
            java.lang.String r0 = r0.LJIJJLI()
            if (r0 == 0) goto L74
            int r0 = r0.length()
            if (r0 != 0) goto L74
        L2b:
            r1 = 1
        L2c:
            if (r8 == 0) goto L3c
            java.util.List r0 = r8.LJIILLIIL()
            if (r0 == 0) goto L61
            boolean r0 = r0.isEmpty()
            r0 = r0 ^ 1
            if (r0 != r3) goto L61
        L3c:
            r6 = 1
        L3d:
            com.bytedance.android.livesdk.message.model.KtvMusic r0 = r9.cl1()
            if (r0 == 0) goto L5f
            long r4 = r0.LJIILIIL()
            java.lang.Long r0 = java.lang.Long.valueOf(r4)
        L4b:
            if (r8 == 0) goto L55
            long r4 = r8.LJIILIIL()
            java.lang.Long r2 = java.lang.Long.valueOf(r4)
        L55:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r2)
            if (r0 == 0) goto L7a
            r9.el1(r1, r6)
            return
        L5f:
            r0 = r2
            goto L4b
        L61:
            r6 = 0
            goto L3d
        L63:
            X.0PV8 r0 = r10.LIZJ
            if (r0 == 0) goto L74
            java.lang.String r0 = r0.LJIJI()
            if (r0 == 0) goto L74
            int r0 = r0.length()
            if (r0 != 0) goto L74
            goto L2b
        L74:
            r1 = 0
            goto L2c
        L76:
            r0 = r2
            goto L1b
        L78:
            r8 = r2
            goto Lb
        L7a:
            X.0PV8 r2 = r10.LIZJ
            if (r2 == 0) goto Lac
            boolean r0 = com.bytedance.android.live.ktv.common.util.KtvSettingHelper.LJIJ()
            if (r0 == 0) goto Lbb
            int r0 = r2.LIZLLL()
            if (r0 == r3) goto L9e
            java.lang.String r0 = r2.LJIILL()
            if (r0 != 0) goto L9e
            java.util.List r0 = r2.LJIIJJI()
            if (r0 == 0) goto Ld0
            boolean r0 = r0.isEmpty()
            r0 = r0 ^ 1
            if (r0 != r3) goto Ld0
        L9e:
            r6 = 1
        L9f:
            java.lang.String r0 = r2.LJIJI()
            if (r0 == 0) goto Lb9
            int r0 = r0.length()
            if (r0 <= 0) goto Lb9
        Lab:
            r1 = r7
        Lac:
            if (r6 != 0) goto Lb5
            com.bytedance.android.livesdk.ktvimpl.base.lyrics.KtvMvLyricPresenter r0 = r9.f
            if (r0 == 0) goto Lb5
            r0.LJ()
        Lb5:
            r9.el1(r1, r6)
            return
        Lb9:
            r7 = r1
            goto Lab
        Lbb:
            java.lang.String r0 = r2.LJIILL()
            if (r0 != 0) goto L9e
            java.util.List r0 = r2.LJIIJJI()
            if (r0 == 0) goto Ld0
            boolean r0 = r0.isEmpty()
            r0 = r0 ^ 1
            if (r0 != r3) goto Ld0
            goto L9e
        Ld0:
            r6 = 0
            goto L9f
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.ktvimpl.base.lyrics.viewModel.MvLyricViewModel.al1(X.0PWA):void");
    }

    public final void bl1(KtvMusic ktvMusic) {
        String[] strArr = {"", ""};
        String strLJJIIJ = C1621630sBy.LJJIIJ(R.string.__res_0x7f119ee9, ktvMusic.LJIJJ());
        Intrinsics.checkNotNullExpressionValue(strLJJIIJ, "getString(...)");
        strArr[0] = strLJJIIJ;
        Zk1(strArr, ktvMusic);
        KtvMusic ktvMusicCl1 = cl1();
        if (ktvMusicCl1 != null && KtvUtilsKt.LJIJJLI(ktvMusicCl1, ktvMusic)) {
            List<SongUniqueInfo> listLIZIZ = this.d.LIZIZ();
            if (listLIZIZ != null) {
                ArrayList arrayList = new ArrayList();
                for (Object obj : listLIZIZ) {
                    if (((SongUniqueInfo) obj).isPublic()) {
                        arrayList.add(obj);
                    }
                }
                Iterator it = arrayList.iterator();
                int i = 0;
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    if (Intrinsics.areEqual(((SongUniqueInfo) it.next()).getUserId(), getCurrentUserId())) {
                        if (i > 0) {
                            String strLJJIIJ2 = C1621630sBy.LJJIIJ(R.string.__res_0x7f119eea, Integer.valueOf(i));
                            Intrinsics.checkNotNullExpressionValue(strLJJIIJ2, "getString(...)");
                            strArr[1] = strLJJIIJ2;
                        }
                    } else {
                        i++;
                    }
                }
            }
            this.i.setValue(strArr);
        }
    }

    public final void dl1(C0PV8 seiCompat) {
        boolean z;
        C0PY2 c0py2;
        int iLIZLLL;
        String strLJIILL;
        C0PVZ curState;
        InterfaceC1162704Zy<InterfaceC649360PSh> interfaceC1162704ZyOl1;
        InterfaceC649360PSh value;
        C0PYK c0pyk;
        long jY5;
        InterfaceC1702406ep<InterfaceC648780PQb> interfaceC1702406epZk1;
        InterfaceC648780PQb value2;
        KtvListenerLyricTimer ktvListenerLyricTimer;
        Intrinsics.checkNotNullParameter(seiCompat, "seiCompat");
        if (this.d.currentUserIsSinger()) {
            KtvMvLyricPresenter ktvMvLyricPresenter = this.f;
            if (ktvMvLyricPresenter != null && (ktvListenerLyricTimer = ktvMvLyricPresenter.n) != null) {
                ktvListenerLyricTimer.LJ();
                return;
            }
            return;
        }
        double dLJJI = seiCompat.LJJI();
        if (dLJJI <= 1.0E-6d && dLJJI >= -1.0E-6d) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            C311420C2n.c.getClass();
            C311420C2n c311420C2nLIZ = C648770PQa.LIZ();
            if (c311420C2nLIZ != null && (interfaceC1702406epZk1 = c311420C2nLIZ.Zk1()) != null && (value2 = interfaceC1702406epZk1.getValue()) != null) {
                jY5 = value2.Y5();
            } else {
                jY5 = 0;
            }
            long jLJJI = (long) ((seiCompat.LJJI() + seiCompat.LJIIL()) * 1000.0f);
            if (!C648770PQa.LJI() || !C648770PQa.LJIIIIZZ() || jY5 <= 1000) {
                jY5 = jLJJI;
            }
            KtvMvLyricPresenter ktvMvLyricPresenter2 = this.f;
            if (ktvMvLyricPresenter2 != null) {
                ktvMvLyricPresenter2.d = jY5;
                KtvListenerLyricTimer ktvListenerLyricTimer2 = ktvMvLyricPresenter2.n;
                if (ktvListenerLyricTimer2 != null && !(!ktvListenerLyricTimer2.LJ)) {
                    ktvListenerLyricTimer2.LIZ(jY5);
                } else {
                    ktvMvLyricPresenter2.a.renderLyricsByPlayTime(jY5);
                }
            }
        }
        KtvMvLyricPresenter ktvMvLyricPresenter3 = this.f;
        if ((ktvMvLyricPresenter3 == null || (c0pyk = ktvMvLyricPresenter3.r) == null || c0pyk.LIZ != seiCompat.LJIIIZ()) && (c0py2 = this.g) != null && !Intrinsics.areEqual(seiCompat.LJJII(), c0py2.LJIIIZ) && (((iLIZLLL = seiCompat.LIZLLL()) == 0 || iLIZLLL == 1 || iLIZLLL == 3 || iLIZLLL == 4 || iLIZLLL == 5) && seiCompat.LJIIIZ() > 0 && (strLJIILL = seiCompat.LJIILL()) != null && strLJIILL.length() != 0 && seiCompat.LJIILIIL() > 0 && seiCompat.LJIIIZ() != c0py2.LJII)) {
            String strLJIILL2 = seiCompat.LJIILL();
            Intrinsics.checkNotNull(strLJIILL2);
            c0py2.LIZIZ(strLJIILL2, seiCompat.LJIIIZ(), seiCompat.LJIILIIL(), c0py2.LJIILL);
            c0py2.LJII = seiCompat.LJIIIZ();
        }
        if (KtvSettingHelper.LJIJ()) {
            KtvContext ktvContextLIZ = this.d.LIZ();
            if (ktvContextLIZ != null && (interfaceC1162704ZyOl1 = ktvContextLIZ.ol1()) != null && (value = interfaceC1162704ZyOl1.getValue()) != null) {
                curState = value.getCurState();
            } else {
                curState = null;
            }
            if (!this.e && seiCompat.LIZLLL() == 1 && seiCompat.LJJIIJ() == 0 && ((curState instanceof C650160PVj) || (curState instanceof C0PWC))) {
                this.e = true;
                KtvMvLyricPresenter ktvMvLyricPresenter4 = this.f;
                if (ktvMvLyricPresenter4 != null) {
                    ktvMvLyricPresenter4.LJ();
                }
                Disposable disposable = this.h;
                if (disposable != null && !disposable.isDisposed()) {
                    disposable.dispose();
                }
                if (this.i.getValue() != null) {
                    this.i.setValue(null);
                    return;
                }
                return;
            }
            if (seiCompat.LIZLLL() != 1 || seiCompat.LJJIIJ() == 0) {
                return;
            }
            this.e = false;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:178:0x035c  */
    /* JADX WARN: Removed duplicated region for block: B:305:0x05c2  */
    /* JADX WARN: Removed duplicated region for block: B:314:0x05db  */
    /* JADX WARN: Removed duplicated region for block: B:319:0x0230 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:328:0x020c A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0106  */
    @Override // X.C0PX7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Hb1(X.C909610ZfY<? extends X.C0PVZ, ? extends X.AbstractC650090PVc, ? extends X.AbstractC650250PVs> r22) {
        /*
            Method dump skipped, instructions count: 1506
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.ktvimpl.base.lyrics.viewModel.MvLyricViewModel.Hb1(X.0ZfY):void");
    }

    public final void el1(boolean z, boolean z2) {
        if (z2) {
            if (z) {
                this.i.setValue(null);
                return;
            } else {
                this.i.setValue(null);
                return;
            }
        }
        this.i.setValue(new String[]{C1621630sBy.LJJIII(R.string.__res_0x7f119ecd), ""});
    }

    public final void Zk1(String[] strArr, KtvMusic ktvMusic) {
        InteractiveSongUserInfo interactiveSongUserInfo;
        String str = null;
        if (ktvMusic != null) {
            String strLJIJJ = ktvMusic.LJIJJ();
            OrderInfo orderInfoLJJ = ktvMusic.LJJ();
            if (orderInfoLJJ != null && (interactiveSongUserInfo = orderInfoLJJ.topUser) != null && this.j) {
                Map<Integer, C0PYV> mapEmptyMap = ((C293180BUj) C668970Q5s.T.getValue(null, C668970Q5s.LIZ[278])).LJ;
                if (mapEmptyMap == null) {
                    mapEmptyMap = MapsKt__MapsKt.emptyMap();
                }
                if (Intrinsics.areEqual(getCurrentUserId(), interactiveSongUserInfo.getIdString())) {
                    StringBuilder sb = StringBuilderCache.get();
                    C0PYV c0pyv = mapEmptyMap.get(Integer.valueOf(interactiveSongUserInfo.getKtvLyricTextFlex()));
                    if (c0pyv != null) {
                        str = c0pyv.LIZ;
                    }
                    sb.append(str);
                    sb.append(strLJIJJ);
                    strArr[0] = StringBuilderCache.release(sb);
                    return;
                }
                StringBuilder sb2 = StringBuilderCache.get();
                C0PYV c0pyv2 = mapEmptyMap.get(Integer.valueOf(interactiveSongUserInfo.getKtvLyricTextFlex()));
                if (c0pyv2 != null) {
                    str = c0pyv2.LIZIZ;
                }
                sb2.append(str);
                sb2.append(strLJIJJ);
                strArr[0] = StringBuilderCache.release(sb2);
            }
        }
    }
}
