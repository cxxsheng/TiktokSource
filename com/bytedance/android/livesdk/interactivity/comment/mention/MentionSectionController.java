package com.bytedance.android.livesdk.interactivity.comment.mention;

import X.AbstractC1581920r9v;
import X.AbstractC1582200rAN;
import X.C1472090oIm;
import X.C1583070rBm;
import X.C1583110rBq;
import X.C1583150rBu;
import X.C1583290rC8;
import X.C1610470rty;
import X.C1621630sBy;
import X.C1637570sbg;
import X.C1963307fo;
import X.C945080aal;
import X.InterfaceC1582660rB7;
import X.InterfaceC1583060rBl;
import X.InterfaceC1583180rBx;
import Y.AConsumerS119S0100000_32;
import Y.AFunctionS464S0100000_32;
import Y.ASListenerS21S0100000_32;
import Y.ATListenerS638S0100000_32;
import android.text.Editable;
import android.text.TextUtils;
import android.view.View;
import android.widget.EditText;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.LayoutParamExtensionsKt;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.livesdk.interactivity.api.expression.MentionSpan;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.model.MentionUserData;
import com.bytedance.android.livesdk.interactivity.comment.newinput.framework.InputSectionType;
import com.bytedance.android.livesdk.utils.ManyAnimator;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.BiPredicate;
import io.reactivex.functions.Predicate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS369S0000000_15;
import kotlin.jvm.internal.ALambdaS505S0200000_32;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class MentionSectionController extends AbstractC1581920r9v {
    public final View c;
    public ManyAnimator.Controller d;
    public ManyAnimator.Controller e;
    public final MentionListSearchingView f;
    public float g;
    public final float h;
    public final RecyclerView i;
    public List<C1583150rBu> j;
    public final List<InterfaceC1583060rBl> k;
    public final C1583070rBm l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f6608m;
    public boolean n;
    public final Long o;
    public List<MentionUserData> p;
    public final C1583110rBq q;
    public final C1583290rC8 r;
    public final CompositeDisposable s;

    public final void LJIIIZ() {
        LayoutParamExtensionsKt.LJIIJ(this.c, (int) this.h);
        ManyAnimator.Controller controller = this.d;
        if (controller != null) {
            controller.LIZ();
        }
        ALambdaS916S0100000_32 aLambdaS916S0100000_32 = new ALambdaS916S0100000_32(this, 690);
        ManyAnimator.Companion.getClass();
        ManyAnimator.Controller controllerLIZIZ = C1963307fo.LIZIZ(aLambdaS916S0100000_32, C1610470rty.LIZ());
        controllerLIZIZ.LIZ.start();
        this.d = controllerLIZIZ;
    }

    public final void LJIIIIZZ() {
        this.i.addItemDecoration(new C1472090oIm(0, UtilityKotlinExtentionsKt.LJIIJ(12), false));
        this.i.setLayoutManager(new LinearLayoutManager(this.c.getContext(), 0, false));
        this.i.setAdapter(this.r);
        this.i.addOnScrollListener(new ASListenerS21S0100000_32(this, 0));
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(this.i, new ATListenerS638S0100000_32(this, 6));
        this.b.LJJLIIIJJI(new InterfaceC1582660rB7() { // from class: X.0rAz
            public final Set<InputSectionType> LIZ = SetsKt__SetsKt.setOf((Object[]) new InputSectionType[]{InputSectionType.NONE, InputSectionType.KEYBOARD});

            @Override // X.InterfaceC1582660rB7
            public final void LIZ(InputSectionType previousType, InputSectionType currentSectionType) {
                Intrinsics.checkNotNullParameter(previousType, "previousType");
                Intrinsics.checkNotNullParameter(currentSectionType, "currentSectionType");
                if (previousType == currentSectionType) {
                    return;
                }
                if (this.LIZ.contains(previousType) && !this.LIZ.contains(currentSectionType)) {
                    this.LIZIZ.b.LJJIJIIJI(false);
                } else {
                    if (!this.LIZ.contains(currentSectionType) || this.LIZ.contains(previousType)) {
                        return;
                    }
                    this.LIZIZ.b.LJJIJIIJI(true);
                }
            }
        });
        EditText editText = this.b.LJIIIZ;
        if (editText != null) {
            editText.addTextChangedListener(this.q);
        }
        C1583110rBq c1583110rBq = this.q;
        final MentionSectionController$init$4 mentionSectionController$init$4 = (MentionSectionController$init$4) new Function2<CharSequence, CharSequence, Boolean>() { // from class: com.bytedance.android.livesdk.interactivity.comment.mention.MentionSectionController$init$4
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Boolean invoke(CharSequence charSequence, CharSequence charSequence2) {
                CharSequence a = charSequence;
                CharSequence b = charSequence2;
                Intrinsics.checkNotNullParameter(a, "a");
                Intrinsics.checkNotNullParameter(b, "b");
                return Boolean.valueOf(TextUtils.equals(a, b));
            }
        };
        Observable<CharSequence> observableDistinctUntilChanged = c1583110rBq.distinctUntilChanged(new BiPredicate(mentionSectionController$init$4) { // from class: X.0rBv
            public final /* synthetic */ Function2 LIZ;

            {
                Intrinsics.checkNotNullParameter(mentionSectionController$init$4, "function");
                this.LIZ = mentionSectionController$init$4;
            }

            @Override // io.reactivex.functions.BiPredicate
            public final /* synthetic */ boolean test(Object obj, Object obj2) {
                return ((Boolean) this.LIZ.invoke(obj, obj2)).booleanValue();
            }
        });
        final MentionSectionController$init$5 mentionSectionController$init$5 = (MentionSectionController$init$5) new Function1<CharSequence, Boolean>() { // from class: com.bytedance.android.livesdk.interactivity.comment.mention.MentionSectionController$init$5
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Boolean invoke(CharSequence charSequence) {
                boolean z;
                CharSequence it = charSequence;
                Intrinsics.checkNotNullParameter(it, "it");
                if (it.length() > 0) {
                    z = true;
                } else {
                    z = false;
                }
                return Boolean.valueOf(z);
            }
        };
        Observable<CharSequence> observableFilter = observableDistinctUntilChanged.filter(new Predicate(mentionSectionController$init$5) { // from class: X.0rBw
            public final /* synthetic */ Function1 a;

            {
                Intrinsics.checkNotNullParameter(mentionSectionController$init$5, "function");
                this.a = mentionSectionController$init$5;
            }

            @Override // io.reactivex.functions.Predicate
            public final /* synthetic */ boolean test(Object obj) {
                return ((Boolean) this.a.invoke(obj)).booleanValue();
            }
        });
        Long requestFreqInterval = this.o;
        Intrinsics.checkNotNullExpressionValue(requestFreqInterval, "requestFreqInterval");
        Observable<R> observableSwitchMap = observableFilter.debounce(requestFreqInterval.longValue(), TimeUnit.MILLISECONDS).switchMap(new AFunctionS464S0100000_32((Function1) new ALambdaS916S0100000_32(this, 686), 24));
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        RxUtilKt.LIZIZ(observableSwitchMap.compose(new C945080aal()).subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 687), 307), new AConsumerS119S0100000_32((Function1) AFLambdaS369S0000000_15.get$arr$(135), 307)), this.s);
    }

    public final void LJII(Function0<Unit> doOnEnd) {
        Intrinsics.checkNotNullParameter(doOnEnd, "doOnEnd");
        ManyAnimator.Controller controller = this.e;
        if (controller != null) {
            controller.LIZ();
        }
        ALambdaS505S0200000_32 aLambdaS505S0200000_32 = new ALambdaS505S0200000_32(this, (MentionSectionController) doOnEnd, (Function0<Unit>) 196);
        ManyAnimator.Companion.getClass();
        ManyAnimator.Controller controllerLIZIZ = C1963307fo.LIZIZ(aLambdaS505S0200000_32, C1610470rty.LIZ());
        controllerLIZIZ.LIZ.start();
        this.e = controllerLIZIZ;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r1v2, types: [X.0rBs] */
    public MentionSectionController(View rootView, final AbstractC1582200rAN bridges) {
        super(rootView, bridges);
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(bridges, "bridges");
        this.c = rootView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.loading_view);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.f = (MentionListSearchingView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.h = C1621630sBy.LIZJ(129.0f);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.qql);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.i = (RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.j = CollectionsKt__CollectionsKt.emptyList();
        ArrayList arrayList = new ArrayList();
        this.k = arrayList;
        this.l = new C1583070rBm(arrayList);
        this.f6608m = true;
        this.o = new SettingKey<Long>() { // from class: X.04Vu
        }.getValue();
        this.q = new C1583110rBq(this);
        this.r = new C1583290rC8(new InterfaceC1583180rBx() { // from class: X.0rBs
            @Override // X.InterfaceC1583180rBx
            public final void LIZ(C1583150rBu item, boolean z) {
                Editable editableText;
                Intrinsics.checkNotNullParameter(item, "item");
                EditText editText = bridges.LJIIIZ;
                if (editText != null && !z && (editableText = editText.getEditableText()) != null) {
                    Object[] spans = editableText.getSpans(0, editableText.length() - 1, MentionSpan.class);
                    Intrinsics.checkNotNullExpressionValue(spans, "getSpans(...)");
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj : spans) {
                        if (Intrinsics.areEqual(((MentionSpan) obj).b, item.LIZ.getUserId())) {
                            arrayList2.add(obj);
                        }
                    }
                    Iterator it = arrayList2.iterator();
                    while (it.hasNext()) {
                        Object next = it.next();
                        int spanEnd = editableText.getSpanEnd(next);
                        if (spanEnd < editableText.length() - 1 && editableText.charAt(spanEnd) == ' ') {
                            spanEnd++;
                        }
                        editableText.delete(editableText.getSpanStart(next), spanEnd);
                    }
                }
            }
        }, bridges);
        this.s = new CompositeDisposable();
    }
}
