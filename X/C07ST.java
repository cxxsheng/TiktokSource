package X;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.chatroom.replay.interactionmsg.danmaku.barrage.VSTextViewWapperBarrage;
import com.bytedance.android.livesdk.chatroom.replay.interactionmsg.danmaku.barrage.view.VSGifDanmuTextView;
import com.bytedance.android.livesdk.chatroom.replay.interactionmsg.danmaku.utils.ReplayDanmakuUtilsKt;
import com.bytedance.android.livesdk.chatroom.vs_base.util.DataCenterExtensionsKt;
import com.bytedance.android.livesdk.chatroom.vs_base.util.UtilityKotlinExtentionsKt;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.android.ugc.aweme.R;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07ST, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C07ST extends AbstractC1907807Sn<C07SS> {
    public final Context LIZ;

    public C07ST(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
    }

    /* JADX WARN: Type inference failed for: r0v14, types: [X.07Ss] */
    public final C1908307Ss LIZIZ(final C07SS c07ss, boolean z, C07SV c07sv, DataCenter dataCenter) {
        final View viewInflate = LayoutInflater.from(this.LIZ).inflate(R.layout.__res_0x7f0d40da, (ViewGroup) null);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._13c_res_0x7f0ab65f);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        VSGifDanmuTextView vSGifDanmuTextView = (VSGifDanmuTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        String idStr = DataCenterExtensionsKt.LIZ(dataCenter).idStr;
        Intrinsics.checkNotNullExpressionValue(idStr, "idStr");
        vSGifDanmuTextView.LIZLLL(c07sv, idStr, c07ss.getChatContent());
        List<String> listLIZJ = c07ss.LIZJ();
        if (listLIZJ == null) {
            listLIZJ = CollectionsKt__CollectionsKt.emptyList();
        }
        int iLIZ = ReplayDanmakuUtilsKt.LIZ(c07ss, c07sv);
        if (ReplayDanmakuUtilsKt.LIZLLL(c07ss) && listLIZJ.size() > 1) {
            vSGifDanmuTextView.setGradientColors(listLIZJ);
        } else {
            vSGifDanmuTextView.setTextSingleColor(iLIZ);
        }
        C1908107Sq c1908107SqLIZ = C1907207Sh.LIZ(c07ss, c07sv);
        float f = c1908107SqLIZ.LIZ;
        int i = c1908107SqLIZ.LIZIZ;
        vSGifDanmuTextView.f = f;
        vSGifDanmuTextView.g = i;
        vSGifDanmuTextView.LIZ();
        float f2 = c1908107SqLIZ.LIZ;
        vSGifDanmuTextView.setShadowLayer(new C07TB(f2, f2, f2, c1908107SqLIZ.LIZJ));
        if (z) {
            if (listLIZJ != null && !listLIZJ.isEmpty()) {
                String str = listLIZJ.get(0);
                Intrinsics.checkNotNullExpressionValue(str, "get(...)");
                final int iLIZJ = ReplayDanmakuUtilsKt.LIZJ(str);
                viewInflate.setBackground(new Drawable(iLIZJ) { // from class: X.04F1
                    public final List<String> LIZ = null;
                    public final float LIZIZ;
                    public final Paint LIZJ;
                    public final RectF LIZLLL;

                    @Override // android.graphics.drawable.Drawable
                    public final int getOpacity() {
                        return -2;
                    }

                    @Override // android.graphics.drawable.Drawable
                    public final void setAlpha(int i2) {
                    }

                    @Override // android.graphics.drawable.Drawable
                    public final void setColorFilter(ColorFilter colorFilter) {
                    }

                    {
                        float fLIZIZ = UtilityKotlinExtentionsKt.LIZIZ(1);
                        this.LIZIZ = fLIZIZ;
                        Paint paint = new Paint(1);
                        paint.setColor(iLIZJ);
                        paint.setStyle(Paint.Style.STROKE);
                        paint.setStrokeWidth(fLIZIZ);
                        this.LIZJ = paint;
                        this.LIZLLL = new RectF();
                    }

                    @Override // android.graphics.drawable.Drawable
                    public final void draw(Canvas canvas) {
                        Intrinsics.checkNotNullParameter(canvas, "canvas");
                        this.LIZLLL.set(getBounds());
                        RectF rectF = this.LIZLLL;
                        float f3 = this.LIZIZ;
                        float f4 = 2;
                        rectF.inset(f3 / f4, f3 / f4);
                        if (this.LIZ != null) {
                            RectF rectF2 = this.LIZLLL;
                            float f5 = rectF2.right - rectF2.left;
                            Paint paint = this.LIZJ;
                            String str2 = this.LIZ.get(0);
                            Intrinsics.checkNotNullExpressionValue(str2, "get(...)");
                            int iLIZJ2 = ReplayDanmakuUtilsKt.LIZJ(str2);
                            String str3 = this.LIZ.get(r1.size() - 1);
                            Intrinsics.checkNotNullExpressionValue(str3, "get(...)");
                            paint.setShader(new LinearGradient(0.0f, 1.0f, f5, 1.0f, iLIZJ2, ReplayDanmakuUtilsKt.LIZJ(str3), Shader.TileMode.CLAMP));
                        }
                        RectF rectF3 = this.LIZLLL;
                        canvas.drawRoundRect(rectF3, rectF3.height() / f4, this.LIZLLL.height() / f4, this.LIZJ);
                    }
                });
            } else {
                viewInflate.setBackgroundResource(R.drawable.__res_0x7f0872cd);
            }
        }
        vSGifDanmuTextView.setTextSize(c07sv.LIZ.LIZIZ);
        ReplayDanmakuUtilsKt.LIZIZ(c07ss, c07sv);
        final C1607110roY c1607110roYLIZ = AbstractC1907807Sn.LIZ(c07sv.LIZLLL);
        return new VSTextViewWapperBarrage(viewInflate, c07ss, c1607110roYLIZ) { // from class: X.07Ss
            public final /* synthetic */ C07SS LJJII;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(viewInflate, c1607110roYLIZ);
                this.LJJII = c07ss;
                Intrinsics.checkNotNull(viewInflate);
            }
        };
    }
}
