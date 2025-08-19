package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.lighten.core.converter.BaseImageUrlModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0zEF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1892120zEF implements InterfaceC1892530zEu<Object, BaseImageUrlModel> {
    public static final C1892160zEJ LJ = new Object() { // from class: X.0zEJ
    };
    public static final C1892120zEF LJFF = new C1892120zEF();
    public Pattern LIZ;
    public String LIZIZ;
    public boolean LIZJ;
    public boolean LIZLLL = true;

    public C1892120zEF() {
        LIZJ();
    }

    public final Pattern LIZJ() {
        int iLIZJ;
        String strLIZ;
        String strLIZIZ;
        boolean z;
        boolean z2;
        boolean z3;
        Pattern pattern = this.LIZ;
        if (pattern != null) {
            return pattern;
        }
        try {
            C1892150zEI c1892150zEI = (C1892150zEI) ABManager.getInstance().getValue(true, "image_crop_config_v3", 31744, C1892150zEI.class);
            if (c1892150zEI != null) {
                iLIZJ = c1892150zEI.LIZJ();
            } else {
                iLIZJ = 0;
            }
            if (c1892150zEI != null) {
                strLIZ = c1892150zEI.LIZ();
            } else {
                strLIZ = null;
            }
            if (c1892150zEI == null) {
                strLIZIZ = null;
            } else {
                strLIZIZ = c1892150zEI.LIZIZ();
            }
            this.LIZIZ = strLIZIZ;
            if (iLIZJ != 0) {
                z = true;
            } else {
                z = false;
            }
            this.LIZLLL = z;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ima.ima20", "gtos1impat1", "java/lang/Throwable", ProfileManager.VERSION);
            this.LIZLLL = false;
        }
        if (iLIZJ == 2) {
            if (strLIZ != null && strLIZ.length() != 0) {
                z2 = false;
            } else {
                z2 = true;
            }
            if (!z2) {
                String str = this.LIZIZ;
                if (str != null && str.length() != 0) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                if (!z3) {
                    this.LIZJ = true;
                    this.LIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile(strLIZ);
                    return this.LIZ;
                }
            }
        }
        this.LIZJ = false;
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:113:0x003e, code lost:
    
        r10 = null;
     */
    @Override // X.InterfaceC1892530zEu
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.bytedance.lighten.core.converter.BaseImageUrlModel LIZ(com.bytedance.lighten.core.LightenImageRequestBuilder r19, java.lang.Object r20) {
        /*
            Method dump skipped, instructions count: 541
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1892120zEF.LIZ(com.bytedance.lighten.core.LightenImageRequestBuilder, java.lang.Object):com.bytedance.lighten.core.converter.BaseImageUrlModel");
    }

    public static void LIZIZ(C2226908hE imageUrlModel, boolean z, boolean z2) {
        String str;
        String strRelease;
        Intrinsics.checkNotNullParameter(imageUrlModel, "imageUrlModel");
        if (z && z2) {
            str = "ilog=not_shrink_test";
        } else {
            str = "ilog=not_shrink";
        }
        List<String> list = imageUrlModel.LIZIZ;
        ArrayList arrayList = null;
        if (list != null) {
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            for (String str2 : list) {
                Intrinsics.checkNotNull(str2);
                if (StringsKt__StringsKt.contains$default((CharSequence) str2, (CharSequence) "?", false, 2, (Object) null)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(str2);
                    sb.append('&');
                    sb.append(str);
                    strRelease = StringBuilderCache.release(sb);
                } else {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(str2);
                    sb2.append('?');
                    sb2.append(str);
                    strRelease = StringBuilderCache.release(sb2);
                }
                arrayList2.add(strRelease);
            }
            arrayList = arrayList2;
        }
        imageUrlModel.LIZIZ = arrayList;
    }
}
