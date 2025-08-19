package X;

import android.appwidget.AppWidgetManager;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.widget.RemoteViews;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.example.ug.explore.api.widget.AppWidgetKey;
import com.example.ug.explore.api.widget.desktopguide.BaseDesktopWidgetAction;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.abtest.ABIMWidgetContinuesChat;
import com.ss.android.ugc.aweme.im.abtest.IMFireWidgetGuideSetting;
import com.ss.android.ugc.aweme.im.abtest.ImWidgetFriendExperiment;
import com.ss.android.ugc.aweme.im.business.desktopfriendpage.FriendWidgetInfoManager;
import com.ss.android.ugc.aweme.im.business.desktopfriendpage.IMWidgetManager;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.Arrays;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LjR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C555300LjR extends BaseDesktopWidgetAction {
    public static final C555300LjR f = new C555300LjR();
    public static final C555280LjP g = new C398180Fcb() { // from class: X.0LjP
        {
            C555300LjR c555300LjR = C555300LjR.f;
        }

        @Override // X.C398180Fcb, X.InterfaceC464590I3q
        public final void LJIIJJI(Context context, Bundle bundle) {
            Intrinsics.checkNotNullParameter(context, "context");
            IMLog.i("IMFriendsWidgetProvider", "onDisabled");
            IMWidgetManager iMWidgetManager = IMWidgetManager.LIZ;
            IMWidgetManager.LIZLLL().LJIIL(0, true);
            IMWidgetManager.LJII();
        }

        @Override // X.C398180Fcb, X.InterfaceC464590I3q
        public final void onReceive(Context context, Intent intent) {
            String str;
            Integer numFirstOrNull;
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(intent, "intent");
            C383510Eu2.LIZIZ(context, intent);
            IMWidgetManager iMWidgetManager = IMWidgetManager.LIZ;
            String stringExtra = intent.getStringExtra("im_widget_update_source");
            if (Intrinsics.areEqual(intent.getAction(), "android.appwidget.action.APPWIDGET_UPDATE") && Intrinsics.areEqual(stringExtra, "im_ka_update_widget")) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onWidgetReceiveBroadcast period update widget:");
                sb.append(stringExtra);
                IMLog.i(StringBuilderCache.release(sb));
                C555240LjL c555240LjL = IMWidgetManager.LJI;
                if (c555240LjL.LIZ("ka_last_update")) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(stringExtra);
                    sb2.append("_network");
                    iMWidgetManager.LIZIZ(StringBuilderCache.release(sb2));
                    c555240LjL.LIZJ("ka_last_update");
                    return;
                }
                FriendWidgetInfoManager friendWidgetInfoManagerLIZLLL = IMWidgetManager.LIZLLL();
                friendWidgetInfoManagerLIZLLL.getClass();
                int[] iArrLJIIIIZZ = FriendWidgetInfoManager.LJIIIIZZ(C1740710vI2.LIZJ());
                if (iArrLJIIIIZZ.length <= 1) {
                    numFirstOrNull = ArraysKt___ArraysKt.firstOrNull(iArrLJIIIIZZ);
                } else {
                    if (ImWidgetFriendExperiment.LIZ()) {
                        str = friendWidgetInfoManagerLIZLLL.LIZLLL;
                    } else {
                        str = null;
                    }
                    for (int i : iArrLJIIIIZZ) {
                        String str2 = friendWidgetInfoManagerLIZLLL.LIZJ.get(Integer.valueOf(i));
                        if ((str2 == null || str2.length() == 0) && (str == null || str.length() == 0)) {
                            numFirstOrNull = Integer.valueOf(i);
                            break;
                        }
                    }
                    numFirstOrNull = ArraysKt___ArraysKt.firstOrNull(iArrLJIIIIZZ);
                }
                if (numFirstOrNull != null) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(stringExtra);
                    sb3.append("_partly");
                    iMWidgetManager.LIZJ(numFirstOrNull.intValue(), StringBuilderCache.release(sb3));
                    return;
                }
                IMWidgetManager.LJI.LIZJ("ka_last_update");
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append(stringExtra);
                sb4.append("ka_wid_is_null");
                iMWidgetManager.LIZIZ(StringBuilderCache.release(sb4));
            }
        }

        @Override // X.C398180Fcb, X.InterfaceC464590I3q
        public final void LJIIIZ(Context context, Bundle bundle, int[] widgetIds) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(widgetIds, "widgetIds");
            C383510Eu2.LIZJ(context, widgetIds);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onUpdate: ");
            sb.append(widgetIds);
            IMLog.i("IMFriendsWidgetProvider", StringBuilderCache.release(sb));
            IMWidgetManager iMWidgetManager = IMWidgetManager.LIZ;
            Intrinsics.checkNotNullExpressionValue(AppWidgetManager.getInstance(AppContextManager.INSTANCE.getApplicationContext()), "getInstance(...)");
            iMWidgetManager.LIZIZ("system_update");
        }

        @Override // X.C398180Fcb, X.InterfaceC464590I3q
        public final void LIZJ(Context context, int i, Bundle bundle) {
            Intrinsics.checkNotNullParameter(context, "context");
            super.LIZJ(context, i, bundle);
            int[] iArr = {i};
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onDeleted: ");
            String string = Arrays.toString(iArr);
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            sb.append(string);
            IMLog.i("IMFriendsWidgetProvider", StringBuilderCache.release(sb));
            IMWidgetManager iMWidgetManager = IMWidgetManager.LIZ;
            IMWidgetManager.LIZLLL().LJIIL(iArr[0], false);
            C1866710yZG.onEventV3("remove_desktop_im_widget");
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("onDeleted");
            sb2.append(iArr);
            IMLog.i(StringBuilderCache.release(sb2));
        }

        @Override // X.C398180Fcb, X.InterfaceC464590I3q
        public final void LIZIZ(Context context, Bundle bundle, int[] widgetIds) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(widgetIds, "widgetIds");
            C383510Eu2.LIZ(context, widgetIds);
            IMLog.i("IMFriendsWidgetProvider", "onEnabled");
            IMWidgetManager iMWidgetManager = IMWidgetManager.LIZ;
            if (IMFireWidgetGuideSetting.LIZ().LIZLLL() && ABIMWidgetContinuesChat.LIZJ) {
                for (int i : widgetIds) {
                    RemoteViews remoteViews = new RemoteViews(context.getPackageName(), R.layout.__res_0x7f0d0038);
                    AppWidgetManager appWidgetManager = AppWidgetManager.getInstance(context);
                    if (appWidgetManager != null) {
                        appWidgetManager.updateAppWidget(i, remoteViews);
                    }
                }
            }
            IMWidgetManager.LIZLLL().LJFF("onEnabled");
            Integer numFirstOrNull = ArraysKt___ArraysKt.firstOrNull(IMWidgetManager.LJFF(context));
            if (IMExtensionsKt.isNonNullOrEmpty(IMWidgetManager.LIZIZ) && numFirstOrNull != null) {
                int iIntValue = numFirstOrNull.intValue();
                String secUid = IMWidgetManager.LIZIZ;
                Intrinsics.checkNotNull(secUid);
                Intrinsics.checkNotNullParameter(secUid, "secUid");
                IMWidgetManager.LIZLLL().LJIILIIL(iIntValue, secUid);
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onEnabled, ");
                sb.append(IMWidgetManager.LIZIZ);
                sb.append(", ");
                sb.append(numFirstOrNull);
                IMLog.i(StringBuilderCache.release(sb));
            }
            IMWidgetManager.LJII();
            C1866710yZG.onEventV3("install_desktop_im_widget_success");
        }
    };

    @Override // com.example.ug.explore.api.widget.template.BaseAppWidgetAction
    public final RemoteViews LJIJJ(Context context, AppWidgetKey key, int i, Bundle bundle) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(key, "key");
        return null;
    }

    @Override // com.example.ug.explore.api.widget.desktopguide.BaseDesktopWidgetAction, com.example.ug.explore.api.widget.template.BaseAppWidgetAction
    public final InterfaceC464590I3q LJIILL() {
        return g;
    }

    @Override // com.example.ug.explore.api.widget.desktopguide.BaseDesktopWidgetAction
    public final AppWidgetKey LJJIIZ() {
        return AppWidgetKey.IM_FRIEND_WIDGET;
    }
}
