package X;

import Y.ACListenerS71S0100000_34;
import android.content.Context;
import android.content.res.ColorStateList;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.im.core.model.Message;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.NetworkStateManager;
import com.ss.android.ugc.aweme.im.abtest.IMFormatFpsOptExp;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.AICommonServiceLogic;
import com.ss.android.ugc.aweme.im.format.log.FormatLoggerServiceLogic;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMAbAIChatFoundationSetting;
import com.ss.android.ugc.aweme.im.sdk.chat.FormatChatInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.SingleSessionInfo;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import org.json.JSONException;
import t.TimonTransmit;

/* renamed from: X.0uOd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public class C1706360uOd extends C1706310uOY {
    public final View c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1706360uOd(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.c = itemView;
    }

    @Override // X.C1706310uOY
    public final List<AbstractC1706290uOW> LIZJ(final InjectionAware injectionAware, final View itemView) {
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        return CollectionsKt__CollectionsKt.listOf((Object[]) new AbstractC1706290uOW[]{new C1706350uOc(itemView, injectionAware), new C1706500uOr(itemView, injectionAware), new C1706420uOj(itemView, injectionAware) { // from class: X.0uOm
            public static final /* synthetic */ KProperty<Object>[] x;
            public final ReadOnlyProperty s;

            /* renamed from: t, reason: collision with root package name */
            public final ReadOnlyProperty f3694t;
            public View u;
            public TextView v;
            public ImageView w;

            static {
                PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C1706450uOm.class, "formatLoggerService", "getFormatLoggerService()Lcom/ss/android/ugc/aweme/im/format/log/FormatLoggerServiceLogic;", 0);
                Reflection.property1(propertyReference1Impl);
                PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C1706450uOm.class, "formatCommonService", "getFormatCommonService()Lcom/ss/android/ugc/aweme/im/business/chat/root/servicelogic/AICommonServiceLogic;", 0);
                Reflection.property1(propertyReference1Impl2);
                x = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
            }

            @Override // X.C1706420uOj, X.AbstractC1706290uOW
            public final void LIZLLL(View componentRoot) {
                Intrinsics.checkNotNullParameter(componentRoot, "componentRoot");
                super.LIZLLL(componentRoot);
                this.u = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(componentRoot, R.id.k4f);
                this.v = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(componentRoot, R.id.k4g);
                this.w = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(componentRoot, R.id.k4e);
                View view = this.u;
                if (view != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS71S0100000_34(this, 36));
                }
            }

            @Override // X.C1706420uOj, X.AbstractC1706290uOW
            public final boolean LJFF(Message msg) {
                String uuid;
                int iIntValue;
                Intrinsics.checkNotNullParameter(msg, "msg");
                Message message = (Message) CollectionsKt___CollectionsKt.firstOrNull((List) LJII().getAdapterList());
                if (message != null) {
                    uuid = message.getUuid();
                } else {
                    uuid = null;
                }
                boolean zAreEqual = Intrinsics.areEqual(uuid, msg.getUuid());
                Integer numLJII = C1708980uSr.LJII(msg);
                if (numLJII != null) {
                    iIntValue = numLJII.intValue();
                } else {
                    iIntValue = 2;
                }
                AICommonServiceLogic aICommonServiceLogic = (AICommonServiceLogic) this.f3694t.getValue(this, x[1]);
                if (aICommonServiceLogic != null) {
                    aICommonServiceLogic.LJIILLIIL(msg);
                }
                if (IMAbAIChatFoundationSetting.LIZJ().LJIIL() == 1 && C1708980uSr.LJIIIZ(msg) && zAreEqual && iIntValue == 2 && C577340Mdt.LIZ(msg)) {
                    return true;
                }
                return false;
            }

            @Override // X.C1706420uOj
            public final void LJIIIZ(View view) {
                Intrinsics.checkNotNullParameter(view, "view");
                Message message = this.f;
                if (message == null) {
                    return;
                }
                if (!NetworkStateManager.getInstance().LIZ()) {
                    DuxToast.showText(view.getContext(), R.string.__res_0x7f11b489);
                    return;
                }
                if (!Intrinsics.areEqual(this.p, ProfileManager.VERSION)) {
                    C1708980uSr.LJIJ(message, ProfileManager.VERSION);
                    C1709650uTw c1709650uTw = C1706420uOj.q;
                    String conversationId = LJIIIIZZ().getConversationId();
                    Message message2 = this.f;
                    c1709650uTw.getClass();
                    C1709650uTw.LIZIZ(message2, conversationId, false);
                    LJIIJJI(message, "format_message_like");
                }
            }

            @Override // X.C1706420uOj, X.AbstractC1706290uOW
            public final void LIZJ(Message msg) {
                String formatEnterFrom;
                SingleSessionInfo singleSessionInfo;
                FormatChatInfo formatRoomInfo;
                Intrinsics.checkNotNullParameter(msg, "msg");
                super.LIZJ(msg);
                if (C558280LoF.LJII(msg.getConversationId())) {
                    ImageView imageView = this.w;
                    if (imageView != null) {
                        imageView.setImageTintList(ColorStateList.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.b.getContext().getResources(), R.color.__res_0x7f060eba)));
                    }
                    TextView textView = this.v;
                    if (textView != null) {
                        textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.b.getContext().getResources(), R.color.__res_0x7f060eba));
                    }
                    View view = this.u;
                    if (view != null) {
                        view.setBackground(this.b.getContext().getResources().getDrawable(R.drawable.im_ai_msg_like_bg_stroke_with_background));
                    }
                } else {
                    ImageView imageView2 = this.w;
                    if (imageView2 != null) {
                        imageView2.setImageTintList(ColorStateList.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.b.getContext().getResources(), R.color.__res_0x7f060eba)));
                    }
                    TextView textView2 = this.v;
                    if (textView2 != null) {
                        textView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.b.getContext().getResources(), R.color.__res_0x7f060eba));
                    }
                    if (PlatformAbility.LIZIZ.getApplication().isNightMode()) {
                        View view2 = this.u;
                        if (view2 != null) {
                            view2.setBackground(this.b.getContext().getResources().getDrawable(R.drawable.im_ai_msg_like_bg_stroke_dark));
                        }
                    } else {
                        View view3 = this.u;
                        if (view3 != null) {
                            view3.setBackground(this.b.getContext().getResources().getDrawable(R.drawable.im_ai_msg_like_bg_stroke));
                        }
                    }
                }
                ReadOnlyProperty readOnlyProperty = this.f3694t;
                KProperty<?>[] kPropertyArr = x;
                AICommonServiceLogic aICommonServiceLogic = (AICommonServiceLogic) readOnlyProperty.getValue(this, kPropertyArr[1]);
                if (aICommonServiceLogic != null && aICommonServiceLogic.LJIILLIIL(msg)) {
                    AICommonServiceLogic aICommonServiceLogic2 = (AICommonServiceLogic) this.f3694t.getValue(this, kPropertyArr[1]);
                    if (aICommonServiceLogic2 != null && !aICommonServiceLogic2.h) {
                        aICommonServiceLogic2.h = true;
                        SessionInfo sessionInfoLJIIIIZZ = LJIIIIZZ();
                        SessionInfo sessionInfoLJIIIIZZ2 = LJIIIIZZ();
                        if (!(sessionInfoLJIIIIZZ2 instanceof SingleSessionInfo) || (singleSessionInfo = (SingleSessionInfo) sessionInfoLJIIIIZZ2) == null || (formatRoomInfo = singleSessionInfo.getFormatRoomInfo()) == null || (formatEnterFrom = formatRoomInfo.getFormatEnterFrom()) == null) {
                            formatEnterFrom = "chat";
                        }
                        new C1711390uWk(sessionInfoLJIIIIZZ, "show", formatEnterFrom, "message_tool_bar").report();
                    }
                    View view4 = this.u;
                    if (view4 != null) {
                        view4.setVisibility(0);
                    }
                } else {
                    View view5 = this.u;
                    if (view5 != null) {
                        view5.setVisibility(8);
                    }
                }
                if (!LJII().longClickWindowsIsShowing()) {
                    if (IMFormatFpsOptExp.LIZIZ()) {
                        TimonTransmit.android_view_View_post(this.b, new Runnable() { // from class: X.0uOl
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                LJII().scrollToBottom("FormatAiLikeComponent", true, null, -1);
                            }
                        });
                    } else {
                        LJII().startSmoothScrollToBottom("FormatAiLikeComponent");
                    }
                }
            }

            @Override // X.C1706420uOj
            public final void LJI(View view) throws JSONException {
                HashMap<String, String> mapLJFF;
                HashMap<String, String> mapLJFF2;
                Intrinsics.checkNotNullParameter(view, "view");
                Message message = this.f;
                if (message == null) {
                    return;
                }
                if (!NetworkStateManager.getInstance().LIZ()) {
                    DuxToast.showText(view.getContext(), R.string.__res_0x7f11b489);
                    return;
                }
                if (Intrinsics.areEqual(this.p, "3")) {
                    C1709650uTw c1709650uTw = C1706420uOj.q;
                    Context context = this.b.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    Message message2 = this.f;
                    c1709650uTw.getClass();
                    if (C1709650uTw.LIZ(message2, context)) {
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        linkedHashMap.put("feedback_method", "click_feedback");
                        linkedHashMap.put("action_type", "show");
                        Message message3 = this.f;
                        if (message3 != null && (mapLJFF2 = C1709400uTX.LJFF(message3)) != null) {
                            for (Map.Entry<String, String> entry : mapLJFF2.entrySet()) {
                                linkedHashMap.put(entry.getKey(), entry.getValue());
                            }
                        }
                        ((FormatLoggerServiceLogic) this.s.getValue(this, x[0])).LJIJI(message, "format_feedback_popup", linkedHashMap);
                        return;
                    }
                    return;
                }
                if (!Intrinsics.areEqual(this.p, "2")) {
                    C1709650uTw c1709650uTw2 = C1706420uOj.q;
                    Context context2 = this.b.getContext();
                    Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                    Message message4 = this.f;
                    c1709650uTw2.getClass();
                    boolean zLIZ = C1709650uTw.LIZ(message4, context2);
                    C1708980uSr.LJIJ(message, "3");
                    LJIIJJI(message, "format_message_dislike");
                    C1709650uTw.LIZIZ(this.f, LJIIIIZZ().getConversationId(), true);
                    if (zLIZ) {
                        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                        linkedHashMap2.put("feedback_method", "dislike_feedback");
                        linkedHashMap2.put("action_type", "show");
                        Message message5 = this.f;
                        if (message5 != null && (mapLJFF = C1709400uTX.LJFF(message5)) != null) {
                            for (Map.Entry<String, String> entry2 : mapLJFF.entrySet()) {
                                linkedHashMap2.put(entry2.getKey(), entry2.getValue());
                            }
                        }
                        ((FormatLoggerServiceLogic) this.s.getValue(this, x[0])).LJIJI(message, "format_feedback_popup", linkedHashMap2);
                    }
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(itemView, injectionAware);
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
                this.s = this.c.LJIIIZ(this, FormatLoggerServiceLogic.class, null);
                this.f3694t = this.c.LJI(this, AICommonServiceLogic.class, null);
            }

            public final void LJIIJJI(Message message, String str) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("press_type", "click");
                HashMap<String, String> mapLJFF = C1709400uTX.LJFF(message);
                if (mapLJFF != null) {
                    for (Map.Entry<String, String> entry : mapLJFF.entrySet()) {
                        linkedHashMap.put(entry.getKey(), entry.getValue());
                    }
                }
                ((FormatLoggerServiceLogic) this.s.getValue(this, x[0])).LJIJI(message, str, linkedHashMap);
            }
        }});
    }
}
