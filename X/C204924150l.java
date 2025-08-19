package X;

import android.R;
import android.app.Activity;
import android.app.Application;
import android.os.Message;
import android.view.Window;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;

/* renamed from: X.150l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C204924150l implements WeakHandler.IHandler {
    public static final ConcurrentHashMap<FrameLayout, C204926150n> a;
    public static final WeakHandler b;
    public static final C204924150l c;

    static {
        C204924150l c204924150l = new C204924150l();
        c = c204924150l;
        a = new ConcurrentHashMap<>();
        WeakHandler weakHandler = new WeakHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), c204924150l);
        QmiHandler.setName2(weakHandler, "LuckyDogSidebarManager_<clinit>_handler");
        b = weakHandler;
    }

    public final void LIZIZ() {
        LuckyDogLogger.i("LuckyDogSidebarManager", "hideBar");
        Iterator<Map.Entry<FrameLayout, C204926150n>> it = a.entrySet().iterator();
        while (it.hasNext()) {
            C204926150n c204926150n = a.get(it.next().getKey());
            if (c204926150n != null) {
                c204926150n.setVisibility(8);
            }
        }
        a.clear();
    }

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public final void handleMsg(Message message) {
        LuckyDogLogger.i("LuckyDogSidebarManager", "handleMsg");
    }

    public static FrameLayout.LayoutParams LIZ(Activity activity, C204928150p c204928150p) {
        List listSplit$default;
        int iLIZ;
        int iIntValue;
        int iIntValue2;
        int iIntValue3;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        String strLIZLLL = c204928150p.LIZLLL();
        if (strLIZLLL != null && (listSplit$default = StringsKt__StringsKt.split$default((CharSequence) strLIZLLL, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null)) != null) {
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listSplit$default, 10));
            Iterator it = listSplit$default.iterator();
            while (it.hasNext()) {
                arrayList.add(StringsKt__StringNumberConversionsKt.toIntOrNull((String) it.next()));
            }
            if (arrayList.size() == 4) {
                int i = 0;
                Integer num = (Integer) arrayList.get(0);
                if (num != null) {
                    iLIZ = num.intValue();
                } else {
                    iLIZ = 0;
                }
                Integer num2 = (Integer) arrayList.get(1);
                if (num2 != null) {
                    iIntValue = num2.intValue();
                } else {
                    iIntValue = 0;
                }
                Integer num3 = (Integer) arrayList.get(2);
                if (num3 != null) {
                    iIntValue2 = num3.intValue();
                } else {
                    iIntValue2 = 0;
                }
                Integer num4 = (Integer) arrayList.get(3);
                if (num4 != null) {
                    iIntValue3 = num4.intValue();
                } else {
                    iIntValue3 = 0;
                }
                if (iLIZ != -1) {
                    layoutParams.gravity = 48;
                    iIntValue2 = 0;
                } else if (iIntValue2 != -1) {
                    layoutParams.gravity = 80;
                    iLIZ = 0;
                } else {
                    layoutParams.gravity = 48;
                    iLIZ = 0;
                    iIntValue2 = 0;
                }
                if (iIntValue3 != -1) {
                    layoutParams.gravity |= 3;
                    iIntValue = 0;
                    i = iIntValue3;
                } else if (iIntValue != -1) {
                    layoutParams.gravity |= 5;
                } else {
                    layoutParams.gravity |= 3;
                    iIntValue = 0;
                }
                Application application = C204926150n.u;
                if (iLIZ < C204929150q.LIZ()) {
                    iLIZ = C204929150q.LIZ();
                }
                layoutParams.setMargins((int) UIUtils.dip2Px(activity, i), (int) UIUtils.dip2Px(activity, iLIZ), (int) UIUtils.dip2Px(activity, iIntValue), (int) UIUtils.dip2Px(activity, iIntValue2));
            }
        }
        return layoutParams;
    }

    public static void LIZJ(Activity activity, final C204928150p c204928150p) throws JSONException {
        LuckyDogLogger.i("LuckyDogSidebarManager", "showSidebar");
        if (activity != null) {
            if (activity.isFinishing()) {
                AnonymousClass1535.LJII(c204928150p.LJ(), "topActivity is finished", false);
                LuckyDogLogger.i("LuckyDogSidebarManager", "topActivity is finished");
                return;
            }
            try {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("addView topActivity = ");
                sb.append(activity);
                LuckyDogLogger.i("LuckyDogSidebarManager", StringBuilderCache.release(sb));
                final FrameLayout.LayoutParams layoutParamsLIZ = LIZ(activity, c204928150p);
                Window window = activity.getWindow();
                Intrinsics.checkExpressionValueIsNotNull(window, "topActivity.window");
                final FrameLayout frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window), R.id.content);
                final C204926150n c204926150n = new C204926150n(activity, c204928150p);
                b.post(new Runnable() { // from class: X.150m
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() throws JSONException {
                        c204926150n.setVisibility(0);
                        frameLayout.addView(c204926150n, layoutParamsLIZ);
                        ConcurrentHashMap<FrameLayout, C204926150n> concurrentHashMap = C204924150l.a;
                        ConcurrentHashMap<FrameLayout, C204926150n> concurrentHashMap2 = C204924150l.a;
                        if (concurrentHashMap2.get(frameLayout) != null) {
                            LuckyDogLogger.i("LuckyDogSidebarManager", "remove view");
                            FrameLayout frameLayout2 = frameLayout;
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(frameLayout2, concurrentHashMap2.get(frameLayout2));
                        }
                        FrameLayout rootView = frameLayout;
                        Intrinsics.checkExpressionValueIsNotNull(rootView, "rootView");
                        concurrentHashMap2.put(rootView, c204926150n);
                        AnonymousClass1535.LJII(c204928150p.LJ(), "success", true);
                    }
                });
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ug.sd.luc.wi.fee2.si.LuckyDogSidebarManager", "av", "java/lang/Exception", ProfileManager.VERSION);
                String strLJ = c204928150p.LJ();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("exception e = ");
                sb2.append(e.getMessage());
                AnonymousClass1535.LJII(strLJ, StringBuilderCache.release(sb2), false);
                LuckyDogLogger.e("LuckyDogSidebarManager", e.getMessage());
            }
        }
    }
}
