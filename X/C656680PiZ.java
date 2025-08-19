package X;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.ktvapi.config.ScrollLyricConfigV2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PiZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C656680PiZ extends AbstractC656700Pib {
    public final FrameLayout b;
    public final C656670PiY c;
    public C653080Pcl d;
    public Integer e;

    @Override // X.AbstractC656700Pib
    public final void i2() {
        C656670PiY c656670PiY = this.c;
        if (c656670PiY.c) {
            c656670PiY.setInSweeping(false);
        }
        this.c.setNeedHighLight(false);
    }

    @Override // X.AbstractC656700Pib
    public final void h2(C652880PcR lyricLine, int i) {
        boolean z;
        Integer num;
        Integer value;
        int iIntValue;
        Intrinsics.checkNotNullParameter(lyricLine, "lyricLine");
        if (lyricLine.LIZ == 2) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this.b, this.d);
            FrameLayout frameLayout = this.b;
            Context context = this.b.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            C653080Pcl c653080Pcl = new C653080Pcl(context, this.a);
            Integer num2 = this.e;
            if (num2 != null && (iIntValue = num2.intValue()) > 0) {
                c653080Pcl.d = iIntValue;
                int i2 = c653080Pcl.c;
                if (iIntValue > i2) {
                    c653080Pcl.d = i2;
                }
                c653080Pcl.invalidate();
            }
            this.d = c653080Pcl;
            c653080Pcl.setVisibility(8);
            frameLayout.addView(c653080Pcl, new ViewGroup.LayoutParams(-1, UtilityKotlinExtentionsKt.LJIIJ(6)));
        } else {
            C653080Pcl c653080Pcl2 = this.d;
            if (c653080Pcl2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this.b, c653080Pcl2);
                this.e = null;
            } else {
                this.e = null;
            }
        }
        this.c.setPos(i);
        ScrollLyricConfigV2 scrollLyricConfigV2 = this.a;
        if (scrollLyricConfigV2.LJIILL && (value = scrollLyricConfigV2.LJIILIIL.getValue()) != null && i == value.intValue()) {
            z = true;
        } else {
            z = false;
        }
        this.c.setNeedHighLight(z);
        this.c.setLyricLine(lyricLine);
        ScrollLyricConfigV2 scrollLyricConfigV22 = this.a;
        if (i == scrollLyricConfigV22.LJIIIIZZ || ((num = scrollLyricConfigV22.LJFF) != null && i == num.intValue())) {
            C656670PiY c656670PiY = this.c;
            if (!c656670PiY.c) {
                c656670PiY.setInSweeping(true);
                return;
            }
            return;
        }
        C656670PiY c656670PiY2 = this.c;
        if (!c656670PiY2.c) {
            return;
        }
        c656670PiY2.setInSweeping(false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C656680PiZ(FrameLayout container, C656670PiY singleLineView, ScrollLyricConfigV2 config) {
        super(container, config);
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(singleLineView, "singleLineView");
        Intrinsics.checkNotNullParameter(config, "config");
        this.b = container;
        this.c = singleLineView;
        container.addView(singleLineView);
    }
}
