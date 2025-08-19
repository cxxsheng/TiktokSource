package com.bytedance.android.live.ktv.common.search.view;

import X.C0XNL;
import X.C1295704vQ;
import X.C1621630sBy;
import X.C311760C3v;
import X.C652000Pb1;
import X.InterfaceC655600Pgp;
import X.InterfaceC655620Pgr;
import Y.ACListenerS40S0100000_2;
import Y.ATListenerS622S0100000_15;
import android.app.Activity;
import android.content.Context;
import android.content.res.TypedArray;
import android.os.IBinder;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.util.Pair;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.SpannableStringUtils;
import com.bytedance.android.live.ktv.common.model.api.GuessWord;
import com.bytedance.android.live.ktv.common.model.api.GuessWordPos;
import com.bytedance.android.live.ktv.common.model.api.HotWord;
import com.bytedance.android.live.ktv.common.ordersong.theme.KtvOrderSongThemeManager;
import com.bytedance.android.live.ktv.common.ordersong.view.KtvPullLoadingAnimView;
import com.bytedance.android.livesdk.chatroom.ui.LiveDoubleColorBallAnimationView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS846S0100000_15;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.ALambdaS952S0100000_15;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes8.dex */
public final class CommonSearchEnterView extends FrameLayout {
    public InterfaceC655620Pgr a;
    public final String b;
    public int c;
    public long d;
    public View e;
    public final Lazy f;
    public final Lazy g;
    public final Lazy h;
    public final Lazy i;
    public final Lazy j;
    public final Lazy k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f5826m;
    public final Lazy n;
    public final Lazy o;
    public final Lazy p;
    public InterfaceC655600Pgp q;
    public final Lazy r;
    public final Lazy s;

    /* renamed from: t, reason: collision with root package name */
    public Function0<Unit> f5827t;
    public final boolean u;

    public long getSearchStartTime() {
        return this.d;
    }

    private final View getBtnKtvSearch() {
        return (View) this.h.getValue();
    }

    private final C652000Pb1 getCommonSearchGuessWordAdapter() {
        return (C652000Pb1) this.r.getValue();
    }

    private final ConstraintLayout getHistoryHotWord() {
        return (ConstraintLayout) this.l.getValue();
    }

    private final CommonHotWordHistoryView getHotWord() {
        return (CommonHotWordHistoryView) this.n.getValue();
    }

    private final ConstraintLayout getSearchBar() {
        return (ConstraintLayout) this.g.getValue();
    }

    private final RecyclerView getSearchGuessWord() {
        return (RecyclerView) this.k.getValue();
    }

    private final CommonHotWordHistoryView getSearchHistory() {
        return (CommonHotWordHistoryView) this.f5826m.getValue();
    }

    private final KtvPullLoadingAnimView getSearchLoadingAnim() {
        return (KtvPullLoadingAnimView) this.p.getValue();
    }

    private final FrameLayout getSearchLoadingContainer() {
        return (FrameLayout) this.o.getValue();
    }

    private final TextWatcher getTextWatch() {
        return (TextWatcher) this.s.getValue();
    }

    private final TextView getTvCancel() {
        return (TextView) this.f.getValue();
    }

    public final View getBtnClear() {
        return (View) this.j.getValue();
    }

    public final EditText getEtSearch() {
        return (EditText) this.i.getValue();
    }

    public final void LIZIZ() {
        Object systemService;
        EditText etSearch;
        Activity activityLIZ = C1295704vQ.LIZ(getContext());
        IBinder windowToken = null;
        if (activityLIZ != null) {
            systemService = activityLIZ.getSystemService("input_method");
        } else {
            systemService = null;
        }
        if ((systemService instanceof InputMethodManager) && (etSearch = getEtSearch()) != null && etSearch.getWindowToken() != null) {
            InputMethodManager inputMethodManager = (InputMethodManager) systemService;
            EditText etSearch2 = getEtSearch();
            if (etSearch2 != null) {
                windowToken = etSearch2.getWindowToken();
            }
            inputMethodManager.hideSoftInputFromWindow(windowToken, 0);
        }
    }

    public final void LIZJ() {
        Object systemService;
        EditText etSearch;
        EditText etSearch2 = getEtSearch();
        if (etSearch2 != null) {
            etSearch2.requestFocus();
        }
        Activity activityLIZ = C1295704vQ.LIZ(getContext());
        if (activityLIZ != null) {
            systemService = activityLIZ.getSystemService("input_method");
        } else {
            systemService = null;
        }
        if ((systemService instanceof InputMethodManager) && (etSearch = getEtSearch()) != null) {
            ((InputMethodManager) systemService).showSoftInput(etSearch, 0);
        }
    }

    public void setSearchResultView(View view) {
        this.e = view;
    }

    public void setCancelAction(Function0<Unit> cancelAction) {
        Intrinsics.checkNotNullParameter(cancelAction, "cancelAction");
        this.f5827t = cancelAction;
    }

    public final void LJII(List<HotWord> list) {
        CommonHotWordHistoryView hotWord = getHotWord();
        if (hotWord != null) {
            hotWord.LIZIZ(1, list);
        }
    }

    public void setOuterCallback(InterfaceC655620Pgr outerCallback) {
        Intrinsics.checkNotNullParameter(outerCallback, "outerCallback");
        this.a = outerCallback;
        this.q = outerCallback.Te();
    }

    public final void LIZ(String str) {
        EditText etSearch = getEtSearch();
        if (etSearch != null) {
            if (str == null) {
                str = this.b;
            }
            etSearch.setHint(str);
        }
        EditText etSearch2 = getEtSearch();
        if (etSearch2 != null) {
            etSearch2.setCursorVisible(true);
        }
        LJ(1);
        if (this.c != 1) {
            LJ(1);
        }
        InterfaceC655600Pgp interfaceC655600Pgp = this.q;
        if (interfaceC655600Pgp != null) {
            interfaceC655600Pgp.eQ0();
        }
        InterfaceC655600Pgp interfaceC655600Pgp2 = this.q;
        if (interfaceC655600Pgp2 != null) {
            interfaceC655600Pgp2.KQ0();
        }
        LIZJ();
        TextView tvCancel = getTvCancel();
        if (tvCancel != null) {
            tvCancel.setVisibility(0);
        }
    }

    public final void LJI(List<String> list) {
        ArrayList arrayList;
        if (list != null) {
            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(new HotWord((String) it.next(), "#80FFFFFF"));
            }
        } else {
            arrayList = null;
        }
        CommonHotWordHistoryView searchHistory = getSearchHistory();
        if (searchHistory != null) {
            searchHistory.LIZIZ(0, arrayList);
        }
    }

    @Override // android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.l.kt.com.sea.v.CommonSearchEnterView", "com_bytedance_android_live_ktv_common_search_view_CommonSearchEnterView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LJ(int i) {
        int i2;
        int i3;
        int i4;
        InterfaceC655600Pgp interfaceC655600Pgp;
        InterfaceC655620Pgr interfaceC655620Pgr;
        int i5 = this.c;
        if (i5 == 4 && i != i5 && (interfaceC655620Pgr = this.a) != null) {
            interfaceC655620Pgr.U4();
        }
        boolean z = true;
        if (i == 1 && (interfaceC655600Pgp = this.q) != null) {
            interfaceC655600Pgp.KQ0();
        }
        this.c = i;
        RecyclerView searchGuessWord = getSearchGuessWord();
        if (searchGuessWord != null) {
            if (i == 2) {
                i4 = 0;
            } else {
                i4 = 8;
            }
            searchGuessWord.setVisibility(i4);
        }
        ConstraintLayout historyHotWord = getHistoryHotWord();
        if (historyHotWord != null) {
            if (i == 1) {
                i3 = 0;
            } else {
                i3 = 8;
            }
            historyHotWord.setVisibility(i3);
        }
        View view = this.e;
        if (view != null) {
            if (i == 4) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            view.setVisibility(i2);
        }
        if (i != 3) {
            z = false;
        }
        if (z) {
            FrameLayout searchLoadingContainer = getSearchLoadingContainer();
            if (searchLoadingContainer != null) {
                searchLoadingContainer.setVisibility(0);
            }
            KtvPullLoadingAnimView searchLoadingAnim = getSearchLoadingAnim();
            if (searchLoadingAnim != null) {
                searchLoadingAnim.setVisibility(0);
            }
            KtvPullLoadingAnimView searchLoadingAnim2 = getSearchLoadingAnim();
            if (searchLoadingAnim2 != null) {
                LiveDoubleColorBallAnimationView liveDoubleColorBallAnimationView = (LiveDoubleColorBallAnimationView) searchLoadingAnim2.D1(R.id.gck);
                if (liveDoubleColorBallAnimationView != null) {
                    liveDoubleColorBallAnimationView.setVisibility(0);
                }
                View viewD1 = searchLoadingAnim2.D1(R.id.mva);
                if (viewD1 != null) {
                    viewD1.setVisibility(0);
                    return;
                }
                return;
            }
            return;
        }
        KtvPullLoadingAnimView searchLoadingAnim3 = getSearchLoadingAnim();
        if (searchLoadingAnim3 != null) {
            searchLoadingAnim3.setVisibility(8);
        }
        KtvPullLoadingAnimView searchLoadingAnim4 = getSearchLoadingAnim();
        if (searchLoadingAnim4 != null) {
            LiveDoubleColorBallAnimationView liveDoubleColorBallAnimationView2 = (LiveDoubleColorBallAnimationView) searchLoadingAnim4.D1(R.id.gck);
            if (liveDoubleColorBallAnimationView2 != null) {
                liveDoubleColorBallAnimationView2.setVisibility(8);
            }
            View viewD12 = searchLoadingAnim4.D1(R.id.mva);
            if (viewD12 != null) {
                viewD12.setVisibility(8);
            }
        }
        FrameLayout searchLoadingContainer2 = getSearchLoadingContainer();
        if (searchLoadingContainer2 == null) {
            return;
        }
        searchLoadingContainer2.setVisibility(8);
    }

    public final void LJFF(List<GuessWord> list) {
        if (C311760C3v.LIZ(list) && this.c != 4) {
            LJ(1);
            return;
        }
        int i = this.c;
        if (i != 3 && i != 4) {
            LJ(2);
        }
        RecyclerView searchGuessWord = getSearchGuessWord();
        if (searchGuessWord != null) {
            searchGuessWord.setAdapter(getCommonSearchGuessWordAdapter());
        }
        if (list == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (GuessWord guessWord : list) {
            ArrayList arrayList2 = new ArrayList();
            List<GuessWordPos> poses = guessWord.getPoses();
            if (poses != null) {
                for (GuessWordPos guessWordPos : poses) {
                    arrayList2.add(new Pair(Integer.valueOf((int) guessWordPos.getBegin()), Integer.valueOf(((int) guessWordPos.getEnd()) + 1)));
                }
            }
            arrayList.add(SpannableStringUtils.getDiffColorSpannable(guessWord.getContent(), guessWord.getColor(), arrayList2));
        }
        C652000Pb1 commonSearchGuessWordAdapter = getCommonSearchGuessWordAdapter();
        commonSearchGuessWordAdapter.getClass();
        ((ArrayList) commonSearchGuessWordAdapter.c).clear();
        ((ArrayList) commonSearchGuessWordAdapter.c).addAll(arrayList);
        ((ArrayList) commonSearchGuessWordAdapter.d).clear();
        ((ArrayList) commonSearchGuessWordAdapter.d).addAll(list);
        RecyclerView searchGuessWord2 = getSearchGuessWord();
        if (searchGuessWord2 != null) {
            searchGuessWord2.setLayoutManager(new LinearLayoutManager(getContext()));
        }
        getCommonSearchGuessWordAdapter().notifyDataSetChanged();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommonSearchEnterView(Context context, AttributeSet attributeSet) {
        int i;
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = C1621630sBy.LJJIII(R.string.__res_0x7f119ef3);
        this.c = 1;
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(this, 105));
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(this, 99));
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(this, 94));
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(this, 96));
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(this, 93));
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(this, 100));
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(this, 97));
        this.f5826m = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(this, 101));
        this.n = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(this, 98));
        this.o = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(this, 103));
        this.p = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(this, 102));
        this.r = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(this, 95));
        this.s = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(this, 104));
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f040bf0});
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        boolean z = typedArrayObtainStyledAttributes.getBoolean(0, false);
        this.u = z;
        typedArrayObtainStyledAttributes.recycle();
        if (z) {
            i = R.layout.__res_0x7f0d3d72;
        } else {
            i = R.layout.__res_0x7f0d3d73;
        }
        LayoutInflater.from(context).inflate(i, this);
        View btnKtvSearch = getBtnKtvSearch();
        if (btnKtvSearch != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(btnKtvSearch, new ACListenerS40S0100000_2(this, 350));
        }
        EditText etSearch = getEtSearch();
        if (etSearch != null) {
            etSearch.setHintTextColor(KtvOrderSongThemeManager.LIZ(KtvOrderSongThemeManager.LJIIIZ));
        }
        EditText etSearch2 = getEtSearch();
        if (etSearch2 != null) {
            etSearch2.setTextColor(KtvOrderSongThemeManager.LIZ(KtvOrderSongThemeManager.LJIIIZ));
        }
        View btnKtvSearch2 = getBtnKtvSearch();
        if (btnKtvSearch2 != null) {
            KtvOrderSongThemeManager.LIZJ(KtvOrderSongThemeManager.LJIIIIZZ, btnKtvSearch2);
        }
        View btnClear = getBtnClear();
        if (btnClear != null) {
            KtvOrderSongThemeManager.LIZJ(KtvOrderSongThemeManager.LJIIL, btnClear);
        }
        View btnClear2 = getBtnClear();
        if (btnClear2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(btnClear2, new ACListenerS40S0100000_2(this, 351));
        }
        TextView tvCancel = getTvCancel();
        if (tvCancel != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(tvCancel, new ACListenerS40S0100000_2(this, 352));
        }
        EditText etSearch3 = getEtSearch();
        if (etSearch3 != null) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(etSearch3, new ATListenerS622S0100000_15(this, 4));
        }
        EditText etSearch4 = getEtSearch();
        if (etSearch4 != null) {
            etSearch4.addTextChangedListener(getTextWatch());
        }
        EditText etSearch5 = getEtSearch();
        if (etSearch5 != null) {
            etSearch5.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: X.05Qu
                /* JADX WARN: Removed duplicated region for block: B:29:0x0050  */
                @Override // android.widget.TextView.OnEditorActionListener
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final boolean onEditorAction(android.widget.TextView r5, int r6, android.view.KeyEvent r7) {
                    /*
                        r4 = this;
                        com.bytedance.android.live.ktv.common.search.view.CommonSearchEnterView r3 = r4.a
                        r0 = 3
                        r2 = 0
                        if (r6 != r0) goto L63
                        android.widget.EditText r0 = r3.getEtSearch()
                        r1 = 1
                        if (r0 == 0) goto L61
                        android.text.Editable r0 = r0.getText()
                        if (r0 == 0) goto L61
                        boolean r0 = kotlin.text.StringsKt.isBlank(r0)
                        if (r0 != r1) goto L61
                        r0 = 1
                    L1a:
                        r1 = 0
                        if (r0 == 0) goto L50
                        android.widget.EditText r0 = r3.getEtSearch()
                        if (r0 == 0) goto L2d
                        java.lang.CharSequence r0 = r0.getHint()
                        if (r0 == 0) goto L2d
                        java.lang.String r1 = r0.toString()
                    L2d:
                        java.lang.String r0 = r3.b
                        boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                        if (r0 != 0) goto L50
                        android.widget.EditText r0 = r3.getEtSearch()
                        if (r0 == 0) goto L47
                        java.lang.CharSequence r0 = r0.getHint()
                        if (r0 == 0) goto L47
                        java.lang.String r1 = r0.toString()
                    L45:
                        if (r1 != 0) goto L49
                    L47:
                        java.lang.String r1 = ""
                    L49:
                        java.lang.String r0 = "ugc"
                        r3.LIZLLL(r1, r0, r2)
                        r2 = 1
                        return r2
                    L50:
                        android.widget.EditText r0 = r3.getEtSearch()
                        if (r0 == 0) goto L47
                        android.text.Editable r0 = r0.getText()
                        if (r0 == 0) goto L47
                        java.lang.String r1 = r0.toString()
                        goto L45
                    L61:
                        r0 = 0
                        goto L1a
                    L63:
                        r3.getClass()
                        return r2
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1393705Qu.onEditorAction(android.widget.TextView, int, android.view.KeyEvent):boolean");
                }
            });
        }
        ConstraintLayout searchBar = getSearchBar();
        if (searchBar != null) {
            KtvOrderSongThemeManager.LIZJ(KtvOrderSongThemeManager.LJII, searchBar);
        }
        EditText etSearch6 = getEtSearch();
        if (etSearch6 != null) {
            etSearch6.setHintTextColor(KtvOrderSongThemeManager.LIZ(KtvOrderSongThemeManager.LIZ));
        }
        CommonHotWordHistoryView searchHistory = getSearchHistory();
        if (searchHistory != null) {
            searchHistory.setHistoryRemoveAction(new ALambdaS899S0100000_15(this, 96));
        }
        CommonHotWordHistoryView searchHistory2 = getSearchHistory();
        if (searchHistory2 != null) {
            searchHistory2.setHotWordHistoryClickAction(new ALambdaS952S0100000_15(this, 18));
        }
        CommonHotWordHistoryView hotWord = getHotWord();
        if (hotWord != null) {
            hotWord.setHotWordHistoryClickAction(new ALambdaS952S0100000_15(this, 19));
        }
        LJ(1);
        CommonHotWordHistoryView searchHistory3 = getSearchHistory();
        if (searchHistory3 != null) {
            searchHistory3.setVisibility(8);
        }
        TextView tvCancel2 = getTvCancel();
        if (tvCancel2 != null) {
            KtvOrderSongThemeManager.LIZLLL(KtvOrderSongThemeManager.LJFF, tvCancel2);
        }
    }

    public final void LIZLLL(String str, String str2, boolean z) {
        ALogger.i("CommonSearchEnterView", "trySearch");
        if (str.length() > 0 && StringsKt__StringsKt.trim((CharSequence) str).toString().length() > 0) {
            this.d = System.currentTimeMillis();
            LIZIZ();
            InterfaceC655600Pgp interfaceC655600Pgp = this.q;
            if (interfaceC655600Pgp != null) {
                interfaceC655600Pgp.at0(str, str2, z);
            }
            LJ(3);
            EditText etSearch = getEtSearch();
            if (etSearch != null) {
                etSearch.setCursorVisible(false);
            }
            EditText etSearch2 = getEtSearch();
            if (etSearch2 != null) {
                etSearch2.removeTextChangedListener(getTextWatch());
            }
            EditText etSearch3 = getEtSearch();
            if (etSearch3 != null) {
                etSearch3.addTextChangedListener(getTextWatch());
            }
            EditText etSearch4 = getEtSearch();
            if (etSearch4 != null) {
                etSearch4.setText(str);
            }
            EditText etSearch5 = getEtSearch();
            if (etSearch5 != null) {
                etSearch5.setSelection(str.length());
            }
        }
    }
}
