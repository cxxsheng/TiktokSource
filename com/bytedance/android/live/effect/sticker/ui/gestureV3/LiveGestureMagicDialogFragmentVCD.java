package com.bytedance.android.live.effect.sticker.ui.gestureV3;

import X.C07IB;
import X.C1431860nFt;
import X.C1433540nIb;
import X.C1434910nKo;
import X.C1435400nLb;
import X.C1436560nNT;
import X.C1621630sBy;
import X.InterfaceC1297160jkd;
import X.InterfaceC1432320nGd;
import X.InterfaceC1434980nKv;
import X.InterfaceC1436400nND;
import Y.ACListenerS40S0100000_2;
import android.app.Dialog;
import android.content.DialogInterface;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.BaseDialogFragmentV2;
import com.bytedance.android.live.effect.api.ILiveEffectComposerManager;
import com.bytedance.android.live.effect.api.LiveEffectContext;
import com.bytedance.android.live.effect.api.LiveEffectContextFactoryDelegate$Type;
import com.bytedance.android.live.uikit.recyclerview.LoadingStatusView;
import com.bytedance.android.livesdkapi.depend.model.Sticker;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryResponse;
import com.ss.android.ugc.effectmanager.effect.model.EffectChannelResponse;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.xiaomi.mipush.sdk.Constants;
import defpackage.v2;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes25.dex */
public final class LiveGestureMagicDialogFragmentVCD extends BaseDialogFragmentV2 implements InterfaceC1297160jkd {
    public static final C1433540nIb Companion = new Object() { // from class: X.0nIb
    };
    public List<? extends EffectCategoryResponse> categoryResponseList;
    public DialogInterface.OnDismissListener onDismissListener;
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    public LiveEffectContextFactoryDelegate$Type type = LiveEffectContextFactoryDelegate$Type.DEFAULT;
    public final Lazy gestureMagicPageAdapter$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 529));
    public final Lazy liveComposerManager$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 530));

    @Override // com.bytedance.android.live.BaseDialogFragmentV2, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/bytedance/android/live/effect/sticker/ui/gestureV3/LiveGestureMagicDialogFragmentVCD";
    }

    @Override // com.bytedance.android.live.BaseDialogFragmentV2, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "LiveGestureMagicDialogFragmentVCD";
    }

    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        syncGestureMagicList();
    }

    private final void initAdapter() {
        C1434910nKo gestureMagicPageAdapter = getGestureMagicPageAdapter();
        InterfaceC1434980nKv interfaceC1434980nKv = new InterfaceC1434980nKv() { // from class: X.0nKm
            @Override // X.InterfaceC1434980nKv
            public final void LIZ(Boolean bool, Sticker sticker) {
                long id;
                boolean zBooleanValue = bool.booleanValue();
                C1436560nNT<Long> c1436560nNT = InterfaceC1432320nGd.LJIIJ;
                LiveEffectContextFactoryDelegate$Type liveEffectContextFactoryDelegate$Type = this.LIZ.type;
                if (sticker != null) {
                    id = sticker.getId();
                } else {
                    id = 0;
                }
                c1436560nNT.LIZJ(liveEffectContextFactoryDelegate$Type, Long.valueOf(id));
                if (sticker != null && this.LIZ.isViewValid() && !StringUtils.isEmpty(sticker.getUnzipPath())) {
                    if (zBooleanValue) {
                        List<String> list = LiveEffectContext.LJII;
                        if (C1435400nLb.LIZ(this.LIZ.type).LIZIZ().getLiveComposerPresenter().H4(sticker)) {
                            this.LIZ.showTabGuideTipIfNeed(sticker);
                            this.LIZ.getLiveComposerManager().addCurrentSticker(C1431860nFt.LIZIZ, sticker, "LiveGestureMagicDialogFragmentNewStyle_initAdapter");
                            return;
                        }
                        return;
                    }
                    this.LIZ.getLiveComposerManager().removeCurrentSticker(C1431860nFt.LIZIZ, sticker, "LiveGestureMagicDialogFragmentNewStyle_initAdapter");
                }
            }
        };
        gestureMagicPageAdapter.getClass();
        gestureMagicPageAdapter.b = interfaceC1434980nKv;
    }

    public final C1434910nKo getGestureMagicPageAdapter() {
        return (C1434910nKo) this.gestureMagicPageAdapter$delegate.getValue();
    }

    public final ILiveEffectComposerManager getLiveComposerManager() {
        return (ILiveEffectComposerManager) this.liveComposerManager$delegate.getValue();
    }

    @Override // X.InterfaceC1297160jkd
    public boolean isShowing() {
        Dialog dialog = getDialog();
        if (dialog != null) {
            return dialog.isShowing();
        }
        return false;
    }

    public final boolean isViewValid() {
        if (isAdded() && !isHidden() && getView() != null) {
            return true;
        }
        return false;
    }

    public final void syncGestureMagicList() {
        ((LoadingStatusView) _$_findCachedViewById(R.id.uje)).LIZLLL();
        List<String> list = LiveEffectContext.LJII;
        C1435400nLb.LIZ(this.type).LIZIZ().getLiveComposerPresenter().F4(C1431860nFt.LIZIZ, new InterfaceC1436400nND() { // from class: X.0nKn
            @Override // X.InterfaceC1436400nND
            public final void onSyncStickersFailed() {
                if (!this.LIZ.isViewValid()) {
                    return;
                }
                ((LoadingStatusView) this.LIZ._$_findCachedViewById(R.id.uje)).LIZJ();
            }

            @Override // X.InterfaceC1436400nND
            public final void onSyncStickersSuccess(EffectChannelResponse effectChannelResponse) {
                boolean z;
                Dialog dialog;
                Window window;
                View childAt;
                List<EffectCategoryResponse> categoryResponseList;
                if (!this.LIZ.isViewValid()) {
                    return;
                }
                if (effectChannelResponse != null && (categoryResponseList = effectChannelResponse.getCategoryResponseList()) != null && !categoryResponseList.isEmpty()) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z) {
                    ((LoadingStatusView) this.LIZ._$_findCachedViewById(R.id.uje)).LIZIZ();
                    return;
                }
                this.LIZ.categoryResponseList = effectChannelResponse.getCategoryResponseList();
                ((LoadingStatusView) this.LIZ._$_findCachedViewById(R.id.uje)).LIZ();
                this.LIZ._$_findCachedViewById(R.id.uje).setVisibility(8);
                C1434910nKo gestureMagicPageAdapter = this.LIZ.getGestureMagicPageAdapter();
                List<EffectCategoryResponse> categoryResponseList2 = effectChannelResponse.getCategoryResponseList();
                gestureMagicPageAdapter.getClass();
                Intrinsics.checkNotNullParameter(categoryResponseList2, "categoryResponseList");
                gestureMagicPageAdapter.c = categoryResponseList2;
                for (Map.Entry entry : ((HashMap) gestureMagicPageAdapter.f).entrySet()) {
                    int iIntValue = ((Number) entry.getKey()).intValue();
                    RecyclerView.LayoutManager layoutManager = ((RecyclerView) entry.getValue()).getLayoutManager();
                    if ((layoutManager instanceof LinearLayoutManager) && layoutManager != null && (childAt = layoutManager.getChildAt(0)) != null) {
                        gestureMagicPageAdapter.g.put(Integer.valueOf(iIntValue), new Integer[]{Integer.valueOf(layoutManager.getPosition(childAt)), Integer.valueOf(childAt.getLeft())});
                    }
                }
                gestureMagicPageAdapter.notifyDataSetChanged();
                if (effectChannelResponse.getCategoryResponseList().size() >= 3 && (dialog = this.LIZ.getDialog()) != null && (window = dialog.getWindow()) != null) {
                    window.setLayout(-1, C1621630sBy.LIZJ(272.0f));
                }
            }
        });
    }

    @Override // X.InterfaceC1297160jkd
    public void setOnDismissListener(DialogInterface.OnDismissListener onDismissListener) {
        Intrinsics.checkNotNullParameter(onDismissListener, "onDismissListener");
        this.onDismissListener = onDismissListener;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(1, R.style.__res_0x7f120bcf);
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        DialogInterface.OnDismissListener onDismissListener = this.onDismissListener;
        if (onDismissListener != null) {
            onDismissListener.onDismiss(dialog);
        }
        super.onDismiss(dialog);
    }

    @JvmStatic
    public static final LiveGestureMagicDialogFragmentVCD newInstance(LiveEffectContextFactoryDelegate$Type type) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(type, "type");
        LiveGestureMagicDialogFragmentVCD liveGestureMagicDialogFragmentVCD = new LiveGestureMagicDialogFragmentVCD();
        liveGestureMagicDialogFragmentVCD.type = type;
        return liveGestureMagicDialogFragmentVCD;
    }

    @Override // androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog, "onCreateDialog(...)");
        dialogOnCreateDialog.requestWindowFeature(1);
        dialogOnCreateDialog.setCanceledOnTouchOutside(true);
        return dialogOnCreateDialog;
    }

    public View _$_findCachedViewById(int i) {
        if (this._$_findViewCache == null) {
            this._$_findViewCache = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this._$_findViewCache.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this._$_findViewCache.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        Window window;
        super.onActivityCreated(bundle);
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            window.setBackgroundDrawable(new ColorDrawable(0));
            window.setGravity(80);
            window.setLayout(-1, C1621630sBy.LIZJ(208.0f));
        }
    }

    private final String getTabTip(EffectCategoryResponse effectCategoryResponse) {
        Object next;
        Object next2;
        Iterator<T> it = effectCategoryResponse.getTags().iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (StringsKt__StringsJVMKt.startsWith$default((String) next, "tip", false, 2, null)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        String str = (String) next;
        if (str == null) {
            return null;
        }
        Iterator it2 = StringsKt__StringsKt.split$default((CharSequence) str, new String[]{Constants.COLON_SEPARATOR}, false, 0, 6, (Object) null).iterator();
        while (true) {
            if (it2.hasNext()) {
                next2 = it2.next();
                if (!StringUtils.equal("tip", (String) next2)) {
                    break;
                }
            } else {
                next2 = null;
                break;
            }
        }
        String str2 = (String) next2;
        if (str2 == null) {
            return null;
        }
        return str2;
    }

    public final void showTabGuideTipIfNeed(Sticker sticker) {
        Object next;
        List<? extends EffectCategoryResponse> list = this.categoryResponseList;
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (contains(sticker, ((EffectCategoryResponse) next).getTotalEffects())) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            EffectCategoryResponse effectCategoryResponse = (EffectCategoryResponse) next;
            if (effectCategoryResponse != null) {
                C1436560nNT<Map<String, Boolean>> c1436560nNT = InterfaceC1432320nGd.LJIIIIZZ;
                Map<String, Boolean> mapLIZ = c1436560nNT.LIZ(this.type);
                if (!mapLIZ.containsKey(effectCategoryResponse.getId()) || !Intrinsics.areEqual(mapLIZ.get(effectCategoryResponse.getId()), Boolean.TRUE)) {
                    Intrinsics.checkNotNull(mapLIZ);
                    mapLIZ.put(effectCategoryResponse.getId(), Boolean.TRUE);
                    String tabTip = getTabTip(effectCategoryResponse);
                    if (tabTip != null) {
                        List<String> list2 = LiveEffectContext.LJII;
                        C1435400nLb.LIZ(this.type).LJII().LIZJ(tabTip);
                        c1436560nNT.LIZJ(this.type, mapLIZ);
                    }
                }
            }
        }
    }

    private final boolean contains(Sticker sticker, List<? extends Effect> list) throws NumberFormatException {
        for (Object obj : list) {
            long id = sticker.getId();
            Long lValueOf = Long.valueOf(((Effect) obj).getEffectId());
            if (lValueOf != null && id == lValueOf.longValue()) {
                if (obj != null) {
                    return true;
                }
                return false;
            }
        }
        return false;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.uje), new View.OnClickListener() { // from class: X.04ef
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ViewEventTracker.onViewClick(view2);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view2);
                } else {
                    OperateMonitor.onClick(view2, ViewOnClickListenerC1191804ef.class.getName());
                    LIZ(this, view2);
                }
            }

            public static void LIZ(ViewOnClickListenerC1191804ef viewOnClickListenerC1191804ef, View view2) {
                String simpleName;
                viewOnClickListenerC1191804ef.getClass();
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(viewOnClickListenerC1191804ef.toString());
                        sb.append(',');
                        if (view2 == null) {
                            simpleName = null;
                        } else {
                            simpleName = view2.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.l.ef.st.ui.gestureV3.LiveGestureMagicDialogFragmentVCD$onViewCreated$1", "com_bytedance_android_live_effect_sticker_ui_gestureV3_LiveGestureMagicDialogFragmentVCD$onViewCreated$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d3b3e, null, false);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, new ACListenerS40S0100000_2(this, 331));
        LoadingStatusView loadingStatusView = (LoadingStatusView) _$_findCachedViewById(R.id.uje);
        C07IB c07ibLIZ = C07IB.LIZ(getContext());
        c07ibLIZ.LIZIZ((int) UIUtils.dip2Px(getContext(), 56.0f));
        c07ibLIZ.LIZLLL = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        loadingStatusView.setBuilder(c07ibLIZ);
        ((RecyclerView) _$_findCachedViewById(R.id.jx2)).setAdapter(getGestureMagicPageAdapter());
        ((RecyclerView) _$_findCachedViewById(R.id.jx2)).setLayoutManager(new LinearLayoutManager(getContext(), 1, false));
        initAdapter();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3b03, viewGroup, false);
    }
}
