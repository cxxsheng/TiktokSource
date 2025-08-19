package com.bytedance.android.live.livepkaudience.dialog;

import X.C05F3;
import X.C0BUH;
import X.C0XF0;
import X.C1989407k1;
import X.C295380BbB;
import X.C800302xi;
import X.C849740XEz;
import X.C980803lj;
import X.InterfaceC295490BbM;
import Y.ASListenerS2S0100000_6;
import android.content.Context;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.ScreenUtils;
import com.bytedance.android.live.core.utils.TextWatcherAdapter;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.livepkaudience.dialog.PkTalkRoomSearchFragment;
import com.bytedance.android.livesdk.chatroom.ui.SSLinearLayoutManager;
import com.ss.android.ugc.aweme.R;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS302S0000000_6;
import kotlin.jvm.internal.ALambdaS837S0100000_6;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes52.dex */
public final class PkTalkRoomSearchFragment extends C0BUH implements InterfaceC295490BbM {
    public ViewGroup g;
    public EditText h;
    public View j;
    public View k;
    public RecyclerView l;
    public final int f = -1;

    /* renamed from: m, reason: collision with root package name */
    public final LinkedList<Object> f5990m = new LinkedList<>();
    public final Lazy n = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS302S0000000_6.get$arr$(177));
    public final Lazy o = LazyKt__LazyJVMKt.lazy(new ALambdaS837S0100000_6(this, 150));
    public boolean p = true;

    @Override // X.AbstractC293330BUy, X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/android/live/livepkaudience/dialog/PkTalkRoomSearchFragment";
    }

    @Override // X.AbstractC293330BUy, X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "PkTalkRoomSearchFragment";
    }

    @Override // X.AbstractC293330BUy
    public final String getTitle() {
        return "";
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        Intrinsics.throwUninitializedPropertyAccessException("presenter");
        throw null;
    }

    @Override // X.AbstractC293330BUy
    public final float uV() {
        return UtilityKotlinExtentionsKt.LJIIJJI(ScreenUtils.getScreenHeight() * 0.73f);
    }

    @Override // X.AbstractC293330BUy
    public final ViewGroup vV() {
        ViewGroup viewGroup = this.g;
        if (viewGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTopView");
            return null;
        }
        return viewGroup;
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Intrinsics.throwUninitializedPropertyAccessException("presenter");
        throw null;
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        final String str;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.s8c);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.l = (RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        Intrinsics.checkNotNullExpressionValue(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._2fh_res_0x7f0ab8e6), "findViewById(...)");
        View view2 = this.k;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cancelBtn");
            view2 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, C05F3.LIZ(500L, new ALambdaS890S0100000_6(this, 473)));
        View view3 = this.j;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clearBtn");
            view3 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view3, C05F3.LIZ(500L, new ALambdaS890S0100000_6(this, 474)));
        EditText editText = this.h;
        if (editText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("searchEt");
            editText = null;
        }
        editText.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: X.0BbN
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                PkTalkRoomSearchFragment pkTalkRoomSearchFragment = this.a;
                if (i == 3) {
                    EditText editText2 = pkTalkRoomSearchFragment.h;
                    if (editText2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("searchEt");
                        editText2 = null;
                    }
                    Editable text = editText2.getText();
                    Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
                    if (text.length() > 0) {
                        pkTalkRoomSearchFragment.p = true;
                        pkTalkRoomSearchFragment.f5990m.clear();
                        RecyclerView recyclerView = pkTalkRoomSearchFragment.l;
                        if (recyclerView == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("searchResultView");
                            recyclerView = null;
                        }
                        recyclerView.scrollToPosition(0);
                        Intrinsics.throwUninitializedPropertyAccessException("presenter");
                        throw null;
                    }
                    ToastUtil.centerToast("请输入用户名字/抖音号");
                    return true;
                }
                pkTalkRoomSearchFragment.getClass();
                return false;
            }
        });
        EditText editText2 = this.h;
        if (editText2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("searchEt");
            editText2 = null;
        }
        editText2.addTextChangedListener(new TextWatcherAdapter() { // from class: X.0BbO
            @Override // com.bytedance.android.live.core.utils.TextWatcherAdapter, android.text.TextWatcher
            public final void afterTextChanged(Editable editable) {
                EditText editText3 = this.a.h;
                View view4 = null;
                if (editText3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("searchEt");
                    editText3 = null;
                }
                if (TextUtils.isEmpty(editText3.getText())) {
                    View view5 = this.a.j;
                    if (view5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("clearBtn");
                    } else {
                        view4 = view5;
                    }
                    UtilityKotlinExtentionsKt.LJIJI(view4);
                    return;
                }
                View view6 = this.a.j;
                if (view6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("clearBtn");
                } else {
                    view4 = view6;
                }
                UtilityKotlinExtentionsKt.LJIL(view4);
            }
        });
        if (this.f == 1) {
            str = "invite";
        } else {
            str = "apply";
        }
        ((C849740XEz) this.n.getValue()).LLLLJI(C1989407k1.class, new C0XF0<C1989407k1, C295380BbB>(str, this) { // from class: X.0Bb4
            public final String b;
            public final InterfaceC295490BbM c;

            {
                Intrinsics.checkNotNullParameter(str, "requestPage");
                Intrinsics.checkNotNullParameter(this, "listener");
                this.b = str;
                this.c = this;
            }

            @Override // X.C0XF0
            public final void LIZIZ(RecyclerView.ViewHolder holder, C1989407k1 item) {
                Intrinsics.checkNotNullParameter(holder, "holder");
                Intrinsics.checkNotNullParameter(item, "item");
                holder.getClass();
                item.getClass();
                throw null;
            }

            @Override // X.C0XF0
            public final RecyclerView.ViewHolder LIZLLL(LayoutInflater inflater, ViewGroup parent) throws Throwable {
                Intrinsics.checkNotNullParameter(inflater, "inflater");
                Intrinsics.checkNotNullParameter(parent, "parent");
                final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3d14, parent, false);
                List<InterfaceC295390BbC> listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new InterfaceC295390BbC[]{C295320Bb5.LIZ, C295330Bb6.LIZ, C295350Bb8.LIZ, C295790Bbq.LIZ});
                final LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(listListOf, 10)), 16));
                for (InterfaceC295390BbC interfaceC295390BbC : listListOf) {
                    AbstractC295400BbD abstractC295400BbDLIZIZ = interfaceC295390BbC.LIZIZ();
                    Context context = inflater.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    Pair pair = new Pair(abstractC295400BbDLIZIZ, interfaceC295390BbC.LIZ(context, (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.rx5)));
                    linkedHashMap.put(pair.getFirst(), pair.getSecond());
                }
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                final InterfaceC295490BbM interfaceC295490BbM = this.c;
                final String str2 = this.b;
                return new RecyclerView.ViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, interfaceC295490BbM, str2, linkedHashMap) { // from class: X.0BbB
                    public final Map<AbstractC295400BbD, View> a;
                    public final FrameLayout b;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                        Intrinsics.checkNotNullParameter(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "itemView");
                        Intrinsics.checkNotNullParameter(interfaceC295490BbM, "listener");
                        Intrinsics.checkNotNullParameter(str2, "requestPage");
                        Intrinsics.checkNotNullParameter(linkedHashMap, "type2View");
                        this.a = linkedHashMap;
                        Intrinsics.checkNotNullExpressionValue(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.j0l), "findViewById(...)");
                        Intrinsics.checkNotNullExpressionValue(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.rx5), "findViewById(...)");
                        Intrinsics.checkNotNullExpressionValue(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.tv_name), "findViewById(...)");
                        Intrinsics.checkNotNullExpressionValue(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.yep), "findViewById(...)");
                        Intrinsics.checkNotNullExpressionValue(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.b_0), "findViewById(...)");
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._39k_res_0x7f0ac3f7);
                        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
                        this.b = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
                    }
                };
            }
        });
        ((C849740XEz) this.n.getValue()).LLLLJI(C800302xi.class, new C0XF0<C800302xi, C980803lj>() { // from class: X.03lk
            @Override // X.C0XF0
            public final void LIZIZ(RecyclerView.ViewHolder viewHolder, C800302xi item) {
                C980803lj holder = (C980803lj) viewHolder;
                Intrinsics.checkNotNullParameter(holder, "holder");
                Intrinsics.checkNotNullParameter(item, "item");
                item.getClass();
                holder.a.setText(R.string.__res_0x7f11aaf6);
            }

            @Override // X.C0XF0
            public final RecyclerView.ViewHolder LIZLLL(LayoutInflater inflater, ViewGroup parent) throws Throwable {
                Intrinsics.checkNotNullParameter(inflater, "inflater");
                Intrinsics.checkNotNullParameter(parent, "parent");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3d13, parent, false);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
                return new C980803lj(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            }
        });
        RecyclerView recyclerView = this.l;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("searchResultView");
            recyclerView = null;
        }
        recyclerView.setAdapter((RecyclerView.Adapter) this.n.getValue());
        RecyclerView recyclerView2 = this.l;
        if (recyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("searchResultView");
            recyclerView2 = null;
        }
        recyclerView2.setLayoutManager(new SSLinearLayoutManager(getContext(), 1));
        RecyclerView recyclerView3 = this.l;
        if (recyclerView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("searchResultView");
            recyclerView3 = null;
        }
        recyclerView3.setItemViewCacheSize(8);
        RecyclerView recyclerView4 = this.l;
        if (recyclerView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("searchResultView");
            recyclerView4 = null;
        }
        recyclerView4.setItemAnimator(null);
        RecyclerView recyclerView5 = this.l;
        if (recyclerView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("searchResultView");
            recyclerView5 = null;
        }
        recyclerView5.addOnScrollListener(new ASListenerS2S0100000_6(this, 12));
        Intrinsics.throwUninitializedPropertyAccessException("presenter");
        throw null;
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3bdb, viewGroup, false);
        ViewGroup viewGroup2 = null;
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d3a64, (ViewGroup) null);
        Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup3 = (ViewGroup) viewInflate;
        this.g = viewGroup3;
        if (viewGroup3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTopView");
            viewGroup3 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup3, R.id.w8e);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.h = (EditText) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        ViewGroup viewGroup4 = this.g;
        if (viewGroup4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTopView");
            viewGroup4 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup4, R.id.v44);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.j = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        ViewGroup viewGroup5 = this.g;
        if (viewGroup5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTopView");
        } else {
            viewGroup2 = viewGroup5;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id.cancel_btn);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.k = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
