package com.bytedance.android.live.soloktv.timeline;

import X.AbstractC660370PoW;
import X.C0AJX;
import X.C0CKT;
import X.C1637570sbg;
import X.C269880Ab9;
import X.C442650HHg;
import X.C652510Pbq;
import X.C652520Pbr;
import X.C653420PdJ;
import X.C653460PdN;
import X.C653470PdO;
import X.C653480PdP;
import X.C653550PdW;
import X.C653560PdX;
import X.C653580PdZ;
import X.C653630Pde;
import X.C653880Pe3;
import X.C653890Pe4;
import X.C653900Pe5;
import X.C653970PeC;
import X.C657270PjW;
import X.C657280PjX;
import X.C657300PjZ;
import X.C657310Pja;
import X.C657320Pjb;
import X.C659950Pnq;
import X.C660000Pnv;
import X.C660030Pny;
import X.C660360PoV;
import X.C660480Poh;
import X.C660490Poi;
import X.C660510Pok;
import X.C660590Pos;
import X.C660760Pp9;
import X.C660770PpA;
import X.C660820PpF;
import X.C661020PpZ;
import X.C668970Q5s;
import X.C945080aal;
import X.InterfaceC618910O9e;
import Y.AConsumerS102S0100000_15;
import Y.AOSubscribeS766S0100000_15;
import android.app.Application;
import android.graphics.Bitmap;
import android.graphics.PointF;
import android.util.Log;
import android.view.Surface;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.monitor.LiveTracingMonitor;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.liveinteract.api.fulllink.LinkMonitorData;
import com.bytedance.android.live.soloktv.record.SoloKtvRecordManager;
import com.bytedance.android.live.soloktv.timeline.resource.midi.v2.MidiViewResourceV2;
import com.bytedance.android.live.soloktv.view.FakeViewRoot;
import com.bytedance.android.live.soloktv.view.SegmentSelectResult;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IHostPlugin;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxH;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;
import com.ss.bytedance.ies.audiorecord.api.IAudioEffectService;
import com.ss.bytedance.ies.videoclip.IVideoClipService;
import com.ss.bytedance.ies.videoclip.api.configuration.IESVideoClipAudioConfiguration;
import com.ss.bytedance.ies.videoclip.api.export.ExportCallbackHandlerProxy;
import com.ss.bytedance.ies.videoclip.api.export.ExportConfigProxy;
import com.ss.bytedance.ies.videoclip.api.export.IExporter;
import com.ss.bytedance.ies.videoclip.api.player.Callback;
import com.ss.bytedance.ies.videoclip.api.player.IPlayer;
import com.ss.bytedance.ies.videoclip.api.resource.AssetResource;
import com.ss.bytedance.ies.videoclip.api.segment.VideoClipSegment;
import com.ss.bytedance.ies.videoclip.api.timeline.ITimeLine;
import com.ss.bytedance.ies.videoclip.api.timeline.RenderLayoutModeProxy;
import com.ss.bytedance.ies.videoclip.api.track.VideoClipTrack;
import com.ss.bytedance.ies.videoclip.api.track.VideoConfiguration;
import com.ss.bytedance.ies.videoclip.api.track.VideoConfigurationContentMode;
import com.ss.bytedance.ies.videoclip.base.CGRect;
import com.ss.bytedance.ies.videoclip.base.CGSize;
import com.ss.bytedance.ies.videoclip.base.CMTime;
import com.ss.bytedance.ies.videoclip.base.CMTimeRange;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.UUID;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.LongIterator;
import kotlin.internal.ProgressionUtilKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS369S0000000_15;
import kotlin.jvm.internal.ALambdaS15S0120000_15;
import kotlin.jvm.internal.ALambdaS181S0101000_37;
import kotlin.jvm.internal.ALambdaS868S0100000_37;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt___StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class SoloKtvTimelineManager implements IPlayer.PlayerListener, InterfaceC618910O9e {
    public static final int LJJ;
    public static final int LJJI;
    public static final TokenCert LJJIFFI;
    public static final TokenCert LJJII;
    public static final String LJJIII;
    public static final String LJJIIJ;
    public static final String LJJIIJZLJL;
    public static final String LJJIIZ;
    public static final String LJJIIZI;
    public static final String LJJIJ;
    public static final String LJJIJIIJI;
    public static final String LJJIJIIJIL;
    public static final int LJJIJIL;
    public static final int LJJIJL;
    public static final int LJJIJLIJ;
    public static final int LJJIL;
    public static final int LJJIZ;
    public final C653900Pe5 LIZ;
    public final FakeViewRoot LIZIZ;
    public final float LIZJ;
    public final float LIZLLL;
    public final String LJ;
    public final int LJFF;
    public final C660770PpA LJI;
    public final boolean LJII;
    public final ITimeLine LJIIIIZZ;
    public IPlayer LJIIIZ;
    public MidiViewResourceV2 LJIIJ;
    public IPlayer.PlayerListener LJIIJJI;
    public boolean LJIIL;
    public IPlayer.PlayerStatus LJIILIIL;
    public int LJIILJJIL;
    public int LJIILL;
    public long LJIILLIIL;
    public CMTime LJIIZILJ;
    public Surface LJIJ;
    public final C660490Poi LJIJI;
    public final C660760Pp9 LJIJJ;
    public final CompositeDisposable LJIJJLI;
    public volatile boolean LJIL;

    public SoloKtvTimelineManager(C653900Pe5 c653900Pe5, FakeViewRoot fakeViewRoot, float f, float f2, String str, int i, C660770PpA c660770PpA, int i2, int i3, boolean z, int i4) {
        MutableLiveData<Boolean> mutableLiveData;
        C653890Pe4 c653890Pe4LIZIZ;
        C653470PdO c653470PdOLJFF;
        CopyOnWriteArrayList<C653630Pde> copyOnWriteArrayListLIZIZ;
        C653890Pe4 c653890Pe4LIZIZ2;
        C653900Pe5 c653900Pe52;
        C653900Pe5 c653900Pe53;
        C653550PdW c653550PdWLIZLLL;
        String strLIZLLL;
        C653890Pe4 c653890Pe4LIZIZ3;
        List<C660000Pnv> listLIZLLL;
        IVideoClipService iVideoClipService;
        boolean z2 = z;
        int i5 = i3;
        C660770PpA c660770PpA2 = c660770PpA;
        FakeViewRoot fakeViewRoot2 = (i4 & 2) != 0 ? null : fakeViewRoot;
        c660770PpA2 = (i4 & 64) != 0 ? null : c660770PpA2;
        i2 = (i4 & 128) != 0 ? LJJIJIL : i2;
        i5 = (i4 & 256) != 0 ? LJJIL : i5;
        z2 = (i4 & 512) != 0 ? false : z2;
        this.LIZ = c653900Pe5;
        this.LIZIZ = fakeViewRoot2;
        this.LIZJ = f;
        this.LIZLLL = f2;
        this.LJ = str;
        this.LJFF = i;
        this.LJI = c660770PpA2;
        this.LJII = z2;
        this.LJIILIIL = IPlayer.PlayerStatus.IDLE;
        CMTime CMTimeZero = CMTime.CMTimeZero;
        Intrinsics.checkNotNullExpressionValue(CMTimeZero, "CMTimeZero");
        this.LJIIZILJ = CMTimeZero;
        this.LJIJI = new C660490Poi();
        this.LJIJJLI = new CompositeDisposable();
        IHostPlugin iHostPlugin = (IHostPlugin) ServiceManager.getService(IHostPlugin.class);
        ITimeLine iTimeLineNewTimeLine = (iHostPlugin == null || (iVideoClipService = (IVideoClipService) iHostPlugin.getOrNull(IVideoClipService.class)) == null) ? null : iVideoClipService.newTimeLine();
        this.LJIIIIZZ = iTimeLineNewTimeLine;
        C653560PdX.LIZ.getClass();
        if (!C653560PdX.LJIIIZ() || c660770PpA2 == null) {
            if (c653900Pe5 != null) {
                CopyOnWriteArrayList<C653460PdN> copyOnWriteArrayListLIZIZ2 = c653900Pe5.LIZIZ().LIZ().LIZIZ();
                List<C0AJX> listLIZIZ = c653900Pe5.LIZLLL().LIZIZ();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("buildAtomsphereColorTrack audioRecordList size=");
                sb.append(copyOnWriteArrayListLIZIZ2.size());
                sb.append(", colorList size=");
                sb.append(listLIZIZ != null ? Integer.valueOf(listLIZIZ.size()) : null);
                String strRelease = StringBuilderCache.release(sb);
                String strLIZIZ = C269880Ab9.LIZIZ();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("SoloKtvTimelineManager");
                sb2.append(" :");
                sb2.append(strRelease);
                sb2.append(", invoke class :");
                sb2.append(SoloKtvTimelineManager.class.getSimpleName());
                ALogger.i(strLIZIZ, StringBuilderCache.release(sb2));
                if (copyOnWriteArrayListLIZIZ2.size() > 0 && listLIZIZ != null && !listLIZIZ.isEmpty()) {
                    C653460PdN c653460PdN = (C653460PdN) CollectionsKt___CollectionsKt.last((List) copyOnWriteArrayListLIZIZ2);
                    long jLJFF = C653560PdX.LJFF(c653900Pe5);
                    if (jLJFF > 0) {
                        long j = jLJFF - (jLJFF % 33);
                        float fLJFF = c653900Pe5.LIZLLL().LJFF();
                        long jLIZIZ = c653460PdN.LIZIZ() + c653460PdN.LJFF();
                        SegmentSelectResult segmentSelectResultLJII = c653900Pe5.LIZIZ().LJII();
                        jLIZIZ = segmentSelectResultLJII != null ? jLIZIZ - segmentSelectResultLJII.LIZLLL() : jLIZIZ;
                        ArrayList arrayList = new ArrayList();
                        float f3 = LJJ / fLJFF;
                        long j2 = jLIZIZ / j;
                        C660590Pos c660590Pos = new C660590Pos(f3);
                        if (j2 > 0) {
                            Iterator<Long> it = RangesKt___RangesKt.until(0, j2).iterator();
                            while (it.hasNext()) {
                                CMTime cMTime = new CMTime((((LongIterator) it).nextLong() * j) / 1000.0f);
                                CMTime cMTime2 = new CMTime(j / 1000.0f);
                                C657300PjZ c657300PjZ = new C657300PjZ(f3, j, listLIZIZ == null ? new ArrayList<>() : listLIZIZ);
                                VideoConfiguration videoConfiguration = new VideoConfiguration();
                                videoConfiguration.setFrame(new CGRect(new PointF(0.0f, 0.0f), new CGSize(LJJ, LJJI - c660590Pos.LIZ)));
                                videoConfiguration.setCenterMode(VideoConfigurationContentMode.aspectFill);
                                CMTime cMTime3 = CMTime.CMTimeZero;
                                Intrinsics.checkExpressionValueIsNotNull(cMTime3, "CMTime.CMTimeZero");
                                arrayList.add(new VideoClipSegment(cMTime, cMTime2, c657300PjZ, 0L, cMTime3, null, videoConfiguration));
                            }
                        }
                        long j3 = jLIZIZ % j;
                        if (j3 > 0) {
                            CMTime cMTime4 = new CMTime((j2 * j) / 1000.0f);
                            CMTime cMTime5 = new CMTime(j3 / 1000.0f);
                            C657300PjZ c657300PjZ2 = new C657300PjZ(f3, j, listLIZIZ == null ? new ArrayList<>() : listLIZIZ);
                            VideoConfiguration videoConfiguration2 = new VideoConfiguration();
                            videoConfiguration2.setFrame(new CGRect(new PointF(0.0f, 0.0f), new CGSize(LJJ, LJJI - c660590Pos.LIZ)));
                            videoConfiguration2.setCenterMode(VideoConfigurationContentMode.aspectFill);
                            CMTime cMTime6 = CMTime.CMTimeZero;
                            Intrinsics.checkExpressionValueIsNotNull(cMTime6, "CMTime.CMTimeZero");
                            arrayList.add(new VideoClipSegment(cMTime4, cMTime5, c657300PjZ2, 0L, cMTime6, null, videoConfiguration2));
                        }
                        ITimeLine iTimeLine = this.LJIIIIZZ;
                        if (iTimeLine != null) {
                            iTimeLine.addVideoTrack(LJJIIZ, new VideoClipTrack(arrayList));
                        }
                    }
                }
            }
            C653900Pe5 c653900Pe54 = this.LIZ;
            if (c653900Pe54 != null) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("buildVideoTrack videoFilePath=");
                sb3.append(c653900Pe54.LIZLLL().LIZLLL());
                String strRelease2 = StringBuilderCache.release(sb3);
                String strLIZIZ2 = C269880Ab9.LIZIZ();
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("SoloKtvTimelineManager");
                sb4.append(" :");
                sb4.append(strRelease2);
                sb4.append(", invoke class :");
                sb4.append(SoloKtvTimelineManager.class.getSimpleName());
                ALogger.i(strLIZIZ2, StringBuilderCache.release(sb4));
                SegmentSelectResult segmentSelectResultLJII2 = c653900Pe54.LIZIZ().LJII();
                String strLIZLLL2 = c653900Pe54.LIZLLL().LIZLLL();
                if (strLIZLLL2 != null && strLIZLLL2.length() > 0) {
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("buildVideoTrack File isExist=");
                    sb5.append(new File(strLIZLLL2).exists());
                    String strRelease3 = StringBuilderCache.release(sb5);
                    String strLIZIZ3 = C269880Ab9.LIZIZ();
                    StringBuilder sb6 = StringBuilderCache.get();
                    sb6.append("SoloKtvTimelineManager");
                    sb6.append(" :");
                    sb6.append(strRelease3);
                    sb6.append(", invoke class :");
                    sb6.append(SoloKtvTimelineManager.class.getSimpleName());
                    ALogger.i(strLIZIZ3, StringBuilderCache.release(sb6));
                    float fLJFF2 = c653900Pe54.LIZLLL().LJFF();
                    CopyOnWriteArrayList<C653460PdN> copyOnWriteArrayListLIZIZ3 = c653900Pe54.LIZIZ().LIZ().LIZIZ();
                    if (copyOnWriteArrayListLIZIZ3.isEmpty()) {
                        String strLIZIZ4 = C269880Ab9.LIZIZ();
                        StringBuilder sb7 = StringBuilderCache.get();
                        sb7.append("SoloKtvTimelineManager");
                        sb7.append(" :");
                        sb7.append("buildVideoTrack audioRecordList is empty");
                        sb7.append(", invoke class :");
                        sb7.append(SoloKtvTimelineManager.class.getSimpleName());
                        ALogger.i(strLIZIZ4, StringBuilderCache.release(sb7));
                    } else {
                        long jLIZIZ2 = ((C653460PdN) CollectionsKt___CollectionsKt.last((List) copyOnWriteArrayListLIZIZ3)).LIZIZ() + ((C653460PdN) CollectionsKt___CollectionsKt.last((List) copyOnWriteArrayListLIZIZ3)).LJFF();
                        jLIZIZ2 = segmentSelectResultLJII2 != null ? jLIZIZ2 - segmentSelectResultLJII2.LIZLLL() : jLIZIZ2;
                        C653560PdX.LIZ.getClass();
                        long jLJFF2 = C653560PdX.LJFF(c653900Pe54);
                        StringBuilder sb8 = StringBuilderCache.get();
                        sb8.append("buildVideoTrack videoDuration=");
                        sb8.append(jLJFF2);
                        String strRelease4 = StringBuilderCache.release(sb8);
                        String strLIZIZ5 = C269880Ab9.LIZIZ();
                        StringBuilder sb9 = StringBuilderCache.get();
                        sb9.append("SoloKtvTimelineManager");
                        sb9.append(" :");
                        sb9.append(strRelease4);
                        sb9.append(", invoke class :");
                        sb9.append(SoloKtvTimelineManager.class.getSimpleName());
                        ALogger.i(strLIZIZ5, StringBuilderCache.release(sb9));
                        if (jLJFF2 > 0) {
                            StringBuilder sb10 = StringBuilderCache.get();
                            sb10.append("buildVideoTrack endTime=");
                            sb10.append(jLIZIZ2);
                            sb10.append(", videoDuration=");
                            sb10.append(jLJFF2);
                            String strRelease5 = StringBuilderCache.release(sb10);
                            String strLIZIZ6 = C269880Ab9.LIZIZ();
                            StringBuilder sb11 = StringBuilderCache.get();
                            sb11.append("SoloKtvTimelineManager");
                            sb11.append(" :");
                            sb11.append(strRelease5);
                            sb11.append(", invoke class :");
                            sb11.append(SoloKtvTimelineManager.class.getSimpleName());
                            ALogger.i(strLIZIZ6, StringBuilderCache.release(sb11));
                            long j4 = jLJFF2 * 1000;
                            long j5 = j4 - (j4 % 33333);
                            long j6 = jLIZIZ2 * 1000;
                            long j7 = j6 / j5;
                            ArrayList arrayList2 = new ArrayList();
                            float f4 = LJJ;
                            float f5 = f4 / fLJFF2;
                            CGRect cGRect = new CGRect(new PointF(0.0f, LJJI - f5), new CGSize(f4, f5));
                            if (j7 > 0) {
                                Iterator<Long> it2 = RangesKt___RangesKt.until(0, j7).iterator();
                                while (it2.hasNext()) {
                                    CMTime cMTime7 = new CMTime(((((LongIterator) it2).nextLong() * j5) / 1000) / 1000.0f);
                                    CMTime cMTime8 = new CMTime((j5 / 1000) / 1000.0f);
                                    AssetResource assetResource = new AssetResource(strLIZLLL2, 1);
                                    VideoConfiguration videoConfiguration3 = new VideoConfiguration();
                                    videoConfiguration3.setFrame(cGRect);
                                    videoConfiguration3.setCenterMode(VideoConfigurationContentMode.aspectFill);
                                    CMTime cMTime9 = CMTime.CMTimeZero;
                                    Intrinsics.checkExpressionValueIsNotNull(cMTime9, "CMTime.CMTimeZero");
                                    arrayList2.add(new VideoClipSegment(cMTime7, cMTime8, assetResource, 0L, cMTime9, null, videoConfiguration3));
                                }
                            }
                            if (j6 % j5 > 0) {
                                CMTime cMTime10 = new CMTime(((j7 * j5) / 1000) / 1000.0f);
                                CMTime cMTime11 = new CMTime((r2 / 1000) / 1000.0f);
                                AssetResource assetResource2 = new AssetResource(strLIZLLL2, 1);
                                VideoConfiguration videoConfiguration4 = new VideoConfiguration();
                                videoConfiguration4.setFrame(cGRect);
                                videoConfiguration4.setCenterMode(VideoConfigurationContentMode.aspectFill);
                                CMTime cMTime12 = CMTime.CMTimeZero;
                                Intrinsics.checkExpressionValueIsNotNull(cMTime12, "CMTime.CMTimeZero");
                                arrayList2.add(new VideoClipSegment(cMTime10, cMTime11, assetResource2, 0L, cMTime12, null, videoConfiguration4));
                            }
                            StringBuilder sb12 = StringBuilderCache.get();
                            sb12.append("buildVideoTrack segments size=");
                            sb12.append(arrayList2.size());
                            String strRelease6 = StringBuilderCache.release(sb12);
                            String strLIZIZ7 = C269880Ab9.LIZIZ();
                            StringBuilder sb13 = StringBuilderCache.get();
                            sb13.append("SoloKtvTimelineManager");
                            sb13.append(" :");
                            sb13.append(strRelease6);
                            sb13.append(", invoke class :");
                            sb13.append(SoloKtvTimelineManager.class.getSimpleName());
                            ALogger.i(strLIZIZ7, StringBuilderCache.release(sb13));
                            ITimeLine iTimeLine2 = this.LJIIIIZZ;
                            if (iTimeLine2 != null) {
                                iTimeLine2.addVideoTrack(LJJIIJZLJL, new VideoClipTrack(arrayList2));
                            }
                        }
                    }
                }
            }
            C653900Pe5 c653900Pe55 = this.LIZ;
            if (c653900Pe55 != null) {
                SegmentSelectResult segmentSelectResultLJII3 = c653900Pe55.LIZIZ().LJII();
                CopyOnWriteArrayList<C653460PdN> copyOnWriteArrayListLIZIZ4 = c653900Pe55.LIZIZ().LIZ().LIZIZ();
                if (copyOnWriteArrayListLIZIZ4.isEmpty()) {
                    String strLIZIZ8 = C269880Ab9.LIZIZ();
                    StringBuilder sb14 = StringBuilderCache.get();
                    sb14.append("SoloKtvTimelineManager");
                    sb14.append(" :");
                    sb14.append("buildVideoMaskTrack audioRecordList is empty");
                    sb14.append(", invoke class :");
                    sb14.append(SoloKtvTimelineManager.class.getSimpleName());
                    ALogger.i(strLIZIZ8, StringBuilderCache.release(sb14));
                } else {
                    float fLJFF3 = c653900Pe55.LIZLLL().LJFF();
                    float f6 = LJJ;
                    float f7 = f6 / fLJFF3;
                    C653460PdN c653460PdN2 = (C653460PdN) CollectionsKt___CollectionsKt.last((List) copyOnWriteArrayListLIZIZ4);
                    long jLIZIZ3 = c653460PdN2.LIZIZ() + c653460PdN2.LJFF();
                    jLIZIZ3 = segmentSelectResultLJII3 != null ? jLIZIZ3 - segmentSelectResultLJII3.LIZLLL() : jLIZIZ3;
                    ArrayList arrayList3 = new ArrayList();
                    CMTime CMTimeZero2 = CMTime.CMTimeZero;
                    Intrinsics.checkNotNullExpressionValue(CMTimeZero2, "CMTimeZero");
                    CMTime cMTime13 = new CMTime(jLIZIZ3 / 1000.0f);
                    C657310Pja c657310Pja = new C657310Pja();
                    VideoConfiguration videoConfiguration5 = new VideoConfiguration();
                    videoConfiguration5.setFrame(new CGRect(new PointF(0.0f, LJJI - f7), new CGSize(f6, C657320Pjb.LIZ)));
                    videoConfiguration5.setCenterMode(VideoConfigurationContentMode.aspectFill);
                    CMTime cMTime14 = CMTime.CMTimeZero;
                    Intrinsics.checkExpressionValueIsNotNull(cMTime14, "CMTime.CMTimeZero");
                    arrayList3.add(new VideoClipSegment(CMTimeZero2, cMTime13, c657310Pja, 0L, cMTime14, null, videoConfiguration5));
                    ITimeLine iTimeLine3 = this.LJIIIIZZ;
                    if (iTimeLine3 != null) {
                        iTimeLine3.addVideoTrack(LJJIJIIJI, new VideoClipTrack(arrayList3));
                    }
                }
            }
            LIZLLL();
            LIZJ();
            FakeViewRoot fakeViewRoot3 = this.LIZIZ;
            if (fakeViewRoot3 != null && (c653900Pe52 = this.LIZ) != null) {
                SegmentSelectResult segmentSelectResultLJII4 = c653900Pe52.LIZIZ().LJII();
                CopyOnWriteArrayList<C653460PdN> copyOnWriteArrayListLIZIZ5 = c653900Pe52.LIZIZ().LIZ().LIZIZ();
                StringBuilder sb15 = StringBuilderCache.get();
                sb15.append("buildLyricsTrack audioRecordList size=");
                sb15.append(copyOnWriteArrayListLIZIZ5.size());
                String strRelease7 = StringBuilderCache.release(sb15);
                String strLIZIZ9 = C269880Ab9.LIZIZ();
                StringBuilder sb16 = StringBuilderCache.get();
                sb16.append("SoloKtvTimelineManager");
                sb16.append(" :");
                sb16.append(strRelease7);
                sb16.append(", invoke class :");
                sb16.append(SoloKtvTimelineManager.class.getSimpleName());
                ALogger.i(strLIZIZ9, StringBuilderCache.release(sb16));
                if (copyOnWriteArrayListLIZIZ5.size() > 0) {
                    C653460PdN c653460PdN3 = (C653460PdN) CollectionsKt___CollectionsKt.last((List) copyOnWriteArrayListLIZIZ5);
                    long jLIZIZ4 = c653460PdN3.LIZIZ() + c653460PdN3.LJFF();
                    ArrayList arrayList4 = new ArrayList();
                    float fLJFF4 = c653900Pe52.LIZLLL().LJFF();
                    float f8 = LJJ;
                    float f9 = f8 / fLJFF4;
                    int i6 = LJJI;
                    float f10 = C660480Poh.LIZ;
                    float f11 = i6;
                    CGRect cGRect2 = new CGRect(new PointF(0.0f, f10), new CGSize(f8, (f11 - f9) - f10));
                    Long lLJ = this.LIZ.LIZJ().LJ();
                    long jLongValue = lLJ != null ? lLJ.longValue() : 0L;
                    C653420PdJ c653420PdJLIZJ = this.LIZ.LIZJ().LIZJ();
                    int iLIZIZ = c653420PdJLIZJ != null ? c653420PdJLIZJ.LIZIZ() : 2;
                    String strLIZJ = c653420PdJLIZJ != null ? c653420PdJLIZJ.LIZJ() : null;
                    CMTime cMTime15 = new CMTime((segmentSelectResultLJII4 != null ? jLIZIZ4 - segmentSelectResultLJII4.LIZLLL() : jLIZIZ4) / 1000.0f);
                    CMTime CMTimeZero3 = CMTime.CMTimeZero;
                    Intrinsics.checkNotNullExpressionValue(CMTimeZero3, "CMTimeZero");
                    C653420PdJ c653420PdJLIZJ2 = this.LIZ.LIZJ().LIZJ();
                    String strLIZ = c653420PdJLIZJ2 != null ? c653420PdJLIZJ2.LIZ() : null;
                    CGSize size = cGRect2.size;
                    Intrinsics.checkNotNullExpressionValue(size, "size");
                    C657270PjW c657270PjW = new C657270PjW(fakeViewRoot3, strLIZ, jLongValue, strLIZJ, iLIZIZ, size, segmentSelectResultLJII4);
                    VideoConfiguration videoConfiguration6 = new VideoConfiguration();
                    videoConfiguration6.setFrame(new CGRect(new PointF(0.0f, f10), new CGSize(f8, (f11 - f9) - f10)));
                    videoConfiguration6.setCenterMode(VideoConfigurationContentMode.aspectFill);
                    CMTime cMTime16 = CMTime.CMTimeZero;
                    Intrinsics.checkExpressionValueIsNotNull(cMTime16, "CMTime.CMTimeZero");
                    arrayList4.add(new VideoClipSegment(CMTimeZero3, cMTime15, c657270PjW, 0L, cMTime16, null, videoConfiguration6));
                    ITimeLine iTimeLine4 = this.LJIIIIZZ;
                    if (iTimeLine4 != null) {
                        iTimeLine4.addVideoTrack(LJJIIZI, new VideoClipTrack(arrayList4));
                    }
                }
            }
            C653580PdZ.G.getClass();
            SoloKtvRecordManager soloKtvRecordManager = C652510Pbq.LIZ().n;
            if (soloKtvRecordManager != null && (mutableLiveData = soloKtvRecordManager.LJIJ) != null && Intrinsics.areEqual(mutableLiveData.getValue(), Boolean.TRUE)) {
                C653900Pe5 c653900Pe56 = this.LIZ;
                SegmentSelectResult segmentSelectResultLJII5 = (c653900Pe56 == null || (c653890Pe4LIZIZ2 = c653900Pe56.LIZIZ()) == null) ? null : c653890Pe4LIZIZ2.LJII();
                C653900Pe5 c653900Pe57 = this.LIZ;
                if (c653900Pe57 != null && (c653890Pe4LIZIZ = c653900Pe57.LIZIZ()) != null && (c653470PdOLJFF = c653890Pe4LIZIZ.LJFF()) != null && (copyOnWriteArrayListLIZIZ = c653470PdOLJFF.LIZIZ()) != null && (!copyOnWriteArrayListLIZIZ.isEmpty())) {
                    CopyOnWriteArrayList<C653460PdN> copyOnWriteArrayListLIZIZ6 = this.LIZ.LIZIZ().LIZ().LIZIZ();
                    StringBuilder sb17 = StringBuilderCache.get();
                    sb17.append("buildMidiTrack audioRecordList size=");
                    sb17.append(copyOnWriteArrayListLIZIZ6.size());
                    String strRelease8 = StringBuilderCache.release(sb17);
                    String strLIZIZ10 = C269880Ab9.LIZIZ();
                    StringBuilder sb18 = StringBuilderCache.get();
                    sb18.append("SoloKtvTimelineManager");
                    sb18.append(" :");
                    sb18.append(strRelease8);
                    sb18.append(", invoke class :");
                    sb18.append(SoloKtvTimelineManager.class.getSimpleName());
                    ALogger.i(strLIZIZ10, StringBuilderCache.release(sb18));
                    C653460PdN c653460PdN4 = (C653460PdN) CollectionsKt___CollectionsKt.lastOrNull((List) copyOnWriteArrayListLIZIZ6);
                    if (c653460PdN4 != null) {
                        long jLJFF3 = c653460PdN4.LJFF() + c653460PdN4.LIZIZ();
                        ArrayList arrayList5 = new ArrayList();
                        float fLJFF5 = this.LIZ.LIZLLL().LJFF();
                        float f12 = LJJ;
                        float f13 = f12 / fLJFF5;
                        CGRect cGRect3 = new CGRect(new PointF(0.0f, (LJJI - f13) + C660820PpF.LIZLLL), new CGSize(f12, C660820PpF.LIZ));
                        List<C653970PeC> list = this.LIZ.LIZIZ().LJFF().LIZIZ;
                        CopyOnWriteArrayList<C653630Pde> copyOnWriteArrayListLIZIZ7 = this.LIZ.LIZIZ().LJFF().LIZIZ();
                        CGSize size2 = cGRect3.size;
                        Intrinsics.checkNotNullExpressionValue(size2, "size");
                        MidiViewResourceV2 midiViewResourceV2 = new MidiViewResourceV2(list, copyOnWriteArrayListLIZIZ7, f13, size2, segmentSelectResultLJII5);
                        this.LJIIJ = midiViewResourceV2;
                        CMTime cMTime17 = segmentSelectResultLJII5 != null ? new CMTime((jLJFF3 - segmentSelectResultLJII5.LIZLLL()) / 1000.0f) : new CMTime(jLJFF3 / 1000.0f);
                        CMTime CMTimeZero4 = CMTime.CMTimeZero;
                        Intrinsics.checkNotNullExpressionValue(CMTimeZero4, "CMTimeZero");
                        VideoConfiguration videoConfiguration7 = new VideoConfiguration();
                        videoConfiguration7.setFrame(cGRect3);
                        videoConfiguration7.setCenterMode(VideoConfigurationContentMode.aspectFill);
                        CMTime cMTime18 = CMTime.CMTimeZero;
                        Intrinsics.checkExpressionValueIsNotNull(cMTime18, "CMTime.CMTimeZero");
                        arrayList5.add(new VideoClipSegment(CMTimeZero4, cMTime17, midiViewResourceV2, 0L, cMTime18, null, videoConfiguration7));
                        ITimeLine iTimeLine5 = this.LJIIIIZZ;
                        if (iTimeLine5 != null) {
                            iTimeLine5.addVideoTrack(LJJIJ, new VideoClipTrack(arrayList5));
                        }
                    }
                }
            }
            FakeViewRoot fakeViewRoot4 = this.LIZIZ;
            if (fakeViewRoot4 != null) {
                fakeViewRoot4.setAllViewsDisplayCallback(this);
            }
        } else {
            if ((LJJIJLIJ & i2) > 0) {
                LIZLLL();
                LIZJ();
            }
            if ((i2 & LJJIJL) > 0) {
                C660760Pp9 c660760Pp9 = new C660760Pp9();
                this.LJIJJ = c660760Pp9;
                C660360PoV c660360PoV = new C660360PoV();
                c660360PoV.LIZ = iTimeLineNewTimeLine;
                c660360PoV.LIZJ = LJJ;
                c660360PoV.LIZLLL = LJJI;
                c660360PoV.LIZIZ = c653900Pe5 != null ? C653880Pe3.LIZ(c653900Pe5) : null;
                c660360PoV.LJ = i5;
                c660760Pp9.LIZIZ(c660770PpA2, c660360PoV);
                ArrayList arrayList6 = new ArrayList();
                if (c653900Pe5 != null && (c653890Pe4LIZIZ3 = c653900Pe5.LIZIZ()) != null && (listLIZLLL = c653890Pe4LIZIZ3.LIZLLL()) != null && !listLIZLLL.isEmpty()) {
                    Iterator<T> it3 = listLIZLLL.iterator();
                    while (it3.hasNext()) {
                        String strLIZ2 = ((C660000Pnv) it3.next()).LIZ();
                        if (strLIZ2 != null) {
                            arrayList6.add(strLIZ2);
                        }
                    }
                }
                if (!(!arrayList6.isEmpty()) && (c653900Pe53 = this.LIZ) != null && (c653550PdWLIZLLL = c653900Pe53.LIZLLL()) != null && (strLIZLLL = c653550PdWLIZLLL.LIZLLL()) != null) {
                    arrayList6.add(strLIZLLL);
                }
                LJIIJ(arrayList6, false, false);
            } else if (c653900Pe5 != null) {
                CopyOnWriteArrayList<C653460PdN> copyOnWriteArrayListLIZIZ8 = c653900Pe5.LIZIZ().LIZ().LIZIZ();
                StringBuilder sb19 = StringBuilderCache.get();
                sb19.append("buildPlaceHolderVideoTrack audioRecordList size=");
                sb19.append(copyOnWriteArrayListLIZIZ8.size());
                String strRelease9 = StringBuilderCache.release(sb19);
                String strLIZIZ11 = C269880Ab9.LIZIZ();
                StringBuilder sb20 = StringBuilderCache.get();
                sb20.append("SoloKtvTimelineManager");
                sb20.append(" :");
                sb20.append(strRelease9);
                sb20.append(", invoke class :");
                sb20.append(SoloKtvTimelineManager.class.getSimpleName());
                ALogger.i(strLIZIZ11, StringBuilderCache.release(sb20));
                if (copyOnWriteArrayListLIZIZ8.size() > 0) {
                    C653460PdN c653460PdN5 = (C653460PdN) CollectionsKt___CollectionsKt.last((List) copyOnWriteArrayListLIZIZ8);
                    if (C653560PdX.LJFF(c653900Pe5) > 0) {
                        long jLIZIZ5 = c653460PdN5.LIZIZ() + c653460PdN5.LJFF();
                        SegmentSelectResult segmentSelectResultLJII6 = c653900Pe5.LIZIZ().LJII();
                        jLIZIZ5 = segmentSelectResultLJII6 != null ? jLIZIZ5 - segmentSelectResultLJII6.LIZLLL() : jLIZIZ5;
                        ArrayList arrayList7 = new ArrayList();
                        CMTime cMTime19 = new CMTime(jLIZIZ5 / 1000.0f);
                        C657280PjX c657280PjX = new C657280PjX();
                        VideoConfiguration videoConfiguration8 = new VideoConfiguration();
                        videoConfiguration8.setFrame(new CGRect(new PointF(0.0f, 0.0f), new CGSize(1.0f, 1.0f)));
                        videoConfiguration8.setCenterMode(VideoConfigurationContentMode.aspectFill);
                        CMTime cMTime20 = CMTime.CMTimeZero;
                        Intrinsics.checkExpressionValueIsNotNull(cMTime20, "CMTime.CMTimeZero");
                        arrayList7.add(new VideoClipSegment(CMTimeZero, cMTime19, c657280PjX, 0L, cMTime20, null, videoConfiguration8));
                        if (iTimeLineNewTimeLine != null) {
                            iTimeLineNewTimeLine.addVideoTrack(LJJIJIIJIL, new VideoClipTrack(arrayList7));
                        }
                    }
                }
            }
        }
        ITimeLine iTimeLine6 = this.LJIIIIZZ;
        if (iTimeLine6 != null) {
            iTimeLine6.setBackgroundColor(0);
        }
        ITimeLine iTimeLine7 = this.LJIIIIZZ;
        if (iTimeLine7 != null) {
            iTimeLine7.setRenderSize(new CGSize(LJJ, LJJI));
        }
        ITimeLine iTimeLine8 = this.LJIIIIZZ;
        if (iTimeLine8 != null) {
            iTimeLine8.setRenderLayoutMode(RenderLayoutModeProxy.aspectFill);
        }
        ITimeLine iTimeLine9 = this.LJIIIIZZ;
        if (iTimeLine9 != null) {
            iTimeLine9.setFrameDuration(new CMTime(0.033333335f));
        }
    }

    @Override // X.InterfaceC618910O9e
    public final void LIZ() {
        IPlayer iPlayer = this.LJIIIZ;
        if (iPlayer != null) {
            iPlayer.seekToTime(CMTime.CMTimeZero, new Callback() { // from class: X.0Pp1
                @Override // com.ss.bytedance.ies.videoclip.api.player.Callback
                public final void call() {
                }
            });
        }
    }

    public final void LJ() {
        IExporter exporter;
        String strLIZIZ = C269880Ab9.LIZIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SoloKtvTimelineManager");
        sb.append(" :");
        sb.append("cancelExport");
        sb.append(", invoke class :");
        sb.append(SoloKtvTimelineManager.class.getSimpleName());
        ALogger.i(strLIZIZ, StringBuilderCache.release(sb));
        ITimeLine iTimeLine = this.LJIIIIZZ;
        if (iTimeLine != null && (exporter = iTimeLine.getExporter()) != null) {
            exporter.cancelExport();
        }
    }

    public final long LJI() {
        C653890Pe4 c653890Pe4LIZIZ;
        C653480PdP c653480PdPLIZ;
        CopyOnWriteArrayList<C653460PdN> copyOnWriteArrayListLIZIZ;
        C653460PdN c653460PdN;
        C653890Pe4 c653890Pe4LIZIZ2;
        SegmentSelectResult segmentSelectResultLJII;
        C653900Pe5 c653900Pe5 = this.LIZ;
        if (c653900Pe5 != null && (c653890Pe4LIZIZ = c653900Pe5.LIZIZ()) != null && (c653480PdPLIZ = c653890Pe4LIZIZ.LIZ()) != null && (copyOnWriteArrayListLIZIZ = c653480PdPLIZ.LIZIZ()) != null && (c653460PdN = (C653460PdN) CollectionsKt___CollectionsKt.lastOrNull((List) copyOnWriteArrayListLIZIZ)) != null) {
            long jLIZIZ = c653460PdN.LIZIZ() + c653460PdN.LJFF();
            C653900Pe5 c653900Pe52 = this.LIZ;
            if (c653900Pe52 != null && (c653890Pe4LIZIZ2 = c653900Pe52.LIZIZ()) != null && (segmentSelectResultLJII = c653890Pe4LIZIZ2.LJII()) != null) {
                return jLIZIZ - segmentSelectResultLJII.LIZLLL();
            }
            return jLIZIZ;
        }
        return 0L;
    }

    public final void LJII() {
        C660760Pp9 c660760Pp9 = this.LJIJJ;
        if (c660760Pp9 != null) {
            Iterator<AbstractC660370PoW<? extends C661020PpZ>> it = c660760Pp9.LIZIZ.iterator();
            while (it.hasNext()) {
                it.next().LJ();
            }
        }
        IPlayer iPlayer = this.LJIIIZ;
        if (iPlayer != null) {
            iPlayer.play();
        }
    }

    static {
        int i;
        int i2;
        if (C668970Q5s.LJJJLZIJ()) {
            i = OpenOptimizeTakePhotoMaxW.OPTION_W;
        } else {
            i = 1080;
        }
        LJJ = i;
        if (C668970Q5s.LJJJLZIJ()) {
            i2 = OpenOptimizeTakePhotoMaxH.OPTION_H;
        } else {
            i2 = 1920;
        }
        LJJI = i2;
        TokenCert.Companion companion = TokenCert.Companion;
        LJJIFFI = companion.with("bpea-solo_ktv_save_toalbum");
        LJJII = companion.with("bpea-solo_ktv_update_album");
        LJJIII = "bgm";
        LJJIIJ = "voice";
        LJJIIJZLJL = UGCMonitor.TYPE_VIDEO;
        LJJIIZ = "atmosphere_color";
        LJJIIZI = "lyric";
        LJJIJ = "midi";
        LJJIJIIJI = "video_mask";
        LJJIJIIJIL = "video_playhold";
        LJJIJIL = 3;
        LJJIJL = 1;
        LJJIJLIJ = 2;
        LJJIL = 1;
        LJJIZ = 2;
    }

    public final void LJIIIZ() {
        IPlayer iPlayer = this.LJIIIZ;
        if (iPlayer != null && iPlayer.isPlaying()) {
            IPlayer iPlayer2 = this.LJIIIZ;
            if (iPlayer2 != null) {
                iPlayer2.pause();
                return;
            }
            return;
        }
        if (this.LJIILIIL != IPlayer.PlayerStatus.PAUSED) {
            MidiViewResourceV2 midiViewResourceV2 = this.LJIIJ;
            if (midiViewResourceV2 != null) {
                midiViewResourceV2.p = true;
                midiViewResourceV2.LIZJ();
            }
            C660760Pp9 c660760Pp9 = this.LJIJJ;
            if (c660760Pp9 != null) {
                Iterator<AbstractC660370PoW<? extends C661020PpZ>> it = c660760Pp9.LIZIZ.iterator();
                while (it.hasNext()) {
                    it.next().LJ();
                }
            }
        }
        IPlayer iPlayer3 = this.LJIIIZ;
        if (iPlayer3 == null) {
            return;
        }
        iPlayer3.play();
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:48:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ() {
        /*
            Method dump skipped, instructions count: 299
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.soloktv.timeline.SoloKtvTimelineManager.LIZJ():void");
    }

    public final void LIZLLL() {
        ITimeLine iTimeLine;
        long jLongValue;
        long jLIZLLL;
        CMTime cMTime;
        C653900Pe5 c653900Pe5 = this.LIZ;
        if (c653900Pe5 != null) {
            CopyOnWriteArrayList<C653460PdN> copyOnWriteArrayListLIZIZ = c653900Pe5.LIZIZ().LIZ().LIZIZ();
            SegmentSelectResult segmentSelectResultLJII = c653900Pe5.LIZIZ().LJII();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("buildBGMAudioTrack audioRecordList size=");
            sb.append(copyOnWriteArrayListLIZIZ.size());
            String strRelease = StringBuilderCache.release(sb);
            String strLIZIZ = C269880Ab9.LIZIZ();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("SoloKtvTimelineManager");
            sb2.append(" :");
            sb2.append(strRelease);
            sb2.append(", invoke class :");
            sb2.append(SoloKtvTimelineManager.class.getSimpleName());
            ALogger.i(strLIZIZ, StringBuilderCache.release(sb2));
            ArrayList arrayList = new ArrayList();
            C660490Poi c660490Poi = this.LJIJI;
            String str = this.LJ;
            IAudioEffectService iAudioEffectService = c660490Poi.LIZ.LIZ;
            if (iAudioEffectService != null) {
                iAudioEffectService.setTuningEffect(str);
            }
            Iterator<C653460PdN> it = copyOnWriteArrayListLIZIZ.iterator();
            while (it.hasNext()) {
                C653460PdN next = it.next();
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    C660510Pok c660510Pok = (C660510Pok) it2.next();
                    if (next.LJFF() <= c660510Pok.LIZIZ) {
                        it2.remove();
                    } else if (next.LJFF() > c660510Pok.LIZIZ && next.LJFF() < c660510Pok.LIZJ) {
                        c660510Pok.LIZJ = next.LJFF();
                    }
                }
                C660510Pok c660510Pok2 = new C660510Pok();
                c660510Pok2.LIZIZ = next.LJFF();
                c660510Pok2.LIZJ = next.LJFF() + next.LIZIZ();
                c660510Pok2.LIZ = next.LIZJ();
                c660510Pok2.LIZLLL = next.LIZ();
                arrayList.add(c660510Pok2);
            }
            ArrayList arrayList2 = new ArrayList();
            Iterator it3 = arrayList.iterator();
            while (it3.hasNext()) {
                C660510Pok c660510Pok3 = (C660510Pok) it3.next();
                long j = c660510Pok3.LIZJ - c660510Pok3.LIZIZ;
                String str2 = c660510Pok3.LIZ;
                if (j > 0 && str2 != null) {
                    int i = c660510Pok3.LIZLLL;
                    if (i != 0) {
                        jLongValue = i;
                    } else {
                        jLongValue = ((Number) C668970Q5s.LJJIJLIJ.getValue(null, C668970Q5s.LIZ[36])).longValue();
                    }
                    if (jLongValue < 0) {
                        jLIZLLL = c660510Pok3.LIZIZ + Math.abs(jLongValue);
                    } else {
                        jLIZLLL = c660510Pok3.LIZIZ;
                    }
                    if (segmentSelectResultLJII != null) {
                        jLIZLLL -= segmentSelectResultLJII.LIZLLL();
                    }
                    CMTime cMTime2 = new CMTime(jLIZLLL / 1000.0f);
                    CMTime cMTime3 = new CMTime(j / 1000.0f);
                    if (jLongValue > 0) {
                        cMTime = new CMTime(jLongValue / 1000.0f);
                    } else {
                        cMTime = CMTime.CMTimeZero;
                    }
                    Intrinsics.checkNotNull(cMTime);
                    AssetResource assetResource = new AssetResource(str2, 3);
                    long j2 = this.LJFF;
                    IESVideoClipAudioConfiguration iESVideoClipAudioConfiguration = new IESVideoClipAudioConfiguration();
                    iESVideoClipAudioConfiguration.setVolume(this.LIZLLL);
                    iESVideoClipAudioConfiguration.addAudioProcessorNode(this.LJIJI);
                    arrayList2.add(new VideoClipSegment(cMTime2, cMTime3, assetResource, j2, cMTime, iESVideoClipAudioConfiguration, null));
                }
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("buildBGMAudioTrack segments size=");
            sb3.append(arrayList2.size());
            String strRelease2 = StringBuilderCache.release(sb3);
            String strLIZIZ2 = C269880Ab9.LIZIZ();
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("SoloKtvTimelineManager");
            sb4.append(" :");
            sb4.append(strRelease2);
            sb4.append(", invoke class :");
            sb4.append(SoloKtvTimelineManager.class.getSimpleName());
            ALogger.i(strLIZIZ2, StringBuilderCache.release(sb4));
            if (arrayList2.size() > 0 && (iTimeLine = this.LJIIIIZZ) != null) {
                iTimeLine.addAudioTrack(LJJIIJ, new VideoClipTrack(arrayList2));
            }
        }
    }

    @Override // com.ss.bytedance.ies.videoclip.api.player.IPlayer.PlayerListener
    public final void onPositionChanged(CMTime cMTime) {
        if (cMTime != null) {
            this.LJIIZILJ = cMTime;
        }
        IPlayer.PlayerListener playerListener = this.LJIIJJI;
        if (playerListener != null) {
            playerListener.onPositionChanged(cMTime);
        }
    }

    @Override // com.ss.bytedance.ies.videoclip.api.player.IPlayer.PlayerListener
    public final void onStatusChanged(IPlayer.PlayerStatus playerStatus) {
        this.LJIILIIL = playerStatus;
        IPlayer.PlayerListener playerListener = this.LJIIJJI;
        if (playerListener != null) {
            playerListener.onStatusChanged(playerStatus);
        }
        C660760Pp9 c660760Pp9 = this.LJIJJ;
        if (c660760Pp9 != null) {
            Iterator<AbstractC660370PoW<? extends C661020PpZ>> it = c660760Pp9.LIZIZ.iterator();
            while (it.hasNext()) {
                it.next().LJFF(playerStatus);
            }
        }
    }

    public final void LJIIIIZZ(float f) {
        float fLJI = LJI() * f;
        MidiViewResourceV2 midiViewResourceV2 = this.LJIIJ;
        if (midiViewResourceV2 != null) {
            midiViewResourceV2.LIZJ();
            long progressionLastElement = ProgressionUtilKt.getProgressionLastElement(0L, (long) fLJI, 30L);
            long j = 0;
            if (0 <= progressionLastElement) {
                while (true) {
                    midiViewResourceV2.LIZIZ(j);
                    if (j == progressionLastElement) {
                        break;
                    } else {
                        j += 30;
                    }
                }
            }
        }
        C660760Pp9 c660760Pp9 = this.LJIJJ;
        if (c660760Pp9 != null) {
            long j2 = (long) fLJI;
            Iterator<AbstractC660370PoW<? extends C661020PpZ>> it = c660760Pp9.LIZIZ.iterator();
            while (it.hasNext()) {
                it.next().LIZJ(j2);
            }
        }
        IPlayer iPlayer = this.LJIIIZ;
        if (iPlayer != null) {
            iPlayer.seekToTime(new CMTime(fLJI / 1000.0f), new Callback() { // from class: X.0Pp2
                @Override // com.ss.bytedance.ies.videoclip.api.player.Callback
                public final void call() {
                }
            });
        }
    }

    public final void LIZIZ(Surface surface, int i, int i2) {
        IPlayer player;
        Intrinsics.checkNotNullParameter(surface, "surface");
        this.LJIJ = surface;
        if (i != this.LJIILJJIL || i2 != this.LJIILL) {
            ITimeLine iTimeLine = this.LJIIIIZZ;
            if (iTimeLine != null) {
                player = iTimeLine.getPlayer(surface, i, i2);
            } else {
                player = null;
            }
            this.LJIIIZ = player;
            if (player != null) {
                player.setPlayerListener(this);
            }
            this.LJIILJJIL = i;
            this.LJIILL = i2;
        }
    }

    public final void LJIIJ(List<String> list, boolean z, boolean z2) {
        C660760Pp9 c660760Pp9 = this.LJIJJ;
        if (c660760Pp9 != null) {
            c660760Pp9.LIZJ(list, new ALambdaS15S0120000_15(z, this, z2, 0), this.LJII);
        }
        Observable observableCreate = Observable.create(new AOSubscribeS766S0100000_15(this, 2));
        Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        RxUtilKt.LIZIZ(observableCreate.compose(new C945080aal()).subscribe(new AConsumerS102S0100000_15((Function1) AFLambdaS369S0000000_15.get$arr$(106), 156), new AConsumerS102S0100000_15((Function1) AFLambdaS369S0000000_15.get$arr$(107), 156)), this.LJIJJLI);
    }

    public final void LJFF(final ExportCallbackHandlerProxy callbackHandlerProxy, final boolean z, final Function2<? super String, ? super Long, Unit> function2) throws JSONException {
        int size;
        IExporter exporter;
        Bitmap bitmap;
        String absolutePath;
        C653890Pe4 c653890Pe4LIZIZ;
        C653480PdP c653480PdPLIZ;
        CopyOnWriteArrayList<C653460PdN> copyOnWriteArrayListLIZIZ;
        Intrinsics.checkNotNullParameter(callbackHandlerProxy, "callbackHandlerProxy");
        String strLIZIZ = C269880Ab9.LIZIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SoloKtvTimelineManager");
        sb.append(" :");
        sb.append("export");
        sb.append(", invoke class :");
        sb.append(SoloKtvTimelineManager.class.getSimpleName());
        ALogger.i(strLIZIZ, StringBuilderCache.release(sb));
        C653900Pe5 c653900Pe5 = this.LIZ;
        if (c653900Pe5 != null && (c653890Pe4LIZIZ = c653900Pe5.LIZIZ()) != null && (c653480PdPLIZ = c653890Pe4LIZIZ.LIZ()) != null && (copyOnWriteArrayListLIZIZ = c653480PdPLIZ.LIZIZ()) != null) {
            size = copyOnWriteArrayListLIZIZ.size();
        } else {
            size = 0;
        }
        C652520Pbr c652520Pbr = C652520Pbr.LIZ;
        c652520Pbr.getClass();
        JSONObject jSONObject = new JSONObject();
        c652520Pbr.LJIIL(jSONObject);
        jSONObject.put("fragment_num", size);
        C652520Pbr.LJIIJJI(jSONObject);
        C0CKT c0ckt = C0CKT.LIZ;
        LinkMonitorData linkMonitorData = LinkMonitorData.BusinessSoloKtvExportStart;
        String strRelease = null;
        C0CKT.LJIJJLI(c0ckt, linkMonitorData, jSONObject, LiveTracingMonitor.EventModule.SOLO_KTV, 0, null, false, null, 120);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("api call start:");
        sb2.append(linkMonitorData.getEventTypeValue());
        sb2.append(", extra:");
        sb2.append(jSONObject);
        String strRelease2 = StringBuilderCache.release(sb2);
        String strLIZIZ2 = C269880Ab9.LIZIZ();
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("SoloKtvFullLinkMonitor");
        sb3.append(" :");
        sb3.append(strRelease2);
        sb3.append(", invoke class :");
        sb3.append(C652520Pbr.class.getSimpleName());
        ALogger.i(strLIZIZ2, StringBuilderCache.release(sb3));
        this.LJIILLIIL = System.currentTimeMillis();
        C653900Pe5 c653900Pe52 = this.LIZ;
        if (c653900Pe52 == null || this.LJIIL) {
            return;
        }
        Application applicationLIZ = C442650HHg.LIZ();
        Intrinsics.checkNotNullExpressionValue(applicationLIZ, "getApplication(...)");
        File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir(applicationLIZ, "");
        if (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir != null && (absolutePath = fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir.getAbsolutePath()) != null) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(absolutePath);
            String str = File.separator;
            sb4.append(str);
            sb4.append("soloktv");
            sb4.append(str);
            sb4.append("export");
            sb4.append(str);
            File file = new File(StringBuilderCache.release(sb4));
            if (!file.exists()) {
                file.mkdirs();
            }
            String str2 = new SimpleDateFormat("yyyy-MM-dd_hh_mm", Locale.CHINA).format(new Date(System.currentTimeMillis()));
            String string = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            String strReplace$default = StringsKt__StringsJVMKt.replace$default(string, Constants.ACCEPT_TIME_SEPARATOR_SERVER, "", false, 4, (Object) null);
            if (strReplace$default.length() > 6) {
                strReplace$default = StringsKt___StringsKt.slice(strReplace$default, new IntRange(0, 5));
            }
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append(str2);
            sb5.append('-');
            sb5.append(strReplace$default);
            String strRelease3 = StringBuilderCache.release(sb5);
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append(file.getAbsolutePath());
            sb6.append(str);
            sb6.append(strRelease3);
            strRelease = StringBuilderCache.release(sb6);
        }
        if (strRelease != null && strRelease.length() != 0) {
            CopyOnWriteArrayList<C653460PdN> copyOnWriteArrayListLIZIZ2 = c653900Pe52.LIZIZ().LIZ().LIZIZ();
            if (copyOnWriteArrayListLIZIZ2.size() == 0) {
                c652520Pbr.LJIILJJIL(2, "audioRecordList isNullOrEmpty");
                String strLIZIZ3 = C269880Ab9.LIZIZ();
                StringBuilder sb7 = StringBuilderCache.get();
                sb7.append("SoloKtvTimelineManager");
                sb7.append(" :");
                sb7.append("export return: audioRecordList isNullOrEmpty");
                sb7.append(", invoke class :");
                sb7.append(SoloKtvTimelineManager.class.getSimpleName());
                ALogger.i(strLIZIZ3, StringBuilderCache.release(sb7));
                return;
            }
            C653560PdX.LIZ.getClass();
            if (C653560PdX.LJIIIZ()) {
                C659950Pnq.e.getClass();
                C659950Pnq c659950PnqLIZ = C660030Pny.LIZ();
                if (c659950PnqLIZ != null && (bitmap = c659950PnqLIZ.d) != null) {
                    C660760Pp9 c660760Pp9 = this.LJIJJ;
                    if (c660760Pp9 != null) {
                        c660760Pp9.LIZLLL(bitmap);
                    }
                } else {
                    Observable observableCreate = Observable.create(new AOSubscribeS766S0100000_15(this, 2));
                    Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
                    C1637570sbg c1637570sbg = RxUtil.LIZ;
                    RxUtilKt.LIZIZ(observableCreate.compose(new C945080aal()).subscribe(new AConsumerS102S0100000_15((Function1) new Function1<Bitmap, Unit>() { // from class: com.bytedance.android.live.soloktv.timeline.SoloKtvTimelineManager$export$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(Bitmap bitmap2) throws JSONException {
                            Bitmap bitmap3 = bitmap2;
                            C659950Pnq.e.getClass();
                            C659950Pnq c659950PnqLIZ2 = C660030Pny.LIZ();
                            if (c659950PnqLIZ2 != null) {
                                c659950PnqLIZ2.d = bitmap3;
                            }
                            C660760Pp9 c660760Pp92 = this.this$0.LJIJJ;
                            if (c660760Pp92 != null) {
                                c660760Pp92.LIZLLL(bitmap3);
                            }
                            this.this$0.LJFF(callbackHandlerProxy, z, function2);
                            return Unit.INSTANCE;
                        }
                    }, 156), new AConsumerS102S0100000_15((Function1) AFLambdaS369S0000000_15.get$arr$(105), 156)), this.LJIJJLI);
                    return;
                }
            }
            this.LJIIL = true;
            C653460PdN c653460PdN = (C653460PdN) CollectionsKt___CollectionsKt.last((List) copyOnWriteArrayListLIZIZ2);
            long jLJFF = c653460PdN.LJFF() + c653460PdN.LIZIZ();
            SegmentSelectResult segmentSelectResultLJII = c653900Pe52.LIZIZ().LJII();
            if (segmentSelectResultLJII != null) {
                jLJFF -= segmentSelectResultLJII.LIZLLL();
            }
            MidiViewResourceV2 midiViewResourceV2 = this.LJIIJ;
            if (midiViewResourceV2 != null) {
                midiViewResourceV2.p = true;
                midiViewResourceV2.LIZJ();
            }
            C660760Pp9 c660760Pp92 = this.LJIJJ;
            if (c660760Pp92 != null) {
                Iterator<AbstractC660370PoW<? extends C661020PpZ>> it = c660760Pp92.LIZIZ.iterator();
                while (it.hasNext()) {
                    it.next().LIZLLL();
                }
            }
            System.currentTimeMillis();
            ITimeLine iTimeLine = this.LJIIIIZZ;
            if (iTimeLine != null && (exporter = iTimeLine.getExporter()) != null) {
                ExportConfigProxy exportConfigProxy = new ExportConfigProxy();
                exportConfigProxy.setWidth(LJJ);
                exportConfigProxy.setHeight(LJJI);
                exportConfigProxy.setVideoFrameRate(30);
                exportConfigProxy.setTimeRange(new CMTimeRange(CMTime.CMTimeZero, new CMTime(jLJFF / 1000.0f)));
                exportConfigProxy.setFilePath(strRelease);
                exportConfigProxy.setFileType("mp4");
                exportConfigProxy.setVideoBitRate(8000000);
                exportConfigProxy.setAudioBitRate(256000);
                exportConfigProxy.setHighLevel(true);
                exportConfigProxy.setAudioChannelCount(2);
                exportConfigProxy.setAudioSampleRate(48000);
                final String str3 = strRelease;
                exporter.export(exportConfigProxy, new ExportCallbackHandlerProxy() { // from class: com.bytedance.android.live.soloktv.timeline.SoloKtvTimelineManager$export$1$4
                    @Override // com.ss.bytedance.ies.videoclip.api.export.ExportCallbackHandlerProxy
                    public final void onCanceled() {
                        String strLIZIZ4 = C269880Ab9.LIZIZ();
                        StringBuilder sb8 = StringBuilderCache.get();
                        sb8.append("SoloKtvTimelineManager");
                        sb8.append(" :");
                        sb8.append("export cancel");
                        sb8.append(", invoke class :");
                        sb8.append(SoloKtvTimelineManager$export$1$4.class.getSimpleName());
                        ALogger.i(strLIZIZ4, StringBuilderCache.release(sb8));
                        this.LIZ.LJIIL = false;
                        UtilityKotlinExtentionsKt.LJIIZILJ(0L, false, false, new ALambdaS868S0100000_37(callbackHandlerProxy, 28));
                    }

                    /* JADX WARN: Can't wrap try/catch for region: R(15:(2:118|13)|(4:120|14|98|15)|(6:16|(2:(5:123|19|114|20|126)(1:125)|124)(1:122)|23|104|71|(2:73|74)(1:127))|(1:22)|106|25|(1:27)|46|47|(5:49|110|50|108|51)|57|(1:59)(1:65)|60|(1:62)(1:64)|63) */
                    /* JADX WARN: Code restructure failed: missing block: B:44:0x0220, code lost:
                    
                        r2 = move-exception;
                     */
                    /* JADX WARN: Code restructure failed: missing block: B:45:0x0221, code lost:
                    
                        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r2, "c.b.a.l.sol.ti.sol2", "safitgal", "java/lang/Exception", com.bytedance.common.profilesdk.ProfileManager.VERSION);
                        r1.LJIIL = false;
                     */
                    /* JADX WARN: Removed duplicated region for block: B:102:0x020b A[EXC_TOP_SPLITTER, SYNTHETIC] */
                    /* JADX WARN: Removed duplicated region for block: B:104:0x030b A[EXC_TOP_SPLITTER, PHI: r2 r12 r13
                      0x030b: PHI (r2v35 'th' java.lang.Throwable) = (r2v23 'th' java.lang.Throwable), (r2v43 'th' java.lang.Throwable) binds: [B:70:0x0309, B:23:0x0197] A[DONT_GENERATE, DONT_INLINE]
                      0x030b: PHI (r12v7 java.io.FileInputStream) = (r12v6 java.io.FileInputStream), (r12v9 java.io.FileInputStream) binds: [B:70:0x0309, B:23:0x0197] A[DONT_GENERATE, DONT_INLINE]
                      0x030b: PHI (r13v6 java.io.OutputStream) = (r13v4 java.io.OutputStream), (r13v7 java.io.OutputStream) binds: [B:70:0x0309, B:23:0x0197] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
                    /* JADX WARN: Removed duplicated region for block: B:118:0x016d A[EXC_TOP_SPLITTER, SYNTHETIC] */
                    /* JADX WARN: Removed duplicated region for block: B:127:? A[RETURN, SYNTHETIC] */
                    /* JADX WARN: Removed duplicated region for block: B:128:? A[RETURN, SYNTHETIC] */
                    /* JADX WARN: Removed duplicated region for block: B:41:0x0210 A[Catch: Exception -> 0x0214, TRY_LEAVE, TryCatch #6 {Exception -> 0x0214, blocks: (B:39:0x020b, B:41:0x0210), top: B:102:0x020b }] */
                    /* JADX WARN: Removed duplicated region for block: B:49:0x0232  */
                    /* JADX WARN: Removed duplicated region for block: B:59:0x02d7  */
                    /* JADX WARN: Removed duplicated region for block: B:62:0x02e0  */
                    /* JADX WARN: Removed duplicated region for block: B:64:0x0301  */
                    /* JADX WARN: Removed duplicated region for block: B:65:0x0303  */
                    /* JADX WARN: Removed duplicated region for block: B:73:0x0310 A[Catch: Exception -> 0x0314, TRY_LEAVE, TryCatch #7 {Exception -> 0x0314, blocks: (B:71:0x030b, B:73:0x0310), top: B:104:0x030b }] */
                    /* JADX WARN: Removed duplicated region for block: B:93:0x0419  */
                    /* JADX WARN: Removed duplicated region for block: B:96:0x044d  */
                    @Override // com.ss.bytedance.ies.videoclip.api.export.ExportCallbackHandlerProxy
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final void onCompleted() throws java.lang.Throwable {
                        /*
                            Method dump skipped, instructions count: 1111
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.soloktv.timeline.SoloKtvTimelineManager$export$1$4.onCompleted():void");
                    }

                    @Override // com.ss.bytedance.ies.videoclip.api.export.ExportCallbackHandlerProxy
                    public final void onProgress(int i) {
                        UtilityKotlinExtentionsKt.LJIIZILJ(0L, false, false, new ALambdaS181S0101000_37(callbackHandlerProxy, i, 2));
                    }

                    @Override // com.ss.bytedance.ies.videoclip.api.export.ExportCallbackHandlerProxy
                    public final void onFailed(final int i, final String str4, final Throwable th) {
                        C652520Pbr.LIZ.LJIILJJIL(i, String.valueOf(str4));
                        StringBuilder sb8 = StringBuilderCache.get();
                        sb8.append("export failed: code=");
                        sb8.append(i);
                        sb8.append(", msg=");
                        sb8.append(str4);
                        sb8.append(", throwable=");
                        sb8.append(Log.getStackTraceString(th));
                        String strRelease4 = StringBuilderCache.release(sb8);
                        String strLIZIZ4 = C269880Ab9.LIZIZ();
                        StringBuilder sb9 = StringBuilderCache.get();
                        sb9.append("SoloKtvTimelineManager");
                        sb9.append(" :");
                        sb9.append(strRelease4);
                        sb9.append(", invoke class :");
                        sb9.append(SoloKtvTimelineManager$export$1$4.class.getSimpleName());
                        ALogger.i(strLIZIZ4, StringBuilderCache.release(sb9));
                        this.LIZ.LJIIL = false;
                        final ExportCallbackHandlerProxy exportCallbackHandlerProxy = callbackHandlerProxy;
                        UtilityKotlinExtentionsKt.LJIIZILJ(0L, false, false, new Function0<Unit>() { // from class: com.bytedance.android.live.soloktv.timeline.SoloKtvTimelineManager$export$1$4$onFailed$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public /* bridge */ /* synthetic */ Unit invoke() {
                                exportCallbackHandlerProxy.onFailed(i, str4, th);
                                return Unit.INSTANCE;
                            }
                        });
                    }
                });
                return;
            }
            return;
        }
        c652520Pbr.LJIILJJIL(1, "export file isNullOrEmpty");
        String strLIZIZ4 = C269880Ab9.LIZIZ();
        StringBuilder sb8 = StringBuilderCache.get();
        sb8.append("SoloKtvTimelineManager");
        sb8.append(" :");
        sb8.append("export return: export file isNullOrEmpty");
        sb8.append(", invoke class :");
        sb8.append(SoloKtvTimelineManager.class.getSimpleName());
        ALogger.i(strLIZIZ4, StringBuilderCache.release(sb8));
    }
}
