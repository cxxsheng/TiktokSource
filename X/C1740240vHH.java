package X;

import android.content.Context;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.emoji.emojichoose.EmojiChooseParams;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0vHH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1740240vHH {
    public final ViewGroup LIZ;
    public final EmojiChooseParams LIZIZ;
    public C1739850vGe LIZJ;
    public final View LIZLLL;
    public final DmtTextView LJ;
    public final View LJFF;
    public final ImageView LJI;
    public final View LJII;
    public final View LJIIIIZZ;
    public final Context LJIIIZ;
    public int LJIIJ;
    public boolean LJIIJJI;
    public boolean LJIIL;
    public View.OnClickListener LJIILIIL;

    public final void LIZ() {
        boolean z = this.LJIIJJI;
        if (z || this.LJIIL) {
            if (z) {
                this.LJ.setVisibility(8);
            }
            if (this.LJIIL) {
                this.LJFF.setVisibility(8);
            }
            this.LIZ.setVisibility(8);
        }
    }

    public final void LIZIZ() {
        int i;
        int iIntValue;
        int i2;
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2;
        if (!this.LJIIJJI && !this.LJIIL) {
            return;
        }
        int i3 = 0;
        this.LIZ.setVisibility(0);
        boolean z = this.LJIIJJI;
        boolean z2 = this.LJIIL;
        int i4 = this.LIZJ.LIZLLL;
        int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 10, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        int iRoundToInt2 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        if (this.LJIIJ == 1) {
            C1739850vGe c1739850vGe = this.LIZJ;
            int i5 = c1739850vGe.LJ;
            int iLIZIZ = c1739850vGe.LIZIZ(this.LIZIZ.isLandscape);
            if (z && z2) {
                i2 = i5 * 3;
                iIntValue = iLIZIZ * 2;
                i3 = i2 + iIntValue + i4;
                i = (int) (((i3 - iRoundToInt) - iRoundToInt2) / 2.0f);
            } else {
                i = (int) ((i5 * 1.5d) + iLIZIZ);
                i3 = (i5 * 2) + iLIZIZ + i4;
            }
        } else {
            EmojiChooseParams emojiChooseParams = this.LIZIZ;
            if (emojiChooseParams.isEnableSendAndDeleteButtonToBigEmoji) {
                Pair<Integer, Integer> pairLIZ = this.LIZJ.LIZ(emojiChooseParams.isLandscape);
                int iIntValue2 = pairLIZ.getFirst().intValue();
                iIntValue = pairLIZ.getSecond().intValue();
                if (z && z2) {
                    i2 = iIntValue2 * 2;
                    i3 = i2 + iIntValue + i4;
                    i = (int) (((i3 - iRoundToInt) - iRoundToInt2) / 2.0f);
                } else {
                    i3 = iIntValue2 + i4;
                    i = i3 - iRoundToInt2;
                }
            } else {
                i = 0;
            }
        }
        Pair pair = new Pair(Integer.valueOf(i3), Integer.valueOf(i));
        int iIntValue3 = ((Number) pair.getFirst()).intValue();
        int iIntValue4 = ((Number) pair.getSecond()).intValue();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("resizeSendDeleteLayout,containerWidth=");
        sb.append(iIntValue3);
        sb.append(",sendDeleteWidth=");
        sb.append(iIntValue4);
        IMLog.LIZIZ("SendDeleteViewManager", StringBuilderCache.release(sb));
        if (iIntValue3 > 0 && iIntValue4 > 0) {
            ViewGroup.LayoutParams layoutParams3 = this.LIZ.getLayoutParams();
            if (layoutParams3 != null) {
                layoutParams3.width = iIntValue3;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.LIZ, layoutParams3);
            }
            if (this.LJ.getVisibility() == 0 && (layoutParams2 = this.LJ.getLayoutParams()) != null) {
                layoutParams2.width = iIntValue4;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.LJ, layoutParams2);
            }
            if (this.LJFF.getVisibility() == 0 && (layoutParams = this.LJFF.getLayoutParams()) != null) {
                layoutParams.width = iIntValue4;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.LJFF, layoutParams);
            }
        }
    }

    public final void LIZJ(boolean z) {
        if (1 != this.LIZIZ.getCallerType() && 2 != this.LIZIZ.getCallerType() && this.LIZIZ.getCallerType() != 0 && 4 != this.LIZIZ.getCallerType()) {
            return;
        }
        if (z) {
            this.LJFF.setAlpha(1.0f);
            this.LJ.setAlpha(1.0f);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.LJ, this.LJIILIIL);
            DmtTextView dmtTextView = this.LJ;
            if (dmtTextView != null) {
                GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(dmtTextView, new View.OnTouchListener() { // from class: X.07j1
                    @Override // android.view.View.OnTouchListener
                    public final boolean onTouch(View view, MotionEvent motionEvent) {
                        int action = motionEvent.getAction();
                        if (action != 0) {
                            if (action != 1 && action != 3) {
                                return false;
                            }
                            view.setAlpha(1.0f);
                            return false;
                        }
                        view.setAlpha(0.5f);
                        return false;
                    }
                });
            }
            View view = this.LJFF;
            if (view != null) {
                GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(view, new View.OnTouchListener() { // from class: X.07j1
                    @Override // android.view.View.OnTouchListener
                    public final boolean onTouch(View view2, MotionEvent motionEvent) {
                        int action = motionEvent.getAction();
                        if (action != 0) {
                            if (action != 1 && action != 3) {
                                return false;
                            }
                            view2.setAlpha(1.0f);
                            return false;
                        }
                        view2.setAlpha(0.5f);
                        return false;
                    }
                });
            }
            this.LJ.setEnabled(true);
            return;
        }
        this.LJFF.setAlpha(0.5f);
        this.LJ.setAlpha(0.5f);
        DmtTextView dmtTextView2 = this.LJ;
        if (dmtTextView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView2, null);
        }
        DmtTextView dmtTextView3 = this.LJ;
        if (dmtTextView3 != null) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(dmtTextView3, null);
        }
        View view2 = this.LJFF;
        if (view2 != null) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(view2, null);
        }
        this.LJ.setEnabled(false);
    }

    public C1740240vHH(ViewGroup layout, EmojiChooseParams params, C1739850vGe pageViewParams) {
        Intrinsics.checkNotNullParameter(layout, "layout");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(pageViewParams, "pageViewParams");
        this.LIZ = layout;
        this.LIZIZ = params;
        this.LIZJ = pageViewParams;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(layout, R.id.dvl);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.LIZLLL = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(layout, R.id.xrz);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.LJ = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(layout, R.id.flo);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.LJFF = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(layout, R.id.fuy);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.LJI = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        this.LJII = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(layout, R.id.xr0);
        this.LJIIIIZZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(layout, R.id.fux);
        this.LJIIIZ = layout.getContext();
        this.LJIIJ = -1;
    }
}
