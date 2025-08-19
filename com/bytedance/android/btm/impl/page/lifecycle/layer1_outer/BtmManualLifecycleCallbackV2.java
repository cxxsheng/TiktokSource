package com.bytedance.android.btm.impl.page.lifecycle.layer1_outer;

import X.C1F0V;
import com.bytedance.android.btm.api.BtmPageLifecycle;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.inner.ALogger;
import com.bytedance.android.btm.api.model.PageHideParams;
import com.bytedance.android.btm.api.model.PageShowParams;
import com.bytedance.android.btm.api.viewpager.IBtmFragment;
import com.bytedance.android.btm.impl.ShowIdUpdateReason;
import com.bytedance.android.btm.impl.page.BtmPageRecorder;
import com.bytedance.android.btm.impl.page.lifecycle.PauseFuncOrigin;
import com.bytedance.android.btm.impl.page.lifecycle.ResumeFilterReason;
import com.bytedance.android.btm.impl.page.lifecycle.ResumeFuncOrigin;
import com.bytedance.android.btm.impl.page.lifecycle.layer2.FilterDispatcher;
import com.bytedance.android.btm.impl.page.model.PageInfoStack;
import com.bytedance.android.btm.impl.setting.BtmSetting;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.ttm.player.MediaPlayer;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS348S0000000_50;
import kotlin.jvm.internal.ALambdaS11S1010000_4;
import kotlin.jvm.internal.ALambdaS124S1000000_29;
import kotlin.jvm.internal.ALambdaS137S1000000_50;
import kotlin.jvm.internal.ALambdaS25S1110000_7;
import kotlin.jvm.internal.ALambdaS2S1120000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class BtmManualLifecycleCallbackV2 implements BtmPageLifecycle {
    public static final BtmManualLifecycleCallbackV2 LIZ = new BtmManualLifecycleCallbackV2();

    @Override // com.bytedance.android.btm.api.BtmPageLifecycle
    public final void onPageDestroy(Object obj) {
        if (BtmSetting.LIZLLL.LIZIZ().LJ() != 1) {
            return;
        }
        if (obj == null) {
            ALogger.INSTANCE.btmLayer1("BtmManualLifecycleCallbackV2_onPageDestroy", false, AFLambdaS348S0000000_50.get$arr$(145));
            return;
        }
        ALogger.INSTANCE.btmLayer1("BtmManualLifecycleCallbackV2_onPageDestroy", false, new ALambdaS137S1000000_50(obj.getClass().getName(), 27));
        FilterDispatcher.LIZJ(obj);
    }

    @Override // com.bytedance.android.btm.api.BtmPageLifecycle
    public final BtmPageLifecycle.State getNativeState(Object obj) {
        if (BtmSetting.LIZLLL.LIZIZ().LJ() != 1) {
            return null;
        }
        if (obj == null) {
            ALogger.INSTANCE.btmLayer1("BtmManualLifecycleCallbackV2_getNativeState", false, AFLambdaS348S0000000_50.get$arr$(143));
            return null;
        }
        ALogger.INSTANCE.btmLayer1("BtmManualLifecycleCallbackV2_getNativeState", false, new ALambdaS137S1000000_50(obj.getClass().getName(), 25));
        String str = BtmPageRecorder.LIZ;
        PageInfoStack pageInfoStackLJIIIIZZ = BtmPageRecorder.LJIIIIZZ(obj);
        if (pageInfoStackLJIIIIZZ == null) {
            return null;
        }
        return pageInfoStackLJIIIIZZ.getNativeState();
    }

    @Override // com.bytedance.android.btm.api.BtmPageLifecycle
    public final BtmPageLifecycle.State getPageState(Object obj) {
        if (BtmSetting.LIZLLL.LIZIZ().LJ() != 1) {
            return null;
        }
        if (obj == null) {
            ALogger.INSTANCE.btmLayer1("BtmManualLifecycleCallbackV2_getPageState", false, AFLambdaS348S0000000_50.get$arr$(144));
            return null;
        }
        ALogger.INSTANCE.btmLayer1("BtmManualLifecycleCallbackV2_getPageState", false, new ALambdaS137S1000000_50(obj.getClass().getName(), 26));
        String str = BtmPageRecorder.LIZ;
        PageInfoStack pageInfoStackLJIIIIZZ = BtmPageRecorder.LJIIIIZZ(obj);
        if (pageInfoStackLJIIIIZZ == null) {
            return null;
        }
        return pageInfoStackLJIIIIZZ.getPageState();
    }

    @Override // com.bytedance.android.btm.api.BtmPageLifecycle
    public final void setNativeState(Object obj, BtmPageLifecycle.State state) {
        if (BtmSetting.LIZLLL.LIZIZ().LJ() != 1) {
            return;
        }
        if (obj == null) {
            ALogger.INSTANCE.btmLayer1("BtmManualLifecycleCallbackV2_setNativeState", false, AFLambdaS348S0000000_50.get$arr$(149));
            return;
        }
        ALogger.INSTANCE.btmLayer1("BtmManualLifecycleCallbackV2_setNativeState", false, new ALambdaS137S1000000_50(obj.getClass().getName(), 28));
        String str = BtmPageRecorder.LIZ;
        PageInfoStack pageInfoStackLJIIIIZZ = BtmPageRecorder.LJIIIIZZ(obj);
        if (pageInfoStackLJIIIIZZ != null) {
            pageInfoStackLJIIIIZZ.setNativeState(state);
        }
    }

    @Override // com.bytedance.android.btm.api.BtmPageLifecycle
    public final void setUserVisibleHint(Object obj, boolean z) {
        BtmSetting btmSetting = BtmSetting.LIZLLL;
        if (btmSetting.LIZIZ().LJ() != 1) {
            return;
        }
        if (btmSetting.LIZIZ().LIZIZ().LJIJI() == 1 && (obj instanceof IBtmFragment) && Intrinsics.areEqual(((IBtmFragment) obj).disableUserVisibleHint(), Boolean.TRUE)) {
            String str = BtmPageRecorder.LIZ;
            PageInfoStack pageInfoStackLJIIIIZZ = BtmPageRecorder.LJIIIIZZ(obj);
            if (pageInfoStackLJIIIIZZ != null) {
                pageInfoStackLJIIIIZZ.setUserVisibleHint(null);
                return;
            }
            return;
        }
        ALogger.INSTANCE.btmLayer1("BtmManualLifecycleCallbackV2_setUserVisibleHint", false, new ALambdaS11S1010000_4(obj.getClass().getName(), z, 0));
        String str2 = BtmPageRecorder.LIZ;
        PageInfoStack pageInfoStackLJIIIIZZ2 = BtmPageRecorder.LJIIIIZZ(obj);
        if (pageInfoStackLJIIIIZZ2 != null) {
            pageInfoStackLJIIIIZZ2.setUserVisibleHint(Boolean.valueOf(z));
        }
    }

    @Override // com.bytedance.android.btm.api.BtmPageLifecycle
    public final void onPageShow(Object obj, Boolean bool, PageShowParams pageShowParams) {
        LIZ(obj, bool, pageShowParams, false);
    }

    @Override // com.bytedance.android.btm.api.BtmPageLifecycle
    public final void onPageHide(Object obj, Boolean bool, PageHideParams pageHideParams) {
        boolean reuse;
        PauseFuncOrigin pauseFuncOrigin;
        if (BtmSetting.LIZLLL.LIZIZ().LJ() != 1) {
            return;
        }
        if (obj == null) {
            ALogger.INSTANCE.btmLayer1("BtmManualLifecycleCallbackV2_onPageHide", false, AFLambdaS348S0000000_50.get$arr$(146));
            return;
        }
        String name = obj.getClass().getName();
        if (pageHideParams != null) {
            reuse = pageHideParams.getReuse();
        } else {
            reuse = false;
        }
        ALogger.INSTANCE.btmLayer1("BtmManualLifecycleCallbackV2_onPageHide", false, new ALambdaS25S1110000_7(name, bool, reuse, 0));
        String str = BtmPageRecorder.LIZ;
        PageInfoStack pageInfoStackLJIIIIZZ = BtmPageRecorder.LJIIIIZZ(obj);
        if (pageInfoStackLJIIIIZZ != null) {
            pageInfoStackLJIIIIZZ.current().setReuse(reuse);
            if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
                pauseFuncOrigin = PauseFuncOrigin.ManualForward;
            } else if (Intrinsics.areEqual(bool, Boolean.FALSE)) {
                pauseFuncOrigin = PauseFuncOrigin.ManualBack;
            } else {
                pauseFuncOrigin = PauseFuncOrigin.ManualNotSure;
            }
            FilterDispatcher.LIZLLL(obj, pauseFuncOrigin);
        }
    }

    @Override // com.bytedance.android.btm.api.BtmPageLifecycle
    public final boolean setUserVisibleHintCore(Object obj, final boolean z, final boolean z2, PageShowParams pageShowParams) {
        final String name = obj.getClass().getName();
        ALogger aLogger = ALogger.INSTANCE;
        aLogger.btmUtils("BtmManualLifecycleCallbackV2_setUserVisibleHintCore", false, new Function0<String>() { // from class: com.bytedance.android.btm.impl.page.lifecycle.layer1_outer.BtmManualLifecycleCallbackV2.setUserVisibleHintCore.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ String invoke() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("fragment:");
                sb.append(name);
                sb.append(", isVisibleToUser:");
                sb.append(z);
                sb.append(", aop:");
                sb.append(z2);
                return StringBuilderCache.release(sb);
            }
        });
        if (z2 && BtmSetting.LIZLLL.LIZIZ().LIZIZ().LIZLLL() == 1) {
            return false;
        }
        if (BtmSetting.LIZLLL.LIZIZ().LIZIZ().LJJJIL() == 1) {
            if (z) {
                LIZ(obj, null, pageShowParams, true);
            }
        } else if (z && BtmSDK.INSTANCE.getPageLifecycle().getNativeState(obj) == BtmPageLifecycle.State.RESUMED) {
            if ((obj instanceof IBtmFragment) && Intrinsics.areEqual(((IBtmFragment) obj).disableUserVisibleHint(), Boolean.TRUE)) {
                aLogger.btmUtils("BtmManualLifecycleCallbackV2_setUserVisibleHintCore", false, new ALambdaS124S1000000_29(name, 0));
                return true;
            }
            LIZ(obj, null, pageShowParams, true);
            return false;
        }
        return false;
    }

    public static void LIZ(Object obj, Boolean bool, PageShowParams pageShowParams, boolean z) {
        boolean reuse;
        ResumeFuncOrigin resumeFuncOrigin;
        BtmSetting btmSetting = BtmSetting.LIZLLL;
        if (btmSetting.LIZIZ().LJ() != 1) {
            return;
        }
        if (obj == null) {
            ALogger.INSTANCE.btmLayer1("BtmManualLifecycleCallbackV2_onPageShow", false, AFLambdaS348S0000000_50.get$arr$(MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO));
            return;
        }
        String name = obj.getClass().getName();
        if (pageShowParams != null) {
            reuse = pageShowParams.getReuse();
        } else {
            reuse = false;
        }
        ALogger aLogger = ALogger.INSTANCE;
        aLogger.btmLayer1("BtmManualLifecycleCallbackV2_onPageShow", false, new ALambdaS2S1120000_7(name, bool, reuse, z, 0));
        String str = BtmPageRecorder.LIZ;
        PageInfoStack pageInfoStackLJIIIIZZ = BtmPageRecorder.LJIIIIZZ(obj);
        if (pageInfoStackLJIIIIZZ != null) {
            if (C1F0V.LIZ) {
                pageInfoStackLJIIIIZZ.current().updateShowIdIfNeed(ShowIdUpdateReason.ManualPageShow);
            }
            pageInfoStackLJIIIIZZ.current().setReuse(reuse);
            if (z) {
                resumeFuncOrigin = ResumeFuncOrigin.UserVisibleHint;
            } else if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
                resumeFuncOrigin = ResumeFuncOrigin.ManualForward;
            } else if (Intrinsics.areEqual(bool, Boolean.FALSE)) {
                resumeFuncOrigin = ResumeFuncOrigin.ManualBack;
            } else {
                resumeFuncOrigin = ResumeFuncOrigin.ManualNotSure;
            }
            ResumeFilterReason resumeFilterReasonLJ = FilterDispatcher.LJ(obj, resumeFuncOrigin);
            if (((btmSetting.LIZIZ().LIZIZ().LJJJI() == 1 && resumeFilterReasonLJ == ResumeFilterReason.PageStateDuplicate) || (btmSetting.LIZIZ().LIZIZ().LJJJI() == 2 && resumeFilterReasonLJ != null)) && reuse) {
                pageInfoStackLJIIIIZZ.current().setReuse(false);
                aLogger.btmLayer1("BtmManualLifecycleCallbackV2_onPageShow", false, AFLambdaS348S0000000_50.get$arr$(148));
            }
        }
    }
}
