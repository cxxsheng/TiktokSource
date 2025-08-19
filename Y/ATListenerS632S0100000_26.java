package Y;

import X.C0LMC;
import X.C0LMM;
import X.C1167760gNv;
import X.C1190370gyO;
import X.C1203550hJe;
import X.C1209780hTh;
import X.C1351240l9r;
import X.C1IUN;
import android.text.Layout;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.TextUtils;
import android.text.style.ClickableSpan;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.core.view.MotionEventCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.ui.BaseDiscoveryAndSearchFragment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.search.groupowner.exp.viewholder.ImExpandableTextView;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.input.SearchAIInputEditBar;
import com.ss.android.ugc.aweme.search.common.ECSearchFragment;
import com.ss.android.ugc.aweme.search.entrance.detailpage.VideoPhData;
import com.ss.android.ugc.aweme.search.entrance.mainstruct.homepage.SearchEntrance;
import com.ss.android.ugc.aweme.search.filter.good.GoodFilterBoardView;
import com.ss.android.ugc.aweme.search.mob.EnterSearchMobEvent;
import com.ss.android.ugc.aweme.search.visualsearch.mob.MaskLayerClickEvent;
import com.ss.android.ugc.aweme.search.visualsearch.model.VisualSearchParams;
import com.ss.android.ugc.aweme.search.visualsearch.ui.VisualCircleSearchPageGuideView;
import com.ss.android.ugc.aweme.ui.SearchEditText;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public class ATListenerS632S0100000_26 implements View.OnTouchListener {
    public final int $t;
    public Object l0;

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        switch (this.$t) {
            case 0:
                return onTouch$0(this, view, motionEvent);
            case 1:
                return onTouch$1(this, view, motionEvent);
            case 2:
                return onTouch$2(this, view, motionEvent);
            case 3:
                return onTouch$3(this, view, motionEvent);
            case 4:
                return onTouch$4(this, view, motionEvent);
            case 5:
                return onTouch$5(this, view, motionEvent);
            case 6:
                return onTouch$6(this, view, motionEvent);
            case 7:
                return onTouch$7(this, view, motionEvent);
            case 8:
                return onTouch$8(this, view, motionEvent);
            case 9:
                return onTouch$9(this, view, motionEvent);
            case 10:
                return onTouch$10(this, view, motionEvent);
            case 11:
                return onTouch$11(this, view, motionEvent);
            case 12:
                return onTouch$12(this, view, motionEvent);
            case 13:
                return onTouch$13(this, view, motionEvent);
            case 14:
                return onTouch$14(this, view, motionEvent);
            case 15:
                return onTouch$15(this, view, motionEvent);
            case 16:
                return onTouch$16(this, view, motionEvent);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return onTouch$17(this, view, motionEvent);
            case 18:
                return onTouch$18(this, view, motionEvent);
            case 19:
                return onTouch$19(this, view, motionEvent);
            default:
                return false;
        }
    }

    public ATListenerS632S0100000_26(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final boolean onTouch$0(ATListenerS632S0100000_26 aTListenerS632S0100000_26, View view, MotionEvent motionEvent) {
        if (view instanceof RecyclerView) {
            return ((GestureDetector) aTListenerS632S0100000_26.l0).onTouchEvent(motionEvent);
        }
        return false;
    }

    public static final boolean onTouch$13(ATListenerS632S0100000_26 aTListenerS632S0100000_26, View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() == 1) {
            ((VisualCircleSearchPageGuideView) aTListenerS632S0100000_26.l0).LIZ();
        }
        return true;
    }

    public static final boolean onTouch$15(ATListenerS632S0100000_26 aTListenerS632S0100000_26, View view, MotionEvent motionEvent) {
        if (view instanceof RecyclerView) {
            return ((GestureDetector) aTListenerS632S0100000_26.l0).onTouchEvent(motionEvent);
        }
        return false;
    }

    public static final boolean onTouch$16(ATListenerS632S0100000_26 aTListenerS632S0100000_26, View view, MotionEvent motionEvent) {
        if (view instanceof RecyclerView) {
            return ((GestureDetector) aTListenerS632S0100000_26.l0).onTouchEvent(motionEvent);
        }
        return false;
    }

    public static final boolean onTouch$3(ATListenerS632S0100000_26 aTListenerS632S0100000_26, View view, MotionEvent motionEvent) {
        return ((GestureDetector) aTListenerS632S0100000_26.l0).onTouchEvent(motionEvent);
    }

    public static final boolean onTouch$9(ATListenerS632S0100000_26 aTListenerS632S0100000_26, View view, MotionEvent motionEvent) {
        ((GoodFilterBoardView) aTListenerS632S0100000_26.l0).H = true;
        return false;
    }

    public static final boolean onTouch$10(ATListenerS632S0100000_26 aTListenerS632S0100000_26, View view, MotionEvent motionEvent) {
        ((C1167760gNv) aTListenerS632S0100000_26.l0).LIZIZ().xl1().setValue(motionEvent);
        return true;
    }

    public static final boolean onTouch$19(ATListenerS632S0100000_26 aTListenerS632S0100000_26, View view, MotionEvent motionEvent) {
        if (motionEvent.getActionMasked() == 4) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss_com_ss_android_ugc_aweme_lancet_DebugCheckLancet_popupWindowDismiss((PopupWindow) aTListenerS632S0100000_26.l0);
            return true;
        }
        return false;
    }

    public static final boolean onTouch$2(ATListenerS632S0100000_26 aTListenerS632S0100000_26, View view, MotionEvent motionEvent) {
        BaseDiscoveryAndSearchFragment baseDiscoveryAndSearchFragment = (BaseDiscoveryAndSearchFragment) aTListenerS632S0100000_26.l0;
        if (baseDiscoveryAndSearchFragment.handleTouchEvent(motionEvent)) {
            return true;
        }
        if (motionEvent.getAction() == 1) {
            baseDiscoveryAndSearchFragment.XV();
        }
        return false;
    }

    public static final boolean onTouch$7(ATListenerS632S0100000_26 aTListenerS632S0100000_26, View view, MotionEvent motionEvent) {
        ECSearchFragment eCSearchFragment = (ECSearchFragment) aTListenerS632S0100000_26.l0;
        Intrinsics.checkNotNull(motionEvent);
        if (eCSearchFragment.handleTouchEvent(motionEvent)) {
            return true;
        }
        if (motionEvent.getAction() == 1) {
            ((ECSearchFragment) aTListenerS632S0100000_26.l0).onEditTextClick();
            return false;
        }
        return false;
    }

    public static final boolean onTouch$8(ATListenerS632S0100000_26 aTListenerS632S0100000_26, View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() == 1) {
            view.performClick();
            return ((SearchEntrance) aTListenerS632S0100000_26.l0).dQ0(false, view, motionEvent);
        }
        return ((SearchEntrance) aTListenerS632S0100000_26.l0).dQ0(false, view, motionEvent);
    }

    public static final boolean onTouch$1(ATListenerS632S0100000_26 aTListenerS632S0100000_26, View view, MotionEvent motionEvent) {
        C0LMC c0lmc;
        C0LMM c0lmm;
        VideoPhData videoPhDataLJFF;
        final C1351240l9r c1351240l9r = (C1351240l9r) aTListenerS632S0100000_26.l0;
        if (c1351240l9r.q != null) {
            Aweme currentAweme = c1351240l9r.getCurrentAweme();
            if (view.getId() != R.id._28q_res_0x7f0abd86 || currentAweme == null || (c0lmc = c1351240l9r.u) == null || (c0lmm = c0lmc.q) == null || (videoPhDataLJFF = c0lmm.LJFF()) == null || TextUtils.isEmpty(videoPhDataLJFF.getVideoPhWord())) {
                return C1IUN.LIZJ.N(motionEvent, view, c1351240l9r.getCurrentAweme(), c1351240l9r.getEnterFrom(), c1351240l9r.q.getEventType(), false, false, new Function5() { // from class: X.0hlw
                    @Override // kotlin.jvm.functions.Function5
                    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
                        C1351240l9r c1351240l9r2 = c1351240l9r;
                        int i = C1351240l9r.S;
                        c1351240l9r2.getClass();
                        boolean zBooleanValue = ((Boolean) obj).booleanValue();
                        boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
                        boolean zBooleanValue3 = ((Boolean) obj3).booleanValue();
                        boolean zBooleanValue4 = ((Boolean) obj4).booleanValue();
                        C1221070hlu c1221070hlu = new C1221070hlu();
                        c1221070hlu.LIZ = zBooleanValue;
                        c1221070hlu.LIZIZ = zBooleanValue2;
                        c1221070hlu.LIZJ = zBooleanValue3;
                        c1221070hlu.LJ = zBooleanValue4;
                        c1351240l9r2.OV().LIZIZ(c1221070hlu);
                        return null;
                    }
                });
            }
        }
        return false;
    }

    public static final boolean onTouch$17(ATListenerS632S0100000_26 aTListenerS632S0100000_26, View view, MotionEvent motionEvent) {
        C1209780hTh c1209780hTh = (C1209780hTh) aTListenerS632S0100000_26.l0;
        c1209780hTh.getClass();
        if (motionEvent.getAction() == 4) {
            boolean zLIZJ = C1209780hTh.LIZJ((int) motionEvent.getRawX(), (int) motionEvent.getRawY(), c1209780hTh.LIZJ);
            boolean zLIZJ2 = C1209780hTh.LIZJ((int) motionEvent.getRawX(), (int) motionEvent.getRawY(), c1209780hTh.LJFF);
            if (c1209780hTh.LJIIIIZZ && !c1209780hTh.LIZIZ(c1209780hTh.LIZJ, c1209780hTh.LIZLLL, motionEvent.getRawX(), motionEvent.getRawY())) {
                c1209780hTh.LIZ();
            }
            if (zLIZJ || zLIZJ2) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static final boolean onTouch$18(ATListenerS632S0100000_26 aTListenerS632S0100000_26, View view, MotionEvent motionEvent) {
        C1209780hTh c1209780hTh = (C1209780hTh) aTListenerS632S0100000_26.l0;
        c1209780hTh.getClass();
        if (motionEvent.getAction() == 4) {
            boolean zLIZJ = C1209780hTh.LIZJ((int) motionEvent.getRawX(), (int) motionEvent.getRawY(), c1209780hTh.LIZJ);
            boolean zLIZJ2 = C1209780hTh.LIZJ((int) motionEvent.getRawX(), (int) motionEvent.getRawY(), c1209780hTh.LJFF);
            if (c1209780hTh.LJIIIIZZ && !c1209780hTh.LIZIZ(c1209780hTh.LIZJ, c1209780hTh.LIZLLL, motionEvent.getRawX(), motionEvent.getRawY())) {
                c1209780hTh.LIZ();
            }
            if (zLIZJ || zLIZJ2) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static final boolean onTouch$4(ATListenerS632S0100000_26 aTListenerS632S0100000_26, View view, MotionEvent motionEvent) {
        TextView textView;
        if (view instanceof TextView) {
            textView = (TextView) view;
        } else {
            textView = null;
        }
        if (textView == null) {
            return false;
        }
        CharSequence text = textView.getText();
        Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
        if (text instanceof Spanned) {
            Intrinsics.checkNotNull(motionEvent);
            if (motionEvent.getAction() == 1) {
                int x = (int) motionEvent.getX();
                int y = (int) motionEvent.getY();
                int totalPaddingLeft = x - (textView.getTotalPaddingLeft() + textView.getScrollX());
                int totalPaddingTop = y - (textView.getTotalPaddingTop() + GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(textView));
                Layout layout = textView.getLayout();
                Intrinsics.checkNotNullExpressionValue(layout, "getLayout(...)");
                int offsetForHorizontal = layout.getOffsetForHorizontal(layout.getLineForVertical(totalPaddingTop), totalPaddingLeft);
                ClickableSpan[] clickableSpanArr = (ClickableSpan[]) ((Spanned) text).getSpans(offsetForHorizontal, offsetForHorizontal, ClickableSpan.class);
                Intrinsics.checkNotNull(clickableSpanArr);
                if (clickableSpanArr.length == 0) {
                    Function1<? super View, Unit> function1 = ((ImExpandableTextView) aTListenerS632S0100000_26.l0).i;
                    if (function1 != null) {
                        function1.invoke(view);
                    }
                } else {
                    clickableSpanArr[0].onClick(textView);
                    return true;
                }
            }
        }
        return true;
    }

    public static final boolean onTouch$5(ATListenerS632S0100000_26 aTListenerS632S0100000_26, View view, MotionEvent motionEvent) {
        TextView textView = (TextView) view;
        if (motionEvent.getAction() == 1) {
            int x = (int) motionEvent.getX();
            int y = (int) motionEvent.getY();
            int totalPaddingLeft = x - textView.getTotalPaddingLeft();
            int totalPaddingTop = y - textView.getTotalPaddingTop();
            int scrollX = totalPaddingLeft + textView.getScrollX();
            int iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = totalPaddingTop + GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(textView);
            Layout layout = textView.getLayout();
            if (layout == null) {
                return false;
            }
            int offsetForHorizontal = layout.getOffsetForHorizontal(layout.getLineForVertical(iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY), scrollX);
            ClickableSpan[] clickableSpanArr = (ClickableSpan[]) ((SpannableString) aTListenerS632S0100000_26.l0).getSpans(offsetForHorizontal, offsetForHorizontal, ClickableSpan.class);
            if (clickableSpanArr.length != 0) {
                clickableSpanArr[0].onClick(textView);
            }
        }
        return true;
    }

    public static final boolean onTouch$6(ATListenerS632S0100000_26 aTListenerS632S0100000_26, View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() == 11) {
            ((SearchAIInputEditBar) aTListenerS632S0100000_26.l0).LJIILIIL();
            Iterator<Function0<Unit>> it = ((SearchAIInputEditBar) aTListenerS632S0100000_26.l0).LJJJI.iterator();
            while (it.hasNext()) {
                it.next().invoke();
            }
            C1203550hJe c1203550hJe = ((SearchAIInputEditBar) aTListenerS632S0100000_26.l0).LJJIII;
            if (c1203550hJe != null) {
                c1203550hJe.LIZ.LJ(-2, "SOFT_KEYBOARD", false);
            }
            C1203550hJe c1203550hJe2 = ((SearchAIInputEditBar) aTListenerS632S0100000_26.l0).LJJIII;
            if (c1203550hJe2 != null) {
                c1203550hJe2.LIZ();
            }
        }
        return false;
    }

    public static final boolean onTouch$14(ATListenerS632S0100000_26 aTListenerS632S0100000_26, View view, MotionEvent motionEvent) {
        String enterFrom;
        String enterFromSecond;
        String searchFrom;
        String groupId;
        String enterFrom2;
        String enterFromSecond2;
        String groupId2;
        if (motionEvent.getAction() == 1) {
            SearchEditText searchEditText = ((C1190370gyO) aTListenerS632S0100000_26.l0).LJII;
            if (searchEditText != null) {
                searchEditText.setCursorVisible(true);
            }
            VisualCircleSearchPageGuideView visualCircleSearchPageGuideView = ((C1190370gyO) aTListenerS632S0100000_26.l0).LJIILIIL;
            if (visualCircleSearchPageGuideView != null) {
                visualCircleSearchPageGuideView.LIZ();
            }
            MaskLayerClickEvent maskLayerClickEvent = new MaskLayerClickEvent();
            maskLayerClickEvent.LJJIII(((C1190370gyO) aTListenerS632S0100000_26.l0).LIZ, "c955743.d0");
            maskLayerClickEvent.LJJI("button_type", "search");
            VisualSearchParams visualSearchParams = ((C1190370gyO) aTListenerS632S0100000_26.l0).LJIIZILJ;
            String authorId = null;
            if (visualSearchParams != null) {
                enterFrom = visualSearchParams.getEnterFrom();
            } else {
                enterFrom = null;
            }
            maskLayerClickEvent.LJJIJIIJI(enterFrom);
            VisualSearchParams visualSearchParams2 = ((C1190370gyO) aTListenerS632S0100000_26.l0).LJIIZILJ;
            if (visualSearchParams2 != null) {
                enterFromSecond = visualSearchParams2.getEnterFromSecond();
            } else {
                enterFromSecond = null;
            }
            maskLayerClickEvent.LJJJLL(enterFromSecond);
            VisualSearchParams visualSearchParams3 = ((C1190370gyO) aTListenerS632S0100000_26.l0).LJIIZILJ;
            if (visualSearchParams3 != null) {
                searchFrom = visualSearchParams3.getSearchFrom();
            } else {
                searchFrom = null;
            }
            maskLayerClickEvent.LJJJLZIJ(searchFrom);
            VisualSearchParams visualSearchParams4 = ((C1190370gyO) aTListenerS632S0100000_26.l0).LJIIZILJ;
            if (visualSearchParams4 != null) {
                groupId = visualSearchParams4.getGroupId();
            } else {
                groupId = null;
            }
            maskLayerClickEvent.LJJIJIL(groupId);
            maskLayerClickEvent.post();
            EnterSearchMobEvent enterSearchMobEvent = new EnterSearchMobEvent();
            enterSearchMobEvent.LJJIII(((C1190370gyO) aTListenerS632S0100000_26.l0).LIZ, "c955743.d0");
            VisualSearchParams visualSearchParams5 = ((C1190370gyO) aTListenerS632S0100000_26.l0).LJIIZILJ;
            if (visualSearchParams5 != null) {
                enterFrom2 = visualSearchParams5.getEnterFrom();
            } else {
                enterFrom2 = null;
            }
            enterSearchMobEvent.LJJIJIIJI(enterFrom2);
            VisualSearchParams visualSearchParams6 = ((C1190370gyO) aTListenerS632S0100000_26.l0).LJIIZILJ;
            if (visualSearchParams6 != null) {
                enterFromSecond2 = visualSearchParams6.getEnterFromSecond();
            } else {
                enterFromSecond2 = null;
            }
            enterSearchMobEvent.LJJJLL(enterFromSecond2);
            VisualSearchParams visualSearchParams7 = ((C1190370gyO) aTListenerS632S0100000_26.l0).LJIIZILJ;
            if (visualSearchParams7 != null) {
                groupId2 = visualSearchParams7.getGroupId();
            } else {
                groupId2 = null;
            }
            enterSearchMobEvent.LJJIJIL(groupId2);
            VisualSearchParams visualSearchParams8 = ((C1190370gyO) aTListenerS632S0100000_26.l0).LJIIZILJ;
            if (visualSearchParams8 != null) {
                authorId = visualSearchParams8.getAuthorId();
            }
            enterSearchMobEvent.LJJIFFI(authorId);
            enterSearchMobEvent.LJJI("page_type", "visual_page");
            enterSearchMobEvent.post();
        }
        SearchEditText searchEditText2 = ((C1190370gyO) aTListenerS632S0100000_26.l0).LJII;
        if (searchEditText2 != null) {
            return searchEditText2.onTouchEvent(motionEvent);
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:116:0x0284  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x03d9  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x01b2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean onTouch$11(Y.ATListenerS632S0100000_26 r22, android.view.View r23, android.view.MotionEvent r24) {
        /*
            Method dump skipped, instructions count: 989
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ATListenerS632S0100000_26.onTouch$11(Y.ATListenerS632S0100000_26, android.view.View, android.view.MotionEvent):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:77:0x0151  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean onTouch$12(Y.ATListenerS632S0100000_26 r13, android.view.View r14, android.view.MotionEvent r15) {
        /*
            Method dump skipped, instructions count: 654
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ATListenerS632S0100000_26.onTouch$12(Y.ATListenerS632S0100000_26, android.view.View, android.view.MotionEvent):boolean");
    }
}
