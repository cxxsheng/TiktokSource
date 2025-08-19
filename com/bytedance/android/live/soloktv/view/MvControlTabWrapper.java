package com.bytedance.android.live.soloktv.view;

import X.AbstractC659900Pnl;
import X.C652010Pb2;
import X.C652510Pbq;
import X.C653580PdZ;
import X.C657870PkU;
import X.C659880Pnj;
import X.C659920Pnn;
import X.C659990Pnu;
import X.InterfaceC657880PkV;
import X.InterfaceC660020Pnx;
import X.InterfaceC660150PoA;
import Y.ACListenerS42S0100000_4;
import Y.ASListenerS4S0200000_15;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.ktv.common.view.CommomKtvButton;
import com.bytedance.android.live.soloktv.activity.SoloKtvTemplateActivity;
import com.bytedance.android.live.soloktv.viewmodel.SoloTemplateViewModel;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IMiddlewareHostBusiness;
import com.bytedance.android.livesdk.message.model.KtvMVInfo;
import com.bytedance.android.livesdk.message.model.KtvTypetv;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS39S2200000_15;
import kotlin.jvm.internal.ALambdaS540S0200000_15;
import kotlin.jvm.internal.ALambdaS846S0100000_15;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class MvControlTabWrapper extends AbstractC659900Pnl {
    public final String LJFF;
    public final Function3<ArrayList<String>, String, String, Unit> LJI;
    public final ArrayList<String> LJII;
    public ArrayList<KtvMVInfo> LJIIIIZZ;
    public ArrayList<KtvMVInfo> LJIIIZ;
    public Function2<? super Integer, ? super KtvMVInfo, Unit> LJIIJ;
    public Function0<Unit> LJIIJJI;
    public Bitmap LJIIL;
    public int LJIILIIL;
    public RecyclerView LJIILJJIL;
    public RecyclerView LJIILL;
    public final SoloKtvMvModel LJIILLIIL;
    public final SoloKtvMvModel LJIIZILJ;
    public ViewGroup LJIJ;
    public TextView LJIJI;
    public TextView LJIJJ;
    public C659880Pnj LJIJJLI;
    public Function0<Unit> LJIL;
    public Pair<Integer, ? extends InterfaceC660150PoA> LJJ;
    public View LJJI;
    public ViewStub LJJIFFI;
    public final ArrayList<String> LJJII;

    @Override // X.AbstractC659900Pnl
    public final int LIZIZ() {
        return R.layout.__res_0x7f0d3795;
    }

    public final void LJ() {
        if (this.LIZIZ.indexOfChild(LIZ()) < 0) {
            this.LIZIZ.addView(LIZ());
        }
        if (this.LJIILIIL == -1) {
            LJI(0);
        }
    }

    public final void LJII() {
        if (this.LJJI == null) {
            ViewStub viewStub = this.LJJIFFI;
            View view = null;
            if (viewStub == null) {
                Intrinsics.throwUninitializedPropertyAccessException("errorViewStub");
                viewStub = null;
            }
            View viewInflate = viewStub.inflate();
            if (viewInflate != null) {
                CommomKtvButton commomKtvButton = (CommomKtvButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.cqa);
                commomKtvButton.setBgColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#393B43"));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(commomKtvButton, new ACListenerS42S0100000_4(this, 27));
                view = viewInflate;
            }
            this.LJJI = view;
        }
        View view2 = this.LJJI;
        if (view2 != null) {
            view2.setVisibility(0);
        }
    }

    @Override // X.AbstractC659900Pnl
    public final void LIZJ() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LIZ(), R.id.hwh);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.LJJIFFI = (ViewStub) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LIZ(), R.id.sg4);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        ViewGroup viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        Intrinsics.checkNotNullParameter(viewGroup, "<set-?>");
        this.LJIJ = viewGroup;
        RecyclerView recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LIZ(), R.id.s_p_res_0x7f0a7eea);
        recyclerView.addOnScrollListener(new ASListenerS4S0200000_15(recyclerView, this, 0));
        this.LJIILJJIL = recyclerView;
        RecyclerView recyclerView2 = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LIZ(), R.id.she);
        recyclerView2.addOnScrollListener(new ASListenerS4S0200000_15(recyclerView2, this, 1));
        this.LJIILL = recyclerView2;
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LIZ(), R.id._2s8_res_0x7f0abb10);
        Intrinsics.checkNotNull(textView);
        Intrinsics.checkNotNullParameter(textView, "<set-?>");
        this.LJIJI = textView;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS42S0100000_4(this, 25));
        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LIZ(), R.id._2v5_res_0x7f0abb86);
        Intrinsics.checkNotNull(textView2);
        Intrinsics.checkNotNullParameter(textView2, "<set-?>");
        this.LJIJJ = textView2;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView2, new ACListenerS42S0100000_4(this, 26));
        SoloTemplateViewModel soloTemplateViewModel = this.LIZJ;
        InterfaceC657880PkV interfaceC657880PkV = new InterfaceC657880PkV() { // from class: com.bytedance.android.live.soloktv.view.MvControlTabWrapper$initView$7
            @Override // X.InterfaceC657880PkV
            public final void LIZ(KtvMVInfo info) {
                Intrinsics.checkNotNullParameter(info, "info");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onMvDownLoadFail:");
                sb.append(info);
                String str = StringBuilderCache.release(sb);
                Intrinsics.checkNotNullParameter(str, "str");
                ALogger.e("ktv-opus", str);
                UtilityKotlinExtentionsKt.LJIIZILJ(0L, false, false, new ALambdaS540S0200000_15(this.LIZ, info, 40));
            }

            @Override // X.InterfaceC657880PkV
            public final void LIZIZ(KtvMVInfo info, String savePath, String category) {
                Intrinsics.checkNotNullParameter(info, "info");
                Intrinsics.checkNotNullParameter(savePath, "savePath");
                Intrinsics.checkNotNullParameter(category, "category");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onMvDownLoadSuccess:");
                sb.append(info);
                C652010Pb2.LJFF(StringBuilderCache.release(sb));
                UtilityKotlinExtentionsKt.LJIIZILJ(0L, false, false, new ALambdaS39S2200000_15(this.LIZ, info, savePath, category, 0));
            }
        };
        soloTemplateViewModel.getClass();
        soloTemplateViewModel.c = interfaceC657880PkV;
    }

    public final void LJFF(KtvMVInfo ktvMVInfo) {
        RecyclerView.Adapter adapter;
        RecyclerView.Adapter adapter2;
        if (ktvMVInfo.isOfficial()) {
            RecyclerView recyclerView = this.LJIILL;
            if (recyclerView != null && (adapter2 = recyclerView.getAdapter()) != null) {
                adapter2.notifyDataSetChanged();
                return;
            }
            return;
        }
        RecyclerView recyclerView2 = this.LJIILJJIL;
        if (recyclerView2 == null || (adapter = recyclerView2.getAdapter()) == null) {
            return;
        }
        adapter.notifyDataSetChanged();
    }

    public final void LJI(int i) {
        this.LJIILIIL = i;
        View view = this.LJJI;
        if (view != null) {
            view.setVisibility(8);
        }
        TextView textView = null;
        if (this.LJIILIIL == 0) {
            ArrayList<KtvMVInfo> arrayList = this.LJIIIIZZ;
            if (arrayList == null || arrayList.isEmpty()) {
                this.LJIILLIIL.LIZ();
            }
            ViewGroup viewGroup = this.LJIJ;
            if (viewGroup == null) {
                Intrinsics.throwUninitializedPropertyAccessException("officialMvContainer");
                viewGroup = null;
            }
            viewGroup.setVisibility(0);
            RecyclerView recyclerView = this.LJIILJJIL;
            if (recyclerView != null) {
                recyclerView.setVisibility(8);
            }
            TextView textView2 = this.LJIJI;
            if (textView2 != null) {
                textView2.setTextColor(-1);
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("mTvOfficialTab");
            }
            TextView textView3 = this.LJIJJ;
            if (textView3 != null) {
                textView3.setTextColor(-7829368);
                return;
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("mTvPersonalTab");
                return;
            }
        }
        ArrayList<KtvMVInfo> arrayList2 = this.LJIIIZ;
        if (arrayList2 == null || arrayList2.isEmpty()) {
            this.LJIIZILJ.LIZ();
        }
        ViewGroup viewGroup2 = this.LJIJ;
        if (viewGroup2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("officialMvContainer");
            viewGroup2 = null;
        }
        viewGroup2.setVisibility(8);
        RecyclerView recyclerView2 = this.LJIILJJIL;
        if (recyclerView2 != null) {
            recyclerView2.setVisibility(0);
        }
        TextView textView4 = this.LJIJJ;
        if (textView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTvPersonalTab");
            textView4 = null;
        }
        textView4.setTextColor(-1);
        TextView textView5 = this.LJIJI;
        if (textView5 != null) {
            textView = textView5;
        } else {
            Intrinsics.throwUninitializedPropertyAccessException("mTvOfficialTab");
        }
        textView.setTextColor(-7829368);
    }

    /* JADX WARN: Type inference failed for: r0v27, types: [com.bytedance.android.live.soloktv.view.MvControlTabWrapper$onMvListUpdate$1] */
    public final void LIZLLL(ArrayList<KtvMVInfo> arrayList, RecyclerView recyclerView, final String str) {
        C659880Pnj c659880Pnj;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        if (recyclerView.getAdapter() == null) {
            C659880Pnj c659880Pnj2 = new C659880Pnj(new InterfaceC660020Pnx() { // from class: com.bytedance.android.live.soloktv.view.MvControlTabWrapper$onMvListUpdate$1
                @Override // X.InterfaceC660020Pnx
                public final void LIZIZ() {
                    MvControlTabWrapper mvControlTabWrapper = this.LIZ;
                    Function0<Unit> function0 = mvControlTabWrapper.LJIIJJI;
                    if (function0 != null) {
                        function0.invoke();
                    }
                    IMiddlewareHostBusiness iMiddlewareHostBusiness = (IMiddlewareHostBusiness) ServiceManager.LJIIJ(IMiddlewareHostBusiness.class);
                    Context context = mvControlTabWrapper.LIZIZ.getContext();
                    Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
                    iMiddlewareHostBusiness.openAlbum((Activity) context, mvControlTabWrapper.LJII);
                }

                @Override // X.InterfaceC660020Pnx
                public final boolean LIZJ(KtvMVInfo info) {
                    Intrinsics.checkNotNullParameter(info, "info");
                    return this.LIZ.LIZJ.Yk1(info);
                }

                @Override // X.InterfaceC660020Pnx
                public final void LJ(Function0<Unit> unSelectedCb) {
                    Intrinsics.checkNotNullParameter(unSelectedCb, "unSelectedCb");
                    this.LIZ.LJIL = unSelectedCb;
                }

                @Override // X.InterfaceC660020Pnx
                public final boolean LIZ(KtvMVInfo info) {
                    Intrinsics.checkNotNullParameter(info, "info");
                    return this.LIZ.LJJII.contains(info.getVideoId());
                }

                @Override // X.InterfaceC660020Pnx
                public final void LIZLLL(int i, C659990Pnu data) {
                    List<? extends InterfaceC660150PoA> list;
                    Intrinsics.checkNotNullParameter(data, "data");
                    Function0<Unit> function0 = this.LIZ.LJIL;
                    if (function0 != null) {
                        function0.invoke();
                    }
                    MvControlTabWrapper mvControlTabWrapper = this.LIZ;
                    Pair<Integer, ? extends InterfaceC660150PoA> pair = mvControlTabWrapper.LJJ;
                    if (pair != null) {
                        InterfaceC660150PoA second = pair.getSecond();
                        if (second != null) {
                            second.setSelected();
                        }
                    } else {
                        C659880Pnj c659880Pnj3 = mvControlTabWrapper.LJIJJLI;
                        if (c659880Pnj3 != null && (list = c659880Pnj3.b) != null) {
                            Iterator<T> it = list.iterator();
                            while (it.hasNext()) {
                                ((InterfaceC660150PoA) it.next()).setSelected();
                            }
                        }
                    }
                    KtvMVInfo info = data.LIZ;
                    boolean z5 = !data.LIZIZ;
                    data.LIZIZ = true;
                    this.LIZ.LJJ = new Pair<>(Integer.valueOf(i), data);
                    SoloTemplateViewModel soloTemplateViewModel = this.LIZ.LIZJ;
                    soloTemplateViewModel.getClass();
                    Intrinsics.checkNotNullParameter(info, "info");
                    String videoId = info.getVideoId();
                    String absolutePath = null;
                    if ((!TextUtils.isEmpty(videoId)) && videoId != null) {
                        absolutePath = new File(C657870PkU.LIZ(videoId, soloTemplateViewModel.b)).getAbsolutePath();
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onMvClick:");
                    sb.append(absolutePath);
                    sb.append("---");
                    sb.append(info.getVideoId());
                    ALogger.i("MvControlTabWrapper", StringBuilderCache.release(sb));
                    if (this.LIZ.LIZJ.Yk1(info) && absolutePath != null) {
                        Function3<ArrayList<String>, String, String, Unit> function3 = this.LIZ.LJI;
                        if (function3 != null) {
                            function3.invoke(CollectionsKt__CollectionsKt.arrayListOf(absolutePath), str, info.getVideoId());
                        }
                    } else if (!this.LIZ.LJJII.contains(info.getVideoId())) {
                        this.LIZ.LJJII.add(info.getVideoId());
                        this.LIZ.LIZJ.Zk1(info, str);
                    }
                    if (z5) {
                        UtilityKotlinExtentionsKt.LJIIZILJ(0L, false, true, new ALambdaS846S0100000_15(this.LIZ, 252));
                    }
                    Function2<? super Integer, ? super KtvMVInfo, Unit> function2 = this.LIZ.LJIIJ;
                    if (function2 != null) {
                        function2.invoke(Integer.valueOf(i), info);
                    }
                    C653580PdZ.G.getClass();
                    C652510Pbq.LIZ();
                }
            });
            this.LJIJJLI = c659880Pnj2;
            recyclerView.setAdapter(c659880Pnj2);
            recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext(), 0, false));
        }
        Pair<Integer, ? extends InterfaceC660150PoA> pair = this.LJJ;
        InterfaceC660150PoA second = null;
        if (pair != null) {
            second = pair.getSecond();
        }
        ArrayList arrayList2 = new ArrayList();
        if (Intrinsics.areEqual(str, "recommend")) {
            if ((second instanceof C659920Pnn) && ((C659920Pnn) second).LIZIZ) {
                z4 = true;
            } else {
                z4 = false;
            }
            arrayList2.add(0, new C659920Pnn(this.LJIIL, z4));
        }
        Iterator<KtvMVInfo> it = arrayList.iterator();
        while (it.hasNext()) {
            KtvMVInfo next = it.next();
            if ((second instanceof C659990Pnu) && Intrinsics.areEqual(((C659990Pnu) second).LIZ.getVideoId(), next.getVideoId())) {
                z = true;
            } else {
                z = false;
            }
            if (this.LJJ == null && Intrinsics.areEqual(next.getVideoId(), this.LJFF)) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (!z && !z2) {
                z3 = false;
            } else {
                z3 = true;
            }
            arrayList2.add(new C659990Pnu(next, z3));
        }
        RecyclerView.Adapter adapter = recyclerView.getAdapter();
        if ((adapter instanceof C659880Pnj) && (c659880Pnj = (C659880Pnj) adapter) != null) {
            c659880Pnj.b = arrayList2;
        }
        C659880Pnj c659880Pnj3 = this.LJIJJLI;
        if (c659880Pnj3 != null) {
            c659880Pnj3.notifyDataSetChanged();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MvControlTabWrapper(SoloKtvTemplateActivity ac, ViewGroup container, SoloTemplateViewModel vm, String str, Function3 mvPrepareCallback) {
        super(ac, container, vm);
        Intrinsics.checkNotNullParameter(ac, "ac");
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(vm, "vm");
        Intrinsics.checkNotNullParameter(mvPrepareCallback, "mvPrepareCallback");
        this.LJFF = str;
        this.LJI = mvPrepareCallback;
        this.LJII = new ArrayList<>();
        this.LJIILIIL = -1;
        this.LJIILLIIL = new SoloKtvMvModel(KtvTypetv.KTVMVType_OFFICIAl.ordinal(), str, new ALambdaS899S0100000_15(this, 364));
        this.LJIIZILJ = new SoloKtvMvModel(KtvTypetv.KTVMVType_PERSONAL.ordinal(), null, new ALambdaS899S0100000_15(this, 365));
        this.LJJII = new ArrayList<>();
    }
}
