package X;

import O.O;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.text.TextUtils;
import android.util.Pair;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.GlobalProxyLancet;
import com.airbnb.lottie.ImageAssetDelegateOpt;
import com.airbnb.lottie.LottieAnimationView;
import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.LottieCompositionFactory;
import com.airbnb.lottie.LottieImageAsset;
import com.airbnb.lottie.LottieListener;
import com.airbnb.lottie.LottieTask;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.geckox.GeckoClient;
import com.bytedance.geckox.OptionCheckUpdateParams;
import com.bytedance.geckox.listener.GeckoUpdateListener;
import com.bytedance.geckox.model.CheckRequestBodyModel;
import com.bytedance.geckox.model.LocalPackageModel;
import com.bytedance.geckox.model.UpdatePackage;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.feed.panel.digg.DoubleClickDiggResManagerKt;
import com.ss.android.ugc.aweme.feed.panel.digg.DoubleClickResult;
import com.ss.android.ugc.aweme.utils.FileUtils;
import com.ss.android.ugc.aweme.utils.GeckoUtils;
import com.ss.android.ugc.aweme.views.AdjustTouchAreaLottieAnimView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.ttm.player.MediaPlayer;
import java.io.File;
import java.io.FileInputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS342S0000000_44;
import kotlin.jvm.internal.AFLambdaS403S0000000_44;
import kotlin.jvm.internal.ALambdaS215S1100000_39;
import kotlin.jvm.internal.ALambdaS529S0200000_4;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.19dh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21627019dh {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(LottieAnimationView lottieAnimationView) {
        if (lottieAnimationView == null) {
            return;
        }
        lottieAnimationView.setClickable(false);
        lottieAnimationView.setFocusable(false);
        lottieAnimationView.removeAllAnimatorListeners();
        lottieAnimationView.removeAllUpdateListeners();
        lottieAnimationView.clearAnimation();
        DoubleClickDiggResManagerKt.logI("DoubleClickDigg", "animation clear");
        if (lottieAnimationView.getParent() != null && (lottieAnimationView.getParent() instanceof ViewGroup)) {
            DoubleClickDiggResManagerKt.logI("DoubleClickDigg", "removeView");
            ViewParent parent = lottieAnimationView.getParent();
            Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.ViewGroup");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) parent, lottieAnimationView);
        }
    }

    public static boolean LIZIZ(String channel, C08F9 callback) {
        final String absolutePath;
        Intrinsics.checkNotNullParameter(channel, "channel");
        Intrinsics.checkNotNullParameter(callback, "callback");
        boolean zLIZ = C14HW.LIZ(channel);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("showDoubleClickAnim >>> fileExist:");
        sb.append(zLIZ);
        DoubleClickDiggResManagerKt.logI("DoubleClickDigg", StringBuilderCache.release(sb));
        if (zLIZ) {
            final String strLIZIZ = C14HW.LIZIZ(channel, "show_and_vanish.json");
            if (FileUtils.LIZ(strLIZIZ)) {
                DoubleClickDiggResManagerKt.logI("DoubleClickDigg", "showDoubleClickAnim >>> file path exist");
                final AdjustTouchAreaLottieAnimView adjustTouchAreaLottieAnimViewLIZ = callback.LIZ();
                adjustTouchAreaLottieAnimViewLIZ.addAnimatorListener(new AnimatorListenerAdapter() { // from class: X.08lx
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationCancel(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        super.onAnimationCancel(animation);
                        C21627019dh.LIZ(adjustTouchAreaLottieAnimViewLIZ);
                    }

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        super.onAnimationEnd(animation);
                        C21627019dh.LIZ(adjustTouchAreaLottieAnimViewLIZ);
                    }
                });
                Intrinsics.checkNotNull(strLIZIZ);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(channel);
                sb2.append(" show_and_vanish");
                String strRelease = StringBuilderCache.release(sb2);
                final ALambdaS529S0200000_4 aLambdaS529S0200000_4 = new ALambdaS529S0200000_4(adjustTouchAreaLottieAnimViewLIZ, callback, 47);
                final ALambdaS835S0100000_4 aLambdaS835S0100000_4 = new ALambdaS835S0100000_4((InterfaceC1971107h4) callback, 250);
                File parentFile = new File(strLIZIZ).getParentFile();
                if (parentFile != null) {
                    absolutePath = parentFile.getAbsolutePath();
                } else {
                    absolutePath = null;
                }
                if (TextUtils.isEmpty(absolutePath)) {
                    ALog.e("DoubleClickDigg", "imageDirPath is empty.");
                }
                ImageAssetDelegateOpt imageAssetDelegateOpt = new ImageAssetDelegateOpt() { // from class: X.0fem
                    @Override // com.airbnb.lottie.ImageAssetDelegateOpt
                    public final boolean forbidBitmapCopy() {
                        return true;
                    }

                    @Override // com.airbnb.lottie.ImageAssetDelegate
                    public final Bitmap fetchBitmap(LottieImageAsset lottieImageAsset) {
                        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile = null;
                        if (lottieImageAsset != null) {
                            BitmapFactory.Options options = new BitmapFactory.Options();
                            options.inScaled = true;
                            options.inDensity = UIUtils.getDpi(AppContextManager.INSTANCE.getApplicationContext());
                            try {
                                new StringBuilder();
                                bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(O.C(absolutePath, File.separator, lottieImageAsset.getFileName()), options);
                                return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile;
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.pa.dig1.DoubleClickDiggHelper$loadLottieResource$delegate$1", "fetbit", "java/lang/Exception", ProfileManager.VERSION);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                            }
                        }
                        return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile;
                    }
                };
                File file = new File(strLIZIZ);
                adjustTouchAreaLottieAnimViewLIZ.setImageAssetDelegate(imageAssetDelegateOpt);
                LottieTask<LottieComposition> lottieTaskFromJsonInputStream = LottieCompositionFactory.fromJsonInputStream(new FileInputStream(file), strRelease);
                lottieTaskFromJsonInputStream.addListener(new LottieListener() { // from class: X.19dj
                    @Override // com.airbnb.lottie.LottieListener
                    public final void onResult(Object obj) {
                        LottieComposition lottieComposition = (LottieComposition) obj;
                        if (adjustTouchAreaLottieAnimViewLIZ.getComposition() != null) {
                            C2368311HgY c2368311HgY = C2368421Hgj.LIZJ;
                            boolean z = c2368311HgY.LIZIZ;
                            c2368311HgY.LIZIZ = false;
                            adjustTouchAreaLottieAnimViewLIZ.setComposition(lottieComposition);
                            c2368311HgY.LIZIZ = z;
                        } else {
                            adjustTouchAreaLottieAnimViewLIZ.setComposition(lottieComposition);
                        }
                        Function0<Unit> function0 = aLambdaS529S0200000_4;
                        if (function0 != null) {
                            function0.invoke();
                        }
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("loadLottieResource >>> ");
                        sb3.append(strLIZIZ);
                        sb3.append(" success");
                        ALog.d("DoubleClickDigg", StringBuilderCache.release(sb3));
                    }
                });
                lottieTaskFromJsonInputStream.addFailureListener(new LottieListener() { // from class: X.19di
                    @Override // com.airbnb.lottie.LottieListener
                    public final void onResult(Object obj) {
                        Throwable th = (Throwable) obj;
                        Function0<Unit> function0 = aLambdaS835S0100000_4;
                        if (function0 != null) {
                            function0.invoke();
                        }
                        C21627019dh.LIZ(adjustTouchAreaLottieAnimViewLIZ);
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("loadLottieResource >>> ");
                        sb3.append(strLIZIZ);
                        sb3.append(" 加载失败");
                        ALog.e("DoubleClickDigg", StringBuilderCache.release(sb3), th);
                    }
                });
                return true;
            }
            DoubleClickDiggResManagerKt.logI("DoubleClickDigg", "showDoubleClickAnim >>> file path not exist");
        } else {
            AFLambdaS342S0000000_44 onDownloadSuccess = AFLambdaS342S0000000_44.get$arr$(532);
            Intrinsics.checkNotNullParameter(onDownloadSuccess, "onDownloadSuccess");
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("try download res: ");
            sb3.append(channel);
            DoubleClickDiggResManagerKt.logI("DoubleClickDigg", StringBuilderCache.release(sb3));
            if (!TextUtils.isEmpty(channel)) {
                new ALambdaS215S1100000_39((Function0) onDownloadSuccess, (Function0<Unit>) channel, (String) 33);
                final AFLambdaS403S0000000_44 aFLambdaS403S0000000_44 = AFLambdaS403S0000000_44.get$arr$(MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO);
                GeckoClient geckoClientInitGeckoXMultiClient = GeckoUtils.initGeckoXMultiClient();
                if (geckoClientInitGeckoXMultiClient != null) {
                    HashMap map = new HashMap();
                    final ArrayList arrayList = new ArrayList();
                    C1532150pre c1532150pre = C1532150pre.LJ;
                    GeckoUtils.clearPackageByChannel(c1532150pre.LIZ(), channel);
                    arrayList.add(new CheckRequestBodyModel.TargetChannel(channel));
                    map.put(c1532150pre.LIZ(), arrayList);
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("download res by gecko, channel:");
                    sb4.append(arrayList);
                    DoubleClickDiggResManagerKt.logI("DoubleClickDigg", StringBuilderCache.release(sb4));
                    GeckoUpdateListener geckoUpdateListener = new GeckoUpdateListener() { // from class: X.121h
                        public String LIZ = "";
                        public boolean LIZIZ;

                        @Override // com.bytedance.geckox.listener.GeckoUpdateListener
                        public final void onUpdateFinish() {
                            DoubleClickDiggResManagerKt.logI("DoubleClickDigg", "onUpdateFinish");
                        }

                        @Override // com.bytedance.geckox.listener.GeckoUpdateListener
                        public final void onLocalNewestVersion(LocalPackageModel localPackageModel) {
                            StringBuilder sb5 = StringBuilderCache.get();
                            sb5.append("onLocalNewestVersion ");
                            sb5.append(localPackageModel);
                            DoubleClickDiggResManagerKt.logI("DoubleClickDigg", StringBuilderCache.release(sb5));
                        }

                        @Override // com.bytedance.geckox.listener.GeckoUpdateListener
                        public final void onUpdating(String str) {
                            StringBuilder sb5 = StringBuilderCache.get();
                            sb5.append("onUpdating >>> ");
                            sb5.append(str);
                            DoubleClickDiggResManagerKt.logI("DoubleClickDigg", StringBuilderCache.release(sb5));
                        }

                        @Override // com.bytedance.geckox.listener.GeckoUpdateListener
                        public final void onUpdateSuccess(String str, long j) {
                            StringBuilder sb5 = StringBuilderCache.get();
                            sb5.append("onUpdateSuccess, ");
                            sb5.append(str);
                            sb5.append(", ");
                            sb5.append(j);
                            DoubleClickDiggResManagerKt.logI("DoubleClickDigg", StringBuilderCache.release(sb5));
                        }

                        @Override // com.bytedance.geckox.listener.GeckoUpdateListener
                        public final void onActivateFail(UpdatePackage updatePackage, Throwable th) {
                            String message;
                            StringBuilder sb5 = StringBuilderCache.get();
                            sb5.append("onActivateFail, ");
                            sb5.append(updatePackage);
                            sb5.append(", ");
                            String message2 = null;
                            if (th != null) {
                                message = th.getMessage();
                            } else {
                                message = null;
                            }
                            sb5.append(message);
                            StringBuilderCache.release(sb5);
                            StringBuilder sb6 = StringBuilderCache.get();
                            sb6.append(this.LIZ);
                            sb6.append("|onActivateFail, ");
                            sb6.append(updatePackage);
                            sb6.append(", ");
                            if (th != null) {
                                message2 = th.getMessage();
                            }
                            sb6.append(message2);
                            this.LIZ = StringBuilderCache.release(sb6);
                        }

                        @Override // com.bytedance.geckox.listener.GeckoUpdateListener
                        public final void onCheckServerVersionFail(Map<String, List<Pair<String, Long>>> map2, Throwable th) {
                            String message;
                            StringBuilder sb5 = StringBuilderCache.get();
                            sb5.append("onCheckServerVersionFail, ");
                            sb5.append(map2);
                            sb5.append(", ");
                            String message2 = null;
                            if (th != null) {
                                message = th.getMessage();
                            } else {
                                message = null;
                            }
                            sb5.append(message);
                            StringBuilderCache.release(sb5);
                            StringBuilder sb6 = StringBuilderCache.get();
                            sb6.append(this.LIZ);
                            sb6.append("|onCheckServerVersionFail, ");
                            sb6.append(map2);
                            sb6.append(", ");
                            if (th != null) {
                                message2 = th.getMessage();
                            }
                            sb6.append(message2);
                            String strRelease2 = StringBuilderCache.release(sb6);
                            this.LIZ = strRelease2;
                            if (!this.LIZIZ) {
                                Function1<String, Unit> function1 = aFLambdaS403S0000000_44;
                                if (function1 != null) {
                                    function1.invoke(strRelease2);
                                }
                                this.LIZIZ = true;
                            }
                        }

                        @Override // com.bytedance.geckox.listener.GeckoUpdateListener
                        public final void onDownloadFail(UpdatePackage updatePackage, Throwable th) {
                            String message;
                            StringBuilder sb5 = StringBuilderCache.get();
                            sb5.append("onDownloadFail, ");
                            sb5.append(updatePackage);
                            sb5.append(", ");
                            String message2 = null;
                            if (th != null) {
                                message = th.getMessage();
                            } else {
                                message = null;
                            }
                            sb5.append(message);
                            StringBuilderCache.release(sb5);
                            StringBuilder sb6 = StringBuilderCache.get();
                            sb6.append(this.LIZ);
                            sb6.append("|onDownloadFail, ");
                            sb6.append(updatePackage);
                            sb6.append(", ");
                            if (th != null) {
                                message2 = th.getMessage();
                            }
                            sb6.append(message2);
                            this.LIZ = StringBuilderCache.release(sb6);
                        }

                        @Override // com.bytedance.geckox.listener.GeckoUpdateListener
                        public final void onUpdateFailed(String str, Throwable th) {
                            String message;
                            StringBuilder sb5 = StringBuilderCache.get();
                            sb5.append("onUpdateFailed, ");
                            sb5.append(str);
                            sb5.append(", e: ");
                            String message2 = null;
                            if (th != null) {
                                message = th.getMessage();
                            } else {
                                message = null;
                            }
                            sb5.append(message);
                            StringBuilderCache.release(sb5);
                            StringBuilder sb6 = StringBuilderCache.get();
                            sb6.append(this.LIZ);
                            sb6.append("|onUpdateFailed, ");
                            sb6.append(str);
                            sb6.append(", e: ");
                            if (th != null) {
                                message2 = th.getMessage();
                            }
                            sb6.append(message2);
                            String strRelease2 = StringBuilderCache.release(sb6);
                            this.LIZ = strRelease2;
                            if (!this.LIZIZ) {
                                Function1<String, Unit> function1 = aFLambdaS403S0000000_44;
                                if (function1 != null) {
                                    function1.invoke(strRelease2);
                                }
                                this.LIZIZ = true;
                            }
                        }

                        @Override // com.bytedance.geckox.listener.GeckoUpdateListener
                        public final void onCheckRequestIntercept(int i, Map<String, List<Pair<String, Long>>> map2, Throwable th) {
                            String message;
                            StringBuilder sb5 = StringBuilderCache.get();
                            sb5.append("onCheckRequestIntercept, ");
                            sb5.append(i);
                            sb5.append(", ");
                            sb5.append(map2);
                            sb5.append(", ");
                            String message2 = null;
                            if (th != null) {
                                message = th.getMessage();
                            } else {
                                message = null;
                            }
                            sb5.append(message);
                            ALog.e("DoubleClickDigg", StringBuilderCache.release(sb5), th);
                            StringBuilder sb6 = StringBuilderCache.get();
                            sb6.append(this.LIZ);
                            sb6.append("|onCheckRequestIntercept, ");
                            sb6.append(i);
                            sb6.append(", ");
                            sb6.append(map2);
                            sb6.append(", ");
                            if (th != null) {
                                message2 = th.getMessage();
                            }
                            sb6.append(message2);
                            this.LIZ = StringBuilderCache.release(sb6);
                        }
                    };
                    OptionCheckUpdateParams optionCheckUpdateParams = new OptionCheckUpdateParams();
                    optionCheckUpdateParams.setEnableThrottle(false);
                    optionCheckUpdateParams.setListener(geckoUpdateListener);
                    geckoClientInitGeckoXMultiClient.checkUpdateMulti("default", map, optionCheckUpdateParams);
                } else if (aFLambdaS403S0000000_44 != null) {
                    aFLambdaS403S0000000_44.invoke("failed to create gecko client");
                }
            }
        }
        C1971007h3.LIZ(callback, DoubleClickResult.GeckoFail);
        return false;
    }
}
