package com.aweme.im.platform.host.business.crossplatform.jsruntime;

import X.C1710510uVK;
import X.C1717500ugb;
import X.C1723450uqC;
import X.C1730160v11;
import X.C1735880vAF;
import X.C505920Jlz;
import X.InterfaceC1728110uxi;
import X.InterfaceC1734660v8H;
import android.net.Uri;
import android.view.View;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.ies.bullet.service.base.utils.ExtKt;
import com.bytedance.im.core.model.Conversation;
import com.ss.android.ugc.aweme.emoji.interfaces.IEmojiChoosePanel;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.InputDrawerApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.panel.PanelApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.title.TitleApi;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ConversationInfoServiceLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.rips2.RipsServiceLogic;
import com.xiaomi.mipush.sdk.Constants;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS32S1110000_34;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.ALambdaS91S0210000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes29.dex */
public final class ChatRoomJsRuntimeLogic extends RipsServiceLogic {
    public static final /* synthetic */ KProperty<Object>[] h;
    public int c;
    public final ReadOnlyProperty d;
    public final ReadOnlyProperty e;
    public final ReadOnlyProperty f;
    public final ReadOnlyProperty g;

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic
    public final void onDestroy() {
        super.onDestroy();
        LJIJI(this, "im_leave_conversation_page", false, null, 6);
    }

    public final String LJIIZILJ() {
        return ((SessionInfo) getInjectionAware().get(SessionInfo.class, null)).getConversationId();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(ChatRoomJsRuntimeLogic.class, "titleApi", "getTitleApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/title/TitleApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(ChatRoomJsRuntimeLogic.class, "drawerApi", "getDrawerApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/input/drawer/InputDrawerApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(ChatRoomJsRuntimeLogic.class, "panelApi", "getPanelApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/input/panel/PanelApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(ChatRoomJsRuntimeLogic.class, "conversationInfoServiceLogic", "getConversationInfoServiceLogic()Lcom/ss/android/ugc/aweme/im/business/chat/root/servicelogic/ConversationInfoServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl4);
        h = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4};
    }

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic
    public final void onBootFinished() {
        MutableLiveData<C1710510uVK> mutableLiveData;
        super.onBootFinished();
        C1735880vAF.LIZ(LJIIZILJ(), "im_enter_conversation_page", false, new ALambdaS865S0100000_34(this, 0), 4);
        IMModuleTag iMModuleTag = IMModuleTag.HUNTER;
        IMLog2.LJIIJ(iMModuleTag, "IMJsRuntime-IMJsRuntimeLogic onBootFinished", null);
        ReadOnlyProperty readOnlyProperty = this.g;
        KProperty<?>[] kPropertyArr = h;
        ConversationInfoServiceLogic conversationInfoServiceLogic = (ConversationInfoServiceLogic) readOnlyProperty.getValue(this, kPropertyArr[3]);
        if (conversationInfoServiceLogic != null && (mutableLiveData = conversationInfoServiceLogic.h) != null) {
            mutableLiveData.observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C505920Jlz(new ALambdaS918S0100000_34(this, 0)));
        }
        if (Intrinsics.areEqual(getInjectionAware().LIZ(Boolean.class, "halfMode"), Boolean.TRUE)) {
            ((TitleApi) this.d.getValue(this, kPropertyArr[0])).getHalfModeChange().observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C505920Jlz(new ALambdaS918S0100000_34(this, 1)));
        }
        LiveData<C1717500ugb> exposureState = ((InputDrawerApi) this.e.getValue(this, kPropertyArr[1])).getExposureState();
        if (exposureState != null) {
            exposureState.observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C505920Jlz(new ALambdaS918S0100000_34(this, 2)));
            IMLog2.LJIIJ(iMModuleTag, "IMJsRuntime-面板命中实验组", null);
        } else {
            ((PanelApi) this.f.getValue(this, kPropertyArr[2])).addOnPanelChangeListener(new InterfaceC1734660v8H() { // from class: X.0vAE
                @Override // X.InterfaceC1734660v8H
                public final /* synthetic */ void resetToTextPanel() {
                }

                @Override // X.InterfaceC1734660v8H
                public final void onPanelChange(int i, View view) {
                    this.a.LJIJ(i);
                }
            });
            IMLog2.LJIIJ(iMModuleTag, "IMJsRuntime-面板命中对照组", null);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChatRoomJsRuntimeLogic(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, ripsContext.LJI());
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.c = -1;
        this.d = getInjectionAware().LJIIIZ(this, TitleApi.class, null);
        this.e = getInjectionAware().LJIIIZ(this, InputDrawerApi.class, null);
        this.f = getInjectionAware().LJIIIZ(this, PanelApi.class, null);
        this.g = getInjectionAware().LJI(this, ConversationInfoServiceLogic.class, null);
    }

    public final void LJIJ(int i) {
        JSONObject jSONObjectLJIIJJI = null;
        if (i != 1) {
            if (i != 2) {
                if (this.c == 1) {
                    LJIJI(this, "im_close_sticker_panel", false, null, 6);
                }
                if (this.c == 2) {
                    LJIJI(this, "im_close_plus_panel", false, null, 6);
                }
            } else {
                if (this.c == 1) {
                    LJIJI(this, "im_close_sticker_panel", false, null, 6);
                }
                LJIJI(this, "im_open_plus_panel", false, null, 6);
            }
        } else {
            if (this.c == 2) {
                LJIJI(this, "im_close_plus_panel", false, null, 6);
            }
            IEmojiChoosePanel emojiChoosePanel = ((PanelApi) this.f.getValue(this, h[2])).getEmojiChoosePanel();
            if (emojiChoosePanel != null) {
                jSONObjectLJIIJJI = emojiChoosePanel.LJIIJJI();
            }
            LJIJI(this, "im_open_sticker_panel", false, jSONObjectLJIIJJI, 2);
        }
        this.c = i;
    }

    public final JSONObject LJIILLIIL(JSONObject jSONObject, boolean z) throws JSONException {
        Integer numValueOf;
        Uri uri;
        String queryParameter;
        if (LJIIZILJ() == null) {
            return jSONObject;
        }
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(LJIIZILJ());
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("conversation_id", LJIIZILJ());
        List listSplit$default = null;
        if (conversationLJII != null) {
            numValueOf = Integer.valueOf(conversationLJII.getConversationType());
        } else {
            numValueOf = null;
        }
        jSONObject2.put("chat_type", numValueOf);
        String enterFromForMob = ((SessionInfo) getInjectionAware().get(SessionInfo.class, null)).getEnterFromForMob();
        if (enterFromForMob != null) {
            jSONObject2.put("enter_from", enterFromForMob);
        }
        jSONObject2.put("is_half", Intrinsics.areEqual(getInjectionAware().LIZ(Boolean.class, "halfMode"), Boolean.TRUE) ? 1 : 0);
        if (z) {
            String strLJIIZILJ = LJIIZILJ();
            String strLJ = IMJsRuntimeSettings.LIZ().LJ();
            if (strLJ != null && (uri = Uri.parse(strLJ)) != null && (queryParameter = uri.getQueryParameter("conversation_ab_params")) != null) {
                listSplit$default = StringsKt__StringsKt.split$default((CharSequence) queryParameter, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null);
            }
            jSONObject2.put("conversation_data", C1730160v11.LIZ(conversationLJII, strLJIIZILJ, null, null, null, listSplit$default));
        }
        ExtKt.merge(jSONObject2, jSONObject, false);
        return jSONObject2;
    }

    public static void LJIJI(ChatRoomJsRuntimeLogic chatRoomJsRuntimeLogic, String event, boolean z, JSONObject jSONObject, int i) {
        if ((i & 2) != 0) {
            z = false;
        }
        if ((i & 4) != 0) {
            jSONObject = null;
        }
        chatRoomJsRuntimeLogic.getClass();
        ALambdaS91S0210000_34 aLambdaS91S0210000_34 = new ALambdaS91S0210000_34(chatRoomJsRuntimeLogic, z, jSONObject, 0);
        Intrinsics.checkNotNullParameter(event, "event");
        IMJsRuntimeManagerKt.LIZ(new ALambdaS32S1110000_34((Function0) aLambdaS91S0210000_34, (Function0<? extends JSONObject>) event, (String) false, false));
    }
}
