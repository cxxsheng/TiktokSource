package com.bytedance.android.live.broadcast.dialog;

import X.AbstractC212786188v;
import X.C09B5;
import X.C1621630sBy;
import X.C1627510sLS;
import X.C182W;
import X.C183P;
import X.C189F;
import X.C212775188k;
import X.C212777188m;
import X.C212778188n;
import X.C2235891CWi;
import X.C951570alE;
import X.InterfaceC1616790s4A;
import X.InterfaceC305350BrG;
import Y.ACListenerS43S0100000_6;
import Y.AConsumerS130S0100000_43;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.AnnouncementDataSource;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.livesdk.announce.AnnouncementInfo;
import com.bytedance.ies.sdk.widgets.Widget;
import com.bytedance.ies.sdk.widgets.WidgetManager;
import com.ss.android.ugc.aweme.R;
import io.reactivex.disposables.Disposable;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS874S0100000_43;
import kotlin.jvm.internal.ALambdaS927S0100000_43;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;

/* loaded from: classes39.dex */
public final class AnnounceTimeSettingDialog extends AnnounceBaseDialog {
    public static final C212777188m Companion = new C212777188m();
    public final int backTextViewVisible;
    public ViewGroup timeSelectContainer;
    public final int yesTextViewVisible;
    public final Lazy timeSelectWidget$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS874S0100000_43(this, 25));
    public boolean ignorePeriod = true;
    public final int closeButtonVisible = 8;
    public final int backIvVisible = 8;

    @JvmStatic
    public static final void open(C212778188n c212778188n) {
        Companion.getClass();
        C212777188m.LIZ(c212778188n);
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
    public int getCloseButtonVisible() {
        return this.closeButtonVisible;
    }

    public final ViewGroup getTimeSelectContainer() {
        return this.timeSelectContainer;
    }

    @Override // com.bytedance.android.live.broadcast.dialog.AnnounceBaseDialog
    public int getYesTextViewVisible() {
        return this.yesTextViewVisible;
    }

    public final C2235891CWi getTimeSelectWidget() {
        return (C2235891CWi) this.timeSelectWidget$delegate.getValue();
    }

    @Override // com.bytedance.android.live.broadcast.dialog.AnnounceBaseDialog
    /* renamed from: getTitle */
    public String mo292getTitle() {
        String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f118e44);
        Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
        return strLJJIII;
    }

    @Override // com.bytedance.android.live.broadcast.dialog.AnnounceBaseDialog
    public void afterOnViewCreated() {
        configTimeSelector();
        TextView backTextView = getBackTextView();
        if (backTextView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(backTextView, new ACListenerS43S0100000_6(this, 67));
        }
        TextView yesTextView = getYesTextView();
        if (yesTextView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(yesTextView, new ACListenerS43S0100000_6(this, 68));
        }
    }

    @Override // com.bytedance.android.live.broadcast.dialog.AnnounceBaseDialog
    public void createViewModel() {
        Pair pairLIZ = C183P.LIZ(new ALambdaS874S0100000_43(this, 24));
        setAnnounceVM((AbstractC212786188v) pairLIZ.getFirst());
        Disposable announceVMDisposable = getAnnounceVMDisposable();
        if (announceVMDisposable != null && (!announceVMDisposable.isDisposed())) {
            announceVMDisposable.dispose();
        }
        setAnnounceVMDisposable((Disposable) pairLIZ.getSecond());
        C1627510sLS c1627510sLS = (C1627510sLS) pairLIZ.getFirst();
        C212775188k.f4454m.getClass();
        C183P.LIZLLL(C212775188k.o, c1627510sLS);
    }

    private final void configTimeSelector() {
        final C182W c182w;
        C09B5<AnnouncementInfo> c09b5;
        AnnouncementInfo value;
        AnnouncementDataSource announcementDataSourceLIZJ = AnnouncementDataSource.Companion.LIZJ(getContext());
        ViewGroup viewGroup = null;
        if (announcementDataSourceLIZJ != null && (c09b5 = announcementDataSourceLIZJ.b) != null && (value = c09b5.getValue()) != null) {
            c182w = value.dateInfo;
        } else {
            c182w = null;
        }
        View contentView = getContentView();
        if (contentView != null) {
            viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(contentView, R.id._0jt_res_0x7f0aacf1);
        }
        this.timeSelectContainer = viewGroup;
        WidgetManager.of(this, getView()).load(this.timeSelectContainer, (Widget) getTimeSelectWidget(), true);
        getTimeSelectWidget().i = new InterfaceC305350BrG() { // from class: X.0BrH
            /* JADX WARN: Removed duplicated region for block: B:23:0x0073  */
            @Override // X.InterfaceC305350BrG
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZ() {
                /*
                    r6 = this;
                    X.182W r0 = r1
                    if (r0 == 0) goto L73
                    com.bytedance.android.live.broadcast.dialog.AnnounceTimeSettingDialog r0 = r2
                    X.1CWi r5 = r0.getTimeSelectWidget()
                    r5.getClass()
                    X.182W r3 = new X.182W
                    r2 = 0
                    r3.<init>(r2)
                    java.util.ArrayList<X.182Z> r1 = r3.LIZIZ
                    java.util.List<X.182Z> r0 = r5.l
                    r1.addAll(r0)
                    java.util.Calendar r4 = java.util.Calendar.getInstance()
                    java.util.List<java.util.Date> r1 = r5.j
                    com.bytedance.android.livesdk.widget.LiveNumberPicker r0 = r5.o
                    if (r0 == 0) goto L7e
                    int r0 = r0.getCurrentNumber()
                L28:
                    java.util.ArrayList r1 = (java.util.ArrayList) r1
                    java.lang.Object r0 = r1.get(r0)
                    java.util.Date r0 = (java.util.Date) r0
                    r4.setTime(r0)
                    com.bytedance.android.livesdk.widget.LiveNumberPicker r0 = r5.f4643m
                    if (r0 == 0) goto L7c
                    java.lang.String r0 = r0.getCurrentText()
                    if (r0 == 0) goto L7c
                    java.lang.Integer r0 = kotlin.text.StringsKt.toIntOrNull(r0)
                    if (r0 == 0) goto L7c
                    int r1 = r0.intValue()
                L47:
                    r0 = 11
                    r4.set(r0, r1)
                    com.bytedance.android.livesdk.widget.LiveNumberPicker r0 = r5.n
                    if (r0 == 0) goto L7a
                    java.lang.String r0 = r0.getCurrentText()
                    if (r0 == 0) goto L7a
                    java.lang.Integer r0 = kotlin.text.StringsKt.toIntOrNull(r0)
                    if (r0 == 0) goto L7a
                    int r1 = r0.intValue()
                L60:
                    r0 = 12
                    r4.set(r0, r1)
                    java.util.Date r0 = r4.getTime()
                    r3.LIZ = r0
                    X.182W r0 = r1
                    boolean r0 = r0.equals(r3)
                    if (r0 != 0) goto L74
                L73:
                    r2 = 1
                L74:
                    com.bytedance.android.live.broadcast.dialog.AnnounceTimeSettingDialog r0 = r2
                    r0.setSaveBtnStatus(r2)
                    return
                L7a:
                    r1 = 0
                    goto L60
                L7c:
                    r1 = 0
                    goto L47
                L7e:
                    r0 = 0
                    goto L28
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C305360BrH.LIZ():void");
            }
        };
        if (c182w != null && c182w.LJI() && !c182w.LJFF()) {
            ALogger.d("announcement", "announce time select widget disable save button");
            setSaveBtnStatus(false);
        } else {
            setSaveBtnStatus(true);
        }
    }

    @Override // com.bytedance.android.live.broadcast.dialog.AnnounceBaseDialog
    public void observeViewModel() {
        super.observeViewModel();
        if (getAnnounceVM() instanceof C212775188k) {
            AbstractC212786188v announceVM = getAnnounceVM();
            Intrinsics.checkNotNull(announceVM, "null cannot be cast to non-null type com.bytedance.android.live.broadcast.viewmodel.AnnounceTimeSettingViewModel");
            C212775188k c212775188k = (C212775188k) announceVM;
            C951570alE c951570alE = c212775188k.k;
            KProperty<?>[] kPropertyArr = C212775188k.n;
            RxUtilKt.LIZIZ(((InterfaceC1616790s4A) c951570alE.LIZ(c212775188k, kPropertyArr[0])).onEvent().subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS927S0100000_43(this, 73), 84)), c212775188k.f);
            RxUtilKt.LIZIZ(((InterfaceC1616790s4A) c212775188k.l.LIZ(c212775188k, kPropertyArr[1])).onEvent().subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS927S0100000_43(this, 74), 84)), c212775188k.f);
        }
    }

    public final void setTimeSelectContainer(ViewGroup viewGroup) {
        this.timeSelectContainer = viewGroup;
    }

    public final void setSaveBtnStatus(boolean z) {
        int i;
        TextView yesTextView = getYesTextView();
        if (yesTextView != null) {
            if (z) {
                i = 0;
            } else {
                i = 8;
            }
            yesTextView.setVisibility(i);
        }
    }

    @Override // com.bytedance.android.live.broadcast.dialog.AnnounceBaseDialog
    public View onCreateContentView(FrameLayout frameLayout) throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d392e, frameLayout, true);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    @Override // com.bytedance.android.live.broadcast.dialog.AnnounceBaseDialog, com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        int enterFromType = getEnterFromType();
        HashMap map = new HashMap();
        map.put("panel_type", "time");
        C189F.LIZLLL(enterFromType, map);
        C189F.LJIIJ("livesdk_live_announce_setting_show", map);
    }
}
