package X;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.os.SystemClock;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.ies.nle.editor_jni.INLEListenerInfoStickerBuffer;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.editSticker.model.InfoStickerModel;
import com.ss.android.ugc.aweme.editSticker.model.StickerItemModel;
import com.ss.android.ugc.aweme.editSticker.text.view.TextStickerEditText;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.subtitle.SubtitleTextView;
import java.lang.ref.WeakReference;
import java.util.AbstractMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Sa2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C727830Sa2 implements INLEListenerInfoStickerBuffer {
    public final WeakReference<Context> LIZ;
    public final InfoStickerModel LIZIZ;
    public final AbstractMap<String, StickerItemModel> LIZJ;

    @Override // com.bytedance.ies.nle.editor_jni.INLEListenerInfoStickerBuffer
    public final Bitmap LIZ(String uuid) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        Context context = this.LIZ.get();
        if (context == null) {
            return null;
        }
        if (this.LIZJ.get(uuid) == null) {
            C0S4W.LIZ(this.LIZIZ, this.LIZJ);
            if (this.LIZJ.get(uuid) == null) {
                return null;
            }
        }
        StickerItemModel stickerItemModel = this.LIZJ.get(uuid);
        Intrinsics.checkNotNull(stickerItemModel);
        String text = stickerItemModel.getText();
        Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
        InfoStickerModel infoStickerModel = this.LIZIZ;
        Intrinsics.checkNotNullParameter(infoStickerModel, "infoStickerModel");
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        SubtitleTextView subtitleTextView = new SubtitleTextView(context, null);
        subtitleTextView.setText(text);
        subtitleTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFFFF"));
        C0T36 c0t36LJIIIIZZ = C0T36.LJIIIIZZ();
        String str = infoStickerModel.mFontType;
        c0t36LJIIIIZZ.getClass();
        if (C0T36.LJIIJ(str) == null) {
            C0T36.LJIIIIZZ().LJI();
        }
        if (infoStickerModel.mFontType == null) {
            infoStickerModel.mFontType = C0T36.LJIIIIZZ().LIZLLL(1);
        }
        C0T36.LJIIIIZZ().LJIJ(1, infoStickerModel.mFontType);
        String str2 = infoStickerModel.mFontType;
        Intrinsics.checkNotNull(str2);
        subtitleTextView.setFontType(str2);
        TextStickerEditText.FillMode fillMode = TextStickerEditText.FillMode.getFillMode(infoStickerModel.mBgMode);
        Intrinsics.checkNotNullExpressionValue(fillMode, "getFillMode(...)");
        subtitleTextView.LIZJ(infoStickerModel.mColor, fillMode);
        subtitleTextView.setAligin(infoStickerModel.mAlign);
        subtitleTextView.measure(View.MeasureSpec.makeMeasureSpec(640, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(0, 0));
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(subtitleTextView.getMeasuredWidth(), subtitleTextView.getMeasuredHeight(), Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
        Canvas canvas = new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
        subtitleTextView.layout(0, 0, subtitleTextView.getMeasuredWidth(), subtitleTextView.getMeasuredHeight());
        subtitleTextView.draw(canvas);
        final int width = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.getWidth();
        final int height = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.getHeight();
        final long jElapsedRealtime2 = SystemClock.elapsedRealtime();
        CreativeMonitorExperiment.LJII("tool_performance_subtitle_single_img_compile", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.tools.infini.subtitle.work.InfiniSubtitleInfoStickerCallbackKt$mobBuildBufferPerf$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam("duration", jElapsedRealtime2 - jElapsedRealtime);
                creativeMobEvent.appendParam("ts_start", jElapsedRealtime);
                creativeMobEvent.appendParam("ts_end", jElapsedRealtime2);
                creativeMobEvent.appendParam("width", width);
                creativeMobEvent.appendParam("height", height);
                return Unit.INSTANCE;
            }
        });
        return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
    }

    public C727830Sa2(WeakReference contextRef, InfoStickerModel infoStickerModel, AbstractMap map) {
        Intrinsics.checkNotNullParameter(contextRef, "contextRef");
        Intrinsics.checkNotNullParameter(infoStickerModel, "infoStickerModel");
        Intrinsics.checkNotNullParameter(map, "map");
        this.LIZ = contextRef;
        this.LIZIZ = infoStickerModel;
        this.LIZJ = map;
    }
}
