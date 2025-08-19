package X;

import Y.ACListenerS40S0100000_2;
import Y.ASListenerS19S0100000_29;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.gamora.editor.sticker.panel.ui.InfoStickerRecyclerViewAdapter;
import com.ss.android.ugc.gamora.editor.sticker.panel.utils.EditStickerPanelMobHelperKt;
import com.ss.android.ugc.tools.utils.UIUtils;
import com.ss.android.ugc.tools.view.widget.DoubleColorBallAnimationView;
import com.ss.ugc.effectplatform.model.net.InfoStickerEffect;
import com.xiaomi.mipush.sdk.MiPushMessage;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS554S0200000_29;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lsy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1379210lsy extends FrameLayout {
    public final int a;
    public final C1379050lsi b;
    public final InterfaceC1379550ltW c;
    public final InterfaceC1379660lth d;
    public final InterfaceC1379800ltv e;
    public final MutableLiveData<Integer> f;
    public final boolean g;
    public final int h;
    public RecyclerView i;
    public FrameLayout j;
    public DoubleColorBallAnimationView k;
    public ViewGroup l;

    /* renamed from: m, reason: collision with root package name */
    public TextView f3289m;
    public TextView n;
    public TextView o;
    public final Lazy p;
    public final Lazy q;
    public int r;
    public int s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f3290t;
    public long u;
    public final Lazy v;
    public boolean w;
    public Integer x;
    public List<InfoStickerEffect> y;

    public C1379210lsy() {
        throw null;
    }

    public final C1379050lsi getCategory() {
        return this.b;
    }

    public final int getCursor() {
        return this.r;
    }

    public final boolean getHasMore() {
        return this.f3290t;
    }

    public final long getLastScrollMobTimeStamp() {
        return this.u;
    }

    public final MutableLiveData<Integer> getPageSelectStatus() {
        return this.f;
    }

    public final int getPosition() {
        return this.a;
    }

    public final int getSortingPostion() {
        return this.s;
    }

    public final List<InfoStickerEffect> getStickers() {
        return this.y;
    }

    private final C1379220lsz getLoadMoreListener() {
        return (C1379220lsz) this.q.getValue();
    }

    public final TextView getButton() {
        TextView textView = this.o;
        if (textView != null) {
            return textView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("button");
        return null;
    }

    public final TextView getDesc() {
        TextView textView = this.n;
        if (textView != null) {
            return textView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("desc");
        return null;
    }

    public final ViewGroup getErrorView() {
        ViewGroup viewGroup = this.l;
        if (viewGroup != null) {
            return viewGroup;
        }
        Intrinsics.throwUninitializedPropertyAccessException("errorView");
        return null;
    }

    public final GridLayoutManager getLayoutManager() {
        return (GridLayoutManager) this.p.getValue();
    }

    public final DoubleColorBallAnimationView getLoadingView() {
        DoubleColorBallAnimationView doubleColorBallAnimationView = this.k;
        if (doubleColorBallAnimationView != null) {
            return doubleColorBallAnimationView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("loadingView");
        return null;
    }

    public final FrameLayout getLoadingViewContainer() {
        FrameLayout frameLayout = this.j;
        if (frameLayout != null) {
            return frameLayout;
        }
        Intrinsics.throwUninitializedPropertyAccessException("loadingViewContainer");
        return null;
    }

    public final Observer<Integer> getPageObserver() {
        return (Observer) this.v.getValue();
    }

    public final RecyclerView getRv() {
        RecyclerView recyclerView = this.i;
        if (recyclerView != null) {
            return recyclerView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("rv");
        return null;
    }

    public final TextView getTitle() {
        TextView textView = this.f3289m;
        if (textView != null) {
            return textView;
        }
        Intrinsics.throwUninitializedPropertyAccessException(MiPushMessage.KEY_TITLE);
        return null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f.observeForever(getPageObserver());
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f.removeObserver(getPageObserver());
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x002a A[PHI: r3
      0x002a: PHI (r3v2 java.lang.String) = (r3v0 java.lang.String), (r3v3 java.lang.String) binds: [B:10:0x0020, B:8:0x001c] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C1379260lt3 getPageInfo() {
        /*
            r5 = this;
            X.0ltW r0 = r5.c
            boolean r0 = r0.LIZJ()
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r0)
            java.lang.String r0 = "dy_edit_sticker"
            java.lang.Object r4 = X.C23659098s.LIZ(r1, r0)
            if (r4 != 0) goto L14
            java.lang.String r4 = "dy_edit_video_sticker"
        L14:
            java.lang.String r4 = (java.lang.String) r4
            X.0lsi r0 = r5.b
            if (r0 == 0) goto L1e
            java.lang.String r3 = r0.LIZJ
            if (r3 != 0) goto L2a
        L1e:
            java.lang.String r3 = ""
            if (r0 != 0) goto L2a
            r1 = 0
        L24:
            X.0lt3 r0 = new X.0lt3
            r0.<init>(r4, r3, r1)
            return r0
        L2a:
            long r1 = r0.LIZ
            goto L24
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1379210lsy.getPageInfo():X.0lt3");
    }

    public final void LIZIZ() {
        String str;
        getLoadingView().LIZIZ();
        boolean z = false;
        getLoadingViewContainer().setVisibility(0);
        getErrorView().setVisibility(4);
        C1379260lt3 pageInfo = getPageInfo();
        String str2 = pageInfo.LIZ;
        String str3 = pageInfo.LIZIZ;
        final long jCurrentTimeMillis = System.currentTimeMillis();
        final C1378960lsZ c1378960lsZ = new C1378960lsZ();
        C1379050lsi c1379050lsi = this.b;
        if (c1379050lsi == null || (str = c1379050lsi.LIZIZ) == null) {
            str = "表情";
        }
        c1378960lsZ.LIZIZ = str;
        String creationId = this.c.getEditContextModel().getCreationId();
        if (creationId == null) {
            creationId = "";
        }
        c1378960lsZ.LJI = creationId;
        c1378960lsZ.LIZ = "tab";
        C0G1A c0g1a = new C0G1A() { // from class: X.0lt0
            @Override // X.C0G1A
            public final void onFail(int i, String errorMessage) {
                Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
                this.LIZ.getLoadingView().e = false;
                this.LIZ.getLoadingViewContainer().setVisibility(4);
                this.LIZ.getErrorView().setVisibility(0);
                C1378960lsZ c1378960lsZ2 = c1378960lsZ;
                long j = jCurrentTimeMillis;
                c1378960lsZ2.LIZLLL = false;
                c1378960lsZ2.LJ = i;
                c1378960lsZ2.LJFF = errorMessage;
                c1378960lsZ2.LIZJ = System.currentTimeMillis() - j;
                C1379300lt7.LIZJ(c1378960lsZ2);
            }

            @Override // X.C0G1A
            public final void LIZ(List stickers, int i, boolean z2, int i2) {
                Object next;
                InterfaceC421880GZj interfaceC421880GZjLIZJ;
                Intrinsics.checkNotNullParameter(stickers, "stickers");
                this.LIZ.setCursor(i);
                this.LIZ.setSortingPostion(i2);
                this.LIZ.setHasMore(z2);
                this.LIZ.getLoadingView().e = false;
                this.LIZ.getLoadingViewContainer().setVisibility(4);
                this.LIZ.getStickers().addAll(stickers);
                if (C2252381Cz3.LIZIZ.LIZIZ().LJIIIIZZ()) {
                    Iterator it = stickers.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            if (C739500Ssr.LIZLLL(C1379790ltu.LIZ((InfoStickerEffect) next))) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    InfoStickerEffect infoStickerEffect = (InfoStickerEffect) next;
                    if (infoStickerEffect != null && (interfaceC421880GZjLIZJ = C763150Tpu.LIZIZ.LIZJ()) != null) {
                        interfaceC421880GZjLIZJ.LIZIZ(C1379790ltu.LIZ(infoStickerEffect));
                    }
                }
                C1379210lsy c1379210lsy = this.LIZ;
                ArrayList arrayList = new ArrayList();
                for (Object obj : stickers) {
                    if (c1379210lsy.d.l4((InfoStickerEffect) obj)) {
                        arrayList.add(obj);
                    }
                }
                this.LIZ.LIZ(arrayList);
                C1378960lsZ c1378960lsZ2 = c1378960lsZ;
                long j = jCurrentTimeMillis;
                c1378960lsZ2.LIZLLL = true;
                c1378960lsZ2.LIZJ = System.currentTimeMillis() - j;
                C1379300lt7.LIZJ(c1378960lsZ2);
            }
        };
        C1379050lsi c1379050lsi2 = this.b;
        if (c1379050lsi2 != null && c1379050lsi2.LJ) {
            z = true;
        }
        Boolean boolValueOf = Boolean.valueOf(z);
        String imageUri = this.c.getImageUri();
        String creationId2 = this.c.getEditContextModel().getCreationId();
        if (creationId2 == null) {
            creationId2 = "";
        }
        Object objLIZ = C23659098s.LIZ(boolValueOf, TuplesKt.to(imageUri, creationId2));
        Pair pair = TuplesKt.to("", "");
        if (objLIZ == null) {
            objLIZ = pair;
        }
        Pair pair2 = (Pair) objLIZ;
        this.d.LIZ().LJIJI(str2, str3, this.r, this.s, (String) pair2.getFirst(), (String) pair2.getSecond(), c0g1a);
    }

    public final void setCursor(int i) {
        this.r = i;
    }

    public final void setHasMore(boolean z) {
        this.f3290t = z;
    }

    public final void setLastScrollMobTimeStamp(long j) {
        this.u = j;
    }

    public final void setSortingPostion(int i) {
        this.s = i;
    }

    public final void setButton(TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "<set-?>");
        this.o = textView;
    }

    public final void setDesc(TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "<set-?>");
        this.n = textView;
    }

    public final void setErrorView(ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(viewGroup, "<set-?>");
        this.l = viewGroup;
    }

    public final void setLoadingView(DoubleColorBallAnimationView doubleColorBallAnimationView) {
        Intrinsics.checkNotNullParameter(doubleColorBallAnimationView, "<set-?>");
        this.k = doubleColorBallAnimationView;
    }

    public final void setLoadingViewContainer(FrameLayout frameLayout) {
        Intrinsics.checkNotNullParameter(frameLayout, "<set-?>");
        this.j = frameLayout;
    }

    public final void setRv(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "<set-?>");
        this.i = recyclerView;
    }

    public final void setStickers(List<InfoStickerEffect> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.y = list;
    }

    public final void setTitle(TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "<set-?>");
        this.f3289m = textView;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.ga.ed.st.pa.ui.InfoStickerRecyclerViewContainer", "com_ss_android_ugc_gamora_editor_sticker_panel_ui_InfoStickerRecyclerViewContainer_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZ(List<InfoStickerEffect> list) {
        getRv().setLayoutManager(getLayoutManager());
        Resources resources = getResources();
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
        final InfoStickerRecyclerViewAdapter infoStickerRecyclerViewAdapter = new InfoStickerRecyclerViewAdapter(list, resources, this.b, this.c, this.d.LIZ(), this.d, this.e, this.g, getPageInfo(), getLoadMoreListener());
        getRv().setAdapter(infoStickerRecyclerViewAdapter);
        new C1380820lvZ(getRv(), new InterfaceC1380590lvC() { // from class: X.0lsx
            @Override // X.InterfaceC1380590lvC
            public final void LIZ(int i) {
                String id;
                String str;
                String string;
                InfoStickerEffect infoStickerEffect = (InfoStickerEffect) CollectionsKt___CollectionsKt.getOrNull(infoStickerRecyclerViewAdapter.k, i);
                String str2 = "";
                if (infoStickerEffect == null || (id = infoStickerEffect.getId()) == null) {
                    id = "";
                }
                C1379210lsy c1379210lsy = this;
                InterfaceC1379550ltW interfaceC1379550ltW = c1379210lsy.c;
                C1379050lsi category = c1379210lsy.getCategory();
                if (category == null || (str = category.LIZIZ) == null) {
                    str = "表情";
                }
                String strLLLLIL = infoStickerRecyclerViewAdapter.LLLLIL(i);
                int i2 = i + 1;
                C1379050lsi category2 = this.getCategory();
                if (category2 != null && (string = Long.valueOf(category2.LIZ).toString()) != null) {
                    str2 = string;
                }
                EditStickerPanelMobHelperKt.LJIIJ(interfaceC1379550ltW, str, strLLLLIL, "other", id, false, i2, str2, null, null);
            }
        });
        getRv().addItemDecoration(new RecyclerView.ItemDecoration(this) { // from class: X.05Vc
            public final int a;

            {
                int screenWidth = ScreenUtils.getScreenWidth(this.getContext());
                Context context = this.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                float fDip2Px = UIUtils.dip2Px(context, 24.0f);
                Context context2 = this.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                this.a = Math.max(0, (int) (((screenWidth - (2 * fDip2Px)) - (UIUtils.dip2Px(context2, 75.5f) * 4)) / 3));
            }

            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
                Intrinsics.checkNotNullParameter(outRect, "outRect");
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(parent, "parent");
                Intrinsics.checkNotNullParameter(state, "state");
                super.getItemOffsets(outRect, view, parent, state);
                int childAdapterPosition = parent.getChildAdapterPosition(view) % 4;
                int i = this.a;
                outRect.left = (childAdapterPosition * i) / 4;
                outRect.right = i - (((childAdapterPosition + 1) * i) / 4);
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1379210lsy(Context context, int i, C1379050lsi c1379050lsi, InterfaceC1379550ltW datas, InterfaceC1379660lth actions, InterfaceC1379800ltv stickerClickListener, MutableLiveData pageSelectStatus, boolean z) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(datas, "datas");
        Intrinsics.checkNotNullParameter(actions, "actions");
        Intrinsics.checkNotNullParameter(stickerClickListener, "stickerClickListener");
        Intrinsics.checkNotNullParameter(pageSelectStatus, "pageSelectStatus");
        this.a = i;
        this.b = c1379050lsi;
        this.c = datas;
        this.d = actions;
        this.e = stickerClickListener;
        this.f = pageSelectStatus;
        this.g = z;
        this.h = 4;
        FrameLayout.inflate(getContext(), R.layout.__res_0x7f0d1fca, this);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.py2);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        setLoadingViewContainer((FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.loading_view);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        setLoadingView((DoubleColorBallAnimationView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.error_view);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        setErrorView((ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getErrorView(), R.id.tv_title);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        setTitle((TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getErrorView(), R.id.tv_desc);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        setDesc((TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getErrorView(), R.id.tv_button);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        setButton((TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6);
        getTitle().setText(R.string.__res_0x7f11b48d);
        getDesc().setText(R.string.__res_0x7f11b489);
        getButton().setText(R.string.__res_0x7f11b495);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getButton(), new ACListenerS40S0100000_2(this, 4430));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.lu9);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
        setRv((RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7);
        getRv().addOnScrollListener(new ASListenerS19S0100000_29(this, 28));
        if (z) {
            getRv().setPadding(0, 0, 0, 0);
        }
        getRv().setNestedScrollingEnabled(true);
        LIZIZ();
        this.p = LazyKt__LazyJVMKt.lazy(new ALambdaS554S0200000_29(context, this, 131));
        this.q = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 1224));
        this.f3290t = true;
        this.v = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 1225));
        this.y = new ArrayList();
    }
}
