package X;

import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.nita.Nita;
import com.bytedance.nita.api.AbsGlobalNitaView;
import com.bytedance.nita.exception.NitaRuntimeException;
import com.bytedance.nita.exception.NitaViewNotFindException;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.root.monitor.imperf.ImPerfMonitor;
import com.ss.android.ugc.aweme.im.business.chat.root.preload.loader.NitaPreloader;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import java.lang.reflect.Field;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0udH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1715440udH {
    public static final Map<Integer, Integer> LIZ = MapsKt__MapsKt.mutableMapOf(TuplesKt.to(Integer.valueOf(R.layout.__res_0x7f0d19e8), 7), TuplesKt.to(Integer.valueOf(R.layout.__res_0x7f0d19dc), 30), TuplesKt.to(Integer.valueOf(R.layout.__res_0x7f0d1940), 5), TuplesKt.to(Integer.valueOf(R.layout.__res_0x7f0d198f), 1), TuplesKt.to(Integer.valueOf(R.layout.__res_0x7f0d19f3), 17), TuplesKt.to(Integer.valueOf(R.layout.__res_0x7f0d1994), 27), TuplesKt.to(Integer.valueOf(R.layout.__res_0x7f0d19ce), 8), TuplesKt.to(Integer.valueOf(R.layout.__res_0x7f0d191b), 110), TuplesKt.to(Integer.valueOf(R.layout.__res_0x7f0d18ed), 110));

    public static Pair LIZIZ(int i, ViewGroup viewGroup) {
        View viewLIZ;
        Pair pair;
        IMModuleTag iMModuleTag = IMModuleTag.PRELOAD;
        IMLog2.LJIIJ(iMModuleTag, "inflateOpt getImPreloadContext isFix", null);
        Context context = viewGroup.getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
        Activity activity = (Activity) context;
        Intrinsics.checkNotNullParameter(activity, "activity");
        InterfaceC1715450udI interfaceC1715450udI = (InterfaceC1715450udI) ((LinkedHashMap) C0UX8.LIZ).get("CHAT_ROOM_SCROLL_PRELOAD");
        if (interfaceC1715450udI == null) {
            viewLIZ = null;
        } else {
            viewLIZ = interfaceC1715450udI.LIZ(i, activity, viewGroup);
        }
        int i2 = 1;
        if (viewLIZ != null) {
            if (!Intrinsics.areEqual(viewLIZ.getContext(), viewGroup.getContext())) {
                IMLog2.LJIIJ(iMModuleTag, "inflateOpt result != null replaceNitaContextToActivity", null);
                Field field = C2305501F6b.LIZ;
                Context context2 = viewGroup.getContext();
                Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type android.app.Activity");
                C2305501F6b.LIZLLL((Activity) context2, viewLIZ);
            }
            IMLog2.LJIIJ(iMModuleTag, "inflateOpt result != null return", null);
            return new Pair(viewLIZ, 1);
        }
        Nita nita = Nita.INSTANCE;
        Context context3 = viewGroup.getContext();
        Intrinsics.checkNotNull(context3, "null cannot be cast to non-null type android.app.Activity");
        nita.getClass();
        if (Nita.LJIIJJI(i, context3, "chat_room_vh_layout")) {
            NitaPreloader.LIZIZ.getClass();
            try {
                if (ImPerfMonitor.LJIIIZ("")) {
                    if (!Nita.LJIIJJI(i, null, "chat_room_vh_layout")) {
                        i2 = 0;
                    }
                } else {
                    i2 = -1;
                }
                AbsGlobalNitaView absGlobalNitaView = (AbsGlobalNitaView) nita.getNitaView("chat_room_vh_layout");
                Context context4 = viewGroup.getContext();
                Intrinsics.checkNotNull(context4, "null cannot be cast to non-null type android.app.Activity");
                pair = new Pair(absGlobalNitaView.getReuseViewWithActvity(i, (Activity) context4, false), Integer.valueOf(i2));
            } catch (NitaRuntimeException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.roo.pre1.loa.NitaPreloader", "gprevhv", "com/bytedance/nita/exception/NitaRuntimeException", ProfileManager.VERSION);
                pair = new Pair(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), i, viewGroup, false), -1);
            } catch (NitaViewNotFindException e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.i.bu.cha.roo.pre1.loa.NitaPreloader", "gprevhv", "com/bytedance/nita/exception/NitaViewNotFindException", ProfileManager.VERSION);
                pair = new Pair(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), i, viewGroup, false), -1);
            }
            View view = (View) pair.getFirst();
            IMModuleTag iMModuleTag2 = IMModuleTag.PRELOAD;
            IMLog2.LJIIJ(iMModuleTag2, "inflateOpt hasCachedView chat_room_vh_layout", null);
            if (Intrinsics.areEqual(view.getContext(), viewGroup.getContext())) {
                return pair;
            }
            IMLog2.LJIIJ(iMModuleTag2, "inflateOpt hasCachedView replaceNitaContextToActivity", null);
            Field field2 = C2305501F6b.LIZ;
            Context context5 = viewGroup.getContext();
            Intrinsics.checkNotNull(context5, "null cannot be cast to non-null type android.app.Activity");
            C2305501F6b.LIZLLL((Activity) context5, view);
            return pair;
        }
        IMLog2.LJIIJ(iMModuleTag, "inflateOpt no CachedView chat_room_vh_layout", null);
        return new Pair(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), i, viewGroup, false), -1);
    }

    public static View LIZ(int i, ViewGroup parent, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Pair pairLIZIZ = LIZIZ(i, parent);
        View view = (View) pairLIZIZ.getFirst();
        if (z2) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            Pair pairLIZIZ2 = LIZIZ(R.layout.__res_0x7f0d1970, parent);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("duration: ");
            sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
            IMLog.i(StringBuilderCache.release(sb));
            View view2 = (View) pairLIZIZ2.getFirst();
            ((ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.content)).addView(view);
            view = view2;
        }
        Context context = view.getContext();
        RecyclerView.LayoutParams layoutParams = new RecyclerView.LayoutParams(-1, -2);
        FrameLayout frameLayout = new FrameLayout(context);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, layoutParams);
        frameLayout.setTag("nita_wrapper");
        frameLayout.addView(view);
        frameLayout.setClipChildren(false);
        frameLayout.setTag(R.id.ow, Boolean.valueOf(z));
        if (((Number) pairLIZIZ.getSecond()).intValue() >= 0) {
            frameLayout.setTag(R.id.le9, pairLIZIZ.getSecond());
        }
        frameLayout.setTag(R.id.k5t, LIZ.get(Integer.valueOf(i)));
        return frameLayout;
    }
}
