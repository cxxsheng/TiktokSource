package X;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.StyleSpan;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.example.ug.explore.api.widget.AppWidgetKey;
import com.example.ug.explore.api.widget.desktopguide.BaseDesktopWidgetAction;
import com.example.ug.explore.api.widget.guide.FloatGuideVideoStrategy;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.closefriends.widget.CloseFriendsWidgetManager;
import com.ss.android.ugc.aweme.closefriends.widget.CloseFriendsWidgetSmallProvider;
import com.ss.android.ugc.aweme.closefriends.widget.guide.CloseFriendsWidgetGuideResManager;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.playerkit.model.PlayerEvent;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS856S0100000_25;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0f8M, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1119670f8M extends BaseDesktopWidgetAction {
    public static final C1119670f8M f = new C1119670f8M();
    public static final C1119710f8Q g = new C398180Fcb() { // from class: X.0f8Q
        {
            C1119670f8M c1119670f8M = C1119670f8M.f;
        }

        @Override // X.C398180Fcb, X.InterfaceC464590I3q
        public final void LIZJ(Context context, int i, Bundle bundle) {
            Intrinsics.checkNotNullParameter(context, "context");
            super.LIZJ(context, i, bundle);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onDeleted: ");
            sb.append(i);
            C1119880f8h.LIZ("CloseFriendsWidgetSmallProvider", StringBuilderCache.release(sb), null);
            int[] iArr = {i};
            CloseFriendsWidgetManager.LIZ.getClass();
            Set<Integer> set = CloseFriendsWidgetManager.LJIIIIZZ;
            set.removeAll(ArraysKt___ArraysKt.toSet(iArr));
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("removeWidgetIDs = ");
            String string = Arrays.toString(iArr);
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            sb2.append(string);
            sb2.append(", current = ");
            sb2.append(CollectionsKt___CollectionsKt.joinToString$default(set, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
            C1119880f8h.LIZ("CloseFriendsWidgetManager", StringBuilderCache.release(sb2), null);
            CloseFriendsWidgetManager.LJFF();
        }

        @Override // X.C398180Fcb, X.InterfaceC464590I3q
        public final void LJIIIZ(Context context, Bundle bundle, int[] widgetIds) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(widgetIds, "widgetIds");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onUpdate: ");
            sb.append(widgetIds);
            C1119880f8h.LIZ("CloseFriendsWidgetSmallProvider", StringBuilderCache.release(sb), null);
            CloseFriendsWidgetManager closeFriendsWidgetManager = CloseFriendsWidgetManager.LIZ;
            closeFriendsWidgetManager.getClass();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("onWidgetUpdate ");
            String string = Arrays.toString(widgetIds);
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            sb2.append(string);
            sb2.append(" from provider, force to update");
            C1119880f8h.LIZ("CloseFriendsWidgetManager", StringBuilderCache.release(sb2), null);
            List list = ArraysKt___ArraysKt.toList(widgetIds);
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (!CloseFriendsWidgetManager.LJIIIIZZ.contains(Integer.valueOf(((Number) obj).intValue()))) {
                    arrayList.add(obj);
                }
            }
            CloseFriendsWidgetManager.LJII(closeFriendsWidgetManager, context, CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList));
        }

        @Override // X.C398180Fcb, X.InterfaceC464590I3q
        public final void LIZIZ(Context context, Bundle bundle, int[] widgetIds) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(widgetIds, "widgetIds");
            Integer numFirstOrNull = ArraysKt___ArraysKt.firstOrNull(widgetIds);
            if (numFirstOrNull != null) {
                CloseFriendsWidgetManager closeFriendsWidgetManager = CloseFriendsWidgetManager.LIZ;
                int iIntValue = numFirstOrNull.intValue();
                new CloseFriendsWidgetSmallProvider();
                closeFriendsWidgetManager.getClass();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onWidgetInstalled widgetID=");
                sb.append(iIntValue);
                sb.append(", provider=");
                sb.append(CloseFriendsWidgetSmallProvider.class);
                String string = null;
                C1119880f8h.LIZ("CloseFriendsWidgetManager", StringBuilderCache.release(sb), null);
                Set<Integer> set = CloseFriendsWidgetManager.LJIIIIZZ;
                set.add(Integer.valueOf(iIntValue));
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("addWidgetID = ");
                sb2.append(iIntValue);
                sb2.append(", current = ");
                sb2.append(CollectionsKt___CollectionsKt.joinToString$default(set, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
                C1119880f8h.LIZ("CloseFriendsWidgetManager", StringBuilderCache.release(sb2), null);
                CloseFriendsWidgetManager.LJFF();
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                Bundle bundle2 = C1119910f8k.LIZLLL;
                if (bundle2 != null) {
                    string = bundle2.getString("enter_method");
                }
                eventMapBuilderNewBuilder.appendParam("enter_method", string);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("close_friends_widget_install_success", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.closefriends.widget.CloseFriendsWidgetEventHelper", "com.ss.android.ugc.aweme.closefriends.widget.CloseFriendsWidgetEventHelper", "onCloseFriendsWidgetInstall", "()V", "0");
                CloseFriendsWidgetManager.LJII(closeFriendsWidgetManager, context, CollectionsKt__CollectionsKt.mutableListOf(Integer.valueOf(iIntValue)));
                EventBusWrapper.post(new Object() { // from class: X.0f8T
                });
            }
        }
    };

    @Override // com.example.ug.explore.api.widget.desktopguide.BaseDesktopWidgetAction, com.example.ug.explore.api.widget.template.BaseAppWidgetAction
    public final InterfaceC464590I3q LJIILL() {
        return g;
    }

    @Override // com.example.ug.explore.api.widget.desktopguide.BaseDesktopWidgetAction
    public final AppWidgetKey LJJIIZ() {
        return AppWidgetKey.CLOSE_FRIEND_WIDGET;
    }

    @Override // com.example.ug.explore.api.widget.template.BaseAppWidgetAction
    public final long LJIJJLI() {
        int i = C1119940f8n.LIZ;
        return C1119940f8n.LIZIZ;
    }

    public static CharSequence LJJIJLIJ(String str) {
        try {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
            spannableStringBuilder.setSpan(new StyleSpan(0), 0, str.length(), 18);
            spannableStringBuilder.setSpan(new AbsoluteSizeSpan(20, true), 0, str.length(), 18);
            return spannableStringBuilder;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.clo.w.clo68", "setespa", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("set text ColorSpan failed, error:");
                sb.append(thM1869exceptionOrNullimpl.getMessage());
                ALog.e("CloseFriendsWidgetSmallProvider", StringBuilderCache.release(sb));
                return "";
            }
            return "";
        }
    }

    @Override // com.example.ug.explore.api.widget.desktopguide.BaseDesktopWidgetAction, com.example.ug.explore.api.widget.template.BaseAppWidgetAction
    public final List<AbstractC464630I3u> LJIL(AppWidgetKey key, Bundle bundle) {
        boolean z;
        Intrinsics.checkNotNullParameter(key, "key");
        if (bundle != null) {
            z = bundle.getBoolean("is_from_auto_install_failed");
        } else {
            z = false;
        }
        Activity validTopActivity = ActivityStack.getValidTopActivity();
        if (!z) {
            C1119820f8b c1119820f8b = C1119820f8b.LIZ;
            Intrinsics.checkNotNull(validTopActivity);
            c1119820f8b.getClass();
            if (C1119820f8b.LJ(validTopActivity)) {
                CloseFriendsWidgetManager.LIZ.getClass();
                if (!CloseFriendsWidgetManager.LIZLLL(validTopActivity)) {
                    C1112940exV c1112940exV = new C1112940exV();
                    c1112940exV.LIZ(AppWidgetKey.CLOSE_FRIEND_WIDGET);
                    c1112940exV.LIZIZ = new InterfaceC1117050f48() { // from class: X.0f8R
                        @Override // X.InterfaceC1117050f48
                        public final void LIZIZ(Bundle bundle2) {
                            C1119670f8M.f.LJJIJIIJI("show", "add_pop", "", null, null, null);
                        }

                        @Override // X.InterfaceC1117050f48
                        public final void LIZJ(Bundle bundle2) {
                            C194921117s.LIZIZ.LJIIJJI();
                            C1119880f8h.LIZ("CloseFriendsWidgetGuideDialog", "onFinish , widget install success", null);
                            C1119670f8M.f.LJJIJIIJI("click", "add_pop", "confirm", null, null, null);
                        }

                        @Override // X.InterfaceC1117050f48
                        public final void LIZ(Bundle bundle2) {
                            Activity validTopActivity2 = ActivityStack.getValidTopActivity();
                            DmtToast.makeNeutralToast(validTopActivity2, R.string.__res_0x7f112d00).show();
                            Bundle bundle3 = new Bundle();
                            if (bundle2 != null) {
                                bundle3.putAll(bundle2);
                            }
                            bundle3.putBoolean("is_from_auto_install_failed", true);
                            Intrinsics.checkNotNull(validTopActivity2);
                            C464620I3t.LIZ(validTopActivity2, bundle3, AppWidgetKey.CLOSE_FRIEND_WIDGET);
                            TrackerAttributionWrapper.LIZLLL("close_friends_widget_add_fail", "com.ss.android.ugc.aweme.closefriends.widget.CloseFriendsWidgetEventHelper", "com.ss.android.ugc.aweme.closefriends.widget.CloseFriendsWidgetEventHelper", "onCloseFriendsAutoAddWidgetFailed", "()V", "0");
                            C1119670f8M.f.LJJIJIIJI("click", "add_pop", "close", null, null, null);
                        }
                    };
                    return CollectionsKt__CollectionsKt.listOf((Object[]) new AbstractC464630I3u[]{LJJIJL(bundle, false), new C1117000f43(new C1113350eyA(c1112940exV))});
                }
            }
        }
        C1120000f8t c1120000f8tLIZ = CloseFriendsWidgetGuideResManager.LIZ();
        C1112770exE c1112770exE = new C1112770exE();
        AppWidgetKey appWidgetKey = AppWidgetKey.CLOSE_FRIEND_WIDGET;
        Intrinsics.checkNotNullParameter(appWidgetKey, "appWidgetKey");
        c1112770exE.LIZ = appWidgetKey;
        c1112770exE.LIZIZ = new C1116950f3y(c1120000f8tLIZ.LJI(), c1120000f8tLIZ.LIZJ(), c1120000f8tLIZ.LIZIZ(), new ALambdaS856S0100000_25(c1120000f8tLIZ, 131), "close_friends_float_video_guide", 1.0f, BalanceExecutionNormalLow.ID);
        c1112770exE.LIZJ = new InterfaceC934300aJN() { // from class: X.0f4I
            @Override // X.InterfaceC934300aJN
            public final void LIZ(int i) {
            }

            @Override // X.InterfaceC934300aJN
            public final void LIZIZ() {
            }

            @Override // X.InterfaceC934300aJN
            public final void onPlayCompletedFirstTime(String str, PlayerEvent playerEvent) {
            }

            @Override // X.InterfaceC934300aJN
            public final void LIZJ() {
                C1119670f8M.f.LJJIJIIJI("click", "pip_window", "close", null, null, null);
            }

            @Override // X.InterfaceC934300aJN
            public final void onFirstFrame() {
                TrackerAttributionWrapper.LIZLLL("close_friends_widget_guide_video_play", "com.ss.android.ugc.aweme.closefriends.widget.CloseFriendsWidgetSmallAction", "com.ss.android.ugc.aweme.closefriends.widget.CloseFriendsWidgetSmallAction$getFloatGuideStrategy$2", "onFirstFrame", "()V", "0");
            }

            @Override // X.InterfaceC934300aJN
            public final void onFailed() {
                Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
                C1119670f8M.f.getClass();
                C1116340f2z.LIZIZ(applicationContext, AppWidgetKey.CLOSE_FRIEND_WIDGET);
            }

            @Override // X.InterfaceC934300aJN
            public final void onShow() {
                Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
                C1119670f8M c1119670f8M = C1119670f8M.f;
                c1119670f8M.getClass();
                C1116340f2z.LIZIZ(applicationContext, AppWidgetKey.CLOSE_FRIEND_WIDGET);
                c1119670f8M.LJJIJIIJI("show", "pip_window", "", null, null, null);
            }
        };
        return CollectionsKt__CollectionsKt.listOf((Object[]) new AbstractC464630I3u[]{LJJIJL(bundle, true), new FloatGuideVideoStrategy(new C1112760exD(c1112770exE))});
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x00e1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C1112050ew4 LJJIJL(android.os.Bundle r17, final boolean r18) {
        /*
            Method dump skipped, instructions count: 429
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1119670f8M.LJJIJL(android.os.Bundle, boolean):X.0ew4");
    }
}
