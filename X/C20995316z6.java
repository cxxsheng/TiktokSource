package X;

import Y.AObjectS521S0100000_43;
import android.content.Context;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.facebook.drawee.view.SimpleDraweeView;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.16z6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20995316z6 {
    public final FrameLayout LIZ;
    public final Context LIZIZ;
    public final Lazy LIZJ;
    public final Lazy LIZLLL;
    public final Lazy LJ;
    public final Lazy LJFF;
    public RectF LJI;
    public C20921816nF LJII;

    public final void LIZ() {
        C20921816nF c20921816nF;
        LiveMode streamType;
        boolean z;
        RectF rectF = this.LJI;
        if (rectF == null || (c20921816nF = this.LJII) == null) {
            return;
        }
        if (c20921816nF.LIZJ) {
            C05FN.LIZ((SimpleDraweeView) this.LIZJ.getValue(), c20921816nF.LIZ);
        } else {
            ImageLoader.LJIIJ((HSImageView) this.LIZJ.getValue(), c20921816nF.LIZ);
        }
        if (c20921816nF.LIZLLL) {
            C05FN.LIZ((SimpleDraweeView) this.LIZLLL.getValue(), c20921816nF.LIZIZ);
        } else {
            ImageLoader.LJIIJ((HSImageView) this.LIZLLL.getValue(), c20921816nF.LIZIZ);
        }
        C20921816nF c20921816nF2 = this.LJII;
        if (c20921816nF2 != null) {
            View view = (View) this.LIZJ.getValue();
            IRoom iRoomLIZ = C20986716xi.LIZ();
            LiveMode streamType2 = null;
            if (iRoomLIZ != null) {
                streamType = iRoomLIZ.getStreamType();
            } else {
                streamType = null;
            }
            LiveMode liveMode = LiveMode.SCREEN_RECORD;
            boolean z2 = true;
            if (streamType != liveMode) {
                z = true;
            } else {
                z = false;
            }
            C1638160scd.LJFF(view, z);
            View view2 = (View) this.LIZLLL.getValue();
            IRoom iRoomLIZ2 = C20986716xi.LIZ();
            if (iRoomLIZ2 != null) {
                streamType2 = iRoomLIZ2.getStreamType();
            }
            if (streamType2 == liveMode) {
                z2 = false;
            }
            C1638160scd.LJFF(view2, z2);
            C1638160scd.LJFF((View) this.LJ.getValue(), c20921816nF2.LJFF);
            C1638160scd.LJFF((View) this.LJFF.getValue(), c20921816nF2.LJI);
        }
        int height = this.LIZ.getHeight();
        int width = this.LIZ.getWidth();
        LIZJ((View) this.LIZJ.getValue(), (int) rectF.left, 0, (int) rectF.width(), (int) rectF.top);
        LIZJ((View) this.LIZLLL.getValue(), (int) rectF.left, (int) rectF.bottom, (int) rectF.width(), RangesKt___RangesKt.coerceAtLeast(height - ((int) rectF.height()), 0));
        LIZJ((View) this.LJ.getValue(), 0, 0, (int) rectF.left, height);
        View view3 = (View) this.LJFF.getValue();
        int i = (int) rectF.right;
        LIZJ(view3, i, 0, RangesKt___RangesKt.coerceAtLeast(width - i, 0), height);
    }

    public final void LIZIZ(C20921816nF config) {
        String str;
        String str2;
        C20921816nF c20921816nF;
        C20921816nF c20921816nF2;
        Intrinsics.checkNotNullParameter(config, "config");
        String str3 = config.LIZ;
        C20921816nF c20921816nF3 = this.LJII;
        String str4 = null;
        if (c20921816nF3 != null) {
            str = c20921816nF3.LIZ;
        } else {
            str = null;
        }
        if (Intrinsics.areEqual(str3, str)) {
            String str5 = config.LIZIZ;
            C20921816nF c20921816nF4 = this.LJII;
            if (c20921816nF4 != null) {
                str2 = c20921816nF4.LIZIZ;
            } else {
                str2 = null;
            }
            if (Intrinsics.areEqual(str5, str2) && (c20921816nF = this.LJII) != null && config.LIZJ == c20921816nF.LIZJ && config.LIZLLL == c20921816nF.LIZLLL) {
                String str6 = config.LJ;
                if (c20921816nF != null) {
                    str4 = c20921816nF.LJ;
                }
                if (Intrinsics.areEqual(str6, str4) && (c20921816nF2 = this.LJII) != null && config.LJFF == c20921816nF2.LJFF && config.LJI == c20921816nF2.LJI) {
                    return;
                }
            }
        }
        this.LJII = config;
        LIZ();
    }

    public C20995316z6(Context context, FrameLayout containerView) {
        Intrinsics.checkNotNullParameter(containerView, "containerView");
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = containerView;
        this.LIZIZ = context;
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new AObjectS521S0100000_43(this, 193));
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new AObjectS521S0100000_43(this, 194));
        this.LJ = LazyKt__LazyJVMKt.lazy(new AObjectS521S0100000_43(this, 195));
        this.LJFF = LazyKt__LazyJVMKt.lazy(new AObjectS521S0100000_43(this, 196));
    }

    public final void LIZJ(View view, int i, int i2, int i3, int i4) {
        FrameLayout.LayoutParams layoutParams;
        if (view.getParent() == null) {
            this.LIZ.addView(view, 0);
        }
        ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
        if ((layoutParams2 instanceof FrameLayout.LayoutParams) && (layoutParams = (FrameLayout.LayoutParams) layoutParams2) != null) {
            layoutParams.leftMargin = i;
            layoutParams.topMargin = i2;
            layoutParams.width = i3;
            layoutParams.height = i4;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
        }
    }
}
