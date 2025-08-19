package X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewStub;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.infra.utils.LayoutParamsExtKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.RipsScene;
import com.ss.android.ugc.aweme.im.abtest.ABIMExperienceOptPart1;
import com.ss.android.ugc.aweme.im.abtest.IMExperienceOpt;
import com.ss.android.ugc.aweme.im.abtest.ImColorCardBugfixExp;
import com.ss.android.ugc.aweme.im.business.chat.feature.audio.ui.AudioRecordBarNew;
import com.ss.android.ugc.aweme.im.business.chat.feature.audio.ui.AudioRecordIconNew;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.InputPanelParams;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.ImInputDrawerExp;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.old.IChatInputCompatible;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.old.InputApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.old.bar.CommonActionBar;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.old.bar.InputChannelItemView;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.old.bar.InputSendBtnView;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.panel.PanelApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.playpanel.FeaturePanelChannelItemView;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.textd.onceSee.TextOnceViewHelper;
import com.ss.android.ugc.aweme.im.business.chatthemesettingpge.BubbleSkinHelper;
import com.ss.android.ugc.aweme.im.sdk.DefaultFlavorService;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImTextOnceViewShowExperiment;
import com.ss.android.ugc.aweme.im.sdk.components.common.BaseImComponent;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.model.InputMenuStyle;
import com.ss.android.ugc.aweme.im.sdk.widget.AutoRTLImageView;
import com.ss.android.ugc.aweme.im.widget.SearchableEditText;
import com.ss.android.ugc.aweme.im.zoom.ZoomUtils;
import com.ss.android.ugc.aweme.rips.ExposeApi;
import com.ss.android.ugc.aweme.rips.RipsDslKt;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uhI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public abstract class AbstractC1717930uhI extends BaseImComponent implements InterfaceC1718280uhr {
    public final InputPanelParams g;
    public LinearLayout h;
    public LinearLayout i;
    public SearchableEditText j;
    public CommonActionBar k;
    public View l;

    /* renamed from: m, reason: collision with root package name */
    public View f3704m;

    public ViewStub LJJ() {
        return null;
    }

    public InputChannelItemView LJJIFFI() {
        return null;
    }

    public FeaturePanelChannelItemView LJJII() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.components.common.BaseImComponent, X.AbstractC1719810ukK, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.components.common.BaseImComponent
    public final void LJIILL() {
        final InputPanelParams inputPanelParams = this.g;
        LJIIL(new BaseImComponent(inputPanelParams) { // from class: X.0uhJ
            public final InputPanelParams g;
            public C1719250ujQ h;
            public AudioRecordIconNew i;
            public AudioRecordBarNew j;
            public final C1718090uhY k;

            @Override // com.ss.android.ugc.aweme.im.sdk.components.common.BaseImComponent
            public final void LJIILL() {
            }

            @Override // com.ss.android.ugc.aweme.im.sdk.components.common.BaseImComponent, X.AbstractC1719810ukK, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // com.ss.android.ugc.aweme.im.sdk.components.common.BaseImComponent, X.AbstractC1719810ukK
            public final void onDestroy() {
                this.h = null;
                super.onDestroy();
            }

            /* JADX WARN: Type inference failed for: r0v1, types: [X.0uhY] */
            {
                Intrinsics.checkNotNullParameter(inputPanelParams, "inputPanelParams");
                this.g = inputPanelParams;
                this.k = new InterfaceC1718630uiQ() { // from class: X.0uhY
                    @Override // X.InterfaceC1718630uiQ
                    public final void onClick(int i) {
                        ExposeApi exposeApi;
                        if (C1710270uUw.LIZ(getActivity()) == null) {
                            return;
                        }
                        FragmentActivity activity = getActivity();
                        ExposeApi exposeApi2 = null;
                        if ((activity instanceof FragmentActivity) && activity != null) {
                            RipsScene ripsScene = RipsScene.ChatRoom;
                            IChatInputCompatible iChatInputCompatible = (IChatInputCompatible) RipsDslKt.getRipsService(activity, InputApi.class, ripsScene);
                            if (iChatInputCompatible == null) {
                                if (activity != null) {
                                    exposeApi = (PanelApi) RipsDslKt.getRipsService(activity, PanelApi.class, ripsScene);
                                } else {
                                    exposeApi = null;
                                }
                                if (exposeApi instanceof IChatInputCompatible) {
                                    exposeApi2 = exposeApi;
                                }
                                iChatInputCompatible = (IChatInputCompatible) exposeApi2;
                                if (iChatInputCompatible == null) {
                                    return;
                                }
                            }
                            if (iChatInputCompatible.getInputType() == 5) {
                                iChatInputCompatible.switchInput(4, true, false);
                            } else {
                                iChatInputCompatible.switchInput(5, false, false);
                            }
                        }
                    }
                };
            }

            @Override // com.ss.android.ugc.aweme.im.sdk.components.common.BaseImComponent
            public final void LJIILLIIL(BaseImComponent parent) {
                Intrinsics.checkNotNullParameter(parent, "parent");
                super.LJIILLIIL(parent);
                if (!(parent instanceof AbstractC1717930uhI)) {
                    return;
                }
                this.h = new C1719250ujQ(this.g);
                AbstractC1717930uhI abstractC1717930uhI = (AbstractC1717930uhI) parent;
                AudioRecordIconNew audioRecordIconNewLJIJJLI = abstractC1717930uhI.LJIJJLI();
                this.i = audioRecordIconNewLJIJJLI;
                if (audioRecordIconNewLJIJJLI != null) {
                    this.g.getClass();
                    audioRecordIconNewLJIJJLI.setVisibility(0);
                }
                AudioRecordIconNew audioRecordIconNew = this.i;
                if (audioRecordIconNew != null) {
                    C1719250ujQ c1719250ujQ = this.h;
                    Intrinsics.checkNotNull(c1719250ujQ);
                    audioRecordIconNew.setAudioChannel(c1719250ujQ);
                }
                AudioRecordIconNew audioRecordIconNew2 = this.i;
                if (audioRecordIconNew2 != null) {
                    audioRecordIconNew2.setRecordIconClickListener(this.k);
                }
                AudioRecordBarNew audioRecordBarNewLJIJJ = abstractC1717930uhI.LJIJJ();
                this.j = audioRecordBarNewLJIJJ;
                if (audioRecordBarNewLJIJJ != null) {
                    C1719250ujQ channel = this.h;
                    Intrinsics.checkNotNull(channel);
                    Intrinsics.checkNotNullParameter(channel, "channel");
                    audioRecordBarNewLJIJJ.c = channel;
                }
                AudioRecordBarNew audioRecordBarNew = this.j;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(C1740710vI2.LIZJ().getString(R.string.__res_0x7f113aa9));
                sb.append(", ");
                sb.append(C1740710vI2.LIZJ().getString(R.string.__res_0x7f113a90));
                sb.append(", 按住并长按发送消息，向上滑动即可取消");
                C1435805cv.LIZIZ(audioRecordBarNew, StringBuilderCache.release(sb));
            }
        });
    }

    public final AudioRecordIconNew LJIJJLI() {
        View view = this.l;
        if (view != null) {
            return (AudioRecordIconNew) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.lw5);
        }
        return null;
    }

    public final InputChannelItemView LJJI() {
        View view = this.l;
        if (view != null) {
            return (InputChannelItemView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.lw8);
        }
        return null;
    }

    public final View LJJIII() {
        View view = this.l;
        if (view != null) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.lwu);
        }
        return null;
    }

    public final InputChannelItemView LJJIIJ() {
        View view = this.l;
        if (view != null) {
            return (InputChannelItemView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.lw__res_0x7f0a5076);
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.components.common.BaseImComponent, X.AbstractC1719810ukK
    public final void onResume() {
        CommonActionBar commonActionBar;
        super.onResume();
        Lazy lazy = ImTextOnceViewShowExperiment.LIZ;
        if (ImTextOnceViewShowExperiment.LIZ(this.g.LIZ.isGroupChat()) && (commonActionBar = this.k) != null) {
            commonActionBar.LJIIJJI(LJJIIJZLJL());
        }
    }

    public final AudioRecordBarNew LJIJJ() {
        AudioRecordBarNew audioRecordBarNew;
        View view = this.l;
        if (view != null && (audioRecordBarNew = (AudioRecordBarNew) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.microphone_btn_new)) != null) {
            if (!ImInputDrawerExp.LIZ(Integer.valueOf(this.g.LIZ.getChatType()))) {
                Context context = audioRecordBarNew.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                LayoutParamsExtKt.setLayoutMarginBottom(audioRecordBarNew, ZoomUtils.LJI(context, 9));
            }
            return audioRecordBarNew;
        }
        return null;
    }

    public final InputSendBtnView LJJIIJZLJL() {
        InputSendBtnView inputSendBtnView;
        View view = this.l;
        if (view != null) {
            inputSendBtnView = (InputSendBtnView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.jdf);
        } else {
            inputSendBtnView = null;
        }
        Lazy lazy = ImTextOnceViewShowExperiment.LIZ;
        if (ImTextOnceViewShowExperiment.LIZ(this.g.LIZ.isGroupChat()) && !TextOnceViewHelper.LJ(this.g.LIZ.getConversationId(), this.g.LIZ.getSingleChatFromUser(), this.g.LIZ.isGroupChat(), false, this.g.LIZ)) {
            if ((inputSendBtnView instanceof AutoRTLImageView) && inputSendBtnView != null) {
                DefaultFlavorService.LIZIZ().LJIL();
                inputSendBtnView.setImageResource(R.drawable.im_ic_airplane);
            }
            LJJIIZ(inputSendBtnView, true);
        } else {
            if ((inputSendBtnView instanceof AutoRTLImageView) && inputSendBtnView != null) {
                DefaultFlavorService.LIZIZ().LJIL();
                inputSendBtnView.setImageResource(R.drawable.im_ic_airplane);
            }
            LJJIIZ(inputSendBtnView, false);
        }
        if (inputSendBtnView == null) {
            return null;
        }
        inputSendBtnView.setInputPanelParams(this.g);
        return inputSendBtnView;
    }

    public AbstractC1717930uhI(InputPanelParams inputPanelParams) {
        Intrinsics.checkNotNullParameter(inputPanelParams, "inputPanelParams");
        this.g = inputPanelParams;
    }

    public void onViewCreated(View view) {
        String string;
        Drawable background;
        int i;
        View viewLJJIII;
        CommonActionBar commonActionBar;
        Intrinsics.checkNotNullParameter(view, "view");
        this.k = new CommonActionBar(view, this.g);
        this.l = view;
        this.h = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.hgc);
        this.i = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.oda);
        SearchableEditText searchableEditText = (SearchableEditText) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.msg_et);
        Intrinsics.checkNotNull(searchableEditText);
        C1743950vNG.LIZ(searchableEditText);
        if (IMExperienceOpt.LIZ(10)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append((char) 8198);
            sb.append(C1740710vI2.LIZJ().getString(R.string.__res_0x7f11426d));
            string = StringBuilderCache.release(sb);
        } else {
            string = C1740710vI2.LIZJ().getString(R.string.__res_0x7f11426d);
            Intrinsics.checkNotNull(string);
        }
        searchableEditText.setHint(string);
        this.j = searchableEditText;
        CommonActionBar commonActionBar2 = this.k;
        if (commonActionBar2 != null) {
            commonActionBar2.LJIIJJI(LJJIIJZLJL());
        }
        SearchableEditText searchableEditText2 = this.j;
        if (searchableEditText2 != null && (commonActionBar = this.k) != null) {
            commonActionBar.LJIIIIZZ = searchableEditText2;
        }
        if (ImColorCardBugfixExp.LIZ()) {
            BubbleSkinHelper.LIZ.getClass();
            Drawable drawableLIZJ = BubbleSkinHelper.LIZJ();
            if (drawableLIZJ != null) {
                LinearLayout linearLayout = this.h;
                if (linearLayout != null) {
                    linearLayout.setBackground(drawableLIZJ);
                }
            } else {
                LinearLayout linearLayout2 = this.h;
                if (linearLayout2 != null) {
                    linearLayout2.setBackgroundResource(R.drawable.im_bg_layout_chat_foot_unselected);
                }
            }
        } else {
            LinearLayout linearLayout3 = this.h;
            if (linearLayout3 != null) {
                linearLayout3.setBackgroundResource(R.drawable.im_bg_layout_chat_foot_unselected);
            }
        }
        BubbleSkinHelper bubbleSkinHelper = BubbleSkinHelper.LIZ;
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        LinearLayout linearLayout4 = this.h;
        if (linearLayout4 != null) {
            background = linearLayout4.getBackground();
        } else {
            background = null;
        }
        bubbleSkinHelper.getClass();
        BubbleSkinHelper.LIZIZ(context, background, "input");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.lwu);
        String str = C1720520ulT.LIZ;
        boolean z = C1720520ulT.LIZIZ;
        if (z) {
            i = R.drawable.im_selector_bg_edittext_input_greet_emoji_younger;
        } else {
            i = R.drawable.im_selector_bg_edittext_input_greet_emoji;
        }
        if (!ABIMExperienceOptPart1.LJIILJJIL() && !ABIMExperienceOptPart1.LJFF()) {
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackgroundResource(i);
            }
        } else if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            Context context2 = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackground(ABIMExperienceOptPart1.LJI(context2));
        }
        SearchableEditText searchableEditText3 = this.j;
        if (searchableEditText3 != null) {
            searchableEditText3.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(view.getContext(), R.color.__res_0x7f06069a));
        }
        SearchableEditText searchableEditText4 = this.j;
        if (searchableEditText4 != null) {
            searchableEditText4.setHintTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(view.getContext(), R.color.__res_0x7f060699));
        }
        final CommonActionBar commonActionBar3 = this.k;
        if (commonActionBar3 != null) {
            SearchableEditText searchableEditText5 = this.j;
            final C1718210uhk c1718210uhk = new C1718210uhk(commonActionBar3.LIZ);
            if (searchableEditText5 != null) {
                searchableEditText5.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: X.0uhP
                    @Override // android.widget.TextView.OnEditorActionListener
                    public final boolean onEditorAction(TextView textView, int i2, KeyEvent keyEvent) {
                        InterfaceC1718370ui0 interfaceC1718370ui0;
                        if (i2 != 4) {
                            return false;
                        }
                        CharSequence text = textView.getText();
                        Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
                        if (text.length() > 0 && !C1866920yZb.LIZ(textView.getContext()) && (interfaceC1718370ui0 = commonActionBar3.LJI) != null) {
                            Intrinsics.checkNotNull(textView);
                            interfaceC1718370ui0.LIZ(textView, c1718210uhk, 0, false);
                        }
                        return true;
                    }
                });
            }
        }
        if (z) {
            View viewLJJIII2 = LJJIII();
            if (viewLJJIII2 != null) {
                viewLJJIII2.setBackgroundResource(R.drawable.im_selector_bg_edittext_input_greet_emoji_younger);
            }
            C1720520ulT.LIZJ(this.h);
        }
        if ((ABIMExperienceOptPart1.LJIILJJIL() || ABIMExperienceOptPart1.LJFF()) && (viewLJJIII = LJJIII()) != null) {
            Context context3 = viewLJJIII.getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            viewLJJIII.setBackground(ABIMExperienceOptPart1.LJI(context3));
        }
    }

    public final void LJIJI(AbstractC1718440ui7 channel, int i) {
        InputChannelItemView inputChannelItemView;
        Intrinsics.checkNotNullParameter(channel, "channel");
        View view = this.l;
        if (view != null && (inputChannelItemView = (InputChannelItemView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
            if (!channel.isEnable()) {
                inputChannelItemView.LJIIIIZZ();
                return;
            }
            CommonActionBar commonActionBar = this.k;
            if (commonActionBar == null) {
                return;
            }
            inputChannelItemView.LIZLLL(channel.LIZ.LIZ.getConversationId());
            inputChannelItemView.LIZ(channel, 0);
            inputChannelItemView.setChannelClickListener(commonActionBar.LJIJI);
            ((ArrayList) commonActionBar.LJ).add(inputChannelItemView);
        }
    }

    public final void LJJIIZ(InputSendBtnView inputSendBtnView, boolean z) {
        if (z) {
            if (this.g.LIZ.isConsultChat()) {
                if ((inputSendBtnView instanceof AutoRTLImageView) && inputSendBtnView != null) {
                    inputSendBtnView.setBackgroundResource(R.drawable.im_bg_consult_send_once_view_message_button);
                    return;
                }
                return;
            }
            if (!(inputSendBtnView instanceof AutoRTLImageView) || inputSendBtnView == null) {
                return;
            }
            inputSendBtnView.setBackgroundResource(R.drawable.im_bg_send_once_view_message_button);
            return;
        }
        if (this.g.LIZ.isConsultChat()) {
            if (!(inputSendBtnView instanceof AutoRTLImageView) || inputSendBtnView == null) {
                return;
            }
            inputSendBtnView.setBackgroundResource(R.drawable.im_bg_consult_send_message_button);
            return;
        }
        if (!(inputSendBtnView instanceof AutoRTLImageView) || inputSendBtnView == null) {
            return;
        }
        inputSendBtnView.setBackgroundResource(R.drawable.im_bg_send_message_button);
    }

    public final void LJIJ(AbstractC1718440ui7 channel, int i) {
        String localKV;
        InputChannelItemView inputChannelItemView;
        Intrinsics.checkNotNullParameter(channel, "channel");
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.g.LIZ.getConversationId());
        Integer numValueOf = null;
        if (conversationLJII != null) {
            localKV = conversationLJII.getLocalKV("input_style");
        } else {
            localKV = null;
        }
        if (C1748690vUu.LIZ(localKV)) {
            if (localKV != null) {
                numValueOf = Integer.valueOf(Integer.parseInt(localKV));
            }
            int style = InputMenuStyle.SHOW_INPUT_NOT_EMOJI_VOICE.getStyle();
            if (numValueOf != null && numValueOf.intValue() == style && ((channel instanceof C1718460ui9) || (channel instanceof C1719250ujQ) || (channel instanceof C1718450ui8))) {
                return;
            }
        }
        View view = this.l;
        if (view != null && (inputChannelItemView = (InputChannelItemView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
            if (!channel.isEnable()) {
                inputChannelItemView.LJIIIIZZ();
                return;
            }
            CommonActionBar commonActionBar = this.k;
            if (commonActionBar == null) {
                return;
            }
            inputChannelItemView.LIZLLL(channel.LIZ.LIZ.getConversationId());
            inputChannelItemView.LIZ(channel, 0);
            inputChannelItemView.setChannelClickListener(commonActionBar.LJIJI);
            ((ArrayList) commonActionBar.LIZLLL).add(inputChannelItemView);
        }
    }
}
