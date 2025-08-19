package X;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.os.Build;
import android.os.Looper;
import android.os.MessageQueue;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.monitor.C2FullLinkFmpComponent;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.infra.utils.IMExtKt;
import com.ss.android.ugc.aweme.basic.utils.NLynxShotHelper;
import com.ss.android.ugc.aweme.basic.utils.NLynxShotScene;
import com.ss.android.ugc.aweme.bizmodule.c2feed.experiment.GrouponDevicePerfLevel;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS148S1100000_23;
import kotlin.jvm.internal.ALambdaS199S1100000_23;
import kotlin.jvm.internal.ALambdaS548S0200000_23;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0c5L, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class RunnableC1002480c5L implements Runnable {
    public static final RunnableC1002480c5L a = new RunnableC1002480c5L();
    public CallbackRunnable _d_p;

    @Override // java.lang.Runnable
    public final void run() {
        try {
            Looper.myQueue().addIdleHandler(new MessageQueue.IdleHandler() { // from class: X.0c5I
                /* JADX WARN: Multi-variable type inference failed */
                @Override // android.os.MessageQueue.IdleHandler
                public final boolean queueIdle() {
                    GrouponDevicePerfLevel grouponDevicePerfLevel;
                    String str;
                    boolean z;
                    Integer numValueOf;
                    Boolean boolValueOf;
                    Comparable comparableValueOf;
                    C1002460c5J c1002460c5JLJI;
                    C1002460c5J c1002460c5JLJI2;
                    C1002510c5O value;
                    C04EM cacheMockImageView;
                    Object objCreateFailure;
                    C1002490c5M c1002490c5M = NLynxShotHelper.LIZ;
                    Iterator<Map.Entry<InterfaceC996750bw6, C1002510c5O>> it = NLynxShotHelper.LJIIIIZZ.entrySet().iterator();
                    HashSet hashSet = new HashSet();
                    while (true) {
                        boolean zHasNext = it.hasNext();
                        grouponDevicePerfLevel = null;
                        str = ProfileManager.VERSION;
                        z = true;
                        if (!zHasNext) {
                            break;
                        }
                        Map.Entry<InterfaceC996750bw6, C1002510c5O> next = it.next();
                        Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                        Map.Entry<InterfaceC996750bw6, C1002510c5O> entry = next;
                        InterfaceC996750bw6 key = entry.getKey();
                        if (key != 0 && (value = entry.getValue()) != null && (cacheMockImageView = key.getCacheMockImageView()) != null) {
                            if (cacheMockImageView.getVisibility() == 0) {
                                IMExtKt.LJI(cacheMockImageView);
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append(C995620buH.LIZ());
                                sb.append(' ');
                                sb.append(value.LIZ);
                                NLynxShotHelper.LJIILJJIL(7, StringBuilderCache.release(sb));
                            }
                            HashSet<String> hashSet2 = NLynxShotHelper.LJFF.get(value.LIZ);
                            if (hashSet2 != null) {
                                hashSet.add(value.LIZ);
                                it.remove();
                                if (key instanceof View) {
                                    if (!key.getHasGesture()) {
                                        if (hashSet2.contains(value.LIZIZ)) {
                                            View view = (View) key;
                                            String str2 = value.LIZJ;
                                            ALambdaS548S0200000_23 aLambdaS548S0200000_23 = new ALambdaS548S0200000_23(value, key, 19);
                                            C1002490c5M c1002490c5M2 = NLynxShotHelper.LIZ;
                                            if (str2 != null) {
                                                try {
                                                    if (value.LIZ == NLynxShotScene.DIAMOND && Build.VERSION.SDK_INT >= 26) {
                                                        NLynxShotHelper.LJIIIIZZ(view, new ALambdaS148S1100000_23(str2, (String) aLambdaS548S0200000_23, (Function0<Unit>) 5));
                                                    } else if (view.getWidth() > 0 && view.getHeight() > 0) {
                                                        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(view.getWidth(), view.getHeight(), Bitmap.Config.ARGB_8888);
                                                        Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
                                                        view.draw(new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap));
                                                        NLynxShotHelper.LJIIJJI(new ALambdaS199S1100000_23(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, str2, 2));
                                                        aLambdaS548S0200000_23.invoke();
                                                    }
                                                    objCreateFailure = Unit.INSTANCE;
                                                    Result.m1866constructorimpl(objCreateFailure);
                                                } catch (Throwable th) {
                                                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.bas1.ut.nly", "findLynxAndScreenshotAndSave", "java/lang/Throwable", ProfileManager.VERSION);
                                                    objCreateFailure = ResultKt.createFailure(th);
                                                    Result.m1866constructorimpl(objCreateFailure);
                                                }
                                                Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                                                if (thM1869exceptionOrNullimpl != null) {
                                                    NLynxShotHelper.LJIILJJIL(8, thM1869exceptionOrNullimpl.getMessage());
                                                }
                                            }
                                        } else {
                                            NLynxShotHelper.LIZ.LJFF++;
                                        }
                                    } else {
                                        NLynxShotHelper.LIZ.LJ++;
                                    }
                                }
                            }
                        }
                    }
                    NLynxShotHelper.LJIIJ.storeString("nearby_mall_lynx_image_screen_info", NLynxShotHelper.LJII());
                    C1002490c5M c1002490c5M3 = NLynxShotHelper.LIZ;
                    if (c1002490c5M3.LIZ != 0 || c1002490c5M3.LIZIZ != 0 || c1002490c5M3.LIZJ != 0 || c1002490c5M3.LIZLLL != 0 || c1002490c5M3.LJ != 0 || c1002490c5M3.LJFF != 0) {
                        Pair[] pairArr = new Pair[14];
                        if (!NLynxShotHelper.LIZIZ) {
                            str = "0";
                        }
                        pairArr[0] = TuplesKt.to("is_cold_cache", str);
                        pairArr[1] = TuplesKt.to("cache_card_count", String.valueOf(NLynxShotHelper.LIZ.LIZLLL));
                        pairArr[2] = TuplesKt.to("disk_cache_hit_count", String.valueOf(NLynxShotHelper.LIZ.LIZJ));
                        pairArr[3] = TuplesKt.to("memory_cache_hit_count", String.valueOf(NLynxShotHelper.LIZ.LIZIZ));
                        pairArr[4] = TuplesKt.to("intercept_scroll_gestures_count", String.valueOf(NLynxShotHelper.LIZ.LJ));
                        pairArr[5] = TuplesKt.to("load_more_card_before_shot_count", String.valueOf(NLynxShotHelper.LIZ.LJFF));
                        NearbyPageType nearbyPageType = NLynxShotHelper.LIZLLL;
                        if (nearbyPageType != null) {
                            numValueOf = Integer.valueOf(nearbyPageType.getServerCode());
                        } else {
                            numValueOf = null;
                        }
                        pairArr[6] = TuplesKt.to("page_type", String.valueOf(numValueOf));
                        C972830bJW<C2FullLinkFmpComponent> c972830bJW = C2FullLinkFmpComponent.LJLJL;
                        C2FullLinkFmpComponent c2FullLinkFmpComponentLIZIZ = C976990bQE.LIZIZ(NearbyPageType.TAB_GROUP_BUY);
                        if (c2FullLinkFmpComponentLIZIZ != null) {
                            if (c2FullLinkFmpComponentLIZIZ.LJJJJJ <= 0) {
                                z = false;
                            }
                            boolValueOf = Boolean.valueOf(z);
                        } else {
                            boolValueOf = null;
                        }
                        pairArr[7] = TuplesKt.to("is_after_tti", String.valueOf(boolValueOf));
                        C1002490c5M c1002490c5M4 = NLynxShotHelper.LIZ;
                        pairArr[8] = TuplesKt.to("cache_hit_rate", String.valueOf((c1002490c5M4.LIZJ + c1002490c5M4.LIZIZ) / c1002490c5M4.LIZLLL));
                        pairArr[9] = TuplesKt.to("read_file_state", String.valueOf(NLynxShotHelper.LIZJ));
                        C995640buJ c995640buJ = C995620buH.LIZ;
                        if (c995640buJ != null && (c1002460c5JLJI2 = c995640buJ.LJI()) != null) {
                            comparableValueOf = Float.valueOf(c1002460c5JLJI2.LJIIIZ);
                        } else {
                            comparableValueOf = null;
                        }
                        if (comparableValueOf == null) {
                            comparableValueOf = -1;
                        }
                        pairArr[10] = TuplesKt.to("device_score", comparableValueOf.toString());
                        if (c995640buJ != null && (c1002460c5JLJI = c995640buJ.LJI()) != null) {
                            grouponDevicePerfLevel = c1002460c5JLJI.LJIIJ;
                        }
                        pairArr[11] = TuplesKt.to("device_level", String.valueOf(grouponDevicePerfLevel));
                        pairArr[12] = TuplesKt.to("hit_diamond_count", String.valueOf(NLynxShotHelper.LJI(NLynxShotScene.DIAMOND)));
                        pairArr[13] = TuplesKt.to("hit_feed_count", String.valueOf(NLynxShotHelper.LJI(NLynxShotScene.FEED)));
                        C1002310c54.LIZJ("nearby_mall_lynx_screenshot_info", MapsKt__MapsKt.mapOf(pairArr));
                        if (NLynxShotHelper.LIZIZ) {
                            NLynxShotHelper.LIZIZ = false;
                        }
                        NLynxShotHelper.LIZ = new C1002490c5M(0);
                    }
                    Iterator it2 = hashSet.iterator();
                    while (it2.hasNext()) {
                        Object next2 = it2.next();
                        NLynxShotHelper.LJFF.remove(next2);
                        NLynxShotHelper.LJI.remove(next2);
                    }
                    NLynxShotHelper.LJII.clear();
                    return false;
                }
            });
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.bas1.ut.NLynxShotHelper$idleFunction$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
            C1002490c5M c1002490c5M = NLynxShotHelper.LIZ;
            NLynxShotHelper.LJIILJJIL(6, th.getMessage());
        }
    }
}
