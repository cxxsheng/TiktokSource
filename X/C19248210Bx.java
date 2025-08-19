package X;

import android.content.Context;
import android.view.MotionEvent;
import androidx.lifecycle.MutableLiveData;
import androidx.viewpager2.widget.ViewPager2;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.banner.DuxBanner;
import com.bytedance.dux.indicator.DuxCarouselIndicator;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.pad_impl.channel.common.section.PadChannelSectionType;
import com.ss.android.ugc.aweme.pad_impl.channel.common.section.base.BasePadChannelSection;
import defpackage.v2;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10Bx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19248210Bx extends BasePadChannelSection {
    public PadChannelSectionType B;
    public final Lazy C;
    public final Lazy D;
    public final Lazy E;
    public int F;
    public DuxBanner G;
    public DuxCarouselIndicator H;
    public C10C3 I;

    /* renamed from: J, reason: collision with root package name */
    public final ArrayList<C941850aVY> f3884J;
    public final MutableLiveData<Boolean> K;
    public final boolean L;

    @Override // com.ss.android.ugc.aweme.pad_impl.channel.common.section.base.BasePadChannelSection
    public int getResId() {
        return R.layout.__res_0x7f0d2042;
    }

    public final int getLastOrientation() {
        return this.F;
    }

    @Override // com.ss.android.ugc.aweme.pad_impl.channel.common.section.base.BasePadChannelSection
    public boolean getNeedFocus() {
        return this.L;
    }

    @Override // com.ss.android.ugc.aweme.pad_impl.channel.common.section.base.BasePadChannelSection
    public PadChannelSectionType getSectionType() {
        return this.B;
    }

    static {
        UnitUtils.dp2px(16.0d);
    }

    @Override // com.ss.android.ugc.aweme.pad_impl.channel.common.section.base.BasePadChannelSection
    public final void LIZJ() {
        DuxBanner duxBanner = this.G;
        if (duxBanner != null) {
            duxBanner.C = true;
        }
    }

    private final int getBannerPadding() {
        return ((Number) this.E.getValue()).intValue();
    }

    private final int getLandscapeBannerCardWidth() {
        return ((Number) this.D.getValue()).intValue();
    }

    private final int getPortraitBannerCardWidth() {
        return ((Number) this.C.getValue()).intValue();
    }

    public final void setLastOrientation(int i) {
        this.F = i;
    }

    public void setSectionType(PadChannelSectionType padChannelSectionType) {
        Intrinsics.checkNotNullParameter(padChannelSectionType, "<set-?>");
        this.B = padChannelSectionType;
    }

    @Override // com.ss.android.ugc.aweme.pad_impl.channel.common.section.base.BasePadChannelSection
    public final void LJII(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onFocusChange=");
        sb.append(z);
        C109X.LIZLLL("PadChannelThreeBannerSection", StringBuilderCache.release(sb));
        DuxBanner duxBanner = this.G;
        if (duxBanner != null) {
            duxBanner.v.postValue(Boolean.valueOf(z));
        }
    }

    @Override // com.ss.android.ugc.aweme.pad_impl.channel.common.section.base.BasePadChannelSection, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pad.cha1.com.sec4.gen6.dux_banner.PadChannelDUXBannerSection", "com_ss_android_ugc_aweme_pad_impl_channel_common_section_genre_dux_banner_PadChannelDUXBannerSection_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    private final void setBannerData(ArrayList<C941850aVY> arrayList) {
        ViewPager2 viewPager2;
        if (getContext() == null) {
            C109X.LIZIZ("PadChannelThreeBannerSection", "fragment context == null!!");
            return;
        }
        DuxBanner duxBanner = this.G;
        if (duxBanner != null) {
            duxBanner.setData(arrayList);
        }
        if (C10B2.LIZ[getSectionType().ordinal()] == 3) {
            DuxCarouselIndicator duxCarouselIndicator = this.H;
            if (duxCarouselIndicator != null) {
                duxCarouselIndicator.setVisibility(8);
                return;
            }
            return;
        }
        DuxCarouselIndicator duxCarouselIndicator2 = this.H;
        if (duxCarouselIndicator2 == null) {
            return;
        }
        if (arrayList.size() > 1) {
            duxCarouselIndicator2.setVisibility(0);
            DuxBanner duxBanner2 = this.G;
            if (duxBanner2 == null || (viewPager2 = duxBanner2.getViewPager2()) == null) {
                return;
            }
            duxCarouselIndicator2.setViewPager2(viewPager2, arrayList.size());
            return;
        }
        duxCarouselIndicator2.setVisibility(8);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0027  */
    @Override // com.ss.android.ugc.aweme.pad_impl.channel.common.section.base.BasePadChannelSection
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void setTopPadding(int r8) {
        /*
            r7 = this;
            r0 = 2131393565(0x7f0a7c1d, float:1.840779E38)
            android.view.View r5 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r7, r0)
            int r4 = r5.getPaddingBottom()
            int r0 = r7.getMIndex()
            r3 = 0
            r2 = 1
            if (r0 != 0) goto L44
            boolean r0 = r7.getEnableLight()
            r6 = 8
            if (r0 == 0) goto L27
            java.util.List<X.10CJ> r0 = X.C10CH.LIZ
            X.10CJ r0 = r7.getMPageKey()
            boolean r0 = X.C10CH.LIZJ(r0)
            if (r0 != 0) goto L33
        L27:
            java.lang.String r0 = r7.getMPageTitle()
            if (r0 == 0) goto L6d
            int r0 = r0.length()
            if (r0 <= 0) goto L6d
        L33:
            float r1 = (float) r6
            android.content.res.Resources r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem()
            android.util.DisplayMetrics r0 = r0.getDisplayMetrics()
            float r0 = android.util.TypedValue.applyDimension(r2, r1, r0)
            int r8 = kotlin.math.MathKt__MathJVMKt.roundToInt(r0)
        L44:
            java.util.List<X.10CJ> r0 = X.C10CH.LIZ
            X.10CJ r0 = r7.getMPageKey()
            boolean r0 = X.C10CH.LIZJ(r0)
            if (r0 == 0) goto L61
            float r1 = (float) r3
            android.content.res.Resources r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem()
            android.util.DisplayMetrics r0 = r0.getDisplayMetrics()
            float r0 = android.util.TypedValue.applyDimension(r2, r1, r0)
            int r4 = kotlin.math.MathKt__MathJVMKt.roundToInt(r0)
        L61:
            int r1 = r5.getPaddingLeft()
            int r0 = r5.getPaddingRight()
            r5.setPadding(r1, r8, r0, r4)
            return
        L6d:
            r0 = 44
            float r1 = (float) r0
            android.content.res.Resources r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem()
            android.util.DisplayMetrics r0 = r0.getDisplayMetrics()
            float r0 = android.util.TypedValue.applyDimension(r2, r1, r0)
            int r8 = kotlin.math.MathKt__MathJVMKt.roundToInt(r0)
            int r0 = com.ss.android.ugc.aweme.base.utils.ScreenUtils.getStatusBarHeight()
            int r8 = r8 + r0
            float r1 = (float) r6
            android.content.res.Resources r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem()
            android.util.DisplayMetrics r0 = r0.getDisplayMetrics()
            float r0 = android.util.TypedValue.applyDimension(r2, r1, r0)
            int r0 = kotlin.math.MathKt__MathJVMKt.roundToInt(r0)
            int r8 = r8 + r0
            goto L44
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C19248210Bx.setTopPadding(int):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00d0 A[PHI: r7
      0x00d0: PHI (r7v16 java.lang.String) = (r7v8 java.lang.String), (r7v17 java.lang.String) binds: [B:29:0x00ce, B:27:0x00cb] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00d6 A[PHI: r7
      0x00d6: PHI (r7v15 java.lang.String) = (r7v8 java.lang.String), (r7v16 java.lang.String) binds: [B:29:0x00ce, B:31:0x00d4] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00d9 A[PHI: r7 r8
      0x00d9: PHI (r7v9 java.lang.String) = (r7v15 java.lang.String), (r7v16 java.lang.String) binds: [B:33:0x00d7, B:31:0x00d4] A[DONT_GENERATE, DONT_INLINE]
      0x00d9: PHI (r8v6 java.lang.String) = (r8v12 java.lang.String), (r8v13 java.lang.String) binds: [B:33:0x00d7, B:31:0x00d4] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00df A[PHI: r7 r8
      0x00df: PHI (r7v14 java.lang.String) = (r7v9 java.lang.String), (r7v15 java.lang.String) binds: [B:35:0x00dd, B:33:0x00d7] A[DONT_GENERATE, DONT_INLINE]
      0x00df: PHI (r8v11 java.lang.String) = (r8v6 java.lang.String), (r8v12 java.lang.String) binds: [B:35:0x00dd, B:33:0x00d7] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00e2 A[PHI: r7 r8 r9
      0x00e2: PHI (r7v13 java.lang.String) = (r7v9 java.lang.String), (r7v14 java.lang.String) binds: [B:35:0x00dd, B:37:0x00e0] A[DONT_GENERATE, DONT_INLINE]
      0x00e2: PHI (r8v10 java.lang.String) = (r8v6 java.lang.String), (r8v11 java.lang.String) binds: [B:35:0x00dd, B:37:0x00e0] A[DONT_GENERATE, DONT_INLINE]
      0x00e2: PHI (r9v8 java.lang.String) = (r9v4 java.lang.String), (r9v9 java.lang.String) binds: [B:35:0x00dd, B:37:0x00e0] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00f6 A[PHI: r7 r8 r9
      0x00f6: PHI (r7v10 java.lang.String) = (r7v13 java.lang.String), (r7v14 java.lang.String) binds: [B:39:0x00e6, B:37:0x00e0] A[DONT_GENERATE, DONT_INLINE]
      0x00f6: PHI (r8v7 java.lang.String) = (r8v10 java.lang.String), (r8v11 java.lang.String) binds: [B:39:0x00e6, B:37:0x00e0] A[DONT_GENERATE, DONT_INLINE]
      0x00f6: PHI (r9v5 java.lang.String) = (r9v8 java.lang.String), (r9v9 java.lang.String) binds: [B:39:0x00e6, B:37:0x00e0] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0121 A[PHI: r7
      0x0121: PHI (r7v6 java.lang.String) = (r7v0 java.lang.String), (r7v7 java.lang.String) binds: [B:57:0x011f, B:55:0x011c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x012d A[PHI: r7
      0x012d: PHI (r7v1 java.lang.String) = (r7v0 java.lang.String), (r7v6 java.lang.String), (r7v6 java.lang.String) binds: [B:57:0x011f, B:59:0x0125, B:61:0x012b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0130 A[PHI: r7 r8
      0x0130: PHI (r7v5 java.lang.String) = (r7v1 java.lang.String), (r7v6 java.lang.String) binds: [B:63:0x012e, B:61:0x012b] A[DONT_GENERATE, DONT_INLINE]
      0x0130: PHI (r8v4 java.lang.String) = (r8v0 java.lang.String), (r8v5 java.lang.String) binds: [B:63:0x012e, B:61:0x012b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x013c A[PHI: r7 r8
      0x013c: PHI (r7v2 java.lang.String) = (r7v1 java.lang.String), (r7v5 java.lang.String), (r7v5 java.lang.String) binds: [B:63:0x012e, B:65:0x0134, B:67:0x013a] A[DONT_GENERATE, DONT_INLINE]
      0x013c: PHI (r8v1 java.lang.String) = (r8v0 java.lang.String), (r8v4 java.lang.String), (r8v4 java.lang.String) binds: [B:63:0x012e, B:65:0x0134, B:67:0x013a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x013f A[PHI: r7 r8 r9
      0x013f: PHI (r7v4 java.lang.String) = (r7v2 java.lang.String), (r7v5 java.lang.String) binds: [B:69:0x013d, B:67:0x013a] A[DONT_GENERATE, DONT_INLINE]
      0x013f: PHI (r8v3 java.lang.String) = (r8v1 java.lang.String), (r8v4 java.lang.String) binds: [B:69:0x013d, B:67:0x013a] A[DONT_GENERATE, DONT_INLINE]
      0x013f: PHI (r9v2 java.lang.String) = (r9v0 java.lang.String), (r9v3 java.lang.String) binds: [B:69:0x013d, B:67:0x013a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Type inference failed for: r4v3, types: [X.0aVR] */
    /* JADX WARN: Type inference failed for: r4v4, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v5, types: [X.0aVY] */
    @Override // com.ss.android.ugc.aweme.pad_impl.channel.common.section.base.BasePadChannelSection
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZLLL(kotlin.coroutines.Continuation<? super kotlin.Unit> r12) {
        /*
            Method dump skipped, instructions count: 386
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C19248210Bx.LIZLLL(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C19248210Bx(Context context, PadChannelSectionType sectionType) {
        super(context, null, sectionType);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sectionType, "sectionType");
        this.B = sectionType;
        this.C = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(context, 353));
        this.D = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(context, 352));
        this.E = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(context, 351));
        this.F = 1;
        this.f3884J = new ArrayList<>();
        this.K = new MutableLiveData<>(Boolean.TRUE);
        this.L = true;
    }

    @Override // com.ss.android.ugc.aweme.pad_impl.channel.common.section.base.BasePadChannelSection
    public final void LJIIL(C19244910Aq section, C10CJ pageKey, String str) {
        Intrinsics.checkNotNullParameter(section, "section");
        Intrinsics.checkNotNullParameter(pageKey, "pageKey");
        setMSectionId(section.LJIIIZ());
        super.LJIIL(section, pageKey, str);
        this.I = new C10C3(C10CL.LIZ(getMPageKey(), getMFromPage()));
    }
}
