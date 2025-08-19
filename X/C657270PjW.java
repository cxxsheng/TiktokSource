package X;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.soloktv.view.FakeViewRoot;
import com.bytedance.android.live.soloktv.view.SegmentSelectResult;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.ktvapi.IKtvService;
import com.bytedance.android.livesdk.ktvapi.config.ScrollLyricConfigV2;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.bytedance.ies.videoclip.api.resource.IResource;
import com.ss.bytedance.ies.videoclip.api.resource.ResourceBitmap;
import com.ss.bytedance.ies.videoclip.base.CGSize;
import com.ss.bytedance.ies.videoclip.base.CMTime;
import com.ss.bytedance.ies.videoclip.base.CMTimeRange;
import kotlin.jvm.internal.ALambdaS540S0200000_15;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0PjW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C657270PjW implements IResource {
    public final FakeViewRoot a;
    public final String b;
    public final long c;
    public final String d;
    public final int e;
    public final CGSize f;
    public final SegmentSelectResult g;
    public final InterfaceC653610Pdc h;
    public final View i;
    public Bitmap j;
    public Bitmap k;
    public final Object l;

    /* renamed from: m, reason: collision with root package name */
    public final Matrix f1971m;
    public final Paint n;
    public final boolean o;
    public final TextPaint p;
    public final String q;
    public final float r;
    public final float s;

    /* renamed from: t, reason: collision with root package name */
    public final String f1972t;

    @Override // com.ss.bytedance.ies.videoclip.api.resource.IResource
    public final CMTimeRange getSourceTimeRange() {
        return IResource.DefaultImpls.getSourceTimeRange(this);
    }

    @Override // com.ss.bytedance.ies.videoclip.api.resource.IResource
    public final IResource clone() {
        return new C657270PjW(this.a, this.b, this.c, this.d, this.e, this.f, this.g);
    }

    @Override // com.ss.bytedance.ies.videoclip.api.resource.IResource
    public final ResourceBitmap imageAtTime(CMTime cMTime, CGSize cGSize) {
        boolean z;
        ResourceBitmap resourceBitmap;
        if (cMTime == null || cGSize == null) {
            return null;
        }
        if (this.o) {
            SegmentSelectResult segmentSelectResult = this.g;
            float timeSeconds = cMTime.getTimeSeconds();
            if (segmentSelectResult != null) {
                timeSeconds += this.g.LIZLLL() / 1000.0f;
            }
            CMTime cMTime2 = new CMTime(timeSeconds);
            try {
                synchronized (this.l) {
                    if (this.j == null) {
                        CGSize cGSize2 = this.f;
                        this.j = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap((int) cGSize2.width, (int) cGSize2.height, Bitmap.Config.ARGB_8888);
                        z = false;
                    } else {
                        z = true;
                    }
                    Bitmap bitmap = this.j;
                    Intrinsics.checkNotNull(bitmap);
                    Canvas canvas = new Canvas(bitmap);
                    if (z) {
                        canvas.drawColor(0, PorterDuff.Mode.CLEAR);
                    }
                    Bitmap bitmap2 = this.k;
                    if (bitmap2 != null) {
                        canvas.drawBitmap(bitmap2, this.f1971m, this.n);
                    } else {
                        View view = this.i;
                        if (view != null) {
                            view.draw(canvas);
                        }
                    }
                    UtilityKotlinExtentionsKt.LJIIZILJ(0L, false, false, new ALambdaS540S0200000_15(this, cMTime2, 37));
                    resourceBitmap = new ResourceBitmap(this.j, true, false);
                }
                return resourceBitmap;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.sol.ti.res2.scr53", "dralyr1", "java/lang/Exception", ProfileManager.VERSION);
                String str = this.f1972t;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("imageAtTime draw exception=");
                sb.append(Log.getStackTraceString(e));
                String strRelease = StringBuilderCache.release(sb);
                String strLIZIZ = C269880Ab9.LIZIZ();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(str);
                sb2.append(" :");
                sb2.append(strRelease);
                sb2.append(", invoke class :");
                sb2.append(C657270PjW.class.getSimpleName());
                ALogger.e(strLIZIZ, StringBuilderCache.release(sb2));
                return null;
            }
        }
        if (this.j == null) {
            CGSize cGSize3 = this.f;
            this.j = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap((int) cGSize3.width, (int) cGSize3.height, Bitmap.Config.ARGB_8888);
            Paint.FontMetrics fontMetrics = this.p.getFontMetrics();
            Bitmap bitmap3 = this.j;
            Intrinsics.checkNotNull(bitmap3);
            new Canvas(bitmap3).drawText(this.q, cGSize.width / 2.0f, (((this.r / 2.0f) - (fontMetrics.top / 2.0f)) - (fontMetrics.bottom / 2.0f)) + this.s, this.p);
        }
        return new ResourceBitmap(this.j, true, true);
    }

    public C657270PjW(FakeViewRoot rootView, String str, long j, String str2, int i, CGSize size, SegmentSelectResult segmentSelectResult) {
        View renderView;
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(size, "size");
        this.a = rootView;
        this.b = str;
        this.c = j;
        this.d = str2;
        this.e = i;
        this.f = size;
        this.g = segmentSelectResult;
        this.l = new Object();
        this.f1971m = new Matrix();
        Paint paint = new Paint();
        this.n = paint;
        this.o = true;
        TextPaint textPaint = new TextPaint();
        this.p = textPaint;
        this.q = C1621630sBy.LJJIII(R.string.__res_0x7f119dff);
        this.s = UtilityKotlinExtentionsKt.LJIIIZ(24);
        this.f1972t = "ScrollLyricsViewResource";
        ScrollLyricConfigV2 scrollLyricConfigV2 = new ScrollLyricConfigV2();
        scrollLyricConfigV2.LJIIJJI = 8;
        IKtvService iKtvService = (IKtvService) ServiceManager.LJIIJ(IKtvService.class);
        Context context = rootView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        InterfaceC653610Pdc interfaceC653610PdcCreateLyricService = iKtvService.createLyricService(context, 1, scrollLyricConfigV2);
        this.h = interfaceC653610PdcCreateLyricService;
        if (segmentSelectResult != null && interfaceC653610PdcCreateLyricService != null) {
            interfaceC653610PdcCreateLyricService.LJIILJJIL(segmentSelectResult.LIZJ(), segmentSelectResult.LIZ());
        }
        boolean z = !TextUtils.isEmpty(str);
        this.o = z;
        if (z) {
            if (interfaceC653610PdcCreateLyricService != null) {
                renderView = interfaceC653610PdcCreateLyricService.getRenderView();
            } else {
                renderView = null;
            }
            this.i = renderView;
            if (renderView != null) {
                renderView.setId(ViewCompat.generateViewId());
                SceneContextHookUtil.setViewInvokePoint(renderView, "com.bytedance.android.live.soloktv.timeline.resource.ScrollLyricsViewResource.<init>()");
            }
            ConstraintLayout.LayoutParams layoutParams = new ConstraintLayout.LayoutParams((int) size.width, (int) size.height);
            layoutParams.leftToLeft = 0;
            layoutParams.topToBottom = 0;
            if (renderView != null) {
                TimonTransmit.android_view_View_post(renderView, new Runnable() { // from class: X.0Pit
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C657270PjW c657270PjW = this.a;
                        InterfaceC653610Pdc interfaceC653610Pdc = c657270PjW.h;
                        if (interfaceC653610Pdc != null) {
                            interfaceC653610Pdc.LJIILL(new C656730Pie(c657270PjW.c, c657270PjW.e, null, null, c657270PjW.d, null));
                        }
                    }
                });
            }
            rootView.addView(renderView, layoutParams);
        }
        paint.setAntiAlias(true);
        paint.setDither(true);
        paint.setFilterBitmap(true);
        textPaint.setAntiAlias(true);
        textPaint.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#E8ffffff"));
        textPaint.setTextSize(C1621630sBy.LIZIZ(20.0f));
        textPaint.setTypeface(Typeface.defaultFromStyle(1));
        textPaint.setTextAlign(Paint.Align.CENTER);
        Paint.FontMetrics fontMetrics = textPaint.getFontMetrics();
        if (fontMetrics != null) {
            this.r = (fontMetrics.bottom - fontMetrics.top) + fontMetrics.leading;
        }
    }
}
