package X;

import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.ImageUtil;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.android.livesdk.interactivity.api.IInteractivityInjectService;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import java.util.HashSet;
import kotlin.jvm.internal.ALambdaS505S0200000_32;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0r8W, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1581050r8W extends C0XF0<C2582309xS, C1581060r8X> {
    public final InterfaceC1581070r8Y b;
    public final HashSet<String> c;

    public C1581050r8W(InterfaceC1581070r8Y shareItemClickHandler) {
        Intrinsics.checkNotNullParameter(shareItemClickHandler, "shareItemClickHandler");
        this.b = shareItemClickHandler;
        this.c = new HashSet<>();
    }

    @Override // X.C0XF0
    public final RecyclerView.ViewHolder LIZLLL(LayoutInflater inflater, ViewGroup parent) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d433e, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new C1581060r8X(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    @Override // X.C0XF0
    public final void LIZIZ(RecyclerView.ViewHolder viewHolder, C2582309xS c2582309xS) {
        C1581060r8X holder = (C1581060r8X) viewHolder;
        C2582309xS item = c2582309xS;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        ImageUtil.loadImageWithRadius(holder.a, item.LIZIZ, 0, 8);
        holder.b.setText(item.LIZJ);
        holder.c.setText(item.LIZLLL);
        holder.d.setText(item.LJ);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.d, C05F3.LIZ(500L, new ALambdaS505S0200000_32(this, item, 205)));
        View view = holder.itemView;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(item.LIZJ);
        sb.append(' ');
        sb.append(item.LIZLLL);
        LiveAccessibilityHelper.LIZ(view, StringBuilderCache.release(sb));
        LiveAccessibilityHelper.LIZIZ(holder.d, item.LJ, true);
        View view2 = holder.itemView;
        final int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#F4F3F4");
        final boolean z = item.LJIIL;
        final boolean z2 = item.LJIILIIL;
        view2.setBackground(new Drawable(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor, z, z2) { // from class: X.04Aw
            public final boolean LIZ;
            public final boolean LIZIZ;
            public final Paint LIZJ;
            public final RectF LIZLLL;
            public final Path LJ;
            public final float[] LJFF;
            public final float[] LJI;
            public final float[] LJII;

            @Override // android.graphics.drawable.Drawable
            public final int getOpacity() {
                return -3;
            }

            @Override // android.graphics.drawable.Drawable
            public final void setColorFilter(ColorFilter colorFilter) {
            }

            @Override // android.graphics.drawable.Drawable
            public final void setAlpha(int i) {
                this.LIZJ.setAlpha(i);
                invalidateSelf();
            }

            /* JADX WARN: Removed duplicated region for block: B:15:0x004e  */
            @Override // android.graphics.drawable.Drawable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void draw(android.graphics.Canvas r5) {
                /*
                    r4 = this;
                    java.lang.String r0 = "canvas"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
                    android.graphics.RectF r1 = r4.LIZLLL
                    android.graphics.Rect r0 = r4.getBounds()
                    r1.set(r0)
                    android.graphics.Path r0 = r4.LJ
                    r0.reset()
                    boolean r0 = r4.LIZ
                    if (r0 == 0) goto L3e
                    boolean r0 = r4.LIZIZ
                    if (r0 != 0) goto L2e
                    android.graphics.Path r3 = r4.LJ
                    android.graphics.RectF r2 = r4.LIZLLL
                    float[] r1 = r4.LJFF
                    android.graphics.Path$Direction r0 = android.graphics.Path.Direction.CCW
                    r3.addRoundRect(r2, r1, r0)
                L26:
                    android.graphics.Path r1 = r4.LJ
                    android.graphics.Paint r0 = r4.LIZJ
                    r5.drawPath(r1, r0)
                    return
                L2e:
                    boolean r0 = r4.LIZIZ
                    if (r0 == 0) goto L4e
                    android.graphics.Path r3 = r4.LJ
                    android.graphics.RectF r2 = r4.LIZLLL
                    float[] r1 = r4.LJII
                    android.graphics.Path$Direction r0 = android.graphics.Path.Direction.CCW
                    r3.addRoundRect(r2, r1, r0)
                    goto L26
                L3e:
                    boolean r0 = r4.LIZIZ
                    if (r0 == 0) goto L4e
                    android.graphics.Path r3 = r4.LJ
                    android.graphics.RectF r2 = r4.LIZLLL
                    float[] r1 = r4.LJI
                    android.graphics.Path$Direction r0 = android.graphics.Path.Direction.CCW
                    r3.addRoundRect(r2, r1, r0)
                    goto L26
                L4e:
                    android.graphics.Path r2 = r4.LJ
                    android.graphics.RectF r1 = r4.LIZLLL
                    android.graphics.Path$Direction r0 = android.graphics.Path.Direction.CCW
                    r2.addRect(r1, r0)
                    goto L26
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1097504Aw.draw(android.graphics.Canvas):void");
            }

            {
                this.LIZ = z;
                this.LIZIZ = z2;
                Paint paint = new Paint(1);
                paint.setColor(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
                paint.setStyle(Paint.Style.FILL);
                this.LIZJ = paint;
                this.LIZLLL = new RectF();
                this.LJ = new Path();
                float fLJIIIZ = UtilityKotlinExtentionsKt.LJIIIZ(8);
                this.LJFF = new float[]{fLJIIIZ, fLJIIIZ, fLJIIIZ, fLJIIIZ, 0.0f, 0.0f, 0.0f, 0.0f};
                this.LJI = new float[]{0.0f, 0.0f, 0.0f, 0.0f, fLJIIIZ, fLJIIIZ, fLJIIIZ, fLJIIIZ};
                this.LJII = new float[]{fLJIIIZ, fLJIIIZ, fLJIIIZ, fLJIIIZ, fLJIIIZ, fLJIIIZ, fLJIIIZ, fLJIIIZ};
            }
        });
        if (Intrinsics.areEqual(item.LJIIJJI, "micro_app")) {
            IInteractivityInjectService iInteractivityInjectService = (IInteractivityInjectService) ServiceManager.getService(IInteractivityInjectService.class);
            if (iInteractivityInjectService != null) {
                iInteractivityInjectService.preloadMiniApp(item.LJFF);
            }
            if (!this.c.contains(item.LIZ)) {
                this.c.add(item.LIZ);
                IInteractivityInjectService iInteractivityInjectService2 = (IInteractivityInjectService) ServiceManager.getService(IInteractivityInjectService.class);
                if (iInteractivityInjectService2 != null) {
                    iInteractivityInjectService2.onShowMiniAppItem(item.LJFF);
                }
            }
        }
    }
}
