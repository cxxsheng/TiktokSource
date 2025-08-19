package com.bytedance.android.live.liveinteract.linkpanel.dialog;

import X.C0B3Z;
import X.C0BP5;
import X.C0BTH;
import X.C0BZ7;
import X.C0C58;
import X.C0C7H;
import X.C1295704vQ;
import X.C1621630sBy;
import X.C294650Ba0;
import X.C294740Ba9;
import X.C294800BaF;
import X.C295180Bar;
import X.C671040QDr;
import X.InterfaceC1461790o2A;
import X.InterfaceC1698806eF;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.message.IText;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.setting.LiveInfraPluginProperties;
import com.bytedance.android.live.liveinteract.linkpanel.dialog.GuestApplyDialog;
import com.bytedance.android.live.liveinteract.linkpanel.util.LinkPanelUtilKt;
import com.bytedance.android.live.liveinteract.linkpanel.widget.GuestApplyContentWidget;
import com.bytedance.android.livesdk.LiveDialogFragment;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdk.utils.OrientationUtils;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.WidgetManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS302S0000000_6;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* loaded from: classes52.dex */
public final class GuestApplyDialog extends LiveDialogFragment implements C0B3Z {
    public static final C294650Ba0 Companion = new Object() { // from class: X.0Ba0
    };
    public Function0<Unit> destroyCallback;
    public GuestApplyContentWidget guestApplyInfoWidget;
    public boolean mIsAdded;
    public String requestPage;
    public IRoom room;
    public IText titleText;
    public C294800BaF topBarWidget;
    public WidgetManager widgetManager;
    public int position = -1;
    public final Lazy vm$delegate = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS302S0000000_6.get$arr$(131));
    public final InterfaceC1698806eF<Integer> applyStateObserver = new InterfaceC1698806eF() { // from class: X.0BaA
        @Override // X.InterfaceC1698806eF
        public final void onChanged(Object obj) {
            Integer num = (Integer) obj;
            if (num != null) {
                GuestApplyDialog guestApplyDialog = this.a;
                int iIntValue = num.intValue();
                if (iIntValue != 0) {
                    if (iIntValue != 1) {
                        if (iIntValue == 2) {
                            guestApplyDialog.dismiss();
                            return;
                        }
                        return;
                    } else {
                        C294740Ba9 vm = guestApplyDialog.getVm();
                        if (vm == null) {
                            return;
                        }
                        C294740Ba9.Zk1(vm, true, guestApplyDialog.getRoom(), null, guestApplyDialog.getWaitingListType(), false, 52);
                        return;
                    }
                }
                C294740Ba9 vm2 = guestApplyDialog.getVm();
                if (vm2 == null) {
                    return;
                }
                C294740Ba9.Zk1(vm2, true, guestApplyDialog.getRoom(), null, guestApplyDialog.getWaitingListType(), false, 52);
            }
        }
    };

    public final int getPosition() {
        return this.position;
    }

    public final IRoom getRoom() {
        return this.room;
    }

    public final IText getTitleText() {
        return this.titleText;
    }

    public final C294740Ba9 getVm() {
        return (C294740Ba9) this.vm$delegate.getValue();
    }

    public int getWaitingListType() {
        GuestApplyContentWidget guestApplyContentWidget = this.guestApplyInfoWidget;
        if (guestApplyContentWidget != null) {
            return guestApplyContentWidget.q;
        }
        return 0;
    }

    public final void hideKeyBoard() {
        Dialog dialog;
        View currentFocus;
        InputMethodManager inputMethodManager;
        Dialog dialog2 = getDialog();
        Context context = getContext();
        if (dialog2 != null && context != null && (dialog = getDialog()) != null && (currentFocus = dialog.getCurrentFocus()) != null && (inputMethodManager = (InputMethodManager) context.getSystemService("input_method")) != null && inputMethodManager.isActive()) {
            inputMethodManager.hideSoftInputFromWindow(currentFocus.getWindowToken(), 0);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        C0BZ7 c0bz7LIZ = C671040QDr.LIZ();
        if (c0bz7LIZ != null && c0bz7LIZ.LJI()) {
            WidgetManager widgetManager = this.widgetManager;
            if (widgetManager != null) {
                widgetManager.unload(this.topBarWidget);
            }
            WidgetManager widgetManager2 = this.widgetManager;
            if (widgetManager2 != null) {
                widgetManager2.unload(this.guestApplyInfoWidget);
            }
            WidgetManager widgetManager3 = this.widgetManager;
            if (widgetManager3 != null) {
                widgetManager3.contentView = null;
            }
            this.widgetManager = null;
            this.topBarWidget = null;
            this.guestApplyInfoWidget = null;
            Function0<Unit> function0 = this.destroyCallback;
            if (function0 != null) {
                function0.invoke();
                this.destroyCallback = null;
            }
        }
        C0C7H.LJIIJ().LJIIIZ(this.applyStateObserver);
    }

    public final void setPosition(int i) {
        this.position = i;
    }

    public final void setRoom(IRoom iRoom) {
        this.room = iRoom;
    }

    public final void setTitleText(IText iText) {
        this.titleText = iText;
    }

    public final void updateTitleText(IText iText) {
        C294800BaF c294800BaF = this.topBarWidget;
        if (c294800BaF == null) {
            this.titleText = iText;
        } else {
            c294800BaF.Ig(iText);
        }
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        dialogOnCreateDialog.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: X.0BaB
            @Override // android.content.DialogInterface.OnCancelListener
            public final void onCancel(DialogInterface dialogInterface) {
                this.a.hideKeyBoard();
            }
        });
        dialogOnCreateDialog.setCanceledOnTouchOutside(true);
        return dialogOnCreateDialog;
    }

    public final boolean isPaidIncreasePriceEnable(IRoom iRoom) {
        Map<String, String> anchorABMap;
        String str;
        Integer intOrNull;
        if (iRoom == null || (anchorABMap = iRoom.getAnchorABMap()) == null || (str = anchorABMap.get("optran_paid_linkmic")) == null || (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(str)) == null || intOrNull.intValue() != 2) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.Fragment
    @Deprecated(message = "Deprecated in Java")
    public void onActivityCreated(Bundle bundle) {
        Window window;
        super.onActivityCreated(bundle);
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window).setPadding(0, 0, 0, 0);
            window.setLayout(-1, -1);
            window.setBackgroundDrawable(new ColorDrawable(0));
            window.setGravity(80);
            window.setSoftInputMode(48);
            C0BP5.LIZIZ(window, 0, 14);
        }
        setBottomSheetSlideProcessor(new InterfaceC1461790o2A() { // from class: X.0BaD
            @Override // X.InterfaceC1461790o2A
            public final /* synthetic */ boolean LIZ(int i) {
                return true;
            }

            @Override // X.InterfaceC1461790o2A
            public final boolean LIZIZ() {
                return true;
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(1, R.style.__res_0x7f120c0d);
        String str = this.requestPage;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        C295180Bar.LJJIIZI(C0BTH.LIZ(), linkedHashMap);
        C295180Bar.LJJIII(Integer.valueOf(C0BTH.LIZ()), null, linkedHashMap);
        C295180Bar.LJJII(linkedHashMap);
        if (str != null) {
            linkedHashMap.put("request_page", str);
        }
        C295180Bar.LJJIJIIJI(Integer.valueOf(LinkPanelUtilKt.LIZJ()), linkedHashMap);
        MiddlewareLiveLogger.inst().sendLog("livesdk_guest_connection_apply_page_show", linkedHashMap, IRoom.class);
        Integer num = (Integer) C0C7H.LJIIJ().LIZIZ;
        if (num == null || num.intValue() != 2) {
            C0C7H.LJIIJ().LJI(this.applyStateObserver);
        }
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        MutableLiveData<Integer> mutableLiveData;
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        this.mIsAdded = false;
        GuestApplyContentWidget guestApplyContentWidget = this.guestApplyInfoWidget;
        if (guestApplyContentWidget != null) {
            guestApplyContentWidget.p = false;
        }
        super.onDismiss(dialog);
        C294740Ba9 vm = getVm();
        if (vm != null) {
            vm.s.clear();
            vm.b = "";
            vm.i.setValue(null);
            vm.l.setValue(null);
            vm.e = true;
            ((ArrayList) vm.h).clear();
            vm.f1414m.setValue(null);
            vm.n.setValue(null);
            vm.g = 0L;
            vm.f1415t = false;
            C0C58.LJIIL().LJJJIL = 0L;
        }
        C294740Ba9 vm2 = getVm();
        if (vm2 != null && (mutableLiveData = vm2.k) != null) {
            mutableLiveData.removeObservers(this);
        }
    }

    public final void show(Context context, String str) {
        FragmentManager supportFragmentManager;
        Intrinsics.checkNotNullParameter(context, "context");
        if (!isShowing() && !this.mIsAdded) {
            this.mIsAdded = true;
            this.requestPage = str;
            FragmentActivity fragmentActivityLIZIZ = C1295704vQ.LIZIZ(context);
            if (fragmentActivityLIZIZ != null && (supportFragmentManager = fragmentActivityLIZIZ.getSupportFragmentManager()) != null) {
                show(supportFragmentManager, "GuestApplyDialog");
            }
        }
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        MutableLiveData<Integer> mutableLiveData;
        MutableLiveData<Integer> mutableLiveData2;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        this.topBarWidget = new C294800BaF(getVm(), this.room, this.position);
        this.widgetManager = WidgetManager.of(this, view);
        WidgetManager widgetManager = this.widgetManager;
        if (widgetManager != null) {
            widgetManager.load(R.id.v8x, this.topBarWidget);
        }
        this.guestApplyInfoWidget = new GuestApplyContentWidget(getVm(), this.room, this);
        WidgetManager widgetManager2 = this.widgetManager;
        if (widgetManager2 != null) {
            widgetManager2.load(R.id.kaj, this.guestApplyInfoWidget);
        }
        if (OrientationUtils.LJIIL()) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.kaj);
            ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
            if ((layoutParams instanceof ConstraintLayout.LayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                marginLayoutParams.height = C1621630sBy.LJIL() - C1621630sBy.LIZJ(56.0f);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, marginLayoutParams);
            }
        }
        try {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("sortTypeLiveData start observe owner = ");
            sb.append(this);
            ALogger.i("GuestApplyDialog", StringBuilderCache.release(sb));
            C294740Ba9 vm = getVm();
            if (vm != null && (mutableLiveData2 = vm.k) != null) {
                mutableLiveData2.removeObservers(this);
            }
            C294740Ba9 vm2 = getVm();
            if (vm2 != null && (mutableLiveData = vm2.k) != null) {
                mutableLiveData.observe(this, new Observer() { // from class: X.0AZw
                    @Override // androidx.lifecycle.Observer
                    public final void onChanged(Object obj) {
                        Integer num = (Integer) obj;
                        if (num != null) {
                            int iIntValue = num.intValue();
                            if (iIntValue != 41) {
                                if (iIntValue != 42) {
                                    if (iIntValue != 71) {
                                        PluginProperty<Integer> pluginProperty = LiveInfraPluginProperties.AUDIENCE_APPLY_SORT_MODE;
                                        pluginProperty.getClass();
                                        C289910BHu.LJ(pluginProperty, 40);
                                        return;
                                    }
                                } else {
                                    PluginProperty<Integer> pluginProperty2 = LiveInfraPluginProperties.AUDIENCE_APPLY_SORT_MODE;
                                    pluginProperty2.getClass();
                                    C289910BHu.LJ(pluginProperty2, 42);
                                    return;
                                }
                            }
                            PluginProperty<Integer> pluginProperty3 = LiveInfraPluginProperties.AUDIENCE_APPLY_SORT_MODE;
                            pluginProperty3.getClass();
                            C289910BHu.LJ(pluginProperty3, 41);
                            return;
                        }
                        PluginProperty<Integer> pluginProperty4 = LiveInfraPluginProperties.AUDIENCE_APPLY_SORT_MODE;
                        pluginProperty4.getClass();
                        C289910BHu.LJ(pluginProperty4, 40);
                    }
                });
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.lin16.di.gue21", "ovcr", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("sortTypeLiveData observe err. owner = ");
            sb2.append(this);
            ALogger.e("GuestApplyDialog", StringBuilderCache.release(sb2));
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(R.layout.__res_0x7f0d398b, viewGroup);
    }

    @JvmStatic
    public static final GuestApplyDialog newInstance(IRoom iRoom, int i, Function0<Unit> function0) {
        Companion.getClass();
        GuestApplyDialog guestApplyDialog = new GuestApplyDialog();
        guestApplyDialog.setRoom(iRoom);
        guestApplyDialog.setPosition(i);
        guestApplyDialog.destroyCallback = function0;
        return guestApplyDialog;
    }
}
