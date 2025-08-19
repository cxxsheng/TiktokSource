package Y;

import X.C0XDU;
import X.C1875930yo8;
import X.C1900810zSG;
import X.C2399681Iq3;
import X.C438840H2p;
import X.C483580Ir3;
import X.InterfaceC1878920ysx;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.BitmapUtils;
import com.bytedance.common.utility.DigestUtils;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateCover;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.keva.Keva;
import com.bytedance.lighten.core.ImagePiplinePriority;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.hidden_watermark.NativeHiddenWatermarkUtils;
import com.facebook.cache.common.CacheKey;
import com.facebook.imagepipeline.cache.BufferedDiskCache;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.services.IFoundationAVService;
import com.ss.android.ugc.aweme.servicimpl.pixelplastic.smart.AlbumAutoFilmChosenResultImpl;
import com.ss.android.ugc.aweme.tc21.picture.SharePictureDialog;
import com.ss.android.ugc.aweme.video.FileHelper;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes32.dex */
public class ACallableS130S0200000_37 implements Callable {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            case 2:
                return call$2(this);
            case 3:
                return call$0();
            case 4:
                return call$1();
            case 5:
                return call$2();
            case 6:
                return call$6(this);
            case 7:
                return call$7(this);
            case 8:
                return call$8(this);
            case 9:
                return call$9(this);
            default:
                return null;
        }
    }

    public Void call$1() {
        ((BufferedDiskCache) this.l1).mFileCache.clearByPercentage((Double) this.l0);
        return null;
    }

    public Boolean call$2() {
        return Boolean.valueOf(((BufferedDiskCache) this.l1).checkInStagingAreaAndFileCache((CacheKey) this.l0));
    }

    public Void call$0() {
        try {
            if (C2399681Iq3.isTracing()) {
                C2399681Iq3.beginSection("BufferedDiskCache#remove");
            }
            ((BufferedDiskCache) this.l1).mStagingArea.remove((CacheKey) this.l0);
            ((BufferedDiskCache) this.l1).mFileCache.remove((CacheKey) this.l0);
        } finally {
            if (C2399681Iq3.isTracing()) {
                C2399681Iq3.endSection();
            }
        }
    }

    public static final Object call$0(ACallableS130S0200000_37 aCallableS130S0200000_37) {
        InterfaceC1878920ysx interfaceC1878920ysx = (InterfaceC1878920ysx) aCallableS130S0200000_37.l0;
        if (interfaceC1878920ysx != null) {
            interfaceC1878920ysx.onFailed((Exception) aCallableS130S0200000_37.l1);
            return Unit.INSTANCE;
        }
        return null;
    }

    public static final Object call$1(ACallableS130S0200000_37 aCallableS130S0200000_37) {
        InterfaceC1878920ysx interfaceC1878920ysx = (InterfaceC1878920ysx) aCallableS130S0200000_37.l0;
        if (interfaceC1878920ysx != null) {
            interfaceC1878920ysx.onSuccess((String[]) aCallableS130S0200000_37.l1);
            return Unit.INSTANCE;
        }
        return null;
    }

    public static final Object call$7(ACallableS130S0200000_37 aCallableS130S0200000_37) {
        C1900810zSG.LIZJ = false;
        IFoundationAVService.IFetchResourcesListener iFetchResourcesListener = (IFoundationAVService.IFetchResourcesListener) aCallableS130S0200000_37.l0;
        if (iFetchResourcesListener != null) {
            iFetchResourcesListener.onFailed((Exception) aCallableS130S0200000_37.l1);
            return Unit.INSTANCE;
        }
        return null;
    }

    public static final Object call$8(ACallableS130S0200000_37 aCallableS130S0200000_37) {
        String str = C1900810zSG.LIZ;
        String[] strArr = (String[]) aCallableS130S0200000_37.l0;
        C1900810zSG.LIZLLL = strArr;
        C1900810zSG.LIZJ = true;
        IFoundationAVService.IFetchResourcesListener iFetchResourcesListener = (IFoundationAVService.IFetchResourcesListener) aCallableS130S0200000_37.l1;
        if (iFetchResourcesListener != null) {
            iFetchResourcesListener.onSuccess(strArr);
            return Unit.INSTANCE;
        }
        return null;
    }

    public static final Object call$6(ACallableS130S0200000_37 aCallableS130S0200000_37) {
        String url;
        CKGenericTemplateCover cKGenericTemplateCover;
        List<CKGenericTemplateModel> list = ((C1875930yo8) aCallableS130S0200000_37.l0).LIZLLL;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            HashMap<String, CKGenericTemplateCover> cover_map = ((CKGenericTemplateModel) it.next()).getCover_map();
            if (cover_map == null || (cKGenericTemplateCover = cover_map.get("cover")) == null || (url = cKGenericTemplateCover.getUrl()) == null) {
                url = "";
            }
            arrayList.add(url);
        }
        AlbumAutoFilmChosenResultImpl albumAutoFilmChosenResultImpl = (AlbumAutoFilmChosenResultImpl) aCallableS130S0200000_37.l1;
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            String str = (String) it2.next();
            if (str.length() > 0) {
                LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(str);
                lightenImageRequestBuilderLoad.LIZLLL = albumAutoFilmChosenResultImpl.a;
                lightenImageRequestBuilderLoad.LJJIIJZLJL = ImagePiplinePriority.LOW;
                lightenImageRequestBuilderLoad.loadBitmap();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Object call$9(ACallableS130S0200000_37 aCallableS130S0200000_37) {
        String strMd5Hex = DigestUtils.md5Hex(String.valueOf(System.currentTimeMillis()));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("share_card_");
        sb.append(strMd5Hex);
        sb.append(".png");
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(((SharePictureDialog) aCallableS130S0200000_37.l0).getContext()));
        sb2.append("/share/");
        String strRelease2 = StringBuilderCache.release(sb2);
        T t2 = ((Ref.ObjectRef) aCallableS130S0200000_37.l1).element;
        if (t2 != 0) {
            SharePictureDialog sharePictureDialog = (SharePictureDialog) aCallableS130S0200000_37.l0;
            if (sharePictureDialog.mShareType == 4) {
                Bitmap bitmap = (Bitmap) t2;
                C0XDU c0xdu = sharePictureDialog.mQrShareHolder;
                if (c0xdu == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mQrShareHolder");
                    c0xdu = null;
                }
                String str = c0xdu.LJIILLIIL;
                if (str == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("hiddenWatermarkInfo");
                    str = null;
                }
                int i = C438840H2p.LIZ;
                try {
                    NativeHiddenWatermarkUtils.addWatermarkWithString(bitmap, str, str.length(), 1);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.sd.hidden_watermark.HiddenWartermarkUtils", "addHiddenString", "java/lang/Throwable", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                }
            }
        }
        boolean zSaveBitmapToSD = BitmapUtils.saveBitmapToSD((Bitmap) ((Ref.ObjectRef) aCallableS130S0200000_37.l1).element, strRelease2, strRelease);
        if (zSaveBitmapToSD) {
            CrashlyticsWrapper.log(4, "ShareActivity", "SharePictureDialog, saveBitmapToSD success");
            File file = new File(strRelease2, strRelease);
            AppContextManager appContextManager = AppContextManager.INSTANCE;
            String path = new File(C483580Ir3.LIZ(appContextManager.getApplicationContext()), file.getName()).getPath();
            FileHelper.LIZIZ(file.getPath(), path);
            Context applicationContext = appContextManager.getApplicationContext();
            Intrinsics.checkNotNull(path);
            Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoFromSp = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoFromSp(applicationContext.getApplicationContext(), "share_command", 0);
            String string = kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoFromSp.getString("img_command_list", null);
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            if (!TextUtils.isEmpty(string)) {
                Intrinsics.checkNotNull(string);
                String[] strArr = (String[]) StringsKt__StringsKt.split$default((CharSequence) string, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null).toArray(new String[0]);
                linkedHashSet.addAll(Arrays.asList(Arrays.copyOf(strArr, strArr.length)));
            }
            if (linkedHashSet.size() >= 5) {
                Iterator it = linkedHashSet.iterator();
                Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                if (it.hasNext()) {
                    Object next = it.next();
                    Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                    linkedHashSet.remove(next);
                }
            }
            linkedHashSet.add(path);
            StringBuilder sb3 = new StringBuilder();
            Iterator it2 = linkedHashSet.iterator();
            Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
            while (it2.hasNext()) {
                Object next2 = it2.next();
                Intrinsics.checkNotNullExpressionValue(next2, "next(...)");
                sb3.append((String) next2);
                sb3.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            }
            kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoFromSp.storeString("img_command_list", sb3.toString());
            CrashlyticsWrapper.log(4, "ShareActivity", "saveImgFileName");
            Context applicationContext2 = AppContextManager.INSTANCE.getApplicationContext();
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("file://");
            sb4.append(path);
            applicationContext2.sendBroadcast(new Intent("android.intent.action.MEDIA_SCANNER_SCAN_FILE", Uri.parse(StringBuilderCache.release(sb4))));
        }
        return Boolean.valueOf(zSaveBitmapToSD);
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0145  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object call$2(Y.ACallableS130S0200000_37 r24) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 984
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACallableS130S0200000_37.call$2(Y.ACallableS130S0200000_37):java.lang.Object");
    }

    public ACallableS130S0200000_37(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj2;
        this.l1 = obj;
    }
}
