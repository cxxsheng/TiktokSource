package X;

import X.C0LW8;
import Y.AConsumerS104S0100000_17;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.MotionEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLENode;
import com.bytedance.ies.nle.editor_jni.NLESegmentAudio;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.vesdk.VEUtils;
import com.ss.ugc.android.editor.track.fuctiontrack.audio.AudioItemHolder;
import com.ss.ugc.android.editor.track.fuctiontrack.audio.AudioItemView;
import com.ss.ugc.android.editor.track.fuctiontrack.audio.AudioItemViewNew$updateUnionMusicWaveNormal$1$1;
import com.ss.ugc.android.editor.track.fuctiontrack.audio.AudioWavePainter;
import com.xiaomi.mipush.sdk.Constants;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS41S0100100_13;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.GlobalScope;

/* renamed from: X.0STo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C726130STo extends AudioItemView {
    public final boolean T;
    public AudioWavePainter.WaveType U;
    public final Map<NLETrackSlot, List<Pair<Long, Float>>> V;

    @Override // com.ss.ugc.android.editor.track.fuctiontrack.audio.AudioItemView, X.AbstractC726050STg, X.InterfaceC726240STz
    public void setBgColor(int i) {
    }

    @Override // com.ss.ugc.android.editor.track.fuctiontrack.audio.AudioItemView
    public AudioWavePainter.WaveType getWaveType() {
        return this.U;
    }

    @Override // com.ss.ugc.android.editor.track.fuctiontrack.audio.AudioItemView, X.AbstractC726050STg, X.InterfaceC726240STz
    public int getBgColor() {
        if (C726210STw.LIZ[getAudioType().ordinal()] == 1) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#1C2D38");
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#2A2947");
    }

    @Override // com.ss.ugc.android.editor.track.fuctiontrack.audio.AudioItemView
    public int getWaveColor() {
        int i = C726210STw.LIZ[getAudioType().ordinal()];
        if (i != 1) {
            if (i != 2) {
                int i2 = AudioItemHolder.j;
                return AudioItemHolder.r;
            }
            int i3 = AudioItemHolder.j;
            return AudioItemHolder.p;
        }
        int i4 = AudioItemHolder.j;
        return AudioItemHolder.f14152t;
    }

    @Override // com.ss.ugc.android.editor.track.fuctiontrack.audio.AudioItemView
    public void setWaveType(AudioWavePainter.WaveType waveType) {
        Intrinsics.checkNotNullParameter(waveType, "<set-?>");
        this.U = waveType;
    }

    @Override // com.ss.ugc.android.editor.track.fuctiontrack.audio.AudioItemView, X.AbstractC726050STg, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.u.a.ed.tr.fuc.au.AudioItemViewNew", "com_ss_ugc_android_editor_track_fuctiontrack_audio_AudioItemViewNew_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // com.ss.ugc.android.editor.track.fuctiontrack.audio.AudioItemView
    public final void LJIIJ(NLETrackSlot slot) {
        Intrinsics.checkNotNullParameter(slot, "slot");
        if (this.T) {
            String strLJ = slot.LJJLIIIJILLIZJL().getResource().LJ();
            Intrinsics.checkNotNullExpressionValue(strLJ, "getResourceFile(...)");
            VEUtils.VEAudioFileInfo audioFileInfo = VEUtils.getAudioFileInfo(strLJ);
            if (audioFileInfo != null) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                String strLJ2 = slot.LJJLIIIJILLIZJL().getResource().LJ();
                Intrinsics.checkNotNullExpressionValue(strLJ2, "getResourceFile(...)");
                C522840KVr.LIZJ(((int) ((audioFileInfo.duration / 33) / getSpeed())) + 1, audioFileInfo, strLJ2).subscribe(new AConsumerS104S0100000_17(new ALambdaS41S0100100_13(this, jCurrentTimeMillis, 10), 47));
                return;
            }
            return;
        }
        super.LJIIJ(slot);
    }

    @Override // com.ss.ugc.android.editor.track.fuctiontrack.audio.AudioItemView
    public final void LJIIIIZZ(Canvas canvas) {
        int iIntValue;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        NLETrackSlot data = getData();
        if (data != null && C0SKQ.LIZ(data) && (!this.V.isEmpty())) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry entry : ((LinkedHashMap) this.V).entrySet()) {
                if (((List) entry.getValue()).isEmpty()) {
                    linkedHashMap.put(entry.getKey(), C522840KVr.LIZ(AudioItemView.LJIIIZ((NLETrackSlot) entry.getKey())));
                } else {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            AudioWavePainter wavePainter = getWavePainter();
            RectF drawRect = getDrawRect();
            Rect canvasBounds = getClipCanvasBounds();
            float timelineScale = getTimelineScale();
            int i = C358790DvG.LIZ;
            int iLIZ = C358790DvG.LIZ(getAlpha(), getWaveColor());
            int bgColor = getBgColor();
            AudioWavePainter.WaveType waveType = getWaveType();
            wavePainter.getClass();
            Intrinsics.checkNotNullParameter(drawRect, "drawRect");
            Intrinsics.checkNotNullParameter(canvasBounds, "canvasBounds");
            Intrinsics.checkNotNullParameter(waveType, "waveType");
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            int iMax = 0;
            for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                Object key = entry2.getKey();
                List list = (List) entry2.getValue();
                if (!list.isEmpty()) {
                    linkedHashMap2.put(key, Integer.valueOf((int) Math.rint(((Number) ((Pair) CollectionsKt___CollectionsKt.first(list)).getFirst()).floatValue() / 33.0f)));
                    iMax = Math.max(iMax, (int) Math.rint(((Number) ((Pair) CollectionsKt___CollectionsKt.last(list)).getFirst()).floatValue() / 33.0f));
                }
            }
            ArrayList arrayList = new ArrayList();
            if (iMax >= 0) {
                int i2 = 0;
                while (true) {
                    long j = i2 * 33;
                    float fMax = 0.0f;
                    for (Map.Entry entry3 : linkedHashMap.entrySet()) {
                        Object key2 = entry3.getKey();
                        List list2 = (List) entry3.getValue();
                        Integer num = (Integer) linkedHashMap2.get(key2);
                        if (num != null) {
                            iIntValue = num.intValue();
                        } else {
                            iIntValue = 0;
                        }
                        int size = list2.size();
                        int i3 = i2 - iIntValue;
                        if (i3 >= 0 && i3 < size) {
                            fMax = Math.max(((Number) ((Pair) list2.get(i3)).getSecond()).floatValue(), fMax);
                        }
                    }
                    arrayList.add(TuplesKt.to(Long.valueOf(j), Float.valueOf(fMax)));
                    if (i2 == iMax) {
                        break;
                    } else {
                        i2++;
                    }
                }
            }
            List<Pair<Float, Float>> listLIZIZ = wavePainter.LIZIZ(arrayList, drawRect, canvasBounds, timelineScale, 0.0f);
            if (!listLIZIZ.isEmpty()) {
                wavePainter.LIZ(listLIZIZ, drawRect, canvasBounds, iLIZ, bgColor, canvas, waveType);
                return;
            }
            return;
        }
        super.LJIIIIZZ(canvas);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.ugc.android.editor.track.fuctiontrack.audio.AudioItemView, X.AbstractC726050STg, X.InterfaceC726240STz
    public void setSegment(NLETrackSlot slot) {
        Pair<NLETrack, NLETrackSlot> pairLIZJ;
        Intrinsics.checkNotNullParameter(slot, "slot");
        if (!C0SKQ.LIZ(slot)) {
            super.setSegment(slot);
            return;
        }
        ArrayList arrayList = new ArrayList();
        setData(slot);
        setText("音频合集");
        ArrayList arrayList2 = new ArrayList();
        String extra = slot.getExtra("slotList");
        Intrinsics.checkNotNullExpressionValue(extra, "getExtra(...)");
        for (String str : StringsKt__StringsKt.split$default((CharSequence) extra, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null)) {
            NLEModel nLEModel = C0SKQ.LIZ;
            if (nLEModel != null && (pairLIZJ = C719500S4b.LIZJ(nLEModel, str)) != null) {
                arrayList2.add(pairLIZJ.getSecond());
            }
        }
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            arrayList.add(next);
            this.V.put(next, new ArrayList());
        }
        if (this.T) {
            long jLJIIJJI = slot.LJIIJJI();
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                final NLETrackSlot nLETrackSlot = (NLETrackSlot) it2.next();
                String audioPath = nLETrackSlot.LJJLIIIJILLIZJL().getResource().LJ();
                NLESegmentAudio nLESegmentAudioDynamicCast = NLESegmentAudio.dynamicCast((NLENode) nLETrackSlot.LJJLIIIJILLIZJL());
                Intrinsics.checkNotNull(audioPath);
                Intrinsics.checkNotNullParameter(audioPath, "audioPath");
                VEUtils.VEAudioFileInfo audioFileInfo = VEUtils.getAudioFileInfo(audioPath);
                if (audioFileInfo != null) {
                    long j = 1000;
                    final float fRint = (float) Math.rint(((nLETrackSlot.LJIIJJI() - jLJIIJJI) / j) / 33.0f);
                    float f = 33;
                    final int iRint = (int) Math.rint(((nLESegmentAudioDynamicCast.getTimeClipStart() / j) / getSpeed()) / f);
                    final int iRint2 = (int) Math.rint(((nLESegmentAudioDynamicCast.getTimeClipEnd() / j) / getSpeed()) / f);
                    C522840KVr.LIZJ(((int) ((audioFileInfo.duration / 33) / getSpeed())) + 1, audioFileInfo, audioPath).subscribe(new AConsumerS104S0100000_17(new Function1<C0LW8, Unit>() { // from class: com.ss.ugc.android.editor.track.fuctiontrack.audio.AudioItemViewNew$updateUnionMusicWaveStream$1$1$disposable$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(C0LW8 c0lw8) {
                            C0LW8 c0lw82 = c0lw8;
                            Map<NLETrackSlot, List<Pair<Long, Float>>> map = this.this$0.V;
                            NLETrackSlot nLETrackSlot2 = nLETrackSlot;
                            LinkedHashMap linkedHashMap = (LinkedHashMap) map;
                            Object arrayList3 = linkedHashMap.get(nLETrackSlot2);
                            if (arrayList3 == null) {
                                arrayList3 = new ArrayList();
                                linkedHashMap.put(nLETrackSlot2, arrayList3);
                            }
                            List list = (List) arrayList3;
                            int i = iRint;
                            if (i <= iRint2) {
                                while (true) {
                                    int i2 = c0lw82.LIZIZ;
                                    if (i <= c0lw82.LIZJ && i2 <= i) {
                                        list.add(new Pair(Long.valueOf(((long) ((i + fRint) - iRint)) * 33), Float.valueOf(c0lw82.LIZ[i])));
                                    }
                                    if (i == iRint2) {
                                        break;
                                    }
                                    i++;
                                }
                            }
                            if (c0lw82.LIZLLL) {
                                this.this$0.requestLayout();
                                this.this$0.postInvalidate();
                            }
                            return Unit.INSTANCE;
                        }
                    }, 47));
                }
            }
            return;
        }
        long jLJIIJJI2 = slot.LJIIJJI();
        Iterator it3 = arrayList.iterator();
        while (it3.hasNext()) {
            NLETrackSlot nLETrackSlot2 = (NLETrackSlot) it3.next();
            BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, Dispatchers.getMain(), null, new AudioItemViewNew$updateUnionMusicWaveNormal$1$1(nLETrackSlot2.LJJLIIIJILLIZJL().getResource().LJ(), nLETrackSlot2, jLJIIJJI2, NLESegmentAudio.dynamicCast((NLENode) nLETrackSlot2.LJJLIIIJILLIZJL()), this, null), 2, null);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C726130STo(Context context, boolean z) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.T = z;
        this.U = AudioWavePainter.WaveType.SURFACE;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#2A2947");
        this.V = new LinkedHashMap();
    }
}
