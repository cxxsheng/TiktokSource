package X;

import Y.AObserverS263S0100000_33;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.simkit.api.IPlayListener;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayer;
import com.ss.android.ugc.playerkit.model.MediaError;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tFO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1662190tFO implements InterfaceC1662150tFK {
    public InterfaceC1662220tFR LIZ;
    public boolean LIZJ;
    public String LIZLLL;
    public boolean LJI;
    public boolean LIZIZ = true;
    public final C1662210tFQ LJ = new C1662210tFQ();
    public int LJFF = -1;
    public final CopyOnWriteArrayList<InterfaceC20181013r3> LJII = new CopyOnWriteArrayList<>();
    public final CopyOnWriteArrayList<Function1<Integer, Unit>> LJIIIIZZ = new CopyOnWriteArrayList<>();
    public final Map<String, IPlayListener> LJIIIZ = new LinkedHashMap();

    @Override // X.InterfaceC1662150tFK
    public final int LJIIZILJ() {
        return this.LJFF;
    }

    @Override // X.InterfaceC1662150tFK
    public final String LJIL() {
        return this.LIZLLL;
    }

    @Override // X.InterfaceC1306230jzG
    public final boolean isMute() {
        return this.LIZJ;
    }

    public final boolean LIZIZ() {
        InterfaceC1662220tFR interfaceC1662220tFR = this.LIZ;
        if (interfaceC1662220tFR != null && interfaceC1662220tFR.isLoading()) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1306230jzG
    public final boolean LIZJ() {
        InterfaceC1662220tFR interfaceC1662220tFR = this.LIZ;
        if (interfaceC1662220tFR != null && interfaceC1662220tFR.LIZJ()) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1306230jzG
    public final ISimPlayer.IVideoInfoProvider LJI() {
        InterfaceC1662220tFR interfaceC1662220tFR = this.LIZ;
        if (interfaceC1662220tFR != null) {
            return interfaceC1662220tFR.LJI();
        }
        return null;
    }

    @Override // X.InterfaceC1662150tFK
    public final long getCurrentPosition() {
        InterfaceC1662220tFR interfaceC1662220tFR = this.LIZ;
        if (interfaceC1662220tFR != null) {
            return interfaceC1662220tFR.getCurrentPosition();
        }
        return 0L;
    }

    @Override // X.InterfaceC1306230jzG
    public final boolean isPaused() {
        InterfaceC1662220tFR interfaceC1662220tFR = this.LIZ;
        if (interfaceC1662220tFR != null && interfaceC1662220tFR.isPaused()) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1306230jzG
    public final boolean isPlaying() {
        InterfaceC1662220tFR interfaceC1662220tFR = this.LIZ;
        if (interfaceC1662220tFR != null && interfaceC1662220tFR.isPlaying()) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1306230jzG
    public final int LJIILIIL() {
        ISimPlayer.IPlayState iPlayStateLJIILIIL;
        InterfaceC1662220tFR interfaceC1662220tFR = this.LIZ;
        if (interfaceC1662220tFR != null && (iPlayStateLJIILIIL = interfaceC1662220tFR.LJIILIIL()) != null) {
            return iPlayStateLJIILIIL.getState();
        }
        return 0;
    }

    @Override // X.InterfaceC1662150tFK
    public final void resume() {
        Boolean boolValueOf;
        InterfaceC1662220tFR interfaceC1662220tFR;
        C1664120tIV c1664120tIV = C1664120tIV.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("resume: ");
        InterfaceC1662220tFR interfaceC1662220tFR2 = this.LIZ;
        if (interfaceC1662220tFR2 != null) {
            boolValueOf = Boolean.valueOf(interfaceC1662220tFR2.isPaused());
        } else {
            boolValueOf = null;
        }
        sb.append(boolValueOf);
        c1664120tIV.LIZ("horizon_kit", StringBuilderCache.release(sb));
        this.LJI = false;
        if (isPaused() && (interfaceC1662220tFR = this.LIZ) != null) {
            interfaceC1662220tFR.resume();
        }
    }

    @Override // X.InterfaceC1662150tFK
    public final void stop() {
        Integer numValueOf;
        C1664120tIV c1664120tIV = C1664120tIV.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("player");
        InterfaceC1662220tFR interfaceC1662220tFR = this.LIZ;
        if (interfaceC1662220tFR != null) {
            numValueOf = Integer.valueOf(interfaceC1662220tFR.hashCode());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(" stop");
        c1664120tIV.LIZJ("horizon_kit", StringBuilderCache.release(sb));
        this.LJI = false;
        this.LIZLLL = null;
        InterfaceC1662220tFR interfaceC1662220tFR2 = this.LIZ;
        if (interfaceC1662220tFR2 != null) {
            interfaceC1662220tFR2.stop();
        }
    }

    @Override // X.InterfaceC1662150tFK
    public final void LIZLLL() {
        Integer numValueOf;
        String str = this.LIZLLL;
        if (str != null) {
            C1664120tIV c1664120tIV = C1664120tIV.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("player@");
            InterfaceC1662220tFR interfaceC1662220tFR = this.LIZ;
            if (interfaceC1662220tFR != null) {
                numValueOf = Integer.valueOf(interfaceC1662220tFR.hashCode());
            } else {
                numValueOf = null;
            }
            sb.append(numValueOf);
            sb.append(" onGotoNextProgress-onPlayCompleted sourceId:");
            sb.append(str);
            c1664120tIV.LIZJ("horizon_kit", StringBuilderCache.release(sb));
            Iterator<InterfaceC20181013r3> it = this.LJII.iterator();
            while (it.hasNext()) {
                it.next().onPlayCompleted(this.LIZLLL);
            }
        }
    }

    @Override // X.InterfaceC1662150tFK
    public final void destroy() {
        Integer numValueOf;
        InterfaceC1662220tFR interfaceC1662220tFR;
        C1664120tIV c1664120tIV = C1664120tIV.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("player");
        InterfaceC1662220tFR interfaceC1662220tFR2 = this.LIZ;
        if (interfaceC1662220tFR2 != null) {
            numValueOf = Integer.valueOf(interfaceC1662220tFR2.hashCode());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(" destroy() ");
        c1664120tIV.LIZJ("horizon_kit", StringBuilderCache.release(sb));
        this.LJII.clear();
        ((LinkedHashMap) this.LJIIIZ).clear();
        this.LJIIIIZZ.clear();
        if (this.LIZIZ && (interfaceC1662220tFR = this.LIZ) != null) {
            interfaceC1662220tFR.LJIIIIZZ(null);
            interfaceC1662220tFR.stop();
            interfaceC1662220tFR.release();
        }
        this.LIZ = null;
        C1662210tFQ c1662210tFQ = this.LJ;
        LifecycleOwner lifecycleOwner = c1662210tFQ.LJFF;
        if (lifecycleOwner != null) {
            c1662210tFQ.LIZ.LIZLLL(lifecycleOwner);
            c1662210tFQ.LIZLLL.LIZLLL(lifecycleOwner);
            c1662210tFQ.LIZIZ.LIZLLL(lifecycleOwner);
            c1662210tFQ.LIZJ.LIZLLL(lifecycleOwner);
            c1662210tFQ.LJ.LIZLLL(lifecycleOwner);
        }
        c1662210tFQ.LJFF = null;
    }

    @Override // X.InterfaceC1662150tFK
    public final void pause() {
        Integer numValueOf;
        C1664120tIV c1664120tIV = C1664120tIV.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("player@");
        InterfaceC1662220tFR interfaceC1662220tFR = this.LIZ;
        if (interfaceC1662220tFR != null) {
            numValueOf = Integer.valueOf(interfaceC1662220tFR.hashCode());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(" pause: isPlaying:");
        sb.append(isPlaying());
        sb.append(" or isLoading:");
        sb.append(LIZIZ());
        c1664120tIV.LIZJ("horizon_kit", StringBuilderCache.release(sb));
        boolean z = true;
        if (!isPlaying() && !LIZIZ()) {
            this.LJI = true;
            return;
        }
        InterfaceC1662220tFR interfaceC1662220tFR2 = this.LIZ;
        if (interfaceC1662220tFR2 != null && interfaceC1662220tFR2.isPlaying()) {
            z = false;
        }
        this.LJI = z;
        InterfaceC1662220tFR interfaceC1662220tFR3 = this.LIZ;
        if (interfaceC1662220tFR3 == null) {
            return;
        }
        interfaceC1662220tFR3.pause();
    }

    @Override // X.InterfaceC1662150tFK
    public final void LJ(List<? extends InterfaceC20076613aD> list) {
        InterfaceC1662220tFR interfaceC1662220tFR = this.LIZ;
        if (interfaceC1662220tFR != null) {
            interfaceC1662220tFR.LJ(list);
        }
    }

    @Override // X.InterfaceC1662150tFK
    public final void LJFF(List<? extends InterfaceC20076613aD> list) {
        InterfaceC1662220tFR interfaceC1662220tFR = this.LIZ;
        if (interfaceC1662220tFR != null) {
            interfaceC1662220tFR.LJFF(list);
        }
    }

    @Override // X.InterfaceC1662150tFK
    public final void LJJIFFI(Function1<? super Integer, Unit> function1) {
        if (function1 != null) {
            this.LJIIIIZZ.remove(function1);
        }
    }

    @Override // X.InterfaceC1662150tFK
    public final void removeIPlayListener(InterfaceC20181013r3 interfaceC20181013r3) {
        if (interfaceC20181013r3 != null) {
            this.LJII.remove(interfaceC20181013r3);
        }
    }

    @Override // X.InterfaceC1662150tFK
    public final void setSpeed(float f) {
        InterfaceC1662220tFR interfaceC1662220tFR = this.LIZ;
        if (interfaceC1662220tFR != null) {
            interfaceC1662220tFR.setSpeed(f);
        }
    }

    @Override // X.InterfaceC1662150tFK
    public final void LJII(InterfaceC20120813hL renderInfo) {
        Intrinsics.checkNotNullParameter(renderInfo, "renderInfo");
        InterfaceC1662220tFR interfaceC1662220tFR = this.LIZ;
        if (interfaceC1662220tFR != null) {
            interfaceC1662220tFR.LJII(renderInfo);
        }
    }

    @Override // X.InterfaceC1662150tFK
    public final void LJIIIZ(InterfaceC20091213cZ interfaceC20091213cZ) {
        if (interfaceC20091213cZ == null) {
            return;
        }
        InterfaceC1662220tFR interfaceC1662220tFR = this.LIZ;
        if (interfaceC1662220tFR != null) {
            interfaceC1662220tFR.LIZIZ(interfaceC20091213cZ);
        }
        this.LJFF = -1;
    }

    @Override // X.InterfaceC1662150tFK
    public final void LJJIIJZLJL(Function1<? super Integer, Unit> function1) {
        if (function1 != null && !this.LJIIIIZZ.contains(function1)) {
            this.LJIIIIZZ.add(function1);
        }
    }

    @Override // X.InterfaceC1662150tFK
    public final void addIPlayListener(InterfaceC20181013r3 interfaceC20181013r3) {
        if (interfaceC20181013r3 != null && !this.LJII.contains(interfaceC20181013r3)) {
            this.LJII.add(interfaceC20181013r3);
        }
    }

    @Override // X.InterfaceC1662150tFK
    public final void LJJII(String str) {
        C1662210tFQ c1662210tFQ = this.LJ;
        LifecycleOwner lifecycleOwner = c1662210tFQ.LJFF;
        if (lifecycleOwner != null) {
            c1662210tFQ.LIZLLL.LJFF(lifecycleOwner, str);
            c1662210tFQ.LIZ.LJFF(lifecycleOwner, str);
            c1662210tFQ.LIZIZ.LJFF(lifecycleOwner, str);
            c1662210tFQ.LIZJ.LJFF(lifecycleOwner, str);
            c1662210tFQ.LJ.LJFF(lifecycleOwner, str);
        }
    }

    @Override // X.InterfaceC1662150tFK
    public final void setMute(boolean z) {
        this.LIZJ = z;
        if (z) {
            InterfaceC1662220tFR interfaceC1662220tFR = this.LIZ;
            if (interfaceC1662220tFR != null) {
                interfaceC1662220tFR.mute();
                return;
            }
            return;
        }
        InterfaceC1662220tFR interfaceC1662220tFR2 = this.LIZ;
        if (interfaceC1662220tFR2 == null) {
            return;
        }
        interfaceC1662220tFR2.unMute();
    }

    @Override // X.InterfaceC1662150tFK
    public final boolean LJIIJJI(String str) {
        Object value;
        C568790MCk<Boolean> c568790MCk = this.LJ.LIZ;
        c568790MCk.LIZ(str);
        LiveData liveData = (LiveData) ((LinkedHashMap) c568790MCk.LIZ).get(str);
        if (liveData == null || (value = liveData.getValue()) == null) {
            value = c568790MCk.LIZIZ;
        }
        return ((Boolean) value).booleanValue();
    }

    @Override // X.InterfaceC1662150tFK
    public final int LJJIJ(String str) {
        Object value;
        C568790MCk<Integer> c568790MCk = this.LJ.LIZLLL;
        c568790MCk.LIZ(str);
        LiveData liveData = (LiveData) ((LinkedHashMap) c568790MCk.LIZ).get(str);
        if (liveData == null || (value = liveData.getValue()) == null) {
            value = c568790MCk.LIZIZ;
        }
        return ((Number) value).intValue();
    }

    @Override // X.InterfaceC1662150tFK
    public final void seek(float f) {
        Integer numValueOf;
        C1664120tIV c1664120tIV = C1664120tIV.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("player@");
        InterfaceC1662220tFR interfaceC1662220tFR = this.LIZ;
        if (interfaceC1662220tFR != null) {
            numValueOf = Integer.valueOf(interfaceC1662220tFR.hashCode());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(" seek(");
        sb.append(f);
        sb.append(") ");
        c1664120tIV.LIZJ("horizon_kit", StringBuilderCache.release(sb));
        InterfaceC1662220tFR interfaceC1662220tFR2 = this.LIZ;
        if (interfaceC1662220tFR2 != null) {
            interfaceC1662220tFR2.seek(f);
        }
    }

    @Override // X.InterfaceC1662150tFK
    public final void LIZ(InterfaceC20076613aD interfaceC20076613aD) {
        Integer numValueOf;
        if (interfaceC20076613aD == null) {
            return;
        }
        this.LIZLLL = interfaceC20076613aD.getKey();
        this.LJI = false;
        C1664120tIV c1664120tIV = C1664120tIV.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("player@");
        InterfaceC1662220tFR interfaceC1662220tFR = this.LIZ;
        Integer numValueOf2 = null;
        if (interfaceC1662220tFR != null) {
            numValueOf = Integer.valueOf(interfaceC1662220tFR.hashCode());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(" play: ");
        sb.append(this.LIZLLL);
        sb.append(", host-");
        sb.append(this.LJFF);
        sb.append(" items: ");
        List<InterfaceC20079613ah> listLJIIIIZZ = interfaceC20076613aD.LJIIIIZZ();
        if (listLJIIIIZZ != null) {
            numValueOf2 = Integer.valueOf(listLJIIIIZZ.size());
        }
        sb.append(numValueOf2);
        c1664120tIV.LIZJ("horizon_video", StringBuilderCache.release(sb));
        C13ZW c13zwLJ = interfaceC20076613aD.LJ();
        if (c13zwLJ != null) {
            c13zwLJ.LJJIJL = this.LIZJ;
        }
        InterfaceC1662220tFR interfaceC1662220tFR2 = this.LIZ;
        if (interfaceC1662220tFR2 != null) {
            interfaceC1662220tFR2.LIZ(interfaceC20076613aD);
        }
        setMute(this.LIZJ);
    }

    @Override // X.InterfaceC1662150tFK
    public final void LJJI(InterfaceC20091213cZ interfaceC20091213cZ) {
        Integer numValueOf = null;
        if (interfaceC20091213cZ == null) {
            C1664120tIV c1664120tIV = C1664120tIV.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("player");
            InterfaceC1662220tFR interfaceC1662220tFR = this.LIZ;
            if (interfaceC1662220tFR != null) {
                numValueOf = Integer.valueOf(interfaceC1662220tFR.hashCode());
            }
            sb.append(numValueOf);
            sb.append(" attachPlayerHost host is null return");
            c1664120tIV.LIZJ("horizon_kit", StringBuilderCache.release(sb));
            return;
        }
        C1664120tIV c1664120tIV2 = C1664120tIV.LIZIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("player");
        InterfaceC1662220tFR interfaceC1662220tFR2 = this.LIZ;
        if (interfaceC1662220tFR2 != null) {
            numValueOf = Integer.valueOf(interfaceC1662220tFR2.hashCode());
        }
        sb2.append(numValueOf);
        sb2.append(" attachPlayerHost ");
        sb2.append(interfaceC20091213cZ.hashCode());
        c1664120tIV2.LIZJ("horizon_kit", StringBuilderCache.release(sb2));
        InterfaceC1662220tFR interfaceC1662220tFR3 = this.LIZ;
        if (interfaceC1662220tFR3 != null) {
            interfaceC1662220tFR3.LIZLLL(interfaceC20091213cZ);
        }
        this.LJFF = interfaceC20091213cZ.hashCode();
    }

    @Override // X.InterfaceC1662150tFK
    public final void LJIIJ(String str, AObserverS263S0100000_33 observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        C1662210tFQ c1662210tFQ = this.LJ;
        c1662210tFQ.getClass();
        c1662210tFQ.LIZ.LJ(str, observer);
    }

    @Override // X.InterfaceC1662150tFK
    public final void LJIJ(String str, AObserverS263S0100000_33 observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        C1662210tFQ c1662210tFQ = this.LJ;
        c1662210tFQ.getClass();
        c1662210tFQ.LJ.LJ(str, observer);
    }

    @Override // X.InterfaceC1662150tFK
    public final void LJIJI(String str, AObserverS263S0100000_33 observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        C1662210tFQ c1662210tFQ = this.LJ;
        c1662210tFQ.getClass();
        c1662210tFQ.LIZIZ.LJ(str, observer);
    }

    @Override // X.InterfaceC1662150tFK
    public final void LJIJJLI(String str, Observer<Boolean> observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        C1662210tFQ c1662210tFQ = this.LJ;
        c1662210tFQ.getClass();
        c1662210tFQ.LIZJ.LJ(str, observer);
    }

    @Override // X.InterfaceC1662150tFK
    public final void LJJ(String str, AObserverS263S0100000_33 observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        C1662210tFQ c1662210tFQ = this.LJ;
        c1662210tFQ.getClass();
        c1662210tFQ.LIZLLL.LJ(str, observer);
    }

    @Override // X.InterfaceC1662150tFK
    public final void LJIIIIZZ(String str, AObserverS263S0100000_33 observer) {
        C568780MCj<Boolean> c568780MCjLIZJ;
        Intrinsics.checkNotNullParameter(observer, "observer");
        C1662210tFQ c1662210tFQ = this.LJ;
        c1662210tFQ.getClass();
        LifecycleOwner lifecycleOwner = c1662210tFQ.LJFF;
        if (lifecycleOwner != null && (c568780MCjLIZJ = c1662210tFQ.LIZIZ.LIZJ(str)) != null) {
            c568780MCjLIZJ.observe(lifecycleOwner, observer, false);
        }
    }

    @Override // X.InterfaceC1662150tFK
    public final void LJIIL(String str, AObserverS263S0100000_33 observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        C1662210tFQ c1662210tFQ = this.LJ;
        c1662210tFQ.getClass();
        C568780MCj<Boolean> c568780MCjLIZJ = c1662210tFQ.LIZ.LIZJ(str);
        if (c568780MCjLIZJ != null) {
            c568780MCjLIZJ.observeForever(observer, false);
        }
    }

    @Override // X.InterfaceC1662150tFK
    public final void LJIILJJIL(String str, AObserverS263S0100000_33 observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        C1662210tFQ c1662210tFQ = this.LJ;
        c1662210tFQ.getClass();
        C568780MCj<MediaError> c568780MCjLIZJ = c1662210tFQ.LJ.LIZJ(str);
        if (c568780MCjLIZJ != null) {
            c568780MCjLIZJ.observeForever(observer, false);
        }
    }

    @Override // X.InterfaceC1662150tFK
    public final void LJIILL(String str, AObserverS263S0100000_33 observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        C1662210tFQ c1662210tFQ = this.LJ;
        c1662210tFQ.getClass();
        C568780MCj<Boolean> c568780MCjLIZJ = c1662210tFQ.LIZIZ.LIZJ(str);
        if (c568780MCjLIZJ != null) {
            c568780MCjLIZJ.observeForever(observer, false);
        }
    }

    @Override // X.InterfaceC1662150tFK
    public final void LJIILLIIL(String str, Observer<Boolean> observer) {
        C568780MCj<Boolean> c568780MCjLIZJ;
        Intrinsics.checkNotNullParameter(observer, "observer");
        C1662210tFQ c1662210tFQ = this.LJ;
        c1662210tFQ.getClass();
        LifecycleOwner lifecycleOwner = c1662210tFQ.LJFF;
        if (lifecycleOwner != null && (c568780MCjLIZJ = c1662210tFQ.LIZJ.LIZJ(str)) != null) {
            c568780MCjLIZJ.observe(lifecycleOwner, observer, false);
        }
    }

    @Override // X.InterfaceC1662150tFK
    public final void LJIJJ(String str, AObserverS263S0100000_33 observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        C1662210tFQ c1662210tFQ = this.LJ;
        c1662210tFQ.getClass();
        C568780MCj<Integer> c568780MCjLIZJ = c1662210tFQ.LIZLLL.LIZJ(str);
        if (c568780MCjLIZJ != null) {
            c568780MCjLIZJ.observeForever(observer, false);
        }
    }

    @Override // X.InterfaceC1662150tFK
    public final void LJJIII(String str, AObserverS263S0100000_33 observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        C1662210tFQ c1662210tFQ = this.LJ;
        c1662210tFQ.getClass();
        C568780MCj<Boolean> c568780MCjLIZJ = c1662210tFQ.LIZJ.LIZJ(str);
        if (c568780MCjLIZJ != null) {
            c568780MCjLIZJ.observeForever(observer, false);
        }
    }

    @Override // X.InterfaceC1662150tFK
    public final void LJJIIJ(String str, AObserverS263S0100000_33 observer) {
        C568780MCj<MediaError> c568780MCjLIZJ;
        Intrinsics.checkNotNullParameter(observer, "observer");
        C1662210tFQ c1662210tFQ = this.LJ;
        c1662210tFQ.getClass();
        LifecycleOwner lifecycleOwner = c1662210tFQ.LJFF;
        if (lifecycleOwner != null && (c568780MCjLIZJ = c1662210tFQ.LJ.LIZJ(str)) != null) {
            c568780MCjLIZJ.observe(lifecycleOwner, observer, false);
        }
    }

    @Override // X.InterfaceC1662150tFK
    public final void LJJIIZ(String str, AObserverS263S0100000_33 observer) {
        C568780MCj<Integer> c568780MCjLIZJ;
        Intrinsics.checkNotNullParameter(observer, "observer");
        C1662210tFQ c1662210tFQ = this.LJ;
        c1662210tFQ.getClass();
        LifecycleOwner lifecycleOwner = c1662210tFQ.LJFF;
        if (lifecycleOwner != null && (c568780MCjLIZJ = c1662210tFQ.LIZLLL.LIZJ(str)) != null) {
            c568780MCjLIZJ.observe(lifecycleOwner, observer, false);
        }
    }

    @Override // X.InterfaceC1662150tFK
    public final void LJJIIZI(String str, AObserverS263S0100000_33 observer) {
        C568780MCj<Boolean> c568780MCjLIZJ;
        Intrinsics.checkNotNullParameter(observer, "observer");
        C1662210tFQ c1662210tFQ = this.LJ;
        c1662210tFQ.getClass();
        LifecycleOwner lifecycleOwner = c1662210tFQ.LJFF;
        if (lifecycleOwner != null && (c568780MCjLIZJ = c1662210tFQ.LIZ.LIZJ(str)) != null) {
            c568780MCjLIZJ.observe(lifecycleOwner, observer, false);
        }
    }
}
