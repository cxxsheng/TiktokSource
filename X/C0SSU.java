package X;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.text.TextPaint;
import android.view.MotionEvent;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.nle.editor_jni.NLERichText;
import com.bytedance.ies.nle.editor_jni.NLESegment;
import com.bytedance.ies.nle.editor_jni.NLESegmentEffect;
import com.bytedance.ies.nle.editor_jni.NLESegmentNewTextTemplate;
import com.bytedance.ies.nle.editor_jni.NLETextClip;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.adveditor.ADVEditorAudioStreamWaveEnable;
import com.ss.android.ugc.aweme.adveditor.ADVEditorSupportSoundEffect;
import com.ss.ugc.android.editor.base.theme.ThemeStore;
import com.ss.ugc.android.editor.track.TrackPanel;
import com.ss.ugc.android.editor.track.fuctiontrack.TrackGroup;
import com.ss.ugc.android.editor.track.fuctiontrack.TrackPanelSlotType;
import com.ss.ugc.android.editor.track.fuctiontrack.audio.AudioItemHolder;
import com.ss.ugc.android.editor.track.fuctiontrack.sticker.StickerItemView;
import com.ss.ugc.android.editor.track.fuctiontrack.video.DividerPainter;
import com.ss.ugc.android.editor.track.widget.HorizontallyState;
import com.ss.ugc.android.editor.track.widget.TrackStyle;
import com.xiaomi.mipush.sdk.MiPushMessage;
import defpackage.v2;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.NotImplementedError;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SSU, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0SSU extends C0SSX {
    public final TrackPanel LJIIIIZZ;
    public final List<C0SKR> LJIIIZ;

    @Override // X.C0SSX, X.InterfaceC725990STa
    public final void LJII() {
        this.LJIIIIZZ.LJIJ();
    }

    @Override // X.C0SSX, X.InterfaceC725990STa
    public final void LJIIL() {
        super.LJIIL();
        this.LJIIIIZZ.LJJIFFI();
    }

    @Override // X.InterfaceC725990STa
    public final C0STW LJIIIIZZ(TrackGroup parent, NLETrackSlot slot, int i) {
        int i2;
        Map<NLETrackSlot, TrackPanelSlotType> map;
        TrackPanelSlotType trackPanelSlotType;
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(slot, "slot");
        C0SKR c0skr = (C0SKR) CollectionsKt___CollectionsKt.getOrNull(this.LJIIIZ, i);
        if (c0skr != null && (map = c0skr.LIZIZ) != null && (trackPanelSlotType = map.get(slot)) != null) {
            i2 = C713090RrM.LIZ[trackPanelSlotType.ordinal()];
        } else {
            i2 = -1;
        }
        switch (i2) {
            case -1:
                throw new NotImplementedError(null, 1, null);
            case 0:
            default:
                throw new NoWhenBranchMatchedException();
            case 1:
                Context context = parent.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                return new AudioItemHolder(context, ADVEditorSupportSoundEffect.LIZ(), ((Boolean) ADVEditorAudioStreamWaveEnable.LIZ.getValue()).booleanValue());
            case 2:
                final Context context2 = parent.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                return new AbstractC726070STi<C0ST1>(context2) { // from class: X.0SSp
                    public final C0ST1 d;

                    @Override // X.AbstractC726070STi, X.C0STW
                    public final int LJI() {
                        return R.drawable.__res_0x7f085c97;
                    }

                    @Override // X.AbstractC726070STi
                    public final View LJIIIZ() {
                        return this.d;
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Type inference failed for: r0v1, types: [X.0ST1] */
                    {
                        super(context2);
                        Intrinsics.checkNotNullParameter(context2, "context");
                        this.d = new StickerItemView(context2) { // from class: X.0ST1
                            @Override // X.AbstractC726050STg
                            public final String LJ(NLETrackSlot segment) {
                                Intrinsics.checkNotNullParameter(segment, "segment");
                                return "选中贴纸轨道";
                            }

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(context2, null, 0);
                                Intrinsics.checkNotNullParameter(context2, "context");
                            }

                            @Override // com.ss.ugc.android.editor.track.fuctiontrack.sticker.StickerItemView, X.AbstractC726050STg, android.view.View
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
                                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.adv.v2.tra47.itemholder.NLERenderInfoStickerItemView", "com_ss_android_ugc_aweme_tools_infini_advanceeditor_v2_trackpanel_itemholder_NLERenderInfoStickerItemView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                                    }
                                    return zBooleanValue;
                                }
                                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                            }

                            @Override // com.ss.ugc.android.editor.track.fuctiontrack.sticker.StickerItemView, X.AbstractC726050STg, X.InterfaceC726240STz
                            public void setSegment(NLETrackSlot slot2) {
                                Intrinsics.checkNotNullParameter(slot2, "slot");
                                setNleTrackSlot(slot2);
                                Integer num = ThemeStore.LJIIJ().LJIIL;
                                if (num != null) {
                                    Intrinsics.checkNotNull(num);
                                    setBgColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), num.intValue()));
                                }
                                LIZLLL(slot2);
                            }
                        };
                    }

                    @Override // X.AbstractC726070STi, X.C0STW
                    public final TrackStyle LIZLLL(TrackStyle currentStyle) {
                        Intrinsics.checkNotNullParameter(currentStyle, "currentStyle");
                        int i3 = C725870SSo.LIZ[currentStyle.ordinal()];
                        if (i3 != 1) {
                            if (i3 != 2) {
                                if (i3 == 3) {
                                    return TrackStyle.CLIP;
                                }
                                throw new NoWhenBranchMatchedException();
                            }
                            return TrackStyle.NONE;
                        }
                        return TrackStyle.CLIP;
                    }
                };
            case 3:
                final Context context3 = parent.getContext();
                Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                return new AbstractC726070STi<C0STQ>(context3) { // from class: X.0SSv
                    public final C0STQ d;

                    @Override // X.AbstractC726070STi, X.C0STW
                    public final int LJI() {
                        return R.drawable.__res_0x7f085ecf;
                    }

                    @Override // X.AbstractC726070STi
                    public final View LJIIIZ() {
                        return this.d;
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(context3);
                        Intrinsics.checkNotNullParameter(context3, "context");
                        this.d = new C0STQ(context3);
                    }

                    @Override // X.AbstractC726070STi, X.C0STW
                    public final List<Long> LJII(HorizontallyState state) {
                        Intrinsics.checkNotNullParameter(state, "state");
                        if (state != HorizontallyState.LEFT) {
                            return CollectionsKt__CollectionsJVMKt.listOf(Long.valueOf(this.d.getAudioEndTime()));
                        }
                        return CollectionsKt__CollectionsKt.emptyList();
                    }

                    @Override // X.AbstractC726070STi, X.C0STW
                    public final TrackStyle LIZLLL(TrackStyle currentStyle) {
                        Intrinsics.checkNotNullParameter(currentStyle, "currentStyle");
                        int i3 = C725930SSu.LIZ[currentStyle.ordinal()];
                        if (i3 != 1) {
                            if (i3 != 2) {
                                if (i3 == 3) {
                                    return TrackStyle.CLIP;
                                }
                                throw new NoWhenBranchMatchedException();
                            }
                            return TrackStyle.NONE;
                        }
                        return TrackStyle.CLIP;
                    }
                };
            case 4:
                final Context context4 = parent.getContext();
                Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
                return new AbstractC726070STi<C0ST0>(context4) { // from class: X.0SSt
                    public final C0ST0 d;

                    @Override // X.AbstractC726070STi, X.C0STW
                    public final int LJI() {
                        return R.drawable.__res_0x7f085cbd;
                    }

                    @Override // X.AbstractC726070STi
                    public final View LJIIIZ() {
                        return this.d;
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Type inference failed for: r0v1, types: [X.0ST0] */
                    {
                        super(context4);
                        Intrinsics.checkNotNullParameter(context4, "context");
                        this.d = new StickerItemView(context4) { // from class: X.0ST0
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(context4, null, 0);
                                Intrinsics.checkNotNullParameter(context4, "context");
                            }

                            @Override // X.AbstractC726050STg
                            public final String LJ(NLETrackSlot segment) {
                                Intrinsics.checkNotNullParameter(segment, "segment");
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("选中字幕轨道：");
                                sb.append(getText());
                                return StringBuilderCache.release(sb);
                            }

                            @Override // com.ss.ugc.android.editor.track.fuctiontrack.sticker.StickerItemView, X.AbstractC726050STg, android.view.View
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
                                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.adv.v2.tra47.itemholder.SubtitleItemView", "com_ss_android_ugc_aweme_tools_infini_advanceeditor_v2_trackpanel_itemholder_SubtitleItemView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                                    }
                                    return zBooleanValue;
                                }
                                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                            }

                            @Override // com.ss.ugc.android.editor.track.fuctiontrack.sticker.StickerItemView, X.AbstractC726050STg, X.InterfaceC726240STz
                            public void setSegment(NLETrackSlot slot2) {
                                Intrinsics.checkNotNullParameter(slot2, "slot");
                                setNleTrackSlot(slot2);
                                Integer numLIZJ = ThemeStore.LIZJ();
                                if (numLIZJ != null) {
                                    setBgColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), numLIZJ.intValue()));
                                }
                                String extra = slot2.getExtra(MiPushMessage.KEY_CONTENT);
                                if (extra == null) {
                                    extra = "";
                                }
                                setText(extra);
                                LIZLLL(slot2);
                            }
                        };
                    }

                    @Override // X.AbstractC726070STi, X.C0STW
                    public final TrackStyle LIZLLL(TrackStyle currentStyle) {
                        Intrinsics.checkNotNullParameter(currentStyle, "currentStyle");
                        int i3 = C725910SSs.LIZ[currentStyle.ordinal()];
                        if (i3 != 1) {
                            if (i3 != 2) {
                                if (i3 == 3) {
                                    return TrackStyle.CLIP;
                                }
                                throw new NoWhenBranchMatchedException();
                            }
                            return TrackStyle.NONE;
                        }
                        return TrackStyle.CLIP;
                    }
                };
            case 5:
                final Context context5 = parent.getContext();
                Intrinsics.checkNotNullExpressionValue(context5, "getContext(...)");
                return new AbstractC726070STi<C726060STh>(context5) { // from class: X.0SSm
                    public final C726060STh d;

                    @Override // X.AbstractC726070STi, X.C0STW
                    public final int LJI() {
                        return R.drawable.__res_0x7f081bd3;
                    }

                    @Override // X.AbstractC726070STi
                    public final View LJIIIZ() {
                        return this.d;
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Type inference failed for: r0v1, types: [X.0STh] */
                    {
                        super(context5);
                        Intrinsics.checkNotNullParameter(context5, "context");
                        this.d = new AbstractC726050STg(context5) { // from class: X.0STh
                            public boolean g;
                            public boolean h;
                            public float i;
                            public float j;
                            public int k;
                            public final Rect l;

                            /* renamed from: m, reason: collision with root package name */
                            public final Rect f2187m;
                            public final Paint n;
                            public final TextPaint o;
                            public final DividerPainter p;
                            public Bitmap q;

                            @Override // X.InterfaceC726240STz
                            public final boolean LIZIZ() {
                                return this.h;
                            }

                            @Override // X.AbstractC726050STg, X.InterfaceC726240STz
                            public int getBgColor() {
                                return this.k;
                            }

                            @Override // X.AbstractC726050STg
                            public float getClipLength() {
                                return this.i;
                            }

                            @Override // X.AbstractC726050STg, X.InterfaceC726240STz
                            public boolean getDrawDivider() {
                                return this.g;
                            }

                            @Override // X.AbstractC726050STg
                            public float getTimelineScale() {
                                return this.j;
                            }

                            private final float getBaseLine() {
                                float f = 2;
                                return (getMeasuredHeight() / f) + (Math.abs(this.o.ascent() + this.o.descent()) / f);
                            }

                            @Override // X.AbstractC726050STg, X.InterfaceC726240STz
                            public void setBgColor(int i3) {
                                this.k = i3;
                            }

                            @Override // X.AbstractC726050STg, X.InterfaceC726240STz
                            public void setClipLength(float f) {
                                this.i = f;
                            }

                            @Override // X.AbstractC726050STg, X.InterfaceC726240STz
                            public void setItemSelected(boolean z) {
                                this.h = z;
                            }

                            @Override // X.AbstractC726050STg, X.InterfaceC726240STz
                            public void setTimelineScale(float f) {
                                this.j = f;
                            }

                            @Override // X.AbstractC726050STg, android.view.View
                            public final void onDraw(Canvas canvas) {
                                Intrinsics.checkNotNullParameter(canvas, "canvas");
                                if (!this.h) {
                                    LIZJ(canvas);
                                }
                                getNleTrackSlot();
                            }

                            @Override // X.AbstractC726050STg, X.InterfaceC726240STz
                            public void setDrawDivider(boolean z) {
                                if (this.g != z) {
                                    this.g = z;
                                    invalidate();
                                }
                            }

                            @Override // X.AbstractC726050STg
                            public final String LJ(NLETrackSlot segment) {
                                String strLJII;
                                Intrinsics.checkNotNullParameter(segment, "segment");
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("选中特效轨道：");
                                NLESegmentEffect nLESegmentEffectLIZLLL = NLESegmentEffect.LIZLLL(segment.LJJLIIIJILLIZJL());
                                if (nLESegmentEffectLIZLLL != null) {
                                    strLJII = nLESegmentEffectLIZLLL.LJII();
                                } else {
                                    strLJII = null;
                                }
                                sb.append(strLJII);
                                return StringBuilderCache.release(sb);
                            }

                            @Override // X.AbstractC726050STg, android.view.View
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
                                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.adv.v2.tra47.itemholder.EffectItemView", "com_ss_android_ugc_aweme_tools_infini_advanceeditor_v2_trackpanel_itemholder_EffectItemView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                                    }
                                    return zBooleanValue;
                                }
                                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                            }

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(context5, null, 0);
                                Intrinsics.checkNotNullParameter(context5, "context");
                                Integer num = null;
                                this.g = true;
                                this.j = C726000STb.LIZIZ();
                                Integer num2 = ThemeStore.LJIIJ().LJIILL;
                                if (num2 != null) {
                                    Intrinsics.checkNotNull(num2);
                                    num = num2;
                                }
                                Intrinsics.checkNotNull(num);
                                this.k = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context5, num.intValue());
                                this.l = new Rect();
                                this.f2187m = new Rect();
                                Paint paint = new Paint();
                                paint.setAntiAlias(true);
                                paint.setColor(getBgColor());
                                this.n = paint;
                                TextPaint textPaint = new TextPaint();
                                textPaint.setColor(-1);
                                textPaint.setAntiAlias(true);
                                textPaint.setTextSize(C0SW1.LIZ(11.0f));
                                textPaint.setStrokeWidth(C0SW1.LIZ(1.0f));
                                textPaint.setStyle(Paint.Style.FILL);
                                this.o = textPaint;
                                this.p = new DividerPainter(this);
                            }

                            @Override // X.AbstractC726050STg, X.InterfaceC726240STz
                            public final void LIZJ(Canvas canvas) {
                                NLESegment nLESegmentLJJLIIIJILLIZJL;
                                String strLJII;
                                Intrinsics.checkNotNullParameter(canvas, "canvas");
                                if (getNleTrackSlot() == null) {
                                    return;
                                }
                                canvas.getClipBounds(this.l);
                                this.n.setColor(getBgColor());
                                RectF rectF = new RectF(this.l);
                                if (getDrawDivider()) {
                                    float fWidth = rectF.width();
                                    int i3 = AudioItemHolder.j;
                                    if (fWidth > i3 * 2) {
                                        float f = i3;
                                        float f2 = rectF.left + f;
                                        canvas.drawRoundRect(f2, rectF.top, Math.max(rectF.right - f, 1 + f2), rectF.bottom, getBgRadius(), getBgRadius(), this.n);
                                    } else {
                                        float fWidth2 = rectF.left + (rectF.width() / 2);
                                        canvas.drawRoundRect(fWidth2, rectF.top, fWidth2 + 1, rectF.bottom, getBgRadius(), getBgRadius(), this.n);
                                    }
                                } else if (this.d) {
                                    canvas.drawRoundRect(rectF.left, rectF.top, rectF.right, rectF.bottom, getBgRadius(), getBgRadius(), this.n);
                                } else {
                                    canvas.drawRect(this.l, this.n);
                                }
                                Bitmap bitmap = this.q;
                                if (bitmap != null) {
                                    canvas.drawBitmap(bitmap, C0SW1.LIZ(6.0f), (getMeasuredHeight() - bitmap.getHeight()) / 2.0f, this.n);
                                }
                                NLETrackSlot nleTrackSlot = getNleTrackSlot();
                                if (nleTrackSlot != null) {
                                    nLESegmentLJJLIIIJILLIZJL = nleTrackSlot.LJJLIIIJILLIZJL();
                                } else {
                                    nLESegmentLJJLIIIJILLIZJL = null;
                                }
                                NLESegmentEffect nLESegmentEffectLIZLLL = NLESegmentEffect.LIZLLL(nLESegmentLJJLIIIJILLIZJL);
                                if (nLESegmentEffectLIZLLL != null && (strLJII = nLESegmentEffectLIZLLL.LJII()) != null) {
                                    this.o.getTextBounds(strLJII, 0, strLJII.length(), this.f2187m);
                                    canvas.drawText(strLJII, C0SW1.LIZ(24.0f), getBaseLine(), this.o);
                                }
                                this.p.LIZ(canvas, this.l);
                            }

                            /* JADX WARN: Can't wrap try/catch for region: R(12:0|2|(1:23)(1:6)|7|(1:9)(3:34|15|(1:(2:17|(1:19)(1:37))(1:36)))|10|(4:12|(1:14)|30|31)(1:24)|32|25|(1:27)|30|31) */
                            /* JADX WARN: Code restructure failed: missing block: B:20:0x005e, code lost:
                            
                                r1 = com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.effect.ADVEditorEffectApplyType.UNKNOWN;
                             */
                            /* JADX WARN: Code restructure failed: missing block: B:28:0x0089, code lost:
                            
                                r1 = move-exception;
                             */
                            /* JADX WARN: Code restructure failed: missing block: B:29:0x008a, code lost:
                            
                                com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, "c.s.a.u.aw.t.inf.adv.v2.tra47.itemholder.EffectItemView", "getBitmapBySlot", "java/lang/Exception", com.bytedance.common.profilesdk.ProfileManager.VERSION);
                             */
                            @Override // X.AbstractC726050STg, X.InterfaceC726240STz
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                                To view partially-correct add '--show-bad-code' argument
                            */
                            public void setSegment(com.bytedance.ies.nle.editor_jni.NLETrackSlot r12) {
                                /*
                                    r11 = this;
                                    java.lang.String r0 = "slot"
                                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
                                    r11.setNleTrackSlot(r12)
                                    com.bytedance.ies.nle.editor_jni.NLESegment r0 = r12.LJJLIIIJILLIZJL()
                                    com.bytedance.ies.nle.editor_jni.NLESegmentEffect r1 = com.bytedance.ies.nle.editor_jni.NLESegmentEffect.LIZLLL(r0)
                                    java.lang.String r0 = "dynamicCast(...)"
                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
                                    java.lang.String r1 = r1.LJIIIZ()
                                    r10 = 1
                                    if (r1 == 0) goto L6a
                                    int r0 = r1.length()
                                    if (r0 == 0) goto L6a
                                    r0 = 0
                                L23:
                                    java.lang.String r9 = "c.s.a.u.aw.t.inf.adv.v2.tra47.itemholder.EffectItemView"
                                    java.lang.String r8 = "1"
                                    java.lang.String r7 = "java/lang/Exception"
                                    r6 = 0
                                    if (r0 == 0) goto L3f
                                    com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.effect.ADVEditorEffectApplyType r1 = com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.effect.ADVEditorEffectApplyType.UNKNOWN
                                L2e:
                                    int[] r2 = X.C725210SQa.LIZ
                                    int r0 = r1.ordinal()
                                    r1 = r2[r0]
                                    if (r1 == r10) goto L6c
                                    r0 = 2
                                    if (r1 != r0) goto L8f
                                    r1 = 2131240387(0x7f0825c3, float:1.8097108E38)
                                    goto L6f
                                L3f:
                                    org.json.JSONObject r2 = new org.json.JSONObject     // Catch: java.lang.Exception -> L61
                                    r2.<init>(r1)     // Catch: java.lang.Exception -> L61
                                    java.lang.String r1 = "effectType"
                                    r0 = -1
                                    int r5 = r2.optInt(r1, r0)     // Catch: java.lang.Exception -> L61
                                    com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.effect.ADVEditorEffectApplyType[] r4 = com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.effect.ADVEditorEffectApplyType.values()     // Catch: java.lang.Exception -> L61
                                    int r3 = r4.length     // Catch: java.lang.Exception -> L61
                                    r2 = 0
                                L51:
                                    if (r2 >= r3) goto L5e
                                    r1 = r4[r2]     // Catch: java.lang.Exception -> L61
                                    int r0 = r1.getType()     // Catch: java.lang.Exception -> L61
                                    if (r0 == r5) goto L2e
                                    int r2 = r2 + 1
                                    goto L51
                                L5e:
                                    com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.effect.ADVEditorEffectApplyType r1 = com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.effect.ADVEditorEffectApplyType.UNKNOWN     // Catch: java.lang.Exception -> L61
                                    goto L2e
                                L61:
                                    r1 = move-exception
                                    java.lang.String r0 = "getApplyTypeBySlot"
                                    com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r9, r0, r7, r8)
                                    com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.effect.ADVEditorEffectApplyType r1 = com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.effect.ADVEditorEffectApplyType.UNKNOWN
                                    goto L2e
                                L6a:
                                    r0 = 1
                                    goto L23
                                L6c:
                                    r1 = 2131240390(0x7f0825c6, float:1.8097114E38)
                                L6f:
                                    android.content.res.Resources r0 = r11.getResources()     // Catch: java.lang.Exception -> L89
                                    android.graphics.drawable.Drawable r3 = androidx.core.content.res.ResourcesCompat.getDrawable(r0, r1, r6)     // Catch: java.lang.Exception -> L89
                                    if (r3 == 0) goto L8f
                                    r0 = 1098907648(0x41800000, float:16.0)
                                    int r2 = X.C0SW1.LIZ(r0)     // Catch: java.lang.Exception -> L89
                                    int r1 = X.C0SW1.LIZ(r0)     // Catch: java.lang.Exception -> L89
                                    r0 = 4
                                    android.graphics.Bitmap r6 = X.C1077180e1p.LJ(r3, r2, r1, r0)     // Catch: java.lang.Exception -> L89
                                    goto L8f
                                L89:
                                    r1 = move-exception
                                    java.lang.String r0 = "getBitmapBySlot"
                                    com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r9, r0, r7, r8)
                                L8f:
                                    r11.q = r6
                                    r11.LIZLLL(r12)
                                    return
                                */
                                throw new UnsupportedOperationException("Method not decompiled: X.C726060STh.setSegment(com.bytedance.ies.nle.editor_jni.NLETrackSlot):void");
                            }
                        };
                    }

                    @Override // X.AbstractC726070STi, X.C0STW
                    public final TrackStyle LIZLLL(TrackStyle currentStyle) {
                        Intrinsics.checkNotNullParameter(currentStyle, "currentStyle");
                        int i3 = C725860SSn.LIZ[currentStyle.ordinal()];
                        if (i3 != 1) {
                            if (i3 != 2) {
                                if (i3 == 3) {
                                    return TrackStyle.CLIP;
                                }
                                throw new NoWhenBranchMatchedException();
                            }
                            return TrackStyle.NONE;
                        }
                        return TrackStyle.CLIP;
                    }
                };
            case 6:
                final Context context6 = parent.getContext();
                Intrinsics.checkNotNullExpressionValue(context6, "getContext(...)");
                return new AbstractC726070STi<C725980SSz>(context6) { // from class: X.0SSq
                    public final C725980SSz d;

                    @Override // X.AbstractC726070STi, X.C0STW
                    public final int LJI() {
                        return R.drawable.__res_0x7f085cbd;
                    }

                    @Override // X.AbstractC726070STi
                    public final View LJIIIZ() {
                        return this.d;
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Type inference failed for: r0v1, types: [X.0SSz] */
                    {
                        super(context6);
                        Intrinsics.checkNotNullParameter(context6, "context");
                        this.d = new StickerItemView(context6) { // from class: X.0SSz
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(context6, null, 0);
                                Intrinsics.checkNotNullParameter(context6, "context");
                            }

                            @Override // X.AbstractC726050STg
                            public final String LJ(NLETrackSlot segment) {
                                Intrinsics.checkNotNullParameter(segment, "segment");
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("选中字幕：");
                                sb.append(getText());
                                return StringBuilderCache.release(sb);
                            }

                            @Override // com.ss.ugc.android.editor.track.fuctiontrack.sticker.StickerItemView, X.AbstractC726050STg, android.view.View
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
                                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.adv.v2.tra47.itemholder.NewSubtitleItemView", "com_ss_android_ugc_aweme_tools_infini_advanceeditor_v2_trackpanel_itemholder_NewSubtitleItemView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                                    }
                                    return zBooleanValue;
                                }
                                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                            }

                            @Override // com.ss.ugc.android.editor.track.fuctiontrack.sticker.StickerItemView, X.AbstractC726050STg, X.InterfaceC726240STz
                            public void setSegment(NLETrackSlot slot2) {
                                String strLIZLLL;
                                NLERichText nLERichTextLJ;
                                Intrinsics.checkNotNullParameter(slot2, "slot");
                                setNleTrackSlot(slot2);
                                Integer numLIZJ = ThemeStore.LIZJ();
                                if (numLIZJ != null) {
                                    setBgColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), numLIZJ.intValue()));
                                }
                                NLESegmentNewTextTemplate nLESegmentNewTextTemplateLIZ = NLESegmentNewTextTemplate.LIZ(slot2.LJJLIIIJILLIZJL());
                                if (nLESegmentNewTextTemplateLIZ != null) {
                                    ArrayList<NLETextClip> arrayListLJ = nLESegmentNewTextTemplateLIZ.LJ();
                                    Intrinsics.checkNotNullExpressionValue(arrayListLJ, "getTextClips(...)");
                                    NLETextClip nLETextClip = (NLETextClip) CollectionsKt___CollectionsKt.getOrNull(arrayListLJ, 0);
                                    if (nLETextClip == null || (nLERichTextLJ = nLETextClip.LJ()) == null || (strLIZLLL = nLERichTextLJ.LIZLLL()) == null) {
                                        strLIZLLL = "";
                                    }
                                    setText(strLIZLLL);
                                }
                                LIZLLL(slot2);
                            }
                        };
                    }

                    @Override // X.AbstractC726070STi, X.C0STW
                    public final TrackStyle LIZLLL(TrackStyle currentStyle) {
                        Intrinsics.checkNotNullParameter(currentStyle, "currentStyle");
                        int i3 = C725900SSr.LIZ[currentStyle.ordinal()];
                        if (i3 != 1) {
                            if (i3 != 2) {
                                if (i3 == 3) {
                                    return TrackStyle.CLIP;
                                }
                                throw new NoWhenBranchMatchedException();
                            }
                            return TrackStyle.NONE;
                        }
                        return TrackStyle.CLIP;
                    }
                };
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0SSU(TrackPanel trackPanel, TrackGroup trackGroup, C0SSA container, C0SSP playController, C0SSN frameDelegate) {
        super(trackGroup, container, playController, frameDelegate);
        Intrinsics.checkNotNullParameter(trackPanel, "trackPanel");
        Intrinsics.checkNotNullParameter(trackGroup, "trackGroup");
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(playController, "playController");
        Intrinsics.checkNotNullParameter(frameDelegate, "frameDelegate");
        this.LJIIIIZZ = trackPanel;
        this.LJIIIZ = new ArrayList();
    }

    @Override // X.InterfaceC725990STa
    public final void LIZIZ(NLETrackSlot slot, long j, long j2, long j3, boolean z, HorizontallyState side) {
        Intrinsics.checkNotNullParameter(slot, "slot");
        Intrinsics.checkNotNullParameter(side, "side");
        InterfaceC725820SSj trackGroupActionListener = this.LIZ.getTrackGroupActionListener();
        if (trackGroupActionListener != null) {
            trackGroupActionListener.LIZIZ(slot, j, j2, j3, z, side);
        }
    }

    @Override // X.InterfaceC725990STa
    public final void LIZLLL(int i, int i2, long j, long j2, long j3, NLETrackSlot slot, boolean z) {
        Intrinsics.checkNotNullParameter(slot, "slot");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onMove from ");
        sb.append(i);
        sb.append(" to index ");
        sb.append(i2);
        sb.append("  offsetTime ");
        sb.append(j);
        sb.append(" currentTime ");
        sb.append(j2);
        sb.append(" \n ");
        sb.append(slot);
        C721270SAw.LIZIZ("MixSlotTrackAdapter", StringBuilderCache.release(sb));
        C0SQD trackPanelActionListener = this.LJIIIIZZ.getTrackPanelActionListener();
        if (trackPanelActionListener != null) {
            long j4 = 1000;
            trackPanelActionListener.LIZLLL(i, i2, j * j4, j2 * j4, j4 * j3, slot, z);
        }
    }
}
