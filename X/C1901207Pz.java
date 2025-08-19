package X;

import android.view.View;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.livesdk.chatroom.replay.interactionmsg.danmaku.send.PanelType;
import com.bytedance.android.livesdk.chatroom.replay.interactionmsg.danmaku.send.VSInputPanelLayout;
import com.bytedance.android.livesdk.chatroom.replay.interactionmsg.danmaku.send.presenter.SelectDanmuEmojiPresenter;
import com.bytedance.android.livesdk.chatroom.replay.interactionmsg.danmaku.send.presenter.SendDanmuMsgPresenter;
import com.bytedance.android.livesdk.chatroom.replay.interactionmsg.danmaku.send.view.StablePrefixGradientEditText;
import com.bytedance.android.livesdk.chatroom.vs_base.util.UtilityKotlinExtentionsKt;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.07Pz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1901207Pz extends LiveRecyclableWidget implements C07QK {
    public final C07QM a;
    public View b;
    public VSInputPanelLayout c;
    public final C07Q1 d;
    public final SelectDanmuEmojiPresenter e;
    public final SendDanmuMsgPresenter f;
    public final C1900707Pu g;
    public final C1900807Pv h;
    public final C07Q0 i;

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.C07QK
    public final boolean isDialogAdded() {
        return this.a.isDialogAdded();
    }

    @Override // X.C07QK
    public final VSInputPanelLayout oV() {
        VSInputPanelLayout vSInputPanelLayout = this.c;
        if (vSInputPanelLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bottomPanelContainer");
            return null;
        }
        return vSInputPanelLayout;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        super.onDestroy();
        this.a.doUnregister(this);
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        Integer num = (Integer) this.dataCenter.get("VSDanmuInputDialogRes");
        if (num != null) {
            return num.intValue();
        }
        return R.layout.__res_0x7f0d3a84;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        LJFF();
        this.d.LJFF();
        this.e.LJFF();
        this.f.LJFF();
        LJFF();
        this.i.LJFF();
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onResume() {
        super.onResume();
        final C07Q1 c07q1 = this.d;
        StablePrefixGradientEditText stablePrefixGradientEditText = c07q1.l;
        StablePrefixGradientEditText stablePrefixGradientEditText2 = null;
        if (stablePrefixGradientEditText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("etSingleLineInput");
            stablePrefixGradientEditText = null;
        }
        TimonTransmit.android_view_View_post(stablePrefixGradientEditText, new Runnable() { // from class: X.07QH
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                StablePrefixGradientEditText stablePrefixGradientEditText3 = c07q1.l;
                if (stablePrefixGradientEditText3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("etSingleLineInput");
                    stablePrefixGradientEditText3 = null;
                }
                stablePrefixGradientEditText3.requestFocus();
            }
        });
        StablePrefixGradientEditText stablePrefixGradientEditText3 = c07q1.l;
        if (stablePrefixGradientEditText3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("etSingleLineInput");
        } else {
            stablePrefixGradientEditText2 = stablePrefixGradientEditText3;
        }
        stablePrefixGradientEditText2.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: X.07QE
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z) {
                final C07Q1 c07q12 = c07q1;
                TimonTransmit.android_view_View_postDelayed(view, new Runnable() { // from class: X.07QC
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        if (!c07q12.LJIILIIL().isDialogAdded()) {
                            return;
                        }
                        VSInputPanelLayout vSInputPanelLayoutLJII = c07q12.LJII();
                        PanelType panelType = PanelType.KEYBOARD;
                        StablePrefixGradientEditText stablePrefixGradientEditText4 = c07q12.l;
                        if (stablePrefixGradientEditText4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("etSingleLineInput");
                            stablePrefixGradientEditText4 = null;
                        }
                        vSInputPanelLayoutLJII.LIZIZ(panelType, stablePrefixGradientEditText4);
                    }
                }, 100L);
                StablePrefixGradientEditText stablePrefixGradientEditText4 = c07q1.l;
                if (stablePrefixGradientEditText4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("etSingleLineInput");
                    stablePrefixGradientEditText4 = null;
                }
                stablePrefixGradientEditText4.setOnFocusChangeListener(null);
            }
        });
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        LJI(this);
        this.d.LJI(this);
        this.e.LJI(this);
        this.f.LJI(this);
        LJI(this);
        this.i.LJI(this);
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.07Pu] */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.07Pv] */
    public C1901207Pz(C07QM dialogFragment) {
        Intrinsics.checkNotNullParameter(dialogFragment, "dialogFragment");
        this.a = dialogFragment;
        this.d = new C07Q1();
        this.e = new SelectDanmuEmojiPresenter();
        this.f = new SendDanmuMsgPresenter();
        this.g = new AbstractC1901107Py() { // from class: X.07Pu
            @Override // X.AbstractC1901107Py
            public final List<String> LJIIL() {
                return null;
            }

            @Override // X.AbstractC1901107Py
            public final void LJI(C07QK view) {
                Intrinsics.checkNotNullParameter(view, "view");
                super.LJI(view);
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                C1900007Pn.LIZ(linkedHashMap);
                DataCenter dataCenter = C1900007Pn.LIZJ;
                if (dataCenter != null) {
                    C1721806hx.LIZ(dataCenter).LJ("input_comment_word_panel_show", linkedHashMap, new Object[0]);
                }
            }
        };
        this.h = new AbstractC1901107Py() { // from class: X.07Pv
            public TextView l;

            /* renamed from: m, reason: collision with root package name */
            public int f1252m = 50;

            @Override // X.AbstractC1901107Py
            public final List<String> LJIIL() {
                return CollectionsKt__CollectionsKt.mutableListOf("vsDanmuInputLength");
            }

            @Override // X.AbstractC1901107Py, androidx.lifecycle.Observer
            public final /* bridge */ /* synthetic */ void onChanged(Object obj) {
                onChanged((KVData) obj);
            }

            @Override // X.AbstractC1901107Py
            public final void LJI(C07QK view) {
                int iIntValue;
                Integer num;
                Intrinsics.checkNotNullParameter(view, "view");
                super.LJI(view);
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIIIIZZ(), R.id._1gy_res_0x7f0ab2d6);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
                this.l = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                DataCenter dataCenter = this.b;
                if (dataCenter != null && (num = (Integer) dataCenter.get("VSDanmuInputMaxInputLength")) != null) {
                    iIntValue = num.intValue();
                } else {
                    iIntValue = 50;
                }
                this.f1252m = iIntValue;
            }

            @Override // X.AbstractC1901107Py
            /* renamed from: LJIILJJIL */
            public final void onChanged(KVData kVData) {
                int iIntValue;
                if (kVData != null) {
                    String key = kVData.getKey();
                    if (key.hashCode() == 840681844 && key.equals("vsDanmuInputLength")) {
                        Integer num = (Integer) kVData.getData();
                        if (num != null) {
                            iIntValue = num.intValue();
                        } else {
                            iIntValue = 50;
                        }
                        TextView textView = null;
                        if (iIntValue <= this.f1252m) {
                            TextView textView2 = this.l;
                            if (textView2 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("textLengthIndicator");
                            } else {
                                textView = textView2;
                            }
                            UtilityKotlinExtentionsKt.LJII(textView);
                            return;
                        }
                        TextView textView3 = this.l;
                        if (textView3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("textLengthIndicator");
                            textView3 = null;
                        }
                        textView3.setText(String.valueOf(this.f1252m - iIntValue));
                        TextView textView4 = this.l;
                        if (textView4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("textLengthIndicator");
                        } else {
                            textView = textView4;
                        }
                        UtilityKotlinExtentionsKt.LJIIIZ(textView);
                    }
                }
            }
        };
        this.i = new C07Q0();
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.containerView, R.id.content_layout);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.b = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.containerView, R.id.o2i);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        VSInputPanelLayout vSInputPanelLayout = (VSInputPanelLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        Intrinsics.checkNotNullParameter(vSInputPanelLayout, "<set-?>");
        this.c = vSInputPanelLayout;
        this.dataCenter.get("VSDanmakuInputDialogCallerContext");
        this.a.doRegister(this);
    }
}
