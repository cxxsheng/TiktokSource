package X;

import Y.ACListenerS16S0200000_2;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.LLMRecommendFontAdaptExp;
import com.ss.android.ugc.aweme.feed.llm.api.LLMApi;
import com.ss.android.ugc.aweme.feed.llm.assist.PrinterTextView;
import com.ss.android.ugc.aweme.feed.llm.store.LLMBarState;
import com.ss.android.ugc.aweme.feed.llm.store.LLMEntrance;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomBaseRecWordPresenter;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1CfY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2240291CfY extends FeedBottomBaseRecWordPresenter {
    public DuxTextView A;
    public DuxTextView B;
    public PrinterTextView y;
    public View z;

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomBaseRecWordPresenter
    public final View LJJLIIIIJ() {
        return this.z;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomBaseRecWordPresenter
    public final LLMEntrance LJJLIIIJJIZ() {
        return LLMEntrance.FEEDBACK_BAR;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomBaseRecWordPresenter
    public final PrinterTextView LJJLIIJ() {
        return this.y;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomBaseRecWordPresenter
    public final String LJJLIIIJLLLLLLLZ() {
        if (LJJLIIIJJI() == LLMBarState.STATE_SHOW) {
            return "satisfaction_questionnaire";
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomBaseRecWordPresenter
    public final void LJL() {
        String content = LJJLIL(0);
        Intrinsics.checkNotNullParameter(content, "content");
        PrinterTextView printerTextViewLJJLIIJ = LJJLIIJ();
        if (printerTextViewLJJLIIJ != null) {
            printerTextViewLJJLIIJ.setText(content);
        }
        DuxTextView duxTextView = this.A;
        if (duxTextView != null) {
            duxTextView.setText(FeedBottomBaseRecWordPresenter.LJJLIIIJILLIZJL(this, 0, 0, 3));
        }
        DuxTextView duxTextView2 = this.B;
        if (duxTextView2 != null) {
            duxTextView2.setText(FeedBottomBaseRecWordPresenter.LJJLIIIJILLIZJL(this, 0, 1, 1));
        }
        View view = this.z;
        if (view != null) {
            view.setAlpha(1.0f);
        }
        View view2 = this.z;
        if (view2 != null) {
            view2.setVisibility(0);
        }
        DuxTextView duxTextView3 = this.A;
        if (duxTextView3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView3, new ACListenerS16S0200000_2(duxTextView3, this, 541));
        }
        DuxTextView duxTextView4 = this.B;
        if (duxTextView4 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView4, new ACListenerS16S0200000_2(duxTextView4, this, 542));
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomBaseRecWordPresenter
    public final void LJJLJLI() {
        super.LJJLJLI();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.vit);
        this.y = (PrinterTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.viu);
        this.z = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.vin);
        this.A = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.vis);
        this.B = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.viq);
        if (LLMRecommendFontAdaptExp.LIZ()) {
            C21620319cc c21620319cc = C21620319cc.LIZIZ;
            if (c21620319cc.LIZ()) {
                int i = C2240251CfU.LIZ[c21620319cc.LIZIZ().ordinal()];
                if (i != 1) {
                    if (i != 2 && i != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                    PrinterTextView printerTextView = this.y;
                    if (printerTextView != null) {
                        printerTextView.setTextSize(1, 15.0f);
                    }
                    DuxTextView duxTextView = this.A;
                    if (duxTextView != null) {
                        duxTextView.setTextSize(1, 14.0f);
                    }
                    DuxTextView duxTextView2 = this.B;
                    if (duxTextView2 != null) {
                        duxTextView2.setTextSize(1, 14.0f);
                        return;
                    }
                    return;
                }
                PrinterTextView printerTextView2 = this.y;
                if (printerTextView2 != null) {
                    printerTextView2.setTextSize(1, 13.0f);
                }
                DuxTextView duxTextView3 = this.A;
                if (duxTextView3 != null) {
                    duxTextView3.setTextSize(1, 12.0f);
                }
                DuxTextView duxTextView4 = this.B;
                if (duxTextView4 != null) {
                    duxTextView4.setTextSize(1, 12.0f);
                }
            }
        }
    }

    public final void LJLJL(boolean z) {
        String str;
        LJJLL("onClickUseRecWord");
        String strLJJLIIIJLLLLLLLZ = LJJLIIIJLLLLLLLZ();
        if (z) {
            str = "good";
        } else {
            str = "bad";
        }
        LJJZ(strLJJLIIIJLLLLLLLZ, str);
        FeedBottomBaseRecWordPresenter.LJJZZI(this, 0, z ? 1 : 0, 1);
        LJLJJL(LJJLIL(1), null, true);
        Aweme awemeLJJIJLIJ = LJJIJLIJ();
        if (awemeLJJIJLIJ != null) {
            LLMApi.LJ(awemeLJJIJLIJ, 0, z ? 1 : 0, 122);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomBaseRecWordPresenter
    public final void LJLIL(LLMBarState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        int i = C2240251CfU.LIZIZ[state.ordinal()];
        if (i != 1 && i != 2) {
            if (i != 3) {
                PrinterTextView printerTextView = this.y;
                if (printerTextView != null) {
                    printerTextView.setText((CharSequence) null);
                }
                View view = this.z;
                if (view != null) {
                    view.setVisibility(8);
                }
            } else {
                PrinterTextView printerTextView2 = this.y;
                if (printerTextView2 != null) {
                    printerTextView2.setText(LJJLIL(1));
                }
                View view2 = this.z;
                if (view2 != null) {
                    view2.setVisibility(8);
                }
            }
        } else {
            PrinterTextView printerTextView3 = this.y;
            if (printerTextView3 != null) {
                printerTextView3.setText(LJJLIL(0));
            }
            DuxTextView duxTextView = this.A;
            if (duxTextView != null) {
                duxTextView.setText(FeedBottomBaseRecWordPresenter.LJJLIIIJILLIZJL(this, 0, 0, 3));
            }
            DuxTextView duxTextView2 = this.B;
            if (duxTextView2 != null) {
                duxTextView2.setText(FeedBottomBaseRecWordPresenter.LJJLIIIJILLIZJL(this, 0, 1, 1));
            }
            View view3 = this.z;
            if (view3 != null) {
                view3.setVisibility(0);
            }
        }
        getView().setTranslationY(0.0f);
        PrinterTextView printerTextView4 = this.y;
        if (printerTextView4 != null) {
            printerTextView4.setAlpha(1.0f);
        }
        View view4 = this.z;
        if (view4 != null) {
            view4.setAlpha(1.0f);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x009e  */
    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomBaseRecWordPresenter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJJJJZ(com.ss.android.ugc.aweme.feed.model.Aweme r8) {
        /*
            r7 = this;
            r6 = 0
            if (r8 != 0) goto L4
            return r6
        L4:
            com.ss.android.ugc.aweme.feed.llm.store.LLMEntrance r0 = com.ss.android.ugc.aweme.feed.llm.store.LLMEntrance.FEEDBACK_BAR
            boolean r0 = X.C2240191CfO.LIZ(r0, r8)
            if (r0 != 0) goto Ld
            return r6
        Ld:
            com.ss.ugc.aweme.InteractBarStruct r0 = r8.interactBar
            r5 = 1
            if (r0 == 0) goto Lbf
            int r0 = r0.type
            if (r0 != r5) goto Lbf
            int r0 = r8.getAwemeType()
            if (r0 != 0) goto Lbf
            boolean r0 = X.C1693080u3D.LIZLLL(r8)
            if (r0 == r5) goto Lbf
            boolean r0 = com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomBaseRecWordPresenter.LJJL(r8)
            if (r0 == 0) goto Lbf
            com.ss.ugc.aweme.InteractBarStruct r0 = r8.interactBar
            r4 = 0
            if (r0 == 0) goto L47
            java.util.List<com.ss.ugc.aweme.InteractSubBar> r0 = r0.bars
            if (r0 == 0) goto L47
            java.lang.Object r0 = kotlin.collections.CollectionsKt.firstOrNull(r0)
            com.ss.ugc.aweme.InteractSubBar r0 = (com.ss.ugc.aweme.InteractSubBar) r0
            if (r0 == 0) goto L47
            java.util.List<com.ss.ugc.aweme.InteractSubBarContent> r0 = r0.contents
            if (r0 == 0) goto L47
            java.lang.Object r0 = kotlin.collections.CollectionsKt.firstOrNull(r0)
            com.ss.ugc.aweme.InteractSubBarContent r0 = (com.ss.ugc.aweme.InteractSubBarContent) r0
            if (r0 == 0) goto L47
            java.lang.String r4 = r0.text
        L47:
            com.ss.android.ugc.aweme.feed.llm.assist.PrinterTextView r0 = r7.y
            if (r0 == 0) goto L51
            android.text.TextPaint r0 = r0.getPaint()
            if (r0 != 0) goto L59
        L51:
            kotlin.Lazy r0 = r7.w
            java.lang.Object r0 = r0.getValue()
            android.graphics.Paint r0 = (android.graphics.Paint) r0
        L59:
            float r3 = r0.measureText(r4)
            com.ss.android.ugc.aweme.feed.llm.assist.PrinterTextView r0 = r7.y
            if (r0 == 0) goto L9e
            int r0 = r0.getMeasuredWidth()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            int r0 = r1.intValue()
            if (r0 <= 0) goto L9e
            int r2 = r1.intValue()
        L73:
            if (r2 <= 0) goto Lbe
            float r0 = (float) r2
            int r0 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r0 <= 0) goto Lbe
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "feedback word too long, content: "
            r1.append(r0)
            r1.append(r4)
            java.lang.String r0 = ", width: "
            r1.append(r0)
            r1.append(r3)
            java.lang.String r0 = ", container width: "
            r1.append(r0)
            r1.append(r2)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r7.LJJLL(r0)
            return r6
        L9e:
            int r2 = com.ss.android.ugc.aweme.base.utils.ScreenUtils.getScreenWidth()
            r0 = 200(0xc8, float:2.8E-43)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            float r1 = r0.floatValue()
            android.content.res.Resources r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem()
            android.util.DisplayMetrics r0 = r0.getDisplayMetrics()
            float r0 = android.util.TypedValue.applyDimension(r5, r1, r0)
            int r0 = kotlin.math.MathKt__MathJVMKt.roundToInt(r0)
            int r2 = r2 - r0
            goto L73
        Lbe:
            return r5
        Lbf:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2240291CfY.LJJJJZ(com.ss.android.ugc.aweme.feed.model.Aweme):boolean");
    }
}
