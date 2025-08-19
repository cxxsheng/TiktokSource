package X;

import android.app.Activity;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.Lifecycle;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.utils.LiveMultiTabHandler;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.drawer.LiveDrawerContainerDialog;
import com.bytedance.android.livesdk.drawer.LiveDrawerDialog;
import com.bytedance.android.livesdk.drawer.LiveMergeDrawerDialog;
import com.bytedance.android.livesdk.drawer.LiveSingleDrawerDialog;
import com.bytedance.android.livesdk.drawer.drawerlynx.LiveDrawerLynxDialog;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.VerticalTypeInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1EL5, reason: invalid class name */
/* loaded from: classes46.dex */
public final class C1EL5 {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final boolean LIZIZ() {
        Boolean value = new SSettingKey<Boolean>() { // from class: X.0Onv
            {
                Boolean bool = Boolean.FALSE;
            }
        }.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return value.booleanValue();
    }

    @JvmStatic
    public static final void LIZ(FragmentActivity fragmentActivity) {
        FragmentManager supportFragmentManager;
        Fragment fragmentFindFragmentByTag = null;
        if ((fragmentActivity instanceof FragmentActivity) && fragmentActivity != null && (supportFragmentManager = fragmentActivity.getSupportFragmentManager()) != null) {
            fragmentFindFragmentByTag = supportFragmentManager.findFragmentByTag("LiveDrawerContainerDialog");
        }
        LiveDrawerContainerDialog liveDrawerContainerDialog = (LiveDrawerContainerDialog) fragmentFindFragmentByTag;
        if (liveDrawerContainerDialog != null && liveDrawerContainerDialog.isDialogShowing() && !liveDrawerContainerDialog.isDrawerShowing()) {
            liveDrawerContainerDialog.closeContainer();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0090 A[PHI: r2
      0x0090: PHI (r2v1 X.04R9) = (r2v0 X.04R9), (r2v7 X.04R9) binds: [B:3:0x0003, B:5:0x0015] A[DONT_GENERATE, DONT_INLINE]] */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LJFF(com.bytedance.ies.sdk.widgets.DataCenter r16) {
        /*
            r2 = 0
            r3 = r16
            if (r3 == 0) goto L90
            java.lang.String r0 = "data_room"
            java.lang.Object r1 = r3.get(r0, r2)
            com.bytedance.android.livesdkapi.depend.model.live.Room r1 = (com.bytedance.android.livesdkapi.depend.model.live.Room) r1
            java.lang.String r0 = "data_room_logger"
            java.lang.Object r2 = r3.get(r0, r2)
            X.04R9 r2 = (X.C04R9) r2
            if (r1 == 0) goto L90
            long r0 = r1.getId()
            java.lang.String r5 = java.lang.String.valueOf(r0)
        L1f:
            r11 = 0
            if (r2 == 0) goto L8d
            long r7 = r2.getDuration()
        L27:
            r16 = 0
            if (r3 == 0) goto L8b
            java.lang.String r1 = "data_room_draw_index"
            java.lang.Integer r0 = java.lang.Integer.valueOf(r16)
            java.lang.Object r0 = r3.get(r1, r0)
            java.lang.Integer r0 = (java.lang.Integer) r0
            if (r0 == 0) goto L8b
            int r6 = r0.intValue()
        L3d:
            java.lang.Class<com.bytedance.android.live.gift.IGiftServiceExternal> r0 = com.bytedance.android.live.gift.IGiftServiceExternal.class
            com.bytedance.android.live.base.IService r0 = com.bytedance.android.live.utility.ServiceManager.getService(r0)
            com.bytedance.android.live.gift.IGiftServiceExternal r0 = (com.bytedance.android.live.gift.IGiftServiceExternal) r0
            if (r0 == 0) goto L88
            long r9 = r0.getSendGiftTime()
            long r11 = r0.getSendGiftMoney()
        L4f:
            X.0r0w r1 = X.C1576360r0x.LIZ()
            if (r1 == 0) goto L83
            int r13 = r1.LJFF
            int r14 = r1.LIZ
            int r0 = r1.LIZIZ
            int r14 = r14 + r0
            int r0 = r1.LIZJ
            int r14 = r14 + r0
            int r0 = r1.LIZLLL
            int r14 = r14 + r0
            int r0 = r1.LJ
            int r14 = r14 + r0
            int r3 = r1.LJIIJ
            int r2 = r1.LJIIJJI
        L69:
            X.12iK r4 = X.C0B4Q.LIZ
            r0 = 1000(0x3e8, float:1.401E-42)
            long r0 = (long) r0
            long r7 = r7 / r0
            if (r3 <= 0) goto L81
            r15 = 1
        L72:
            if (r2 <= 0) goto L76
            r16 = 1
        L76:
            r4.getClass()
            X.12iK r4 = new X.12iK
            r4.<init>(r5, r6, r7, r9, r11, r13, r14, r15, r16)
            X.C0B4Q.LIZ = r4
            return
        L81:
            r15 = 0
            goto L72
        L83:
            r13 = 0
            r14 = 0
            r3 = 0
            r2 = 0
            goto L69
        L88:
            r9 = 0
            goto L4f
        L8b:
            r6 = 0
            goto L3d
        L8d:
            r7 = 0
            goto L27
        L90:
            java.lang.String r5 = ""
            goto L1f
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1EL5.LJFF(com.bytedance.ies.sdk.widgets.DataCenter):void");
    }

    @JvmStatic
    public static final void LIZJ(Activity activity, boolean z, Bundle args, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(args, "args");
        LIZLLL(activity, z, args, dataCenter, false);
    }

    @JvmStatic
    public static final void LIZLLL(Activity activity, boolean z, Bundle args, DataCenter dataCenter, boolean z2) {
        boolean z3;
        boolean z4;
        Room room;
        long jLongValue;
        boolean zBooleanValue;
        String str;
        Map mapMutableMapOf;
        RoomContext roomContextLIZLLL;
        LiveDrawerLynxDialog liveDrawerLynxDialog;
        Lifecycle.State state;
        DialogFragment dialogFragment;
        DialogFragment dialogFragment2;
        VerticalTypeInfo verticalTypeInfo;
        Long l;
        Boolean bool;
        Long l2;
        Long l3;
        RoomContext roomContextLIZLLL2;
        DialogFragment dialogFragment3;
        InterfaceC1162204Zt<Room> room2;
        Room value;
        Intrinsics.checkNotNullParameter(args, "args");
        if (!(activity instanceof FragmentActivity)) {
            return;
        }
        if (dataCenter != null && Intrinsics.areEqual(dataCenter.get("data_is_enter_from_preview_live_mix", (String) Boolean.FALSE), Boolean.TRUE)) {
            return;
        }
        LiveMultiTabHandler liveMultiTabHandler = LiveMultiTabHandler.LIZ;
        if (liveMultiTabHandler.LJ() && liveMultiTabHandler.LIZIZ(C04YG.LIZLLL(RoomContext.R9, dataCenter, 0L, 2))) {
            ALogger.e("LiveDrawerOpener-openDrawer", "more live to live tab intercept");
            return;
        }
        if (!args.getBoolean("LIVE_DRAW_DIALOG_OPEN_SEARCH", false) && !args.getBoolean("LIVE_DRAW_DIALOG_OPEN_HISTORY", false)) {
            z3 = false;
        } else {
            z3 = true;
        }
        C04YG c04yg = RoomContext.R9;
        RoomContext roomContextLIZLLL3 = C04YG.LIZLLL(c04yg, dataCenter, 0L, 2);
        if (roomContextLIZLLL3 != null && (room2 = roomContextLIZLLL3.getRoom()) != null && (value = room2.getValue()) != null && value.withAggregateColumn) {
            z4 = true;
        } else {
            z4 = false;
        }
        if (z4 && !args.getBoolean("drawer_feed", false) && !z3) {
            FragmentManager supportFragmentManager = ((FragmentActivity) activity).getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
            if (z) {
                if (supportFragmentManager.findFragmentByTag("LiveMergeDrawerDialog") instanceof LiveMergeDrawerDialog) {
                    DialogFragment dialogFragment4 = (DialogFragment) supportFragmentManager.findFragmentByTag("LiveMergeDrawerDialog");
                    if (dialogFragment4 != null && !dialogFragment4.isAdded()) {
                        dialogFragment4.showNow(supportFragmentManager, "LiveMergeDrawerDialog");
                        return;
                    }
                    return;
                }
                LiveMergeDrawerDialog.Companion.getClass();
                LiveMergeDrawerDialog liveMergeDrawerDialog = new LiveMergeDrawerDialog();
                liveMergeDrawerDialog.dataCenter = dataCenter;
                liveMergeDrawerDialog.showNow(supportFragmentManager, "LiveMergeDrawerDialog");
                return;
            }
            if (!(supportFragmentManager.findFragmentByTag("LiveMergeDrawerDialog") instanceof LiveMergeDrawerDialog) || (dialogFragment3 = (DialogFragment) supportFragmentManager.findFragmentByTag("LiveMergeDrawerDialog")) == null || !dialogFragment3.isAdded()) {
                return;
            }
            dialogFragment3.dismiss();
            return;
        }
        LJFF(dataCenter);
        List<DrawerLayout.DrawerListener> list = C0B3B.LIZ;
        VerticalTypeInfo verticalTypeInfo2 = null;
        RoomContext roomContextLIZLLL4 = C04YG.LIZLLL(c04yg, null, 0L, 3);
        if (roomContextLIZLLL4 != null && roomContextLIZLLL4.LLFZ() && (roomContextLIZLLL2 = C04YG.LIZLLL(c04yg, null, 0L, 3)) != null) {
            roomContextLIZLLL2.Tn1();
        }
        if (dataCenter != null) {
            Object obj = dataCenter.get("data_room");
            if (obj == null) {
                obj = null;
            }
            room = (Room) obj;
            if (room != null) {
                verticalTypeInfo2 = room.mVerticalTypeInfo;
            }
        } else {
            room = null;
        }
        long jLongValue2 = -1;
        if (verticalTypeInfo2 != null && (l3 = verticalTypeInfo2.tagId) != null) {
            jLongValue = l3.longValue();
        } else {
            jLongValue = -1;
        }
        args.putLong("tag_id", jLongValue);
        if (verticalTypeInfo2 != null && (l2 = verticalTypeInfo2.tabType) != null) {
            jLongValue2 = l2.longValue();
        }
        args.putLong("tab_type", jLongValue2);
        if (verticalTypeInfo2 != null && (bool = verticalTypeInfo2.isSubTag) != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = false;
        }
        args.putBoolean("is_sub_tag", zBooleanValue);
        String str2 = "";
        if (verticalTypeInfo2 == null || (str = verticalTypeInfo2.extra) == null) {
            str = "";
        }
        args.putString("extra_info", str);
        if (room != null && (verticalTypeInfo = room.mVerticalTypeInfo) != null && (l = verticalTypeInfo.tabType) != null && l.longValue() == 11) {
            Pair[] pairArr = new Pair[2];
            pairArr[0] = TuplesKt.to("EVENT_ORIGIN_FEATURE", "TEMAI");
            String str3 = verticalTypeInfo.eventExtra;
            if (str3 == null) {
                str3 = "";
            }
            pairArr[1] = TuplesKt.to(MiPushMessage.KEY_EXTRA, str3);
            mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        } else {
            mapMutableMapOf = null;
        }
        if (C1574705zK.LIZ.getValue().booleanValue() && !z3) {
            FragmentManager supportFragmentManager2 = ((FragmentActivity) activity).getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager2, "getSupportFragmentManager(...)");
            if (z) {
                if (C1713006gX.LIZLLL().LJ().isRecording()) {
                    ToastUtil.centerToast(R.string.__res_0x7f11ad1f);
                    return;
                }
                if (supportFragmentManager2.findFragmentByTag("LiveSingleDrawerDialog") instanceof LiveSingleDrawerDialog) {
                    DialogFragment dialogFragment5 = (DialogFragment) supportFragmentManager2.findFragmentByTag("LiveSingleDrawerDialog");
                    if (dialogFragment5 != null && !dialogFragment5.isAdded()) {
                        dialogFragment5.showNow(supportFragmentManager2, "LiveSingleDrawerDialog");
                    }
                } else {
                    LiveSingleDrawerDialog.Companion.getClass();
                    LiveSingleDrawerDialog liveSingleDrawerDialog = new LiveSingleDrawerDialog();
                    liveSingleDrawerDialog.mArgs = args;
                    liveSingleDrawerDialog.mDataCenter = dataCenter;
                    liveSingleDrawerDialog.showNow(supportFragmentManager2, "LiveSingleDrawerDialog");
                }
                String string = args.getString("pull_type");
                if (string != null) {
                    str2 = string;
                }
                C1956807el.LIZIZ(str2, mapMutableMapOf);
                return;
            }
            if (!(supportFragmentManager2.findFragmentByTag("LiveSingleDrawerDialog") instanceof LiveSingleDrawerDialog) || (dialogFragment2 = (DialogFragment) supportFragmentManager2.findFragmentByTag("LiveSingleDrawerDialog")) == null || !dialogFragment2.isAdded()) {
                return;
            }
            dialogFragment2.dismiss();
            return;
        }
        FragmentManager supportFragmentManager3 = ((FragmentActivity) activity).getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager3, "getSupportFragmentManager(...)");
        FragmentTransaction fragmentTransactionBeginTransaction = supportFragmentManager3.beginTransaction();
        Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction, "beginTransaction(...)");
        Integer value2 = C637610Osu.LIZ.getValue();
        if ((value2 == null || value2.intValue() != 0) && (roomContextLIZLLL = C04YG.LIZLLL(c04yg, dataCenter, 0L, 2)) != null && !roomContextLIZLLL.Tn1()) {
            if (z) {
                if ((supportFragmentManager3.findFragmentByTag("LiveDrawerLynxDialog") instanceof LiveDrawerLynxDialog) && !z2) {
                    Fragment fragmentFindFragmentByTag = supportFragmentManager3.findFragmentByTag("LiveDrawerLynxDialog");
                    Intrinsics.checkNotNull(fragmentFindFragmentByTag, "null cannot be cast to non-null type com.bytedance.android.livesdk.drawer.drawerlynx.LiveDrawerLynxDialog");
                    LiveDrawerLynxDialog liveDrawerLynxDialog2 = (LiveDrawerLynxDialog) fragmentFindFragmentByTag;
                    if (!liveDrawerLynxDialog2.isAdded()) {
                        fragmentTransactionBeginTransaction.add(liveDrawerLynxDialog2, "LiveDrawerLynxDialog");
                    }
                    Bundle arguments = liveDrawerLynxDialog2.getArguments();
                    if (arguments != null) {
                        arguments.putAll(args);
                    }
                    liveDrawerLynxDialog2.setMDataCenter(dataCenter);
                    try {
                        fragmentTransactionBeginTransaction.setMaxLifecycle(liveDrawerLynxDialog2, Lifecycle.State.RESUMED);
                        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.li.dra6.liv213", "opdra5", "java/lang/Exception", ProfileManager.VERSION);
                        ALogger.e("LiveDrawerOpener-findFragment", e);
                    }
                } else {
                    LiveDrawerLynxDialog.Companion.getClass();
                    LiveDrawerLynxDialog liveDrawerLynxDialog3 = new LiveDrawerLynxDialog();
                    liveDrawerLynxDialog3.setMDataCenter(dataCenter);
                    try {
                        if (!z2) {
                            state = Lifecycle.State.RESUMED;
                        } else {
                            args.putBoolean("smart_client_preload", true);
                            state = Lifecycle.State.CREATED;
                        }
                        liveDrawerLynxDialog3.setArguments(args);
                        fragmentTransactionBeginTransaction.add(liveDrawerLynxDialog3, "LiveDrawerLynxDialog");
                        fragmentTransactionBeginTransaction.setMaxLifecycle(liveDrawerLynxDialog3, state);
                        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
                    } catch (Exception e2) {
                        CatcherTrace.reportThrowable(e2, "c.b.a.li.dra6.liv213", "opdra5", "java/lang/Exception", ProfileManager.VERSION);
                        ALogger.e("LiveDrawerOpener-createFragment", e2);
                    }
                }
                args.putLong("drawer_enter_time", SystemClock.elapsedRealtime());
                String string2 = args.getString("pull_type");
                if (string2 != null) {
                    str2 = string2;
                }
                if (!z2) {
                    C1956807el.LIZIZ(str2, mapMutableMapOf);
                    return;
                }
                return;
            }
            if ((supportFragmentManager3.findFragmentByTag("LiveDrawerLynxDialog") instanceof LiveDrawerLynxDialog) && (liveDrawerLynxDialog = (LiveDrawerLynxDialog) supportFragmentManager3.findFragmentByTag("LiveDrawerLynxDialog")) != null && liveDrawerLynxDialog.isAdded()) {
                liveDrawerLynxDialog.closeDrawer();
                return;
            }
            return;
        }
        if (z) {
            if (C1713006gX.LIZLLL().LJ().isRecording()) {
                ToastUtil.centerToast(R.string.__res_0x7f11ad1f);
                return;
            }
            if (LIZIZ() && !TextUtils.equals("button", args.getString("pull_type"))) {
                ALogger.i("LiveDrawerContainerDialog", "滑动打开抽屉");
                if (supportFragmentManager3.findFragmentByTag("LiveDrawerContainerDialog") instanceof LiveDrawerContainerDialog) {
                    LiveDrawerContainerDialog liveDrawerContainerDialog = (LiveDrawerContainerDialog) supportFragmentManager3.findFragmentByTag("LiveDrawerContainerDialog");
                    if (liveDrawerContainerDialog == null || liveDrawerContainerDialog.isAdded()) {
                        return;
                    }
                    liveDrawerContainerDialog.show(activity);
                    return;
                }
                args.putLong("drawer_enter_time", SystemClock.elapsedRealtime());
                C1EL6 c1el6 = LiveDrawerContainerDialog.Companion;
                List<DrawerLayout.DrawerListener> list2 = C0B3B.LIZ;
                c1el6.getClass();
                LiveDrawerContainerDialog liveDrawerContainerDialog2 = new LiveDrawerContainerDialog();
                liveDrawerContainerDialog2.setMListeners(list2);
                liveDrawerContainerDialog2.drawerFeedArgs = args;
                liveDrawerContainerDialog2.mDataCenter = dataCenter;
                liveDrawerContainerDialog2.show(activity);
                return;
            }
            if (supportFragmentManager3.findFragmentByTag("LiveDrawerDialog") instanceof LiveDrawerDialog) {
                DialogFragment dialogFragment6 = (DialogFragment) supportFragmentManager3.findFragmentByTag("LiveDrawerDialog");
                if (dialogFragment6 != null) {
                    if (dialogFragment6.isAdded()) {
                        return;
                    } else {
                        dialogFragment6.showNow(supportFragmentManager3, "LiveDrawerDialog");
                    }
                }
            } else {
                args.putLong("drawer_enter_time", SystemClock.elapsedRealtime());
                LiveDrawerDialog.newInstance(C0B3B.LIZ, args, dataCenter).showNow(supportFragmentManager3, "LiveDrawerDialog");
            }
            String string3 = args.getString("pull_type");
            if (string3 != null) {
                str2 = string3;
            }
            C1956807el.LIZIZ(str2, mapMutableMapOf);
            return;
        }
        if ((supportFragmentManager3.findFragmentByTag("LiveDrawerDialog") instanceof LiveDrawerDialog) && (dialogFragment = (DialogFragment) supportFragmentManager3.findFragmentByTag("LiveDrawerDialog")) != null && dialogFragment.isAdded()) {
            dialogFragment.dismiss();
        }
    }
}
