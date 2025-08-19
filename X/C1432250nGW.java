package X;

import Y.ACListenerS0S0401000_2;
import Y.ACListenerS16S0200000_2;
import android.content.Context;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.effect.api.LiveEffectContext;
import com.bytedance.android.live.effect.api.LiveEffectContextFactoryDelegate$Type;
import com.bytedance.android.live.effect.api.LiveEffectScene;
import com.bytedance.android.live.effect.base.EffectDataFetchCacheType;
import com.bytedance.android.live.effect.base.setting.LiveEffectSettings;
import com.bytedance.android.live.effect.sticker.MultiAnchorEffectHelper;
import com.bytedance.android.live.effect.sticker.ui.RecommendKeywordView;
import com.bytedance.android.live.effect.sticker.ui.StickerSearchBox;
import com.bytedance.android.live.uikit.recyclerview.LoadingStatusView;
import com.bytedance.android.live.uikit.viewpager.AbsPagerAdapter;
import com.bytedance.android.livesdk.chatroom.ui.LiveDoubleColorBallAnimationView;
import com.bytedance.android.livesdk.chatroom.ui.SSGridLayoutManager;
import com.bytedance.android.livesdk.widget.FlowLayout;
import com.bytedance.android.livesdkapi.depend.model.Sticker;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryModel;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryResponse;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.ALambdaS206S1100000_30;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0nGW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1432250nGW extends AbsPagerAdapter {
    public static final /* synthetic */ int A = 0;
    public Sticker d;
    public final InterfaceC1432340nGf e;
    public final LiveEffectContextFactoryDelegate$Type f;
    public final RecyclerView.OnScrollListener g;
    public final LiveEffectScene h;
    public final boolean i;
    public final String j;
    public final int k;
    public final SparseArray<C1432020nG9> l;

    /* renamed from: m, reason: collision with root package name */
    public final List<EffectCategoryResponse> f3322m;
    public int n;
    public InterfaceC1432830nHS o;
    public Effect p;
    public final ArrayList<Effect> q;
    public C1432020nG9 r;
    public InterfaceC1280804t1 s;

    /* renamed from: t, reason: collision with root package name */
    public WeakReference<View> f3323t;
    public WeakReference<View> u;
    public C1432410nGm v;
    public final List<EffectCategoryModel> w;
    public C1432400nGl x;
    public int y;
    public long z;

    @Override // androidx.viewpager.widget.PagerAdapter
    public final int getItemPosition(Object object) {
        Intrinsics.checkNotNullParameter(object, "object");
        return -2;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final int getCount() {
        Collection collection;
        if (this.i) {
            collection = this.w;
        } else {
            collection = this.f3322m;
        }
        return ((ArrayList) collection).size();
    }

    public final void LJJIIJ() {
        if (((ArrayList) this.w).isEmpty()) {
            return;
        }
        int size = ((ArrayList) this.w).size();
        int i = 0;
        int i2 = 0;
        while (true) {
            if (i2 < size) {
                if (Intrinsics.areEqual(((EffectCategoryModel) ((ArrayList) this.w).get(i2)).getName(), C1621630sBy.LJJIII(R.string.__res_0x7f1195cb))) {
                    break;
                } else {
                    i2++;
                }
            } else {
                i2 = -1;
                break;
            }
        }
        C1432020nG9 c1432020nG9 = this.l.get(i2);
        if (c1432020nG9 != null) {
            ArrayList<Effect> insertStickerList = this.q;
            Intrinsics.checkNotNullParameter(insertStickerList, "insertStickerList");
            Iterator it = ((ArrayList) c1432020nG9.v).iterator();
            while (it.hasNext()) {
                ((Sticker) it.next()).setTopTips("");
            }
            ((ArrayList) c1432020nG9.v).clear();
            c1432020nG9.LLLLL(insertStickerList);
            if (!((ArrayList) c1432020nG9.v).isEmpty()) {
                Iterator it2 = ((ArrayList) c1432020nG9.v).iterator();
                while (it2.hasNext()) {
                    Sticker sticker = (Sticker) it2.next();
                    int iIndexOf = ((ArrayList) c1432020nG9.h).indexOf(sticker);
                    if (iIndexOf >= 0) {
                        sticker.setDownloaded(((Sticker) ((ArrayList) c1432020nG9.h).get(iIndexOf)).isDownloaded());
                        ((ArrayList) c1432020nG9.h).remove(iIndexOf);
                        ((ArrayList) c1432020nG9.i).remove(iIndexOf);
                    }
                }
                Iterator it3 = ((ArrayList) c1432020nG9.v).iterator();
                while (it3.hasNext()) {
                    Sticker sticker2 = (Sticker) it3.next();
                    ((ArrayList) c1432020nG9.h).add(i, sticker2);
                    ((ArrayList) c1432020nG9.i).add(i, Long.valueOf(sticker2.getId()));
                    i++;
                }
            }
            c1432020nG9.notifyDataSetChanged();
        }
    }

    public final void LJJIIZI(boolean z) {
        View view;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View view2;
        TextView textView;
        if (z) {
            WeakReference<View> weakReference = this.u;
            if (weakReference != null && (view2 = weakReference.get()) != null && (textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id._0bn_res_0x7f0aaba5)) != null) {
                textView.setText(R.string.__res_0x7f1195c7);
                textView.setVisibility(0);
                return;
            }
            return;
        }
        WeakReference<View> weakReference2 = this.u;
        if (weakReference2 == null || (view = weakReference2.get()) == null || (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._0bn_res_0x7f0aaba5)) == null) {
            return;
        }
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final CharSequence getPageTitle(int i) {
        if (this.i) {
            if (i >= ((ArrayList) this.w).size()) {
                return "道具";
            }
            return ((EffectCategoryModel) ((ArrayList) this.w).get(i)).getName();
        }
        if (i >= ((ArrayList) this.f3322m).size()) {
            C1484260ocP.LIZIZ("LiveStickerComposerPageAdapterKt", "getPageTitle position out of bounds", false);
            return "道具";
        }
        return ((EffectCategoryResponse) ((ArrayList) this.f3322m).get(i)).getName();
    }

    public static void LJJIII(C1432420nGn c1432420nGn, boolean z) {
        if (z) {
            TextView textView = c1432420nGn.LIZJ;
            if (textView != null) {
                textView.setText(R.string.__res_0x7f1195c7);
                textView.setVisibility(0);
                return;
            }
            return;
        }
        TextView textView2 = c1432420nGn.LIZJ;
        if (textView2 == null) {
            return;
        }
        textView2.setVisibility(8);
    }

    public final void LJJI(List<? extends EffectCategoryModel> tabList, boolean z) {
        Intrinsics.checkNotNullParameter(tabList, "tabList");
        ((ArrayList) this.w).clear();
        ((ArrayList) this.w).addAll(tabList);
        if (z) {
            this.l.clear();
            notifyDataSetChanged();
        }
    }

    public final void LJJ(EffectCategoryResponse response, int i) {
        Intrinsics.checkNotNullParameter(response, "response");
        if (i >= 0 && i < this.l.size()) {
            C1432020nG9 c1432020nG9 = this.l.get(i);
            if (c1432020nG9 != null) {
                c1432020nG9.LLLLIL(response.getTotalEffects());
                return;
            }
            return;
        }
        C1484260ocP.LIZIZ("LiveStickerComposerPageAdapterKt", "bind data position out of bounds", false);
    }

    @Override // com.bytedance.android.live.uikit.viewpager.AbsPagerAdapter
    public final View getView(final int i, View view, ViewGroup viewGroup) throws Throwable {
        View view2;
        LiveDoubleColorBallAnimationView liveDoubleColorBallAnimationView;
        RecyclerView recyclerView;
        String strLJJIII;
        List<String> list;
        String str;
        String str2;
        View view3;
        ViewGroup viewGroup2;
        LiveDoubleColorBallAnimationView liveDoubleColorBallAnimationView2 = null;
        if (Intrinsics.areEqual(getPageTitle(i), C1621630sBy.LJJIII(R.string.__res_0x7f1195d1))) {
            WeakReference<View> weakReference = this.f3323t;
            if (weakReference != null && (view3 = weakReference.get()) != null) {
                ViewParent parent = view3.getParent();
                if ((parent instanceof ViewGroup) && (viewGroup2 = (ViewGroup) parent) != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup2, view3);
                }
                return view3;
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(this.b, R.layout.__res_0x7f0d3b37, viewGroup, false);
            final C1432020nG9 c1432020nG9 = new C1432020nG9(this.f, this.e, this.h, String.valueOf(getPageTitle(i)), -1);
            c1432020nG9.j = new InterfaceC1360980lPZ() { // from class: X.0nGj
                @Override // X.InterfaceC1360980lPZ
                public final void LIZ(Sticker sticker, C1431610nFU c1431610nFU) {
                    if (sticker != null) {
                        Integer numLIZ = InterfaceC1432320nGd.LJJIIJ.LIZ(c1432020nG9.a);
                        Intrinsics.checkNotNullExpressionValue(numLIZ, "getValue(...)");
                        sticker.setSearchResultType(numLIZ.intValue());
                        sticker.setSearchId(InterfaceC1432320nGd.LJJIIJZLJL.LIZ(c1432020nG9.a));
                    }
                    this.LJJIFFI(i, sticker, false, false, c1432020nG9.s);
                }
            };
            this.r = c1432020nG9;
            final RecyclerView recyclerView2 = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.wqc);
            recyclerView2.setAdapter(this.r);
            recyclerView2.setLayoutManager(new SSGridLayoutManager(this.c, 5, 1));
            final TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._28t_res_0x7f0abd89);
            C1432410nGm c1432410nGm = this.v;
            if (c1432410nGm != null && (str2 = c1432410nGm.LIZ) != null && str2.length() != 0) {
                C1432410nGm c1432410nGm2 = this.v;
                if (c1432410nGm2 != null) {
                    strLJJIII = c1432410nGm2.LIZ;
                } else {
                    strLJJIII = null;
                }
            } else {
                strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f119620);
            }
            textView.setText(strLJJIII);
            final TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._0c5_res_0x7f0aabe0);
            final FlowLayout flowLayout = (FlowLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.e1w);
            flowLayout.setItemSpacing(UtilityKotlinExtentionsKt.LJIIJ(12));
            flowLayout.setLineSpacing(UtilityKotlinExtentionsKt.LJIIJ(12));
            final LoadingStatusView loadingStatusView = (LoadingStatusView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.pyp);
            StickerSearchBox stickerSearchBox = (StickerSearchBox) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.w44);
            stickerSearchBox.H1(false);
            stickerSearchBox.E1(false);
            C1432410nGm c1432410nGm3 = this.v;
            if (c1432410nGm3 != null && (str = c1432410nGm3.LIZJ) != null && str.length() > 0) {
                stickerSearchBox.setSearchHint(str);
            }
            stickerSearchBox.setOnChangeListener(new InterfaceC1280804t1() { // from class: X.04uS
                @Override // X.InterfaceC1280804t1
                public final void LIZIZ() {
                    InterfaceC1280804t1 interfaceC1280804t1 = this.s;
                    if (interfaceC1280804t1 != null) {
                        interfaceC1280804t1.LIZIZ();
                    }
                }

                @Override // X.InterfaceC1280804t1
                public final void LIZLLL() {
                    InterfaceC1280804t1 interfaceC1280804t1 = this.s;
                    if (interfaceC1280804t1 != null) {
                        interfaceC1280804t1.LIZLLL();
                    }
                }

                @Override // X.InterfaceC1280804t1
                public final void LJ() {
                    InterfaceC1280804t1 interfaceC1280804t1 = this.s;
                    if (interfaceC1280804t1 != null) {
                        interfaceC1280804t1.LJ();
                    }
                }

                @Override // X.InterfaceC1280804t1
                public final void LIZ(boolean z) {
                    InterfaceC1280804t1 interfaceC1280804t1 = this.s;
                    if (interfaceC1280804t1 != null) {
                        interfaceC1280804t1.LIZ(z);
                    }
                }

                @Override // X.InterfaceC1280804t1
                public final void LIZJ(String newContent, boolean z, boolean z2) {
                    Intrinsics.checkNotNullParameter(newContent, "newContent");
                    if (z) {
                        loadingStatusView.LIZ();
                        textView.setVisibility(8);
                        recyclerView2.setVisibility(4);
                        textView2.setVisibility(0);
                        flowLayout.setVisibility(0);
                        return;
                    }
                    textView2.setVisibility(4);
                    flowLayout.setVisibility(4);
                }
            });
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.c), R.layout.__res_0x7f0d3b3e, null, false);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, new ACListenerS16S0200000_2(loadingStatusView, stickerSearchBox, 77));
            }
            Context context = this.c;
            if (context != null) {
                liveDoubleColorBallAnimationView2 = new LiveDoubleColorBallAnimationView(context);
                int dimensionPixelSize = liveDoubleColorBallAnimationView2.getResources().getDimensionPixelSize(R.dimen.__res_0x7f070b5c);
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(dimensionPixelSize, dimensionPixelSize);
                layoutParams.gravity = 17;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(liveDoubleColorBallAnimationView2, layoutParams);
            }
            if (loadingStatusView != null) {
                C07IB c07ibLIZ = C07IB.LIZ(this.c);
                c07ibLIZ.LIZLLL = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2;
                c07ibLIZ.LIZIZ = liveDoubleColorBallAnimationView2;
                loadingStatusView.setBuilder(c07ibLIZ);
            }
            C1432410nGm c1432410nGm4 = this.v;
            if (c1432410nGm4 != null && (list = c1432410nGm4.LIZIZ) != null) {
                for (String str3 : list) {
                    if ((!StringsKt__StringsKt.isBlank(str3)) && str3.length() > 0) {
                        Context mContext = this.c;
                        Intrinsics.checkNotNullExpressionValue(mContext, "mContext");
                        RecommendKeywordView recommendKeywordView = new RecommendKeywordView(mContext);
                        recommendKeywordView.setKeyword(str3);
                        recommendKeywordView.setOnClick(new ALambdaS206S1100000_30(this, str3, 42));
                        flowLayout.addView(recommendKeywordView);
                    }
                }
            }
            this.f3323t = new WeakReference<>(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        }
        WeakReference<View> weakReference2 = this.u;
        if (weakReference2 != null) {
            view2 = weakReference2.get();
        } else {
            view2 = null;
        }
        if (this.i && Intrinsics.areEqual(getPageTitle(i), C1621630sBy.LJJIII(R.string.__res_0x7f1195d9)) && view2 != null) {
            return view2;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(this.b, R.layout.__res_0x7f0d3b33, viewGroup, false);
        LoadingStatusView loadingStatusView2 = (LoadingStatusView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3, R.id.mf2);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.c), R.layout.__res_0x7f0d3b3e, null, false);
        Context context2 = this.c;
        if (context2 != null) {
            liveDoubleColorBallAnimationView = new LiveDoubleColorBallAnimationView(context2);
            int dimensionPixelSize2 = liveDoubleColorBallAnimationView.getResources().getDimensionPixelSize(R.dimen.__res_0x7f070b5c);
            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(dimensionPixelSize2, dimensionPixelSize2);
            layoutParams2.gravity = 17;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(liveDoubleColorBallAnimationView, layoutParams2);
        } else {
            liveDoubleColorBallAnimationView = null;
        }
        if (loadingStatusView2 != null) {
            C07IB c07ibLIZ2 = C07IB.LIZ(this.c);
            c07ibLIZ2.LIZLLL = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4;
            c07ibLIZ2.LIZIZ = liveDoubleColorBallAnimationView;
            loadingStatusView2.setBuilder(c07ibLIZ2);
        }
        if (this.l.indexOfKey(i) < 0) {
            final C1432020nG9 c1432020nG92 = new C1432020nG9(this.f, this.e, this.h, String.valueOf(getPageTitle(i)), i);
            Sticker sticker = this.d;
            if (sticker != null) {
                c1432020nG92.LLLLLLJ(sticker.getId(), this.d, false);
            }
            c1432020nG92.j = new InterfaceC1360980lPZ() { // from class: X.0nHF
                @Override // X.InterfaceC1360980lPZ
                public final void LIZ(Sticker sticker2, C1431610nFU c1431610nFU) {
                    this.LJJIFFI(i, sticker2, false, false, c1432020nG92.s);
                }
            };
            if (LiveEffectSettings.LIVE_ANCHOR_PREVIEW_ENABLE_CAMPAIGN_EFFECT_INSERT.getValue().booleanValue() && this.y == i) {
                long j = this.z;
                if (j > 0) {
                    c1432020nG92.LLLLLL(j, new ALambdaS887S0100000_3(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3, 83));
                    this.y = -1;
                    this.z = 0L;
                }
            }
            this.l.put(i, c1432020nG92);
        }
        C1432020nG9 c1432020nG93 = this.l.get(i);
        Intrinsics.checkNotNullExpressionValue(c1432020nG93, "get(...)");
        C1432420nGn c1432420nGn = new C1432420nGn(c1432020nG93, (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3, R.id.content_container), (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3, R.id._0bn_res_0x7f0aaba5));
        c1432420nGn.LIZ.r = this.n;
        RecyclerView recyclerView3 = c1432420nGn.LIZIZ;
        if (recyclerView3 != null) {
            recyclerView3.setLayoutManager(new SSGridLayoutManager(this.c, 5, 1));
        }
        RecyclerView recyclerView4 = c1432420nGn.LIZIZ;
        if (recyclerView4 != null) {
            recyclerView4.setAdapter(c1432420nGn.LIZ);
        }
        RecyclerView.OnScrollListener onScrollListener = this.g;
        if (onScrollListener != null && (recyclerView = c1432420nGn.LIZIZ) != null) {
            recyclerView.addOnScrollListener(onScrollListener);
        }
        TextView textView3 = c1432420nGn.LIZJ;
        if (textView3 != null) {
            textView3.setVisibility(8);
        }
        CharSequence pageTitle = getPageTitle(i);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4, new ACListenerS0S0401000_2(i, this, pageTitle, c1432420nGn, loadingStatusView2, 0));
        }
        if (this.i) {
            LJJII(this, i, pageTitle, c1432420nGn, loadingStatusView2);
        } else {
            List<Effect> totalEffects = ((EffectCategoryResponse) ((ArrayList) this.f3322m).get(i)).getTotalEffects();
            if (this.p != null && Intrinsics.areEqual(C1621630sBy.LJJIII(R.string.__res_0x7f1195cb), pageTitle) && (!totalEffects.isEmpty()) && Intrinsics.areEqual(totalEffects.get(0), this.p)) {
                c1432420nGn.LIZ.f3319m = 0;
                this.p = null;
            }
            c1432420nGn.LIZ.LLLLIL(totalEffects);
            if (Intrinsics.areEqual(pageTitle, C1621630sBy.LJJIII(R.string.__res_0x7f1195d9))) {
                LJJIII(c1432420nGn, totalEffects.isEmpty());
            }
        }
        if (this.i && Intrinsics.areEqual(pageTitle, C1621630sBy.LJJIII(R.string.__res_0x7f1195d9))) {
            this.u = new WeakReference<>(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3);
        }
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3;
    }

    public static void LJJIIZ(C1432250nGW c1432250nGW, int i, Sticker sticker, boolean z, int i2) {
        boolean z2 = z;
        if ((i2 & 4) != 0) {
            z2 = false;
        }
        c1432250nGW.LJJIFFI(i, sticker, z2, false, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v23, types: [X.0nGb] */
    public static final void LJJII(final C1432250nGW c1432250nGW, int i, final CharSequence charSequence, final C1432420nGn c1432420nGn, final LoadingStatusView loadingStatusView) {
        C1432400nGl c1432400nGl;
        List<String> list = LiveEffectContext.LJII;
        InterfaceC1432340nGf liveComposerPresenter = C1435400nLb.LIZ(c1432250nGW.f).LIZIZ().getLiveComposerPresenter();
        InterfaceC1432230nGU interfaceC1432230nGULJIIJ = C1435400nLb.LIZ(c1432250nGW.f).LIZIZ().LJIIJ();
        if (i >= 0 && i <= ((ArrayList) c1432250nGW.w).size()) {
            if (Intrinsics.areEqual(charSequence, C1621630sBy.LJJIII(R.string.__res_0x7f1195c8))) {
                c1432420nGn.LIZ.LLLLJI(interfaceC1432230nGULJIIJ.LIZLLL(c1432250nGW.j), null);
                return;
            }
            if (Intrinsics.areEqual(charSequence, C1621630sBy.LJJIII(R.string.__res_0x7f1195d9))) {
                EffectCategoryResponse effectCategoryResponseM4 = liveComposerPresenter.M4(c1432250nGW.j);
                if (effectCategoryResponseM4 == null) {
                    liveComposerPresenter.A4(c1432250nGW.j, new InterfaceC415360GAh() { // from class: X.0nGr
                        @Override // X.InterfaceC415360GAh
                        public final void LIZ(EffectCategoryResponse effectCategoryResponse) {
                            boolean z;
                            loadingStatusView.LIZ();
                            List<Effect> totalEffects = effectCategoryResponse.getTotalEffects();
                            if (totalEffects != null) {
                                c1432420nGn.LIZ.LLLLIL(totalEffects);
                            }
                            C1432250nGW c1432250nGW2 = c1432250nGW;
                            C1432420nGn c1432420nGn2 = c1432420nGn;
                            List<Effect> totalEffects2 = effectCategoryResponse.getTotalEffects();
                            if (totalEffects2 != null && !totalEffects2.isEmpty()) {
                                z = true;
                            } else {
                                z = false;
                            }
                            c1432250nGW2.getClass();
                            C1432250nGW.LJJIII(c1432420nGn2, !z);
                        }
                    });
                    loadingStatusView.LIZLLL();
                    liveComposerPresenter.L4(c1432250nGW.j);
                    return;
                } else {
                    c1432420nGn.LIZ.LLLLIL(effectCategoryResponseM4.getTotalEffects());
                    LJJIII(c1432420nGn, effectCategoryResponseM4.getTotalEffects().isEmpty());
                    return;
                }
            }
            if (Intrinsics.areEqual(C1621630sBy.LJJIII(R.string.__res_0x7f1195cb), charSequence) && (c1432400nGl = c1432250nGW.x) != null) {
                c1432400nGl.LJIIJ = System.currentTimeMillis();
            }
            loadingStatusView.LIZLLL();
            liveComposerPresenter.J4(c1432250nGW.j, ((EffectCategoryModel) ((ArrayList) c1432250nGW.w).get(i)).getKey(), c1432250nGW.k, new InterfaceC1423760n2p() { // from class: X.0nGb
                @Override // X.InterfaceC1423760n2p
                public final void LIZ() {
                    String str;
                    loadingStatusView.LIZJ();
                    if (Intrinsics.areEqual(C1621630sBy.LJJIII(R.string.__res_0x7f1195cb), charSequence)) {
                        C1432250nGW c1432250nGW2 = c1432250nGW;
                        C1432400nGl c1432400nGl2 = c1432250nGW2.x;
                        if (c1432400nGl2 != null) {
                            c1432400nGl2.LJIIJJI = System.currentTimeMillis();
                            if (!C1428340nAD.LIZ(c1432250nGW2.h)) {
                                if (c1432250nGW2.n == 0) {
                                    str = "live_take_page";
                                } else {
                                    str = "live_take_detail";
                                }
                                C1432260nGX.LJIILL("10001", c1432400nGl2, str);
                            }
                        }
                        c1432250nGW.x = null;
                    }
                }

                @Override // X.InterfaceC1423760n2p
                public final void LIZIZ(List<Effect> effectList, EffectDataFetchCacheType cacheType) {
                    String effectId;
                    String effectId2;
                    Intrinsics.checkNotNullParameter(effectList, "effectList");
                    Intrinsics.checkNotNullParameter(cacheType, "cacheType");
                    loadingStatusView.LIZ();
                    if (c1432250nGW.p != null && Intrinsics.areEqual(C1621630sBy.LJJIII(R.string.__res_0x7f1195cb), charSequence)) {
                        Iterator<T> it = effectList.iterator();
                        int i2 = 0;
                        while (true) {
                            if (!it.hasNext()) {
                                break;
                            }
                            int i3 = i2 + 1;
                            String effect_id = ((Effect) it.next()).getEffect_id();
                            Effect effect = c1432250nGW.p;
                            if (effect != null) {
                                effectId2 = effect.getEffectId();
                            } else {
                                effectId2 = null;
                            }
                            if (Intrinsics.areEqual(effect_id, effectId2)) {
                                if (i2 >= 0) {
                                    effectList.remove(i2);
                                }
                            } else {
                                i2 = i3;
                            }
                        }
                        Effect effect2 = c1432250nGW.p;
                        if (effect2 != null) {
                            effectList.add(0, effect2);
                        }
                        if (!effectList.isEmpty()) {
                            String effect_id2 = effectList.get(0).getEffect_id();
                            Effect effect3 = c1432250nGW.p;
                            if (effect3 != null) {
                                effectId = effect3.getEffectId();
                            } else {
                                effectId = null;
                            }
                            if (Intrinsics.areEqual(effect_id2, effectId)) {
                                c1432420nGn.LIZ.f3319m = 0;
                                c1432250nGW.p = null;
                            }
                        }
                    }
                    if (Intrinsics.areEqual(C1621630sBy.LJJIII(R.string.__res_0x7f1195cb), charSequence)) {
                        C1432400nGl c1432400nGl2 = c1432250nGW.x;
                        if (c1432400nGl2 != null) {
                            c1432400nGl2.LJIIJJI = System.currentTimeMillis();
                        }
                        C1432400nGl c1432400nGl3 = c1432250nGW.x;
                        if (c1432400nGl3 != null) {
                            c1432400nGl3.LJI = cacheType;
                        }
                    }
                    if (Intrinsics.areEqual(C1621630sBy.LJJIII(R.string.__res_0x7f1195cb), charSequence)) {
                        C1432250nGW c1432250nGW2 = c1432250nGW;
                        C1432420nGn c1432420nGn2 = c1432420nGn;
                        c1432250nGW2.getClass();
                        if (MultiAnchorEffectHelper.Companion.LJ().booleanValue()) {
                            c1432420nGn2.LIZ.LLLLL(c1432250nGW2.q);
                        }
                    }
                    C1432020nG9 c1432020nG9 = c1432420nGn.LIZ;
                    final CharSequence charSequence2 = charSequence;
                    final C1432250nGW c1432250nGW3 = c1432250nGW;
                    c1432020nG9.LLLLJI(effectList, new InterfaceC1372780lib() { // from class: X.0nGh
                        @Override // X.InterfaceC1372780lib
                        public final void LIZ() {
                            String str;
                            if (Intrinsics.areEqual(C1621630sBy.LJJIII(R.string.__res_0x7f1195cb), charSequence2)) {
                                C1432250nGW c1432250nGW4 = c1432250nGW3;
                                C1432400nGl c1432400nGl4 = c1432250nGW4.x;
                                if (c1432400nGl4 != null) {
                                    c1432400nGl4.LJIIL = System.currentTimeMillis();
                                    if (!C1428340nAD.LIZ(c1432250nGW4.h)) {
                                        if (c1432250nGW4.n == 0) {
                                            str = "live_take_page";
                                        } else {
                                            str = "live_take_detail";
                                        }
                                        C1432260nGX.LJIILL("0", c1432400nGl4, str);
                                    }
                                }
                                c1432250nGW3.x = null;
                            }
                        }
                    });
                }
            });
        }
    }

    public final void LJJIFFI(int i, Sticker sticker, boolean z, boolean z2, C1431610nFU c1431610nFU) {
        long id;
        LinearLayoutManager linearLayoutManager;
        View view;
        RecyclerView recyclerView;
        C1428190n9y.LIZLLL(this.h).LIZJ(this.f, Integer.valueOf(i));
        if (sticker != null) {
            id = sticker.getId();
        } else {
            id = 0;
        }
        C1432020nG9 c1432020nG9 = this.r;
        if (c1432020nG9 != null) {
            c1432020nG9.LLLLLLJ(id, sticker, false);
        }
        C1432020nG9 c1432020nG92 = this.r;
        if (c1432020nG92 != null) {
            int iIndexOf = ((ArrayList) c1432020nG92.i).indexOf(Long.valueOf(id));
            if (iIndexOf >= 0 && z2) {
                WeakReference<View> weakReference = this.f3323t;
                RecyclerView.LayoutManager layoutManager = null;
                if (weakReference != null && (view = weakReference.get()) != null && (recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.wqc)) != null) {
                    layoutManager = recyclerView.getLayoutManager();
                }
                if ((layoutManager instanceof LinearLayoutManager) && (linearLayoutManager = (LinearLayoutManager) layoutManager) != null) {
                    linearLayoutManager.scrollToPositionWithOffset(iIndexOf, 0);
                }
            }
        }
        if (this.i) {
            int size = ((ArrayList) this.w).size();
            for (int i2 = 0; i2 < size; i2++) {
                C1432020nG9 c1432020nG93 = this.l.get(i2);
                if (c1432020nG93 != null) {
                    c1432020nG93.LLLLLLJ(id, sticker, z);
                }
            }
        } else {
            int size2 = ((ArrayList) this.f3322m).size();
            for (int i3 = 0; i3 < size2; i3++) {
                C1432020nG9 c1432020nG94 = this.l.get(i3);
                if (c1432020nG94 != null) {
                    c1432020nG94.LLLLLLJ(id, sticker, false);
                }
            }
        }
        InterfaceC1432830nHS interfaceC1432830nHS = this.o;
        if (interfaceC1432830nHS != null) {
            interfaceC1432830nHS.LIZ(this.d, sticker, i, c1431610nFU);
        }
        this.d = sticker;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1432250nGW(Context context, Sticker sticker, InterfaceC1432340nGf presenter, LiveEffectContextFactoryDelegate$Type type, LiveEffectScene scene, String panel, int i) {
        super(context, LayoutInflater.from(context));
        Intrinsics.checkNotNullParameter(presenter, "presenter");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(panel, "panel");
        this.d = sticker;
        this.e = presenter;
        this.f = type;
        this.g = null;
        this.h = scene;
        this.i = true;
        this.j = panel;
        this.k = i;
        this.l = new SparseArray<>();
        this.f3322m = new ArrayList();
        this.q = new ArrayList<>();
        this.w = new ArrayList();
        this.y = -1;
    }
}
