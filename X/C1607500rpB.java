package X;

import android.animation.ValueAnimator;
import android.text.Editable;
import android.text.InputFilter;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.graphics.ColorUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.ImageUtil;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdk.chatroom.ui.VSInputPanelAttrs;
import com.bytedance.android.livesdk.chatroom.ui.VSMsgBoardInputConfig;
import com.bytedance.android.livesdk.log.LiveTraceLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rpB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1607500rpB extends AbstractC1607460rp7 {
    public FrameLayout LIZJ;
    public FrameLayout LIZLLL;
    public EditText LJ;
    public TextView LJFF;
    public HSImageView LJI;
    public View LJII;
    public View LJIIIIZZ;
    public HSImageView LJIIIZ;
    public TextView LJIIJ;
    public HSImageView LJIIJJI;
    public ImageView LJIIL;
    public TextView LJIILIIL;
    public String LJIILJJIL;
    public final float LJIILL;
    public final CopyOnWriteArrayList<TextWatcher> LJIILLIIL;
    public int LJIIZILJ;
    public final C1584740rET LJIJ;
    public final /* synthetic */ C1607490rpA LJIJI;

    @Override // X.AbstractC1607460rp7
    public final void LIZ() {
        this.LJIJI.LIZJ.clear();
        this.LJIILLIIL.clear();
    }

    public final void LIZJ() {
        ImageUtil.LJIIL(this.LJIIIZ, C1696306dq.LIZ().LIZ());
        TextView textView = this.LJIIJ;
        if (textView != null) {
            textView.setText(C1696306dq.LIZ().LIZJ());
        }
    }

    public final void LJ() {
        VSInputPanelAttrs vSInputPanelAttrsLJIIZILJ = this.LIZIZ.LJIIZILJ();
        String inputHint = null;
        if (vSInputPanelAttrsLJIIZILJ != null && vSInputPanelAttrsLJIIZILJ.getInputHint() != null) {
            TextView textView = this.LJIILIIL;
            if (textView != null) {
                VSInputPanelAttrs vSInputPanelAttrsLJIIZILJ2 = this.LIZIZ.LJIIZILJ();
                if (vSInputPanelAttrsLJIIZILJ2 != null) {
                    inputHint = vSInputPanelAttrsLJIIZILJ2.getInputHint();
                }
                textView.setText(inputHint);
                return;
            }
            return;
        }
        TextView textView2 = this.LJIILIIL;
        if (textView2 == null) {
            return;
        }
        textView2.setText(R.string.__res_0x7f11ae81);
    }

    public final void LIZIZ() {
        VSMsgBoardInputConfig msgBoardInputConfig;
        TextView textView = this.LJIILIIL;
        String inputBoxColor = null;
        if (textView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, null);
        }
        FrameLayout frameLayout = this.LIZJ;
        if (frameLayout != null) {
            UtilityKotlinExtentionsKt.LJJIFFI(frameLayout, true);
        }
        LJ();
        if (TextUtils.isEmpty(this.LJIILJJIL)) {
            AbstractC1607590rpK abstractC1607590rpK = this.LJIJI.LIZ;
            if (abstractC1607590rpK != null) {
                abstractC1607590rpK.LIZLLL(false);
            }
            TextView textView2 = this.LJIILIIL;
            if (textView2 != null) {
                UtilityKotlinExtentionsKt.LJIL(textView2);
            }
        } else {
            AbstractC1607590rpK abstractC1607590rpK2 = this.LJIJI.LIZ;
            if (abstractC1607590rpK2 != null) {
                abstractC1607590rpK2.LIZLLL(true);
            }
            TextView textView3 = this.LJIILIIL;
            if (textView3 != null) {
                UtilityKotlinExtentionsKt.LJIJI(textView3);
            }
        }
        int iLJIIJ = C1607570rpI.LJIIJ(-1, "#161823");
        View view = this.LJIIIIZZ;
        if (view != null) {
            VSInputPanelAttrs vSInputPanelAttrsLJIIZILJ = this.LIZIZ.LJIIZILJ();
            if (vSInputPanelAttrsLJIIZILJ != null && (msgBoardInputConfig = vSInputPanelAttrsLJIIZILJ.getMsgBoardInputConfig()) != null) {
                inputBoxColor = msgBoardInputConfig.getInputBoxColor();
            }
            view.setBackground(new C1892320zEZ(UtilityKotlinExtentionsKt.LJIIIZ(12), ColorUtils.setAlphaComponent(C1607570rpI.LJIIJ(iLJIIJ, inputBoxColor), 12)));
        }
        FrameLayout frameLayout2 = this.LIZLLL;
        if (frameLayout2 != null && frameLayout2.getVisibility() == 0) {
            LIZLLL(false, false, false);
        } else {
            LJFF(false, false, false);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.0rET] */
    public C1607500rpB(C1607490rpA c1607490rpA, View view, final AbstractC1607590rpK panelBridge) {
        super(view, panelBridge);
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(panelBridge, "panelBridge");
        this.LJIJI = c1607490rpA;
        this.LJIILJJIL = "";
        this.LJIILL = 15.0f;
        this.LJIILLIIL = new CopyOnWriteArrayList<>();
        this.LJIJ = new TextWatcher() { // from class: X.0rET
            @Override // android.text.TextWatcher
            public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public final void afterTextChanged(Editable editable) {
                Editable text;
                CharSequence charSequence;
                int i;
                int i2;
                EditText editText = this.a.LJ;
                if (editText != null) {
                    text = editText.getText();
                } else {
                    text = null;
                }
                this.a.LJIILJJIL = String.valueOf(text);
                if (TextUtils.isEmpty(this.a.LJIILJJIL)) {
                    panelBridge.LIZLLL(false);
                    TextView textView = this.a.LJIILIIL;
                    if (textView != null) {
                        UtilityKotlinExtentionsKt.LJIL(textView);
                    }
                } else {
                    panelBridge.LIZLLL(true);
                    TextView textView2 = this.a.LJIILIIL;
                    if (textView2 != null) {
                        UtilityKotlinExtentionsKt.LJIJI(textView2);
                    }
                }
                C1607500rpB c1607500rpB = this.a;
                EditText editText2 = c1607500rpB.LJ;
                if (editText2 != null) {
                    Editable text2 = editText2.getText();
                    if (text2 != null) {
                        charSequence = text2;
                    } else {
                        charSequence = "";
                    }
                    int trimmedLength = TextUtils.getTrimmedLength(charSequence);
                    int iMin = CameraPositionSearchWaitTime.DEFAULT;
                    C1584790rEY c1584790rEYLIZ = C1584760rEV.LIZ(CameraPositionSearchWaitTime.DEFAULT, text2, true);
                    if (c1584790rEYLIZ != null) {
                        i = c1584790rEYLIZ.LIZ;
                        trimmedLength = c1584790rEYLIZ.LIZIZ;
                    } else {
                        i = 0;
                    }
                    if (trimmedLength > 200) {
                        editText2.setFilters(new InputFilter.LengthFilter[]{new InputFilter.LengthFilter(charSequence.length())});
                        ToastUtil.centerToast(C1621630sBy.LJJIIJ(R.string.__res_0x7f119a83, Integer.valueOf(CameraPositionSearchWaitTime.DEFAULT)), 1);
                        int length = charSequence.length();
                        if (i != 0) {
                            iMin = Math.min(i, length);
                        } else {
                            Iterator<Object> it = AnonymousClass0701.LJI().LIZJ(charSequence).iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    break;
                                }
                                Object next = it.next();
                                if (next instanceof C1585140rF7) {
                                    C1585140rF7 c1585140rF7 = (C1585140rF7) next;
                                    if (c1585140rF7.LIZJ > 200 && 200 >= (i2 = c1585140rF7.LIZIZ)) {
                                        iMin = i2;
                                        break;
                                    }
                                }
                            }
                        }
                        editText2.setText(charSequence.subSequence(0, iMin));
                        try {
                            editText2.setSelection(editText2.getText().length());
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.a.li.int.int5.di.uti.vsm", "chtelen", "java/lang/Exception", ProfileManager.VERSION);
                            LiveTraceLogger liveTraceLoggerInst = LiveTraceLogger.inst();
                            StackTraceElement[] stackTrace = e.getStackTrace();
                            liveTraceLoggerInst.getClass();
                            AbstractC212611182c.LJIILJJIL(stackTrace, 6);
                        }
                        trimmedLength = iMin;
                    } else {
                        editText2.setFilters(new InputFilter[0]);
                    }
                    c1607500rpB.LJIIZILJ = trimmedLength;
                }
                if (editable != null) {
                    Iterator<TextWatcher> it2 = this.a.LJIILLIIL.iterator();
                    Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
                    while (it2.hasNext()) {
                        it2.next().afterTextChanged(editable);
                    }
                }
                C1607500rpB c1607500rpB2 = this.a;
                System.currentTimeMillis();
                c1607500rpB2.getClass();
            }
        };
        panelBridge.LJIJJ();
    }

    public final void LIZLLL(final boolean z, final boolean z2, final boolean z3) {
        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(300L);
        duration.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: X.0rpD
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator it) {
                Intrinsics.checkNotNullParameter(it, "it");
                C1607500rpB c1607500rpB = this.a;
                FrameLayout frameLayout = c1607500rpB.LIZLLL;
                if (frameLayout != null) {
                    boolean z4 = z;
                    boolean z5 = z2;
                    boolean z6 = z3;
                    ViewGroup.LayoutParams layoutParams = frameLayout.getLayoutParams();
                    Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
                    LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
                    if (z4) {
                        layoutParams2.height = (int) (C1621630sBy.LIZJ(35.0f) * it.getAnimatedFraction());
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, layoutParams2);
                        frameLayout.requestLayout();
                        HSImageView hSImageView = c1607500rpB.LJIIIZ;
                        if (hSImageView != null) {
                            hSImageView.setAlpha(it.getAnimatedFraction());
                        }
                        TextView textView = c1607500rpB.LJIIJ;
                        if (textView != null) {
                            textView.setAlpha(it.getAnimatedFraction());
                        }
                        HSImageView hSImageView2 = c1607500rpB.LJIIJJI;
                        if (hSImageView2 != null) {
                            hSImageView2.setAlpha(it.getAnimatedFraction());
                        }
                        ImageView imageView = c1607500rpB.LJIIL;
                        if (imageView != null) {
                            imageView.setAlpha(it.getAnimatedFraction());
                        }
                        UtilityKotlinExtentionsKt.LJJIFFI(frameLayout, true);
                        return;
                    }
                    float f = 1;
                    layoutParams2.height = (int) (C1621630sBy.LIZJ(35.0f) * (f - it.getAnimatedFraction()));
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, layoutParams2);
                    frameLayout.requestLayout();
                    HSImageView hSImageView3 = c1607500rpB.LJIIIZ;
                    if (hSImageView3 != null) {
                        hSImageView3.setAlpha(f - it.getAnimatedFraction());
                    }
                    TextView textView2 = c1607500rpB.LJIIJ;
                    if (textView2 != null) {
                        textView2.setAlpha(f - it.getAnimatedFraction());
                    }
                    HSImageView hSImageView4 = c1607500rpB.LJIIJJI;
                    if (hSImageView4 != null) {
                        hSImageView4.setAlpha(f - it.getAnimatedFraction());
                    }
                    ImageView imageView2 = c1607500rpB.LJIIL;
                    if (imageView2 != null) {
                        imageView2.setAlpha(f - it.getAnimatedFraction());
                    }
                    if (it.getAnimatedFraction() >= 1.0f) {
                        UtilityKotlinExtentionsKt.LJJIFFI(frameLayout, false);
                        c1607500rpB.LJFF(false, z5, z6);
                    } else {
                        UtilityKotlinExtentionsKt.LJJIFFI(frameLayout, true);
                        c1607500rpB.LJFF(true, z5, z6);
                    }
                }
            }
        });
        duration.setInterpolator(new C1628110sMQ());
        duration.start();
    }

    public final void LJFF(boolean z, boolean z2, boolean z3) {
        HSImageView hSImageView = this.LJIIIZ;
        if (hSImageView != null) {
            UtilityKotlinExtentionsKt.LJJIFFI(hSImageView, z);
        }
        TextView textView = this.LJIIJ;
        if (textView != null) {
            UtilityKotlinExtentionsKt.LJJIFFI(textView, z);
        }
        if (z) {
            HSImageView hSImageView2 = this.LJIIJJI;
            if (hSImageView2 != null) {
                UtilityKotlinExtentionsKt.LJJIFFI(hSImageView2, z3);
            }
            ImageView imageView = this.LJIIL;
            if (imageView != null) {
                UtilityKotlinExtentionsKt.LJJIFFI(imageView, z2);
                return;
            }
            return;
        }
        HSImageView hSImageView3 = this.LJIIJJI;
        if (hSImageView3 != null) {
            UtilityKotlinExtentionsKt.LJJIFFI(hSImageView3, false);
        }
        ImageView imageView2 = this.LJIIL;
        if (imageView2 == null) {
            return;
        }
        UtilityKotlinExtentionsKt.LJJIFFI(imageView2, false);
    }
}
