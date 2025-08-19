package X;

import X.C1773190w8Q;
import X.C1FCJ;
import X.C1FCM;
import X.InterfaceC2307201FCp;
import Y.ACListenerS42S0100000_4;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SimpleItemAnimator;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.sticker.types.ar.backgroundvideo.MediaData;
import com.ss.android.ugc.aweme.sticker.types.ar.uploadpicsticker.EffectSdkInfo;
import com.ss.android.ugc.aweme.sticker.types.ar.uploadpicsticker.data.UploadPicData;
import com.ss.android.ugc.aweme.sticker.types.ar.uploadpicsticker.ui.UploadPicStickerLoadingDialog;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.android.ugc.tools.utils.UIUtils;
import com.ss.android.ugc.tools.view.widget.CukaieToast;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import t.TimonTransmit;

/* renamed from: X.1FCM, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1FCM {
    public static final /* synthetic */ int LJJIIJ = 0;
    public final View LIZ;
    public final View LIZIZ;
    public final View LIZJ;
    public final boolean LIZLLL;
    public final boolean LJ;
    public final View LJFF;
    public final View LJI;
    public final View LJII;
    public final View LJIIIIZZ;
    public final ViewGroup LJIIIZ;
    public final Function0<Boolean> LJIIJ;
    public final Activity LJIIJJI;
    public final InterfaceC2307201FCp LJIIL;
    public final C1FCJ LJIILIIL;
    public final Function1<Boolean, Unit> LJIILJJIL;
    public EffectSdkInfo LJIILL;
    public final RecyclerView LJIILLIIL;
    public final View LJIIZILJ;
    public final View LJIJ;
    public final View LJIJI;
    public final View LJIJJ;
    public Function3<? super Effect, ? super Boolean, ? super Boolean, Integer> LJIJJLI;
    public final C1FCH LJIL;
    public final UploadPicStickerLoadingDialog LJJ;
    public boolean LJJI;
    public boolean LJJIFFI;
    public boolean LJJII;
    public Effect LJJIII;

    public final View LIZJ() {
        if (this.LIZLLL) {
            return this.LJI;
        }
        return this.LIZJ;
    }

    public final int LIZLLL() {
        return ((ArrayList) this.LJIL.g).size();
    }

    public final void LJIILLIIL() {
        C1FCH c1fch = this.LJIL;
        c1fch.f = null;
        int i = c1fch.d;
        if (i >= 0) {
            c1fch.notifyItemChanged(i);
        }
        c1fch.d = -1;
    }

    public final void LIZIZ() {
        C1FCH c1fch = this.LJIL;
        Iterator it = ((ArrayList) c1fch.g).iterator();
        while (it.hasNext()) {
            ((UploadPicData) it.next()).setSelectIndex(-1);
        }
        ((ArrayList) c1fch.g).clear();
        ((LinkedHashMap) c1fch.h).clear();
        c1fch.f = null;
        c1fch.d = -1;
        this.LJIL.notifyDataSetChanged();
        this.LJJII = false;
    }

    public final void LJ() {
        View view;
        LJIILIIL(false);
        if (this.LIZLLL) {
            LJFF();
        } else {
            View view2 = this.LIZJ;
            if (view2 != null) {
                view2.setVisibility(8);
            }
            Function0<Boolean> function0 = this.LJIIJ;
            if (function0 != null && function0.invoke().booleanValue() && (view = this.LIZIZ) != null) {
                view.setVisibility(0);
            }
        }
        Function1<Boolean, Unit> function1 = this.LJIILJJIL;
        if (function1 != null) {
            function1.invoke(Boolean.FALSE);
        }
    }

    public final void LJFF() {
        ViewGroup.LayoutParams layoutParams;
        View viewLIZJ = LIZJ();
        if (viewLIZJ != null) {
            viewLIZJ.setVisibility(8);
        }
        View view = this.LJIIIIZZ;
        if (view != null) {
            view.setVisibility(8);
        }
        this.LIZ.setBackgroundResource(R.drawable.__res_0x7f080723);
        ViewGroup viewGroup = this.LJIIIZ;
        ViewGroup.MarginLayoutParams marginLayoutParams = null;
        if (viewGroup != null) {
            layoutParams = viewGroup.getLayoutParams();
        } else {
            layoutParams = null;
        }
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        }
        if (marginLayoutParams != null) {
            marginLayoutParams.rightMargin = 0;
        }
        ViewGroup viewGroup2 = this.LJIIIZ;
        if (viewGroup2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup2, marginLayoutParams);
        }
        this.LJJIFFI = false;
    }

    public final void LJIIIIZZ() {
        ViewGroup.LayoutParams layoutParams;
        View viewLIZJ = LIZJ();
        if (viewLIZJ != null) {
            viewLIZJ.setVisibility(0);
        }
        View view = this.LJIIIIZZ;
        if (view != null) {
            view.setVisibility(0);
        }
        this.LIZ.setBackgroundResource(R.drawable.__res_0x7f080724);
        ViewGroup viewGroup = this.LJIIIZ;
        ViewGroup.MarginLayoutParams marginLayoutParams = null;
        if (viewGroup != null) {
            layoutParams = viewGroup.getLayoutParams();
        } else {
            layoutParams = null;
        }
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            marginLayoutParams.rightMargin = (int) UIUtils.dip2Px(this.LJIIJJI, 50.0f);
        }
        ViewGroup viewGroup2 = this.LJIIIZ;
        if (viewGroup2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup2, marginLayoutParams);
        }
    }

    public final void LJII() {
        C1FCH c1fch = this.LJIL;
        C1009803qP c1009803qP = c1fch.l;
        if (c1009803qP != null) {
            ObjectAnimator objectAnimator = c1009803qP.a;
            if (objectAnimator != null) {
                objectAnimator.start();
            }
            ViewGroup.LayoutParams layoutParams = c1009803qP.itemView.getLayoutParams();
            Context context = c1009803qP.itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            layoutParams.height = (int) UIUtils.dip2Px(context, 50.0f);
            Context context2 = c1009803qP.itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            layoutParams.width = (int) UIUtils.dip2Px(context2, 50.0f);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c1009803qP.itemView, layoutParams);
            c1009803qP.itemView.setVisibility(0);
        }
        c1fch.notifyDataSetChanged();
        this.LJJII = false;
    }

    public final void LJIILIIL(boolean z) {
        int i;
        View view = this.LIZ;
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        view.setVisibility(i);
    }

    public final void LIZ(UploadPicData data) {
        Intrinsics.checkNotNullParameter(data, "data");
        C1FCH c1fch = this.LJIL;
        c1fch.getClass();
        ((ArrayList) c1fch.g).add(data);
        c1fch.notifyItemInserted(c1fch.getItemCount() - 1);
    }

    public final void LJI(String str) {
        this.LJIL.hideLoading();
        if (this.LJJIFFI) {
            TimonTransmit.android_view_View_post(this.LJIILLIIL, new Runnable() { // from class: X.1FCN
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LJIIIIZZ();
                    this.a.LJJIFFI = false;
                }
            });
        }
        if (!Intrinsics.areEqual(str, "clear_data")) {
            this.LJJII = true;
        }
    }

    public final void LJIIL(List<UploadPicData> dataList) {
        Intrinsics.checkNotNullParameter(dataList, "dataList");
        if (dataList.isEmpty()) {
            return;
        }
        C1FCH c1fch = this.LJIL;
        c1fch.getClass();
        ((ArrayList) c1fch.g).clear();
        ((ArrayList) c1fch.g).addAll(dataList);
        c1fch.hideLoading();
        c1fch.notifyDataSetChanged();
    }

    public final void LJIIJ(String str) {
        C1FCH c1fch = this.LJIL;
        c1fch.getClass();
        if (!TextUtils.isEmpty(str) && !((ArrayList) c1fch.g).isEmpty()) {
            int size = ((ArrayList) c1fch.g).size();
            for (int i = 0; i < size; i++) {
                if (StringsKt__StringsJVMKt.equals$default(str, ((UploadPicData) ((ArrayList) c1fch.g).get(i)).getImgPath(), false, 2, null)) {
                    c1fch.f = (UploadPicData) ((ArrayList) c1fch.g).get(i);
                    int i2 = c1fch.d;
                    if (i2 >= 0) {
                        c1fch.notifyItemChanged(i2);
                    }
                    c1fch.notifyItemChanged(i);
                    c1fch.d = i;
                    return;
                }
            }
        }
    }

    public final void LJIIIZ(List<MediaData> paths) {
        int i;
        int i2;
        Object next;
        Intrinsics.checkNotNullParameter(paths, "paths");
        C1FCH c1fch = this.LJIL;
        c1fch.LLLLIL();
        Iterator<MediaData> it = paths.iterator();
        while (true) {
            i = 0;
            if (!it.hasNext()) {
                break;
            }
            MediaData next2 = it.next();
            EffectSdkInfo effectSdkInfo = c1fch.e;
            if (effectSdkInfo != null) {
                i2 = effectSdkInfo.LIZLLL;
            } else {
                i2 = 0;
            }
            if (c1fch.h.size() >= i2) {
                break;
            }
            Iterator it2 = ((ArrayList) c1fch.g).iterator();
            while (true) {
                if (it2.hasNext()) {
                    next = it2.next();
                    if (Intrinsics.areEqual(((UploadPicData) next).getImgPath(), next2.LIZ)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            UploadPicData uploadPicData = (UploadPicData) next;
            if (uploadPicData == null) {
                uploadPicData = new UploadPicData(next2.LIZ, "", true);
                ((ArrayList) c1fch.g).add(0, uploadPicData);
            }
            int size = c1fch.h.size() + 1;
            c1fch.h.put(uploadPicData, Integer.valueOf(size));
            uploadPicData.setSelectIndex(size);
        }
        c1fch.notifyDataSetChanged();
        int size2 = c1fch.h.size();
        EffectSdkInfo effectSdkInfo2 = this.LJIILL;
        if (effectSdkInfo2 != null) {
            i = effectSdkInfo2.LIZJ;
        }
        if (size2 >= i) {
            View viewLIZJ = LIZJ();
            if (viewLIZJ != null) {
                viewLIZJ.setAlpha(1.0f);
                return;
            }
            return;
        }
        View viewLIZJ2 = LIZJ();
        if (viewLIZJ2 == null) {
            return;
        }
        viewLIZJ2.setAlpha(0.4f);
    }

    public final void LJIIJJI(final Effect effect, boolean z) {
        this.LJJIII = effect;
        if (z) {
            View viewLIZJ = LIZJ();
            if (viewLIZJ != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewLIZJ, null);
                return;
            }
            return;
        }
        final View viewLIZJ2 = LIZJ();
        if (viewLIZJ2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewLIZJ2, new View.OnClickListener() { // from class: X.0ywg
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view);
                    } else {
                        OperateMonitor.onClick(view, ViewOnClickListenerC1881230ywg.class.getName());
                        LIZ(this, view);
                    }
                }

                public static void LIZ(ViewOnClickListenerC1881230ywg viewOnClickListenerC1881230ywg, View view) {
                    String str;
                    String stickerId;
                    String simpleName;
                    C1FCM c1fcm;
                    C1FCJ c1fcj;
                    if (viewLIZJ2.getAlpha() == 1.0f && (c1fcj = (c1fcm = this).LJIILIIL) != null) {
                        c1fcj.LJI(c1fcm.LJIL.LLLLJI());
                    }
                    List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) ((LinkedHashMap) this.LJIL.h).keySet());
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : mutableList) {
                        if (((UploadPicData) obj).getMediaType() == 2) {
                            arrayList.add(obj);
                        }
                    }
                    if (arrayList.isEmpty()) {
                        str = UGCMonitor.TYPE_PHOTO;
                    } else {
                        str = UGCMonitor.TYPE_VIDEO;
                    }
                    if (true ^ mutableList.isEmpty()) {
                        stickerId = ((UploadPicData) mutableList.get(0)).getStickerId();
                    } else {
                        stickerId = "";
                    }
                    C1FCM c1fcm2 = this;
                    InterfaceC2307201FCp interfaceC2307201FCp = c1fcm2.LJIIL;
                    if (interfaceC2307201FCp != null) {
                        interfaceC2307201FCp.LJIIIZ(((ArrayList) c1fcm2.LJIL.LLLLJI()).size(), effect, stickerId, str, "prop_tab");
                    }
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(viewOnClickListenerC1881230ywg.toString());
                            sb.append(',');
                            if (view == null) {
                                simpleName = null;
                            } else {
                                simpleName = view.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.ty.ar.upl9.ui.UploadPicStickerMattingView$setMultiSelectDownViewClickListener$1$1", "com_ss_android_ugc_aweme_sticker_types_ar_uploadpicsticker_ui_UploadPicStickerMattingView$setMultiSelectDownViewClickListener$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
    }

    public final void LJIILJJIL(boolean z, EffectSdkInfo effectSdkInfo, String str) {
        boolean z2;
        View view;
        String effect_id;
        Boolean bool;
        InterfaceC2307201FCp interfaceC2307201FCp;
        int i;
        float f;
        this.LJIILL = effectSdkInfo;
        C1FCH c1fch = this.LJIL;
        c1fch.e = effectSdkInfo;
        c1fch.f4867m = this.LJJIII;
        Function3<? super Effect, ? super Boolean, ? super Boolean, Integer> function3 = this.LJIJJLI;
        if (function3 != null) {
            c1fch.i = function3;
        }
        this.LJIL.j = this.LJIIL;
        boolean z3 = true;
        LJIILIIL(true);
        int i2 = 0;
        if (effectSdkInfo != null && effectSdkInfo.LIZIZ) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            if (this.LIZLLL) {
                if (this.LJJIFFI || this.LJJII) {
                    LJIIIIZZ();
                    z3 = false;
                }
                this.LJJIFFI = z3;
            } else {
                View view2 = this.LIZJ;
                if (view2 != null) {
                    view2.setVisibility(0);
                }
                View view3 = this.LIZIZ;
                if (view3 != null) {
                    view3.setVisibility(8);
                }
            }
            View viewLIZJ = LIZJ();
            if (viewLIZJ != null) {
                if (this.LJIL.h.size() >= effectSdkInfo.LIZJ) {
                    f = 1.0f;
                } else {
                    f = 0.4f;
                }
                viewLIZJ.setAlpha(f);
            }
        } else if (this.LIZLLL) {
            LJFF();
        } else {
            View view4 = this.LIZJ;
            if (view4 != null) {
                view4.setVisibility(8);
            }
            Function0<Boolean> function0 = this.LJIIJ;
            if (function0 != null && function0.invoke().booleanValue() && (view = this.LIZIZ) != null) {
                view.setVisibility(0);
            }
        }
        boolean z4 = this.LJ;
        View view5 = this.LJIJJ;
        if (view5 != null) {
            if (z4) {
                i = 0;
            } else {
                i = 8;
            }
            view5.setVisibility(i);
        }
        if (effectSdkInfo != null && (bool = effectSdkInfo.LJ) != null) {
            boolean zBooleanValue = bool.booleanValue();
            if (z && (interfaceC2307201FCp = this.LJIIL) != null) {
                interfaceC2307201FCp.LJIILIIL();
            }
            View view6 = this.LJIJI;
            if (!zBooleanValue) {
                i2 = 8;
            }
            view6.setVisibility(i2);
        }
        Function1<Boolean, Unit> function1 = this.LJIILJJIL;
        if (function1 != null) {
            function1.invoke(Boolean.TRUE);
        }
        InterfaceC2307201FCp interfaceC2307201FCp2 = this.LJIIL;
        if (interfaceC2307201FCp2 != null) {
            Effect effect = this.LJJIII;
            if (effect != null) {
                effect_id = effect.getEffect_id();
            } else {
                effect_id = null;
            }
            interfaceC2307201FCp2.LIZJ(effect_id);
        }
    }

    public C1FCM(View rootView, View view, View view2, boolean z, View view3, View view4, View view5, View view6, ViewGroup viewGroup, Function0 function0, FragmentActivity activity, InterfaceC2307201FCp interfaceC2307201FCp, C1FCJ c1fcj, boolean z2, int i) {
        ViewGroup viewGroup2 = viewGroup;
        View view7 = view6;
        boolean z3 = z2;
        Function0 function02 = function0;
        view = (i & 2) != 0 ? null : view;
        view2 = (i & 4) != 0 ? null : view2;
        z = (i & 8) != 0 ? false : z;
        view3 = (i & 32) != 0 ? null : view3;
        view4 = (i & 64) != 0 ? null : view4;
        view5 = (i & 128) != 0 ? null : view5;
        view7 = (i & 256) != 0 ? null : view7;
        viewGroup2 = (i & 512) != 0 ? null : viewGroup2;
        function02 = (i & 1024) != 0 ? null : function02;
        z3 = (i & 16384) != 0 ? false : z3;
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.LIZ = rootView;
        this.LIZIZ = view;
        this.LIZJ = view2;
        this.LIZLLL = z;
        this.LJ = false;
        this.LJFF = view3;
        this.LJI = view4;
        this.LJII = view5;
        this.LJIIIIZZ = view7;
        this.LJIIIZ = viewGroup2;
        this.LJIIJ = function02;
        this.LJIIJJI = activity;
        this.LJIIL = interfaceC2307201FCp;
        this.LJIILIIL = c1fcj;
        this.LJIILJJIL = null;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.ogi);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        RecyclerView recyclerView = (RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.LJIILLIIL = recyclerView;
        C1FCH c1fch = new C1FCH(activity, c1fcj, z3, new Function4<Boolean, UploadPicData, List<? extends MediaData>, Map<UploadPicData, ? extends Integer>, Unit>() { // from class: com.ss.android.ugc.aweme.sticker.types.ar.uploadpicsticker.ui.UploadPicStickerMattingView$adapter$1
            {
                super(4);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool, UploadPicData uploadPicData, List<? extends MediaData> list, Map<UploadPicData, ? extends Integer> map) {
                int i2;
                boolean zBooleanValue = bool.booleanValue();
                UploadPicData selectedData = uploadPicData;
                List<? extends MediaData> mediaList = list;
                Map<UploadPicData, ? extends Integer> uploadPicDataList = map;
                Intrinsics.checkNotNullParameter(selectedData, "selectedData");
                Intrinsics.checkNotNullParameter(mediaList, "mediaList");
                Intrinsics.checkNotNullParameter(uploadPicDataList, "uploadPicDataList");
                View viewLIZJ = this.this$0.LIZJ();
                if (viewLIZJ != null) {
                    C1FCM c1fcm = this.this$0;
                    int size = uploadPicDataList.size();
                    EffectSdkInfo effectSdkInfo = c1fcm.LJIILL;
                    if (effectSdkInfo != null) {
                        i2 = effectSdkInfo.LIZJ;
                    } else {
                        i2 = 0;
                    }
                    if (size >= i2) {
                        viewLIZJ.setAlpha(1.0f);
                    } else {
                        viewLIZJ.setAlpha(0.4f);
                    }
                    InterfaceC2307201FCp interfaceC2307201FCp2 = c1fcm.LJIIL;
                    if (interfaceC2307201FCp2 != null) {
                        selectedData.getId();
                        selectedData.getStickerId();
                        interfaceC2307201FCp2.LIZ("media_tray");
                    }
                    C1FCJ c1fcj2 = c1fcm.LJIILIIL;
                    if (c1fcj2 != 0) {
                        c1fcj2.LIZJ(zBooleanValue, selectedData, mediaList, uploadPicDataList);
                    }
                }
                if (zBooleanValue) {
                    C1773190w8Q c1773190w8Q = CukaieToast.LJ;
                    Activity activity2 = this.this$0.LJIIJJI;
                    String string = activity2.getString(R.string.__res_0x7f112237);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    String str = String.format(string, Arrays.copyOf(new Object[]{Integer.valueOf(uploadPicDataList.size())}, 1));
                    Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                    C1773190w8Q.LIZLLL(c1773190w8Q, activity2, str).LIZ();
                }
                return Unit.INSTANCE;
            }
        });
        this.LJIL = c1fch;
        this.LJJ = new UploadPicStickerLoadingDialog(activity);
        this.LJJI = true;
        recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext(), 0, false));
        recyclerView.setAdapter(c1fch);
        RecyclerView.ItemAnimator itemAnimator = recyclerView.getItemAnimator();
        Intrinsics.checkNotNull(itemAnimator, "null cannot be cast to non-null type androidx.recyclerview.widget.SimpleItemAnimator");
        ((SimpleItemAnimator) itemAnimator).setSupportsChangeAnimations(false);
        recyclerView.addItemDecoration(new C2247008kT(2.0f, false));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.npe);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.LJIIZILJ = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        Intrinsics.checkNotNullExpressionValue(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id._0b1_res_0x7f0aabb3), "findViewById(...)");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, new ACListenerS42S0100000_4(this, 530));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.nhy);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.LJIJ = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, new ACListenerS42S0100000_4(this, 531));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.m3y);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.LJIJI = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, new ACListenerS42S0100000_4(this, 532));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.jg7);
        this.LJIJJ = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, new ACListenerS42S0100000_4(this, 533));
        }
        LJIILIIL(false);
        ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.xo0)).setColorFilter(-1);
        View viewLIZJ = LIZJ();
        if (viewLIZJ != null) {
            if (z) {
                LJFF();
            }
            viewLIZJ.setVisibility(8);
        }
    }
}
