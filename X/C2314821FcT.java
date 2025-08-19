package X;

import bytekn.foundation.io.file.FileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.effectmanager.common.model.UrlModel;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.ProviderEffect;
import com.ss.android.ugc.effectmanager.effect.model.RemoteAssetModel;
import com.ss.ugc.effectplatform.EpABConfig;
import com.ss.ugc.effectplatform.model.net.InfoStickerEffect;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__IndentKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.1FcT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2314821FcT {
    public static final C2314821FcT LIZ = new C2314821FcT();

    public static String LIZIZ(ProviderEffect effect) {
        String url;
        Intrinsics.checkNotNullParameter(effect, "effect");
        ProviderEffect.StickerBean sticker_info = effect.getSticker_info();
        if (sticker_info == null || (url = sticker_info.getUrl()) == null) {
            return "";
        }
        return url;
    }

    public static boolean LIZJ(UrlModel urlModel) {
        List<String> url_list;
        if (urlModel == null || (url_list = urlModel.getUrl_list()) == null || url_list.isEmpty()) {
            return true;
        }
        return false;
    }

    public static List LIZ(String str, List list) {
        if (list == null || str == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(Intrinsics.stringPlus((String) it.next(), str));
        }
        return arrayList;
    }

    public static void LJFF(String str, List list) {
        if (list == null) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Effect effect = (Effect) it.next();
            if (!C1020003s3.LIZIZ(str)) {
                Intrinsics.checkNotNull(str);
                effect.setRecId(str);
            }
        }
    }

    public static void LJ(String parentDir, List list) {
        Intrinsics.checkNotNullParameter(parentDir, "parentDir");
        if (list == null) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Effect effect = (Effect) it.next();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(parentDir);
            FileManager.LIZ.getClass();
            String str = FileManager.LJFF;
            sb.append(str);
            sb.append(StringsKt__StringsJVMKt.replace$default(StringsKt__StringsJVMKt.replace$default(effect.getId(), "\"", "_", false, 4, (Object) null), "/", "_", false, 4, (Object) null));
            sb.append(".zip");
            effect.setZipPath(StringBuilderCache.release(sb));
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(parentDir);
            sb2.append(str);
            sb2.append(StringsKt__StringsJVMKt.replace$default(StringsKt__StringsJVMKt.replace$default(effect.getId(), "\"", "_", false, 4, (Object) null), "/", "_", false, 4, (Object) null));
            effect.setUnzipPath(StringBuilderCache.release(sb2));
        }
    }

    public static void LJII(String parentDir, List remoteAssetModel) {
        Intrinsics.checkNotNullParameter(parentDir, "parentDir");
        Intrinsics.checkNotNullParameter(remoteAssetModel, "remoteAssetModel");
        Iterator it = remoteAssetModel.iterator();
        while (it.hasNext()) {
            RemoteAssetModel remoteAssetModel2 = (RemoteAssetModel) it.next();
            if (remoteAssetModel2.getFile_uri().length() > 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(parentDir);
                FileManager.LIZ.getClass();
                String str = FileManager.LJFF;
                sb.append(str);
                sb.append(remoteAssetModel2.getResource_type());
                sb.append(str);
                sb.append(remoteAssetModel2.getFile_uri());
                remoteAssetModel2.setFilePath(StringBuilderCache.release(sb));
            }
        }
    }

    public static void LJI(String parentDir, List list) {
        String strSubstring;
        Intrinsics.checkNotNullParameter(parentDir, "parentDir");
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                InfoStickerEffect infoStickerEffect = (InfoStickerEffect) it.next();
                Integer source = infoStickerEffect.getSource();
                if (source != null) {
                    if (source.intValue() == 1) {
                        Effect loki_effect = infoStickerEffect.getLoki_effect();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(parentDir);
                        FileManager.LIZ.getClass();
                        String str = FileManager.LJFF;
                        sb.append(str);
                        sb.append(infoStickerEffect.getLoki_effect().getId());
                        sb.append(".zip");
                        loki_effect.setZipPath(StringBuilderCache.release(sb));
                        Effect loki_effect2 = infoStickerEffect.getLoki_effect();
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(parentDir);
                        sb2.append(str);
                        sb2.append(infoStickerEffect.getLoki_effect().getId());
                        loki_effect2.setUnzipPath(StringBuilderCache.release(sb2));
                    } else if (source.intValue() == 2) {
                        C2314821FcT c2314821FcT = LIZ;
                        ProviderEffect sticker = infoStickerEffect.getSticker();
                        c2314821FcT.getClass();
                        String strLIZIZ = LIZIZ(sticker);
                        int iLastIndexOf$default = StringsKt__StringsKt.lastIndexOf$default((CharSequence) strLIZIZ, "/", 0, false, 6, (Object) null);
                        int iLastIndexOf$default2 = StringsKt__StringsKt.lastIndexOf$default((CharSequence) strLIZIZ, ".", 0, false, 6, (Object) null);
                        int iLastIndexOf$default3 = StringsKt__StringsKt.lastIndexOf$default((CharSequence) strLIZIZ, "?", 0, false, 6, (Object) null);
                        if (1 <= iLastIndexOf$default && iLastIndexOf$default < iLastIndexOf$default2) {
                            if (iLastIndexOf$default2 >= iLastIndexOf$default3) {
                                iLastIndexOf$default3 = strLIZIZ.length();
                            }
                            strSubstring = strLIZIZ.substring(iLastIndexOf$default2, iLastIndexOf$default3);
                            Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                        } else {
                            strSubstring = "";
                        }
                        ProviderEffect sticker2 = infoStickerEffect.getSticker();
                        StringBuilder sb3 = new StringBuilder();
                        sb3.append(parentDir);
                        FileManager.LIZ.getClass();
                        sb3.append(FileManager.LJFF);
                        sb3.append(infoStickerEffect.getSticker().getId());
                        sb3.append('_');
                        sb3.append(strLIZIZ.hashCode());
                        sb3.append(strSubstring);
                        sticker2.setPath(sb3.toString());
                    }
                }
            }
        }
    }

    public static C1CYO LJIIIZ(String zipFilePath, String unzipTempPath) {
        C1CYO c1cyo;
        Intrinsics.checkNotNullParameter(zipFilePath, "zipFilePath");
        Intrinsics.checkNotNullParameter(unzipTempPath, "unzipTempPath");
        EpABConfig.INSTANCE.getClass();
        boolean z = EpABConfig.LJIILIIL;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (z) {
            if (FileManager.LIZ.LJIIIZ(zipFilePath, unzipTempPath)) {
                c1cyo = new C1CYO(true, true);
            } else {
                C2318031Fhe c2318031Fhe = C2318031Fhe.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("fallback to old unzip method for zipFilePath: ");
                sb.append(zipFilePath);
                sb.append(", unzipTempPath: ");
                sb.append(unzipTempPath);
                String strRelease = StringBuilderCache.release(sb);
                c2318031Fhe.getClass();
                C2318031Fhe.LIZIZ("unzip_opt", strRelease, null);
                c1cyo = new C1CYO(FileManager.LJIIZILJ(zipFilePath, unzipTempPath), false);
            }
        } else {
            FileManager.LIZ.getClass();
            c1cyo = new C1CYO(FileManager.LJIIZILJ(zipFilePath, unzipTempPath), false);
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        C2318031Fhe c2318031Fhe2 = C2318031Fhe.LIZ;
        String strTrimMargin$default = StringsKt__IndentKt.trimMargin$default("\n            |enableUnzipOpt: " + z + ",\n            |unzipResult: " + c1cyo.LIZ + ",\n            |nativeSuccess: " + c1cyo.LIZIZ + "\n            |unzip耗时: " + jCurrentTimeMillis2 + "ms,\n            |zipFilePath: " + zipFilePath + "\n            |unzipTempPath: " + unzipTempPath + "\n            ", null, 1, null);
        c2318031Fhe2.getClass();
        C2318031Fhe.LIZJ("unzip_opt", strTrimMargin$default);
        return c1cyo;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00c3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJIIIIZZ(java.util.List r10, java.util.List r11) {
        /*
            Method dump skipped, instructions count: 445
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2314821FcT.LJIIIIZZ(java.util.List, java.util.List):void");
    }

    public static void LIZLLL(String parentDir, String str, List list) {
        String str2;
        Intrinsics.checkNotNullParameter(parentDir, "parentDir");
        if (list == null) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Effect effect = (Effect) it.next();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(parentDir);
            FileManager.LIZ.getClass();
            String str3 = FileManager.LJFF;
            sb.append(str3);
            sb.append(effect.getId());
            sb.append(".zip");
            effect.setZipPath(StringBuilderCache.release(sb));
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(parentDir);
            sb2.append(str3);
            sb2.append(effect.getId());
            effect.setUnzipPath(StringBuilderCache.release(sb2));
            if (str == null) {
                str2 = "";
            } else {
                str2 = str;
            }
            effect.setPanel(str2);
        }
    }
}
