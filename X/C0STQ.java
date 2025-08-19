package X;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.MotionEvent;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.nle.editor_jni.NLESegmentNewTextTemplate;
import com.bytedance.ies.nle.editor_jni.NLESegmentTextTemplate;
import com.bytedance.ies.nle.editor_jni.NLETextClip;
import com.bytedance.ies.nle.editor_jni.NLETextTemplateClip;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.ugc.android.editor.base.theme.ThemeStore;
import com.ss.ugc.android.editor.track.fuctiontrack.sticker.StickerItemView;
import defpackage.v2;
import java.util.ArrayList;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS373S0000000_17;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* renamed from: X.0STQ, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0STQ extends StickerItemView {
    public static final List<Float> M;
    public static final float N;

    /* renamed from: O, reason: collision with root package name */
    public static final float f2185O;
    public static final float P;
    public static final float Q;
    public int I;

    /* renamed from: J, reason: collision with root package name */
    public int f2186J;
    public int K;
    public final Paint L;

    public final int getAudioEndTime() {
        return this.I + this.K;
    }

    static {
        int i = 0;
        Integer[] numArr = {2, 3, 4, 3, 3, 3, 4, 4, 4, 4, 5, 6, 5, 6, 6, 7, 6, 6, 5, 5, 4, 5, 5, 6, 5, 6, 7, 5, 6, 5, 4, 3, 4, 5, 6, 5, 8, 10, 9, 5, 12, 14, 15, 17, 13, 5, 10, 5, 10, 10, 5, 10, 10, 5, 10, 5, 5, 10, 13, 10};
        ArrayList arrayList = new ArrayList(60);
        do {
            arrayList.add(Float.valueOf(C0SW1.LIZ(numArr[i].intValue())));
            i++;
        } while (i < 60);
        M = arrayList;
        N = C0SW1.LIZ(4.0f);
        f2185O = C0SW1.LIZ(3.0f);
        P = C0SW1.LIZ(1.0f);
        Q = C0SW1.LIZ(2.5f);
    }

    @Override // X.AbstractC726050STg
    public final String LJ(NLETrackSlot segment) {
        Intrinsics.checkNotNullParameter(segment, "segment");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("选中文字轨道：");
        sb.append(getText());
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0STQ(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setColor(ViewCompat.MEASURED_SIZE_MASK);
        paint.setAlpha(61);
        paint.setStyle(Paint.Style.FILL);
        paint.setStrokeWidth(P);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeJoin(Paint.Join.ROUND);
        this.L = paint;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.adv.v2.tra47.itemholder.TextStickerItemView", "com_ss_android_ugc_aweme_tools_infini_advanceeditor_v2_trackpanel_itemholder_TextStickerItemView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // com.ss.ugc.android.editor.track.fuctiontrack.sticker.StickerItemView
    public final void LJI(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        if (!getShouldDrawTextFlag()) {
            return;
        }
        float measuredWidth = (this.K / (this.f2186J - this.I)) * getMeasuredWidth();
        float f = N + (P / 2);
        int size = 0;
        while (f <= measuredWidth) {
            float measuredHeight = getMeasuredHeight();
            float f2 = f2185O;
            List<Float> list = M;
            canvas.drawLine(f, (measuredHeight - f2) - ((Number) ((ArrayList) list).get(size)).floatValue(), f, getMeasuredHeight() - f2, this.L);
            f += Q;
            size = (size + 1) % ((ArrayList) list).size();
        }
    }

    @Override // com.ss.ugc.android.editor.track.fuctiontrack.sticker.StickerItemView, X.AbstractC726050STg, X.InterfaceC726240STz
    public void setSegment(NLETrackSlot slot) throws NumberFormatException {
        Object objCreateFailure;
        String strJoinToString$default;
        Integer intOrNull;
        Intrinsics.checkNotNullParameter(slot, "slot");
        setNleTrackSlot(slot);
        Integer num = ThemeStore.LJIIJ().LJIILIIL;
        if (num != null) {
            Intrinsics.checkNotNull(num);
            setBgColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), num.intValue()));
        }
        long j = 1000;
        this.I = (int) (slot.LJ() / j);
        this.f2186J = (int) (slot.LIZLLL() / j);
        try {
            objCreateFailure = (ArrayList) C09E0.LIZ().fromJson((String) new ALambdaS901S0100000_17(slot, 340).invoke(new C0STU().LIZ), (Class) new ArrayList().getClass());
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.st.tex33", "obtexd", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        ArrayList arrayList = new ArrayList();
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = arrayList;
        }
        List list = (List) objCreateFailure;
        if (list == null || (strJoinToString$default = C744300T1l.LJIIZILJ(list)) == null) {
            NLESegmentTextTemplate nLESegmentTextTemplateLIZJ = NLESegmentTextTemplate.LIZJ(slot.LJJLIIIJILLIZJL());
            if (nLESegmentTextTemplateLIZJ != null) {
                ArrayList<NLETextTemplateClip> arrayListLJFF = nLESegmentTextTemplateLIZJ.LJFF();
                Intrinsics.checkNotNullExpressionValue(arrayListLJFF, "getTextClips(...)");
                strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(arrayListLJFF, "/", null, null, 0, null, AFLambdaS373S0000000_17.get$arr$(109), 30, null);
            } else {
                ArrayList<NLETextClip> arrayListLJ = NLESegmentNewTextTemplate.LIZ(slot.LJJLIIIJILLIZJL()).LJ();
                Intrinsics.checkNotNullExpressionValue(arrayListLJ, "getTextClips(...)");
                strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(arrayListLJ, "/", null, null, 0, null, AFLambdaS373S0000000_17.get$arr$(110), 30, null);
            }
        }
        setText(strJoinToString$default);
        String strLIZJ = new C0SVU().LIZJ(new ALambdaS901S0100000_17(slot, 341));
        boolean z = true;
        int iIntValue = 0;
        if ((strLIZJ == null || !Boolean.parseBoolean(strLIZJ)) && (!slot.hasExtra("TEXT_TEMPLATE_BIZ_KEY_HAS_READ_TEXT_AUDIO") || !Boolean.parseBoolean(slot.getExtra("TEXT_TEMPLATE_BIZ_KEY_HAS_READ_TEXT_AUDIO")))) {
            z = false;
        }
        setShouldDrawTextFlag(z);
        String strLIZJ2 = new C0STT().LIZJ(new ALambdaS901S0100000_17(slot, 339));
        if (strLIZJ2 != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(strLIZJ2)) != null) {
            iIntValue = intOrNull.intValue();
        } else if (slot.hasExtra("TEXT_TEMPLATE_BIZ_KEY_READ_TEXT_AUDIO_DURATION")) {
            String extra = slot.getExtra("TEXT_TEMPLATE_BIZ_KEY_READ_TEXT_AUDIO_DURATION");
            Intrinsics.checkNotNullExpressionValue(extra, "getExtra(...)");
            iIntValue = Integer.parseInt(extra);
        }
        this.K = iIntValue;
        LIZLLL(slot);
    }
}
