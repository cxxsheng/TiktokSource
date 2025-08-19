package X;

import android.content.Context;
import android.text.TextUtils;
import android.view.Surface;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.ktv.common.model.OpusMvModel;
import com.bytedance.android.live.ktv.common.util.KtvSettingHelper;
import com.bytedance.android.livesdk.ktvimpl.mv.KtvMvPlayer;
import com.bytedance.android.livesdk.message.model.KtvAtmosphereVideoContent;
import com.bytedance.android.livesdk.message.model.KtvAtmosphereVideoMessage;
import com.bytedance.android.livesdk.message.model.KtvMVInfo;
import com.bytedance.android.livesdk.message.model.KtvMusic;
import com.bytedance.android.livesdk.message.model.MVBaseInfo;
import com.bytedance.android.livesdk.message.model.MusicPanel;
import com.bytedance.android.livesdkapi.depend.message.MVUrlStruct;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.avframework.engine.IShortVideoPushManager;
import com.ss.avframework.engine.ShortVideoPushManager;
import com.ss.avframework.livestreamv2.core.LiveCore;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* renamed from: X.0PXZ, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0PXZ implements C0PXA, OnMessageListener {
    public final Long a;
    public final InterfaceC639450Ovs b;
    public final KtvMvPlayer c;
    public final String d;
    public final String e;
    public final int f;
    public final int g;
    public KtvMVInfo h;
    public final ArrayList<InterfaceC650590PXa> i;
    public InterfaceC650590PXa j;
    public boolean k;
    public Surface l;

    /* renamed from: m, reason: collision with root package name */
    public String f1953m;
    public String n;
    public C650610PXc o;
    public Function1<? super KtvMVInfo, Boolean> p;
    public C0AZ3 q;
    public Function1<? super Boolean, Unit> r;
    public int s;

    /* renamed from: t, reason: collision with root package name */
    public Long f1954t;

    @Override // X.C0PXA
    public final KtvMVInfo LJI() {
        return this.h;
    }

    @Override // X.C0PXA, X.InterfaceC658070Pko
    public final AbstractC658040Pkl<?> getPlayerClient() {
        return this.c;
    }

    @Override // X.C0PXA
    public final int LJIIIIZZ() {
        LJIILIIL();
        return this.s;
    }

    @Override // X.C0PXA
    public final void LIZ() {
        if (LJIILJJIL(false)) {
            KtvMVInfo ktvMVInfo = this.h;
            if (ktvMVInfo != null) {
                ktvMVInfo.recordDuration();
            }
            C0AZ3 c0az3 = this.q;
            if (c0az3 != null) {
                c0az3.LIZ(3, this.h);
            }
        }
    }

    public final void LJIILIIL() {
        long jLongValue;
        if (this.f1954t != null) {
            int i = this.s;
            long jCurrentTimeMillis = System.currentTimeMillis();
            Long l = this.f1954t;
            if (l != null) {
                jLongValue = l.longValue();
            } else {
                jLongValue = 0;
            }
            this.s = i + ((int) (jCurrentTimeMillis - jLongValue));
        }
    }

    @Override // X.C0PXA
    public final void LJFF() {
        NextLiveData<KtvMVInfo> nextLiveDataLJII;
        KtvMVInfo value;
        InterfaceC650590PXa interfaceC650590PXa = this.j;
        if (interfaceC650590PXa != null && (nextLiveDataLJII = interfaceC650590PXa.LJII()) != null && (value = nextLiveDataLJII.getValue()) != null) {
            LJIILL(value, true, true);
        }
        C0AZ3 c0az3 = this.q;
        if (c0az3 != null) {
            c0az3.LIZ(2, this.h);
        }
        this.f1954t = Long.valueOf(System.currentTimeMillis());
    }

    @Override // X.C0PXA
    public final void LJIIL() {
        LJIILIIL();
        this.c.pause();
        KtvMVInfo ktvMVInfo = this.h;
        if (ktvMVInfo != null) {
            ktvMVInfo.recordDuration();
        }
        C0AZ3 c0az3 = this.q;
        if (c0az3 != null) {
            c0az3.LIZ(1, this.h);
        }
        InterfaceC639450Ovs interfaceC639450Ovs = this.b;
        if (interfaceC639450Ovs != null) {
            LIZJ(false, interfaceC639450Ovs, false);
        }
    }

    @Override // X.C0PXA, X.InterfaceC658070Pko
    public final void release() {
        IShortVideoPushManager iShortVideoPushManager;
        this.c.release();
        C650610PXc c650610PXc = this.o;
        if (c650610PXc != null && (iShortVideoPushManager = c650610PXc.d) != null) {
            iShortVideoPushManager.release();
        }
        this.o = null;
        Iterator<InterfaceC650590PXa> it = this.i.iterator();
        while (it.hasNext()) {
            it.next().release();
        }
        this.i.clear();
        LJIILIIL();
    }

    public final void LJIILLIIL(C0AZ2 l) {
        Intrinsics.checkNotNullParameter(l, "l");
        this.q = l;
    }

    @Override // X.C0PXA, X.InterfaceC658070Pko
    public final void setDisplay(Surface surface) {
        this.c.setSurface(surface);
    }

    @Override // X.InterfaceC658070Pko
    public final void LJ(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        this.c.LJIJ(new C657910PkY(url, null, null, 14));
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) {
        KtvAtmosphereVideoMessage ktvAtmosphereVideoMessage;
        KtvAtmosphereVideoContent ktvAtmosphereVideoContent;
        long jLongValue;
        if ((iMessage instanceof KtvAtmosphereVideoMessage) && (ktvAtmosphereVideoMessage = (KtvAtmosphereVideoMessage) iMessage) != null && (ktvAtmosphereVideoContent = ktvAtmosphereVideoMessage.videoContent) != null) {
            Long songId = ktvAtmosphereVideoContent.getSongId();
            if (songId != null) {
                jLongValue = songId.longValue();
            } else {
                jLongValue = 0;
            }
            String idString = ktvAtmosphereVideoContent.getIdString();
            if (idString == null) {
                idString = "";
            }
            KtvMVInfo mvInfo = ktvAtmosphereVideoContent.getMvInfo();
            if (mvInfo != null) {
                LIZLLL(mvInfo, new C0PWQ(jLongValue, idString), false);
            }
        }
    }

    public final boolean LJIILJJIL(boolean z) {
        String str = this.f1953m;
        if (str == null) {
            return false;
        }
        if (KtvSettingHelper.LJIJ()) {
            if (!z && Intrinsics.areEqual(this.c.g, str)) {
                C652010Pb2.LJFF("playDefaultUrlMv repeat");
                return false;
            }
        } else if (Intrinsics.areEqual(this.c.g, str)) {
            C652010Pb2.LJFF("playDefaultUrlMv repeat");
            return false;
        }
        C652010Pb2.LJFF("playDefaultOffical");
        this.c.LJIJ(new C657910PkY(str, this.d, this.n, 8));
        InterfaceC639450Ovs interfaceC639450Ovs = this.b;
        if (interfaceC639450Ovs != null) {
            LIZJ(false, interfaceC639450Ovs, false);
        }
        this.h = null;
        return true;
    }

    @Override // X.C0PXA
    public final void LIZIZ(IMessageManager messageManager, boolean z) {
        Intrinsics.checkNotNullParameter(messageManager, "messageManager");
        messageManager.addMessageListener(MessageType.KTV_MV_VIDEO_MESSAGE.getIntType(), this);
        this.k = z;
    }

    @Override // X.C0PXA
    public final void LJIIJ(C0PWQ songInfo, boolean z) {
        InterfaceC650590PXa interfaceC650590PXa;
        Intrinsics.checkNotNullParameter(songInfo, "songInfo");
        InterfaceC650590PXa interfaceC650590PXaLJII = LJII(songInfo.LIZ, songInfo.LIZIZ);
        this.j = interfaceC650590PXaLJII;
        interfaceC650590PXaLJII.LJFF(songInfo);
        if (z && (interfaceC650590PXa = this.j) != null) {
            interfaceC650590PXa.LIZLLL();
        }
    }

    @Override // X.C0PXA
    public final InterfaceC650590PXa LJII(long j, String singerId) {
        InterfaceC650590PXa next;
        long jLongValue;
        Intrinsics.checkNotNullParameter(singerId, "singerId");
        Iterator<InterfaceC650590PXa> it = this.i.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                InterfaceC650590PXa interfaceC650590PXa = next;
                if (interfaceC650590PXa.LIZIZ() == j && Intrinsics.areEqual(singerId, interfaceC650590PXa.getSingerId())) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        InterfaceC650590PXa opusMvModel = next;
        if (opusMvModel == null) {
            Long l = this.a;
            if (l != null) {
                jLongValue = l.longValue();
            } else {
                jLongValue = 0;
            }
            opusMvModel = new OpusMvModel(jLongValue, singerId, j);
            this.i.add(opusMvModel);
        }
        return opusMvModel;
    }

    @Override // X.C0PXA
    public final void LJIIJJI(List<MusicPanel> list, Function1<? super Long, Boolean> removeInterceptor) {
        Intrinsics.checkNotNullParameter(removeInterceptor, "removeInterceptor");
        ArrayList arrayList = null;
        if (list != null) {
            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((MusicPanel) it.next()).getMusic());
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator<InterfaceC650590PXa> it2 = this.i.iterator();
        while (it2.hasNext()) {
            InterfaceC650590PXa next = it2.next();
            if (arrayList != null) {
                Iterator it3 = arrayList.iterator();
                while (true) {
                    if (!it3.hasNext()) {
                        break;
                    }
                    Object next2 = it3.next();
                    KtvMusic ktvMusic = (KtvMusic) next2;
                    if (next.LIZIZ() == ktvMusic.LJIILIIL() && Intrinsics.areEqual(next.getSingerId(), ktvMusic.LJJIFFI())) {
                        if (next2 == null) {
                        }
                    }
                }
            }
            if (removeInterceptor.invoke(Long.valueOf(next.LIZIZ())).booleanValue()) {
                arrayList2.add(next);
            }
        }
        if (!arrayList2.isEmpty()) {
            this.i.removeAll(arrayList2);
        }
    }

    @Override // X.C0PXA
    public final void LIZLLL(KtvMVInfo mvInfo, C0PWQ mvSongInfo, boolean z) {
        NextLiveData<KtvMVInfo> nextLiveDataLJII;
        Intrinsics.checkNotNullParameter(mvInfo, "mvInfo");
        Intrinsics.checkNotNullParameter(mvSongInfo, "mvSongInfo");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handelPlayMvInfo:");
        sb.append(mvSongInfo);
        sb.append("---");
        sb.append(mvInfo);
        C652010Pb2.LJFF(StringBuilderCache.release(sb));
        InterfaceC650590PXa interfaceC650590PXaLJII = LJII(mvSongInfo.LIZ, mvSongInfo.LIZIZ);
        String str = mvSongInfo.LIZJ;
        if (str != null && (!TextUtils.isEmpty(str))) {
            interfaceC650590PXaLJII.LJIIJ().LIZJ = str;
        }
        MusicPanel musicPanel = mvSongInfo.LIZLLL;
        if (musicPanel != null) {
            interfaceC650590PXaLJII.LJIIJ().LIZLLL = musicPanel;
        }
        if (this.j == null) {
            this.j = interfaceC650590PXaLJII;
        }
        interfaceC650590PXaLJII.LIZJ(mvInfo);
        InterfaceC650590PXa interfaceC650590PXa = this.j;
        if (interfaceC650590PXa != null && (nextLiveDataLJII = interfaceC650590PXa.LJII()) != null) {
            nextLiveDataLJII.setValue(mvInfo);
        }
        if (this.k || z) {
            LJIILL(mvInfo, false, false);
        }
    }

    @Override // X.InterfaceC658070Pko
    public final void LIZJ(boolean z, InterfaceC639450Ovs liveStream, boolean z2) {
        IShortVideoPushManager iShortVideoPushManager;
        Function1<? super Boolean, Unit> function1;
        Context contextLJI;
        int videoFps;
        LiveCore.Builder builder;
        LiveCore.Builder builder2;
        Intrinsics.checkNotNullParameter(liveStream, "liveStream");
        if (z) {
            if (this.o == null) {
                final C650610PXc c650610PXc = new C650610PXc(liveStream, this.f, this.g);
                LiveCore liveCore = c650610PXc.e;
                if (liveCore == null || (builder2 = liveCore.getBuilder()) == null || (contextLJI = builder2.getContext()) == null) {
                    contextLJI = C1621630sBy.LJI();
                }
                int i = c650610PXc.b;
                int i2 = c650610PXc.c;
                LiveCore liveCore2 = c650610PXc.e;
                if (liveCore2 != null && (builder = liveCore2.getBuilder()) != null) {
                    videoFps = builder.getVideoFps();
                } else {
                    videoFps = 25;
                }
                IShortVideoPushManager iShortVideoPushManagerCreateShortVideoPushManager = ShortVideoPushManager.createShortVideoPushManager(contextLJI, i, i2, videoFps, new ShortVideoPushManager.IFrameAvailableListener() { // from class: X.0PXd
                    @Override // com.ss.avframework.engine.ShortVideoPushManager.IFrameAvailableListener
                    public final void onFrameAvailable(int i3, int i4, int i5, long j) {
                        LiveCore liveCore3 = c650610PXc.e;
                        if (liveCore3 != null) {
                            liveCore3.pushVideoFrame(i3, false, i4, i5, 0, (float[]) null, j);
                        }
                    }
                });
                c650610PXc.d = iShortVideoPushManagerCreateShortVideoPushManager;
                Intrinsics.checkNotNull(iShortVideoPushManagerCreateShortVideoPushManager);
                Surface surface = iShortVideoPushManagerCreateShortVideoPushManager.getSurface();
                IShortVideoPushManager iShortVideoPushManager2 = c650610PXc.d;
                Intrinsics.checkNotNull(iShortVideoPushManager2);
                iShortVideoPushManager2.activeSurface(surface, c650610PXc.b, c650610PXc.c);
                Intrinsics.checkNotNull(surface);
                this.l = surface;
                Intrinsics.checkNotNullParameter(surface, "surface");
                this.c.LJIILLIIL().setExtraSurface(surface, 1);
                this.o = c650610PXc;
                Function1<? super Boolean, Unit> function12 = this.r;
                if (function12 != null) {
                    function12.invoke(Boolean.TRUE);
                    return;
                }
                return;
            }
        } else if (this.o != null) {
            this.c.LJIILLIIL().setExtraSurface(this.l, 3);
            Function1<? super Boolean, Unit> function13 = this.r;
            if (function13 != null) {
                function13.invoke(Boolean.FALSE);
            }
            C650610PXc c650610PXc2 = this.o;
            if (c650610PXc2 != null && (iShortVideoPushManager = c650610PXc2.d) != null) {
                iShortVideoPushManager.release();
            }
            this.o = null;
            return;
        }
        if (!z2 || (function1 = this.r) == null) {
            return;
        }
        function1.invoke(Boolean.valueOf(z));
    }

    public final void LJIILL(KtvMVInfo ktvMVInfo, boolean z, boolean z2) {
        MVBaseInfo baseInfo;
        MVUrlStruct downloadAddr;
        C0PWQ c0pwqLJIIJ;
        String fromRequestType;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("playThisMvInfo:");
        sb.append(ktvMVInfo);
        C652010Pb2.LJFF(StringBuilderCache.release(sb));
        if (Intrinsics.areEqual(this.h, ktvMVInfo) && !z) {
            C652010Pb2.LJFF("playThisMvInfo fail");
            return;
        }
        boolean zAreEqual = Intrinsics.areEqual(ktvMVInfo.getVideoId(), this.e);
        String downloadUrl = ktvMVInfo.getDownloadUrl();
        if (downloadUrl != null) {
            Function1<? super KtvMVInfo, Boolean> function1 = this.p;
            if (function1 != null && function1.invoke(ktvMVInfo).booleanValue()) {
                return;
            }
            InterfaceC650590PXa interfaceC650590PXa = this.j;
            if (interfaceC650590PXa != null && (c0pwqLJIIJ = interfaceC650590PXa.LJIIJ()) != null) {
                if (ktvMVInfo.isOfficial()) {
                    if (!zAreEqual) {
                        c0pwqLJIIJ.LJFF++;
                    }
                } else if (!zAreEqual) {
                    c0pwqLJIIJ.LJ++;
                }
                ktvMVInfo.setSongId(Long.valueOf(c0pwqLJIIJ.LIZ));
                MusicPanel musicPanel = c0pwqLJIIJ.LIZLLL;
                if (musicPanel != null) {
                    fromRequestType = musicPanel.getFromRequestType();
                } else {
                    fromRequestType = null;
                }
                ktvMVInfo.setFromRequestType(fromRequestType);
                ktvMVInfo.setSongName(c0pwqLJIIJ.LIZJ);
            }
            if (!Intrinsics.areEqual(this.h, ktvMVInfo)) {
                KtvMVInfo ktvMVInfo2 = this.h;
                if (ktvMVInfo2 != null) {
                    ktvMVInfo2.recordDuration();
                }
                C0AZ3 c0az3 = this.q;
                if (c0az3 != null) {
                    c0az3.LIZ(3, this.h);
                }
                KtvMVInfo ktvMVInfo3 = this.h;
                if (ktvMVInfo3 != null) {
                    ktvMVInfo3.clearTsRecord();
                }
            }
            this.h = ktvMVInfo;
            ktvMVInfo.recordDuration();
            if (!ktvMVInfo.isOfficial() && (baseInfo = ktvMVInfo.getBaseInfo()) != null && (downloadAddr = baseInfo.getDownloadAddr()) != null && Long.valueOf(downloadAddr.getHeight()).longValue() > 0) {
                if (downloadAddr.getWidth() / downloadAddr.getHeight() > ((Number) C668970Q5s.M.getValue(null, C668970Q5s.LIZ[271])).floatValue()) {
                    this.c.LJIL(4);
                } else {
                    this.c.LJIL(2);
                }
            } else {
                this.c.LJIL(2);
            }
            if (this.f1954t == null) {
                this.f1954t = Long.valueOf(System.currentTimeMillis());
            }
            if (zAreEqual) {
                LJIILJJIL(z);
            } else {
                this.c.LJIJ(new C657910PkY(downloadUrl, null, null, 14));
            }
            C0AZ3 c0az32 = this.q;
            if (c0az32 != null) {
                c0az32.LIZ(2, this.h);
            }
            if (this.b != null) {
                if (ktvMVInfo.isOfficial()) {
                    LIZJ(false, this.b, z2);
                } else {
                    LIZJ(true, this.b, z2);
                }
            }
        }
    }

    @Override // X.C0PXA
    public final void LJIIIZ(C0PWQ songInfo, String videoId, int i, boolean z) {
        Intrinsics.checkNotNullParameter(songInfo, "songInfo");
        Intrinsics.checkNotNullParameter(videoId, "videoId");
        LJII(songInfo.LIZ, songInfo.LIZIZ).LJIIIIZZ(i, videoId, z);
    }

    public C0PXZ(Long l, Context context, HashMap<Integer, Integer> map, InterfaceC639450Ovs interfaceC639450Ovs) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = l;
        this.b = interfaceC639450Ovs;
        KtvMvPlayer ktvMvPlayer = new KtvMvPlayer(context, map);
        ktvMvPlayer.setLooping(true);
        ktvMvPlayer.LJIILLIIL().setIsMute(true);
        this.c = ktvMvPlayer;
        this.d = "ttlive_ktv_opus_default_mv";
        ReadOnlyProperty readOnlyProperty = C668970Q5s.N;
        KProperty<?>[] kPropertyArr = C668970Q5s.LIZ;
        this.e = (String) readOnlyProperty.getValue(null, kPropertyArr[272]);
        this.f = ((Number) C668970Q5s.L.getValue(null, kPropertyArr[270])).intValue();
        this.g = ((Number) C668970Q5s.K.getValue(null, kPropertyArr[269])).intValue();
        this.i = new ArrayList<>();
        ktvMvPlayer.e = new InterfaceC657970Pke() { // from class: X.0PXb
            @Override // X.InterfaceC657970Pke
            public final void LIZ(int i, int i2, String str, C658060Pkn c658060Pkn) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("code:");
                sb.append(i);
                sb.append(",desc:");
                sb.append(str);
                String str2 = StringBuilderCache.release(sb);
                Intrinsics.checkNotNullParameter(str2, "str");
                ALogger.e("ktv-opus", str2);
                C0PXZ c0pxz = this.LIZ;
                if (c0pxz.h != null) {
                    c0pxz.LIZ();
                }
            }
        };
    }
}
