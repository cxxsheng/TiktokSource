package com.bytedance.android.livesdk.commerce;

import X.AbstractC952970anU;
import X.C0NTU;
import X.C1636750saM;
import X.C1EOJ;
import X.C2181251AIe;
import X.C2284661ENx;
import X.C289760BHf;
import X.C289770BHg;
import X.C952950anS;
import Y.ACListenerS19S0200000_6;
import Y.ACListenerS35S0200000_22;
import Y.ACListenerS40S0100000_2;
import Y.AObjectS142S0100000_2;
import Y.AObjectS180S0100000_43;
import android.app.Dialog;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.core.utils.ImageUtil;
import com.bytedance.android.livesdk.LiveDialogFragment;
import com.bytedance.android.livesdk.TTLiveSDKContext;
import com.bytedance.android.livesdk.chatroom.ui.SSLinearLayoutManager;
import com.bytedance.android.livesdk.utils.V3Utils$TYPE;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Deprecated;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

@Deprecated(message = "instead by com.bytedance.android.livesdk.livecommerce.broadcast.ui.LiveRoomPromotionListFragment")
/* loaded from: classes46.dex */
public final class LiveGoodsDialogFragment extends LiveDialogFragment {
    public static final C1EOJ Companion = new Object() { // from class: X.1EOJ
    };
    public TextView countView;
    public RecyclerView goodsListView;
    public long roomId;
    public long userId;

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/bytedance/android/livesdk/commerce/LiveGoodsDialogFragment";
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "LiveGoodsDialogFragment";
    }

    public LiveGoodsDialogFragment() {
        setNoTitleAndCancelOutside(true);
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        Window window;
        super.onActivityCreated(bundle);
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            window.setLayout(-1, -2);
        }
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(1, R.style.__res_0x7f120bb6);
        setCancelable(true);
        Bundle arguments = getArguments();
        if (arguments == null) {
            dismiss();
        } else {
            this.userId = arguments.getLong("user_id");
            this.roomId = arguments.getLong("room_id");
        }
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Window window;
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        if (dialogOnCreateDialog != null && (window = dialogOnCreateDialog.getWindow()) != null) {
            window.setGravity(80);
            window.setLayout(-1, -2);
            window.setBackgroundDrawable(new ColorDrawable(0));
            window.setSoftInputMode(3);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, 2);
        }
        return dialogOnCreateDialog;
    }

    @JvmStatic
    public static final LiveGoodsDialogFragment newInstance(long j, long j2) {
        Companion.getClass();
        LiveGoodsDialogFragment liveGoodsDialogFragment = new LiveGoodsDialogFragment();
        Bundle bundle = new Bundle();
        bundle.putLong("user_id", j);
        bundle.putLong("room_id", j2);
        liveGoodsDialogFragment.setArguments(bundle);
        return liveGoodsDialogFragment;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [T, android.view.View, java.lang.Object] */
    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.close), new ACListenerS40S0100000_2(this, 664));
        this.countView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.count);
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        ?? Com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.uje);
        Intrinsics.checkNotNullExpressionValue(Com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        objectRef.element = Com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        RecyclerView recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.list);
        this.goodsListView = recyclerView;
        if (recyclerView != null) {
            recyclerView.setLayoutManager(new SSLinearLayoutManager(getActivity(), 1));
        }
        final C289770BHg c289770BHg = (C289770BHg) ViewModelProviders.of(this).get(C289770BHg.class);
        c289770BHg.x.observe(this, new AObjectS142S0100000_2(this, 42));
        c289770BHg.e.observe(this, new AObjectS180S0100000_43(objectRef, (MediatorLiveData<Integer>) 16));
        c289770BHg.w = this.userId;
        ((ArrayList) c289770BHg.f4799t).add(new AbstractC952970anU<C952950anS, Object>() { // from class: X.0anQ
            @Override // X.AbstractC952970anU
            public final int LIZLLL() {
                return R.layout.__res_0x7f0d3ce3;
            }

            @Override // X.AbstractC952980anV
            public final boolean LIZIZ(Object obj) {
                return obj instanceof C952950anS;
            }

            @Override // X.AbstractC952970anU
            public final void LIZJ(C952940anR simpleViewHolder, Object obj) {
                String str;
                C952950anS data = (C952950anS) obj;
                Intrinsics.checkNotNullParameter(simpleViewHolder, "simpleViewHolder");
                Intrinsics.checkNotNullParameter(data, "data");
                simpleViewHolder.j2(R.id.title, data.LJI());
                simpleViewHolder.j2(R.id.ul8, String.valueOf(data.LIZLLL() / 100));
                if (!TextUtils.isEmpty(data.LIZJ())) {
                    simpleViewHolder.j2(R.id.qh2, data.LIZJ());
                } else {
                    View view2 = simpleViewHolder.getView(R.id.qh2);
                    if (view2 != null) {
                        view2.setVisibility(8);
                    }
                }
                int iLIZLLL = data.LIZLLL() % 100;
                StringBuilder sb = StringBuilderCache.get();
                if (iLIZLLL > 10) {
                    str = ".";
                } else {
                    str = ".0";
                }
                sb.append(str);
                sb.append(iLIZLLL);
                simpleViewHolder.j2(R.id.ul9, StringBuilderCache.release(sb));
                simpleViewHolder.j2(R.id.sfp, C1621630sBy.LJJIIJ(R.string.__res_0x7f11a4d0, Integer.valueOf(data.LJFF())));
                ImageView imageView = (ImageView) simpleViewHolder.getView(R.id.cover);
                ImageModel imageModelLIZ = data.LIZ();
                if (imageModelLIZ != null && !CollectionUtils.isEmpty(imageModelLIZ.getUrls())) {
                    ImageUtil.LJ(imageView, imageModelLIZ, 0);
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(simpleViewHolder.itemView, new ACListenerS35S0200000_22(this.LIZ, data, 11));
                ((HashMap) simpleViewHolder.d).put("start_time", Long.valueOf(System.currentTimeMillis()));
            }

            @Override // X.AbstractC952970anU
            public final void LJ(C952940anR simpleViewHolder, Object obj) throws NumberFormatException {
                long jLongValue;
                C952950anS data = (C952950anS) obj;
                Intrinsics.checkNotNullParameter(simpleViewHolder, "simpleViewHolder");
                Intrinsics.checkNotNullParameter(data, "data");
                long jCurrentTimeMillis = System.currentTimeMillis();
                Object obj2 = ((HashMap) simpleViewHolder.d).get("start_time");
                if (obj2 != null) {
                    if (obj2 instanceof String) {
                        try {
                            jLongValue = Long.parseLong((String) obj2);
                        } catch (NumberFormatException e) {
                            CatcherTrace.reportThrowable(e, "c.b.a.l.co.w.sim62.SimpleViewHolder", "glon", "java/lang/NumberFormatException", ProfileManager.VERSION);
                        }
                    } else {
                        try {
                            jLongValue = ((Long) obj2).longValue();
                        } catch (ClassCastException e2) {
                            CatcherTrace.reportThrowable(e2, "c.b.a.l.co.w.sim62.SimpleViewHolder", "glon", "java/lang/ClassCastException", ProfileManager.VERSION);
                        }
                    }
                } else {
                    jLongValue = 0;
                }
                if (jCurrentTimeMillis - jLongValue > 100) {
                    C952920anP c952920anP = new C952920anP(V3Utils$TYPE.SHOW.mType);
                    c952920anP.LIZ.put("room_id", String.valueOf(this.LIZ.roomId));
                    c952920anP.LIZ.put("anchor_id", String.valueOf(this.LIZ.userId));
                    c952920anP.LIZ.put("commodity_id", data.LJ());
                    ((C1486070ofK) TTLiveSDKContext.getHostService()).LJI().logV3("hotsoonlive_commodity_show", c952920anP.LIZ);
                }
            }
        });
        ((ArrayList) c289770BHg.f4799t).add(new AbstractC952970anU<C289760BHf, Object>() { // from class: X.0anT
            @Override // X.AbstractC952970anU
            public final int LIZLLL() {
                return R.layout.__res_0x7f0d3ce4;
            }

            @Override // X.AbstractC952980anV
            public final boolean LIZIZ(Object obj) {
                return obj instanceof C289760BHf;
            }

            @Override // X.AbstractC952970anU
            public final void LIZJ(C952940anR simpleViewHolder, Object obj) {
                C289760BHf data = (C289760BHf) obj;
                Intrinsics.checkNotNullParameter(simpleViewHolder, "simpleViewHolder");
                Intrinsics.checkNotNullParameter(data, "data");
                simpleViewHolder.j2(R.id.text, data.LIZIZ());
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(simpleViewHolder.getView(R.id.fsm), new ACListenerS19S0200000_6(c289770BHg, data, 31));
            }
        });
        this.goodsListView.setAdapter(c289770BHg.s);
        C2181251AIe c2181251AIe = new C2181251AIe();
        c2181251AIe.LJIIZILJ = c289770BHg;
        C0NTU c0ntu = new C0NTU();
        c0ntu.LIZLLL = false;
        c0ntu.LIZIZ(10);
        c0ntu.LIZIZ = 5;
        c2181251AIe.LJIILLIIL = c0ntu.LIZ();
        c2181251AIe.LJIILIIL = "single.memory.list.cache.default.key";
        C2284661ENx c2284661ENx = c289770BHg.u;
        C1636750saM c1636750saM = new C1636750saM();
        c2181251AIe.LJIILJJIL = c2284661ENx;
        c2181251AIe.LJIILL = c1636750saM;
        c289770BHg.Zk1(c2181251AIe.LIZ());
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3984, viewGroup, false);
    }
}
