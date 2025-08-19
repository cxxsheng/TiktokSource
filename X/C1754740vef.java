package X;

import Y.ACListenerS247S0200000_12;
import Y.ACallableS14S1000000_34;
import android.content.Context;
import android.content.DialogInterface;
import android.text.TextUtils;
import bolts.Continuation;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.abtest.IMChangeDeleteSessionConfirmText;
import com.ss.android.ugc.aweme.im.abtest.IMDeleteSessionTipsExpr;
import com.ss.android.ugc.aweme.im.abtest.IMRecoverMsgDeleteExp;
import com.ss.android.ugc.aweme.im.internal.IChatRoomService;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.view.ImBottomSheetDeleteDialog;
import com.ss.android.ugc.aweme.im.service.model.ChatRoomEnterType;
import com.ss.android.ugc.aweme.im.service.model.EnterChatParamsV2;
import com.ss.android.ugc.aweme.im.thread.ImTask;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vef, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1754740vef {
    public static final C1754740vef LIZ = new C1754740vef();

    public static void LIZ(String str) {
        Conversation conversationLJII;
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty("awe:greet_emoji") && (conversationLJII = C1723450uqC.LIZ().LJII(str)) != null) {
            Map<String, String> localExt = conversationLJII.getLocalExt();
            Intrinsics.checkNotNullExpressionValue(localExt, "getLocalExt(...)");
            if (localExt.containsKey("awe:greet_emoji")) {
                localExt.remove("awe:greet_emoji");
                conversationLJII.setLocalExt(localExt);
                Intrinsics.checkNotNull(str);
                C20433614qh.LJFF().LLIFFJFJJ(C1754620veT.LIZ(str).LIZIZ, localExt);
            }
        }
    }

    public static long LIZIZ(int i, long j) {
        double dPow;
        double dCurrentTimeMillis;
        if (j == 0) {
            dPow = (Math.pow(10.0d, 13.0d) * i) + j;
            dCurrentTimeMillis = System.currentTimeMillis() - ((5 * 31536000) * 1000);
        } else {
            dPow = Math.pow(10.0d, 13.0d) * i;
            dCurrentTimeMillis = j;
        }
        long j2 = (long) (dPow + dCurrentTimeMillis);
        if (j2 < 1) {
            return 1L;
        }
        return j2;
    }

    public static void LJFF(String cid, Map extraParams) {
        String str;
        String conversationId;
        String strLJIL;
        String str2;
        Intrinsics.checkNotNullParameter(cid, "cid");
        Intrinsics.checkNotNullParameter(extraParams, "extraParams");
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(cid);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (conversationLJII != null && conversationLJII.isGroupChat()) {
            str = "group";
        } else {
            str = "private";
        }
        linkedHashMap.put("chat_type", str);
        if (conversationLJII != null) {
            conversationId = conversationLJII.getConversationId();
        } else {
            conversationId = null;
        }
        linkedHashMap.put("conversation_id", conversationId);
        if (conversationLJII != null && conversationLJII.isSingleChat()) {
            strLJIL = ConversationExtKt.LJIL(conversationLJII);
        } else {
            strLJIL = "0";
        }
        linkedHashMap.put("to_user_id", strLJIL);
        if (conversationLJII != null && conversationLJII.isFolded()) {
            str2 = "folding_box";
        } else {
            str2 = "message";
        }
        linkedHashMap.put("enter_from", str2);
        linkedHashMap.put("delete_from", "long_press");
        linkedHashMap.putAll(extraParams);
        C1866710yZG.LJFF("cell_delete_popup_button_click", linkedHashMap);
    }

    public static void LJI(String cid, Map extraParams) {
        String str;
        String conversationId;
        String strLJIL;
        String str2;
        Intrinsics.checkNotNullParameter(cid, "cid");
        Intrinsics.checkNotNullParameter(extraParams, "extraParams");
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(cid);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (conversationLJII != null && conversationLJII.isGroupChat()) {
            str = "group";
        } else {
            str = "private";
        }
        linkedHashMap.put("chat_type", str);
        if (conversationLJII != null) {
            conversationId = conversationLJII.getConversationId();
        } else {
            conversationId = null;
        }
        linkedHashMap.put("conversation_id", conversationId);
        if (conversationLJII != null && conversationLJII.isSingleChat()) {
            strLJIL = ConversationExtKt.LJIL(conversationLJII);
        } else {
            strLJIL = "0";
        }
        linkedHashMap.put("to_user_id", strLJIL);
        if (conversationLJII != null && conversationLJII.isFolded()) {
            str2 = "folding_box";
        } else {
            str2 = "message";
        }
        linkedHashMap.put("enter_from", str2);
        linkedHashMap.put("delete_from", "long_press");
        linkedHashMap.putAll(extraParams);
        C1866710yZG.LJFF("cell_delete_popup_show", linkedHashMap);
    }

    public static void LJ(final Context context, final String conversationId, final boolean z, final Function1 function1) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        ImTask.callInBackground("getConversationRedPackageAndTransferAsync", new ACallableS14S1000000_34(conversationId, 3)).continueWith(new Continuation() { // from class: X.0veg
            @Override // bolts.Continuation
            public final Object then(Task result) {
                final long orderIndex;
                final int intValue;
                String strLJI;
                String strLJ;
                String str;
                String strLJII;
                String strLJFF;
                Intrinsics.checkNotNullParameter(result, "result");
                Conversation conversationLJII = C1723450uqC.LIZ().LJII(conversationId);
                final int i = ((C1731920v3r) result.getResult()).LIZ;
                if (i > 0) {
                    if (context != null) {
                        Message message = ((C1731920v3r) result.getResult()).LIZIZ;
                        if (message != null) {
                            orderIndex = message.getOrderIndex();
                        } else {
                            orderIndex = 0;
                        }
                        if (conversationLJII != null && conversationLJII.isGroupChat()) {
                            intValue = ChatRoomEnterType.TypeGroup.getIntValue();
                        } else {
                            intValue = ChatRoomEnterType.TypeFriend.getIntValue();
                        }
                        final Function1<Integer, Unit> function12 = function1;
                        final Context context2 = context;
                        final String str2 = conversationId;
                        DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() { // from class: X.0lqY
                            @Override // android.content.DialogInterface.OnClickListener
                            public final void onClick(DialogInterface dialogInterface, int i2) {
                                HashMap map = new HashMap();
                                if (i2 != -2) {
                                    if (i2 == -1) {
                                        Function1<Integer, Unit> function13 = function12;
                                        if (function13 != null) {
                                            function13.invoke(Integer.valueOf(i));
                                        }
                                        map.put("enter_method", "click_confirm_delete_btn");
                                    }
                                } else {
                                    IChatRoomService iChatRoomServiceLIZIZ = C1754270vdu.LIZIZ();
                                    Context context3 = context2;
                                    C0LKR c0lkr = new C0LKR(intValue);
                                    c0lkr.LIZLLL = str2;
                                    c0lkr.LJI = "message";
                                    c0lkr.LJII = "handle_redpacket_or_transfer";
                                    EnterChatParamsV2.BusinessExtra businessExtra = new EnterChatParamsV2.BusinessExtra(false, -1, 1.0f, false, 0L, false, -1, null, -1, false, 0, null, 0, -1, false, true, null, null, "", null, null, null, null, null, "", null, 0, null, "", null, null, null, null, 0L, "", null, null, null, null, null, null, null, null, null, null, null, Boolean.FALSE, null, false, null, false, false, 0, null, null, null, null, 0, false, -1.0f, false, "", "", null, "", null, false, null, null, null, false, null, null, false, null);
                                    businessExtra.setTargetMsgOrderIndex(orderIndex);
                                    c0lkr.LJIIIIZZ = businessExtra;
                                    iChatRoomServiceLIZIZ.LJJLIIIJJI(context3, c0lkr.LIZ(), null);
                                    map.put("enter_method", "click_to_handle_btn");
                                }
                                map.put("delete_from", "amount_double_confirm");
                                map.put("delete_status", "unclaimed_amount");
                                C1754740vef c1754740vef = C1754740vef.LIZ;
                                String str3 = str2;
                                c1754740vef.getClass();
                                C1754740vef.LJFF(str3, map);
                                if (dialogInterface != null) {
                                    dialogInterface.dismiss();
                                }
                            }
                        };
                        ImBottomSheetDeleteDialog imBottomSheetDeleteDialog = new ImBottomSheetDeleteDialog(context);
                        if (z) {
                            if (!IMDeleteSessionTipsExpr.LIZLLL().LJIIIIZZ() || (strLJII = IMDeleteSessionTipsExpr.LIZLLL().LJII()) == null || strLJII.length() == 0) {
                                strLJII = "过去 24 小时内，你有 %s 个未处理的转账 / 红包，是否退出？";
                            }
                            String str3 = String.format(strLJII, Arrays.copyOf(new Object[]{Integer.valueOf(i)}, 1));
                            Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
                            imBottomSheetDeleteDialog.setTitleText(str3);
                            if (!IMDeleteSessionTipsExpr.LIZLLL().LJIIIIZZ() || (strLJFF = IMDeleteSessionTipsExpr.LIZLLL().LJFF()) == null || strLJFF.length() == 0) {
                                strLJFF = "删除并退出";
                            }
                            imBottomSheetDeleteDialog.setConfirmText(strLJFF);
                            imBottomSheetDeleteDialog.setCancelText(IMDeleteSessionTipsExpr.LIZIZ());
                        } else {
                            if (!IMDeleteSessionTipsExpr.LIZLLL().LJIIIIZZ() || (strLJI = IMDeleteSessionTipsExpr.LIZLLL().LJI()) == null || strLJI.length() == 0) {
                                strLJI = "过去 24 小时内，你有 %s 个未处理的转账 / 红包，是否删除聊天？";
                            }
                            String str4 = String.format(strLJI, Arrays.copyOf(new Object[]{Integer.valueOf(i)}, 1));
                            Intrinsics.checkNotNullExpressionValue(str4, "format(...)");
                            imBottomSheetDeleteDialog.setTitleText(str4);
                            if (!IMDeleteSessionTipsExpr.LIZLLL().LJIIIIZZ() || (strLJ = IMDeleteSessionTipsExpr.LIZLLL().LJ()) == null || strLJ.length() == 0) {
                                strLJ = "删除并清空聊天";
                            }
                            imBottomSheetDeleteDialog.setConfirmText(strLJ);
                            imBottomSheetDeleteDialog.setCancelText(IMDeleteSessionTipsExpr.LIZIZ());
                        }
                        imBottomSheetDeleteDialog.setClickListener(onClickListener);
                        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(imBottomSheetDeleteDialog, new DialogInterface.OnDismissListener() { // from class: X.0vej
                            @Override // android.content.DialogInterface.OnDismissListener
                            public final void onDismiss(DialogInterface dialogInterface) {
                            }
                        });
                        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(imBottomSheetDeleteDialog);
                        C1754740vef c1754740vef = C1754740vef.LIZ;
                        String str5 = conversationId;
                        Pair[] pairArr = new Pair[3];
                        if (conversationLJII != null && conversationLJII.isGroupChat() && !z) {
                            str = "3";
                        } else {
                            str = "2";
                        }
                        pairArr[0] = TuplesKt.to("show_rank", str);
                        pairArr[1] = TuplesKt.to("delete_from", "popup_double_confirm");
                        pairArr[2] = TuplesKt.to("delete_status", "unclaimed_amount");
                        Map mapMapOf = MapsKt__MapsKt.mapOf(pairArr);
                        c1754740vef.getClass();
                        C1754740vef.LJI(str5, mapMapOf);
                    } else {
                        Function1<Integer, Unit> function13 = function1;
                        if (function13 != null) {
                            function13.invoke(Integer.valueOf(i));
                            return null;
                        }
                    }
                } else {
                    Function1<Integer, Unit> function14 = function1;
                    if (function14 != null) {
                        function14.invoke(Integer.valueOf(i));
                        return null;
                    }
                }
                return null;
            }
        }, Task.UI_THREAD_EXECUTOR);
    }

    public static void LIZLLL(Context context, String str, String str2, int i, Function0 function0) {
        LIZJ(context, i, null, str, str2, function0);
    }

    public static void LIZJ(Context context, int i, String str, final String str2, final String str3, Function0 function0) {
        String string;
        String string2;
        String strLIZJ;
        if (context != null) {
            final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            ACListenerS247S0200000_12 aCListenerS247S0200000_12 = new ACListenerS247S0200000_12(atomicBoolean, function0, 7);
            ImBottomSheetDeleteDialog imBottomSheetDeleteDialog = new ImBottomSheetDeleteDialog(context);
            if (i != 0) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i != 5) {
                                if (i != 7) {
                                    if (i == 8) {
                                        if (IMRecoverMsgDeleteExp.LIZ()) {
                                            strLIZJ = C1740710vI2.LIZJ().getString(R.string.__res_0x7f113d65);
                                            Intrinsics.checkNotNull(strLIZJ);
                                        } else {
                                            strLIZJ = IMDeleteSessionTipsExpr.LIZJ();
                                        }
                                        imBottomSheetDeleteDialog.setTitleText(strLIZJ);
                                    }
                                } else {
                                    if (str == null) {
                                        str = "";
                                    }
                                    imBottomSheetDeleteDialog.setTitleText(str);
                                }
                            } else {
                                String string3 = context.getString(R.string.__res_0x7f113d69);
                                Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                                String str4 = String.format(string3, Arrays.copyOf(new Object[]{str}, 1));
                                Intrinsics.checkNotNullExpressionValue(str4, "format(...)");
                                imBottomSheetDeleteDialog.setTitleText(str4);
                            }
                        } else {
                            String string4 = context.getString(R.string.__res_0x7f113d67);
                            Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
                            String str5 = String.format(string4, Arrays.copyOf(new Object[]{str}, 1));
                            Intrinsics.checkNotNullExpressionValue(str5, "format(...)");
                            imBottomSheetDeleteDialog.setTitleText(str5);
                        }
                    } else {
                        String string5 = context.getString(R.string.__res_0x7f113d66);
                        Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
                        imBottomSheetDeleteDialog.setTitleText(string5);
                    }
                } else {
                    String string6 = context.getString(R.string.__res_0x7f113d6c);
                    Intrinsics.checkNotNullExpressionValue(string6, "getString(...)");
                    imBottomSheetDeleteDialog.setTitleText(string6);
                }
            } else {
                imBottomSheetDeleteDialog.setTitleText(IMDeleteSessionTipsExpr.LIZJ());
            }
            if (((Boolean) IMChangeDeleteSessionConfirmText.LIZ.getValue()).booleanValue()) {
                if (i != 3) {
                    if (i != 4) {
                        if (i != 5) {
                            if (!IMDeleteSessionTipsExpr.LIZLLL().LJIIIIZZ() || (string2 = IMDeleteSessionTipsExpr.LIZLLL().LIZJ()) == null || string2.length() == 0) {
                                string2 = C1740710vI2.LIZJ().getString(R.string.__res_0x7f113d64);
                            }
                            imBottomSheetDeleteDialog.setConfirmText(string2);
                        } else {
                            String string7 = context.getString(R.string.__res_0x7f113d63);
                            Intrinsics.checkNotNullExpressionValue(string7, "getString(...)");
                            imBottomSheetDeleteDialog.setConfirmText(string7);
                        }
                    } else {
                        String string8 = context.getString(R.string.__res_0x7f113d63);
                        Intrinsics.checkNotNullExpressionValue(string8, "getString(...)");
                        imBottomSheetDeleteDialog.setConfirmText(string8);
                    }
                } else {
                    String string9 = context.getString(R.string.__res_0x7f113d63);
                    Intrinsics.checkNotNullExpressionValue(string9, "getString(...)");
                    imBottomSheetDeleteDialog.setConfirmText(string9);
                }
            } else {
                String string10 = context.getString(R.string.__res_0x7f113d63);
                Intrinsics.checkNotNullExpressionValue(string10, "getString(...)");
                imBottomSheetDeleteDialog.setConfirmText(string10);
            }
            if (!IMDeleteSessionTipsExpr.LIZLLL().LJIIIIZZ() || (string = IMDeleteSessionTipsExpr.LIZLLL().LIZ()) == null || string.length() == 0) {
                string = C1740710vI2.LIZJ().getString(R.string.__res_0x7f110cca);
            }
            imBottomSheetDeleteDialog.setCancelText(string);
            imBottomSheetDeleteDialog.setClickListener(aCListenerS247S0200000_12);
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(imBottomSheetDeleteDialog, new DialogInterface.OnDismissListener() { // from class: X.0e2D
                @Override // android.content.DialogInterface.OnDismissListener
                public final void onDismiss(DialogInterface dialogInterface) {
                    String str6;
                    InterfaceC559030LpS interfaceC559030LpSLIZLLL = C1866710yZG.LIZLLL();
                    if (atomicBoolean.get()) {
                        str6 = "confirm";
                    } else {
                        str6 = "cancel";
                    }
                    C1849320y7D c1849320y7D = (C1849320y7D) interfaceC559030LpSLIZLLL;
                    c1849320y7D.LJJIFFI("event_type", str6);
                    c1849320y7D.LJJIFFI("delete_type", "chat_cell");
                    String str7 = str3;
                    String str8 = "";
                    if (str7 == null) {
                        str7 = "";
                    }
                    c1849320y7D.LJJIFFI("enter_method", str7);
                    String str9 = str2;
                    if (str9 != null) {
                        str8 = str9;
                    }
                    c1849320y7D.LJJIFFI("enter_from", str8);
                    C1866710yZG.LJFF("delete_message_confirm", c1849320y7D.builder());
                }
            });
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(imBottomSheetDeleteDialog);
            return;
        }
        function0.invoke();
    }
}
