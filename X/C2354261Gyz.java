package X;

import android.content.Context;
import android.graphics.Bitmap;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonSyntaxException;
import com.ss.android.ugc.aweme.live.alphaplayer.model.DataSource;
import com.ss.android.ugc.aweme.live.alphaplayer.model.MaskSrc;
import java.io.File;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import org.json.JSONException;

/* renamed from: X.1Gyz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2354261Gyz implements InterfaceC1640390sgE {
    public Context LIZ;
    public LifecycleOwner LIZIZ;
    public InterfaceC1606650rno LIZJ;
    public InterfaceC2354451GzI LIZLLL;
    public InterfaceC21407218jL LJFF;
    public C658060Pkn LJI;
    public C1639810sfI LJII;
    public final Object LJ = new Object();
    public final C2354461GzJ LJIIIZ = new InterfaceC21407118jK() { // from class: X.1GzJ
        @Override // X.InterfaceC21407118jK
        public final void LIZ() {
            InterfaceC1606650rno interfaceC1606650rno = this.LIZ.LIZJ;
            if (interfaceC1606650rno != null) {
                interfaceC1606650rno.onEnd();
            }
        }

        @Override // X.InterfaceC21407118jK
        public final void LIZLLL() {
            InterfaceC1606650rno interfaceC1606650rno = this.LIZ.LIZJ;
            if (interfaceC1606650rno != null) {
                interfaceC1606650rno.onStart();
            }
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Code restructure failed: missing block: B:47:0x00df, code lost:
        
            if (r9 > r7) goto L61;
         */
        /* JADX WARN: Code restructure failed: missing block: B:50:0x00e4, code lost:
        
            if (r9 > r7) goto L40;
         */
        /* JADX WARN: Code restructure failed: missing block: B:60:0x00fd, code lost:
        
            if (r9 > r7) goto L61;
         */
        @Override // X.InterfaceC21407118jK
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void LIZIZ(int r13, int r14, com.ss.android.ugc.aweme.live.alphaplayer.model.DataSource.ScaleType r15) {
            /*
                Method dump skipped, instructions count: 426
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: X.C2354461GzJ.LIZIZ(int, int, com.ss.android.ugc.aweme.live.alphaplayer.model.DataSource$ScaleType):void");
        }
    };
    public final C2354291Gz2 LJIIJ = new InterfaceC21406918jI() { // from class: X.1Gz2
        @Override // X.InterfaceC21406918jI
        public final void LIZJ(Map<String, String> map) {
            View view;
            Object obj;
            InterfaceC1606650rno interfaceC1606650rno = this.LIZ.LIZJ;
            if (interfaceC1606650rno != null) {
                HashMap map2 = new HashMap(map);
                map2.put("player_type", this.LIZ.getPlayerType());
                InterfaceC21407218jL interfaceC21407218jL = this.LIZ.LJFF;
                View view2 = null;
                if (interfaceC21407218jL != null) {
                    view = interfaceC21407218jL.getView();
                } else {
                    view = null;
                }
                String str = "0";
                if (view != null) {
                    InterfaceC21407218jL interfaceC21407218jL2 = this.LIZ.LJFF;
                    if (interfaceC21407218jL2 != null) {
                        view2 = interfaceC21407218jL2.getView();
                    }
                    if (view2 instanceof SurfaceView) {
                        obj = "0";
                    } else {
                        obj = ProfileManager.VERSION;
                    }
                    map2.put("view_type", obj);
                }
                C658060Pkn c658060Pkn = this.LIZ.LJI;
                if (c658060Pkn != null && (c658060Pkn instanceof C21245417yL)) {
                    C21245417yL c21245417yL = (C21245417yL) c658060Pkn;
                    HashMap map3 = new HashMap();
                    int intOption = c21245417yL.g.getIntOption(47);
                    int intOption2 = c21245417yL.g.getIntOption(45);
                    int intOption3 = c21245417yL.g.getIntOption(43);
                    map3.put("tt_player_type", String.valueOf(intOption));
                    map3.put("tt_codec_id", String.valueOf(intOption2));
                    map3.put("tt_codec_type", String.valueOf(intOption3));
                    if (c21245417yL.n) {
                        str = ProfileManager.VERSION;
                    }
                    map3.put("enable_sr", str);
                    map2.putAll(map3);
                }
                interfaceC1606650rno.LIZIZ(map2);
            }
        }

        @Override // X.InterfaceC21406918jI
        public final void LIZIZ(Exception exc, String str) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("create ");
            sb.append(str);
            sb.append(" failure, errorMsg: ");
            C21223317um.LIZIZ("LiveGiftPlay", StringBuilderCache.release(sb), exc);
        }

        @Override // X.InterfaceC21406918jI
        public final void LIZ(int i, int i2, String str, String str2, boolean z) {
            synchronized (this.LIZ.LJ) {
                InterfaceC2354451GzI interfaceC2354451GzI = this.LIZ.LIZLLL;
                if (interfaceC2354451GzI != null) {
                    interfaceC2354451GzI.LIZ(i, i2, str, str2, z);
                }
            }
        }
    };
    public final C21245517yM LJIIIIZZ = C1640800sgt.LIZLLL();

    @Override // X.InterfaceC1640390sgE
    public final void LJIIIZ() {
        this.LIZJ = null;
    }

    @Override // X.InterfaceC1640390sgE
    public final void cancel() {
        InterfaceC21407218jL interfaceC21407218jL = this.LJFF;
        if (interfaceC21407218jL != null) {
            interfaceC21407218jL.cancel();
        }
    }

    @Override // X.InterfaceC1640390sgE
    public final void LJII() {
        synchronized (this.LJ) {
            this.LIZLLL = null;
        }
    }

    @Override // X.InterfaceC1640390sgE
    public final String getPlayerType() {
        InterfaceC21407218jL interfaceC21407218jL = this.LJFF;
        if (interfaceC21407218jL != null) {
            return interfaceC21407218jL.getPlayerType();
        }
        return "unknown";
    }

    @Override // X.InterfaceC1640390sgE
    public final boolean isPlaying() {
        InterfaceC21407218jL interfaceC21407218jL = this.LJFF;
        if (interfaceC21407218jL != null && interfaceC21407218jL.isPlaying()) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1640390sgE
    public final int getDuration() {
        try {
            return this.LJI.getVideoInfo().getDuration();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.gi.pla.bu.ef.pl.liv303", "gdu", "java/lang/Exception", ProfileManager.VERSION);
            return 0;
        }
    }

    @Override // X.InterfaceC1640390sgE
    public final void LJI() {
        if (this.LJFF != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("stopWhenSlideSwitch() called with: playerController = [");
            sb.append(this.LJFF);
            sb.append("]");
            C21223317um.LIZ("LiveGiftPlay", StringBuilderCache.release(sb));
            this.LJFF.reset();
        }
    }

    @Override // X.InterfaceC1640390sgE
    public final void release() {
        if (this.LJFF != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("release() called with: playerController = [");
            sb.append(this.LJFF);
            sb.append("]");
            C21223317um.LIZ("LiveGiftPlay", StringBuilderCache.release(sb));
            this.LJFF.LJIIIIZZ(null);
            this.LJFF.LIZIZ(null);
            this.LJFF.release();
            this.LJFF = null;
        }
        this.LIZIZ = null;
        this.LIZ = null;
        this.LIZJ = null;
        synchronized (this.LJ) {
            this.LIZLLL = null;
        }
    }

    @Override // X.InterfaceC1640390sgE
    public final void LJIIIIZZ(C1640360sgB c1640360sgB) {
        this.LIZJ = c1640360sgB;
    }

    @Override // X.InterfaceC1640390sgE
    public final void LJIIL(C1639810sfI c1639810sfI) {
        this.LJII = c1639810sfI;
    }

    @Override // X.InterfaceC1640390sgE
    public final void LJIIJ(InterfaceC2354451GzI interfaceC2354451GzI) {
        synchronized (this.LJ) {
            this.LIZLLL = interfaceC2354451GzI;
        }
    }

    @Override // X.InterfaceC1640390sgE
    public final void LJIIJJI(final C1640430sgI c1640430sgI) {
        InterfaceC21407218jL interfaceC21407218jL = this.LJFF;
        if (interfaceC21407218jL != null) {
            Objects.requireNonNull(c1640430sgI);
            interfaceC21407218jL.LJFF(new InterfaceC2335641GNz() { // from class: X.1GzD
                @Override // X.InterfaceC2335641GNz
                public final void onProgress(long j) {
                    c1640430sgI.onProgress(j);
                }
            }, 50L);
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.1GzJ] */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.1Gz2] */
    public C2354261Gyz(Context context) {
        this.LIZ = context;
    }

    @Override // X.InterfaceC1640390sgE
    public final void LIZ(ViewGroup viewGroup) {
        if (this.LJFF != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("attachAlphaView() called with: playerController = [");
            sb.append(this.LJFF);
            sb.append("]");
            C21223317um.LIZ("LiveGiftPlay", StringBuilderCache.release(sb));
            this.LJFF.LIZ(viewGroup);
        }
    }

    @Override // X.InterfaceC1640390sgE
    public final void LIZJ(ViewGroup viewGroup) {
        if (this.LJFF != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("detachAlphaView() called with: playerController = [");
            sb.append(this.LJFF);
            sb.append("]");
            C21223317um.LIZ("LiveGiftPlay", StringBuilderCache.release(sb));
            this.LJFF.LIZJ(viewGroup);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0099  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(androidx.lifecycle.LifecycleOwner r8) {
        /*
            r7 = this;
            r7.LIZIZ = r8
            android.content.Context r0 = r7.LIZ
            if (r0 == 0) goto L8d
            if (r8 == 0) goto L8d
            X.18jL r0 = r7.LJFF
            if (r0 == 0) goto Lf
            r0.release()
        Lf:
            X.1GaQ r4 = new X.1GaQ
            r4.<init>()
            android.content.Context r0 = r7.LIZ
            r4.LIZ = r0
            androidx.lifecycle.LifecycleOwner r0 = r7.LIZIZ
            r4.LIZIZ = r0
            X.17yM r2 = r7.LJIIIIZZ
            boolean r0 = r2.LIZLLL
            r4.LJI = r0
            int r0 = r2.LJ
            r4.LJ = r0
            int r0 = r2.LJFF
            r4.LJFF = r0
            long r0 = r2.LJII
            r4.LJII = r0
            long r0 = r2.LJIIIIZZ
            r4.LJIIIIZZ = r0
            kotlin.properties.ReadOnlyProperty r1 = X.C1640800sgt.LJJIJIIJIL
            kotlin.reflect.KProperty<java.lang.Object>[] r6 = X.C1640800sgt.LIZ
            r0 = 33
            r0 = r6[r0]
            r5 = 0
            java.lang.Object r0 = r1.getValue(r5, r0)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            r4.LJIIIZ = r0
            boolean r0 = com.bytedance.android.livesdk.padutils.PadConfigUtils.LIZJ()
            r3 = 1
            if (r0 != 0) goto L54
            boolean r0 = X.C1648180ssn.LIZ()
            if (r0 == 0) goto L56
        L54:
            r4.LIZJ = r3
        L56:
            int r1 = X.C1640800sgt.LJFF()
            if (r1 != r3) goto L8e
            boolean r0 = X.C1649330sue.LJIILJJIL()
            if (r0 != 0) goto L99
            X.1FRC r2 = new X.1FRC
            r2.<init>()
        L67:
            r7.LJI = r2
            kotlin.properties.ReadOnlyProperty r1 = X.C1640800sgt.LJJ
            r0 = 22
            r0 = r6[r0]
            java.lang.Object r0 = r1.getValue(r5, r0)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L7d
            r4.LIZJ = r3
        L7d:
            X.1GzU r1 = new X.1GzU
            r1.<init>(r4, r2)
            r7.LJFF = r1
            X.1GzJ r0 = r7.LJIIIZ
            r1.h = r0
            X.1Gz2 r0 = r7.LJIIJ
            r1.LIZIZ(r0)
        L8d:
            return
        L8e:
            r0 = 4
            if (r1 != r0) goto L99
            X.17yL r2 = new X.17yL
            android.content.Context r0 = r7.LIZ
            r2.<init>(r0)
            goto L67
        L99:
            X.17yT r2 = new X.17yT
            android.content.Context r0 = r7.LIZ
            r2.<init>(r0)
            goto L67
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2354261Gyz.LIZIZ(androidx.lifecycle.LifecycleOwner):void");
    }

    @Override // X.InterfaceC1640390sgE
    public final void LIZLLL(Bitmap bitmap, String str) {
        InterfaceC21407218jL interfaceC21407218jL = this.LJFF;
        if (interfaceC21407218jL != null) {
            MaskSrc maskSrc = new MaskSrc();
            maskSrc.setName(str);
            maskSrc.setType(1);
            maskSrc.setBitmap(bitmap);
            interfaceC21407218jL.LJIIIZ(maskSrc);
        }
    }

    @Override // X.InterfaceC1640390sgE
    public final int LJFF(long j, String str) throws JSONException {
        if (this.LJFF != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("start() called with: playerController = [");
            sb.append(this.LJFF);
            sb.append("]");
            C21223317um.LIZ("LiveGiftPlay", StringBuilderCache.release(sb));
            String strLIZ = C443490HKm.LIZ(str);
            String strLIZJ = C443490HKm.LIZJ(strLIZ);
            if (strLIZJ != null && !strLIZJ.isEmpty()) {
                try {
                    C1640320sg7 c1640320sg7 = (C1640320sg7) GsonProtectorUtils.fromJson(C0E5W.LIZJ, strLIZJ, C1640320sg7.class);
                    if (c1640320sg7 != null) {
                        DataSource dataSource = new DataSource();
                        dataSource.setMessageId(j);
                        if (c1640320sg7.LIZIZ != null) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append(str);
                            sb2.append(File.separator);
                            sb2.append(c1640320sg7.LIZIZ.LIZ);
                            DataSource.DataInfo dataInfo = new DataSource.DataInfo(StringBuilderCache.release(sb2));
                            dataInfo.setScaleType(c1640320sg7.LIZIZ.LIZIZ);
                            dataInfo.setVersion(c1640320sg7.LIZIZ.LIZJ);
                            dataInfo.setTotalFrame(c1640320sg7.LIZIZ.LIZLLL);
                            dataInfo.setVideoWidth(c1640320sg7.LIZIZ.LJI);
                            dataInfo.setVideoHeight(c1640320sg7.LIZIZ.LJII);
                            dataInfo.setActualWidth(c1640320sg7.LIZIZ.LJ);
                            dataInfo.setActualHeight(c1640320sg7.LIZIZ.LJFF);
                            dataInfo.setAlphaArea(c1640320sg7.LIZIZ.LJIIIIZZ);
                            dataInfo.setRgbArea(c1640320sg7.LIZIZ.LJIIIZ);
                            dataInfo.setMasks(c1640320sg7.LIZIZ.LJIIJ);
                            dataSource.setLandscapeDataInfo(dataInfo);
                        }
                        if (c1640320sg7.LIZ != null) {
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append(str);
                            sb3.append(File.separator);
                            sb3.append(c1640320sg7.LIZ.LIZ);
                            DataSource.DataInfo dataInfo2 = new DataSource.DataInfo(StringBuilderCache.release(sb3));
                            dataInfo2.setScaleType(c1640320sg7.LIZ.LIZIZ);
                            dataInfo2.setVersion(c1640320sg7.LIZ.LIZJ);
                            dataInfo2.setTotalFrame(c1640320sg7.LIZ.LIZLLL);
                            dataInfo2.setVideoWidth(c1640320sg7.LIZ.LJI);
                            dataInfo2.setVideoHeight(c1640320sg7.LIZ.LJII);
                            dataInfo2.setActualWidth(c1640320sg7.LIZ.LJ);
                            dataInfo2.setActualHeight(c1640320sg7.LIZ.LJFF);
                            dataInfo2.setAlphaArea(c1640320sg7.LIZ.LJIIIIZZ);
                            dataInfo2.setRgbArea(c1640320sg7.LIZ.LJIIIZ);
                            dataInfo2.setMasks(c1640320sg7.LIZ.LJIIJ);
                            dataSource.setPortraitDataInfo(dataInfo2);
                            if (PadConfigUtils.LIZJ() || C1648180ssn.LIZ()) {
                                dataSource.setLandscapeDataInfo(dataInfo2);
                            }
                        }
                        C658060Pkn c658060Pkn = this.LJI;
                        if (c658060Pkn instanceof C21245417yL) {
                            ((C21245417yL) c658060Pkn).l = this.LJII;
                        }
                        this.LJFF.LJI(dataSource);
                        return 12;
                    }
                } catch (JsonSyntaxException e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.li.gi.pla.bu.ef.pl.liv303", "st", "com/google/gson/JsonSyntaxException", ProfileManager.VERSION);
                    C21223317um.LIZIZ("LiveGiftPlay", "videoFileModel parse fail", e);
                    if (C1641430shu.LIZIZ()) {
                        String strLJIIIIZZ = C1642800sk7.LJIIIIZZ(String.valueOf(j));
                        if (strLJIIIIZZ == null) {
                            strLJIIIIZZ = "0";
                        }
                        C1642800sk7.LJIL(strLIZJ, strLJIIIIZZ);
                    }
                }
                synchronized (this.LJ) {
                    InterfaceC2354451GzI interfaceC2354451GzI = this.LIZLLL;
                    if (interfaceC2354451GzI != null) {
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("Gson convert failed: ");
                        sb4.append(strLIZJ.replaceAll("\\s", ""));
                        interfaceC2354451GzI.LIZ(10, 0, "", StringBuilderCache.release(sb4), false);
                    }
                }
                C1651820syf.LIZJ(str);
                return 10;
            }
            boolean zExists = new File(strLIZ).exists();
            synchronized (this.LJ) {
                InterfaceC2354451GzI interfaceC2354451GzI2 = this.LIZLLL;
                if (interfaceC2354451GzI2 != null) {
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("configJson is null; exist:");
                    sb5.append(zExists);
                    interfaceC2354451GzI2.LIZ(9, 0, "", StringBuilderCache.release(sb5), false);
                }
            }
            C1651820syf.LIZJ(str);
            return 9;
        }
        synchronized (this.LJ) {
            InterfaceC2354451GzI interfaceC2354451GzI3 = this.LIZLLL;
            if (interfaceC2354451GzI3 != null) {
                interfaceC2354451GzI3.LIZ(11, 0, "", "player controller is null", false);
            }
        }
        return 11;
    }

    @Override // X.InterfaceC1640390sgE
    public final void LJ(int i, String str, String str2, String str3, boolean z) {
        InterfaceC21407218jL interfaceC21407218jL = this.LJFF;
        if (interfaceC21407218jL != null) {
            MaskSrc maskSrc = new MaskSrc();
            maskSrc.setName(str);
            maskSrc.setType(0);
            maskSrc.setTextColor(str3);
            maskSrc.setTextSize(i);
            maskSrc.setBold(z);
            maskSrc.setText(str2);
            maskSrc.setFixSpecialSymbolHeight(((Boolean) C1640800sgt.LJJJ.getValue(null, C1640800sgt.LIZ[39])).booleanValue());
            interfaceC21407218jL.LJIIIZ(maskSrc);
        }
    }
}
