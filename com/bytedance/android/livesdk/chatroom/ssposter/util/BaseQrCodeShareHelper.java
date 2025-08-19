package com.bytedance.android.livesdk.chatroom.ssposter.util;

import X.C0HJU;
import X.C1484260ocP;
import X.C1617730s5g;
import X.C1617740s5h;
import X.C1617750s5i;
import X.C1617770s5k;
import X.C1618820s7R;
import X.C1618830s7S;
import X.C1618860s7V;
import X.C1621630sBy;
import X.C1637570sbg;
import X.C945080aal;
import X.InterfaceC1618840s7T;
import X.InterfaceC1618870s7W;
import Y.AConsumerS119S0100000_32;
import android.content.Context;
import android.graphics.Bitmap;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.MainThreadPostUtils;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.livesdk.chatroom.ssposter.util.BaseQrCodeShareHelper;
import com.bytedance.android.livesdk.chatroom.utils.LiveImageUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.DigestUtils;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.socialbase.downloader.constants.ListenerType;
import com.ss.android.socialbase.downloader.depend.IDownloadListener;
import com.ss.android.socialbase.downloader.downloader.BaseDownloader;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.socialbase.downloader.model.DownloadTask;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.io.File;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS505S0200000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public class BaseQrCodeShareHelper implements InterfaceC1618870s7W {
    public List<C1617770s5k> LIZ;
    public List<C1617750s5i> LIZIZ;
    public List<C1617730s5g> LIZJ;
    public List<C1617740s5h> LIZLLL;
    public final CopyOnWriteArrayList<C1618820s7R> LJ = new CopyOnWriteArrayList<>();
    public final List<Disposable> LJFF = new ArrayList();
    public int LJI;

    @Override // X.InterfaceC1618870s7W
    public final void LJ() {
    }

    @Override // X.InterfaceC1618870s7W
    public int LJIIIZ() {
        return R.id.ul1;
    }

    public void LJIIJJI(View view, Bitmap bitmap, boolean z) {
        throw null;
    }

    public int LJIILJJIL() {
        return R.id.uil;
    }

    public float LJIILL() {
        throw null;
    }

    public int LJIILLIIL() {
        throw null;
    }

    public int LJIIZILJ() {
        return R.id.ukq;
    }

    public int LJIJ() {
        throw null;
    }

    public String LJIJI() {
        return "BaseQrCodeShareHelper";
    }

    @Override // X.InterfaceC1618870s7W
    public final int LJIIJ() {
        List<C1617770s5k> list = this.LIZ;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    public final boolean LJIIL() {
        List<C1617750s5i> list = this.LIZIZ;
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (((C1617750s5i) it.next()).LIZJ == null) {
                    return false;
                }
            }
        }
        List<C1617770s5k> list2 = this.LIZ;
        if (list2 != null) {
            Iterator<T> it2 = list2.iterator();
            while (it2.hasNext()) {
                if (((C1617770s5k) it2.next()).LIZIZ == null) {
                    return false;
                }
            }
            return true;
        }
        return true;
    }

    public final void LJIJJLI() {
        Iterator it = CollectionsKt___CollectionsKt.toList(this.LJFF).iterator();
        while (it.hasNext()) {
            ((Disposable) it.next()).dispose();
        }
        ((ArrayList) this.LJFF).clear();
    }

    public void LJJ() {
        String str;
        this.LJI = 0;
        LJIJJLI();
        if (LJIIJ() == 0) {
            return;
        }
        this.LJI = 1;
        LJIJJLI();
        List<C1617750s5i> list = this.LIZIZ;
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (((C1617750s5i) obj).LIZJ == null) {
                    arrayList.add(obj);
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                C1617750s5i c1617750s5i = (C1617750s5i) it.next();
                List<Disposable> list2 = this.LJFF;
                Observable<Bitmap> observableLJIIJ = LiveImageUtils.LJIIJ(c1617750s5i.LIZ);
                C1637570sbg c1637570sbg = RxUtil.LIZ;
                Disposable disposableSubscribe = observableLJIIJ.compose(new C945080aal()).subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS505S0200000_32(c1617750s5i, this, 48), 120), new AConsumerS119S0100000_32((Function1) new ALambdaS505S0200000_32(this, c1617750s5i, 49), 120));
                Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
                ((ArrayList) list2).add(disposableSubscribe);
            }
        }
        List<C1617770s5k> list3 = this.LIZ;
        if (list3 != null) {
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : list3) {
                if (((C1617770s5k) obj2).LIZIZ == null) {
                    arrayList2.add(obj2);
                }
            }
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                final C1617770s5k c1617770s5k = (C1617770s5k) it2.next();
                if (c1617770s5k.LIZJ) {
                    List<String> list4 = c1617770s5k.LIZ.mUrls;
                    if (list4 != null && (str = list4.get(0)) != null && str.length() != 0) {
                        File file = new File(C0HJU.LIZ(C1621630sBy.LJI()), "qr_share");
                        String strMd5Hex = DigestUtils.md5Hex(str);
                        if (StringUtils.isEmpty(strMd5Hex)) {
                            strMd5Hex = "images";
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(strMd5Hex);
                        sb.append(".jpeg");
                        String strRelease = StringBuilderCache.release(sb);
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(file.getPath());
                        sb2.append('/');
                        sb2.append(strRelease);
                        final String strRelease2 = StringBuilderCache.release(sb2);
                        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(strRelease2);
                        if (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile != null) {
                            LJJIFFI(c1617770s5k, this, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile);
                        } else {
                            DownloadTask downloadTaskWith = BaseDownloader.with(C1621630sBy.LJI());
                            downloadTaskWith.url(c1617770s5k.LIZ.mUri);
                            downloadTaskWith.name(strRelease);
                            downloadTaskWith.savePath(file.getPath());
                            downloadTaskWith.monitorScene("live_vs_poster_share");
                            try {
                                Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.ss.android.socialbase.downloader.model.DownloadTask");
                                Object objNewInstance = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.newInstance();
                                Method declaredMethod = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getDeclaredMethod("setCacheLifeTimeMax", new Class[0]);
                                Intrinsics.checkNotNullExpressionValue(declaredMethod, "getDeclaredMethod(...)");
                                declaredMethod.setAccessible(true);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(declaredMethod, objNewInstance, new Object[]{86400});
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.b.a.li.ch.ssp.uti.bas163", "stloa", "java/lang/Exception", ProfileManager.VERSION);
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("set cache life time max fail : ");
                                sb3.append(e.getMessage());
                                C1484260ocP.LIZIZ("BaseQrCodeShareHelper", StringBuilderCache.release(sb3), false);
                            }
                            downloadTaskWith.addDownloadListener(hashCode(), new IDownloadListener() { // from class: X.0s7P
                                @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
                                public final void onFirstStart(DownloadInfo downloadInfo) {
                                }

                                @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
                                public final void onFirstSuccess(DownloadInfo downloadInfo) {
                                }

                                @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
                                public final void onPause(DownloadInfo downloadInfo) {
                                }

                                @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
                                public final void onPrepare(DownloadInfo downloadInfo) {
                                }

                                @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
                                public final void onProgress(DownloadInfo downloadInfo) {
                                }

                                @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
                                public final void onRetry(DownloadInfo downloadInfo, BaseException baseException) {
                                }

                                @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
                                public final void onRetryDelay(DownloadInfo downloadInfo, BaseException baseException) {
                                }

                                @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
                                public final void onStart(DownloadInfo downloadInfo) {
                                }

                                @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
                                public final void onCanceled(DownloadInfo downloadInfo) {
                                    BaseQrCodeShareHelper.LJJI(this, c1617770s5k);
                                }

                                @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
                                public final void onSuccessed(DownloadInfo downloadInfo) {
                                    C1617770s5k c1617770s5k2 = c1617770s5k;
                                    BaseQrCodeShareHelper baseQrCodeShareHelper = this;
                                    Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(strRelease2);
                                    Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile2, "decodeFile(...)");
                                    BaseQrCodeShareHelper.LJJIFFI(c1617770s5k2, baseQrCodeShareHelper, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile2);
                                }

                                @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
                                public final void onFailed(DownloadInfo downloadInfo, BaseException baseException) {
                                    C1484260ocP.LIZJ(this.LJIJI(), baseException, false);
                                    BaseQrCodeShareHelper.LJJI(this, c1617770s5k);
                                }
                            }, ListenerType.MAIN, false);
                            downloadTaskWith.download();
                        }
                    }
                } else {
                    List<Disposable> list5 = this.LJFF;
                    Observable<Bitmap> observableLJIIJ2 = LiveImageUtils.LJIIJ(c1617770s5k.LIZ);
                    C1637570sbg c1637570sbg2 = RxUtil.LIZ;
                    Disposable disposableSubscribe2 = observableLJIIJ2.compose(new C945080aal()).subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS505S0200000_32(c1617770s5k, this, 50), 120), new AConsumerS119S0100000_32((Function1) new ALambdaS505S0200000_32(this, c1617770s5k, 51), 120));
                    Intrinsics.checkNotNullExpressionValue(disposableSubscribe2, "subscribe(...)");
                    ((ArrayList) list5).add(disposableSubscribe2);
                }
            }
        }
    }

    public final void LJIL(List<C1617770s5k> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            ((C1617770s5k) obj).LIZLLL = i;
            i = i2;
        }
        this.LIZ = list;
    }

    public final boolean LJIILIIL(int i) {
        List<C1617750s5i> list = this.LIZIZ;
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (((C1617750s5i) it.next()).LIZJ == null) {
                    return false;
                }
            }
        }
        List<C1617770s5k> list2 = this.LIZ;
        if (list2 != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list2) {
                if (((C1617770s5k) obj).LIZLLL == i) {
                    arrayList.add(obj);
                }
            }
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                if (((C1617770s5k) it2.next()).LIZIZ == null) {
                    return false;
                }
            }
        }
        return true;
    }

    public static final void LJJI(BaseQrCodeShareHelper baseQrCodeShareHelper, C1617770s5k c1617770s5k) {
        if (baseQrCodeShareHelper.LJI == 1 && c1617770s5k.LIZIZ == null) {
            CopyOnWriteArrayList<C1618820s7R> copyOnWriteArrayList = baseQrCodeShareHelper.LJ;
            ArrayList arrayList = new ArrayList();
            Iterator<C1618820s7R> it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                C1618820s7R next = it.next();
                if (next.LIZ == c1617770s5k.LIZLLL) {
                    arrayList.add(next);
                }
            }
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                ((C1618820s7R) it2.next()).LIZJ.LIZIZ();
            }
            Iterator<C1618820s7R> it3 = baseQrCodeShareHelper.LJ.iterator();
            while (it3.hasNext()) {
                if (!it3.next().LIZJ.LIZ()) {
                    return;
                }
            }
            baseQrCodeShareHelper.LJI = 2;
            baseQrCodeShareHelper.LJIJJLI();
            return;
        }
        CopyOnWriteArrayList<C1618820s7R> copyOnWriteArrayList2 = baseQrCodeShareHelper.LJ;
        ArrayList arrayList2 = new ArrayList();
        Iterator<C1618820s7R> it4 = copyOnWriteArrayList2.iterator();
        while (it4.hasNext()) {
            C1618820s7R next2 = it4.next();
            if (next2.LIZ == c1617770s5k.LIZLLL) {
                arrayList2.add(next2);
            }
        }
        Iterator it5 = arrayList2.iterator();
        while (it5.hasNext()) {
            ((C1618820s7R) it5.next()).LIZJ.LIZJ();
        }
    }

    public static final void LJJIFFI(C1617770s5k c1617770s5k, BaseQrCodeShareHelper baseQrCodeShareHelper, Bitmap bitmap) {
        if (c1617770s5k.LIZIZ == null) {
            c1617770s5k.LIZIZ = bitmap;
            CopyOnWriteArrayList<C1618820s7R> copyOnWriteArrayList = baseQrCodeShareHelper.LJ;
            ArrayList arrayList = new ArrayList();
            Iterator<C1618820s7R> it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                C1618820s7R next = it.next();
                if (next.LIZ == c1617770s5k.LIZLLL) {
                    arrayList.add(next);
                }
            }
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                C1618820s7R c1618820s7R = (C1618820s7R) it2.next();
                baseQrCodeShareHelper.LJIIJJI(c1618820s7R.LIZIZ, bitmap, c1618820s7R.LIZLLL);
                C1618830s7S c1618830s7S = c1618820s7R.LIZJ;
                c1618830s7S.getClass();
                Intrinsics.checkNotNullParameter(bitmap, "bitmap");
                if (!c1618830s7S.LIZLLL) {
                    c1618830s7S.LIZLLL = true;
                    InterfaceC1618840s7T interfaceC1618840s7T = c1618830s7S.LIZ;
                    if (interfaceC1618840s7T != null) {
                        interfaceC1618840s7T.LIZ(bitmap);
                    }
                }
            }
            if (baseQrCodeShareHelper.LJIIL()) {
                baseQrCodeShareHelper.LJI = 0;
                Iterator<C1618820s7R> it3 = baseQrCodeShareHelper.LJ.iterator();
                while (it3.hasNext()) {
                    it3.next().LIZJ.LIZJ();
                }
                baseQrCodeShareHelper.LJIJJLI();
                return;
            }
            if (baseQrCodeShareHelper.LJIILIIL(c1617770s5k.LIZLLL)) {
                CopyOnWriteArrayList<C1618820s7R> copyOnWriteArrayList2 = baseQrCodeShareHelper.LJ;
                ArrayList arrayList2 = new ArrayList();
                Iterator<C1618820s7R> it4 = copyOnWriteArrayList2.iterator();
                while (it4.hasNext()) {
                    C1618820s7R next2 = it4.next();
                    if (next2.LIZ == c1617770s5k.LIZLLL) {
                        arrayList2.add(next2);
                    }
                }
                Iterator it5 = arrayList2.iterator();
                while (it5.hasNext()) {
                    ((C1618820s7R) it5.next()).LIZJ.LIZJ();
                }
            }
        }
    }

    @Override // X.InterfaceC1618870s7W
    public final ViewGroup LIZIZ(int i, Context context, InterfaceC1618840s7T callback, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(callback, "callback");
        return LJIJJ(LJIJ(), i, context, new C1618830s7S(callback), map, false);
    }

    @Override // X.InterfaceC1618870s7W
    public final ViewGroup LIZJ(int i, Context context, C1618860s7V c1618860s7V, Map map) {
        Intrinsics.checkNotNullParameter(context, "context");
        return LJIJJ(LJIILLIIL(), i, context, new C1618830s7S(c1618860s7V), map, true);
    }

    public final ViewGroup LJIJJ(int i, int i2, Context context, final C1618830s7S c1618830s7S, Map<String, String> map, final boolean z) throws Throwable {
        C1617770s5k c1617770s5k;
        final Bitmap bitmap;
        TextView textView;
        TextView textView2;
        if (i2 >= 0 && i2 < LJIIJ()) {
            FrameLayout frameLayout = new FrameLayout(context);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, new FrameLayout.LayoutParams(-2, -2));
            final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), i, frameLayout, true);
            if (map.containsKey("image_saving_guide") && (textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, LJIILJJIL())) != null) {
                textView2.setText((CharSequence) ((LinkedHashMap) map).get("image_saving_guide"));
            }
            if (map.containsKey("search_guide") && (textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, LJIIZILJ())) != null) {
                textView.setText((CharSequence) ((LinkedHashMap) map).get("search_guide"));
            }
            List<C1617730s5g> list = this.LIZJ;
            if (list != null) {
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    Function1<View, Unit> function1 = ((C1617730s5g) it.next()).LIZ;
                    Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                    function1.invoke(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                }
            }
            List<C1617740s5h> list2 = this.LIZLLL;
            if (list2 != null) {
                for (C1617740s5h c1617740s5h : list2) {
                    Bitmap bitmap2 = c1617740s5h.LIZ;
                    if (bitmap2 != null) {
                        Function2<? super View, ? super Bitmap, Unit> function2 = c1617740s5h.LIZIZ;
                        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                        function2.invoke(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, bitmap2);
                    }
                }
            }
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            this.LJ.add(new C1618820s7R(i2, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, c1618830s7S, z));
            List<C1617750s5i> list3 = this.LIZIZ;
            if (list3 != null) {
                for (final C1617750s5i c1617750s5i : list3) {
                    final Bitmap bitmap3 = c1617750s5i.LIZJ;
                    if (bitmap3 != null) {
                        MainThreadPostUtils.LJ(new Runnable() { // from class: X.0s5j
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                Function2<View, Bitmap, Unit> function22 = c1617750s5i.LIZIZ;
                                View view = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
                                Intrinsics.checkNotNull(view);
                                function22.invoke(view, bitmap3);
                            }
                        });
                    }
                }
            }
            List<C1617770s5k> list4 = this.LIZ;
            if (list4 != null && (c1617770s5k = list4.get(i2)) != null && (bitmap = c1617770s5k.LIZIZ) != null) {
                MainThreadPostUtils.LJ(new Runnable() { // from class: X.0s7Q
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        BaseQrCodeShareHelper baseQrCodeShareHelper = this.a;
                        View view = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
                        Intrinsics.checkNotNull(view);
                        baseQrCodeShareHelper.LJIIJJI(view, bitmap, z);
                        C1618830s7S c1618830s7S2 = c1618830s7S;
                        Bitmap bitmap4 = bitmap;
                        c1618830s7S2.getClass();
                        Intrinsics.checkNotNullParameter(bitmap4, "bitmap");
                        if (!c1618830s7S2.LIZLLL) {
                            c1618830s7S2.LIZLLL = true;
                            InterfaceC1618840s7T interfaceC1618840s7T = c1618830s7S2.LIZ;
                            if (interfaceC1618840s7T != null) {
                                interfaceC1618840s7T.LIZ(bitmap4);
                            }
                        }
                    }
                });
            }
            if (LJIILIIL(i2)) {
                c1618830s7S.LIZJ();
            } else if (this.LJI != 1) {
                LJJ();
            }
            if (z) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.measure(View.MeasureSpec.makeMeasureSpec((int) UtilityKotlinExtentionsKt.LJIIIZ(LJIILL()), 1073741824), View.MeasureSpec.makeMeasureSpec(UtilityKotlinExtentionsKt.LJIIJ(0), 0));
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.layout(0, 0, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.getMeasuredWidth(), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.getMeasuredHeight());
            }
            return frameLayout;
        }
        return null;
    }
}
