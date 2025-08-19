package X;

import Y.ACListenerS258S0200000_36;
import Y.ACListenerS531S0100000_2;
import Y.ACListenerS541S0100000_13;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.dialog.alert.ButtonStyleController;
import com.bytedance.dux.dialog.alert.DuxAlertDialogBuilder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.group.impl.business.create.api.CreateGroupApi;
import com.ss.android.ugc.aweme.im.group.impl.business.create.publc.NotMeetCreatePublicGroupConditionsDialog;
import com.ss.android.ugc.aweme.im.group.impl.business.create.publc.PublicGroupCreateActivity;
import com.ss.android.ugc.aweme.im.group.impl.business.create.publc.PublicGroupCreateRouteAction;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.model.DialogMobEventModel;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.model.GroupActionCheckCreateRulePopup;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.model.GroupActionCheckResponse;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.model.GroupActiveFilterPopupModel;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.ALambdaS310S0300000_36;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsJVMKt;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* renamed from: X.0xhH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1833240xhH {
    @JvmStatic
    public static void LIZJ(Bundle params) {
        C1833230xhG.LIZ(params, "check_source");
        C1833230xhG.LIZ(params, "group_type");
        C1833230xhG.LIZ(params, "float_mode");
        Intrinsics.checkNotNullParameter(params, "params");
        if (params.containsKey("height_bias") && (params.get("height_bias") instanceof String)) {
            String string = params.getString("height_bias");
            params.remove("height_bias");
            if (string != null) {
                try {
                    Float floatOrNull = StringsKt__StringNumberConversionsJVMKt.toFloatOrNull(string);
                    if (floatOrNull != null) {
                        params.putFloat("height_bias", floatOrNull.floatValue());
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.gr.im.ope1.sc.fra1.OpenGroupHelper", "cor2partytfl", "java/lang/Throwable", ProfileManager.VERSION);
                    IMLog2.LJFF(IMModuleTag.GROUP_CREATE, th);
                }
            }
        }
        C1833230xhG.LIZ(params, "enter_chat_on_create");
        if (params.containsKey("start_time") && (params.get("start_time") instanceof String)) {
            String string2 = params.getString("start_time");
            params.remove("start_time");
            if (string2 != null) {
                try {
                    Long longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(string2);
                    if (longOrNull != null) {
                        params.putLong("start_time", longOrNull.longValue());
                    }
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.i.gr.im.ope1.sc.fra1.OpenGroupHelper", "cor2partytlon", "java/lang/Throwable", ProfileManager.VERSION);
                    IMLog2.LJFF(IMModuleTag.GROUP_CREATE, th2);
                }
            }
        }
    }

    public static String LIZ(Bundle bundle, String str) {
        if (str != null && bundle.getInt("float_mode", 0) == 1) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append("&float_mode=1");
            return StringBuilderCache.release(sb);
        }
        return str;
    }

    @JvmStatic
    public static void LIZLLL(Context context, Bundle bundle, GroupActionCheckResponse groupActionCheckResponse) {
        Intent intent = new Intent(context, (Class<?>) PublicGroupCreateActivity.class);
        if (groupActionCheckResponse != null) {
            String strValueOf = String.valueOf(System.currentTimeMillis());
            bundle.putString("key_preload", strValueOf);
            HashMap<String, GroupActionCheckResponse> map = C1832610xgG.LIZ;
            map.clear();
            map.put(strValueOf, groupActionCheckResponse);
        }
        intent.putExtras(bundle);
        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
    }

    @JvmStatic
    public static void LJ(Context context, Bundle params, SingleObserver singleObserver) {
        int i;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        LIZJ(params);
        int i2 = params.getInt("check_source", 4);
        if (C0FQE.LIZIZ().getOnlyCreateServiceGroup()) {
            i = 1900;
        } else {
            i = 1000;
        }
        LIZIZ(context, params, i2, params.getInt("group_type", i), singleObserver);
    }

    @JvmStatic
    public static void LJI(Context context, String str, String str2) {
        Intrinsics.checkNotNullParameter(context, "context");
        DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(context);
        if (str == null) {
            str = C817760Vvn.LJFF(R.string.__res_0x7f114712);
        }
        duxAlertDialogBuilder.title(str);
        if (str2 == null) {
            str2 = "";
        }
        duxAlertDialogBuilder.message(str2);
        duxAlertDialogBuilder.LJIIL(R.string.__res_0x7f114711, new DialogInterface.OnClickListener() { // from class: X.0xhL
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                if (dialogInterface != null) {
                    dialogInterface.dismiss();
                }
            }
        }, ButtonStyleController.TextColorType.TextReverse);
        duxAlertDialogBuilder.LJII(R.string.__res_0x7f114713, new ACListenerS531S0100000_2(context, 22));
        duxAlertDialogBuilder.show();
    }

    @JvmStatic
    public static boolean LJFF(Context context, Bundle param, GroupActionCheckResponse response) {
        Integer numLJI;
        FragmentActivity fragmentActivity;
        FragmentManager supportFragmentManager;
        GroupActiveFilterPopupModel groupActiveFilterPopupModelLIZ;
        C0FWC c0fwcLJ;
        String strLIZ;
        String strLJFF;
        String strLJFF2;
        String strLIZ2;
        C562710LvO c562710LvOLJFF;
        String strLIZ3;
        String strLIZ4;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(param, "param");
        Intrinsics.checkNotNullParameter(response, "response");
        Integer numLJJLIIIJLJLI = response.LJJLIIIJLJLI();
        if (numLJJLIIIJLJLI != null && numLJJLIIIJLJLI.intValue() == 2 && response.LJJLJ() != null) {
            C562720LvP c562720LvPLJJLJ = response.LJJLJ();
            List<C03U3> listLIZ = null;
            Map<String, String> mapLIZIZ = null;
            Map<String, String> mapLIZIZ2 = null;
            listLIZ = null;
            if (c562720LvPLJJLJ != null) {
                numLJI = c562720LvPLJJLJ.LJI();
            } else {
                numLJI = null;
            }
            if (numLJI != null && numLJI.intValue() == 5) {
                C562720LvP c562720LvPLJJLJ2 = response.LJJLJ();
                if (c562720LvPLJJLJ2 != null && c562720LvPLJJLJ2.LIZJ() != null && response.LJJLIIJ() != null) {
                    C562720LvP c562720LvPLJJLJ3 = response.LJJLJ();
                    Intrinsics.checkNotNull(c562720LvPLJJLJ3);
                    GroupActionCheckCreateRulePopup groupActionCheckCreateRulePopupLIZJ = c562720LvPLJJLJ3.LIZJ();
                    Intrinsics.checkNotNull(groupActionCheckCreateRulePopupLIZJ);
                    LJI(context, groupActionCheckCreateRulePopupLIZJ.LIZIZ(), groupActionCheckCreateRulePopupLIZJ.LIZ());
                    return true;
                }
            } else if (numLJI != null) {
                if (numLJI.intValue() == 2) {
                    C562720LvP c562720LvPLJJLJ4 = response.LJJLJ();
                    if (c562720LvPLJJLJ4 != null && (c562710LvOLJFF = c562720LvPLJJLJ4.LJFF()) != null) {
                        PublicGroupCreateRouteAction.Companion.getClass();
                        DialogMobEventModel dialogMobEventModelLIZJ = c562710LvOLJFF.LIZJ();
                        if (dialogMobEventModelLIZJ != null) {
                            strLIZ3 = dialogMobEventModelLIZJ.LIZ();
                        } else {
                            strLIZ3 = null;
                        }
                        if (C1748690vUu.LIZ(strLIZ3)) {
                            DialogMobEventModel dialogMobEventModelLIZJ2 = c562710LvOLJFF.LIZJ();
                            if (dialogMobEventModelLIZJ2 != null) {
                                strLIZ4 = dialogMobEventModelLIZJ2.LIZ();
                            } else {
                                strLIZ4 = null;
                            }
                            DialogMobEventModel dialogMobEventModelLIZJ3 = c562710LvOLJFF.LIZJ();
                            if (dialogMobEventModelLIZJ3 != null) {
                                mapLIZIZ = dialogMobEventModelLIZJ3.LIZIZ();
                            }
                            C1866710yZG.LJFF(strLIZ4, mapLIZIZ);
                        }
                        DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(context);
                        String strLJ = c562710LvOLJFF.LJ();
                        if (strLJ == null) {
                            strLJ = C817760Vvn.LJFF(R.string.__res_0x7f114712);
                        }
                        duxAlertDialogBuilder.title(strLJ);
                        String strLIZLLL = c562710LvOLJFF.LIZLLL();
                        if (strLIZLLL == null) {
                            strLIZLLL = C817760Vvn.LJFF(R.string.__res_0x7f113de5);
                        }
                        duxAlertDialogBuilder.message(strLIZLLL);
                        duxAlertDialogBuilder.verticalButton();
                        duxAlertDialogBuilder.LJIIL(R.string.__res_0x7f114711, new ACListenerS541S0100000_13(c562710LvOLJFF, 3), ButtonStyleController.TextColorType.TextReverse);
                        duxAlertDialogBuilder.show();
                        return true;
                    }
                } else if (numLJI.intValue() == 6) {
                    C562720LvP c562720LvPLJJLJ5 = response.LJJLJ();
                    if (c562720LvPLJJLJ5 != null && (c0fwcLJ = c562720LvPLJJLJ5.LJ()) != null) {
                        PublicGroupCreateRouteAction.Companion.getClass();
                        DialogMobEventModel dialogMobEventModelLIZJ4 = c0fwcLJ.LIZJ();
                        if (dialogMobEventModelLIZJ4 != null) {
                            strLIZ = dialogMobEventModelLIZJ4.LIZ();
                        } else {
                            strLIZ = null;
                        }
                        if (C1748690vUu.LIZ(strLIZ)) {
                            DialogMobEventModel dialogMobEventModelLIZJ5 = c0fwcLJ.LIZJ();
                            if (dialogMobEventModelLIZJ5 != null) {
                                strLIZ2 = dialogMobEventModelLIZJ5.LIZ();
                            } else {
                                strLIZ2 = null;
                            }
                            DialogMobEventModel dialogMobEventModelLIZJ6 = c0fwcLJ.LIZJ();
                            if (dialogMobEventModelLIZJ6 != null) {
                                mapLIZIZ2 = dialogMobEventModelLIZJ6.LIZIZ();
                            }
                            C1866710yZG.LJFF(strLIZ2, mapLIZIZ2);
                        }
                        C0FWD c0fwdLIZ = c0fwcLJ.LIZ(1);
                        C0FWD c0fwdLIZ2 = c0fwcLJ.LIZ(0);
                        DuxAlertDialogBuilder duxAlertDialogBuilder2 = new DuxAlertDialogBuilder(context);
                        String strLJ2 = c0fwcLJ.LJ();
                        if (strLJ2 == null) {
                            strLJ2 = C817760Vvn.LJFF(R.string.__res_0x7f114712);
                        }
                        duxAlertDialogBuilder2.title(strLJ2);
                        String strLIZLLL2 = c0fwcLJ.LIZLLL();
                        if (strLIZLLL2 == null) {
                            strLIZLLL2 = C817760Vvn.LJFF(R.string.__res_0x7f114714);
                        }
                        duxAlertDialogBuilder2.message(strLIZLLL2);
                        if (c0fwdLIZ == null || (strLJFF = c0fwdLIZ.LIZLLL()) == null) {
                            strLJFF = C817760Vvn.LJFF(R.string.__res_0x7f114711);
                        }
                        Intrinsics.checkNotNull(strLJFF);
                        duxAlertDialogBuilder2.positiveButton(strLJFF, new ACListenerS258S0200000_36(c0fwdLIZ, param, 1), ButtonStyleController.TextColorType.TextReverse);
                        if (c0fwdLIZ2 == null || (strLJFF2 = c0fwdLIZ2.LIZLLL()) == null) {
                            strLJFF2 = C817760Vvn.LJFF(R.string.__res_0x7f114921);
                        }
                        Intrinsics.checkNotNull(strLJFF2);
                        duxAlertDialogBuilder2.LJIIJ(strLJFF2, new ACListenerS258S0200000_36(c0fwdLIZ2, param, 2), ButtonStyleController.TextColorType.TextReverse2);
                        duxAlertDialogBuilder2.show();
                        return true;
                    }
                } else if (numLJI.intValue() == 7) {
                    C562720LvP c562720LvPLJJLJ6 = response.LJJLJ();
                    if (c562720LvPLJJLJ6 != null && (groupActiveFilterPopupModelLIZ = c562720LvPLJJLJ6.LIZ()) != null) {
                        listLIZ = groupActiveFilterPopupModelLIZ.LIZ();
                    }
                    if (C1748690vUu.LIZIZ(listLIZ)) {
                        C562720LvP c562720LvPLJJLJ7 = response.LJJLJ();
                        if (c562720LvPLJJLJ7 != null && c562720LvPLJJLJ7.LIZ() != null) {
                            C05IB c05ib = NotMeetCreatePublicGroupConditionsDialog.Companion;
                            C562720LvP c562720LvPLJJLJ8 = response.LJJLJ();
                            Intrinsics.checkNotNull(c562720LvPLJJLJ8);
                            GroupActiveFilterPopupModel info = c562720LvPLJJLJ8.LIZ();
                            Intrinsics.checkNotNull(info);
                            int i = param.getInt("float_mode", 0);
                            ALambdaS310S0300000_36 aLambdaS310S0300000_36 = new ALambdaS310S0300000_36(param, response, context, 23);
                            c05ib.getClass();
                            Intrinsics.checkNotNullParameter(info, "info");
                            if (context instanceof FragmentActivity) {
                                supportFragmentManager = ((FragmentActivity) context).getSupportFragmentManager();
                            } else {
                                Activity validTopActivity = ActivityStack.getValidTopActivity();
                                if ((validTopActivity instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) validTopActivity) != null) {
                                    supportFragmentManager = fragmentActivity.getSupportFragmentManager();
                                }
                            }
                            if (supportFragmentManager != null) {
                                NotMeetCreatePublicGroupConditionsDialog notMeetCreatePublicGroupConditionsDialog = new NotMeetCreatePublicGroupConditionsDialog();
                                Bundle bundle = new Bundle();
                                bundle.putParcelable("key_info", info);
                                bundle.putInt("float_mode", i);
                                notMeetCreatePublicGroupConditionsDialog.setArguments(bundle);
                                notMeetCreatePublicGroupConditionsDialog.openPublicGroupPageAction = aLambdaS310S0300000_36;
                                notMeetCreatePublicGroupConditionsDialog.show(supportFragmentManager, "NotMeetCreatePublicGroupConditionsDialog");
                            }
                        }
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @JvmStatic
    public static void LIZIZ(final Context context, final Bundle bundle, int i, int i2, final SingleObserver singleObserver) {
        CreateGroupApi.LIZ.getClass();
        Single.fromObservable(CreateGroupApi.Companion.LIZ().getGroupActionCheck(1, Integer.valueOf(i), Integer.valueOf(i2), null, null, null)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SingleObserver<GroupActionCheckResponse>() { // from class: X.0xh2
            @Override // io.reactivex.SingleObserver
            public final void onSubscribe(Disposable d) {
                Intrinsics.checkNotNullParameter(d, "d");
                SingleObserver<Unit> singleObserver2 = singleObserver;
                if (singleObserver2 != null) {
                    singleObserver2.onSubscribe(d);
                }
            }

            @Override // io.reactivex.SingleObserver
            public final void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
                SingleObserver<Unit> singleObserver2 = singleObserver;
                if (singleObserver2 != null) {
                    singleObserver2.onError(e);
                }
                IMLog2.LIZJ(IMModuleTag.GROUP_CREATE, e.toString());
                C1833240xhH c1833240xhH = PublicGroupCreateRouteAction.Companion;
                Context context2 = context;
                Bundle bundle2 = bundle;
                c1833240xhH.getClass();
                C1833240xhH.LIZLLL(context2, bundle2, null);
            }

            @Override // io.reactivex.SingleObserver
            public final void onSuccess(GroupActionCheckResponse groupActionCheckResponse) {
                GroupActionCheckResponse response = groupActionCheckResponse;
                Intrinsics.checkNotNullParameter(response, "response");
                SingleObserver<Unit> singleObserver2 = singleObserver;
                if (singleObserver2 != null) {
                    singleObserver2.onSuccess(Unit.INSTANCE);
                }
                if (response.LJJLIIJ() != null) {
                    C1383105Ms.LIZ = response.LJJLIIJ();
                }
                C1833240xhH c1833240xhH = PublicGroupCreateRouteAction.Companion;
                Context context2 = context;
                Bundle bundle2 = bundle;
                c1833240xhH.getClass();
                if (!C1833240xhH.LJFF(context2, bundle2, response)) {
                    C1833240xhH.LIZLLL(context, bundle, response);
                }
            }
        });
    }
}
