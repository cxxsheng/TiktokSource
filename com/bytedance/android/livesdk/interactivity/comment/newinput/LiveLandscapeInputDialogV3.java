package com.bytedance.android.livesdk.interactivity.comment.newinput;

import X.AbstractC1582200rAN;
import X.C1478810oTc;
import X.C1483580obJ;
import X.C1575360qzL;
import X.C1575450qzU;
import X.C1576120r0Z;
import X.C1578250r40;
import X.C1581520r9H;
import X.C1581820r9l;
import X.C1581960r9z;
import X.C1582040rA7;
import X.C1582360rAd;
import X.C1582550rAw;
import X.C1582750rBG;
import X.C1582760rBH;
import X.C1582850rBQ;
import X.C1583200rBz;
import X.C1584180rDZ;
import X.C1621630sBy;
import X.C289910BHu;
import X.InterfaceC1575530qzc;
import X.InterfaceC1582660rB7;
import X.InterfaceC1584170rDY;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.common.keyboard.LiveKeyBoardObservable;
import com.bytedance.android.live.common.keyboard.MeasureLinearLayout;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.profit.privilege.model.danmu.ITabItem;
import com.bytedance.android.livesdk.interactivity.api.comment.event.DefaultLandingPanel;
import com.bytedance.android.livesdk.interactivity.api.comment.plugin.CommentFlowContext;
import com.bytedance.android.livesdk.interactivity.api.monitorV2.business.InputValueNode;
import com.bytedance.android.livesdk.interactivity.api.quickcomment.IQuickCommentShowWord;
import com.bytedance.android.livesdk.interactivity.comment.newinput.LiveLandscapeInputDialogV3;
import com.bytedance.android.livesdk.interactivity.comment.newinput.framework.InputPanelSectionContainer;
import com.bytedance.android.livesdk.interactivity.comment.newinput.framework.InputSectionType;
import com.bytedance.android.livesdk.interactivity.comment.newinput.framework.LiveInputDialogV3;
import com.bytedance.android.livesdk.interactivity.comment.newinput.provider.ContentSectionProvider;
import com.bytedance.android.livesdk.interactivity.comment.newinput.provider.DanmakuSectionProvider;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import java.util.HashSet;
import java.util.LinkedList;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes27.dex */
public final class LiveLandscapeInputDialogV3 extends LiveInputDialogV3 {
    public static final C1582360rAd Companion = new Object() { // from class: X.0rAd
    };
    public static final int textEmojiSizeInPx = C1621630sBy.LIZJ(15.0f);
    public InputPanelSectionContainer bottomSectionContainer;
    public InputPanelSectionContainer contentSectionContainer;
    public InputPanelSectionContainer controlSectionContainer;
    public final boolean keyboardOptEnable = getKeyboardOptConfig().LIZJ();
    public InputPanelSectionContainer quickCommentSectionContainer;
    public InputPanelSectionContainer shadowSectionContainer;

    @Override // com.bytedance.android.livesdk.interactivity.comment.newinput.framework.LiveInputDialogV3
    public int getLayoutId() {
        return R.layout.__res_0x7f0d3bba;
    }

    @Override // com.bytedance.android.livesdk.interactivity.comment.newinput.framework.LiveInputDialogV3
    public void sendLiveInputEvent() {
        InputSectionType currentSectionType;
        boolean z;
        View currentSectionView;
        int keyboardHeight;
        ViewGroup.LayoutParams layoutParams;
        InputPanelSectionContainer inputPanelSectionContainer = this.bottomSectionContainer;
        InputSectionType currentSectionType2 = null;
        if (inputPanelSectionContainer != null) {
            currentSectionType = inputPanelSectionContainer.getCurrentSectionType();
        } else {
            currentSectionType = null;
        }
        int height = 0;
        if (currentSectionType != InputSectionType.NONE) {
            z = true;
        } else {
            z = false;
        }
        InputPanelSectionContainer inputPanelSectionContainer2 = this.bottomSectionContainer;
        if (inputPanelSectionContainer2 != null) {
            currentSectionView = inputPanelSectionContainer2.getCurrentSectionView();
        } else {
            currentSectionView = null;
        }
        InputPanelSectionContainer inputPanelSectionContainer3 = this.bottomSectionContainer;
        if (inputPanelSectionContainer3 != null) {
            keyboardHeight = inputPanelSectionContainer3.getKeyboardHeight();
        } else {
            keyboardHeight = 0;
        }
        InputPanelSectionContainer inputPanelSectionContainer4 = this.bottomSectionContainer;
        if (inputPanelSectionContainer4 != null) {
            currentSectionType2 = inputPanelSectionContainer4.getCurrentSectionType();
        }
        if (currentSectionType2 == InputSectionType.KEYBOARD) {
            InputPanelSectionContainer inputPanelSectionContainer5 = this.bottomSectionContainer;
            if (inputPanelSectionContainer5 != null && (height = inputPanelSectionContainer5.getKeyboardHeight()) != 0) {
                PluginProperty<Integer> pluginProperty = InterfaceC1584170rDY.LJIIL;
                Integer numValueOf = Integer.valueOf(height);
                pluginProperty.getClass();
                C289910BHu.LJ(pluginProperty, numValueOf);
            }
        } else {
            InputPanelSectionContainer inputPanelSectionContainer6 = this.bottomSectionContainer;
            if (inputPanelSectionContainer6 != null && inputPanelSectionContainer6.getHeight() > 0) {
                InputPanelSectionContainer inputPanelSectionContainer7 = this.bottomSectionContainer;
                if (inputPanelSectionContainer7 != null) {
                    height = inputPanelSectionContainer7.getHeight();
                }
            } else {
                if (currentSectionView != null && (layoutParams = currentSectionView.getLayoutParams()) != null) {
                    keyboardHeight = layoutParams.height;
                }
                RxBus.LIZJ().LIZ(new C1483580obJ(keyboardHeight, z));
            }
        }
        keyboardHeight = height;
        RxBus.LIZJ().LIZ(new C1483580obJ(keyboardHeight, z));
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x0082  */
    @Override // androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onResume() throws java.lang.NoSuchMethodException, java.lang.SecurityException {
        /*
            r10 = this;
            super.onResume()
            com.bytedance.android.livesdk.interactivity.comment.newinput.framework.InputPanelSectionContainer r1 = r10.bottomSectionContainer
            if (r1 == 0) goto L16
            com.bytedance.android.live.common.keyboard.MeasureLinearLayout r0 = r10.getRootView()
            if (r0 == 0) goto L16
            com.bytedance.android.live.common.keyboard.KeyBoardObservable r0 = r0.getKeyBoardObservable()
            if (r0 == 0) goto L16
            r0.register(r1)
        L16:
            boolean r0 = r10.getMRestoreKeyboardWhenResume()
            r5 = 1
            r6 = 0
            if (r0 == 0) goto L82
            com.bytedance.android.livesdk.interactivity.comment.newinput.framework.InputPanelSectionContainer r0 = r10.bottomSectionContainer
            if (r0 == 0) goto L80
            com.bytedance.android.livesdk.interactivity.comment.newinput.framework.InputSectionType r1 = r0.getCurrentSectionType()
        L26:
            com.bytedance.android.livesdk.interactivity.comment.newinput.framework.InputSectionType r0 = com.bytedance.android.livesdk.interactivity.comment.newinput.framework.InputSectionType.KEYBOARD
            if (r1 == r0) goto L82
            r10.setMRestoreKeyboardWhenResume(r6)
            r1 = 200(0xc8, double:9.9E-322)
            r0 = 5
            r10.tryRestoreSoftKeyboard(r1, r5, r0)
        L33:
            X.0rAN r0 = r10.getInputPanelBridges()
            r8 = 0
            if (r0 == 0) goto L6f
            X.0qzU r0 = r0.LJJJI()
            if (r0 == 0) goto L6f
            X.0qzL r0 = r0.LJI
            if (r0 == 0) goto L6f
            java.lang.Long r0 = r0.LJIIJJI
            if (r0 == 0) goto L6f
            long r3 = r0.longValue()
            int r0 = (r3 > r8 ? 1 : (r3 == r8 ? 0 : -1))
            if (r0 <= 0) goto L6f
            X.0rAN r0 = r10.getInputPanelBridges()
            if (r0 == 0) goto L6f
            X.0qzU r0 = r0.LJJJI()
            if (r0 == 0) goto L6f
            X.0qzL r0 = r0.LJI
            if (r0 == 0) goto L6f
            boolean r0 = r0.LJIIZILJ
            if (r0 != r5) goto L6f
            long r1 = java.lang.System.currentTimeMillis()
            long r1 = r1 - r3
            com.bytedance.android.livesdk.interactivity.api.monitorV2.business.PSRoomIndicatorNode r0 = com.bytedance.android.livesdk.interactivity.api.monitorV2.business.PSRoomIndicatorNode.LandscapeCommentPanelShowDelay
            X.C1591370rPA.LIZIZ(r0, r1)
        L6f:
            X.0qzU r0 = r10.getInputAttrs()
            if (r0 == 0) goto Lca
            X.0qzL r7 = r0.LJI
            if (r7 == 0) goto Lca
            long r1 = r7.LJIJI
            int r0 = (r1 > r8 ? 1 : (r1 == r8 ? 0 : -1))
            if (r0 > 0) goto L9d
            return
        L80:
            r1 = 0
            goto L26
        L82:
            X.0rAN r0 = r10.getInputPanelBridges()
            if (r0 == 0) goto L33
            android.widget.EditText r1 = r0.LJIIIZ
            if (r1 == 0) goto L33
            X.04r3 r0 = new X.04r3
            r0.<init>()
            t.TimonTransmit.android_view_View_post(r1, r0)
            X.0rAW r0 = new X.0rAW
            r0.<init>()
            r1.setOnFocusChangeListener(r0)
            goto L33
        L9d:
            long r3 = java.lang.System.currentTimeMillis()
            long r0 = r7.LJIJI
            long r3 = r3 - r0
            r0 = 2
            kotlin.Pair[] r2 = new kotlin.Pair[r0]
            java.lang.String r1 = "delay_time"
            java.lang.String r0 = java.lang.String.valueOf(r3)
            kotlin.Pair r0 = kotlin.TuplesKt.to(r1, r0)
            r2[r6] = r0
            com.bytedance.android.livesdk.interactivity.api.comment.event.OpenInputSource r0 = r7.LJIJ
            java.lang.String r1 = r0.getSource()
            java.lang.String r0 = "operate_source"
            kotlin.Pair r0 = kotlin.TuplesKt.to(r0, r1)
            r2[r5] = r0
            java.util.Map r1 = kotlin.collections.MapsKt.mapOf(r2)
            com.bytedance.android.livesdk.interactivity.service.monitor.EventName r0 = com.bytedance.android.livesdk.interactivity.service.monitor.EventName.CommentPanelShowDelay
            X.C1591820rPt.LIZLLL(r0, r1)
        Lca:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.interactivity.comment.newinput.LiveLandscapeInputDialogV3.onResume():void");
    }

    @Override // com.bytedance.android.livesdk.interactivity.comment.newinput.framework.LiveInputDialogV3
    public void findViewByIds(ViewGroup layout) {
        MeasureLinearLayout rootView;
        Intrinsics.checkNotNullParameter(layout, "layout");
        if (this.keyboardOptEnable && (rootView = getRootView()) != null) {
            rootView.setKeyBoardObservable(new LiveKeyBoardObservable(getKeyboardCheckDuration(), rootView, getEnableTargetCheck(), C1578250r40.LIZ.LJI));
        }
        this.shadowSectionContainer = (InputPanelSectionContainer) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(layout, R.id.lx_);
        this.controlSectionContainer = (InputPanelSectionContainer) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(layout, R.id.lx6);
        this.contentSectionContainer = (InputPanelSectionContainer) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(layout, R.id.lx4);
        this.bottomSectionContainer = (InputPanelSectionContainer) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(layout, R.id.lx2);
        this.quickCommentSectionContainer = (InputPanelSectionContainer) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(layout, R.id.lx8);
        InputPanelSectionContainer inputPanelSectionContainer = this.shadowSectionContainer;
        if (inputPanelSectionContainer != null) {
            getContainerList().add(inputPanelSectionContainer);
        }
        InputPanelSectionContainer inputPanelSectionContainer2 = this.controlSectionContainer;
        if (inputPanelSectionContainer2 != null) {
            getContainerList().add(inputPanelSectionContainer2);
        }
        InputPanelSectionContainer inputPanelSectionContainer3 = this.contentSectionContainer;
        if (inputPanelSectionContainer3 != null) {
            getContainerList().add(inputPanelSectionContainer3);
        }
        InputPanelSectionContainer inputPanelSectionContainer4 = this.bottomSectionContainer;
        if (inputPanelSectionContainer4 != null) {
            getContainerList().add(inputPanelSectionContainer4);
        }
        InputPanelSectionContainer inputPanelSectionContainer5 = this.quickCommentSectionContainer;
        if (inputPanelSectionContainer5 != null) {
            getContainerList().add(inputPanelSectionContainer5);
        }
    }

    @Override // com.bytedance.android.livesdk.interactivity.comment.newinput.framework.LiveInputDialogV3
    public void initFramework(ViewGroup layout) {
        C1575360qzL c1575360qzL;
        String str;
        C1575360qzL c1575360qzL2;
        LinkedList<IQuickCommentShowWord> linkedList;
        InputPanelSectionContainer inputPanelSectionContainer;
        InputPanelSectionContainer inputPanelSectionContainer2;
        InputPanelSectionContainer inputPanelSectionContainer3;
        Intrinsics.checkNotNullParameter(layout, "layout");
        C1582760rBH c1582760rBH = new C1582760rBH();
        ContentSectionProvider contentSectionProvider = new ContentSectionProvider();
        C1581520r9H c1581520r9H = new C1581520r9H();
        DanmakuSectionProvider danmakuSectionProvider = new DanmakuSectionProvider();
        C1583200rBz c1583200rBz = new C1583200rBz();
        C1584180rDZ c1584180rDZ = new C1584180rDZ();
        C1581820r9l c1581820r9l = new C1581820r9l();
        HashSet hashSet = new HashSet();
        InputSectionType inputSectionType = InputSectionType.SHADOW;
        hashSet.add(inputSectionType);
        InputPanelSectionContainer inputPanelSectionContainer4 = this.shadowSectionContainer;
        if (inputPanelSectionContainer4 != null) {
            inputPanelSectionContainer4.setSupportSections(hashSet);
        }
        HashSet hashSet2 = new HashSet();
        InputSectionType inputSectionType2 = InputSectionType.CONTENT;
        hashSet2.add(inputSectionType2);
        InputPanelSectionContainer inputPanelSectionContainer5 = this.contentSectionContainer;
        if (inputPanelSectionContainer5 != null) {
            inputPanelSectionContainer5.setSupportSections(hashSet2);
        }
        HashSet hashSet3 = new HashSet();
        InputSectionType inputSectionType3 = InputSectionType.CONTROL_LANDSCAPE;
        hashSet3.add(inputSectionType3);
        InputPanelSectionContainer inputPanelSectionContainer6 = this.controlSectionContainer;
        if (inputPanelSectionContainer6 != null) {
            inputPanelSectionContainer6.setSupportSections(hashSet3);
        }
        InputPanelSectionContainer inputPanelSectionContainer7 = this.quickCommentSectionContainer;
        if (inputPanelSectionContainer7 != null) {
            HashSet hashSet4 = new HashSet();
            hashSet4.add(InputSectionType.QUICK_COMMENT);
            inputPanelSectionContainer7.setSupportSections(hashSet4);
        }
        HashSet hashSet5 = new HashSet();
        hashSet5.add(InputSectionType.EMOJI);
        InputSectionType inputSectionType4 = InputSectionType.KEYBOARD;
        hashSet5.add(inputSectionType4);
        hashSet5.add(InputSectionType.DANMAKU);
        hashSet5.add(InputSectionType.AUDIO2TEXT);
        InputPanelSectionContainer inputPanelSectionContainer8 = this.bottomSectionContainer;
        if (inputPanelSectionContainer8 != null) {
            inputPanelSectionContainer8.setSupportSections(hashSet5);
        }
        final C1582850rBQ c1582850rBQ = c1582760rBH.LIZLLL;
        Intrinsics.checkNotNull(c1582850rBQ, "null cannot be cast to non-null type com.bytedance.android.livesdk.interactivity.comment.newinput.bridge.LandscapeControlSectionBridge");
        final C1582750rBG c1582750rBG = c1581520r9H.LIZJ;
        Intrinsics.checkNotNull(c1582750rBG, "null cannot be cast to non-null type com.bytedance.android.livesdk.interactivity.comment.newinput.bridge.EmojiSectionBridge");
        final C1582040rA7 c1582040rA7 = danmakuSectionProvider.LJII;
        Intrinsics.checkNotNull(c1582040rA7, "null cannot be cast to non-null type com.bytedance.android.livesdk.interactivity.comment.newinput.bridge.DanmakuSectionBridge");
        final C1582550rAw c1582550rAw = c1584180rDZ.LIZLLL;
        Intrinsics.checkNotNull(c1582550rAw, "null cannot be cast to non-null type com.bytedance.android.livesdk.interactivity.comment.newinput.bridge.AudioSectionBridge");
        final C1581960r9z c1581960r9z = contentSectionProvider.LJFF;
        Intrinsics.checkNotNull(c1581960r9z, "null cannot be cast to non-null type com.bytedance.android.livesdk.interactivity.comment.newinput.bridge.ContentSectionBridge");
        setInputPanelBridges(new AbstractC1582200rAN(c1581960r9z, c1582850rBQ, c1582750rBG, c1582040rA7, c1582550rAw, this) { // from class: X.0rAM
            public int LJIILJJIL;
            public final /* synthetic */ InterfaceC1582240rAR LJIILL;
            public final /* synthetic */ LiveLandscapeInputDialogV3 LJIILLIIL;

            @Override // X.AbstractC1582200rAN
            public final void LJJII() {
            }

            @Override // X.AbstractC1582200rAN
            public final void LJJIIJZLJL() {
            }

            @Override // X.AbstractC1582200rAN
            public final boolean LJJLI() {
                return false;
            }

            @Override // X.AbstractC1582200rAN
            public final void LJJLL() {
            }

            @Override // X.AbstractC1582200rAN
            public final void LJJZZI() {
            }

            @Override // X.AbstractC1582200rAN
            public final void LJL() {
            }

            @Override // X.AbstractC1582200rAN
            public final Fragment LJJIZ() {
                return this.LJIILLIIL;
            }

            @Override // X.AbstractC1582200rAN
            public final int LJJJJ() {
                return this.LJIILJJIL;
            }

            @Override // X.AbstractC1582200rAN
            public final void LJJIII() {
                this.LJIILLIIL.dismissInputDialog();
            }

            @Override // X.AbstractC1582200rAN
            public final void LJJIIJ() {
                this.LJIILLIIL.dismissInputDialogWith(1);
            }

            @Override // X.AbstractC1582200rAN
            public final FragmentActivity LJJIJIIJIL() {
                return this.LJIILLIIL.getActivity();
            }

            @Override // X.AbstractC1582200rAN
            public final Context LJJIJL() {
                return this.LJIILLIIL.getContext();
            }

            @Override // X.AbstractC1582200rAN
            public final DataCenter LJJIJLIJ() {
                return this.LJIILLIIL.getInnerDataCenter();
            }

            @Override // X.AbstractC1582200rAN
            public final CommentFlowContext LJJIL() {
                return this.LJIILLIIL.getCommentFlowContext();
            }

            @Override // X.AbstractC1582200rAN
            public final InterfaceC1575990r0M LJJJ() {
                return this.LJIILLIIL.getInnerInputListener();
            }

            @Override // X.AbstractC1582200rAN
            public final C1575450qzU LJJJI() {
                return this.LJIILLIIL.getInputAttrs();
            }

            @Override // X.AbstractC1582200rAN
            public final MeasureLinearLayout LJJJJJ() {
                return this.LJIILLIIL.getRootView();
            }

            @Override // X.AbstractC1582200rAN
            public final void LJJLIIIJLJLI() {
                this.LJIILLIIL.sendLiveInputEvent();
            }

            @Override // X.AbstractC1582200rAN
            public final InputSectionType LJJIJIL() {
                InputPanelSectionContainer inputPanelSectionContainer9 = this.LJIILLIIL.bottomSectionContainer;
                if (inputPanelSectionContainer9 != null) {
                    return inputPanelSectionContainer9.getCurrentSectionType();
                }
                return null;
            }

            @Override // X.AbstractC1582200rAN
            public final void LJJLIIJ() {
                InputPanelSectionContainer inputPanelSectionContainer9 = this.LJIILLIIL.bottomSectionContainer;
                if (inputPanelSectionContainer9 != null) {
                    InputPanelSectionContainer.LJ(inputPanelSectionContainer9, InputSectionType.AUDIO2TEXT, null, false, 6);
                }
            }

            @Override // X.AbstractC1582200rAN
            public final void LJJZZIII() {
                InputPanelSectionContainer inputPanelSectionContainer9 = this.LJIILLIIL.bottomSectionContainer;
                if (inputPanelSectionContainer9 != null) {
                    InputPanelSectionContainer.LJ(inputPanelSectionContainer9, InputSectionType.KEYBOARD, null, false, 6);
                }
            }

            @Override // X.AbstractC1582200rAN
            public final IBaseUser LJJJJJL() {
                DataCenter dataCenterLJJIJLIJ = LJJIJLIJ();
                if (dataCenterLJJIJLIJ != null) {
                    return (IBaseUser) dataCenterLJJIJLIJ.get("data_user_in_room");
                }
                return null;
            }

            @Override // X.AbstractC1582200rAN
            public final boolean LJJJLZIJ() {
                Boolean bool;
                DataCenter dataCenterLJJIJLIJ = LJJIJLIJ();
                if (dataCenterLJJIJLIJ != null && (bool = (Boolean) dataCenterLJJIJLIJ.get("data_is_anchor", (String) Boolean.FALSE)) != null) {
                    return bool.booleanValue();
                }
                return false;
            }

            @Override // X.AbstractC1582200rAN
            public final boolean LJJJZ() {
                C1575360qzL c1575360qzL3;
                C1575450qzU inputAttrs = this.LJIILLIIL.getInputAttrs();
                if (inputAttrs == null || (c1575360qzL3 = inputAttrs.LJI) == null || !c1575360qzL3.LIZIZ) {
                    return false;
                }
                return true;
            }

            @Override // X.AbstractC1582200rAN
            public final boolean LJJL() {
                InterfaceC1162204Zt<Boolean> interfaceC1162204ZtCZ0;
                InterfaceC1635730sYi interfaceC1635730sYiLJIIIIZZ = C1635900sYz.LJIIIIZZ();
                if (interfaceC1635730sYiLJIIIIZZ == null || (interfaceC1162204ZtCZ0 = interfaceC1635730sYiLJIIIIZZ.CZ0()) == null || !interfaceC1162204ZtCZ0.getValue().booleanValue()) {
                    return false;
                }
                return true;
            }

            @Override // X.AbstractC1582200rAN
            public final void LJJLIIIJILLIZJL() throws JSONException {
                C1575360qzL c1575360qzL3;
                C1575450qzU c1575450qzULJJJI = LJJJI();
                if (c1575450qzULJJJI != null && (c1575360qzL3 = c1575450qzULJJJI.LJI) != null && c1575360qzL3.LJIIZILJ) {
                    C1591070rOg.LIZIZ(InputValueNode.ClickSend);
                }
                C1591070rOg.LIZIZ(InputValueNode.LandscapeClickSendCount);
                this.LJIILLIIL.sendComment();
            }

            @Override // X.AbstractC1582200rAN
            public final void LJJLJ() {
                C1575360qzL c1575360qzL3;
                InputPanelSectionContainer inputPanelSectionContainer9 = this.LJIILLIIL.bottomSectionContainer;
                if (inputPanelSectionContainer9 != null) {
                    InputPanelSectionContainer.LJ(inputPanelSectionContainer9, InputSectionType.DANMAKU, null, false, 6);
                }
                C1575450qzU c1575450qzULJJJI = LJJJI();
                if (c1575450qzULJJJI != null && (c1575360qzL3 = c1575450qzULJJJI.LJI) != null) {
                    c1575360qzL3.LIZIZ = true;
                }
            }

            @Override // X.AbstractC1582200rAN
            public final void LJJLJLI() {
                InputPanelSectionContainer inputPanelSectionContainer9 = this.LJIILLIIL.bottomSectionContainer;
                if (inputPanelSectionContainer9 != null) {
                    InputPanelSectionContainer.LJ(inputPanelSectionContainer9, InputSectionType.EMOJI, null, false, 6);
                }
                C1577110r2A.LJFF("comment_keyboard_emoji", LJJJJLI());
            }

            @Override // X.AbstractC1582200rAN
            public final int LJJJIL() {
                InputPanelSectionContainer inputPanelSectionContainer9 = this.LJIILLIIL.bottomSectionContainer;
                if (inputPanelSectionContainer9 != null && inputPanelSectionContainer9.getKeyboardHeight() == 0) {
                    Integer numLIZ = InterfaceC1584170rDY.LJIIL.LIZ();
                    Intrinsics.checkNotNull(numLIZ);
                    return numLIZ.intValue();
                }
                InputPanelSectionContainer inputPanelSectionContainer10 = this.LJIILLIIL.bottomSectionContainer;
                if (inputPanelSectionContainer10 == null) {
                    return 0;
                }
                return inputPanelSectionContainer10.getKeyboardHeight();
            }

            @Override // X.AbstractC1582200rAN
            public final void LJJLIIIJLLLLLLLZ(int i) {
                this.LJIILJJIL = i;
            }

            @Override // X.AbstractC1582200rAN
            public final void LJJLIIIJJI(InterfaceC1582660rB7 listener) {
                Intrinsics.checkNotNullParameter(listener, "listener");
                InputPanelSectionContainer inputPanelSectionContainer9 = this.LJIILLIIL.bottomSectionContainer;
                if (inputPanelSectionContainer9 != null) {
                    inputPanelSectionContainer9.k.add(listener);
                }
            }

            @Override // X.AbstractC1582200rAN
            public final void LJJIJ(boolean z) {
                C1575360qzL c1575360qzL3;
                C1575360qzL c1575360qzL4;
                InputSectionType inputSectionTypeLJJIJIL = LJJIJIL();
                InputSectionType inputSectionType5 = InputSectionType.DANMAKU;
                if (inputSectionTypeLJJIJIL == inputSectionType5) {
                    InputPanelSectionContainer inputPanelSectionContainer9 = this.LJIILLIIL.bottomSectionContainer;
                    if (inputPanelSectionContainer9 != null) {
                        InputPanelSectionContainer.LJ(inputPanelSectionContainer9, InputSectionType.KEYBOARD, null, false, 6);
                    }
                    C1575450qzU c1575450qzULJJJI = LJJJI();
                    if (c1575450qzULJJJI != null && (c1575360qzL4 = c1575450qzULJJJI.LJI) != null) {
                        c1575360qzL4.LIZIZ = false;
                        return;
                    }
                    return;
                }
                InputPanelSectionContainer inputPanelSectionContainer10 = this.LJIILLIIL.bottomSectionContainer;
                if (inputPanelSectionContainer10 != null) {
                    inputPanelSectionContainer10.LIZJ(inputSectionType5, this.LJIIIZ, z);
                }
                C1575450qzU c1575450qzULJJJI2 = LJJJI();
                if (c1575450qzULJJJI2 == null || (c1575360qzL3 = c1575450qzULJJJI2.LJI) == null) {
                    return;
                }
                c1575360qzL3.LIZIZ = z;
            }

            @Override // X.AbstractC1582200rAN
            public final void LJJLIIIJ(ITabItem tabItem) {
                C1575360qzL c1575360qzL3;
                Intrinsics.checkNotNullParameter(tabItem, "tabItem");
                this.LJIILL.LJIIJJI(tabItem);
                if (LJJIJIL() == InputSectionType.DANMAKU) {
                    InputPanelSectionContainer inputPanelSectionContainer9 = this.LJIILLIIL.bottomSectionContainer;
                    if (inputPanelSectionContainer9 != null) {
                        InputPanelSectionContainer.LJ(inputPanelSectionContainer9, InputSectionType.KEYBOARD, null, false, 6);
                    }
                    C1575450qzU c1575450qzULJJJI = LJJJI();
                    if (c1575450qzULJJJI != null && (c1575360qzL3 = c1575450qzULJJJI.LJI) != null) {
                        c1575360qzL3.LIZIZ = false;
                        return;
                    }
                    return;
                }
                LJJIJ(false);
            }

            @Override // X.AbstractC1582200rAN
            public final void LJJLIIIJJIZ(TokenCert cert) {
                Intrinsics.checkNotNullParameter(cert, "cert");
                FragmentActivity fragmentActivityRequireActivity = this.LJIILLIIL.requireActivity();
                SettingKey<Boolean> settingKey = C0WW3.LIZ;
                new C21244117y8(fragmentActivityRequireActivity).LIZIZ(new C1582350rAc(), null, cert, "android.permission.RECORD_AUDIO");
                this.LJIILLIIL.hideSoftKeyBoard();
                try {
                    this.LJIILLIIL.dismissAllowingStateLoss();
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.li.int.com4.new18.LiveLandscapeInputDialogV3$initFramework$2", "requestAudioRecordPermission", "java/lang/Exception", ProfileManager.VERSION);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("dismiss input dialog exception: ");
                    sb.append(e.getMessage());
                    C944170aZI.LIZJ(StringBuilderCache.release(sb));
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(c1581960r9z, c1582850rBQ, c1582750rBG, c1582040rA7, null, null, null, c1582550rAw, null, null, 880);
                this.LJIILL = c1581960r9z;
                this.LJIILLIIL = this;
            }
        });
        final AbstractC1582200rAN inputPanelBridges = getInputPanelBridges();
        if (inputPanelBridges == null) {
            return;
        }
        InputPanelSectionContainer inputPanelSectionContainer9 = this.contentSectionContainer;
        if (inputPanelSectionContainer9 != null) {
            inputPanelSectionContainer9.LIZ(inputPanelBridges, contentSectionProvider);
        }
        InputPanelSectionContainer inputPanelSectionContainer10 = this.contentSectionContainer;
        if (inputPanelSectionContainer10 != null) {
            InputPanelSectionContainer.LJ(inputPanelSectionContainer10, inputSectionType2, null, false, 6);
        }
        InputPanelSectionContainer inputPanelSectionContainer11 = this.controlSectionContainer;
        if (inputPanelSectionContainer11 != null) {
            inputPanelSectionContainer11.LIZ(inputPanelBridges, c1582760rBH);
        }
        InputPanelSectionContainer inputPanelSectionContainer12 = this.controlSectionContainer;
        if (inputPanelSectionContainer12 != null) {
            InputPanelSectionContainer.LJ(inputPanelSectionContainer12, inputSectionType3, null, false, 6);
        }
        if (inputPanelBridges.LJJJJZ() && (inputPanelSectionContainer3 = this.bottomSectionContainer) != null) {
            inputPanelSectionContainer3.LIZ(inputPanelBridges, danmakuSectionProvider);
        }
        InputPanelSectionContainer inputPanelSectionContainer13 = this.bottomSectionContainer;
        if (inputPanelSectionContainer13 != null) {
            inputPanelSectionContainer13.LIZ(inputPanelBridges, c1581520r9H);
        }
        if (inputPanelBridges.LJJJJL() && (inputPanelSectionContainer2 = this.bottomSectionContainer) != null) {
            inputPanelSectionContainer2.LIZ(inputPanelBridges, c1584180rDZ);
        }
        InputPanelSectionContainer inputPanelSectionContainer14 = this.bottomSectionContainer;
        if (inputPanelSectionContainer14 != null) {
            InputPanelSectionContainer.LJ(inputPanelSectionContainer14, inputSectionType4, null, false, 6);
        }
        InputPanelSectionContainer inputPanelSectionContainer15 = this.quickCommentSectionContainer;
        if (inputPanelSectionContainer15 != null) {
            inputPanelSectionContainer15.LIZ(inputPanelBridges, c1581820r9l);
        }
        C1575450qzU c1575450qzULJJJI = inputPanelBridges.LJJJI();
        if (c1575450qzULJJJI != null && (c1575360qzL2 = c1575450qzULJJJI.LJI) != null && (linkedList = c1575360qzL2.LJIILIIL) != null && !linkedList.isEmpty() && (inputPanelSectionContainer = this.quickCommentSectionContainer) != null) {
            InputPanelSectionContainer.LJ(inputPanelSectionContainer, InputSectionType.QUICK_COMMENT, null, false, 6);
        }
        InputPanelSectionContainer inputPanelSectionContainer16 = this.shadowSectionContainer;
        if (inputPanelSectionContainer16 != null) {
            inputPanelSectionContainer16.LIZ(inputPanelBridges, c1583200rBz);
        }
        InputPanelSectionContainer inputPanelSectionContainer17 = this.shadowSectionContainer;
        if (inputPanelSectionContainer17 != null) {
            InputPanelSectionContainer.LJ(inputPanelSectionContainer17, inputSectionType, null, false, 6);
        }
        InputPanelSectionContainer inputPanelSectionContainer18 = this.bottomSectionContainer;
        if (inputPanelSectionContainer18 != null) {
            inputPanelSectionContainer18.k.add(new InterfaceC1582660rB7() { // from class: X.0rAO
                @Override // X.InterfaceC1582660rB7
                public final void LIZ(InputSectionType previousType, InputSectionType currentSectionType) {
                    C1575450qzU c1575450qzULJJJI2;
                    C1575360qzL c1575360qzL3;
                    InterfaceC1162204Zt<Boolean> interfaceC1162204ZtQH0;
                    boolean z;
                    Intrinsics.checkNotNullParameter(previousType, "previousType");
                    Intrinsics.checkNotNullParameter(currentSectionType, "currentSectionType");
                    InterfaceC1576830r1i interfaceC1576830r1iLJIIJJI = C1635900sYz.LJIIJJI();
                    if (interfaceC1576830r1iLJIIJJI != null && (interfaceC1162204ZtQH0 = interfaceC1576830r1iLJIIJJI.QH0()) != null) {
                        if (currentSectionType == InputSectionType.EMOJI) {
                            z = true;
                        } else {
                            z = false;
                        }
                        interfaceC1162204ZtQH0.setValue(Boolean.valueOf(z));
                    }
                    if (currentSectionType == InputSectionType.NONE && !this.LIZ.getConfirmDialogShowing()) {
                        this.LIZ.dismissInputDialog();
                    }
                    if (currentSectionType == InputSectionType.KEYBOARD) {
                        inputPanelBridges.LJIIIZ(true);
                    }
                    if (currentSectionType != InputSectionType.DANMAKU && (c1575450qzULJJJI2 = inputPanelBridges.LJJJI()) != null && (c1575360qzL3 = c1575450qzULJJJI2.LJI) != null) {
                        c1575360qzL3.LIZIZ = false;
                    }
                    this.LIZ.sendLiveInputEvent();
                }
            });
        }
        C1575450qzU c1575450qzULJJJI2 = inputPanelBridges.LJJJI();
        if (c1575450qzULJJJI2 != null && (c1575360qzL = c1575450qzULJJJI2.LJI) != null && (str = c1575360qzL.LJIILJJIL) != null) {
            handleDefaultPanel(str, inputPanelBridges);
        }
        InterfaceC1575530qzc interfaceC1575530qzcLJJJJI = inputPanelBridges.LJJJJI();
        if (interfaceC1575530qzcLJJJJI != null && !C1576120r0Z.LIZ(inputPanelBridges.LJJIL()) && interfaceC1575530qzcLJJJJI.mW0() && !TextUtils.isEmpty(interfaceC1575530qzcLJJJJI.ry())) {
            C1478810oTc.LIZIZ(getContext(), interfaceC1575530qzcLJJJJI.ry());
        }
    }

    private final void handleDefaultPanel(String str, AbstractC1582200rAN abstractC1582200rAN) {
        if (Intrinsics.areEqual(str, DefaultLandingPanel.Emoji.getPanel())) {
            InputPanelSectionContainer inputPanelSectionContainer = this.bottomSectionContainer;
            if (inputPanelSectionContainer != null) {
                InputPanelSectionContainer.LJ(inputPanelSectionContainer, InputSectionType.EMOJI, null, false, 6);
            }
            abstractC1582200rAN.LJIIIZ(false);
        }
    }

    @JvmStatic
    public static final LiveLandscapeInputDialogV3 newInstance(C1575450qzU attrs, CommentFlowContext commentFlowContext) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        LiveLandscapeInputDialogV3 liveLandscapeInputDialogV3 = new LiveLandscapeInputDialogV3();
        liveLandscapeInputDialogV3.setInputAttrs(attrs);
        liveLandscapeInputDialogV3.setCommentFlowContext(commentFlowContext);
        return liveLandscapeInputDialogV3;
    }
}
