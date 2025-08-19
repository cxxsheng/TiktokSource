package X;

import Y.ACListenerS80S0100000_43;
import Y.AObjectS180S0100000_43;
import Y.AObjectS521S0100000_43;
import Y.ARunnableS344S0100000_6;
import android.app.Activity;
import android.content.res.Resources;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MediatorLiveData;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.live.revlink.impl.pk.ui.PKRivalsSearchHistoryView;
import com.bytedance.android.live.revlink.impl.pk.ui.PKRivalsSearchRankListView;
import com.bytedance.android.live.revlink.impl.pk.ui.PKRivalsSearchRankTabColumn;
import com.bytedance.android.live.revlink.impl.pk.utils.SearchSourceFlag;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.android.livesdk.chatroom.ui.SSLinearLayoutManager;
import com.bytedance.android.livesdk.link.model.IBattleRivalsWithTab;
import com.bytedance.android.livesdk.link.model.IGroupRivals;
import com.bytedance.android.livesdk.link.model.IRivalRankRecommendResponse;
import com.bytedance.android.livesdk.revenue.log.LogCommon;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.android.ugc.aweme.R;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.179A, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C179A extends LiveRecyclableWidget implements InterfaceC210253179k, InterfaceC1104804Dr {
    public final AnonymousClass1765 a;
    public final InterfaceC210136174x b;
    public final View c;
    public final boolean d;
    public final String e;
    public final AnonymousClass1786 f;
    public boolean g;
    public ImageView h;
    public EditText i;
    public ImageView j;
    public RecyclerView k;
    public PKRivalsSearchHistoryView l;

    /* renamed from: m, reason: collision with root package name */
    public View f4408m;
    public final List<Pair<IGroupRivals.GroupType, PKRivalsSearchRankListView>> n;
    public IGroupRivals.GroupType o;
    public final C179G p;
    public PKRivalsSearchRankListView q;
    public PKRivalsSearchRankListView r;
    public final Lazy s;

    /* renamed from: t, reason: collision with root package name */
    public final List<String> f4409t;
    public Disposable u;
    public final Lazy v;
    public final Lazy w;

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d3e9b;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        this.a.LJIIIIZZ(this);
    }

    @Override // X.InterfaceC1104804Dr
    public final void y3() {
        this.a.LJ();
    }

    public final void Jg() {
        RecyclerView recyclerView = this.k;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSearchHistoryList");
            recyclerView = null;
        }
        recyclerView.setVisibility(8);
    }

    public final void Kg() {
        PKRivalsSearchHistoryView pKRivalsSearchHistoryView = this.l;
        if (pKRivalsSearchHistoryView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSearchHistoryView");
            pKRivalsSearchHistoryView = null;
        }
        pKRivalsSearchHistoryView.setVisibility(8);
    }

    public final void Ig() {
        Object systemService;
        Object systemService2;
        Activity activityLIZ = C1295704vQ.LIZ(getContext());
        EditText editText = null;
        if (activityLIZ != null) {
            systemService = activityLIZ.getSystemService("input_method");
        } else {
            systemService = null;
        }
        if (systemService instanceof InputMethodManager) {
            Activity activityLIZ2 = C1295704vQ.LIZ(getContext());
            if (activityLIZ2 != null) {
                systemService2 = activityLIZ2.getSystemService("input_method");
            } else {
                systemService2 = null;
            }
            Intrinsics.checkNotNull(systemService2, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
            InputMethodManager inputMethodManager = (InputMethodManager) systemService2;
            EditText editText2 = this.i;
            if (editText2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mSearchEt");
            } else {
                editText = editText2;
            }
            inputMethodManager.hideSoftInputFromWindow(editText.getWindowToken(), 0);
        }
    }

    public final void uh() {
        int i;
        String str;
        String str2;
        String strLIZ;
        EditText editText = this.i;
        EditText editText2 = null;
        if (editText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSearchEt");
            editText = null;
        }
        Editable text = editText.getText();
        Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
        boolean z = true;
        if (text.length() > 0) {
            Ig();
            AnonymousClass1765 anonymousClass1765 = this.a;
            EditText editText3 = this.i;
            if (editText3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mSearchEt");
                editText3 = null;
            }
            anonymousClass1765.LJIIIZ(0, 20, editText3.getText().toString(), "", this.e, true);
            Jg();
            Kg();
            View view = this.f4408m;
            if (view == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mSearchBaseView");
                view = null;
            }
            view.setVisibility(8);
            EditText editText4 = this.i;
            if (editText4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mSearchEt");
            } else {
                editText2 = editText4;
            }
            editText2.setCursorVisible(false);
            HashMap map = new HashMap();
            map.put("pksearch_type", "0");
            if (this.e.length() > 0) {
                str = "activity";
            } else {
                str = "routine";
            }
            map.put("pk_description", str);
            if (this.e.length() <= 0) {
                z = false;
            }
            String strLJIIZILJ = "";
            if (!z) {
                str2 = "";
            } else {
                str2 = this.e;
            }
            map.put("pk_activity_type", str2);
            C20900016jj c20900016jjLJJJJZI = C20901916k2.LJJJJZI();
            if (c20900016jjLJJJJZI == null || (strLIZ = c20900016jjLJJJJZI.LIZ()) == null) {
                strLIZ = "";
            }
            map.put("anchor_connect_status", strLIZ);
            C20900016jj c20900016jjLJJJJZI2 = C20901916k2.LJJJJZI();
            if (c20900016jjLJJJJZI2 != null) {
                strLJIIZILJ = c20900016jjLJJJJZI2.LJIIZILJ();
            }
            map.put("room_status", strLJIIZILJ);
            map.put("source", this.f.LIZIZ);
            C1148580fsz c1148580fsz = new C1148580fsz();
            new C1148680ft9(c1148580fsz.LIZ).LIZIZ(map);
            C20936016pX c20936016pX = new C20936016pX();
            c20936016pX.LIZIZ(LogCommon.ROOM);
            ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
            RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
            ScopeManager.LIZ.getClass();
            Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
            if (objLJFF != null) {
                ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_pksearch_launch", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
        }
        SearchSourceFlag searchSourceFlag = this.f.LIZ;
        if (searchSourceFlag != SearchSourceFlag.INVITE_LINKING && searchSourceFlag != SearchSourceFlag.MAIN_LINK) {
            i = R.string.__res_0x7f11aaf9;
        } else {
            i = R.string.__res_0x7f119bda;
        }
        C21198317qk.LIZ(i, 0);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        this.a.LJ.observe(this, new AObjectS180S0100000_43(this, (MediatorLiveData<Integer>) 88));
        this.a.LJII.observe(this, new AObjectS180S0100000_43(this, (MediatorLiveData<Integer>) 65));
        this.a.LJIIIIZZ.observe(this, new AObjectS180S0100000_43(this, (MediatorLiveData<Integer>) 66));
    }

    @Override // X.InterfaceC210253179k
    public final void J(String queryWord) {
        Intrinsics.checkNotNullParameter(queryWord, "queryWord");
        Jg();
        Kg();
        View view = this.f4408m;
        EditText editText = null;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSearchBaseView");
            view = null;
        }
        view.setVisibility(8);
        Ig();
        EditText editText2 = this.i;
        if (editText2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSearchEt");
            editText2 = null;
        }
        editText2.setText(queryWord);
        this.g = true;
        EditText editText3 = this.i;
        if (editText3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSearchEt");
        } else {
            editText = editText3;
        }
        editText.setCursorVisible(false);
        Disposable disposable = this.u;
        if (disposable != null && !disposable.isDisposed()) {
            disposable.dispose();
        }
    }

    @Override // X.InterfaceC1104804Dr
    public final void M0(String words) {
        String str;
        String str2;
        String strLIZ;
        Intrinsics.checkNotNullParameter(words, "words");
        boolean z = false;
        this.a.LJIIIZ(0, 20, words, "", this.e, true);
        J(words);
        HashMap map = new HashMap();
        map.put("pksearch_type", ProfileManager.VERSION);
        if (this.e.length() > 0) {
            str = "activity";
        } else {
            str = "routine";
        }
        map.put("pk_description", str);
        if (this.e.length() > 0) {
            z = true;
        }
        String strLJIIZILJ = "";
        if (!z) {
            str2 = "";
        } else {
            str2 = this.e;
        }
        map.put("pk_activity_type", str2);
        C20900016jj c20900016jjLJJJJZI = C20901916k2.LJJJJZI();
        if (c20900016jjLJJJJZI == null || (strLIZ = c20900016jjLJJJJZI.LIZ()) == null) {
            strLIZ = "";
        }
        map.put("anchor_connect_status", strLIZ);
        C20900016jj c20900016jjLJJJJZI2 = C20901916k2.LJJJJZI();
        if (c20900016jjLJJJJZI2 != null) {
            strLJIIZILJ = c20900016jjLJJJJZI2.LJIIZILJ();
        }
        map.put("room_status", strLJIIZILJ);
        map.put("source", this.f.LIZIZ);
        C1148580fsz c1148580fsz = new C1148580fsz();
        new C1148680ft9(c1148580fsz.LIZ).LIZIZ(map);
        C20936016pX c20936016pX = new C20936016pX();
        c20936016pX.LIZIZ(LogCommon.ROOM);
        ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_pksearch_launch", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }

    public final void th(IGroupRivals.GroupType groupType) throws Resources.NotFoundException {
        boolean z;
        if (groupType != this.o) {
            List<Pair<IGroupRivals.GroupType, PKRivalsSearchRankListView>> list = this.n;
            if ((list instanceof Collection) && list.isEmpty()) {
                return;
            }
            Iterator<Pair<IGroupRivals.GroupType, PKRivalsSearchRankListView>> it = list.iterator();
            while (it.hasNext()) {
                if (it.next().getFirst() == groupType) {
                    this.o = groupType;
                    ((PKRivalsSearchRankTabColumn) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.xet)).LIZ(groupType);
                    ViewPager viewPager = (ViewPager) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.xeu);
                    Iterator it2 = ((ArrayList) this.n).iterator();
                    int i = 0;
                    while (true) {
                        if (it2.hasNext()) {
                            if (((Pair) it2.next()).getFirst() == groupType) {
                                break;
                            } else {
                                i++;
                            }
                        } else {
                            i = -1;
                            break;
                        }
                    }
                    viewPager.setCurrentItem(i, true);
                    for (Pair<IGroupRivals.GroupType, PKRivalsSearchRankListView> pair : this.n) {
                        PKRivalsSearchRankListView second = pair.getSecond();
                        if (pair.getFirst() == groupType) {
                            z = true;
                        } else {
                            z = false;
                        }
                        second.k = z;
                        second.LJ();
                    }
                    return;
                }
            }
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) throws Resources.NotFoundException {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.c, R.id.w45);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        ImageView imageView = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.h = imageView;
        ImageView imageView2 = null;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSearchIv");
            imageView = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS80S0100000_43(this, 87));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.c, R.id.du1);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        ImageView imageView3 = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.j = imageView3;
        if (imageView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mClearBt");
            imageView3 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView3, new ACListenerS80S0100000_43(this, 90));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.c, R.id.w8e);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        EditText editText = (EditText) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        this.i = editText;
        if (!this.d) {
            if (editText == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mSearchEt");
            } else {
                TimonTransmit.android_view_View_postDelayed(editText, new ARunnableS344S0100000_6(editText, 27), 100L);
            }
        }
        EditText editText2 = this.i;
        if (editText2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSearchEt");
            editText2 = null;
        }
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(editText2, (View.OnTouchListener) this.w.getValue());
        EditText editText3 = this.i;
        if (editText3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSearchEt");
            editText3 = null;
        }
        editText3.addTextChangedListener((TextWatcher) this.v.getValue());
        EditText editText4 = this.i;
        if (editText4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSearchEt");
            editText4 = null;
        }
        editText4.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: X.179M
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                C179A c179a = this.a;
                if (i == 3) {
                    c179a.uh();
                    return true;
                }
                c179a.getClass();
                return false;
            }
        });
        View viewFindViewById = findViewById(R.id.w9__res_0x7f0a97d8);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        RecyclerView recyclerView = (RecyclerView) viewFindViewById;
        this.k = recyclerView;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSearchHistoryList");
            recyclerView = null;
        }
        recyclerView.setAdapter((RecyclerView.Adapter) this.s.getValue());
        RecyclerView recyclerView2 = this.k;
        if (recyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSearchHistoryList");
            recyclerView2 = null;
        }
        recyclerView2.setLayoutManager(new SSLinearLayoutManager(this.context, 1));
        RecyclerView recyclerView3 = this.k;
        if (recyclerView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSearchHistoryList");
            recyclerView3 = null;
        }
        recyclerView3.setItemViewCacheSize(16);
        View viewFindViewById2 = findViewById(R.id.w_a_res_0x7f0a97da);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        PKRivalsSearchHistoryView pKRivalsSearchHistoryView = (PKRivalsSearchHistoryView) viewFindViewById2;
        this.l = pKRivalsSearchHistoryView;
        if (pKRivalsSearchHistoryView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSearchHistoryView");
            pKRivalsSearchHistoryView = null;
        }
        pKRivalsSearchHistoryView.setCallBack(this);
        View viewFindViewById3 = findViewById(R.id.w4y);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.f4408m = viewFindViewById3;
        EditText editText5 = this.i;
        if (editText5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSearchEt");
            editText5 = null;
        }
        Editable text = editText5.getText();
        Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
        if (text.length() == 0) {
            this.a.LJII();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.c, R.id.b5b);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, new ACListenerS80S0100000_43(this, 93));
        }
        View viewInflate = LayoutInflater.from(this.context).inflate(R.layout.__res_0x7f0d3e96, (ViewGroup) null);
        Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type com.bytedance.android.live.revlink.impl.pk.ui.PKRivalsSearchRankListView");
        this.q = (PKRivalsSearchRankListView) viewInflate;
        View viewInflate2 = LayoutInflater.from(this.context).inflate(R.layout.__res_0x7f0d3e96, (ViewGroup) null);
        Intrinsics.checkNotNull(viewInflate2, "null cannot be cast to non-null type com.bytedance.android.live.revlink.impl.pk.ui.PKRivalsSearchRankListView");
        this.r = (PKRivalsSearchRankListView) viewInflate2;
        PKRivalsSearchRankListView pKRivalsSearchRankListView = this.q;
        if (pKRivalsSearchRankListView != null) {
            DataCenter dataCenter = this.dataCenter;
            Intrinsics.checkNotNullExpressionValue(dataCenter, "dataCenter");
            pKRivalsSearchRankListView.LJFF(dataCenter, IGroupRivals.GroupType.GroupRivalsSearchPopularityRank, this.a, this.f.LIZ);
        }
        PKRivalsSearchRankListView pKRivalsSearchRankListView2 = this.r;
        if (pKRivalsSearchRankListView2 != null) {
            DataCenter dataCenter2 = this.dataCenter;
            Intrinsics.checkNotNullExpressionValue(dataCenter2, "dataCenter");
            pKRivalsSearchRankListView2.LJFF(dataCenter2, IGroupRivals.GroupType.GroupRivalsSearchHourlyRank, this.a, this.f.LIZ);
        }
        PKRivalsSearchRankListView pKRivalsSearchRankListView3 = this.q;
        if (pKRivalsSearchRankListView3 != null) {
            ((ArrayList) this.n).add(TuplesKt.to(IGroupRivals.GroupType.GroupRivalsSearchPopularityRank, pKRivalsSearchRankListView3));
        }
        PKRivalsSearchRankListView pKRivalsSearchRankListView4 = this.r;
        if (pKRivalsSearchRankListView4 != null) {
            ((ArrayList) this.n).add(TuplesKt.to(IGroupRivals.GroupType.GroupRivalsSearchHourlyRank, pKRivalsSearchRankListView4));
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = ((ArrayList) this.n).iterator();
        while (it.hasNext()) {
            arrayList.add(((Pair) it.next()).getFirst());
        }
        ((PKRivalsSearchRankTabColumn) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.xet)).setupTabs(arrayList);
        ((ViewPager) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.xeu)).setAdapter(this.p);
        ((ViewPager) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.xeu)).addOnPageChangeListener(new ViewPager.SimpleOnPageChangeListener() { // from class: X.178S
            @Override // androidx.viewpager.widget.ViewPager.SimpleOnPageChangeListener, androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageSelected(int i) throws Resources.NotFoundException {
                if (i >= 0 && i < ((ArrayList) this.a.n).size()) {
                    C179A c179a = this.a;
                    c179a.th((IGroupRivals.GroupType) ((Pair) ((ArrayList) c179a.n).get(i)).getFirst());
                }
            }
        });
        ((PKRivalsSearchRankTabColumn) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.xet)).setOnPageSelectListener(new InterfaceC287950BAg() { // from class: X.179L
            @Override // X.InterfaceC287950BAg
            public final void LIZ(IGroupRivals.GroupType type) throws Resources.NotFoundException {
                Intrinsics.checkNotNullParameter(type, "type");
                this.LIZ.th(type);
            }
        });
        notifyDataSetChanged();
        ImageView imageView4 = this.h;
        if (imageView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSearchIv");
        } else {
            imageView2 = imageView4;
        }
        LiveAccessibilityHelper.LIZIZ(imageView2, C1621630sBy.LJJIII(R.string.__res_0x7f11a372), true);
    }

    public final void vh(int i, List<String> list) {
        if (list != null) {
            View view = null;
            if (i != 1) {
                if (i == 2) {
                    C179B c179b = (C179B) this.s.getValue();
                    EditText editText = this.i;
                    if (editText == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mSearchEt");
                        editText = null;
                    }
                    int length = editText.getText().length();
                    String activityName = this.e;
                    c179b.getClass();
                    Intrinsics.checkNotNullParameter(activityName, "activityName");
                    c179b.e = i;
                    ((ArrayList) c179b.f).clear();
                    ((ArrayList) c179b.f).addAll(list);
                    c179b.g = length;
                    c179b.h = activityName;
                    ((RecyclerView.Adapter) this.s.getValue()).notifyDataSetChanged();
                    RecyclerView recyclerView = this.k;
                    if (recyclerView == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mSearchHistoryList");
                    } else {
                        view = recyclerView;
                    }
                    view.setVisibility(0);
                    return;
                }
                return;
            }
            PKRivalsSearchHistoryView pKRivalsSearchHistoryView = this.l;
            if (pKRivalsSearchHistoryView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mSearchHistoryView");
                pKRivalsSearchHistoryView = null;
            }
            pKRivalsSearchHistoryView.setData(list);
            View view2 = this.f4408m;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mSearchBaseView");
                view2 = null;
            }
            view2.setVisibility(0);
            if (!list.isEmpty()) {
                PKRivalsSearchHistoryView pKRivalsSearchHistoryView2 = this.l;
                if (pKRivalsSearchHistoryView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mSearchHistoryView");
                } else {
                    view = pKRivalsSearchHistoryView2;
                }
                view.setVisibility(0);
                return;
            }
            Kg();
        }
    }

    public static Pair Lg(IRivalRankRecommendResponse iRivalRankRecommendResponse, String str, IGroupRivals.GroupType groupType) {
        IGroupRivals iGroupRivals;
        IBattleRivalsWithTab tabRivals;
        Map<Long, IGroupRivals> groupRivals;
        if (iRivalRankRecommendResponse != null && (tabRivals = iRivalRankRecommendResponse.getTabRivals()) != null && (groupRivals = tabRivals.getGroupRivals()) != null && (iGroupRivals = groupRivals.get(Long.valueOf(groupType.ordinal()))) != null) {
            String groupName = iGroupRivals.getGroupName();
            if (groupName != null && !TextUtils.isEmpty(groupName)) {
                str = groupName;
            }
        } else {
            iGroupRivals = null;
        }
        return TuplesKt.to(str, iGroupRivals);
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [X.179G] */
    public C179A(AnonymousClass1765 mPresenter, InterfaceC210136174x mDialog, View mTopView, boolean z, String mActivityName, AnonymousClass1786 searchSource) {
        Intrinsics.checkNotNullParameter(mPresenter, "mPresenter");
        Intrinsics.checkNotNullParameter(mDialog, "mDialog");
        Intrinsics.checkNotNullParameter(mTopView, "mTopView");
        Intrinsics.checkNotNullParameter(mActivityName, "mActivityName");
        Intrinsics.checkNotNullParameter(searchSource, "searchSource");
        this.a = mPresenter;
        this.b = mDialog;
        this.c = mTopView;
        this.d = z;
        this.e = mActivityName;
        this.f = searchSource;
        this.n = new ArrayList();
        this.p = new PagerAdapter() { // from class: X.179G
            @Override // androidx.viewpager.widget.PagerAdapter
            public final int getCount() {
                return ((ArrayList) this.a.n).size();
            }

            @Override // androidx.viewpager.widget.PagerAdapter
            public final boolean isViewFromObject(View view, Object any) {
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(any, "any");
                return Intrinsics.areEqual(view, any);
            }

            @Override // androidx.viewpager.widget.PagerAdapter
            public final Object instantiateItem(ViewGroup container, int i) {
                Intrinsics.checkNotNullParameter(container, "container");
                container.addView((View) ((Pair) ((ArrayList) this.a.n).get(i)).getSecond());
                return ((Pair) ((ArrayList) this.a.n).get(i)).getSecond();
            }

            @Override // androidx.viewpager.widget.PagerAdapter
            public final void destroyItem(ViewGroup container, int i, Object any) {
                Intrinsics.checkNotNullParameter(container, "container");
                Intrinsics.checkNotNullParameter(any, "any");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(container, (View) any);
            }
        };
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.s = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new AObjectS521S0100000_43(this, 114));
        this.f4409t = new ArrayList();
        this.v = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new AObjectS521S0100000_43(this, 115));
        this.w = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new AObjectS521S0100000_43(this, 116));
    }
}
