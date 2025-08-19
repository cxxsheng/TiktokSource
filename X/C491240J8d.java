package X;

import Y.ACListenerS42S0100000_4;
import Y.ACListenerS48S0100000_11;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.graphics.Rect;
import android.text.InputFilter;
import android.text.Spanned;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.util.ResUtils;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.DevicesUtil;
import com.bytedance.bdp.bdpbase.util.InputMethodUtil;
import com.bytedance.bdp.bdpbase.util.UIUtils;
import com.bytedance.bdp.serviceapi.defaults.ui.BdpHostBaseUIService;
import com.bytedance.bdp.serviceapi.hostimpl.aweme.BdpAwemeService;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.service.protocol.im.ImService;
import com.minigame.merge.miniapp.keyboarddetect.KeyBoardHeightService;
import com.minigame.merge.miniapp.titlemenu.more.MoreMenuV2Dialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.titlemenu.MenuHelper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.ALambdaS948S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt___RangesKt;
import t.TimonTransmit;

/* renamed from: X.0J8d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C491240J8d {
    public final MoreMenuV2Dialog LIZ;
    public final BdpAppContext LIZIZ;
    public final Set<Integer> LIZJ;
    public final List<Object> LIZLLL;
    public LinearLayout LJ;
    public RecyclerView LJFF;
    public C491370J8q LJI;
    public LinearLayout LJII;
    public AppCompatEditText LJIIIIZZ;
    public TextView LJIIIZ;
    public TextView LJIIJ;
    public View LJIIJJI;
    public int LJIIL;

    public final LinearLayout LIZ() {
        LinearLayout linearLayout = this.LJ;
        if (linearLayout != null) {
            return linearLayout;
        }
        Intrinsics.throwUninitializedPropertyAccessException("rootLayout");
        return null;
    }

    public final void LIZIZ() {
        LinearLayout linearLayout = this.LJII;
        AppCompatEditText appCompatEditText = null;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("shareEditContainer");
            linearLayout = null;
        }
        linearLayout.setVisibility(8);
        View view = this.LJIIJJI;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("keyboardPlaceholder");
            view = null;
        }
        view.setVisibility(8);
        AppCompatEditText appCompatEditText2 = this.LJIIIIZZ;
        if (appCompatEditText2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("editText");
        } else {
            appCompatEditText = appCompatEditText2;
        }
        InputMethodUtil.hideSoftKeyboard(appCompatEditText, this.LIZIZ.getApplicationContext());
    }

    public final void LIZLLL() {
        Iterator<Integer> it = this.LIZJ.iterator();
        while (it.hasNext()) {
            int iIntValue = it.next().intValue();
            RecyclerView recyclerView = this.LJFF;
            if (recyclerView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("contactRecyclerView");
                recyclerView = null;
            }
            C491380J8r c491380J8r = (C491380J8r) recyclerView.findViewHolderForLayoutPosition(iIntValue);
            if (c491380J8r != null) {
                c491380J8r.a.updateSelectedStatus(false);
            }
        }
        this.LIZJ.clear();
    }

    public final void LJ(final List<? extends Object> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        if (data.isEmpty()) {
            BdpLogger.i("ContactShareLayout", "updateData, new data size = 0");
            LIZ().setVisibility(8);
            return;
        }
        RecyclerView recyclerView = this.LJFF;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contactRecyclerView");
            recyclerView = null;
        }
        TimonTransmit.android_view_View_post(recyclerView, new Runnable() { // from class: X.0J8e
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                List<Object> list = data;
                List<Object> listSubList = list.subList(0, RangesKt___RangesKt.coerceAtMost(list.size(), 10));
                ((ArrayList) this.LIZLLL).clear();
                ((ArrayList) this.LIZLLL).addAll(listSubList);
                Object[] objArr = new Object[1];
                StringBuilder sb = StringBuilderCache.get();
                sb.append("updateData, new data size = ");
                sb.append(listSubList.size());
                sb.append(", old data size = ");
                C491370J8q c491370J8q = this.LJI;
                C491370J8q c491370J8q2 = null;
                if (c491370J8q == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("contactListAdapter");
                    c491370J8q = null;
                }
                sb.append(c491370J8q.getItemCount() - 1);
                objArr[0] = StringBuilderCache.release(sb);
                BdpLogger.i("ContactShareLayout", objArr);
                C491370J8q c491370J8q3 = this.LJI;
                if (c491370J8q3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("contactListAdapter");
                } else {
                    c491370J8q2 = c491370J8q3;
                }
                c491370J8q2.notifyDataSetChanged();
                this.LIZ().setVisibility(0);
            }
        });
    }

    public final View LIZJ(LayoutInflater layoutInflater) {
        int screenHeight;
        Intrinsics.checkNotNullParameter(layoutInflater, "layoutInflater");
        TextView textView = null;
        View viewInflate = layoutInflater.inflate(R.layout.__res_0x7f0d2545, (ViewGroup) null);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.qro);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "view.findViewById(R.id.menu_friend_share_root)");
        LinearLayout linearLayout = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        Intrinsics.checkNotNullParameter(linearLayout, "<set-?>");
        this.LJ = linearLayout;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.qrg);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "view.findViewById(R.id.menu_contact_share_list)");
        this.LJFF = (RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.qrj);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "view.findViewById(R.id.m…end_share_edit_container)");
        this.LJII = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.qrk);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "view.findViewById(R.id.m…u_friend_share_edit_text)");
        this.LJIIIIZZ = (AppCompatEditText) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.qri);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "view.findViewById(R.id.menu_friend_share_cancel)");
        this.LJIIIZ = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.qrp);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "view.findViewById(R.id.menu_friend_share_send)");
        this.LJIIJ = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.nw4);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "view.findViewById(R.id.keyboard_placeholder)");
        this.LJIIJJI = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        this.LJI = new C491370J8q(this.LIZIZ, this.LIZLLL, this.LIZJ, new ALambdaS948S0100000_11(this, 477));
        RecyclerView recyclerView = this.LJFF;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contactRecyclerView");
            recyclerView = null;
        }
        C491370J8q c491370J8q = this.LJI;
        if (c491370J8q == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contactListAdapter");
            c491370J8q = null;
        }
        recyclerView.setAdapter(c491370J8q);
        RecyclerView recyclerView2 = this.LJFF;
        if (recyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contactRecyclerView");
            recyclerView2 = null;
        }
        RecyclerView recyclerView3 = this.LJFF;
        if (recyclerView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contactRecyclerView");
            recyclerView3 = null;
        }
        recyclerView2.setLayoutManager(new LinearLayoutManager(recyclerView3.getContext(), 0, false));
        RecyclerView recyclerView4 = this.LJFF;
        if (recyclerView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contactRecyclerView");
            recyclerView4 = null;
        }
        recyclerView4.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: X.0J8l
            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
                float fDip2Px;
                float fDip2Px2;
                Intrinsics.checkNotNullParameter(outRect, "outRect");
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(parent, "parent");
                Intrinsics.checkNotNullParameter(state, "state");
                super.getItemOffsets(outRect, view, parent, state);
                int childAdapterPosition = parent.getChildAdapterPosition(view);
                if (childAdapterPosition > 0) {
                    fDip2Px = UIUtils.dip2Px(this.a.LIZIZ.getApplicationContext(), 4.0f);
                } else {
                    fDip2Px = UIUtils.dip2Px(this.a.LIZIZ.getApplicationContext(), 8.0f);
                }
                outRect.left = (int) fDip2Px;
                C491370J8q c491370J8q2 = this.a.LJI;
                if (c491370J8q2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("contactListAdapter");
                    c491370J8q2 = null;
                }
                if (childAdapterPosition < c491370J8q2.getItemCount() - 1) {
                    fDip2Px2 = UIUtils.dip2Px(this.a.LIZIZ.getApplicationContext(), 4.0f);
                } else {
                    fDip2Px2 = UIUtils.dip2Px(this.a.LIZIZ.getApplicationContext(), 8.0f);
                }
                outRect.right = (int) fDip2Px2;
            }
        });
        final Ref.IntRef intRef = new Ref.IntRef();
        intRef.element = (int) UIUtils.dip2Px(this.LIZIZ.getApplicationContext(), 154.0f);
        if (LIZ().getResources().getConfiguration().orientation == 2) {
            AppCompatEditText appCompatEditText = this.LJIIIIZZ;
            if (appCompatEditText == null) {
                Intrinsics.throwUninitializedPropertyAccessException("editText");
                appCompatEditText = null;
            }
            AppCompatEditText appCompatEditText2 = this.LJIIIIZZ;
            if (appCompatEditText2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("editText");
                appCompatEditText2 = null;
            }
            ViewGroup.LayoutParams layoutParams = appCompatEditText2.getLayoutParams();
            if (((BdpAwemeService) BdpManager.getInst().getService(BdpAwemeService.class)).isPad()) {
                screenHeight = DuxUnitExtensionKt.dp2px(107);
            } else {
                screenHeight = DevicesUtil.getScreenHeight(LIZ().getContext()) - DuxUnitExtensionKt.dp2px(283);
            }
            intRef.element = screenHeight;
            layoutParams.height = screenHeight;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(appCompatEditText, layoutParams);
            ViewGroup.LayoutParams layoutParams2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LIZ(), R.id.qrh).getLayoutParams();
            Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
            ((LinearLayout.LayoutParams) layoutParams2).topMargin = DuxUnitExtensionKt.dp2px(12);
        }
        ((KeyBoardHeightService) this.LIZIZ.getService(KeyBoardHeightService.class)).addObserver(new C0JSZ() { // from class: X.0J8f
            @Override // X.C0JSZ
            public final void onKeyboardHeightChanged(int i, int i2) {
                boolean zIsKeyboardActive = UIUtils.isKeyboardActive(i);
                int iDip2Px = (int) UIUtils.dip2Px(this.a.LIZIZ.getApplicationContext(), 52.0f);
                View view = null;
                if (zIsKeyboardActive) {
                    this.a.LJIIL = i;
                    AnimatorSet animatorSet = new AnimatorSet();
                    C491240J8d c491240J8d = this.a;
                    Animator[] animatorArr = new Animator[2];
                    MenuHelper menuHelper = MenuHelper.INSTANCE;
                    AppCompatEditText appCompatEditText3 = c491240J8d.LJIIIIZZ;
                    if (appCompatEditText3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("editText");
                        appCompatEditText3 = null;
                    }
                    animatorArr[0] = menuHelper.createChangeHeightAnimator(appCompatEditText3, iDip2Px, 200L);
                    View view2 = c491240J8d.LJIIJJI;
                    if (view2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("keyboardPlaceholder");
                    } else {
                        view = view2;
                    }
                    animatorArr[1] = menuHelper.createChangeHeightAnimator(view, c491240J8d.LJIIL, 200L);
                    animatorSet.playTogether(animatorArr);
                    animatorSet.start();
                    return;
                }
                AnimatorSet animatorSet2 = new AnimatorSet();
                C491240J8d c491240J8d2 = this.a;
                Ref.IntRef intRef2 = intRef;
                Animator[] animatorArr2 = new Animator[2];
                MenuHelper menuHelper2 = MenuHelper.INSTANCE;
                AppCompatEditText appCompatEditText4 = c491240J8d2.LJIIIIZZ;
                if (appCompatEditText4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("editText");
                    appCompatEditText4 = null;
                }
                animatorArr2[0] = menuHelper2.createChangeHeightAnimator(appCompatEditText4, intRef2.element, 200L);
                View view3 = c491240J8d2.LJIIJJI;
                if (view3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("keyboardPlaceholder");
                } else {
                    view = view3;
                }
                animatorArr2[1] = menuHelper2.createChangeHeightAnimator(view, 0, 200L);
                animatorSet2.playTogether(animatorArr2);
                animatorSet2.start();
            }
        });
        AppCompatEditText appCompatEditText3 = this.LJIIIIZZ;
        if (appCompatEditText3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("editText");
            appCompatEditText3 = null;
        }
        appCompatEditText3.setFilters(new C494290JJw[]{new InputFilter.LengthFilter() { // from class: X.0JJw
            {
                super(LivePhotoEditExperiments.DEFAULT);
            }

            @Override // android.text.InputFilter.LengthFilter, android.text.InputFilter
            public final CharSequence filter(CharSequence source, int i, int i2, Spanned dest, int i3, int i4) {
                Intrinsics.checkNotNullParameter(source, "source");
                Intrinsics.checkNotNullParameter(dest, "dest");
                int max = getMax() - (dest.length() - (i4 - i3));
                if (max <= 0) {
                    ((BdpHostBaseUIService) BdpManager.getInst().getService(BdpHostBaseUIService.class)).showToast(this.a.LIZIZ.getApplicationContext(), ResUtils.getString(R.string.__res_0x7f115cf0), null);
                    return "";
                }
                if (max >= i2 - i) {
                    return null;
                }
                int i5 = max + i;
                if (Character.isHighSurrogate(source.charAt(i5 - 1)) && i5 - 1 == i) {
                    ((BdpHostBaseUIService) BdpManager.getInst().getService(BdpHostBaseUIService.class)).showToast(this.a.LIZIZ.getApplicationContext(), ResUtils.getString(R.string.__res_0x7f115cf0), null);
                    return "";
                }
                return source.subSequence(i, i5);
            }
        }});
        LIZIZ();
        TextView textView2 = this.LJIIIZ;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cancelButton");
            textView2 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView2, new ACListenerS42S0100000_4(this, 129));
        TextView textView3 = this.LJIIJ;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sendButton");
        } else {
            textView = textView3;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS48S0100000_11(this, 27));
        LJ(((ImService) this.LIZIZ.getService(ImService.class)).getRecentContactCache());
        return LIZ();
    }

    public C491240J8d(MoreMenuV2Dialog menu, BdpAppContext appContext) {
        Intrinsics.checkNotNullParameter(menu, "menu");
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.LIZ = menu;
        this.LIZIZ = appContext;
        this.LIZJ = new LinkedHashSet();
        this.LIZLLL = new ArrayList();
    }
}
