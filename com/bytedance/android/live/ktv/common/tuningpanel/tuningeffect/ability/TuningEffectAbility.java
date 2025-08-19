package com.bytedance.android.live.ktv.common.tuningpanel.tuningeffect.ability;

import O.O;
import X.C0C07;
import X.C0PD6;
import X.C0PPQ;
import X.C0PRB;
import X.C1637570sbg;
import X.C268730AYi;
import X.C289910BHu;
import X.C945080aal;
import X.InterfaceC544290LGe;
import Y.AConsumerS102S0100000_15;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.FileUtils;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.ktv.common.model.bean.TuningEffectItem;
import com.bytedance.android.live.ktv.common.tuningpanel.tuningeffect.ability.TuningEffectAbility;
import com.bytedance.android.live.ktv.common.util.KtvCommonConfigParams;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.socialbase.downloader.downloader.BaseDownloader;
import com.ss.android.socialbase.downloader.downloader.Downloader;
import com.ss.android.socialbase.downloader.model.DownloadTask;
import io.reactivex.BackpressureStrategy;
import io.reactivex.Flowable;
import io.reactivex.FlowableEmitter;
import io.reactivex.Observable;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.operators.flowable.FlowableCreate;
import io.reactivex.schedulers.Schedulers;
import java.io.File;
import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS312S0000000_15;
import kotlin.jvm.internal.AFLambdaS369S0000000_15;
import kotlin.jvm.internal.ALambdaS43S0210000_15;
import kotlin.jvm.internal.ALambdaS488S0200000_15;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes8.dex */
public class TuningEffectAbility {
    public Disposable LIZIZ;
    public Disposable LIZJ;
    public DownloadTask LJ;
    public Integer LJFF;
    public C0PPQ LJI;
    public final String LJII;
    public final List<TuningEffectItem> LIZ = new CopyOnWriteArrayList();
    public final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS312S0000000_15.get$arr$(70));

    public void LJII(TuningEffectItem target) {
        Intrinsics.checkNotNullParameter(target, "target");
    }

    public String LIZLLL() {
        return C0C07.LJLJI.LIZ();
    }

    public String LJ() {
        return C0C07.LJI.LIZ();
    }

    public TuningEffectAbility() {
        String strLIZ = KtvCommonConfigParams.LIZ();
        String str = File.separator;
        String strC = O.C(strLIZ, str, "ktv_tunings", str);
        Intrinsics.checkNotNullExpressionValue(strC, "toString(...)");
        this.LJII = strC;
    }

    public final TuningEffectItem LIZJ() {
        Object obj;
        Object next;
        Iterator it = ((CopyOnWriteArrayList) this.LIZ).iterator();
        while (true) {
            obj = null;
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(((TuningEffectItem) next).getName(), LJ())) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        TuningEffectItem tuningEffectItem = (TuningEffectItem) next;
        if (tuningEffectItem == null) {
            Iterator it2 = ((CopyOnWriteArrayList) this.LIZ).iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                Object next2 = it2.next();
                if (Intrinsics.areEqual(((TuningEffectItem) next2).getName(), LIZLLL())) {
                    obj = next2;
                    break;
                }
            }
            TuningEffectItem tuningEffectItem2 = (TuningEffectItem) obj;
            if (tuningEffectItem2 == null) {
                return (TuningEffectItem) CollectionsKt___CollectionsKt.getOrNull(this.LIZ, 0);
            }
            return tuningEffectItem2;
        }
        return tuningEffectItem;
    }

    public void LJIIIIZZ(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        PluginProperty<String> pluginProperty = C0C07.LJLJI;
        pluginProperty.getClass();
        C289910BHu.LJ(pluginProperty, name);
    }

    public void LJIIIZ(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        PluginProperty<String> pluginProperty = C0C07.LJI;
        pluginProperty.getClass();
        C289910BHu.LJ(pluginProperty, name);
    }

    public final Disposable LJIIJ(C0PRB c0prb) {
        return C268730AYi.LIZ.LIZ(System.currentTimeMillis(), new ALambdaS488S0200000_15(c0prb, this, 25), new ALambdaS488S0200000_15(this, c0prb, 26));
    }

    public static void LJFF(List list) {
        Intrinsics.checkNotNullParameter(list, "list");
        if (list.isEmpty() || !((TuningEffectItem) list.get(0)).isDummy()) {
            list.add(0, new TuningEffectItem("none", "原声", IImageModel.CC.instantiate(), IImageModel.CC.instantiate(), 1, false));
        }
    }

    public final Disposable LJI(C0PRB loadTuningEffectCallback) {
        Intrinsics.checkNotNullParameter(loadTuningEffectCallback, "loadTuningEffectCallback");
        FlowableCreate flowableCreateLJI = Flowable.LJI(new InterfaceC544290LGe() { // from class: X.0PRA
            @Override // X.InterfaceC544290LGe
            public final void LIZ(FlowableEmitter<List<TuningEffectItem>> emitter) {
                Intrinsics.checkNotNullParameter(emitter, "emitter");
                List<String> listLIZ = C0C07.LJIILJJIL.LIZ();
                ((CopyOnWriteArrayList) this.LIZ.LIZ).clear();
                Intrinsics.checkNotNull(listLIZ);
                TuningEffectAbility tuningEffectAbility = this.LIZ;
                Iterator<T> it = listLIZ.iterator();
                while (it.hasNext()) {
                    TuningEffectItem tuningEffectItem = (TuningEffectItem) GsonProtectorUtils.fromJson(new Gson(), (String) it.next(), TuningEffectItem.class);
                    tuningEffectItem.setSelected(false);
                    List<TuningEffectItem> list = tuningEffectAbility.LIZ;
                    Intrinsics.checkNotNull(tuningEffectItem);
                    ((CopyOnWriteArrayList) list).add(tuningEffectItem);
                }
                emitter.onNext(this.LIZ.LIZ);
                emitter.onComplete();
            }
        }, BackpressureStrategy.BUFFER);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        Disposable disposableSubscribe = flowableCreateLJI.LIZLLL(new C945080aal()).subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS488S0200000_15(this, loadTuningEffectCallback, 23), 61), new AConsumerS102S0100000_15((Function1) new ALambdaS488S0200000_15(this, loadTuningEffectCallback, 24), 61));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        return disposableSubscribe;
    }

    public final void LIZ(TuningEffectItem target, boolean z) {
        Intrinsics.checkNotNullParameter(target, "target");
        Disposable disposable = this.LIZIZ;
        if (disposable != null && !disposable.isDisposed()) {
            disposable.dispose();
        }
        this.LIZIZ = Observable.timer(30L, TimeUnit.SECONDS).subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS43S0210000_15(this, target, z, 0), 61), new AConsumerS102S0100000_15((Function1) AFLambdaS369S0000000_15.get$arr$(41), 61));
        if (z) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("update ktv user manual selected : ");
            sb.append(target.getName());
            ALogger.d("TuningEffectAbility", StringBuilderCache.release(sb));
            LJIIIZ(target.getName());
        }
    }

    public final void LIZIZ(final TuningEffectItem tuningEffectItem, C0PD6 tuningEffectDownloadCallback) {
        Intrinsics.checkNotNullParameter(tuningEffectItem, "tuningEffectItem");
        Intrinsics.checkNotNullParameter(tuningEffectDownloadCallback, "tuningEffectDownloadCallback");
        if (tuningEffectItem.isDummy()) {
            tuningEffectDownloadCallback.LIZ("");
            return;
        }
        Disposable disposable = this.LIZJ;
        if (disposable != null) {
            ((CompositeDisposable) this.LIZLLL.getValue()).remove(disposable);
        }
        Disposable disposableSubscribe = Single.create(new SingleOnSubscribe() { // from class: X.0PPP
            @Override // io.reactivex.SingleOnSubscribe
            public final void subscribe(SingleEmitter<String> it) throws IllegalAccessException, NoSuchMethodException, InstantiationException, SecurityException {
                String str;
                String strSubstring;
                String strSubstring2;
                Integer numValueOf;
                Intrinsics.checkNotNullParameter(it, "it");
                TuningEffectAbility tuningEffectAbility = this.LIZ;
                TuningEffectItem tuningEffectItem2 = tuningEffectItem;
                tuningEffectAbility.getClass();
                StringBuilder sb = new StringBuilder(tuningEffectAbility.LJII);
                sb.append(tuningEffectItem2.getName());
                String str2 = File.separator;
                sb.append(str2);
                sb.append(tuningEffectItem2.getName());
                sb.append("_version_");
                sb.append(tuningEffectItem2.getVersion());
                sb.append(".json");
                String string = sb.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                if (new File(string).exists()) {
                    it.onSuccess(string);
                    return;
                }
                this.LIZ.getClass();
                FileUtils.removeDir(new File(string));
                TuningEffectAbility tuningEffectAbility2 = this.LIZ;
                tuningEffectAbility2.LJ = null;
                Integer num = tuningEffectAbility2.LJFF;
                if (num != null) {
                    Downloader.getInstance(C1621630sBy.LJI()).cancel(num.intValue());
                }
                TuningEffectAbility tuningEffectAbility3 = this.LIZ;
                TuningEffectItem tuningEffectItem3 = tuningEffectItem;
                tuningEffectAbility3.getClass();
                List<String> urls = tuningEffectItem3.getConf().getUrls();
                Intrinsics.checkNotNullExpressionValue(urls, "<get-urls>(...)");
                if (urls.size() > 0) {
                    str = urls.get(0);
                } else {
                    str = "";
                }
                TuningEffectAbility tuningEffectAbility4 = this.LIZ;
                DownloadTask downloadTaskWith = BaseDownloader.with(C1621630sBy.LJI());
                downloadTaskWith.url(str);
                this.LIZ.getClass();
                int iLastIndexOf$default = StringsKt__StringsKt.lastIndexOf$default((CharSequence) string, "/", 0, false, 6, (Object) null);
                if (iLastIndexOf$default != -1) {
                    strSubstring = string.substring(iLastIndexOf$default);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                } else {
                    strSubstring = "none.json";
                }
                downloadTaskWith.name(strSubstring);
                TuningEffectAbility tuningEffectAbility5 = this.LIZ;
                tuningEffectAbility5.getClass();
                int iLastIndexOf$default2 = StringsKt__StringsKt.lastIndexOf$default((CharSequence) string, "/", 0, false, 6, (Object) null);
                if (iLastIndexOf$default2 != -1) {
                    strSubstring2 = string.substring(0, iLastIndexOf$default2);
                    Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                } else {
                    strSubstring2 = tuningEffectAbility5.LJII + "none" + str2;
                    Intrinsics.checkNotNull(strSubstring2);
                }
                downloadTaskWith.savePath(strSubstring2);
                downloadTaskWith.monitorScene("musicpack_tuningeffect");
                tuningEffectAbility4.LJ = downloadTaskWith;
                DownloadTask downloadTask = this.LIZ.LJ;
                if (downloadTask != null) {
                    downloadTask.autoRemoveCallback(true);
                }
                try {
                    Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.ss.android.socialbase.downloader.model.DownloadTask");
                    Object objNewInstance = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.newInstance();
                    Method declaredMethod = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getDeclaredMethod("setCacheLifeTimeMax", new Class[0]);
                    Intrinsics.checkNotNullExpressionValue(declaredMethod, "getDeclaredMethod(...)");
                    declaredMethod.setAccessible(true);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(declaredMethod, objNewInstance, new Object[]{1209600});
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.l.kt.com.tun.tuningeffect.abi.TuningEffectAbility$downLoadTuningEffect$2", "sub1", "java/lang/Exception", ProfileManager.VERSION);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("set cache life time max fail : ");
                    sb2.append(e.getMessage());
                    String strRelease = StringBuilderCache.release(sb2);
                    String strLIZIZ = C269880Ab9.LIZIZ();
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(strRelease);
                    sb3.append(", invoke class :");
                    sb3.append(TuningEffectAbility.class.getSimpleName());
                    ALogger.i(strLIZIZ, StringBuilderCache.release(sb3));
                }
                this.LIZ.LJI = new C0PPQ(it, string);
                TuningEffectAbility tuningEffectAbility6 = this.LIZ;
                DownloadTask downloadTask2 = tuningEffectAbility6.LJ;
                if (downloadTask2 != null) {
                    downloadTask2.mainThreadListener(tuningEffectAbility6.LJI);
                }
                TuningEffectAbility tuningEffectAbility7 = this.LIZ;
                DownloadTask downloadTask3 = tuningEffectAbility7.LJ;
                if (downloadTask3 != null) {
                    numValueOf = Integer.valueOf(downloadTask3.download());
                } else {
                    numValueOf = null;
                }
                tuningEffectAbility7.LJFF = numValueOf;
            }
        }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS102S0100000_15((Function1) new TuningEffectAbility$downLoadTuningEffect$3(tuningEffectDownloadCallback), 61));
        if (disposableSubscribe != null) {
            RxUtilKt.LIZIZ(disposableSubscribe, (CompositeDisposable) this.LIZLLL.getValue());
        } else {
            disposableSubscribe = null;
        }
        this.LIZJ = disposableSubscribe;
    }
}
