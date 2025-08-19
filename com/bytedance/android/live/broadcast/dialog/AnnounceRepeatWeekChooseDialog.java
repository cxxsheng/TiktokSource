package com.bytedance.android.live.broadcast.dialog;

import X.AbstractC212786188v;
import X.C09B5;
import X.C1621630sBy;
import X.C1627510sLS;
import X.C182W;
import X.C182X;
import X.C182Y;
import X.C182Z;
import X.C183P;
import X.C189F;
import X.C212770188f;
import X.C212772188h;
import X.C212773188i;
import X.C951570alE;
import X.InterfaceC1162204Zt;
import X.InterfaceC1616790s4A;
import Y.ACListenerS19S0200000_6;
import Y.ACListenerS40S0100000_2;
import Y.AConsumerS130S0100000_43;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.ListView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.AnnouncementDataSource;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.kt.DataContextExtensionKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.livesdk.announce.AnnouncementInfo;
import com.ss.android.ugc.aweme.R;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS874S0100000_43;
import kotlin.jvm.internal.ALambdaS927S0100000_43;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;

/* loaded from: classes39.dex */
public final class AnnounceRepeatWeekChooseDialog extends AnnounceBaseDialog {
    public static final C212772188h Companion = new C212772188h();
    public final int closeButtonVisible;
    public final int subtitleVis;
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    public final int yesTextViewVisible = 8;
    public final int backTextViewVisible = 8;
    public final int backIvVisible = 8;
    public final Drawable backgroundWithCornor = C1621630sBy.LJIIJJI(R.drawable.__res_0x7f0862d2);

    @JvmStatic
    public static final void open(C212773188i c212773188i) {
        Companion.getClass();
        C212772188h.LIZ(c212773188i);
    }

    @Override // com.bytedance.android.live.broadcast.dialog.AnnounceBaseDialog
    public int getBackIvVisible() {
        return this.backIvVisible;
    }

    @Override // com.bytedance.android.live.broadcast.dialog.AnnounceBaseDialog
    public int getBackTextViewVisible() {
        return this.backTextViewVisible;
    }

    @Override // com.bytedance.android.live.broadcast.dialog.AnnounceBaseDialog
    public Drawable getBackgroundWithCornor() {
        return this.backgroundWithCornor;
    }

    @Override // com.bytedance.android.live.broadcast.dialog.AnnounceBaseDialog
    public int getCloseButtonVisible() {
        return this.closeButtonVisible;
    }

    @Override // com.bytedance.android.live.broadcast.dialog.AnnounceBaseDialog
    public int getSubtitleVis() {
        return this.subtitleVis;
    }

    @Override // com.bytedance.android.live.broadcast.dialog.AnnounceBaseDialog
    public int getYesTextViewVisible() {
        return this.yesTextViewVisible;
    }

    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    @Override // com.bytedance.android.live.broadcast.dialog.AnnounceBaseDialog, com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // com.bytedance.android.live.broadcast.dialog.AnnounceBaseDialog
    /* renamed from: getTitle */
    public String mo292getTitle() {
        String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f118e3a);
        Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
        return strLJJIII;
    }

    @Override // com.bytedance.android.live.broadcast.dialog.AnnounceBaseDialog
    public void createViewModel() {
        Pair pairLIZ = C183P.LIZ(new ALambdaS874S0100000_43(this, 23));
        setAnnounceVM((AbstractC212786188v) pairLIZ.getFirst());
        Disposable announceVMDisposable = getAnnounceVMDisposable();
        if (announceVMDisposable != null && (!announceVMDisposable.isDisposed())) {
            announceVMDisposable.dispose();
        }
        setAnnounceVMDisposable((Disposable) pairLIZ.getSecond());
        C1627510sLS c1627510sLS = (C1627510sLS) pairLIZ.getFirst();
        C212770188f.f4453m.getClass();
        C183P.LIZLLL(C212770188f.o, c1627510sLS);
    }

    @Override // com.bytedance.android.live.broadcast.dialog.AnnounceBaseDialog
    public void observeViewModel() {
        super.observeViewModel();
        if (getAnnounceVM() instanceof C212770188f) {
            AbstractC212786188v announceVM = getAnnounceVM();
            Intrinsics.checkNotNull(announceVM, "null cannot be cast to non-null type com.bytedance.android.live.broadcast.viewmodel.AnnounceRepeatWeekViewModel");
            C212770188f c212770188f = (C212770188f) announceVM;
            C951570alE c951570alE = c212770188f.l;
            KProperty<?>[] kPropertyArr = C212770188f.n;
            RxUtilKt.LIZIZ(DataContextExtensionKt.LIZ((InterfaceC1162204Zt) c951570alE.LIZ(c212770188f, kPropertyArr[1]), new ALambdaS927S0100000_43(this, 60)), c212770188f.f);
            RxUtilKt.LIZIZ(((InterfaceC1616790s4A) c212770188f.k.LIZ(c212770188f, kPropertyArr[0])).onEvent().subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS927S0100000_43(this, 61), 82)), c212770188f.f);
        }
    }

    @Override // com.bytedance.android.live.broadcast.dialog.AnnounceBaseDialog
    public void afterOnViewCreated() {
        ArrayList<C182Z> arrayList;
        C09B5<AnnouncementInfo> c09b5;
        AnnouncementInfo value;
        C182W c182w;
        AnnouncementDataSource announcementDataSourceLIZJ = AnnouncementDataSource.Companion.LIZJ(getContext());
        if (announcementDataSourceLIZJ != null && (c09b5 = announcementDataSourceLIZJ.b) != null && (value = c09b5.getValue()) != null && (c182w = value.dateInfo) != null) {
            arrayList = c182w.LIZIZ;
        } else {
            arrayList = null;
        }
        if (new SettingKey<Boolean>() { // from class: X.0813
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue().booleanValue()) {
            Context context = getContext();
            getAnnounceVM();
            C182X c182x = new C182X(context, arrayList);
            ((ListView) _$_findCachedViewById(R.id.xnu)).setAdapter((ListAdapter) c182x);
            View view_$_findCachedViewById = _$_findCachedViewById(R.id.wsb);
            if (view_$_findCachedViewById != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view_$_findCachedViewById, new ACListenerS19S0200000_6(this, c182x, 10));
            }
        } else {
            Context context2 = getContext();
            getAnnounceVM();
            C182Y c182y = new C182Y(context2, arrayList);
            ((ListView) _$_findCachedViewById(R.id.xnu)).setAdapter((ListAdapter) c182y);
            View view_$_findCachedViewById2 = _$_findCachedViewById(R.id.wsb);
            if (view_$_findCachedViewById2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view_$_findCachedViewById2, new ACListenerS19S0200000_6(this, c182y, 11));
            }
        }
        ImageView closeButton = getCloseButton();
        if (closeButton != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(closeButton, new ACListenerS40S0100000_2(this, 188));
        }
    }

    @Override // com.bytedance.android.live.broadcast.dialog.AnnounceBaseDialog
    public View onCreateContentView(FrameLayout frameLayout) throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d3926, frameLayout, true);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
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

    @Override // com.bytedance.android.live.broadcast.dialog.AnnounceBaseDialog, com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        int enterFromType = getEnterFromType();
        HashMap map = new HashMap();
        map.put("panel_type", "period");
        C189F.LIZLLL(enterFromType, map);
        C189F.LJIIJ("livesdk_live_announce_setting_show", map);
    }
}
