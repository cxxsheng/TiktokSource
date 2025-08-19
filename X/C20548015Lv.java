package X;

import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import androidx.core.content.res.ResourcesCompat;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.abtest.IMFireWidgetGuideSetting;
import com.ss.android.ugc.aweme.im.business.chat.feature.continueschat.dialog.openpush.FireWidgetGuideFrequencyConfig;
import com.ss.android.ugc.aweme.im.business.chat.feature.continueschat.dialog.openpush.IMFriendWidgetGuideDialog;
import com.ss.android.ugc.aweme.im.business.desktopfriendpage.IMWidgetManager;
import com.ss.android.ugc.aweme.im.business.desktopfriendpage.utils.IMResManager;
import com.ss.android.ugc.aweme.im.compatible.ChatRoomKevaConfig;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMContinuesChatPushGuideLocalSetting;
import com.ss.android.ugc.aweme.im.sdk.chat.SingleSessionInfo;
import com.ss.android.ugc.aweme.im.sdk.module.widget.utils.ResFetchScene;
import com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.PushGuideScene;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.streak.constant.StreakState;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import org.json.JSONObject;

/* renamed from: X.15Lv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20548015Lv {
    public static boolean LIZIZ(SingleSessionInfo singleSessionInfo) {
        IMUser fromUser;
        C1740710vI2.LJIIIZ();
        if (singleSessionInfo != null && (fromUser = singleSessionInfo.getFromUser()) != null && fromUser.getFollowStatus() == 2) {
            IMWidgetManager iMWidgetManager = IMWidgetManager.LIZ;
            if (IMWidgetManager.LJFF(C1740710vI2.LIZJ()).length == 0 && C1755000vf5.LIZIZ(singleSessionInfo.getConversationId()) && C20553215Nv.LIZIZ.LJIJJ(singleSessionInfo.getConversationId()) == StreakState.LIGHT) {
                ChatRoomKevaConfig.Companion.getClass();
                FireWidgetGuideFrequencyConfig fireWidgetDialogFrequency = C20548215Lx.LIZ().getFireWidgetDialogFrequency();
                if (fireWidgetDialogFrequency != null) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    List<FireWidgetGuideFrequencyConfig.ItemConfig> showFQ = fireWidgetDialogFrequency.getShowFQ();
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : showFQ) {
                        FireWidgetGuideFrequencyConfig.ItemConfig itemConfig = (FireWidgetGuideFrequencyConfig.ItemConfig) obj;
                        if (itemConfig.getTime() >= jCurrentTimeMillis - 86400000 && Intrinsics.areEqual(itemConfig.getConversationId(), singleSessionInfo.getConversationId())) {
                            arrayList.add(obj);
                        }
                    }
                    int size = arrayList.size();
                    if (size >= 1) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("single con 24hour count ");
                        sb.append(size);
                        IMLog.i(StringBuilderCache.release(sb));
                        return false;
                    }
                    List<FireWidgetGuideFrequencyConfig.ItemConfig> showFQ2 = fireWidgetDialogFrequency.getShowFQ();
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj2 : showFQ2) {
                        if (((FireWidgetGuideFrequencyConfig.ItemConfig) obj2).getTime() >= jCurrentTimeMillis - 86400000) {
                            arrayList2.add(obj2);
                        }
                    }
                    ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
                    Iterator it = arrayList2.iterator();
                    while (it.hasNext()) {
                        arrayList3.add(((FireWidgetGuideFrequencyConfig.ItemConfig) it.next()).getConversationId());
                    }
                    int size2 = CollectionsKt___CollectionsKt.toSet(arrayList3).size();
                    if (size2 >= IMFireWidgetGuideSetting.LIZ().LIZJ()) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("all con 24hour count ");
                        sb2.append(size2);
                        IMLog.i(StringBuilderCache.release(sb2));
                        return false;
                    }
                    List<FireWidgetGuideFrequencyConfig.ItemConfig> showFQ3 = fireWidgetDialogFrequency.getShowFQ();
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("single all show count: ");
                    sb3.append(showFQ3.size());
                    IMLog.i(StringBuilderCache.release(sb3));
                    List<FireWidgetGuideFrequencyConfig.ItemConfig> clickFQ = fireWidgetDialogFrequency.getClickFQ();
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("single click all show count: ");
                    sb4.append(clickFQ.size());
                    IMLog.i(StringBuilderCache.release(sb4));
                    if (showFQ3.size() - clickFQ.size() >= IMFireWidgetGuideSetting.LIZ().LIZ()) {
                        Iterator<T> it2 = showFQ3.iterator();
                        if (it2.hasNext()) {
                            long time = ((FireWidgetGuideFrequencyConfig.ItemConfig) it2.next()).getTime();
                            while (it2.hasNext()) {
                                long time2 = ((FireWidgetGuideFrequencyConfig.ItemConfig) it2.next()).getTime();
                                if (time < time2) {
                                    time = time2;
                                }
                            }
                            int iLIZIZ = IMFireWidgetGuideSetting.LIZ().LIZIZ();
                            StringBuilder sb5 = new StringBuilder("single all show count:");
                            sb5.append(showFQ3.size());
                            sb5.append(", passed time: $");
                            long j = jCurrentTimeMillis - time;
                            sb5.append(((j / 1000) / 60.0f) / 60);
                            IMLog.i(sb5.toString());
                            if (j <= iLIZIZ * 86400000) {
                                IMLog.i("in exitDay");
                                return false;
                            }
                            IMLog.i("clickFQ clear");
                            fireWidgetDialogFrequency.getShowFQ().clear();
                            fireWidgetDialogFrequency.getClickFQ().clear();
                            ChatRoomKevaConfig.Companion.getClass();
                            C20548215Lx.LIZ().setFireWidgetDialogFrequency(fireWidgetDialogFrequency);
                            return true;
                        }
                        throw new NoSuchElementException();
                    }
                }
                return true;
            }
            return false;
        }
        return false;
    }

    public static void LIZJ(boolean z, SingleSessionInfo singleSessionInfo) {
        if (singleSessionInfo == null) {
            return;
        }
        C20548215Lx c20548215Lx = ChatRoomKevaConfig.Companion;
        c20548215Lx.getClass();
        FireWidgetGuideFrequencyConfig fireWidgetDialogFrequency = C20548215Lx.LIZ().getFireWidgetDialogFrequency();
        if (fireWidgetDialogFrequency == null) {
            fireWidgetDialogFrequency = new FireWidgetGuideFrequencyConfig();
        }
        FireWidgetGuideFrequencyConfig.ItemConfig itemConfig = new FireWidgetGuideFrequencyConfig.ItemConfig(singleSessionInfo.getConversationId(), System.currentTimeMillis());
        if (z) {
            fireWidgetDialogFrequency.getClickFQ().add(itemConfig);
        } else {
            fireWidgetDialogFrequency.getShowFQ().add(itemConfig);
        }
        c20548215Lx.getClass();
        C20548215Lx.LIZ().setFireWidgetDialogFrequency(fireWidgetDialogFrequency);
    }

    public static IMFriendWidgetGuideDialog LIZLLL(Activity activity, LifecycleOwner lifecycleOwner, SingleSessionInfo singleSessionInfo) {
        Unit unit;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(singleSessionInfo, "singleSessionInfo");
        IMResManager iMResManager = IMResManager.LIZ;
        ResFetchScene scene = ResFetchScene.WIDGET;
        iMResManager.getClass();
        Intrinsics.checkNotNullParameter(scene, "scene");
        try {
            C20548315Ly c20548315Ly = (C20548315Ly) IMResManager.LIZJ().get(scene.getValue());
            if (c20548315Ly != null) {
                File file = new File(C1738690vEm.LIZ() + c20548315Ly.LIZ());
                if (file.exists()) {
                    file.setLastModified(System.currentTimeMillis());
                    IMLog.i("markResUsed " + scene + ' ' + file.getAbsolutePath());
                }
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            Result.m1866constructorimpl(unit);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.bu.desktopfriendpage.ut.imr3", "markResUsed", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        if (((C1748360vUN) IMContinuesChatPushGuideLocalSetting.LIZIZ.getValue()).LJFF()) {
            IMFriendWidgetGuideDialog.Companion.getClass();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("widget_type", "friend_message_widget");
            CommonExtKt.LJJL(jSONObject, null);
            C1866710yZG.LJI("show_im_widget_guide_page", jSONObject);
            IMFriendWidgetGuideDialog iMFriendWidgetGuideDialog = new IMFriendWidgetGuideDialog(activity, lifecycleOwner, singleSessionInfo);
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(iMFriendWidgetGuideDialog);
            C14UL.LIZJ(PushGuideScene.CHAT);
            IMResManager iMResManager2 = IMResManager.LIZ;
            ResFetchScene resFetchScene = ResFetchScene.WIDGET;
            iMResManager2.getClass();
            IMResManager.LIZ(resFetchScene);
            return iMFriendWidgetGuideDialog;
        }
        if (singleSessionInfo.getEnterFrom() == 3 && LIZIZ(singleSessionInfo)) {
            PushGuideScene pushGuideScene = PushGuideScene.CHAT;
            if (C14UL.LIZ(pushGuideScene)) {
                IMLog iMLog = IMLog.LIZ;
                IMResManager iMResManager3 = IMResManager.LIZ;
                ResFetchScene resFetchScene2 = ResFetchScene.WIDGET;
                iMResManager3.getClass();
                if (IMResManager.LIZLLL(resFetchScene2)) {
                    IMFriendWidgetGuideDialog.Companion.getClass();
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("widget_type", "friend_message_widget");
                    CommonExtKt.LJJL(jSONObject2, null);
                    C1866710yZG.LJI("show_im_widget_guide_page", jSONObject2);
                    IMFriendWidgetGuideDialog iMFriendWidgetGuideDialog2 = new IMFriendWidgetGuideDialog(activity, lifecycleOwner, singleSessionInfo);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(iMFriendWidgetGuideDialog2);
                    C14UL.LIZJ(pushGuideScene);
                    IMResManager.LIZ(resFetchScene2);
                    return iMFriendWidgetGuideDialog2;
                }
                IMResManager.LIZ(resFetchScene2);
                return null;
            }
        }
        IMLog iMLog2 = IMLog.LIZ;
        return null;
    }

    public static Bitmap LIZ(float f, int i, int i2, boolean z) {
        Typeface font;
        int i3 = 0;
        String strValueOf = String.valueOf(RangesKt___RangesKt.coerceAtLeast(0, RangesKt___RangesKt.coerceAtMost(i, i2)));
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        try {
            font = ResourcesCompat.getFont(C1740710vI2.LIZJ(), R.font.__res_0x7f090024);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.fea.con47.di.openpush.fri18", "bucha3daybit", "java/lang/Exception", ProfileManager.VERSION);
            font = Typeface.DEFAULT;
        }
        paint.setTypeface(font);
        paint.setColor(-1);
        paint.setTextSize(f);
        paint.setLetterSpacing(0.05f);
        if (z) {
            paint.setShadowLayer(1.0f, 0.0f, 2.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#59000000"));
        }
        Rect rect = new Rect();
        paint.getTextBounds(strValueOf, 0, strValueOf.length(), rect);
        int iWidth = rect.width();
        int iHeight = rect.height();
        if (z) {
            i3 = 2;
        }
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(iWidth, iHeight + i3, Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
        new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap).drawText(strValueOf, -rect.left, -rect.top, paint);
        return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
    }
}
