package X;

import Y.AComparatorS95S0000000_45;
import android.content.ContentUris;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.content.pm.Signature;
import android.content.res.Resources;
import android.database.Cursor;
import android.net.Uri;
import android.os.CancellationSignal;
import androidx.core.content.res.FontResourcesParserCompat;
import androidx.core.provider.FontRequest;
import androidx.core.provider.FontsContractCompat;
import com.GlobalProxyLancet;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* renamed from: X.1A1Z, reason: invalid class name */
/* loaded from: classes41.dex */
public final class C1A1Z {
    public static final AComparatorS95S0000000_45 LIZ = new AComparatorS95S0000000_45(0);

    public static int LIZ(Cursor cursor, String str) {
        if (HeliosOptimize.shouldSkip(104503, cursor)) {
            return cursor.getColumnIndex(str);
        }
        Object[] objArr = {str};
        if (HeliosOptimize.shouldSkip(104503, cursor, objArr)) {
            return cursor.getColumnIndex(str);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)I");
        extraInfo.setHashTokenValue(-55295434);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, "int", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return ((Integer) resultPreInvoke.getReturnValue()).intValue();
        }
        int columnIndex = cursor.getColumnIndex(str);
        heliosApiHook.postInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, Integer.valueOf(columnIndex), extraInfo, true);
        return columnIndex;
    }

    public static ProviderInfo LIZJ(PackageManager packageManager, FontRequest fontRequest, Resources resources) throws Resources.NotFoundException, PackageManager.NameNotFoundException {
        List<List<byte[]>> listLIZIZ;
        String providerAuthority = fontRequest.getProviderAuthority();
        ProviderInfo providerInfoResolveContentProvider = packageManager.resolveContentProvider(providerAuthority, 0);
        if (providerInfoResolveContentProvider != null) {
            if (providerInfoResolveContentProvider.packageName.equals(fontRequest.getProviderPackage())) {
                Signature[] signatureArr = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(packageManager, providerInfoResolveContentProvider.packageName, 64).signatures;
                ArrayList arrayList = new ArrayList();
                for (Signature signature : signatureArr) {
                    arrayList.add(signature.toByteArray());
                }
                AComparatorS95S0000000_45 aComparatorS95S0000000_45 = LIZ;
                Collections.sort(arrayList, aComparatorS95S0000000_45);
                if (fontRequest.getCertificates() != null) {
                    listLIZIZ = fontRequest.getCertificates();
                } else {
                    listLIZIZ = FontResourcesParserCompat.LIZIZ(fontRequest.getCertificatesArrayResId(), resources);
                }
                for (int i = 0; i < listLIZIZ.size(); i++) {
                    ArrayList arrayList2 = new ArrayList(listLIZIZ.get(i));
                    Collections.sort(arrayList2, aComparatorS95S0000000_45);
                    if (arrayList.size() == arrayList2.size()) {
                        for (int i2 = 0; i2 < arrayList.size(); i2++) {
                            if (Arrays.equals((byte[]) arrayList.get(i2), (byte[]) arrayList2.get(i2))) {
                            }
                        }
                        return providerInfoResolveContentProvider;
                    }
                }
                return null;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Found content provider ");
            sb.append(providerAuthority);
            sb.append(", but package was not ");
            sb.append(fontRequest.getProviderPackage());
            throw new PackageManager.NameNotFoundException(StringBuilderCache.release(sb));
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("No package found for authority: ");
        sb2.append(providerAuthority);
        throw new PackageManager.NameNotFoundException(StringBuilderCache.release(sb2));
    }

    public static FontsContractCompat.FontFamilyResult LIZIZ(Context context, CancellationSignal cancellationSignal, FontRequest fontRequest) throws Resources.NotFoundException, PackageManager.NameNotFoundException {
        int i;
        int i2;
        Uri uriWithAppendedId;
        int i3;
        boolean z;
        ProviderInfo providerInfoLIZJ = LIZJ(context.getPackageManager(), fontRequest, context.getResources());
        Cursor cursorLIZ = null;
        if (providerInfoLIZJ == null) {
            return FontsContractCompat.FontFamilyResult.create(1, null);
        }
        String str = providerInfoLIZJ.authority;
        ArrayList arrayList = new ArrayList();
        Uri uriBuild = new Uri.Builder().scheme(MiPushMessage.KEY_CONTENT).authority(str).build();
        Uri uriBuild2 = new Uri.Builder().scheme(MiPushMessage.KEY_CONTENT).authority(str).appendPath("file").build();
        try {
            cursorLIZ = C822050W6m.LIZ(context.getContentResolver(), uriBuild, new String[]{"_id", "file_id", "font_ttc_index", "font_variation_settings", "font_weight", "font_italic", "result_code"}, "query = ?", new String[]{fontRequest.getQuery()}, null, cancellationSignal);
            if (cursorLIZ != null) {
                if (cursorLIZ.getCount() > 0) {
                    int iLIZ = LIZ(cursorLIZ, "result_code");
                    arrayList = new ArrayList();
                    int iLIZ2 = LIZ(cursorLIZ, "_id");
                    int iLIZ3 = LIZ(cursorLIZ, "file_id");
                    int iLIZ4 = LIZ(cursorLIZ, "font_ttc_index");
                    int iLIZ5 = LIZ(cursorLIZ, "font_weight");
                    int iLIZ6 = LIZ(cursorLIZ, "font_italic");
                    while (cursorLIZ.moveToNext()) {
                        if (iLIZ != -1) {
                            i = cursorLIZ.getInt(iLIZ);
                        } else {
                            i = 0;
                        }
                        if (iLIZ4 != -1) {
                            i2 = cursorLIZ.getInt(iLIZ4);
                        } else {
                            i2 = 0;
                        }
                        if (iLIZ3 == -1) {
                            uriWithAppendedId = ContentUris.withAppendedId(uriBuild, cursorLIZ.getLong(iLIZ2));
                        } else {
                            uriWithAppendedId = ContentUris.withAppendedId(uriBuild2, cursorLIZ.getLong(iLIZ3));
                        }
                        if (iLIZ5 != -1) {
                            i3 = cursorLIZ.getInt(iLIZ5);
                        } else {
                            i3 = 400;
                        }
                        if (iLIZ6 != -1 && cursorLIZ.getInt(iLIZ6) == 1) {
                            z = true;
                        } else {
                            z = false;
                        }
                        arrayList.add(FontsContractCompat.FontInfo.create(uriWithAppendedId, i2, i3, z, i));
                    }
                }
                cursorLIZ.close();
            }
            return FontsContractCompat.FontFamilyResult.create(0, (FontsContractCompat.FontInfo[]) arrayList.toArray(new FontsContractCompat.FontInfo[0]));
        } catch (Throwable th) {
            if (cursorLIZ != null) {
                cursorLIZ.close();
            }
            throw th;
        }
    }
}
