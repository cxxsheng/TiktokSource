package X;

import X.C0T3P;
import X.C0T3S;
import X.C1473905j4;
import X.C2325508x8;
import Y.ACListenerS53S0100000_16;
import Y.ACListenerS54S0100000_17;
import Y.ACListenerS9S0201000_16;
import Y.AComparatorS70S0000000_17;
import Y.ATListenerS623S0100000_17;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.RectF;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextPaint;
import android.text.TextWatcher;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.als.ui.UIScene;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.KeyboardUtils;
import com.ss.android.ugc.aweme.compliance.StyleRecommendTextManager;
import com.ss.android.ugc.aweme.editSticker.text.template.TextContent;
import com.ss.android.ugc.aweme.editSticker.text.view.TextSizeSlider;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.shortvideo.AVApiImpl;
import com.ss.android.ugc.aweme.shortvideo.AVChallenge;
import com.ss.android.ugc.aweme.shortvideo.network.factory.CreativeNetworkFactory;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStylePopoverFactory;
import com.ss.android.ugc.aweme.sticker.interact.animator.hashtag.HashTagMentionEditText;
import com.ss.android.ugc.aweme.sticker.interact.animator.hashtag.HashTagModule;
import com.ss.android.ugc.aweme.sticker.interact.animator.hashtag.HashTagStickerListView;
import com.ss.android.ugc.aweme.sticker.interact.animator.mention.AtFriendViewDelegate;
import com.ss.android.ugc.aweme.sticker.text.correction.TextErrorConstraintView;
import com.ss.android.ugc.aweme.textcorrection.ErrorTextDataRes;
import com.ss.android.ugc.aweme.textcorrection.TextCorrectResult;
import com.ss.android.ugc.aweme.textcorrection.TextCorrectionApi;
import com.ss.android.ugc.aweme.textcorrection.TextCorrectionResponse;
import com.ss.android.ugc.aweme.tools.infini.text.view.InfiniTextAutomaticErrorCorrectionView;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import io.reactivex.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.ALambdaS954S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.math.MathKt__MathJVMKt;
import org.json.JSONException;

/* renamed from: X.0T3P, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0T3P extends UIScene<C0T3S, C740890Sv6> implements View.OnClickListener {
    public static final int I = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    public InfiniTextAutomaticErrorCorrectionView A;
    public boolean B;
    public boolean C;
    public boolean D;
    public boolean E;
    public boolean F;
    public boolean G;
    public HashTagMentionEditText a;
    public TextSizeSlider b;
    public View c;
    public FrameLayout d;
    public TextView e;
    public ViewGroup f;
    public ImageView g;
    public ImageView h;
    public ImageView i;
    public View j;
    public HashTagStickerListView k;
    public HashTagModule l;

    /* renamed from: m, reason: collision with root package name */
    public ConstraintLayout f2277m;
    public AtFriendViewDelegate n;
    public C1636250sZY o;
    public FrameLayout p;
    public LinearLayout q;

    /* renamed from: t, reason: collision with root package name */
    public HashTagMentionEditText f2278t;
    public ImageView u;
    public ConstraintLayout v;
    public HashTagMentionEditText w;
    public ImageView x;
    public ConstraintLayout y;
    public HashTagMentionEditText z;
    public final Map<View, C1636250sZY> r = new LinkedHashMap();
    public final Map<View, HashTagModule> s = new LinkedHashMap();
    public String H = "video_edit_page";

    @Override // X.AbstractC2201941Azt, com.bytedance.scene.Scene
    public final void onDestroyView() {
        super.onDestroyView();
        TextSizeSlider textSizeSlider = this.b;
        if (textSizeSlider != null) {
            textSizeSlider.LIZIZ();
        }
    }

    public final HashTagMentionEditText LLJJJIL() {
        if (Intrinsics.areEqual(getUiStates().getState().LJIIJ, Boolean.TRUE)) {
            return this.w;
        }
        return this.a;
    }

    public final void LLJLLIL() {
        ConstraintLayout constraintLayout = this.f2277m;
        if (constraintLayout != null) {
            constraintLayout.setVisibility(8);
        }
        View view = this.j;
        if (view != null) {
            view.setVisibility(8);
        }
    }

    public final float LLJJL() {
        float fFloatValue = getUiActions().LJIIJ.invoke().getFirst().floatValue() / C706770RhA.LJIIIZ(getView().getContext());
        if (fFloatValue <= 0.0f || fFloatValue > 1.0f) {
            return 1.0f;
        }
        return fFloatValue;
    }

    public final String Na() {
        Editable text;
        Editable text2;
        if (Intrinsics.areEqual(getUiStates().getState().LJIIJ, Boolean.TRUE)) {
            HashTagMentionEditText hashTagMentionEditText = this.w;
            if (hashTagMentionEditText == null || (text2 = hashTagMentionEditText.getText()) == null) {
                return null;
            }
            return text2.toString();
        }
        HashTagMentionEditText hashTagMentionEditText2 = this.a;
        if (hashTagMentionEditText2 == null || (text = hashTagMentionEditText2.getText()) == null) {
            return null;
        }
        return text.toString();
    }

    public final void LLJJIJIIJIL() {
        String string;
        int iMeasureText;
        int length;
        HashTagMentionEditText hashTagMentionEditText = this.a;
        if (hashTagMentionEditText == null) {
            return;
        }
        CharSequence hint = hashTagMentionEditText.getHint();
        if (hint == null || (string = hint.toString()) == null) {
            string = "";
        }
        TextPaint paint = hashTagMentionEditText.getPaint();
        boolean z = false;
        if (paint != null) {
            iMeasureText = (int) paint.measureText(string);
        } else {
            iMeasureText = 0;
        }
        Editable text = hashTagMentionEditText.getText();
        if (text != null) {
            length = text.length();
        } else {
            length = 0;
        }
        int width = hashTagMentionEditText.getWidth();
        int align = hashTagMentionEditText.getAlign();
        if (align == 1 && hashTagMentionEditText.getPaddingLeft() != C1FTP.LIZ) {
            z = true;
        }
        if (iMeasureText != 0 && length == 0 && width != 0 && (align == 2 || z)) {
            int i = (width - iMeasureText) / 2;
            C1072340du1.LIZIZ(i, i, hashTagMentionEditText);
            hashTagMentionEditText.setAligin(1);
            return;
        }
        HashTagMentionEditText hashTagMentionEditText2 = this.a;
        if (hashTagMentionEditText2 != null) {
            hashTagMentionEditText2.setAligin(new C738060SqX().LIZIZ());
        }
        HashTagMentionEditText hashTagMentionEditText3 = this.a;
        if (hashTagMentionEditText3 == null) {
            return;
        }
        int i2 = C1FTP.LIZ;
        C1072340du1.LIZIZ(i2, i2, hashTagMentionEditText3);
    }

    public final void hideKeyboard() {
        if (Intrinsics.areEqual(getUiStates().getState().LJIIJ, Boolean.TRUE)) {
            HashTagMentionEditText hashTagMentionEditText = this.w;
            if (hashTagMentionEditText != null) {
                hashTagMentionEditText.clearFocus();
                KeyboardUtils.dismissKeyboard(hashTagMentionEditText);
                return;
            }
            return;
        }
        if (getUiActions().LJIILIIL.invoke().booleanValue()) {
            HashTagMentionEditText hashTagMentionEditText2 = this.f2278t;
            if (hashTagMentionEditText2 == null) {
                return;
            }
            hashTagMentionEditText2.clearFocus();
            KeyboardUtils.dismissKeyboard(hashTagMentionEditText2);
            return;
        }
        HashTagMentionEditText hashTagMentionEditText3 = this.a;
        if (hashTagMentionEditText3 == null) {
            return;
        }
        hashTagMentionEditText3.clearFocus();
        KeyboardUtils.dismissKeyboard(hashTagMentionEditText3);
    }

    public final void kZ0() {
        Boolean bool = getUiStates().getState().LJII;
        Boolean bool2 = Boolean.TRUE;
        if (!Intrinsics.areEqual(bool, bool2)) {
            HashTagMentionEditText hashTagMentionEditText = this.a;
            if (hashTagMentionEditText != null) {
                hashTagMentionEditText.setText("");
                hashTagMentionEditText.clearFocus();
            }
            HashTagMentionEditText hashTagMentionEditText2 = this.f2278t;
            if (hashTagMentionEditText2 != null) {
                hashTagMentionEditText2.setText("");
                hashTagMentionEditText2.clearFocus();
            }
        }
        HashTagMentionEditText hashTagMentionEditText3 = this.w;
        if (hashTagMentionEditText3 != null && Intrinsics.areEqual(getUiStates().getState().LJIIJ, bool2)) {
            this.D = true;
            hashTagMentionEditText3.setText("");
            hashTagMentionEditText3.clearFocus();
        }
    }

    public final void LLJJIJIL() {
        if (this.n == null) {
            String strInvoke = getUiActions().LJ.invoke();
            String strInvoke2 = getUiActions().LJFF.invoke();
            Context context = getView().getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            AtFriendViewDelegate atFriendViewDelegate = new AtFriendViewDelegate(context, null, 0, true);
            this.n = atFriendViewDelegate;
            atFriendViewDelegate.LJ(this.H);
            AtFriendViewDelegate atFriendViewDelegate2 = this.n;
            Intrinsics.checkNotNull(atFriendViewDelegate2);
            atFriendViewDelegate2.setId(ViewCompat.generateViewId());
            SceneContextHookUtil.setViewInvokePoint(atFriendViewDelegate2, "com.ss.android.ugc.aweme.tools.infini.text.InfiniEditTextPanelTopAreaScene.initMentionSearchListView()");
            atFriendViewDelegate2.setAtFriendViewCallback(new InterfaceC1385060m2P() { // from class: X.0T3V
                /* JADX WARN: Removed duplicated region for block: B:11:0x0027  */
                @Override // X.InterfaceC1385060m2P
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void LJJJJ(com.ss.android.ugc.aweme.profile.model.User r5) {
                    /*
                        r4 = this;
                        X.0T3P r3 = r4.a
                        r3.getClass()
                        boolean r0 = X.C724810SOm.LIZ()
                        r2 = 0
                        if (r0 == 0) goto L30
                        com.ss.android.ugc.aweme.sticker.interact.animator.hashtag.HashTagMentionEditText r1 = r3.LLJJJIL()
                        if (r1 == 0) goto L21
                        java.util.Map<android.view.View, X.0sZY> r0 = r3.r
                        java.util.LinkedHashMap r0 = (java.util.LinkedHashMap) r0
                        java.lang.Object r0 = r0.get(r1)
                        X.0sZY r0 = (X.C1636250sZY) r0
                    L1c:
                        if (r0 == 0) goto L21
                        r0.LIZIZ(r5)
                    L21:
                        X.0T3P r0 = r4.a
                        com.ss.android.ugc.aweme.sticker.interact.animator.mention.AtFriendViewDelegate r0 = r0.n
                        if (r0 == 0) goto L2a
                        r0.setSelectedUser(r2)
                    L2a:
                        X.0T3P r1 = r4.a
                        r0 = 0
                        r1.C = r0
                        return
                    L30:
                        X.0sZY r0 = r3.o
                        goto L1c
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C0T3V.LJJJJ(com.ss.android.ugc.aweme.profile.model.User):void");
                }
            });
            atFriendViewDelegate2.setOnMentionShowListener(new InterfaceC1385080m2R() { // from class: X.0T3b
                @Override // X.InterfaceC1385080m2R
                public final boolean LJFF() {
                    return false;
                }
            });
            atFriendViewDelegate2.LIZ(strInvoke, strInvoke2, C0T61.LIZJ(getUiActions().LJIJJLI.invoke()));
            ConstraintLayout constraintLayout = this.f2277m;
            if (constraintLayout != null) {
                constraintLayout.addView(this.n, new FrameLayout.LayoutParams(-1, -2, 80));
                ConstraintSet constraintSet = new ConstraintSet();
                constraintSet.clone(constraintLayout);
                AtFriendViewDelegate atFriendViewDelegate3 = this.n;
                Intrinsics.checkNotNull(atFriendViewDelegate3);
                constraintSet.connect(atFriendViewDelegate3.getId(), 3, R.id._2or_res_0x7f0aba5f, 4);
                AtFriendViewDelegate atFriendViewDelegate4 = this.n;
                Intrinsics.checkNotNull(atFriendViewDelegate4);
                constraintSet.connect(atFriendViewDelegate4.getId(), 4, constraintLayout.getId(), 4);
                constraintSet.applyTo(constraintLayout);
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LLJJJ(this, view);
        } else {
            OperateMonitor.onClick(view, C0T3P.class.getName());
            LLJJJ(this, view);
        }
    }

    public final String LLJLIL(String str) {
        if (getUiActions().LJIILIIL.invoke().booleanValue()) {
            return getUiActions().LJIJ.invoke();
        }
        return str;
    }

    public final void LLJLLL(boolean z) {
        ConstraintLayout constraintLayout;
        ConstraintLayout constraintLayout2;
        ImageView imageView;
        ImageView imageView2;
        TextView textView;
        ViewGroup viewGroup;
        ImageView imageView3;
        if (z) {
            Boolean bool = getUiStates().getState().LJI;
            Boolean bool2 = Boolean.TRUE;
            if (!Intrinsics.areEqual(bool, bool2) && (imageView3 = this.i) != null) {
                imageView3.setVisibility(0);
            }
            if (!Intrinsics.areEqual(getUiStates().getState().LIZLLL, bool2) && (viewGroup = this.f) != null) {
                viewGroup.setVisibility(0);
            }
            if (!Intrinsics.areEqual(getUiStates().getState().LJFF, bool2) && (textView = this.e) != null) {
                textView.setVisibility(0);
            }
            if (!Intrinsics.areEqual(getUiStates().getState().LJIIIZ, bool2)) {
                FrameLayout frameLayout = this.d;
                if (frameLayout != null) {
                    frameLayout.setVisibility(0);
                }
                InfiniTextAutomaticErrorCorrectionView infiniTextAutomaticErrorCorrectionView = this.A;
                if (infiniTextAutomaticErrorCorrectionView != null) {
                    infiniTextAutomaticErrorCorrectionView.setVisibility(0);
                }
            }
            Boolean bool3 = getUiStates().getState().LJIIL;
            Boolean bool4 = Boolean.FALSE;
            if (!Intrinsics.areEqual(bool3, bool4) && (imageView2 = this.g) != null) {
                imageView2.setVisibility(0);
            }
            if (!Intrinsics.areEqual(getUiStates().getState().LJIIJJI, bool4) && (imageView = this.h) != null) {
                imageView.setVisibility(0);
            }
            if (Intrinsics.areEqual(getUiStates().getState().LJIIIIZZ, bool2)) {
                View view = this.c;
                if (view != null) {
                    view.setVisibility(0);
                }
                TextSizeSlider textSizeSlider = this.b;
                if (textSizeSlider != null) {
                    textSizeSlider.LIZJ(100L);
                }
            }
            if (Intrinsics.areEqual(getUiStates().getState().LJIIJ, bool2) && (constraintLayout2 = this.y) != null) {
                constraintLayout2.setVisibility(0);
            }
            C693630R2o<Boolean> c693630R2o = getUiStates().getState().LJIJ;
            if (c693630R2o != null && c693630R2o.peekContent().booleanValue() && (constraintLayout = this.v) != null) {
                constraintLayout.setVisibility(0);
            }
        } else {
            FrameLayout frameLayout2 = this.d;
            if (frameLayout2 != null) {
                frameLayout2.setVisibility(8);
            }
            InfiniTextAutomaticErrorCorrectionView infiniTextAutomaticErrorCorrectionView2 = this.A;
            if (infiniTextAutomaticErrorCorrectionView2 != null) {
                infiniTextAutomaticErrorCorrectionView2.setVisibility(8);
            }
            ImageView imageView4 = this.i;
            if (imageView4 != null) {
                imageView4.setVisibility(8);
            }
            ViewGroup viewGroup2 = this.f;
            if (viewGroup2 != null) {
                viewGroup2.setVisibility(8);
            }
            TextView textView2 = this.e;
            if (textView2 != null) {
                textView2.setVisibility(8);
            }
            ImageView imageView5 = this.g;
            if (imageView5 != null) {
                imageView5.setVisibility(8);
            }
            ImageView imageView6 = this.h;
            if (imageView6 != null) {
                imageView6.setVisibility(8);
            }
            View view2 = this.c;
            if (view2 != null) {
                view2.setVisibility(8);
            }
            ConstraintLayout constraintLayout3 = this.y;
            if (constraintLayout3 != null) {
                constraintLayout3.setVisibility(8);
            }
            ConstraintLayout constraintLayout4 = this.v;
            if (constraintLayout4 != null) {
                constraintLayout4.setVisibility(8);
            }
        }
        this.G = !z;
    }

    public final void LLL(C733600SjL textTemplateSticker) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        Intrinsics.checkNotNullParameter(textTemplateSticker, "textTemplateSticker");
        if (Intrinsics.areEqual(getUiStates().getState().LJIILIIL, Boolean.FALSE)) {
            return;
        }
        RectF rectFLJJJJIZL = textTemplateSticker.LJJJJIZL();
        List<TextContent> listSortedWith = CollectionsKt___CollectionsKt.sortedWith(textTemplateSticker.L.LIZIZ.getTextList(), new AComparatorS70S0000000_17(24));
        FrameLayout frameLayout = this.p;
        if (frameLayout == null) {
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(frameLayout);
        float fLJJJJZI = textTemplateSticker.LJJJJZI();
        for (TextContent textContent : listSortedWith) {
            float width = textContent.getWidth() * fLJJJJZI;
            float height = textContent.getHeight() * fLJJJJZI;
            View view = new View(frameLayout.getContext());
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) width, (int) height);
            layoutParams.leftMargin = (int) (textContent.getMarginLeft() * fLJJJJZI);
            layoutParams.topMargin = (int) (textContent.getMarginTop() * fLJJJJZI);
            frameLayout.addView(view, layoutParams);
            frameLayout.setClipToPadding(false);
            float f = 1;
            frameLayout.setPadding(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        }
        if (frameLayout.getChildCount() <= 1) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(frameLayout, new ACListenerS53S0100000_16(this, 130));
        } else {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(frameLayout, null);
            int childCount = frameLayout.getChildCount();
            for (int i = 0; i < childCount; i++) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(frameLayout, i), new ACListenerS9S0201000_16(this, i, textTemplateSticker, 12));
            }
        }
        ViewGroup.LayoutParams layoutParams2 = frameLayout.getLayoutParams();
        if ((layoutParams2 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2) != null) {
            float fWidth = rectFLJJJJIZL.width();
            float fHeight = rectFLJJJJIZL.height();
            Float f2 = getUiStates().getState().LJJI;
            if (f2 != null) {
                float fFloatValue = f2.floatValue();
                marginLayoutParams.bottomMargin = (int) ((getUiActions().LJIIJ.invoke().getSecond().floatValue() * (1 - fFloatValue)) / 2.0f);
                fWidth *= fFloatValue;
                fHeight *= fFloatValue;
            }
            marginLayoutParams.width = (int) fWidth;
            marginLayoutParams.height = (int) fHeight;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, marginLayoutParams);
            if (marginLayoutParams.width == 0) {
                frameLayout.setVisibility(8);
            } else {
                frameLayout.setVisibility(0);
            }
        }
    }

    public final void LLJZIJLIL(String str, boolean z) throws Resources.NotFoundException {
        if (z) {
            HashTagMentionEditText hashTagMentionEditText = this.a;
            if (hashTagMentionEditText != null) {
                if (str == null) {
                    str = getResources().getString(R.string.__res_0x7f11719a);
                    Intrinsics.checkNotNullExpressionValue(str, "getString(...)");
                }
                hashTagMentionEditText.setHint((CharSequence) str);
            }
        } else {
            HashTagMentionEditText hashTagMentionEditText2 = this.a;
            if (hashTagMentionEditText2 != null) {
                hashTagMentionEditText2.setHint((CharSequence) "");
            }
        }
        LLJJIJIIJIL();
    }

    public static void LLJJJ(C0T3P c0t3p, View view) {
        Integer numValueOf;
        Float fValueOf;
        Float fValueOf2;
        Float fValueOf3;
        HashTagMentionEditText hashTagMentionEditTextLLJJJIL;
        c0t3p.getClass();
        String simpleName = null;
        if (view != null && (numValueOf = Integer.valueOf(view.getId())) != null) {
            if (numValueOf.intValue() == R.id.lr9) {
                c0t3p.getUiActions().LIZIZ.invoke();
            } else if (numValueOf.intValue() == R.id.lr__res_0x7f0a4faf) {
                c0t3p.getUiActions().LIZ.invoke(C740700Sun.LIZIZ);
            } else if (numValueOf.intValue() == R.id.lrz) {
                c0t3p.getUiActions().LIZ.invoke(C740670Suk.LIZIZ);
            } else if (numValueOf != null) {
                if (numValueOf.intValue() == R.id.lr__res_0x7f0a4fb2) {
                    ImageView imageView = c0t3p.g;
                    if (imageView != null) {
                        fValueOf3 = Float.valueOf(imageView.getAlpha());
                    } else {
                        fValueOf3 = null;
                    }
                    if (Intrinsics.areEqual(fValueOf3, 1.0f) && (hashTagMentionEditTextLLJJJIL = c0t3p.LLJJJIL()) != null) {
                        c0t3p.getUiActions().LJI.invoke();
                        Editable text = hashTagMentionEditTextLLJJJIL.getText();
                        if (text != null) {
                            text.insert(hashTagMentionEditTextLLJJJIL.getSelectionStart(), "#");
                        }
                    }
                } else if (numValueOf.intValue() == R.id.lsb) {
                    ImageView imageView2 = c0t3p.h;
                    if (imageView2 != null) {
                        fValueOf2 = Float.valueOf(imageView2.getAlpha());
                    } else {
                        fValueOf2 = null;
                    }
                    if (Intrinsics.areEqual(fValueOf2, 1.0f)) {
                        HashTagMentionEditText hashTagMentionEditTextLLJJJIL2 = c0t3p.LLJJJIL();
                        if (hashTagMentionEditTextLLJJJIL2 != null) {
                            c0t3p.getUiActions().LJI.invoke();
                            Editable text2 = hashTagMentionEditTextLLJJJIL2.getText();
                            if (text2 != null) {
                                text2.insert(hashTagMentionEditTextLLJJJIL2.getSelectionStart(), "@");
                            }
                        }
                        c0t3p.getUiActions().LJII.invoke();
                        c0t3p.B = true;
                        c0t3p.C = true;
                    }
                } else if (numValueOf.intValue() == R.id.lsc) {
                    ImageView imageView3 = c0t3p.i;
                    if (imageView3 != null) {
                        fValueOf = Float.valueOf(imageView3.getAlpha());
                    } else {
                        fValueOf = null;
                    }
                    if (Intrinsics.areEqual(fValueOf, 1.0f)) {
                        c0t3p.LLJLLL(false);
                        String strNa = c0t3p.Na();
                        if (strNa == null) {
                            strNa = "";
                        }
                        if (c0t3p.getUiActions().LJIIL.invoke(strNa).booleanValue()) {
                            c0t3p.hideKeyboard();
                        }
                    }
                } else if (numValueOf.intValue() == R.id._0de_res_0x7f0aabee) {
                    c0t3p.getUiActions().LIZ.invoke(C740700Sun.LIZIZ);
                }
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(c0t3p.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.tex.InfiniEditTextPanelTopAreaScene", "com_ss_android_ugc_aweme_tools_infini_text_InfiniEditTextPanelTopAreaScene_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // com.bytedance.scene.Scene
    public final void onViewCreated(View view, Bundle bundle) throws JSONException {
        ViewGroup.LayoutParams layoutParams;
        TextView textView;
        TextView textView2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        Activity activityLIZ;
        HashTagMentionEditText hashTagMentionEditText;
        HashTagMentionEditText hashTagMentionEditText2;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        HashTagMentionEditText hashTagMentionEditText3 = (HashTagMentionEditText) findViewById(R.id.lsa);
        this.a = hashTagMentionEditText3;
        if (hashTagMentionEditText3 != null) {
            hashTagMentionEditText3.setFontSize(C740940SvB.LIZ);
        }
        HashTagMentionEditText hashTagMentionEditText4 = this.a;
        if (hashTagMentionEditText4 != null) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(hashTagMentionEditText4, new ATListenerS623S0100000_17(this, 9));
        }
        HashTagMentionEditText hashTagMentionEditText5 = this.a;
        if (hashTagMentionEditText5 != null) {
            hashTagMentionEditText5.addTextChangedListener(new TextWatcher() { // from class: com.ss.android.ugc.aweme.tools.infini.text.InfiniEditTextPanelTopAreaScene$initView$2
                @Override // android.text.TextWatcher
                public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                }

                @Override // android.text.TextWatcher
                public final void afterTextChanged(Editable editable) {
                    final InfiniTextAutomaticErrorCorrectionView infiniTextAutomaticErrorCorrectionView;
                    C0T3P c0t3p = this.a;
                    if (!c0t3p.C && (infiniTextAutomaticErrorCorrectionView = c0t3p.A) != null) {
                        String strValueOf = String.valueOf(editable);
                        String strLIZIZ = AVApiImpl.LIZ().LIZIZ();
                        Intrinsics.checkNotNullExpressionValue(strLIZIZ, "getAPI_URL_PREFIX_SI(...)");
                        TextCorrectionApi textCorrectionApi = (TextCorrectionApi) CreativeNetworkFactory.LIZ(strLIZIZ, TextCorrectionApi.class, 1112, null);
                        String strLIZJ = C2325508x8.LIZJ(new String[]{strValueOf});
                        Intrinsics.checkNotNullExpressionValue(strLIZJ, "toJson(...)");
                        textCorrectionApi.getErrorText(strLIZJ, ProfileManager.VERSION, 1).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Observer<TextCorrectionResponse>() { // from class: X.0liy
                            @Override // io.reactivex.Observer
                            public final void onComplete() {
                            }

                            @Override // io.reactivex.Observer
                            public final void onSubscribe(Disposable d) {
                                Intrinsics.checkNotNullParameter(d, "d");
                            }

                            @Override // io.reactivex.Observer
                            public final void onError(Throwable e) {
                                Intrinsics.checkNotNullParameter(e, "e");
                                C418520GMl c418520GMl = C418520GMl.LIZIZ;
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("TextStickerInputLayoutV3.kt: getErrorText error: ");
                                sb.append(e.getMessage());
                                C1G59.LJI(c418520GMl, StringBuilderCache.release(sb));
                            }

                            @Override // io.reactivex.Observer
                            public final void onNext(TextCorrectionResponse textCorrectionResponse) {
                                String str;
                                TextCorrectionResponse t2 = textCorrectionResponse;
                                Intrinsics.checkNotNullParameter(t2, "t");
                                InfiniTextAutomaticErrorCorrectionView infiniTextAutomaticErrorCorrectionView2 = infiniTextAutomaticErrorCorrectionView;
                                List<String> data = t2.getData();
                                if (data != null) {
                                    str = (String) CollectionsKt___CollectionsKt.getOrNull(data, 0);
                                } else {
                                    str = null;
                                }
                                infiniTextAutomaticErrorCorrectionView2.b = (TextCorrectResult) C2325508x8.LIZ(str, TextCorrectResult.class);
                                InfiniTextAutomaticErrorCorrectionView infiniTextAutomaticErrorCorrectionView3 = infiniTextAutomaticErrorCorrectionView;
                                infiniTextAutomaticErrorCorrectionView3.k = true;
                                infiniTextAutomaticErrorCorrectionView3.getTextCorrectConfig();
                            }
                        });
                        infiniTextAutomaticErrorCorrectionView.invalidate();
                        infiniTextAutomaticErrorCorrectionView.getTextCorrectConfig();
                        infiniTextAutomaticErrorCorrectionView.LIZIZ();
                        infiniTextAutomaticErrorCorrectionView.k = false;
                    }
                }

                @Override // android.text.TextWatcher
                public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                    List<ErrorTextDataRes> matches;
                    C0T3P c0t3p = this.a;
                    boolean z = false;
                    if (c0t3p.E) {
                        c0t3p.E = false;
                        return;
                    }
                    c0t3p.LLJJIJIIJIL();
                    if (charSequence != null && charSequence.length() != 0) {
                        C0T3P c0t3p2 = this.a;
                        C1473905j4.LJ(c0t3p2.i, new ALambdaS847S0100000_16(c0t3p2, 1065));
                        ImageView imageView = this.a.i;
                        if (imageView != null) {
                            imageView.setAlpha(1.0f);
                        }
                    } else {
                        C0T3P c0t3p3 = this.a;
                        C1473905j4.LJ(c0t3p3.i, new ALambdaS847S0100000_16(c0t3p3, 1064));
                        ImageView imageView2 = this.a.i;
                        if (imageView2 != null) {
                            imageView2.setAlpha(0.5f);
                        }
                    }
                    InfiniTextAutomaticErrorCorrectionView infiniTextAutomaticErrorCorrectionView = this.a.A;
                    if (infiniTextAutomaticErrorCorrectionView != null) {
                        TextCorrectResult textCorrectResult = infiniTextAutomaticErrorCorrectionView.b;
                        if (textCorrectResult != null && (matches = textCorrectResult.getMatches()) != null) {
                            for (ErrorTextDataRes errorTextDataRes : matches) {
                                if (i <= errorTextDataRes.getOffset()) {
                                    errorTextDataRes.setOffset((errorTextDataRes.getOffset() + i3) - i2);
                                }
                            }
                        }
                        if (i2 == 1 && i3 == 0) {
                            z = true;
                        }
                        infiniTextAutomaticErrorCorrectionView.j = z;
                    }
                }
            });
        }
        HashTagMentionEditText hashTagMentionEditText6 = this.a;
        if (hashTagMentionEditText6 != null) {
            hashTagMentionEditText6.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: X.0Sxw
                @Override // android.view.View.OnLayoutChangeListener
                public final void onLayoutChange(View view2, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                    Editable text;
                    InfiniTextAutomaticErrorCorrectionView infiniTextAutomaticErrorCorrectionView;
                    HashTagMentionEditText hashTagMentionEditText7 = this.a.a;
                    if (hashTagMentionEditText7 != null && (text = hashTagMentionEditText7.getText()) != null && text.length() != 0 && (infiniTextAutomaticErrorCorrectionView = this.a.A) != null) {
                        infiniTextAutomaticErrorCorrectionView.getTextCorrectConfig();
                    }
                }
            });
        }
        this.c = findViewById(R.id._0dv_res_0x7f0aabff);
        FrameLayout frameLayout = (FrameLayout) findViewById(R.id.lr9);
        this.d = frameLayout;
        if (frameLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(frameLayout, this);
        }
        TextView textView3 = (TextView) findViewById(R.id.lr__res_0x7f0a4faf);
        this.e = textView3;
        if (textView3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView3, this);
        }
        ViewGroup viewGroup = (ViewGroup) findViewById(R.id.lrz);
        this.f = viewGroup;
        if (viewGroup != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewGroup, this);
        }
        ImageView imageView = (ImageView) findViewById(R.id.lr__res_0x7f0a4fb2);
        this.g = imageView;
        if (imageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, this);
        }
        C1473905j4.LJ(this.g, new ALambdaS847S0100000_16(this, 1066));
        ImageView imageView2 = (ImageView) findViewById(R.id.lsb);
        this.h = imageView2;
        if (imageView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView2, this);
        }
        C1473905j4.LJ(this.h, new ALambdaS847S0100000_16(this, 1067));
        ImageView imageView3 = (ImageView) findViewById(R.id.lsc);
        this.i = imageView3;
        if (imageView3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView3, this);
        }
        C1473905j4.LJ(this.i, new ALambdaS847S0100000_16(this, 1068));
        ViewGroup.LayoutParams layoutParams2 = getView().getLayoutParams();
        Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) layoutParams2;
        layoutParams3.topMargin = C706770RhA.LJIILIIL(getView().getContext());
        View view2 = getView();
        if (view2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, layoutParams3);
        }
        this.p = (FrameLayout) findViewById(R.id._37e_res_0x7f0ac3a0);
        this.q = (LinearLayout) findViewById(R.id.lr_);
        View viewFindViewById = findViewById(R.id.cl_hashtag_sug_tab_parent);
        this.j = viewFindViewById;
        if (viewFindViewById != null) {
            final TextView textView4 = (TextView) findViewById(R.id._2ez_res_0x7f0ab8d0);
            if (textView4 != null) {
                textView4.setText(StyleRecommendTextManager.LIZ(5));
            }
            HashTagStickerListView hashTagStickerListView = (HashTagStickerListView) findViewById(R.id.kii);
            this.k = hashTagStickerListView;
            if (hashTagStickerListView != null) {
                hashTagStickerListView.setOnHashTagTitleShowListener(new InterfaceC744820T3l() { // from class: X.0T3Y
                    @Override // X.InterfaceC744820T3l
                    public final void onShow(boolean z) {
                        int i;
                        TextView textView5 = textView4;
                        if (textView5 != null) {
                            if (z) {
                                i = 0;
                            } else {
                                i = 4;
                            }
                            textView5.setVisibility(i);
                        }
                    }
                });
            }
            HashTagStickerListView hashTagStickerListView2 = this.k;
            if (hashTagStickerListView2 != null) {
                hashTagStickerListView2.setCommonMobParams(getUiStates().getState().LJIJJ);
            }
            HashTagStickerListView hashTagStickerListView3 = this.k;
            if (hashTagStickerListView3 != null) {
                hashTagStickerListView3.setOnHashTagItemClickListener(new C0U3E<C0U4F>() { // from class: X.0T3U
                    @Override // X.C0U3E
                    public final void LJJII(View view3, int i, C0U4F c0u4f) {
                        HashTagModule hashTagModule;
                        if (c0u4f != null && c0u4f.LIZ != null) {
                            C0T3P c0t3p = this.a;
                            c0t3p.getClass();
                            if (C724810SOm.LIZ()) {
                                HashTagMentionEditText hashTagMentionEditTextLLJJJIL = c0t3p.LLJJJIL();
                                if (hashTagMentionEditTextLLJJJIL != null) {
                                    hashTagModule = (HashTagModule) ((LinkedHashMap) c0t3p.s).get(hashTagMentionEditTextLLJJJIL);
                                } else {
                                    return;
                                }
                            } else {
                                hashTagModule = c0t3p.l;
                            }
                            if (hashTagModule != null) {
                                AVChallenge aVChallenge = c0u4f.LIZ;
                                Intrinsics.checkNotNullExpressionValue(aVChallenge, "getChallenge(...)");
                                hashTagModule.LIZ(aVChallenge);
                            }
                        }
                    }
                });
            }
            HashTagStickerListView hashTagStickerListView4 = this.k;
            if (hashTagStickerListView4 != null) {
                hashTagStickerListView4.setOnHashTagCanShowListener(new C0U3G() { // from class: X.0T3W
                    @Override // X.C0U3G
                    public final boolean LJIIIZ() {
                        return !this.a.getUiActions().LJIIIZ.invoke().booleanValue();
                    }
                });
            }
            C738400Sr5 c738400Sr5LIZLLL = C738390Sr4.LIZLLL(getUiActions().LJIJJLI.invoke());
            HashTagStickerListView hashTagStickerListView5 = this.k;
            if (hashTagStickerListView5 != null) {
                hashTagStickerListView5.d = new ALambdaS848S0100000_17(c738400Sr5LIZLLL, 849);
            }
            HashTagStickerListView hashTagStickerListView6 = this.k;
            if (hashTagStickerListView6 != null) {
                hashTagStickerListView6.setVisibility(0);
            }
        }
        this.f2277m = (ConstraintLayout) findViewById(R.id.cl_mention_sug_tab_parent);
        this.v = (ConstraintLayout) findViewById(R.id._0d__res_0x7f0aac11);
        this.f2278t = (HashTagMentionEditText) findViewById(R.id._0ea_res_0x7f0aac12);
        this.u = (ImageView) findViewById(R.id._0d__res_0x7f0aac10);
        HashTagMentionEditText hashTagMentionEditText7 = this.f2278t;
        if (hashTagMentionEditText7 != null) {
            hashTagMentionEditText7.addTextChangedListener(new TextWatcher() { // from class: X.0Qao
                @Override // android.text.TextWatcher
                public final void afterTextChanged(Editable editable) {
                }

                @Override // android.text.TextWatcher
                public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                }

                @Override // android.text.TextWatcher
                public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                    Editable text;
                    float f;
                    String string;
                    int selectionStart;
                    C0T3P c0t3p = this.a;
                    int length = 0;
                    if (!c0t3p.D) {
                        Function3<String, Integer, Integer, Unit> function3 = c0t3p.getUiActions().LJIILL;
                        if (charSequence == null || (string = charSequence.toString()) == null) {
                            string = "";
                        }
                        C0T3P c0t3p2 = this.a;
                        HashTagMentionEditText hashTagMentionEditText8 = c0t3p2.f2278t;
                        if (hashTagMentionEditText8 != null) {
                            selectionStart = hashTagMentionEditText8.getSelectionStart();
                        } else {
                            selectionStart = 0;
                        }
                        c0t3p2.getClass();
                        int i4 = i3 - i2;
                        if (i4 >= 0) {
                            selectionStart -= i3;
                        }
                        Integer numValueOf = Integer.valueOf(selectionStart);
                        this.a.getClass();
                        function3.invoke(string, numValueOf, Integer.valueOf(i4));
                        C0T3P c0t3p3 = this.a;
                        c0t3p3.E = true;
                        HashTagMentionEditText hashTagMentionEditText9 = c0t3p3.a;
                        if (hashTagMentionEditText9 != null) {
                            hashTagMentionEditText9.setText(charSequence);
                        }
                    }
                    C0T3P c0t3p4 = this.a;
                    c0t3p4.D = false;
                    HashTagMentionEditText hashTagMentionEditText10 = c0t3p4.a;
                    if (hashTagMentionEditText10 != null) {
                        text = hashTagMentionEditText10.getText();
                    } else {
                        text = null;
                    }
                    String strLLJLIL = c0t3p4.LLJLIL(String.valueOf(text));
                    if (strLLJLIL != null) {
                        length = strLLJLIL.length();
                    }
                    ImageView imageView4 = this.a.i;
                    if (imageView4 != null) {
                        if (length == 0) {
                            f = 0.5f;
                        } else {
                            f = 1.0f;
                        }
                        imageView4.setAlpha(f);
                    }
                }
            });
        }
        ImageView imageView4 = this.u;
        if (imageView4 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView4, new ACListenerS53S0100000_16(this, 131));
        }
        this.y = (ConstraintLayout) findViewById(R.id._0dh_res_0x7f0aabf1);
        this.w = (HashTagMentionEditText) findViewById(R.id._0dg_res_0x7f0aabf0);
        this.x = (ImageView) findViewById(R.id._0de_res_0x7f0aabee);
        if (C724810SOm.LIZ() && (hashTagMentionEditText2 = this.w) != null) {
            hashTagMentionEditText2.setLineSpacing(C427150GiE.LIZ(2.0d), 1.0f);
        }
        ImageView imageView5 = this.x;
        if (imageView5 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView5, this);
        }
        if (C2268221DjV.LIZ().LJJLIIIJLJLI().enableFontScaleModeInCamera() && (hashTagMentionEditText = this.w) != null) {
            hashTagMentionEditText.setTextSize(1, 14.95f);
        }
        HashTagMentionEditText hashTagMentionEditText8 = this.w;
        if (hashTagMentionEditText8 != null) {
            hashTagMentionEditText8.addTextChangedListener(new TextWatcher() { // from class: X.0Sv7
                @Override // android.text.TextWatcher
                public final void afterTextChanged(Editable editable) {
                }

                @Override // android.text.TextWatcher
                public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                }

                /* JADX WARN: Removed duplicated region for block: B:26:0x0064  */
                /* JADX WARN: Removed duplicated region for block: B:28:0x0068 A[PHI: r5
                  0x0068: PHI (r5v3 java.lang.String) = (r5v0 java.lang.String), (r5v4 java.lang.String) binds: [B:27:0x0066, B:25:0x0062] A[DONT_GENERATE, DONT_INLINE]] */
                /* JADX WARN: Removed duplicated region for block: B:72:0x0124  */
                /* JADX WARN: Removed duplicated region for block: B:74:0x013a A[PHI: r5
                  0x013a: PHI (r5v1 java.lang.String) = (r5v0 java.lang.String), (r5v3 java.lang.String), (r5v3 java.lang.String) binds: [B:27:0x0066, B:29:0x006c, B:31:0x0072] A[DONT_GENERATE, DONT_INLINE]] */
                @Override // android.text.TextWatcher
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void onTextChanged(java.lang.CharSequence r8, int r9, int r10, int r11) {
                    /*
                        Method dump skipped, instructions count: 351
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C740900Sv7.onTextChanged(java.lang.CharSequence, int, int, int):void");
                }
            });
        }
        HashTagMentionEditText hashTagMentionEditText9 = this.w;
        if (hashTagMentionEditText9 != null) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(hashTagMentionEditText9, new ATListenerS623S0100000_17(this, 8));
        }
        HashTagMentionEditText hashTagMentionEditText10 = (HashTagMentionEditText) findViewById(R.id.lr__res_0x7f0a4fb1);
        this.z = hashTagMentionEditText10;
        InterfaceC1386040m3z interfaceC1386040m3zLIZ = null;
        if (hashTagMentionEditText10 != null) {
            layoutParams = hashTagMentionEditText10.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.width = (int) getUiActions().LJIIJ.invoke().getFirst().floatValue();
            }
        } else {
            layoutParams = null;
        }
        HashTagMentionEditText hashTagMentionEditText11 = this.z;
        if (hashTagMentionEditText11 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(hashTagMentionEditText11, layoutParams);
        }
        TextSizeSlider textSizeSlider = (TextSizeSlider) findViewById(R.id._0du_res_0x7f0aabfe);
        if (textSizeSlider != null) {
            textSizeSlider.setAttachToRight(true);
            if (C739640St5.LIZ(getUiActions().LJIJJLI.invoke(), getUiActions().LJJI.invoke().booleanValue()) && C734840SlL.LIZ()) {
                HashTagMentionEditText hashTagMentionEditText12 = this.z;
                InterfaceC2182161ALr interfaceC2182161ALr = new InterfaceC2182161ALr() { // from class: X.0T3T
                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Removed duplicated region for block: B:8:0x0017  */
                    @Override // X.InterfaceC2182161ALr
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final void LIZ(float r12) {
                        /*
                            r11 = this;
                            X.0T3P r0 = r11.LIZ
                            com.ss.android.ugc.aweme.sticker.interact.animator.hashtag.HashTagMentionEditText r0 = r0.a
                            r10 = 0
                            if (r0 == 0) goto L17
                            com.ss.android.ugc.aweme.editSticker.text.bean.TextStickerTextWrap r1 = X.C744300T1l.LIZLLL(r10, r0)
                            boolean r0 = r1.isValid()
                            if (r0 == 0) goto L17
                            java.util.List r3 = X.C744300T1l.LJIILL(r1)
                            if (r3 != 0) goto L8f
                        L17:
                            X.0T3P r2 = r11.LIZ
                            r2.getClass()
                            java.util.ArrayList r3 = new java.util.ArrayList
                            r3.<init>()
                            com.ss.android.ugc.aweme.sticker.interact.animator.hashtag.HashTagMentionEditText r0 = r2.z
                            if (r0 == 0) goto L7d
                            android.text.Editable r0 = r0.getText()
                        L29:
                            java.lang.String r9 = java.lang.String.valueOf(r0)
                            com.ss.android.ugc.aweme.sticker.interact.animator.hashtag.HashTagMentionEditText r0 = r2.z
                            if (r0 == 0) goto L35
                            android.text.TextPaint r10 = r0.getPaint()
                        L35:
                            java.lang.String r0 = "null cannot be cast to non-null type android.text.TextPaint"
                            kotlin.jvm.internal.Intrinsics.checkNotNull(r10, r0)
                            com.ss.android.ugc.aweme.sticker.interact.animator.hashtag.HashTagMentionEditText r0 = r2.z
                            r8 = 0
                            if (r0 == 0) goto L7b
                            int r1 = r0.getPaddingLeft()
                        L43:
                            com.ss.android.ugc.aweme.sticker.interact.animator.hashtag.HashTagMentionEditText r0 = r2.z
                            if (r0 == 0) goto L79
                            int r7 = r0.getWidth()
                            int r0 = r1 * 2
                            int r7 = r7 - r0
                        L4e:
                            r6 = 0
                            r5 = 0
                        L50:
                            int r0 = r9.length()
                            java.lang.String r4 = "substring(...)"
                            if (r8 >= r0) goto L7f
                            int r0 = r9.codePointAt(r8)
                            int r2 = java.lang.Character.charCount(r0)
                            int r2 = r2 + r8
                            float r1 = r10.measureText(r9, r8, r2)
                            float r6 = r6 + r1
                            float r0 = (float) r7
                            int r0 = (r6 > r0 ? 1 : (r6 == r0 ? 0 : -1))
                            if (r0 <= 0) goto L77
                            java.lang.String r0 = r9.substring(r5, r8)
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r4)
                            r3.add(r0)
                            r5 = r8
                            r6 = r1
                        L77:
                            r8 = r2
                            goto L50
                        L79:
                            r7 = 0
                            goto L4e
                        L7b:
                            r1 = 0
                            goto L43
                        L7d:
                            r0 = r10
                            goto L29
                        L7f:
                            int r0 = r9.length()
                            if (r5 >= r0) goto L8f
                            java.lang.String r0 = r9.substring(r5)
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r4)
                            r3.add(r0)
                        L8f:
                            boolean r0 = r3.isEmpty()
                            r0 = r0 ^ 1
                            if (r0 == 0) goto La8
                            X.0T3P r0 = r11.LIZ
                            java.lang.Object r0 = r0.getUiActions()
                            X.0Sv6 r0 = (X.C740890Sv6) r0
                            kotlin.jvm.functions.Function2<java.util.List<java.lang.String>, java.lang.Float, kotlin.Unit> r1 = r0.LJIIZILJ
                            java.lang.Float r0 = java.lang.Float.valueOf(r12)
                            r1.invoke(r3, r0)
                        La8:
                            return
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C0T3T.LIZ(float):void");
                    }
                };
                textSizeSlider.f.LIZIZ(0, hashTagMentionEditText12, true);
                C2182111ALm c2182111ALm = textSizeSlider.f;
                c2182111ALm.getClass();
                c2182111ALm.LIZJ = interfaceC2182161ALr;
                textSizeSlider.g = hashTagMentionEditText12;
            } else {
                TextSizeSlider.LJFF(textSizeSlider, this.a, 6);
            }
            textSizeSlider.setMobCallback(new ALambdaS954S0100000_17(this, 89));
        } else {
            textSizeSlider = null;
        }
        this.b = textSizeSlider;
        this.A = (InfiniTextAutomaticErrorCorrectionView) findViewById(R.id._0bq_res_0x7f0aaba8);
        if (C739640St5.LIZ(getUiActions().LJIJJLI.invoke(), getUiActions().LJJI.invoke().booleanValue())) {
            InfiniTextAutomaticErrorCorrectionView infiniTextAutomaticErrorCorrectionView = this.A;
            if (infiniTextAutomaticErrorCorrectionView != null) {
                infiniTextAutomaticErrorCorrectionView.setVisibility(8);
            }
        } else {
            InfiniTextAutomaticErrorCorrectionView infiniTextAutomaticErrorCorrectionView2 = this.A;
            if (infiniTextAutomaticErrorCorrectionView2 != null) {
                infiniTextAutomaticErrorCorrectionView2.setEditText(this.a);
            }
            final InfiniTextAutomaticErrorCorrectionView infiniTextAutomaticErrorCorrectionView3 = this.A;
            if (infiniTextAutomaticErrorCorrectionView3 != null) {
                infiniTextAutomaticErrorCorrectionView3.c = (TextErrorConstraintView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(infiniTextAutomaticErrorCorrectionView3, R.id._0bp_res_0x7f0aaba7);
                View viewInflate = LayoutInflater.from(infiniTextAutomaticErrorCorrectionView3.getContext()).inflate(R.layout.__res_0x7f0d0f4a, (ViewGroup) null);
                infiniTextAutomaticErrorCorrectionView3.f = viewInflate;
                if (viewInflate != null) {
                    textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.uav);
                } else {
                    textView = null;
                }
                infiniTextAutomaticErrorCorrectionView3.g = textView;
                View view3 = infiniTextAutomaticErrorCorrectionView3.f;
                if (view3 != null) {
                    textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.uaw);
                } else {
                    textView2 = null;
                }
                infiniTextAutomaticErrorCorrectionView3.h = textView2;
                View view4 = infiniTextAutomaticErrorCorrectionView3.f;
                if (view4 != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.ua1);
                } else {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
                }
                infiniTextAutomaticErrorCorrectionView3.i = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                if (infiniTextAutomaticErrorCorrectionView3.f != null) {
                    Context context = infiniTextAutomaticErrorCorrectionView3.getContext();
                    if (context != null && (activityLIZ = C421590GYg.LIZ(context)) != null) {
                        C1386130m48 c1386130m48 = new C1386130m48();
                        C1386110m46 c1386110m46 = c1386130m48.LIZ;
                        c1386110m46.LIZLLL = false;
                        c1386110m46.LJJII = true;
                        View view5 = infiniTextAutomaticErrorCorrectionView3.f;
                        Intrinsics.checkNotNull(view5);
                        c1386130m48.LIZLLL(view5);
                        C1386110m46 c1386110m462 = c1386130m48.LIZ;
                        c1386110m462.LJFF = false;
                        c1386110m462.LJIIZILJ = false;
                        c1386110m462.LJ = true;
                        c1386110m462.LJJ = new InterfaceC1386190m4E() { // from class: X.0T3Z
                            @Override // X.InterfaceC1386190m4E
                            public final void bubbleDismiss() {
                                infiniTextAutomaticErrorCorrectionView3.LIZIZ();
                            }
                        };
                        c1386110m462.LJJI = new InterfaceC1386200m4F() { // from class: X.0T3a
                            @Override // X.InterfaceC1386200m4F
                            public final void bubbleShow() {
                                infiniTextAutomaticErrorCorrectionView3.getClass();
                            }
                        };
                        interfaceC1386040m3zLIZ = CreativeStylePopoverFactory.LIZ(activityLIZ, 1028, c1386130m48);
                    }
                    infiniTextAutomaticErrorCorrectionView3.e = interfaceC1386040m3zLIZ;
                }
                TextView textView5 = infiniTextAutomaticErrorCorrectionView3.g;
                if (textView5 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView5, new ACListenerS54S0100000_17(infiniTextAutomaticErrorCorrectionView3, 65));
                }
                TextView textView6 = infiniTextAutomaticErrorCorrectionView3.h;
                if (textView6 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView6, new ACListenerS54S0100000_17(infiniTextAutomaticErrorCorrectionView3, 66));
                }
            }
        }
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.text.InfiniEditTextPanelTopAreaScene$initEvent$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C0T3S) obj).LJ;
            }
        }, null, new ALambdaS902S0100000_18(this, 773), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.text.InfiniEditTextPanelTopAreaScene$initEvent$3
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C0T3S) obj).LIZ;
            }
        }, null, new ALambdaS901S0100000_17(this, 745), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.text.InfiniEditTextPanelTopAreaScene$initEvent$5
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C0T3S) obj).LIZJ;
            }
        }, null, new ALambdaS900S0100000_16(this, 1136), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.text.InfiniEditTextPanelTopAreaScene$initEvent$7
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C0T3S) obj).LIZIZ;
            }
        }, null, new ALambdaS900S0100000_16(this, 1137), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.text.InfiniEditTextPanelTopAreaScene$initEvent$9
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C0T3S) obj).LIZLLL;
            }
        }, null, new ALambdaS901S0100000_17(this, 730), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.text.InfiniEditTextPanelTopAreaScene$initEvent$11
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C0T3S) obj).LJFF;
            }
        }, null, new ALambdaS901S0100000_17(this, 731), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.text.InfiniEditTextPanelTopAreaScene$initEvent$13
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C0T3S) obj).LJII;
            }
        }, null, new ALambdaS900S0100000_16(this, 1132), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.text.InfiniEditTextPanelTopAreaScene$initEvent$15
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C0T3S) obj).LJIIIIZZ;
            }
        }, null, new ALambdaS901S0100000_17(this, 732), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.text.InfiniEditTextPanelTopAreaScene$initEvent$17
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C0T3S) obj).LJIIIZ;
            }
        }, null, new ALambdaS901S0100000_17(this, 733), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.text.InfiniEditTextPanelTopAreaScene$initEvent$19
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C0T3S) obj).LJI;
            }
        }, null, new ALambdaS900S0100000_16(this, 1133), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.text.InfiniEditTextPanelTopAreaScene$initEvent$21
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C0T3S) obj).LJIIJ;
            }
        }, null, new ALambdaS901S0100000_17(this, 734), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.text.InfiniEditTextPanelTopAreaScene$initEvent$23
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C0T3S) obj).LJIIJJI;
            }
        }, null, new ALambdaS901S0100000_17(this, 735), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.text.InfiniEditTextPanelTopAreaScene$initEvent$25
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C0T3S) obj).LJIIL;
            }
        }, null, new ALambdaS901S0100000_17(this, 736), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.text.InfiniEditTextPanelTopAreaScene$initEvent$27
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C0T3S) obj).LJIILJJIL;
            }
        }, null, new ALambdaS901S0100000_17(this, 737), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.text.InfiniEditTextPanelTopAreaScene$initEvent$29
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C0T3S) obj).LJIILL;
            }
        }, null, new ALambdaS901S0100000_17(this, 738), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.text.InfiniEditTextPanelTopAreaScene$initEvent$31
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C0T3S) obj).LJIILLIIL;
            }
        }, null, new ALambdaS900S0100000_16(this, 1134), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.text.InfiniEditTextPanelTopAreaScene$initEvent$33
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C0T3S) obj).LJIIZILJ;
            }
        }, null, new ALambdaS901S0100000_17(this, 739), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.text.InfiniEditTextPanelTopAreaScene$initEvent$35
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C0T3S) obj).LJIJ;
            }
        }, null, new ALambdaS901S0100000_17(this, 740), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.text.InfiniEditTextPanelTopAreaScene$initEvent$37
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C0T3S) obj).LJIJJLI;
            }
        }, null, new ALambdaS901S0100000_17(this, 741), 2, null);
        if (C0SIO.LIZ()) {
            UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.text.InfiniEditTextPanelTopAreaScene$initEvent$39
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return ((C0T3S) obj).LJIL;
                }
            }, null, new ALambdaS901S0100000_17(this, 742), 2, null);
        }
        if (C724810SOm.LIZ()) {
            if (!C0SIO.LIZ()) {
                UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.text.InfiniEditTextPanelTopAreaScene$initEvent$41
                    @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                    public Object get(Object obj) {
                        return ((C0T3S) obj).LJIL;
                    }
                }, null, new ALambdaS900S0100000_16(this, 1135), 2, null);
            }
            UIScene.observeEvent$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.text.InfiniEditTextPanelTopAreaScene$initEvent$43
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return ((C0T3S) obj).LJJ;
                }
            }, null, new ALambdaS901S0100000_17(this, 743), 2, null);
        }
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.text.InfiniEditTextPanelTopAreaScene$initEvent$45
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C0T3S) obj).LJJIFFI);
            }
        }, null, new ALambdaS901S0100000_17(this, 744), 2, null);
        C1EHO c1eho = new C1EHO() { // from class: X.0Sx1
            @Override // X.C1EHO
            public final void LJJ() {
                this.a.getClass();
            }

            @Override // X.C1EHO
            public final boolean LJJI() {
                this.a.getClass();
                return false;
            }

            @Override // X.C1EHO
            public final boolean LJIJI() {
                return this.a.getUiActions().LJIIIZ.invoke().booleanValue();
            }

            @Override // X.C1EHO
            public final int LJIJJ() {
                return this.a.getUiActions().LIZLLL.invoke().intValue();
            }

            @Override // X.C1EHO
            public final void LJIIZILJ(String str) {
                HashTagStickerListView hashTagStickerListView7 = this.a.k;
                if (hashTagStickerListView7 != null) {
                    hashTagStickerListView7.LIZLLL(str);
                }
            }

            @Override // X.C1EHO
            public final void LJIJJLI(boolean z) {
                View view6;
                if (z) {
                    this.a.getUiActions().LJJII.invoke();
                    this.a.getUiActions().LJI.invoke();
                    View view7 = this.a.j;
                    if (view7 != null && view7.getVisibility() == 8 && (view6 = this.a.j) != null) {
                        view6.setVisibility(0);
                        return;
                    }
                    return;
                }
                View view8 = this.a.j;
                if (view8 == null) {
                    return;
                }
                view8.setVisibility(8);
            }
        };
        if (C724810SOm.LIZ()) {
            HashTagMentionEditText hashTagMentionEditText13 = this.w;
            if (hashTagMentionEditText13 != null) {
                this.s.put(hashTagMentionEditText13, new HashTagModule(hashTagMentionEditText13, c1eho));
            }
            HashTagMentionEditText hashTagMentionEditText14 = this.a;
            if (hashTagMentionEditText14 != null) {
                this.s.put(hashTagMentionEditText14, new HashTagModule(hashTagMentionEditText14, c1eho));
            }
        } else if (LLJJJIL() != null) {
            HashTagMentionEditText hashTagMentionEditTextLLJJJIL = LLJJJIL();
            Intrinsics.checkNotNull(hashTagMentionEditTextLLJJJIL);
            this.l = new HashTagModule(hashTagMentionEditTextLLJJJIL, c1eho);
        }
        InterfaceC1636270sZa interfaceC1636270sZa = new InterfaceC1636270sZa() { // from class: X.0SxC
            @Override // X.InterfaceC1636270sZa
            public final boolean LJIILIIL() {
                return this.a.B;
            }

            @Override // X.InterfaceC1636270sZa
            public final void LJJIIZ() {
                C0T3P c0t3p = this.a;
                c0t3p.B = false;
                c0t3p.C = false;
            }

            @Override // X.InterfaceC1636270sZa
            public final boolean LJIIL() {
                return this.a.getUiActions().LJIIIZ.invoke().booleanValue();
            }

            @Override // X.InterfaceC1636270sZa
            public final int LJIILJJIL() {
                return this.a.getUiActions().LIZJ.invoke().intValue();
            }

            @Override // X.InterfaceC1636270sZa
            public final void LIZIZ() {
                boolean zIsLogin;
                AtFriendViewDelegate atFriendViewDelegate;
                InterfaceC497690JWy accountService;
                C0T3P c0t3p = this.a;
                InterfaceC765020Tsv interfaceC765020TsvLIZ = C2268221DjV.LIZ();
                if (interfaceC765020TsvLIZ != null && (accountService = interfaceC765020TsvLIZ.getAccountService()) != null) {
                    zIsLogin = accountService.isLogin();
                } else {
                    zIsLogin = false;
                }
                new C420420GTt(zIsLogin);
                c0t3p.LLJJIJIL();
                if (zIsLogin && (atFriendViewDelegate = c0t3p.n) != null) {
                    atFriendViewDelegate.LIZIZ();
                }
            }

            @Override // X.InterfaceC1636270sZa
            public final void LIZ(String searchKey) {
                boolean zIsLogin;
                AtFriendViewDelegate atFriendViewDelegate;
                InterfaceC497690JWy accountService;
                Intrinsics.checkNotNullParameter(searchKey, "searchKey");
                C0T3P c0t3p = this.a;
                InterfaceC765020Tsv interfaceC765020TsvLIZ = C2268221DjV.LIZ();
                if (interfaceC765020TsvLIZ != null && (accountService = interfaceC765020TsvLIZ.getAccountService()) != null) {
                    zIsLogin = accountService.isLogin();
                } else {
                    zIsLogin = false;
                }
                new C420420GTt(zIsLogin);
                c0t3p.LLJJIJIL();
                if (zIsLogin && (atFriendViewDelegate = c0t3p.n) != null) {
                    atFriendViewDelegate.LIZLLL(null, searchKey);
                }
            }

            @Override // X.InterfaceC1636270sZa
            public final void LJIIJJI(boolean z) {
                boolean zIsLogin;
                ConstraintLayout constraintLayout;
                InterfaceC497690JWy accountService;
                InterfaceC765020Tsv interfaceC765020TsvLIZ = C2268221DjV.LIZ();
                if (interfaceC765020TsvLIZ != null && (accountService = interfaceC765020TsvLIZ.getAccountService()) != null) {
                    zIsLogin = accountService.isLogin();
                } else {
                    zIsLogin = false;
                }
                new C420420GTt(zIsLogin);
                if (!zIsLogin) {
                    return;
                }
                if (z) {
                    this.a.getUiActions().LJJIFFI.invoke();
                    this.a.getUiActions().LJI.invoke();
                    ConstraintLayout constraintLayout2 = this.a.f2277m;
                    if (constraintLayout2 != null && constraintLayout2.getVisibility() == 8 && (constraintLayout = this.a.f2277m) != null) {
                        constraintLayout.setVisibility(0);
                        return;
                    }
                    return;
                }
                ConstraintLayout constraintLayout3 = this.a.f2277m;
                if (constraintLayout3 == null) {
                    return;
                }
                constraintLayout3.setVisibility(8);
            }
        };
        if (C724810SOm.LIZ()) {
            HashTagMentionEditText hashTagMentionEditText15 = this.w;
            if (hashTagMentionEditText15 != null) {
                this.r.put(hashTagMentionEditText15, new C1636250sZY(hashTagMentionEditText15, interfaceC1636270sZa));
            }
            HashTagMentionEditText hashTagMentionEditText16 = this.a;
            if (hashTagMentionEditText16 != null) {
                this.r.put(hashTagMentionEditText16, new C1636250sZY(hashTagMentionEditText16, interfaceC1636270sZa));
                return;
            }
            return;
        }
        if (LLJJJIL() == null) {
            return;
        }
        HashTagMentionEditText hashTagMentionEditTextLLJJJIL2 = LLJJJIL();
        Intrinsics.checkNotNull(hashTagMentionEditTextLLJJJIL2);
        this.o = new C1636250sZY(hashTagMentionEditTextLLJJJIL2, interfaceC1636270sZa);
    }

    @Override // X.AbstractC2201941Azt, X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final ViewGroup onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d030a, container, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        return (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
