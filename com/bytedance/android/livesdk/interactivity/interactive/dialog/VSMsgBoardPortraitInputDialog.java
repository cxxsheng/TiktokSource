package com.bytedance.android.livesdk.interactivity.interactive.dialog;

import X.AbstractC1607590rpK;
import X.AnonymousClass0701;
import X.AnonymousClass0731;
import X.C07JV;
import X.C1597460rYz;
import X.C1607480rp9;
import X.C1607490rpA;
import X.C1607510rpC;
import X.C1607570rpI;
import X.C1607600rpL;
import X.C1607630rpO;
import X.C1607770rpc;
import X.C1607810rpg;
import X.C1621630sBy;
import X.C1696306dq;
import X.C1756906nc;
import X.C18427073m;
import X.C1943807cf;
import X.C2556109tE;
import X.C289910BHu;
import X.InterfaceC1607360rox;
import X.InterfaceC1607370roy;
import X.InterfaceC1607800rpf;
import X.InterfaceC1702406ep;
import X.InterfaceC1753706n6;
import Y.ACListenerS43S0100000_6;
import Y.AConsumerS119S0100000_32;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.EditText;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.live.common.keyboard.KeyBoardObservable;
import com.bytedance.android.live.common.keyboard.MeasureLinearLayout;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.android.livesdk.chatroom.msgboard.VSMsgBoardDress;
import com.bytedance.android.livesdk.chatroom.ui.KeyboardShadowView;
import com.bytedance.android.livesdk.chatroom.ui.VSInputPanelAttrs;
import com.bytedance.android.livesdk.chatroom.ui.VSMsgBoardInputConfig;
import com.bytedance.android.livesdk.chatroom.vs_base.base.ReplayDataContext;
import com.bytedance.android.livesdk.interactivity.interactive.dialog.SkinSelection;
import com.bytedance.android.livesdk.interactivity.interactive.dialog.VSMsgBoardPortraitInputDialog;
import com.bytedance.android.livesdk.interactivity.interactive.dialog.framework.VSInputPanelSectionContainer;
import com.bytedance.android.livesdk.interactivity.interactive.dialog.framework.VSInputSectionType;
import com.bytedance.android.livesdk.interactivity.interactive.dialog.provider.VsMsgBoardBottomTipSectionProvider;
import com.bytedance.android.livesdk.interactivity.interactive.dialog.provider.VsMsgBoardBottomTipSectionProvider$sectionBridge$1;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.episode.Episode;
import com.bytedance.android.livesdkapi.depend.model.live.episode.IEpisodeExtraInfo;
import com.bytedance.android.livesdkapi.depend.model.live.episode.VideoResolutionItem;
import com.bytedance.android.livesdkapi.depend.model.live.episode.main.IMainEpisode;
import com.bytedance.android.livesdkapi.interact.RefreshVSMessageBoardDataEvent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS38S0500000_32;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes27.dex */
public final class VSMsgBoardPortraitInputDialog extends VSMsgBoardInputDialog {
    public static final C1943807cf Companion = new Object() { // from class: X.07cf
    };
    public static final int textEmojiSizeInPx = C1621630sBy.LIZJ(15.0f);
    public VSInputPanelSectionContainer bottomSectionContainer;
    public VSInputPanelSectionContainer bottomTipSectionContainer;
    public View containerBody;
    public VSInputPanelSectionContainer contentSectionContainer;
    public VSInputPanelSectionContainer controlSectionContainer;
    public VSInputPanelSectionContainer shadowSectionContainer;
    public final long DELAY_TIME_100 = 100;
    public final long DELAY_TIME_200 = 200;
    public SkinSelection skinSelection = new SkinSelection();
    public final CompositeDisposable mCd = new CompositeDisposable();

    @Override // com.bytedance.android.livesdk.interactivity.interactive.dialog.VSMsgBoardInputDialog
    public void sendLiveInputEvent() {
    }

    @Override // com.bytedance.android.livesdk.interactivity.interactive.dialog.VSMsgBoardInputDialog, com.bytedance.android.livesdkapi.interact.IVSInputDialog
    public void dismissInputDialog() {
        super.dismissInputDialog();
        updateLocalDressStatus();
    }

    @Override // com.bytedance.android.livesdk.interactivity.interactive.dialog.VSMsgBoardInputDialog, com.bytedance.android.livesdkapi.interact.IVSInputDialog
    public void onSendSuccess() {
        super.onSendSuccess();
        this.skinSelection = new SkinSelection();
        updateLocalDressStatus();
    }

    @Override // com.bytedance.android.livesdk.interactivity.interactive.dialog.VSMsgBoardInputDialog, com.bytedance.android.livesdkapi.interact.IVSInputDialog
    public void hideSoftKeyBoard() {
        EditText editText;
        VSInputPanelSectionContainer vSInputPanelSectionContainer;
        AbstractC1607590rpK inputPanelBridges = getInputPanelBridges();
        if (inputPanelBridges != null && (editText = inputPanelBridges.LJFF) != null && (vSInputPanelSectionContainer = this.bottomSectionContainer) != null) {
            VSInputPanelSectionContainer.LIZLLL(vSInputPanelSectionContainer, VSInputSectionType.NONE, editText, 4);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        CompositeDisposable compositeDisposable = this.mCd;
        if (compositeDisposable != null) {
            compositeDisposable.dispose();
        }
        CompositeDisposable compositeDisposable2 = this.mCd;
        if (compositeDisposable2 != null) {
            compositeDisposable2.clear();
        }
    }

    @Override // com.bytedance.android.livesdk.interactivity.interactive.dialog.VSMsgBoardInputDialog
    public int getLayoutId() {
        VSInputPanelAttrs inputAttrs = getInputAttrs();
        if (inputAttrs != null && inputAttrs.isPad()) {
            return R.layout.__res_0x7f0d3bf4;
        }
        VSInputPanelAttrs inputAttrs2 = getInputAttrs();
        if (inputAttrs2 != null && inputAttrs2.isPortrait()) {
            return R.layout.__res_0x7f0d3bf2;
        }
        return R.layout.__res_0x7f0d3bf3;
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() throws NoSuchMethodException, SecurityException {
        final EditText editText;
        VSInputSectionType currentSectionType;
        MeasureLinearLayout rootView;
        KeyBoardObservable keyBoardObservable;
        super.onResume();
        VSInputPanelSectionContainer vSInputPanelSectionContainer = this.bottomSectionContainer;
        if (vSInputPanelSectionContainer != null && (rootView = getRootView()) != null && (keyBoardObservable = rootView.getKeyBoardObservable()) != null) {
            keyBoardObservable.register(vSInputPanelSectionContainer);
        }
        if (getMRestoreKeyboardWhenResume()) {
            VSInputPanelSectionContainer vSInputPanelSectionContainer2 = this.bottomSectionContainer;
            if (vSInputPanelSectionContainer2 != null) {
                currentSectionType = vSInputPanelSectionContainer2.getCurrentSectionType();
            } else {
                currentSectionType = null;
            }
            if (currentSectionType != VSInputSectionType.KEYBOARD) {
                setMRestoreKeyboardWhenResume(false);
                tryRestoreSoftKeyboard(this.DELAY_TIME_200, 1, 5);
                return;
            }
        }
        AbstractC1607590rpK inputPanelBridges = getInputPanelBridges();
        if (inputPanelBridges == null || (editText = inputPanelBridges.LJFF) == null) {
            return;
        }
        TimonTransmit.android_view_View_post(editText, new Runnable() { // from class: X.04pj
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                try {
                    editText.requestFocus();
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.li.int.int5.di.VSMsgBoardPortraitInputDialog$onResume$2$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                    ALogger.e("VSMsgBoardInputPanel", e);
                }
            }
        });
        editText.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: X.0rp1
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z) {
                final VSMsgBoardPortraitInputDialog vSMsgBoardPortraitInputDialog = this.a;
                TimonTransmit.android_view_View_postDelayed(view, new Runnable() { // from class: X.0rp0
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        VSInputSectionType currentSectionType2;
                        VSInputSectionType currentSectionType3;
                        VSInputPanelSectionContainer vSInputPanelSectionContainer3;
                        Window window;
                        if (vSMsgBoardPortraitInputDialog.isAdded() && vSMsgBoardPortraitInputDialog.getContext() != null) {
                            FragmentActivity activity = vSMsgBoardPortraitInputDialog.getActivity();
                            if (activity != null && (window = activity.getWindow()) != null) {
                                window.setSoftInputMode(48);
                            }
                            VSInputPanelSectionContainer vSInputPanelSectionContainer4 = vSMsgBoardPortraitInputDialog.bottomSectionContainer;
                            if (vSInputPanelSectionContainer4 != null) {
                                currentSectionType2 = vSInputPanelSectionContainer4.getCurrentSectionType();
                            } else {
                                currentSectionType2 = null;
                            }
                            if (currentSectionType2 != VSInputSectionType.NONE) {
                                VSInputPanelSectionContainer vSInputPanelSectionContainer5 = vSMsgBoardPortraitInputDialog.bottomSectionContainer;
                                if (vSInputPanelSectionContainer5 != null && (currentSectionType3 = vSInputPanelSectionContainer5.getCurrentSectionType()) != null && (vSInputPanelSectionContainer3 = vSMsgBoardPortraitInputDialog.bottomSectionContainer) != null) {
                                    VSInputPanelSectionContainer.LIZLLL(vSInputPanelSectionContainer3, currentSectionType3, null, 6);
                                    return;
                                }
                                return;
                            }
                            VSInputPanelSectionContainer vSInputPanelSectionContainer6 = vSMsgBoardPortraitInputDialog.bottomSectionContainer;
                            if (vSInputPanelSectionContainer6 == null) {
                                return;
                            }
                            VSInputPanelSectionContainer.LIZLLL(vSInputPanelSectionContainer6, VSInputSectionType.KEYBOARD, null, 6);
                        }
                    }
                }, vSMsgBoardPortraitInputDialog.DELAY_TIME_100);
                editText.setOnFocusChangeListener(null);
            }
        });
    }

    private final void updateLocalDressStatus() {
        Boolean boolValueOf;
        String currentUserId;
        String str;
        String str2;
        Set<String> set;
        DataCenter widgetDataCenter;
        VSInputPanelAttrs inputAttrs = getInputAttrs();
        boolean z = true;
        if (inputAttrs != null && inputAttrs.LJIILJJIL) {
            return;
        }
        SkinSelection skinSelection = this.skinSelection;
        DataCenter widgetDataCenter2 = null;
        if (skinSelection != null && (set = skinSelection.LIZJ) != null) {
            if ((set instanceof Collection) && set.isEmpty()) {
                z = false;
                boolValueOf = Boolean.valueOf(z);
            } else {
                for (String str3 : set) {
                    VSInputPanelAttrs inputAttrs2 = getInputAttrs();
                    if (inputAttrs2 != null) {
                        widgetDataCenter = inputAttrs2.getWidgetDataCenter();
                    } else {
                        widgetDataCenter = null;
                    }
                    if (!C1607570rpI.LIZJ(widgetDataCenter, str3)) {
                        break;
                    }
                }
                z = false;
                boolValueOf = Boolean.valueOf(z);
            }
        } else {
            boolValueOf = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        C18427073m c18427073mLIZ = C1696306dq.LIZ();
        if (c18427073mLIZ != null) {
            currentUserId = c18427073mLIZ.getCurrentUserId();
        } else {
            currentUserId = null;
        }
        sb.append(currentUserId);
        sb.append('_');
        VSInputPanelAttrs inputAttrs3 = getInputAttrs();
        if (inputAttrs3 != null) {
            widgetDataCenter2 = inputAttrs3.getWidgetDataCenter();
        }
        sb.append(C1607570rpI.LJFF(widgetDataCenter2));
        String strRelease = StringBuilderCache.release(sb);
        String str4 = "";
        if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
            AnonymousClass0731.LJJ.LIZ().put(strRelease, "");
            AnonymousClass0731.LJJI.LIZ().put(strRelease, "");
            return;
        }
        PluginProperty<HashMap<String, String>> pluginProperty = AnonymousClass0731.LJJ;
        HashMap<String, String> mapLIZ = pluginProperty.LIZ();
        SkinSelection skinSelection2 = this.skinSelection;
        if (skinSelection2 == null || (str = skinSelection2.LIZ) == null) {
            str = "";
        }
        mapLIZ.put(strRelease, str);
        C289910BHu.LJ(pluginProperty, mapLIZ);
        PluginProperty<HashMap<String, String>> pluginProperty2 = AnonymousClass0731.LJJI;
        HashMap<String, String> mapLIZ2 = pluginProperty2.LIZ();
        SkinSelection skinSelection3 = this.skinSelection;
        if (skinSelection3 != null && (str2 = skinSelection3.LIZIZ) != null) {
            str4 = str2;
        }
        mapLIZ2.put(strRelease, str4);
        C289910BHu.LJ(pluginProperty2, mapLIZ2);
    }

    @Override // com.bytedance.android.livesdk.interactivity.interactive.dialog.VSMsgBoardInputDialog
    public Map<String, String> getSendParams() {
        String str;
        String str2;
        DataCenter widgetDataCenter;
        InterfaceC1702406ep<Object> interfaceC1702406epSl1;
        IMainEpisode iMainEpisode;
        Map<Integer, C2556109tE> privilegeInfo;
        C2556109tE c2556109tE;
        IEpisodeExtraInfo episodeExtra;
        Map<String, C2556109tE> privilegeInfo2;
        C2556109tE c2556109tE2;
        String string;
        InterfaceC1607800rpf interfaceC1607800rpf;
        ReplayDataContext replayDataContextLJFF;
        Pair[] pairArr = new Pair[3];
        SkinSelection skinSelection = this.skinSelection;
        String string2 = "";
        if (skinSelection == null || (str = skinSelection.LIZ) == null) {
            str = "";
        }
        pairArr[0] = TuplesKt.to("skin_id", str);
        SkinSelection skinSelection2 = this.skinSelection;
        if (skinSelection2 == null || (str2 = skinSelection2.LIZIZ) == null) {
            str2 = "";
        }
        pairArr[1] = TuplesKt.to("badge_id", str2);
        VSInputPanelAttrs inputAttrs = getInputAttrs();
        InterfaceC1607800rpf interfaceC1607800rpfLJJI = null;
        if (inputAttrs != null) {
            widgetDataCenter = inputAttrs.getWidgetDataCenter();
        } else {
            widgetDataCenter = null;
        }
        InterfaceC1753706n6 interfaceC1753706n6LIZJ = C1756906nc.LIZJ();
        if (interfaceC1753706n6LIZJ != null && (replayDataContextLJFF = interfaceC1753706n6LIZJ.LJFF(widgetDataCenter)) != null) {
            interfaceC1702406epSl1 = replayDataContextLJFF.sl1();
        } else {
            interfaceC1702406epSl1 = null;
        }
        if (!(interfaceC1702406epSl1 instanceof InterfaceC1702406ep)) {
            interfaceC1702406epSl1 = null;
        }
        if (interfaceC1702406epSl1 != null && (interfaceC1607800rpf = (InterfaceC1607800rpf) interfaceC1702406epSl1.getValue()) != null) {
            interfaceC1607800rpfLJJI = interfaceC1607800rpf;
        } else {
            C07JV c07jvLJIJI = AnonymousClass0701.LJIJI(widgetDataCenter, null);
            if (c07jvLJIJI != null) {
                interfaceC1607800rpfLJJI = c07jvLJIJI.LJJI();
            }
            if ((interfaceC1607800rpfLJJI instanceof InterfaceC1607800rpf) && interfaceC1607800rpfLJJI != null) {
            }
            pairArr[2] = TuplesKt.to("entity_id", string2);
            return MapsKt__MapsKt.mapOf(pairArr);
        }
        IRoom room = interfaceC1607800rpfLJJI.getRoom();
        if (room != null && (episodeExtra = room.getEpisodeExtra()) != null && (privilegeInfo2 = episodeExtra.getPrivilegeInfo()) != null && (c2556109tE2 = privilegeInfo2.get("5")) != null && (string = Long.valueOf(c2556109tE2.a).toString()) != null) {
            string2 = string;
        } else {
            Episode episode = interfaceC1607800rpfLJJI.getEpisode();
            if (episode != null && (iMainEpisode = (IMainEpisode) episode.castToOrNull(IMainEpisode.class)) != null && (privilegeInfo = iMainEpisode.getPrivilegeInfo()) != null && (c2556109tE = privilegeInfo.get(5)) != null) {
                string2 = Long.valueOf(c2556109tE.a).toString();
            }
        }
        pairArr[2] = TuplesKt.to("entity_id", string2);
        return MapsKt__MapsKt.mapOf(pairArr);
    }

    @Override // com.bytedance.android.livesdk.interactivity.interactive.dialog.VSMsgBoardInputDialog, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
    }

    @JvmStatic
    public static final VSMsgBoardPortraitInputDialog newInstance(VSInputPanelAttrs attrs) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        VSMsgBoardPortraitInputDialog vSMsgBoardPortraitInputDialog = new VSMsgBoardPortraitInputDialog();
        vSMsgBoardPortraitInputDialog.setInputAttrs(attrs);
        return vSMsgBoardPortraitInputDialog;
    }

    @Override // com.bytedance.android.livesdk.interactivity.interactive.dialog.VSMsgBoardInputDialog
    public void findViewByIds(ViewGroup layout) {
        String bgColor;
        VSMsgBoardInputConfig msgBoardInputConfig;
        Intrinsics.checkNotNullParameter(layout, "layout");
        this.shadowSectionContainer = (VSInputPanelSectionContainer) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(layout, R.id.lx_);
        this.contentSectionContainer = (VSInputPanelSectionContainer) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(layout, R.id.lx4);
        this.controlSectionContainer = (VSInputPanelSectionContainer) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(layout, R.id.lx5);
        this.bottomSectionContainer = (VSInputPanelSectionContainer) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(layout, R.id.lx2);
        this.bottomTipSectionContainer = (VSInputPanelSectionContainer) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(layout, R.id.lx1);
        this.containerBody = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(layout, R.id.ey6);
        VSInputPanelAttrs inputAttrs = getInputAttrs();
        if (inputAttrs != null && (msgBoardInputConfig = inputAttrs.getMsgBoardInputConfig()) != null) {
            bgColor = msgBoardInputConfig.getBgColor();
        } else {
            bgColor = null;
        }
        int iLJIIJ = C1607570rpI.LJIIJ(-1, bgColor);
        View view = this.containerBody;
        if (view != null) {
            view.setBackgroundColor(iLJIIJ);
        }
    }

    @Override // com.bytedance.android.livesdk.interactivity.interactive.dialog.VSMsgBoardInputDialog
    public void initFramework(ViewGroup layout) {
        DataCenter widgetDataCenter;
        final C1607510rpC c1607510rpC;
        Intrinsics.checkNotNullParameter(layout, "layout");
        C1607490rpA c1607490rpA = new C1607490rpA();
        C1607600rpL c1607600rpL = new C1607600rpL();
        C1607480rp9 c1607480rp9 = new C1607480rp9();
        C1607770rpc c1607770rpc = new C1607770rpc(getContext());
        VsMsgBoardBottomTipSectionProvider vsMsgBoardBottomTipSectionProvider = new VsMsgBoardBottomTipSectionProvider(getContext());
        InterfaceC1607360rox interfaceC1607360rox = new InterfaceC1607360rox() { // from class: X.0rp4
            public final VSInputSectionType LIZ = VSInputSectionType.SHADOW;
            public AbstractC1607460rp7 LIZIZ;

            @Override // X.InterfaceC1607360rox
            public final void LIZ() {
            }

            @Override // X.InterfaceC1607360rox
            public final void LIZLLL() {
            }

            @Override // X.InterfaceC1607360rox
            public final void LJ() {
            }

            @Override // X.InterfaceC1607360rox
            public final VSInputSectionType LIZIZ() {
                return this.LIZ;
            }

            @Override // X.InterfaceC1607360rox
            public final AbstractC1607460rp7 LIZJ() {
                return this.LIZIZ;
            }

            @Override // X.InterfaceC1607360rox
            public final View LJIIIZ(AbstractC1607590rpK panelBridge) {
                KeyboardShadowView keyboardShadowView;
                Intrinsics.checkNotNullParameter(panelBridge, "panelBridge");
                FragmentActivity fragmentActivityLJIILIIL = panelBridge.LJIILIIL();
                if (fragmentActivityLJIILIIL == null) {
                    return null;
                }
                View viewInflate = LayoutInflater.from(fragmentActivityLJIILIIL).inflate(R.layout.__res_0x7f0d3c67, (ViewGroup) null);
                Intrinsics.checkNotNull(viewInflate);
                C1607440rp5 c1607440rp5 = new C1607440rp5(viewInflate, panelBridge);
                KeyboardShadowView keyboardShadowView2 = (KeyboardShadowView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1607440rp5.LIZ, R.id.ly4);
                c1607440rp5.LIZJ = keyboardShadowView2;
                if (keyboardShadowView2 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(keyboardShadowView2, new ACListenerS43S0100000_6(c1607440rp5, 272));
                }
                KeyboardShadowView keyboardShadowView3 = c1607440rp5.LIZJ;
                if (keyboardShadowView3 != null) {
                    keyboardShadowView3.e = false;
                    keyboardShadowView3.setIsAnchor(c1607440rp5.LIZIZ.LJIJI());
                }
                KeyboardShadowView keyboardShadowView4 = c1607440rp5.LIZJ;
                if (keyboardShadowView4 != null) {
                    c1607440rp5.LIZIZ.LJIJJ();
                    keyboardShadowView4.setIsPortrait(true);
                }
                FragmentActivity fragmentActivityLJIILIIL2 = c1607440rp5.LIZIZ.LJIILIIL();
                if (fragmentActivityLJIILIIL2 != null && (keyboardShadowView = c1607440rp5.LIZJ) != null) {
                    keyboardShadowView.setActivity(fragmentActivityLJIILIIL2);
                }
                LiveAccessibilityHelper.LIZIZ(c1607440rp5.LIZJ, C1621630sBy.LJJIII(R.string.__res_0x7f118dbe), true);
                this.LIZIZ = c1607440rp5;
                return viewInflate;
            }

            @Override // X.InterfaceC1607360rox
            public final void LJI(VSInputSectionType vSInputSectionType, View view) {
                C1607450rp6.LIZ(vSInputSectionType, view);
            }
        };
        HashSet hashSet = new HashSet();
        VSInputSectionType vSInputSectionType = VSInputSectionType.SHADOW;
        hashSet.add(vSInputSectionType);
        VSInputPanelSectionContainer vSInputPanelSectionContainer = this.shadowSectionContainer;
        if (vSInputPanelSectionContainer != null) {
            vSInputPanelSectionContainer.setSupportSections(hashSet);
        }
        HashSet hashSet2 = new HashSet();
        VSInputSectionType vSInputSectionType2 = VSInputSectionType.CONTENT;
        hashSet2.add(vSInputSectionType2);
        VSInputPanelSectionContainer vSInputPanelSectionContainer2 = this.contentSectionContainer;
        if (vSInputPanelSectionContainer2 != null) {
            vSInputPanelSectionContainer2.setSupportSections(hashSet2);
        }
        HashSet hashSet3 = new HashSet();
        VSInputSectionType vSInputSectionType3 = VSInputSectionType.CONTROL_PORTRAIT;
        hashSet3.add(vSInputSectionType3);
        VSInputPanelSectionContainer vSInputPanelSectionContainer3 = this.controlSectionContainer;
        if (vSInputPanelSectionContainer3 != null) {
            vSInputPanelSectionContainer3.setSupportSections(hashSet3);
        }
        HashSet hashSet4 = new HashSet();
        hashSet4.add(VSInputSectionType.EMOJI);
        hashSet4.add(VSInputSectionType.KEYBOARD);
        VSInputPanelAttrs inputAttrs = getInputAttrs();
        if (inputAttrs != null) {
            widgetDataCenter = inputAttrs.getWidgetDataCenter();
        } else {
            widgetDataCenter = null;
        }
        if (C1607570rpI.LIZLLL(widgetDataCenter)) {
            hashSet4.add(VSInputSectionType.PAID_LIVE_PACKAGE);
            hashSet4.add(VSInputSectionType.BOTTOM_TIP);
            VSInputPanelSectionContainer vSInputPanelSectionContainer4 = this.bottomTipSectionContainer;
            if (vSInputPanelSectionContainer4 != null) {
                vSInputPanelSectionContainer4.setSupportSections(hashSet4);
            }
        }
        VSInputPanelSectionContainer vSInputPanelSectionContainer5 = this.bottomSectionContainer;
        if (vSInputPanelSectionContainer5 != null) {
            vSInputPanelSectionContainer5.setSupportSections(hashSet4);
        }
        C1607510rpC c1607510rpC2 = c1607490rpA.LJ;
        Intrinsics.checkNotNull(c1607510rpC2, "null cannot be cast to non-null type com.bytedance.android.livesdk.interactivity.interactive.dialog.bridge.VSMsgBoardContentSectionBridge");
        C1607630rpO c1607630rpO = c1607600rpL.LIZJ;
        Intrinsics.checkNotNull(c1607630rpO, "null cannot be cast to non-null type com.bytedance.android.livesdk.interactivity.interactive.dialog.bridge.VSMsgBoardPortraitControlSectionBridge");
        final C1597460rYz c1597460rYz = c1607480rp9.LIZJ;
        Intrinsics.checkNotNull(c1597460rYz, "null cannot be cast to non-null type com.bytedance.android.livesdk.interactivity.interactive.dialog.bridge.VSMsgBoardEmojiSectionBridge");
        final C1607810rpg c1607810rpg = c1607770rpc.LJII;
        Intrinsics.checkNotNull(c1607810rpg, "null cannot be cast to non-null type com.bytedance.android.livesdk.interactivity.interactive.dialog.bridge.VSMsgBoardSkinSectionBridge");
        final VsMsgBoardBottomTipSectionProvider$sectionBridge$1 vsMsgBoardBottomTipSectionProvider$sectionBridge$1 = vsMsgBoardBottomTipSectionProvider.LJIIIIZZ;
        Intrinsics.checkNotNull(vsMsgBoardBottomTipSectionProvider$sectionBridge$1, "null cannot be cast to non-null type com.bytedance.android.livesdk.interactivity.interactive.dialog.bridge.VSMsgBoardTipSectionBridge");
        Observable observableLIZIZ = RxBus.LIZJ().LIZIZ(RefreshVSMessageBoardDataEvent.class);
        if (observableLIZIZ != null) {
            c1607510rpC = c1607510rpC2;
            c1607630rpO = c1607630rpO;
            Disposable disposableSubscribe = observableLIZIZ.subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS38S0500000_32(c1607810rpg, c1607510rpC2, this, vsMsgBoardBottomTipSectionProvider$sectionBridge$1, c1607630rpO, 1), 339));
            if (disposableSubscribe != null) {
                RxUtilKt.LIZIZ(disposableSubscribe, this.mCd);
            }
        } else {
            c1607510rpC = c1607510rpC2;
        }
        final C1607630rpO c1607630rpO2 = c1607630rpO;
        setInputPanelBridges(new AbstractC1607590rpK(c1597460rYz, c1607630rpO2, c1607810rpg, vsMsgBoardBottomTipSectionProvider$sectionBridge$1, this) { // from class: X.0rpJ
            public final /* synthetic */ InterfaceC1607680rpT LJII;
            public final /* synthetic */ InterfaceC1607700rpV LJIIIIZZ;
            public final /* synthetic */ InterfaceC1607690rpU LJIIIZ;
            public final /* synthetic */ VSMsgBoardPortraitInputDialog LJIIJ;

            @Override // X.AbstractC1607590rpK
            public final void LJIJJ() {
            }

            @Override // X.AbstractC1607590rpK
            public final void LJIIL() {
                this.LJIIJ.dismissInputDialog();
            }

            @Override // X.AbstractC1607590rpK
            public final FragmentActivity LJIILIIL() {
                return this.LJIIJ.getActivity();
            }

            @Override // X.AbstractC1607590rpK
            public final Context LJIILL() {
                return this.LJIIJ.getContext();
            }

            @Override // X.AbstractC1607590rpK
            public final DataCenter LJIILLIIL() {
                return this.LJIIJ.getInnerDataCenter();
            }

            @Override // X.AbstractC1607590rpK
            public final VSInputPanelAttrs LJIIZILJ() {
                return this.LJIIJ.getInputAttrs();
            }

            @Override // X.AbstractC1607590rpK
            public final void LJIL() {
                this.LJIIJ.sendComment();
            }

            @Override // X.AbstractC1607590rpK
            public final VSInputSectionType LJIILJJIL() {
                VSInputPanelSectionContainer vSInputPanelSectionContainer6 = this.LJIIJ.bottomSectionContainer;
                if (vSInputPanelSectionContainer6 != null) {
                    return vSInputPanelSectionContainer6.getCurrentSectionType();
                }
                return null;
            }

            @Override // X.AbstractC1607590rpK
            public final boolean LJIJI() {
                Boolean bool;
                DataCenter dataCenterLJIILLIIL = LJIILLIIL();
                if (dataCenterLJIILLIIL != null && (bool = (Boolean) dataCenterLJIILLIIL.get("data_is_anchor", (String) Boolean.FALSE)) != null) {
                    return bool.booleanValue();
                }
                return false;
            }

            @Override // X.AbstractC1607590rpK
            public final void LJJI() {
                VSInputPanelSectionContainer vSInputPanelSectionContainer6 = this.LJIIJ.bottomSectionContainer;
                if (vSInputPanelSectionContainer6 != null) {
                    VSInputPanelSectionContainer.LIZLLL(vSInputPanelSectionContainer6, VSInputSectionType.EMOJI, null, 6);
                }
                InterfaceC1607690rpU interfaceC1607690rpU = this.LJIIIZ;
                if (interfaceC1607690rpU != null) {
                    interfaceC1607690rpU.LJII(VSInputSectionType.EMOJI);
                }
            }

            @Override // X.AbstractC1607590rpK
            public final void LJJIFFI() {
                LJIIJ();
                VSInputPanelSectionContainer vSInputPanelSectionContainer6 = this.LJIIJ.bottomSectionContainer;
                if (vSInputPanelSectionContainer6 != null) {
                    VSInputPanelSectionContainer.LIZLLL(vSInputPanelSectionContainer6, VSInputSectionType.KEYBOARD, null, 6);
                }
                InterfaceC1607690rpU interfaceC1607690rpU = this.LJIIIZ;
                if (interfaceC1607690rpU != null) {
                    interfaceC1607690rpU.LJII(VSInputSectionType.KEYBOARD);
                }
            }

            @Override // X.AbstractC1607590rpK
            public final void LJJII() {
                VSInputPanelSectionContainer vSInputPanelSectionContainer6 = this.LJIIJ.bottomSectionContainer;
                if (vSInputPanelSectionContainer6 != null) {
                    VSInputPanelSectionContainer.LIZLLL(vSInputPanelSectionContainer6, VSInputSectionType.PAID_LIVE_PACKAGE, null, 6);
                }
                InterfaceC1607690rpU interfaceC1607690rpU = this.LJIIIZ;
                if (interfaceC1607690rpU != null) {
                    interfaceC1607690rpU.LJII(VSInputSectionType.PAID_LIVE_PACKAGE);
                }
            }

            @Override // X.AbstractC1607590rpK
            public final int LJIJ() {
                VSInputPanelSectionContainer vSInputPanelSectionContainer6 = this.LJIIJ.bottomSectionContainer;
                if (vSInputPanelSectionContainer6 != null && vSInputPanelSectionContainer6.getKeyboardHeight() == 0) {
                    PluginProperty<VideoResolutionItem> pluginProperty = AnonymousClass0731.LIZ;
                    Integer numLIZ = AnonymousClass0731.LJIJJ.LIZ();
                    Intrinsics.checkNotNull(numLIZ);
                    return numLIZ.intValue();
                }
                VSInputPanelSectionContainer vSInputPanelSectionContainer7 = this.LJIIJ.bottomSectionContainer;
                if (vSInputPanelSectionContainer7 == null) {
                    return 0;
                }
                return vSInputPanelSectionContainer7.getKeyboardHeight();
            }

            @Override // X.AbstractC1607590rpK
            public final void LJJ(C1607420rp3 listener) {
                Intrinsics.checkNotNullParameter(listener, "listener");
                VSInputPanelSectionContainer vSInputPanelSectionContainer6 = this.LJIIJ.bottomSectionContainer;
                if (vSInputPanelSectionContainer6 != null) {
                    vSInputPanelSectionContainer6.j.add(listener);
                }
            }

            @Override // X.AbstractC1607590rpK
            public final void LJJIII(String str) {
                DataCenter widgetDataCenter2;
                VSMsgBoardPortraitInputDialog vSMsgBoardPortraitInputDialog = this.LJIIJ;
                SkinSelection skinSelection = vSMsgBoardPortraitInputDialog.skinSelection;
                if (skinSelection != null) {
                    VSInputPanelAttrs inputAttrs2 = vSMsgBoardPortraitInputDialog.getInputAttrs();
                    if (inputAttrs2 != null) {
                        widgetDataCenter2 = inputAttrs2.getWidgetDataCenter();
                    } else {
                        widgetDataCenter2 = null;
                    }
                    skinSelection.LIZLLL = SkinSelection.DressType.BADGE;
                    skinSelection.LIZIZ = str;
                    skinSelection.LIZIZ(widgetDataCenter2);
                }
                InterfaceC1607660rpR interfaceC1607660rpR = this.LJI;
                if (interfaceC1607660rpR != null) {
                    interfaceC1607660rpR.LJFF(this.LJIIJ.skinSelection);
                }
                InterfaceC1607690rpU interfaceC1607690rpU = this.LJIIIZ;
                if (interfaceC1607690rpU != null) {
                    interfaceC1607690rpU.LJIIIZ(this.LJIIJ.skinSelection);
                }
                InterfaceC1607680rpT interfaceC1607680rpT = this.LJII;
                if (interfaceC1607680rpT != null) {
                    interfaceC1607680rpT.LJIIIIZZ(this.LJIIJ.skinSelection);
                }
            }

            @Override // X.AbstractC1607590rpK
            public final void LJJIIJ(String str) {
                DataCenter widgetDataCenter2;
                VSMsgBoardPortraitInputDialog vSMsgBoardPortraitInputDialog = this.LJIIJ;
                SkinSelection skinSelection = vSMsgBoardPortraitInputDialog.skinSelection;
                if (skinSelection != null) {
                    VSInputPanelAttrs inputAttrs2 = vSMsgBoardPortraitInputDialog.getInputAttrs();
                    if (inputAttrs2 != null) {
                        widgetDataCenter2 = inputAttrs2.getWidgetDataCenter();
                    } else {
                        widgetDataCenter2 = null;
                    }
                    skinSelection.LIZLLL = SkinSelection.DressType.SKIN;
                    skinSelection.LIZ = str;
                    skinSelection.LIZIZ(widgetDataCenter2);
                }
                InterfaceC1607660rpR interfaceC1607660rpR = this.LJI;
                if (interfaceC1607660rpR != null) {
                    interfaceC1607660rpR.LJFF(this.LJIIJ.skinSelection);
                }
                InterfaceC1607690rpU interfaceC1607690rpU = this.LJIIIZ;
                if (interfaceC1607690rpU != null) {
                    interfaceC1607690rpU.LJIIIZ(this.LJIIJ.skinSelection);
                }
                InterfaceC1607680rpT interfaceC1607680rpT = this.LJII;
                if (interfaceC1607680rpT != null) {
                    interfaceC1607680rpT.LJIIIIZZ(this.LJIIJ.skinSelection);
                }
            }

            @Override // X.AbstractC1607590rpK
            public final void LJIJJLI(boolean z) {
                DataCenter widgetDataCenter2;
                List<VSMsgBoardDress> listLIZ;
                List<VSMsgBoardDress> listLIZJ;
                if (z) {
                    VSInputPanelAttrs inputAttrs2 = this.LJIIJ.getInputAttrs();
                    SkinSelection.DressType dressType = null;
                    if (inputAttrs2 != null) {
                        widgetDataCenter2 = inputAttrs2.getWidgetDataCenter();
                    } else {
                        widgetDataCenter2 = null;
                    }
                    C1607840rpj c1607840rpjLJIIIIZZ = C1607570rpI.LJIIIIZZ(widgetDataCenter2);
                    if (c1607840rpjLJIIIIZZ != null) {
                        listLIZ = c1607840rpjLJIIIIZZ.LIZ();
                    } else {
                        listLIZ = null;
                    }
                    if (!CollectionUtils.isEmpty(listLIZ)) {
                        if (c1607840rpjLJIIIIZZ != null) {
                            listLIZJ = c1607840rpjLJIIIIZZ.LIZJ();
                        } else {
                            listLIZJ = null;
                        }
                        if (!CollectionUtils.isEmpty(listLIZJ)) {
                            SkinSelection skinSelection = this.LJIIJ.skinSelection;
                            if (skinSelection != null) {
                                dressType = skinSelection.LIZLLL;
                            }
                            if (dressType == SkinSelection.DressType.BADGE) {
                                InterfaceC1607700rpV interfaceC1607700rpV = this.LJIIIIZZ;
                                if (interfaceC1607700rpV != null) {
                                    interfaceC1607700rpV.LJJIJLIJ(z);
                                    return;
                                }
                                return;
                            }
                            InterfaceC1607700rpV interfaceC1607700rpV2 = this.LJIIIIZZ;
                            if (interfaceC1607700rpV2 == null) {
                                return;
                            }
                            interfaceC1607700rpV2.LJJIIJZLJL(z);
                            return;
                        }
                    }
                }
                InterfaceC1607700rpV interfaceC1607700rpV3 = this.LJIIIIZZ;
                if (interfaceC1607700rpV3 == null) {
                    return;
                }
                interfaceC1607700rpV3.LJJIIJZLJL(z);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(this.LJI, c1597460rYz, c1607630rpO2, c1607810rpg, vsMsgBoardBottomTipSectionProvider$sectionBridge$1);
                this.LJII = c1607630rpO2;
                this.LJIIIIZZ = c1607810rpg;
                this.LJIIIZ = vsMsgBoardBottomTipSectionProvider$sectionBridge$1;
                this.LJIIJ = this;
            }
        });
        AbstractC1607590rpK inputPanelBridges = getInputPanelBridges();
        if (inputPanelBridges == null) {
            return;
        }
        VSInputPanelSectionContainer vSInputPanelSectionContainer6 = this.contentSectionContainer;
        if (vSInputPanelSectionContainer6 != null) {
            vSInputPanelSectionContainer6.LIZ(inputPanelBridges, c1607490rpA);
        }
        VSInputPanelSectionContainer vSInputPanelSectionContainer7 = this.contentSectionContainer;
        if (vSInputPanelSectionContainer7 != null) {
            VSInputPanelSectionContainer.LIZLLL(vSInputPanelSectionContainer7, vSInputSectionType2, null, 6);
        }
        VSInputPanelSectionContainer vSInputPanelSectionContainer8 = this.controlSectionContainer;
        if (vSInputPanelSectionContainer8 != null) {
            vSInputPanelSectionContainer8.LIZ(inputPanelBridges, c1607600rpL);
        }
        VSInputPanelSectionContainer vSInputPanelSectionContainer9 = this.controlSectionContainer;
        if (vSInputPanelSectionContainer9 != null) {
            VSInputPanelSectionContainer.LIZLLL(vSInputPanelSectionContainer9, vSInputSectionType3, null, 6);
        }
        VSInputPanelSectionContainer vSInputPanelSectionContainer10 = this.bottomSectionContainer;
        if (vSInputPanelSectionContainer10 != null) {
            vSInputPanelSectionContainer10.LIZ(inputPanelBridges, c1607480rp9);
        }
        VSInputPanelSectionContainer vSInputPanelSectionContainer11 = this.bottomSectionContainer;
        if (vSInputPanelSectionContainer11 != null) {
            vSInputPanelSectionContainer11.LIZ(inputPanelBridges, c1607770rpc);
        }
        VSInputPanelSectionContainer vSInputPanelSectionContainer12 = this.bottomTipSectionContainer;
        if (vSInputPanelSectionContainer12 != null) {
            vSInputPanelSectionContainer12.LIZ(inputPanelBridges, vsMsgBoardBottomTipSectionProvider);
        }
        VSInputPanelSectionContainer vSInputPanelSectionContainer13 = this.bottomSectionContainer;
        if (vSInputPanelSectionContainer13 != null) {
            vSInputPanelSectionContainer13.j.add(new InterfaceC1607370roy() { // from class: X.0rp2
                @Override // X.InterfaceC1607370roy
                public final void LIZ(VSInputSectionType previousType, VSInputSectionType currentSectionType) {
                    boolean z;
                    Intrinsics.checkNotNullParameter(previousType, "previousType");
                    Intrinsics.checkNotNullParameter(currentSectionType, "currentSectionType");
                    if (currentSectionType == VSInputSectionType.NONE) {
                        this.LIZ.dismissInputDialog();
                    }
                    VSMsgBoardPortraitInputDialog vSMsgBoardPortraitInputDialog = this.LIZ;
                    if (currentSectionType == VSInputSectionType.KEYBOARD) {
                        z = true;
                    } else {
                        z = false;
                    }
                    vSMsgBoardPortraitInputDialog.setMKeyboardShown(z);
                    this.LIZ.sendLiveInputEvent();
                }
            });
        }
        VSInputPanelSectionContainer vSInputPanelSectionContainer14 = this.shadowSectionContainer;
        if (vSInputPanelSectionContainer14 != null) {
            vSInputPanelSectionContainer14.LIZ(inputPanelBridges, interfaceC1607360rox);
        }
        VSInputPanelSectionContainer vSInputPanelSectionContainer15 = this.shadowSectionContainer;
        if (vSInputPanelSectionContainer15 != null) {
            VSInputPanelSectionContainer.LIZLLL(vSInputPanelSectionContainer15, vSInputSectionType, null, 6);
        }
    }
}
