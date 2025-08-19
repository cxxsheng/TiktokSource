package X;

import X.C1726060uuP;
import X.C1745020vOz;
import X.C1747830vTW;
import X.C970260bFN;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMFlamNoticeHintDisableSetting;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SystemContent;
import com.ss.android.ugc.aweme.im.sdk.lightinteraction.LightInteractionService;
import com.ss.android.ugc.aweme.im.streak.StreakDataFinder;
import com.ss.android.ugc.aweme.im.streak.notice.FlameNewSystemComponent;
import com.ss.android.ugc.aweme.im.streak.notice.FlamePetFullNoticeComponent;
import com.ss.android.ugc.aweme.im.streak.notice.RecoveryFlameNewSystemComponent;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.io.Serializable;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS115S1200000_34;
import kotlin.jvm.internal.ALambdaS257S0300000_34;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vSn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1747380vSn implements InterfaceC581370MkO {
    @Override // X.InterfaceC581370MkO
    public final InterfaceC581770Ml2 LIZ(Integer num) {
        if (num != null) {
            if (num.intValue() != 116 && num.intValue() != 137) {
                if (num.intValue() == 139) {
                    return new RecoveryFlameNewSystemComponent();
                }
                if (num.intValue() == 187) {
                    return new FlamePetFullNoticeComponent();
                }
                return null;
            }
            return new FlameNewSystemComponent();
        }
        return null;
    }

    @Override // X.InterfaceC581370MkO
    public final boolean LIZLLL(Message message) {
        BaseContent baseContent;
        Intrinsics.checkNotNullParameter(message, "message");
        if (LJI(message) || (message.getMsgType() == 1 && (baseContent = (BaseContent) CommonExtKt.LJJJZ(message, SystemContent.class, true)) != null && baseContent.getType() == 187)) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC581370MkO
    public final void LJ(View widget) {
        Message message;
        String conversationId;
        Bundle bundle;
        Intrinsics.checkNotNullParameter(widget, "widget");
        Object tag = widget.getTag();
        Serializable serializable = null;
        if ((tag instanceof Bundle) && (bundle = (Bundle) tag) != null) {
            serializable = bundle.getSerializable("msg");
        }
        if ((serializable instanceof Message) && (message = (Message) serializable) != null && (conversationId = message.getConversationId()) != null) {
            StreakDataFinder streakDataFinder = StreakDataFinder.LIZ;
            ALambdaS257S0300000_34 aLambdaS257S0300000_34 = new ALambdaS257S0300000_34(this, message, widget, 31);
            streakDataFinder.getClass();
            StreakDataFinder.LIZJ(conversationId, aLambdaS257S0300000_34, false);
        }
    }

    public static boolean LJI(Message eachMsg) {
        SystemContent.Key[] template;
        String str;
        Intrinsics.checkNotNullParameter(eachMsg, "eachMsg");
        if (eachMsg.getMsgType() == 1) {
            SystemContent systemContent = (SystemContent) CommonExtKt.LJJJZ(eachMsg, SystemContent.class, true);
            if ((((Number) IMFlamNoticeHintDisableSetting.LIZ.getValue()).intValue() & 1) != 0) {
                if (systemContent != null) {
                    if (systemContent.isTypeRelatedToChatMilestone() && (template = systemContent.getTemplate()) != null) {
                        for (SystemContent.Key key : template) {
                            Map<String, String> extra = key.getExtra();
                            if (extra != null) {
                                str = extra.get("disable_achievement_card");
                            } else {
                                str = null;
                            }
                            if (!Intrinsics.areEqual(str, ProfileManager.VERSION)) {
                            }
                        }
                    }
                } else {
                    return false;
                }
            } else if (systemContent == null) {
                return false;
            }
            if (systemContent.getType() == 116 || systemContent.getType() == 137 || systemContent.getType() == 139) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // X.InterfaceC581370MkO
    public final Map LIZIZ(Conversation conversation, String event) {
        String strLIZJ;
        Intrinsics.checkNotNullParameter(event, "event");
        if (Intrinsics.areEqual(event, "group_space_invite_notice_click")) {
            if (conversation == null || (strLIZJ = C1747500vSz.LIZJ(conversation)) == null) {
                strLIZJ = "0";
            }
            return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("state", strLIZJ));
        }
        return null;
    }

    @Override // X.InterfaceC581370MkO
    public final void LJFF(String str, final String str2, final String str3) {
        final String str4 = "duoshan_push_guide_banner";
        final Activity validTopActivity = ActivityStack.getValidTopActivity();
        if (validTopActivity == null) {
            return;
        }
        if (str == null) {
            if (str3 != null) {
                C1745020vOz.LJIIIIZZ(validTopActivity, str3, 0, 12);
            }
        } else {
            StreakDataFinder streakDataFinder = StreakDataFinder.LIZ;
            Function1<C970260bFN, Unit> function1 = new Function1<C970260bFN, Unit>() { // from class: com.ss.android.ugc.aweme.im.streak.impl.NoticeServiceImpl$openSchemaOrShowToast$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(C970260bFN c970260bFN) {
                    boolean z;
                    C970260bFN dataContext = c970260bFN;
                    Intrinsics.checkNotNullParameter(dataContext, "dataContext");
                    String strLIZIZ = C1747830vTW.LIZIZ(dataContext.LIZIZ);
                    if (strLIZIZ != null && strLIZIZ.length() != 0) {
                        z = false;
                    } else {
                        z = true;
                    }
                    if (z) {
                        String str5 = str3;
                        if (str5 != null) {
                            C1745020vOz.LJIIIIZZ(validTopActivity, str5, 0, 12);
                        }
                    } else {
                        String str6 = str2;
                        if (str6 != null) {
                            C1726060uuP.LIZJ(str6, str4, "smart_router");
                        } else {
                            String str7 = str3;
                            Activity activity = validTopActivity;
                            if (str7 != null) {
                                C1745020vOz.LJIIIIZZ(activity, str7, 0, 12);
                            }
                        }
                    }
                    return Unit.INSTANCE;
                }
            };
            streakDataFinder.getClass();
            StreakDataFinder.LIZJ(str, function1, false);
        }
    }

    @Override // X.InterfaceC581370MkO
    public final void LIZJ(int i, View widget, Map map) {
        Message message;
        String str;
        String conversationId;
        String str2;
        Intrinsics.checkNotNullParameter(widget, "widget");
        Object tag = widget.getTag();
        Intrinsics.checkNotNull(tag, "null cannot be cast to non-null type android.os.Bundle");
        Serializable serializable = ((Bundle) tag).getSerializable("msg");
        if (serializable instanceof Message) {
            message = (Message) serializable;
        } else {
            message = null;
        }
        String str3 = "";
        if (widget.getTag() != null && (widget.getTag() instanceof Bundle)) {
            if (message != null) {
                conversationId = message.getConversationId();
            } else {
                conversationId = null;
            }
            if (map != null) {
                if (i != 13) {
                    if (i != 18) {
                        str2 = (String) map.get("consecutive_chat_level");
                    } else {
                        str2 = "chat_failed";
                        str = "recovery";
                    }
                } else {
                    str2 = LiveAudienceAvatarConfig.DEFAULT;
                }
                str = str2;
            } else {
                str = null;
                str2 = "";
            }
            C1854550yFe.LJJJJLI("continued_chat", conversationId, str2, null);
        } else {
            str = null;
            conversationId = null;
        }
        if (Intrinsics.areEqual(str, "recovery")) {
            LightInteractionService lightInteractionService = LightInteractionService.LIZIZ;
            C1735060v8v c1735060v8v = new C1735060v8v();
            c1735060v8v.LJFF(lightInteractionService.LIZ("highlight_streak", null, null, false));
            c1735060v8v.LJ(conversationId);
            C1734970v8m c1734970v8m = new C1734970v8m((String) null, (String) null, 7);
            c1734970v8m.LIZ = "continued_chat_notice";
            c1734970v8m.LIZIZ = "chat";
            c1734970v8m.LJI = true;
            c1734970v8m.LJ = "chat";
            c1735060v8v.LJI(c1734970v8m);
            lightInteractionService.LIZJ(c1735060v8v.LIZ());
            return;
        }
        Context context = widget.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        StreakDataFinder streakDataFinder = StreakDataFinder.LIZ;
        if (conversationId != null) {
            str3 = conversationId;
        }
        ALambdaS115S1200000_34 aLambdaS115S1200000_34 = new ALambdaS115S1200000_34(str, context, message, 7);
        streakDataFinder.getClass();
        StreakDataFinder.LIZJ(str3, aLambdaS115S1200000_34, false);
    }
}
