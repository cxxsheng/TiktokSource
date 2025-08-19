package X;

import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.sticker.delegate.IEditDataDelegate;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryResponse;
import com.ss.android.ugc.gamora.editor.sticker.read.categorypanel.ReadTextPageRecyclerViewAdapter;
import defpackage.v2;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS224S1100000_50;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FGF, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1FGF extends FrameLayout {
    public final AppCompatActivity a;
    public final IEditDataDelegate b;
    public final int c;
    public final EffectCategoryResponse d;
    public final Function2<String, String, Boolean> e;
    public final Function1<String, Unit> f;
    public final Function1<String, Unit> g;
    public final Function0<Unit> h;
    public final Function0<String> i;
    public final Function1<Boolean, Unit> j;
    public final String k;
    public final C1ATG l;

    /* renamed from: m, reason: collision with root package name */
    public RecyclerView f4869m;
    public GridLayoutManager n;
    public ReadTextPageRecyclerViewAdapter o;
    public List<C1FGE> p;
    public String q;
    public TextView r;
    public boolean s;

    public final Function2<String, String, Boolean> getCheckVoiceExistListener() {
        return this.e;
    }

    public final Function0<Unit> getClickVoiceCloneEntrance() {
        return this.h;
    }

    @Override // android.view.View
    public final AppCompatActivity getContext() {
        return this.a;
    }

    public final IEditDataDelegate getEditData() {
        return this.b;
    }

    public final EffectCategoryResponse getEffectCategoryInfo() {
        return this.d;
    }

    public final String getFromTextType() {
        return this.k;
    }

    public final Function0<String> getGetEnterTabMethod() {
        return this.i;
    }

    public final int getPosition() {
        return this.c;
    }

    public final Function1<String, Unit> getUpdateDeleteOnSelected() {
        return this.g;
    }

    public final Function1<String, Unit> getUpdateFavoriteOnSelected() {
        return this.f;
    }

    public final Function1<Boolean, Unit> getUpdateUserInteract() {
        return this.j;
    }

    public final C1ATG getViewModelProvider() {
        return this.l;
    }

    public final C1FGE getCurrentReadingSpeaker() {
        List<C1FGE> list;
        ReadTextPageRecyclerViewAdapter readTextPageRecyclerViewAdapter = this.o;
        if (readTextPageRecyclerViewAdapter == null || (list = readTextPageRecyclerViewAdapter.n) == null) {
            return null;
        }
        return (C1FGE) CollectionsKt___CollectionsKt.getOrNull(list, readTextPageRecyclerViewAdapter.o);
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x0175  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL() {
        /*
            Method dump skipped, instructions count: 376
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1FGF.LIZLLL():void");
    }

    public final void LIZIZ(String str) {
        ReadTextPageRecyclerViewAdapter readTextPageRecyclerViewAdapter = this.o;
        if (readTextPageRecyclerViewAdapter != null) {
            C1395270mIs.LIZLLL(0L, new ALambdaS224S1100000_50(str, readTextPageRecyclerViewAdapter, 11));
        }
    }

    public final void LIZJ(List<C1FGE> list) {
        if (Intrinsics.areEqual(this.q, "收藏")) {
            if (list != null && !list.isEmpty()) {
                TextView textView = this.r;
                if (textView != null) {
                    textView.setVisibility(8);
                }
            } else {
                TextView textView2 = this.r;
                if (textView2 != null) {
                    textView2.setVisibility(0);
                }
            }
        }
        this.p = list;
        LIZLLL();
        ReadTextPageRecyclerViewAdapter readTextPageRecyclerViewAdapter = this.o;
        if (readTextPageRecyclerViewAdapter != null) {
            readTextPageRecyclerViewAdapter.setData(this.p);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.ga.ed.st.rea4.cat4.rea33", "com_ss_android_ugc_gamora_editor_sticker_read_categorypanel_ReadTextPageRecyclerViewContainer_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZ(final int i, final String str) {
        final ReadTextPageRecyclerViewAdapter readTextPageRecyclerViewAdapter = this.o;
        if (readTextPageRecyclerViewAdapter != null) {
            C1395270mIs.LIZLLL(0L, new Function0<Unit>() { // from class: com.ss.android.ugc.gamora.editor.sticker.read.categorypanel.ReadTextPageRecyclerViewAdapter$changeDownloadState$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                /* JADX WARN: Removed duplicated region for block: B:31:0x0072  */
                @Override // kotlin.jvm.functions.Function0
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public /* bridge */ /* synthetic */ kotlin.Unit invoke() {
                    /*
                        r8 = this;
                        com.ss.android.ugc.gamora.editor.sticker.read.categorypanel.ReadTextPageRecyclerViewAdapter r4 = r2
                        java.lang.String r5 = r3
                        int r3 = r4
                        r4.getClass()
                        r2 = 0
                        if (r5 == 0) goto L67
                        int r0 = r5.length()
                        if (r0 == 0) goto L67
                        java.util.List<X.1FGE> r0 = r4.n
                        r7 = -1
                        r6 = 0
                        if (r0 == 0) goto L72
                        java.util.Iterator r1 = r0.iterator()
                    L1c:
                        boolean r0 = r1.hasNext()
                        if (r0 == 0) goto L37
                        java.lang.Object r0 = r1.next()
                        X.1FGE r0 = (X.C1FGE) r0
                        X.1Cbp r0 = r0.LIZJ
                        java.lang.String r0 = r0.LIZ()
                        boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r5)
                        if (r0 != 0) goto L38
                        int r2 = r2 + 1
                        goto L1c
                    L37:
                        r2 = -1
                    L38:
                        java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
                        if (r2 == 0) goto L72
                        int r0 = r2.intValue()
                        if (r0 == r7) goto L72
                        r0 = 4
                        if (r3 != r0) goto L52
                        int r0 = r2.intValue()
                        r4.o = r0
                        r4.LLLLJI()
                        r4.p = r5
                    L52:
                        androidx.recyclerview.widget.RecyclerView r1 = r4.f13877m
                        if (r1 == 0) goto L5e
                        int r0 = r2.intValue()
                        androidx.recyclerview.widget.RecyclerView$ViewHolder r6 = r1.findViewHolderForAdapterPosition(r0)
                    L5e:
                        boolean r0 = r6 instanceof com.ss.android.ugc.gamora.editor.sticker.read.categorypanel.ReadTextEffectCategoryPanelViewHolder
                        if (r0 == 0) goto L6a
                        com.ss.android.ugc.gamora.editor.sticker.read.categorypanel.ReadTextEffectCategoryPanelViewHolder r6 = (com.ss.android.ugc.gamora.editor.sticker.read.categorypanel.ReadTextEffectCategoryPanelViewHolder) r6
                        r6.h2(r3)
                    L67:
                        kotlin.Unit r0 = kotlin.Unit.INSTANCE
                        return r0
                    L6a:
                        int r0 = r2.intValue()
                        r4.notifyItemChanged(r0)
                        goto L67
                    L72:
                        X.0wDM r2 = X.C1776250wDM.LIZIZ
                        java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                        java.lang.String r0 = "unknown speaker: "
                        r1.append(r0)
                        r1.append(r5)
                        java.lang.String r0 = " ! state = "
                        r1.append(r0)
                        r1.append(r3)
                        java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                        X.C1G59.LJI(r2, r0)
                        goto L67
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.gamora.editor.sticker.read.categorypanel.ReadTextPageRecyclerViewAdapter$changeDownloadState$1.invoke():java.lang.Object");
                }
            });
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C1FGF(AppCompatActivity context, IEditDataDelegate editData, int i, EffectCategoryResponse effectCategoryResponse, Function2<? super String, ? super String, Boolean> function2, boolean z, Function1<? super String, Unit> function1, Function1<? super String, Unit> function12, Function0<Unit> function0, Function0<String> function02, Function1<? super Boolean, Unit> function13, String str, C1ATG viewModelProvider, C1FGD advMobDataGetter) {
        String name;
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(editData, "editData");
        Intrinsics.checkNotNullParameter(viewModelProvider, "viewModelProvider");
        Intrinsics.checkNotNullParameter(advMobDataGetter, "advMobDataGetter");
        this.a = context;
        this.b = editData;
        this.c = i;
        this.d = effectCategoryResponse;
        this.e = function2;
        this.f = function1;
        this.g = function12;
        this.h = function0;
        this.i = function02;
        this.j = function13;
        this.k = str;
        this.l = viewModelProvider;
        String str2 = "";
        this.q = "";
        FrameLayout.inflate(context, R.layout.__res_0x7f0d20a3, this);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.j1w);
        this.r = textView;
        if (textView != null) {
            textView.setText("你收藏的音色都会放在这里");
        }
        this.f4869m = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.zv__res_0x7f0aa899);
        this.n = new GridLayoutManager(context, 4);
        RecyclerView recyclerView = this.f4869m;
        if (recyclerView != null) {
            recyclerView.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: X.05TT
                public final int a = 4;

                @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
                    Intrinsics.checkNotNullParameter(outRect, "outRect");
                    Intrinsics.checkNotNullParameter(view, "view");
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    Intrinsics.checkNotNullParameter(state, "state");
                    int childAdapterPosition = parent.getChildAdapterPosition(view);
                    outRect.left = DuxUnitExtensionKt.dp2px(8);
                    outRect.right = DuxUnitExtensionKt.dp2px(8);
                    if (childAdapterPosition >= this.a) {
                        outRect.top = DuxUnitExtensionKt.dp2px(20);
                    }
                }
            });
        }
        RecyclerView recyclerView2 = this.f4869m;
        if (recyclerView2 != null) {
            recyclerView2.setLayoutManager(this.n);
        }
        ReadTextPageRecyclerViewAdapter readTextPageRecyclerViewAdapter = new ReadTextPageRecyclerViewAdapter(context, viewModelProvider, editData, function2, function1, function12, function0, function02, function13, str, advMobDataGetter);
        this.o = readTextPageRecyclerViewAdapter;
        RecyclerView recyclerView3 = this.f4869m;
        if (recyclerView3 != null) {
            recyclerView3.setAdapter(readTextPageRecyclerViewAdapter);
        }
        if (z) {
            this.q = "收藏";
            ReadTextPageRecyclerViewAdapter readTextPageRecyclerViewAdapter2 = this.o;
            if (readTextPageRecyclerViewAdapter2 != null) {
                readTextPageRecyclerViewAdapter2.q = "收藏";
            }
            ReadTextPageRecyclerViewAdapter readTextPageRecyclerViewAdapter3 = this.o;
            if (readTextPageRecyclerViewAdapter3 != null) {
                List<C1FGE> list = this.p;
                readTextPageRecyclerViewAdapter3.setData(list == null ? CollectionsKt__CollectionsKt.emptyList() : list);
                return;
            }
            return;
        }
        this.p = C1FGG.LIZ(effectCategoryResponse);
        if (effectCategoryResponse != null && (name = effectCategoryResponse.getName()) != null) {
            str2 = name;
        }
        this.q = str2;
        ReadTextPageRecyclerViewAdapter readTextPageRecyclerViewAdapter4 = this.o;
        if (readTextPageRecyclerViewAdapter4 != null) {
            readTextPageRecyclerViewAdapter4.q = str2;
        }
        LIZLLL();
        ReadTextPageRecyclerViewAdapter readTextPageRecyclerViewAdapter5 = this.o;
        if (readTextPageRecyclerViewAdapter5 == null) {
            return;
        }
        readTextPageRecyclerViewAdapter5.setData(this.p);
    }
}
