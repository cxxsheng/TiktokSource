package X;

import android.content.Context;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.ec.core.utils.StringExtensionsKt;
import com.bytedance.android.livesdk.livecommerce.broadcast.ui.LiveFlashViewModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lego.experiment.EnvDetectWindow;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.15YU, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C15YU {
    public static final C20580615Yj LJIJ = new C20580615Yj();
    public final Context LIZ;
    public final LiveFlashViewModel LIZIZ;
    public final String LIZJ;
    public final C15YS LIZLLL;
    public final C15YB LJ;
    public final C15YM LJFF;
    public final C15YJ LJI;
    public final C15YB LJII;
    public final C15YB LJIIIIZZ;
    public final C15YT LJIIIZ;
    public final C15YL LJIIJ;
    public C20580315Yg LJIIJJI;
    public List<? extends C20581015Yn> LJIIL;
    public List<C20579815Yb> LJIILIIL;
    public boolean LJIILJJIL;
    public C15YB LJIILL;
    public C15YB LJIILLIIL;
    public C20580715Yk LJIIZILJ;

    public final Integer LIZJ() {
        C20581015Yn c20581015Yn;
        C15YB c15yb;
        List<? extends C20581015Yn> list = this.LJIIL;
        if (list != null) {
            c20581015Yn = list.get(1);
        } else {
            c20581015Yn = null;
        }
        if (!(c20581015Yn instanceof C15YB) || (c15yb = (C15YB) c20581015Yn) == null) {
            return null;
        }
        return Integer.valueOf(C15YV.LJ(100, c15yb.LJIIIIZZ));
    }

    public final String LJ() {
        StringBuilder sb = new StringBuilder();
        String str = this.LJI.LIZJ;
        String str2 = "";
        if (str == null) {
            str = "";
        }
        sb.append(str);
        String str3 = this.LIZIZ.f6815t;
        if (str3 != null) {
            sb.append(LIZLLL(str3));
        }
        String str4 = this.LJI.LIZLLL;
        if (str4 != null) {
            str2 = str4;
        }
        sb.append(str2);
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public static String LIZLLL(String str) {
        int length = str.length();
        if (length > 1) {
            if (length == 2) {
                char cCharAt = str.charAt(0);
                StringBuilder sb = StringBuilderCache.get();
                sb.append(cCharAt);
                sb.append("*");
                return StringBuilderCache.release(sb);
            }
            StringBuilder sb2 = new StringBuilder(String.valueOf(str.charAt(0)));
            int iCoerceAtMost = RangesKt___RangesKt.coerceAtMost(length - 2, 4);
            for (int i = 0; i < iCoerceAtMost; i++) {
                sb2.append("*");
            }
            sb2.append(String.valueOf(str.charAt(length - 1)));
            String string = sb2.toString();
            Intrinsics.checkNotNull(string);
            return string;
        }
        return str;
    }

    public final void LJFF(List<? extends C20581015Yn> list) {
        C15YB c15yb;
        C15YX c15yx;
        if (list == null) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        for (C20581015Yn c20581015Yn : list) {
            if ((c20581015Yn instanceof C15YB) && (c15yx = (c15yb = (C15YB) c20581015Yn).LJII) != null && c15yx.LJFF()) {
                if (c15yb.LJIILL.size() > 1) {
                    sb.append((String) CollectionsKt___CollectionsKt.first((List) c15yb.LJIILL));
                } else {
                    sb.append(c15yb.LJIIIIZZ);
                }
            }
        }
        this.LJI.LIZJ = sb.toString();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final C15YB LIZIZ(C15YX c15yx, Map<String, ? extends List<String>> map) {
        String strString;
        List<String> listEmptyList;
        List<String> listLIZLLL;
        Object objFirstOrNull;
        JSONObject jSONObjectOrNull;
        JSONObject jSONObjectOptJSONObject;
        JSONArray jSONArrayOptJSONArray;
        int i;
        String str;
        if (c15yx.LJIIIIZZ()) {
            if (c15yx.LJIIIZ()) {
                strString = PluginResourcesKt.string(this.LIZ, R.string.__res_0x7f11283f);
            } else if (c15yx.LJFF()) {
                strString = PluginResourcesKt.string(this.LIZ, R.string.__res_0x7f11282d, Integer.valueOf(C15YV.LIZLLL()), Integer.valueOf(C15YV.LIZJ()));
            } else {
                strString = PluginResourcesKt.string(this.LIZ, R.string.__res_0x7f11283e, 20);
            }
        } else if (c15yx.LJIIIZ()) {
            strString = PluginResourcesKt.string(this.LIZ, R.string.__res_0x7f112838);
        } else {
            strString = PluginResourcesKt.string(this.LIZ, R.string.__res_0x7f112837, 20);
        }
        String strLIZJ = c15yx.LIZJ();
        String strString2 = "";
        if (strLIZJ == null) {
            strLIZJ = "";
        }
        C15YB c15yb = new C15YB(strLIZJ, strString, !c15yx.LJIIIZ());
        c15yb.LIZ = c15yx.LJIIIIZZ();
        c15yb.LJII = c15yx;
        c15yb.LJFF = Intrinsics.areEqual(PluginResourcesKt.string(this.LIZ, R.string.__res_0x7f11280a), c15yx.LIZJ());
        c15yb.LJI = c15yx.LJII();
        if (c15yx.LJIIIIZZ()) {
            if (Intrinsics.areEqual(PluginResourcesKt.string(this.LIZ, R.string.__res_0x7f11280a), c15yx.LIZJ())) {
                String strLIZIZ = c15yx.LIZIZ();
                if (strLIZIZ != null && (jSONObjectOrNull = StringExtensionsKt.toJSONObjectOrNull(strLIZIZ)) != null && (jSONObjectOptJSONObject = jSONObjectOrNull.optJSONObject("group")) != null && (jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("本类目已有资质品牌")) != null && jSONArrayOptJSONArray.length() > 0 && (i = JSONArrayProtectorUtils.getInt(jSONArrayOptJSONArray, 0)) > -1) {
                    List<String> listLIZLLL2 = c15yx.LIZLLL();
                    if (listLIZLLL2 != null && (str = (String) CollectionsKt___CollectionsKt.getOrNull(listLIZLLL2, i)) != null) {
                        strString2 = str;
                    }
                } else {
                    strString2 = PluginResourcesKt.string(this.LIZ, R.string.__res_0x7f112836);
                }
                c15yb.LJIILJJIL = strString2;
                listEmptyList = CollectionsKt__CollectionsJVMKt.listOf(strString2);
            } else if (map == null || (listEmptyList = map.get(c15yx.LIZJ())) == null || !Boolean.valueOf(!listEmptyList.isEmpty()).booleanValue()) {
                if (Boolean.valueOf(c15yx.LJIIIZ()).booleanValue() && (listLIZLLL = c15yx.LIZLLL()) != null && (objFirstOrNull = CollectionsKt___CollectionsKt.firstOrNull((List<? extends Object>) listLIZLLL)) != 0) {
                    strString2 = objFirstOrNull;
                }
                listEmptyList = CollectionsKt__CollectionsJVMKt.listOf(strString2);
            }
        } else {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        Intrinsics.checkNotNullParameter(listEmptyList, "<set-?>");
        c15yb.LJIILL = listEmptyList;
        c15yb.LJIIIIZZ = CollectionsKt___CollectionsKt.joinToString$default(listEmptyList, "，", null, null, 0, null, null, 62, null);
        return c15yb;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [X.15YB, X.15YM, X.15Yn] */
    public C15YU(Context context, LiveFlashViewModel viewModel, String imagePath) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(imagePath, "imagePath");
        this.LIZ = context;
        this.LIZIZ = viewModel;
        this.LIZJ = imagePath;
        this.LIZLLL = new C15YS(imagePath);
        C15YB c15yb = new C15YB(PluginResourcesKt.string(context, R.string.__res_0x7f11283a), "0.00", true);
        c15yb.LJIIL = 1;
        c15yb.LIZ = true;
        c15yb.LJIIJ = EnvDetectWindow.WINDOW_MASK;
        c15yb.LJIIIZ = new C15Z0() { // from class: X.15Ye
            @Override // X.C15Z0
            public final String LIZ(int i, String label) {
                Intrinsics.checkNotNullParameter(label, "label");
                return PluginResourcesKt.string(this.LIZ.LIZ, R.string.__res_0x7f112835);
            }
        };
        this.LJ = c15yb;
        final String strString = PluginResourcesKt.string(context, R.string.__res_0x7f112846);
        ?? r1 = new C15YB(strString) { // from class: X.15YM
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(strString, "0", true);
                Intrinsics.checkNotNullParameter(strString, "label");
            }

            @Override // X.C15YB
            public final String LIZJ(Context context2) {
                String strString2;
                if (context2 == null || (strString2 = PluginResourcesKt.string(context2, R.string.__res_0x7f112849, Integer.valueOf(this.LJIIJ))) == null) {
                    return "";
                }
                return strString2;
            }
        };
        r1.LJIIL = 0;
        r1.LIZ = true;
        r1.LJIIIZ = new C15Z0() { // from class: X.15Yc
            @Override // X.C15Z0
            public final String LIZ(int i, String label) {
                Intrinsics.checkNotNullParameter(label, "label");
                return PluginResourcesKt.string(this.LIZ.LIZ, R.string.__res_0x7f112849, Integer.valueOf(i));
            }
        };
        r1.LJIIJ = 1000000;
        this.LJFF = r1;
        final C15YJ c15yj = new C15YJ(PluginResourcesKt.string(context, R.string.__res_0x7f11284f));
        c15yj.LJ = new InterfaceC20580815Yl() { // from class: X.15YY
            @Override // X.InterfaceC20580815Yl
            public final boolean LIZ() {
                Integer numValueOf;
                String str = c15yj.LIZJ;
                if (str != null) {
                    numValueOf = Integer.valueOf(str.length());
                } else {
                    numValueOf = null;
                }
                int iLJI = C337620D5h.LJI(numValueOf);
                String str2 = this.LIZIZ.f6815t;
                if (str2 == null) {
                    str2 = "";
                }
                if (iLJI + C15YU.LIZLLL(str2).length() < C15YV.LIZJ()) {
                    int iLJFF = C337620D5h.LJFF(0, Integer.valueOf(this.LJ().length()));
                    int iLIZLLL = C15YV.LIZLLL();
                    if (iLJFF > C15YV.LIZJ() || iLIZLLL > iLJFF) {
                        return true;
                    }
                }
                return false;
            }

            @Override // X.InterfaceC20580815Yl
            public final String LIZIZ(Context context2) {
                Intrinsics.checkNotNullParameter(context2, "context");
                return PluginResourcesKt.string(context2, R.string.__res_0x7f11282d, Integer.valueOf(C15YV.LIZLLL()), Integer.valueOf(C15YV.LIZJ()));
            }
        };
        this.LJI = c15yj;
        C15YB c15yb2 = new C15YB(PluginResourcesKt.string(context, R.string.__res_0x7f11280f), PluginResourcesKt.string(context, R.string.__res_0x7f11283f), false);
        c15yb2.LJ = true;
        c15yb2.LIZ = true;
        this.LJII = c15yb2;
        this.LJIIIIZZ = new C15YB(PluginResourcesKt.string(context, R.string.__res_0x7f112822), PluginResourcesKt.string(context, R.string.__res_0x7f112837, 20), true);
        this.LJIIIZ = new C15YT(0);
        C15YL c15yl = new C15YL(PluginResourcesKt.string(context, R.string.__res_0x7f112843), PluginResourcesKt.string(context, R.string.__res_0x7f112844));
        c15yl.LIZ = false;
        c15yl.LJIILLIIL = viewModel.r == 1;
        c15yl.LJIIJJI = 4;
        c15yl.LJIIL = 3;
        this.LJIIJ = c15yl;
        viewModel.A = this;
    }

    /* JADX WARN: Removed duplicated region for block: B:109:0x0281  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x032c  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0418  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0427  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0447  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0462  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01eb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List<X.C20581015Yn> LIZ(java.lang.String r18, X.C15YZ r19, boolean r20) {
        /*
            Method dump skipped, instructions count: 1140
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C15YU.LIZ(java.lang.String, X.15YZ, boolean):java.util.List");
    }
}
